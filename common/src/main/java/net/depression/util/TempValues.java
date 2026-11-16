package net.depression.util;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

import java.util.List;

//Async 模组会让实体在多个线程上并行 tick，全局静态字段会被几个线程同时读写（空指针/张冠李戴），所以改成每线程一份（ThreadLocal）。
public class TempValues {
    public static final ThreadLocal<Boolean> IS_CALLED_BY_DEPRESSED_PLAYER = ThreadLocal.withInitial(() -> false);
    public static final ThreadLocal<Integer> PLAYER_MENTAL_HEALTH_LEVEL = ThreadLocal.withInitial(() -> 0);
    public static final ThreadLocal<Entity> BROADCAST_ENTITY = new ThreadLocal<>();
    public static final ThreadLocal<Boolean> IS_STEP_SOUND = ThreadLocal.withInitial(() -> false);
    public static final ThreadLocal<List<String>> BROADCAST_DAMAGE_SOURCE = new ThreadLocal<>();
    public static final ThreadLocal<ServerPlayer> LOOT_PLAYER = new ThreadLocal<>();
    //以下是客户端侧特有的临时值
}
