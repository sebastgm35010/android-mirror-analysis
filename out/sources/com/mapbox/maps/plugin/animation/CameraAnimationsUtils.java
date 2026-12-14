package com.mapbox.maps.plugin.animation;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.plugin.MapPlugin;
import com.mapbox.maps.plugin.Plugin;
import com.mapbox.maps.plugin.delegates.MapPluginExtensionsDelegate;
import com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\u001a \u0010\u0007\u001a\u00020\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007\u001a \u0010\r\u001a\u00020\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007\u001a \u0010\u000e\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007\u001a \u0010\u0011\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007\u001a(\u0010\u0014\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007\u001a*\u0010\u0017\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019"}, d2 = {"emptyCancelable", "Lcom/mapbox/maps/plugin/animation/Cancelable;", "camera", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;", "getCamera", "(Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;)Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "easeTo", "Lcom/mapbox/maps/plugin/delegates/MapPluginExtensionsDelegate;", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "animationOptions", "Lcom/mapbox/maps/plugin/animation/MapAnimationOptions;", "flyTo", "moveBy", "screenCoordinate", "Lcom/mapbox/maps/ScreenCoordinate;", "pitchBy", "pitch", "", "rotateBy", DirectionsCriteria.SOURCE_FIRST, "second", "scaleBy", "amount", "plugin-animation_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "CameraAnimationsUtils")
public final class CameraAnimationsUtils {

    @NotNull
    private static final Cancelable emptyCancelable = new Cancelable() { // from class: com.mapbox.maps.plugin.animation.b
        @Override // com.mapbox.maps.plugin.animation.Cancelable
        public final void cancel() {
            CameraAnimationsUtils.m1877emptyCancelable$lambda0();
        }
    };

    @JvmOverloads
    @NotNull
    public static final Cancelable easeTo(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull CameraOptions cameraOptions) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(cameraOptions, "cameraOptions");
        return easeTo$default(mapPluginExtensionsDelegate, cameraOptions, null, 2, null);
    }

    public static /* synthetic */ Cancelable easeTo$default(MapPluginExtensionsDelegate mapPluginExtensionsDelegate, CameraOptions cameraOptions, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            mapAnimationOptions = null;
        }
        return easeTo(mapPluginExtensionsDelegate, cameraOptions, mapAnimationOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: emptyCancelable$lambda-0, reason: not valid java name */
    public static final void m1877emptyCancelable$lambda0() {
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable flyTo(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull CameraOptions cameraOptions) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(cameraOptions, "cameraOptions");
        return flyTo$default(mapPluginExtensionsDelegate, cameraOptions, null, 2, null);
    }

    public static /* synthetic */ Cancelable flyTo$default(MapPluginExtensionsDelegate mapPluginExtensionsDelegate, CameraOptions cameraOptions, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            mapAnimationOptions = null;
        }
        return flyTo(mapPluginExtensionsDelegate, cameraOptions, mapAnimationOptions);
    }

    @JvmName(name = "getCamera")
    @NotNull
    public static final CameraAnimationsPlugin getCamera(@NotNull MapPluginProviderDelegate mapPluginProviderDelegate) {
        Intrinsics.j(mapPluginProviderDelegate, "<this>");
        MapPlugin plugin = mapPluginProviderDelegate.getPlugin(Plugin.MAPBOX_CAMERA_PLUGIN_ID);
        Intrinsics.g(plugin);
        return (CameraAnimationsPlugin) plugin;
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable moveBy(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull ScreenCoordinate screenCoordinate) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(screenCoordinate, "screenCoordinate");
        return moveBy$default(mapPluginExtensionsDelegate, screenCoordinate, null, 2, null);
    }

    public static /* synthetic */ Cancelable moveBy$default(MapPluginExtensionsDelegate mapPluginExtensionsDelegate, ScreenCoordinate screenCoordinate, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            mapAnimationOptions = null;
        }
        return moveBy(mapPluginExtensionsDelegate, screenCoordinate, mapAnimationOptions);
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable pitchBy(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, double d7) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        return pitchBy$default(mapPluginExtensionsDelegate, d7, null, 2, null);
    }

    public static /* synthetic */ Cancelable pitchBy$default(MapPluginExtensionsDelegate mapPluginExtensionsDelegate, double d7, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            mapAnimationOptions = null;
        }
        return pitchBy(mapPluginExtensionsDelegate, d7, mapAnimationOptions);
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable rotateBy(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull ScreenCoordinate first, @NotNull ScreenCoordinate second) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(first, "first");
        Intrinsics.j(second, "second");
        return rotateBy$default(mapPluginExtensionsDelegate, first, second, null, 4, null);
    }

    public static /* synthetic */ Cancelable rotateBy$default(MapPluginExtensionsDelegate mapPluginExtensionsDelegate, ScreenCoordinate screenCoordinate, ScreenCoordinate screenCoordinate2, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            mapAnimationOptions = null;
        }
        return rotateBy(mapPluginExtensionsDelegate, screenCoordinate, screenCoordinate2, mapAnimationOptions);
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable scaleBy(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, double d7, @Nullable ScreenCoordinate screenCoordinate) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        return scaleBy$default(mapPluginExtensionsDelegate, d7, screenCoordinate, null, 4, null);
    }

    public static /* synthetic */ Cancelable scaleBy$default(MapPluginExtensionsDelegate mapPluginExtensionsDelegate, double d7, ScreenCoordinate screenCoordinate, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            mapAnimationOptions = null;
        }
        return scaleBy(mapPluginExtensionsDelegate, d7, screenCoordinate, mapAnimationOptions);
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable easeTo(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final CameraOptions cameraOptions, @Nullable final MapAnimationOptions mapAnimationOptions) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(cameraOptions, "cameraOptions");
        Object objCameraAnimationsPlugin = mapPluginExtensionsDelegate.cameraAnimationsPlugin(new Function1<CameraAnimationsPlugin, Object>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsUtils.easeTo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Object invoke(@NotNull CameraAnimationsPlugin cameraAnimationsPlugin) {
                Intrinsics.j(cameraAnimationsPlugin, "$this$cameraAnimationsPlugin");
                return cameraAnimationsPlugin.easeTo(cameraOptions, mapAnimationOptions);
            }
        });
        Cancelable cancelable = objCameraAnimationsPlugin instanceof Cancelable ? (Cancelable) objCameraAnimationsPlugin : null;
        return cancelable == null ? emptyCancelable : cancelable;
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable flyTo(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final CameraOptions cameraOptions, @Nullable final MapAnimationOptions mapAnimationOptions) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(cameraOptions, "cameraOptions");
        Object objCameraAnimationsPlugin = mapPluginExtensionsDelegate.cameraAnimationsPlugin(new Function1<CameraAnimationsPlugin, Object>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsUtils.flyTo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Object invoke(@NotNull CameraAnimationsPlugin cameraAnimationsPlugin) {
                Intrinsics.j(cameraAnimationsPlugin, "$this$cameraAnimationsPlugin");
                return cameraAnimationsPlugin.flyTo(cameraOptions, mapAnimationOptions);
            }
        });
        Cancelable cancelable = objCameraAnimationsPlugin instanceof Cancelable ? (Cancelable) objCameraAnimationsPlugin : null;
        return cancelable == null ? emptyCancelable : cancelable;
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable moveBy(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final ScreenCoordinate screenCoordinate, @Nullable final MapAnimationOptions mapAnimationOptions) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(screenCoordinate, "screenCoordinate");
        Object objCameraAnimationsPlugin = mapPluginExtensionsDelegate.cameraAnimationsPlugin(new Function1<CameraAnimationsPlugin, Object>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsUtils.moveBy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Object invoke(@NotNull CameraAnimationsPlugin cameraAnimationsPlugin) {
                Intrinsics.j(cameraAnimationsPlugin, "$this$cameraAnimationsPlugin");
                return cameraAnimationsPlugin.moveBy(screenCoordinate, mapAnimationOptions);
            }
        });
        Cancelable cancelable = objCameraAnimationsPlugin instanceof Cancelable ? (Cancelable) objCameraAnimationsPlugin : null;
        return cancelable == null ? emptyCancelable : cancelable;
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable pitchBy(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, final double d7, @Nullable final MapAnimationOptions mapAnimationOptions) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Object objCameraAnimationsPlugin = mapPluginExtensionsDelegate.cameraAnimationsPlugin(new Function1<CameraAnimationsPlugin, Object>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsUtils.pitchBy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Object invoke(@NotNull CameraAnimationsPlugin cameraAnimationsPlugin) {
                Intrinsics.j(cameraAnimationsPlugin, "$this$cameraAnimationsPlugin");
                return cameraAnimationsPlugin.pitchBy(d7, mapAnimationOptions);
            }
        });
        Cancelable cancelable = objCameraAnimationsPlugin instanceof Cancelable ? (Cancelable) objCameraAnimationsPlugin : null;
        return cancelable == null ? emptyCancelable : cancelable;
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable rotateBy(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final ScreenCoordinate first, @NotNull final ScreenCoordinate second, @Nullable final MapAnimationOptions mapAnimationOptions) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(first, "first");
        Intrinsics.j(second, "second");
        Object objCameraAnimationsPlugin = mapPluginExtensionsDelegate.cameraAnimationsPlugin(new Function1<CameraAnimationsPlugin, Object>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsUtils.rotateBy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Object invoke(@NotNull CameraAnimationsPlugin cameraAnimationsPlugin) {
                Intrinsics.j(cameraAnimationsPlugin, "$this$cameraAnimationsPlugin");
                return cameraAnimationsPlugin.rotateBy(first, second, mapAnimationOptions);
            }
        });
        Cancelable cancelable = objCameraAnimationsPlugin instanceof Cancelable ? (Cancelable) objCameraAnimationsPlugin : null;
        return cancelable == null ? emptyCancelable : cancelable;
    }

    @JvmOverloads
    @NotNull
    public static final Cancelable scaleBy(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, final double d7, @Nullable final ScreenCoordinate screenCoordinate, @Nullable final MapAnimationOptions mapAnimationOptions) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Object objCameraAnimationsPlugin = mapPluginExtensionsDelegate.cameraAnimationsPlugin(new Function1<CameraAnimationsPlugin, Object>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsUtils.scaleBy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Object invoke(@NotNull CameraAnimationsPlugin cameraAnimationsPlugin) {
                Intrinsics.j(cameraAnimationsPlugin, "$this$cameraAnimationsPlugin");
                return cameraAnimationsPlugin.scaleBy(d7, screenCoordinate, mapAnimationOptions);
            }
        });
        Cancelable cancelable = objCameraAnimationsPlugin instanceof Cancelable ? (Cancelable) objCameraAnimationsPlugin : null;
        return cancelable == null ? emptyCancelable : cancelable;
    }
}
