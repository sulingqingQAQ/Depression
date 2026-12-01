package net.depression.mixin.rhythmcraft;

import dev.architectury.platform.Platform;
import net.depression.world.dimension.ModDimensions;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.nio.file.Path;

@Mixin(DimensionType.class)
public abstract class DimensionTypeMixin {
    /**
     * 谱面局（PlayingChart）的存档根目录在 {@code rc_charts/<曲目>/<谱面>} 下，谱面维度直接用这个根目录。
     * <p>
     * 只对 rc_charts 下的根目录生效：开服时原版也会给注册过的 depression:chart 建一个静态世界，
     * 传进来的是主世界存档根目录。以前这里不分来源一律返回根目录，静态谱面世界就和主世界共用
     * region / poi / entities / data（含强制区块列表 chunks.dat），开服时两套 RegionFile 同时写主世界文件，
     * 装 C2ME 时会写坏区域文件（2026-12-02 148 探针实测）。主世界存档下的谱面维度现在走原版的
     * {@code dimensions/depression/chart}。
     */
    @Inject(method = "getStorageFolder", at = @At("HEAD"), cancellable = true)
    private static void getStorageFolder(ResourceKey<Level> resourceKey, Path path, CallbackInfoReturnable<Path> cir) {
        if (resourceKey == ModDimensions.CHART && isChartSessionRoot(path)) {
            cir.setReturnValue(path);
        }
    }

    private static boolean isChartSessionRoot(Path path) {
        Path chartRoot = Platform.getGameFolder().resolve("rc_charts").toAbsolutePath().normalize();
        return path.toAbsolutePath().normalize().startsWith(chartRoot);
    }
}
