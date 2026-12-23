package com.fovistudios.grimbralabismo.world;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.block.GrimbralFruitBlock;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class GrimbralWorldGen {
    public static int centerX = 2000;
    public static int centerZ = 0;
    public static int radius = 900;

    private static final Set<Long> generatedChunks = Collections.newSetFromMap(new ConcurrentHashMap<>());
    private static final List<BlockPos> grietas = Collections.synchronizedList(new ArrayList<>());
    private static MinecraftServer loadedServer = null;
    private static boolean dirty = false;
    private static int tickCounter = 0;

    public static void init() {
        ServerLifecycleEvents.SERVER_STARTED.register(GrimbralWorldGen::ensureLoaded);
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> {
            saveState(server);
            loadedServer = null;
            generatedChunks.clear();
            grietas.clear();
            dirty = false;
        });

        ServerChunkEvents.CHUNK_LOAD.register((world, chunk) -> {
            if (world.getRegistryKey() != World.OVERWORLD) return;
            ensureLoaded(world.getServer());
            if (chunk.getBottomY() > -70) return;

            ChunkPos cp = chunk.getPos();
            int midX = cp.getStartX() + 8;
            int midZ = cp.getStartZ() + 8;
            long dx = midX - centerX;
            long dz = midZ - centerZ;
            if ((dx * dx + dz * dz) > ((long) radius * radius)) return;

            long key = cp.toLong();
            if (!generatedChunks.add(key)) return;

            generateChunkBelowBedrock(chunk);
            dirty = true;
        });

        ServerTickEvents.END_WORLD_TICK.register(world -> {
            if (world.getRegistryKey() != World.OVERWORLD) return;
            tickCounter++;
            if (tickCounter % 200 == 0 && dirty) {
                saveState(world.getServer());
            }
            if (tickCounter % 40 == 0) {
                tickGrietaAmbience(world);
            }
        });
    }

    public static int getAltarX() {
        return centerX + 220;
    }

    public static int getAltarZ() {
        return centerZ;
    }

    public static int getLabX() {
        return centerX - 220;
    }

    public static int getLabZ() {
        return centerZ;
    }

    public static void updateConfig(MinecraftServer server, int newX, int newZ, int newRadius) {
        ensureLoaded(server);
        centerX = newX;
        centerZ = newZ;
        radius = Math.max(128, Math.min(2500, newRadius));
        generatedChunks.clear();
        grietas.clear();
        dirty = true;
        saveState(server);
    }

    public static void carveEntryHole(ServerWorld world) {
        BlockPos.Mutable pos = new BlockPos.Mutable();
        for (int dx = -8; dx <= 8; dx++) {
            for (int dz = -8; dz <= 8; dz++) {
                double dist = Math.sqrt(dx * dx + dz * dz);
                double edge = 5.6 + Math.sin(dx * 0.9) * 0.6 + Math.cos(dz * 0.9) * 0.6;
                int wx = centerX + dx;
                int wz = centerZ + dz;
                if (dist <= edge) {
                    for (int y = -58; y >= -72; y--) {
                        pos.set(wx, y, wz);
                        Block b = world.getBlockState(pos).getBlock();
                        if (b == Blocks.BEDROCK || b == Blocks.DEEPSLATE || b == Blocks.STONE
                                || b == GrimbralBlocks.ROCA_SANGUINEA || b == GrimbralBlocks.ROCA_PROFUNDA_GRIMBRAL
                                || b == GrimbralBlocks.RAICES_SANGUINEAS || b == GrimbralBlocks.VENAS_GRIMBRAL) {
                            world.setBlockState(pos, Blocks.AIR.getDefaultState());
                        }
                    }
                } else if (dist <= edge + 1.5) {
                    pos.set(wx, -64, wz);
                    world.setBlockState(pos, GrimbralBlocks.LADRILLO_GRIMBRAL_OSCURO.getDefaultState());
                    pos.set(wx, -65, wz);
                    world.setBlockState(pos, GrimbralBlocks.BLOQUE_SANGRE_COAGULADA.getDefaultState());
                    if ((Math.abs(dx + dz) % 2) == 0) {
                        for (int y = -66; y >= -69; y--) {
                            pos.set(wx, y, wz);
                            world.setBlockState(pos, GrimbralBlocks.RAICES_SANGUINEAS.getDefaultState());
                        }
                    }
                }
            }
        }
    }

    private static void generateChunkBelowBedrock(WorldChunk chunk) {
        ChunkPos cp = chunk.getPos();
        int startX = cp.getStartX();
        int startZ = cp.getStartZ();
        int altarX = getAltarX();
        int altarZ = getAltarZ();
        int labX = getLabX();
        int labZ = getLabZ();

        BlockPos.Mutable pos = new BlockPos.Mutable();
        Random rng = new Random(cp.toLong() ^ 0x5A17B931L);

        // Grieta gritante rara en Corrupcion (~1 cada 18 chunks fuera del centro)
        int grietaLocalX = -1;
        int grietaLocalZ = -1;
        int chunkMidX = startX + 8;
        int chunkMidZ = startZ + 8;
        if (isCorrupcion(chunkMidX, chunkMidZ)
                && dist(chunkMidX, chunkMidZ, centerX, centerZ) > 90
                && dist(chunkMidX, chunkMidZ, labX, labZ) > 40
                && rng.nextInt(18) == 0) {
            grietaLocalX = 8;
            grietaLocalZ = 8;
            grietas.add(new BlockPos(startX + 8, -252, startZ + 8));
        }

        for (int dx = 0; dx < 16; dx++) {
            for (int dz = 0; dz < 16; dz++) {
                int wx = startX + dx;
                int wz = startZ + dz;

                double dCenter = dist(wx, wz, centerX, centerZ);
                double edgeFactor = dCenter / (double) radius;
                if (edgeFactor > 1.0) continue;

                boolean corrupcion = isCorrupcion(wx, wz);

                // Suelo base y techo de caverna (deja bóveda abierta de ~110 bloques)
                double nFloor = noise2D(wx * 0.025, wz * 0.025) * 14.0 + noise2D(wx * 0.08, wz * 0.08) * 5.0;
                double nCeil = noise2D(wx * 0.03 + 100, wz * 0.03 + 100) * 12.0;

                int floorY = (int) Math.round(-198 + nFloor);
                int ceilY = (int) Math.round(-76 - Math.abs(nCeil));

                // Aplanar zona del Altar y del Laboratorio
                double dAltar = dist(wx, wz, altarX, altarZ);
                double dLab = dist(wx, wz, labX, labZ);
                if (dAltar < 18) floorY = -195;
                if (dLab < 18) floorY = -195;

                // Borde exterior: muralla sellada de roca profunda
                boolean borderWall = edgeFactor > 0.94;
                if (borderWall) {
                    for (int y = -256; y <= -65; y++) {
                        pos.set(wx, y, wz);
                        chunk.setBlockState(pos, (y == -256 ? Blocks.BEDROCK : GrimbralBlocks.ROCA_PROFUNDA_GRIMBRAL).getDefaultState(), false);
                    }
                    continue;
                }

                // Grieta gritante que perfora el suelo hacia el vacio
                boolean inGrieta = false;
                boolean grietaRim = false;
                if (grietaLocalX >= 0) {
                    double gd = dist(dx, dz, grietaLocalX, grietaLocalZ);
                    double gEdge = 2.8 + Math.sin(dx * 1.4) * 0.8 + Math.cos(dz * 1.4) * 0.8;
                    if (gd <= gEdge) inGrieta = true;
                    else if (gd <= gEdge + 1.4) grietaRim = true;
                }

                // 1. Piso hasta bedrock en -256 (salvo grieta)
                if (!inGrieta) {
                    pos.set(wx, -256, wz);
                    chunk.setBlockState(pos, Blocks.BEDROCK.getDefaultState(), false);
                    for (int y = -255; y < floorY; y++) {
                        pos.set(wx, y, wz);
                        BlockState rock;
                        if (grietaRim && y >= floorY - 3) {
                            rock = GrimbralBlocks.LADRILLO_GRIMBRAL_OSCURO.getDefaultState();
                        } else if (y < -230) {
                            rock = GrimbralBlocks.ROCA_PROFUNDA_GRIMBRAL.getDefaultState();
                        } else if (corrupcion) {
                            rock = (rng.nextInt(14) == 0 ? GrimbralBlocks.GRAVA_OSEA : GrimbralBlocks.ROCA_PROFUNDA_GRIMBRAL).getDefaultState();
                        } else {
                            rock = (rng.nextInt(16) == 0 ? GrimbralBlocks.VENAS_GRIMBRAL : GrimbralBlocks.ROCA_SANGUINEA).getDefaultState();
                        }
                        chunk.setBlockState(pos, rock, false);
                    }

                    // Superficie del suelo
                    pos.set(wx, floorY, wz);
                    if (grietaRim) {
                        chunk.setBlockState(pos, GrimbralBlocks.RAICES_SANGUINEAS.getDefaultState(), false);
                    } else if (corrupcion) {
                        chunk.setBlockState(pos, (rng.nextInt(7) == 0 ? GrimbralBlocks.GRAVA_OSEA : GrimbralBlocks.TIERRA_CENIZA).getDefaultState(), false);
                    } else {
                        Block top = (rng.nextInt(11) == 0) ? GrimbralBlocks.BLOQUE_SANGRE_COAGULADA : GrimbralBlocks.TIERRA_SANGRE;
                        chunk.setBlockState(pos, top.getDefaultState(), false);
                    }
                }

                // 1.5. Vaciar aire de la bóveda (evita que pizarra profunda vanilla tape la caverna)
                for (int y = floorY + 1; y < ceilY; y++) {
                    pos.set(wx, y, wz);
                    chunk.setBlockState(pos, Blocks.AIR.getDefaultState(), false);
                }

                // 2. Techo debajo de la bedrock (evita mirar solo bedrock aburrida)
                for (int y = -65; y >= ceilY; y--) {
                    pos.set(wx, y, wz);
                    if (corrupcion) {
                        Block b = (rng.nextInt(18) == 0) ? GrimbralBlocks.BLOQUE_DILITIO : GrimbralBlocks.ROCA_PROFUNDA_GRIMBRAL;
                        chunk.setBlockState(pos, b.getDefaultState(), false);
                    } else {
                        Block b = (rng.nextInt(14) == 0) ? GrimbralBlocks.BLOQUE_SANGRE_COAGULADA
                                : (rng.nextInt(10) == 0 ? GrimbralBlocks.VENAS_GRIMBRAL : GrimbralBlocks.ROCA_SANGUINEA);
                        chunk.setBlockState(pos, b.getDefaultState(), false);
                    }
                }

                // Colgantes y cristales en el techo
                if (rng.nextInt(9) == 0 && ceilY > -110) {
                    int hang = 2 + rng.nextInt(7);
                    for (int h = 1; h <= hang; h++) {
                        pos.set(wx, ceilY - h, wz);
                        Block b = corrupcion ? GrimbralBlocks.RAICES_SANGUINEAS : GrimbralBlocks.VENAS_GRIMBRAL;
                        chunk.setBlockState(pos, b.getDefaultState(), false);
                    }
                } else if (corrupcion && rng.nextInt(26) == 0) {
                    pos.set(wx, ceilY - 1, wz);
                    chunk.setBlockState(pos, GrimbralBlocks.CRISTAL_DILITIO.getDefaultState().with(Properties.FACING, Direction.DOWN), false);
                }

                // 3. Estructuras especiales (Altar del Corazon y Laboratorio Hundido)
                if (dAltar <= 11.5) {
                    buildAltarSlice(chunk, pos, wx, wz, altarX, altarZ, -195, dAltar);
                } else if (dLab <= 12.5) {
                    buildLabSlice(chunk, pos, wx, wz, labX, labZ, -195, dLab, rng);
                } else if (!inGrieta && !grietaRim) {
                    // Cristales de Dilitio en Corrupcion / Bloques de sangre en Sangre
                    if (corrupcion && rng.nextInt(45) == 0) {
                        pos.set(wx, floorY + 1, wz);
                        chunk.setBlockState(pos, GrimbralBlocks.CRISTAL_DILITIO.getDefaultState().with(Properties.FACING, Direction.UP), false);
                    } else if (!corrupcion && rng.nextInt(38) == 0) {
                        pos.set(wx, floorY + 1, wz);
                        chunk.setBlockState(pos, GrimbralBlocks.BLOQUE_SANGRE_COAGULADA.getDefaultState(), false);
                    }
                }
            }
        }

        // 4. Un arbol por chunk aprox (dentro del propio chunk para no cargar vecinos)
        if (rng.nextInt(3) == 0) {
            int tx = 6 + rng.nextInt(4);
            int tz = 6 + rng.nextInt(4);
            int wx = startX + tx;
            int wz = startZ + tz;
            if (dist(wx, wz, centerX, centerZ) < radius * 0.90
                    && dist(wx, wz, altarX, altarZ) > 20
                    && dist(wx, wz, labX, labZ) > 20
                    && !(grietaLocalX >= 0 && dist(tx, tz, grietaLocalX, grietaLocalZ) < 6)) {
                double nFloor = noise2D(wx * 0.025, wz * 0.025) * 14.0 + noise2D(wx * 0.08, wz * 0.08) * 5.0;
                int baseY = (int) Math.round(-198 + nFloor) + 1;
                boolean corrupcion = isCorrupcion(wx, wz);
                buildTree(chunk, pos, wx, baseY, wz, corrupcion, rng);
            }
        }

        chunk.setNeedsSaving(true);
    }

    private static void buildTree(WorldChunk chunk, BlockPos.Mutable pos, int wx, int baseY, int wz, boolean corrupcion, Random rng) {
        int height = corrupcion ? (8 + rng.nextInt(5)) : (10 + rng.nextInt(6));
        BlockState log = (corrupcion ? GrimbralBlocks.TRONCO_PODRIDO : GrimbralBlocks.TRONCO_GRIMBRAL).getDefaultState();
        BlockState leaves = (corrupcion ? GrimbralBlocks.HOJAS_CENIZA : GrimbralBlocks.HOJAS_SANGUINEAS).getDefaultState();
        BlockState fruit = (corrupcion ? GrimbralBlocks.CULTIVO_ARANDANO_OSCURO : GrimbralBlocks.CULTIVO_MANZANA_SANGRIENTA)
                .getDefaultState().with(GrimbralFruitBlock.AGE, 2 + rng.nextInt(2));

        for (int y = 0; y < height; y++) {
            pos.set(wx, baseY + y, wz);
            chunk.setBlockState(pos, log, false);
        }

        int topY = baseY + height;
        int startX = chunk.getPos().getStartX();
        int startZ = chunk.getPos().getStartZ();
        for (int lx = -2; lx <= 2; lx++) {
            for (int lz = -2; lz <= 2; lz++) {
                int cx = wx + lx;
                int cz = wz + lz;
                if (cx < startX || cx >= startX + 16 || cz < startZ || cz >= startZ + 16) continue;
                for (int ly = -1; ly <= 1; ly++) {
                    if (Math.abs(lx) == 2 && Math.abs(lz) == 2 && ly == 1) continue;
                    pos.set(cx, topY + ly, cz);
                    chunk.setBlockState(pos, leaves, false);
                }
                if (rng.nextInt(4) == 0 && (lx != 0 || lz != 0)) {
                    pos.set(cx, topY - 2, cz);
                    chunk.setBlockState(pos, fruit, false);
                }
            }
        }
    }

    private static void buildAltarSlice(WorldChunk chunk, BlockPos.Mutable pos, int wx, int wz, int ax, int az, int floorY, double d) {
        if (d <= 8.5) {
            pos.set(wx, floorY, wz);
            chunk.setBlockState(pos, GrimbralBlocks.BALDOSA_GRIMBRAL.getDefaultState(), false);
        }
        if (d >= 7.5 && d <= 8.8) {
            pos.set(wx, floorY + 1, wz);
            chunk.setBlockState(pos, GrimbralBlocks.LADRILLO_GRIMBRAL_OSCURO.getDefaultState(), false);
        }
        int rx = Math.abs(wx - ax);
        int rz = Math.abs(wz - az);
        // 4 arcos de costillar de hueso
        if ((rx == 6 && rz <= 4) || (rz == 6 && rx <= 4)) {
            int maxH = 8 - Math.min(rx, rz);
            for (int h = 1; h <= maxH; h++) {
                pos.set(wx, floorY + h, wz);
                if (h == maxH || (rx == 6 && rz == 4) || (rz == 6 && rx == 4)) {
                    chunk.setBlockState(pos, GrimbralBlocks.HUESO_SANGUINEO.getDefaultState(), false);
                }
            }
        }
        // Centro: Altar y Fragmento de Corazon
        if (wx == ax && wz == az) {
            pos.set(wx, floorY + 1, wz);
            chunk.setBlockState(pos, GrimbralBlocks.ALTAR_CORAZON.getDefaultState(), false);

        }
    }

    private static void buildLabSlice(WorldChunk chunk, BlockPos.Mutable pos, int wx, int wz, int lx, int lz, int floorY, double d, Random rng) {
        int rx = Math.abs(wx - lx);
        int rz = Math.abs(wz - lz);
        if (rx <= 10 && rz <= 10) {
            pos.set(wx, floorY, wz);
            chunk.setBlockState(pos, (rng.nextInt(5) == 0 ? GrimbralBlocks.HIERRO_RECALENTADO : GrimbralBlocks.BALDOSA_GRIMBRAL).getDefaultState(), false);
            // Paredes rotas
            if ((rx == 10 || rz == 10) && rng.nextInt(4) != 0) {
                int wallH = 4 + rng.nextInt(6);
                for (int h = 1; h <= wallH; h++) {
                    pos.set(wx, floorY + h, wz);
                    chunk.setBlockState(pos, GrimbralBlocks.LADRILLO_GRIMBRAL_OSCURO.getDefaultState(), false);
                }
            }
            if (rx == 0 && rz == 0) {
                pos.set(wx, floorY + 1, wz);
                chunk.setBlockState(pos, GrimbralBlocks.BLOQUE_DILITIO.getDefaultState(), false);
                pos.set(wx, floorY + 2, wz);
                chunk.setBlockState(pos, GrimbralBlocks.CRISTAL_DILITIO.getDefaultState(), false);
            }
        }
    }

    private static void tickGrietaAmbience(ServerWorld world) {
        if (grietas.isEmpty()) return;
        List<ServerPlayerEntity> players = world.getPlayers();
        if (players.isEmpty()) return;
        Random rng = new Random();

        synchronized (grietas) {
            for (BlockPos g : grietas) {
                for (ServerPlayerEntity p : players) {
                    if (p.getY() > -64) continue;
                    double dx = p.getX() - (g.getX() + 0.5);
                    double dz = p.getZ() - (g.getZ() + 0.5);
                    if ((dx * dx + dz * dz) <= 324.0) {
                        world.spawnParticles(ParticleTypes.SQUID_INK, g.getX() + 0.5, -250.0, g.getZ() + 0.5, 6, 1.8, 3.0, 1.8, 0.02);
                        world.playSound(null, g.getX() + 0.5, -248.0, g.getZ() + 0.5,
                                rng.nextInt(4) == 0 ? SoundEvents.ENTITY_GHAST_SCREAM : SoundEvents.ENTITY_WARDEN_AMBIENT,
                                SoundCategory.AMBIENT, 0.9f, 0.45f + rng.nextFloat() * 0.25f);
                        break;
                    }
                }
            }
        }
    }

    private static boolean isCorrupcion(int wx, int wz) {
        double warp = Math.sin(wz * 0.008) * 140.0 + Math.cos(wx * 0.006) * 40.0;
        return (wx - centerX) + warp < 0;
    }

    private static double noise2D(double x, double z) {
        return Math.sin(x) * Math.cos(z) + Math.sin(x * 0.7 - z * 0.5) * 0.5;
    }

    private static double dist(double x1, double z1, double x2, double z2) {
        double dx = x1 - x2;
        double dz = z1 - z2;
        return Math.sqrt(dx * dx + dz * dz);
    }

    private static void ensureLoaded(MinecraftServer server) {
        if (loadedServer == server) return;
        loadedServer = server;
        generatedChunks.clear();
        grietas.clear();

        Path root = server.getSavePath(WorldSavePath.ROOT);
        Path cfg = root.resolve("grimbral_abismo.properties");
        Path gen = root.resolve("grimbral_generated.txt");

        if (Files.exists(cfg)) {
            try (var in = Files.newInputStream(cfg)) {
                java.util.Properties props = new java.util.Properties();
                props.load(in);
                centerX = Integer.parseInt(props.getProperty("centerX", "2000"));
                centerZ = Integer.parseInt(props.getProperty("centerZ", "0"));
                radius = Integer.parseInt(props.getProperty("radius", "900"));
            } catch (Exception e) {
                GrimbralAbismoMod.LOGGER.warn("No se pudo leer grimbral_abismo.properties: {}", e.getMessage());
            }
        }

        if (Files.exists(gen)) {
            try {
                for (String line : Files.readAllLines(gen, StandardCharsets.UTF_8)) {
                    String s = line.trim();
                    if (s.isEmpty()) continue;
                    if (s.startsWith("G:")) {
                        String[] p = s.substring(2).split(",");
                        if (p.length == 3) {
                            grietas.add(new BlockPos(Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2])));
                        }
                    } else {
                        generatedChunks.add(Long.parseLong(s));
                    }
                }
            } catch (Exception e) {
                GrimbralAbismoMod.LOGGER.warn("No se pudo leer grimbral_generated.txt: {}", e.getMessage());
            }
        }
    }

    private static void saveState(MinecraftServer server) {
        if (server == null) return;
        Path root = server.getSavePath(WorldSavePath.ROOT);
        Path cfg = root.resolve("grimbral_abismo.properties");
        Path gen = root.resolve("grimbral_generated.txt");

        try {
            java.util.Properties props = new java.util.Properties();
            props.setProperty("centerX", String.valueOf(centerX));
            props.setProperty("centerZ", String.valueOf(centerZ));
            props.setProperty("radius", String.valueOf(radius));
            try (var out = Files.newOutputStream(cfg)) {
                props.store(out, "Grimbral: El Abismo config");
            }

            List<String> lines = new ArrayList<>(generatedChunks.size() + grietas.size());
            for (Long key : generatedChunks) {
                lines.add(Long.toString(key));
            }
            synchronized (grietas) {
                for (BlockPos g : grietas) {
                    lines.add("G:" + g.getX() + "," + g.getY() + "," + g.getZ());
                }
            }
            Files.write(gen, lines, StandardCharsets.UTF_8);
            dirty = false;
        } catch (IOException e) {
            GrimbralAbismoMod.LOGGER.warn("No se pudo guardar estado de Grimbral: {}", e.getMessage());
        }
    }
}