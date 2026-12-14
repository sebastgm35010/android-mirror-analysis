package com.mapbox.maps.plugin.gestures;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.android.gestures.AndroidGesturesManager;
import com.mapbox.maps.plugin.MapPlugin;
import com.mapbox.maps.plugin.Plugin;
import com.mapbox.maps.plugin.ScrollMode;
import com.mapbox.maps.plugin.delegates.MapPluginExtensionsDelegate;
import com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t\u001a\u0012\u0010\n\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f\u001a\u0012\u0010\r\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0012\u0010\u0010\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u0012\u0010\u0013\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0014\u001a\u0012\u0010\u0015\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0016\u001a\u0012\u0010\u0017\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0018\u001a\f\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u0007\u001a\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001c*\u00020\u0007H\u0007\u001a\n\u0010\u001d\u001a\u00020\u001e*\u00020\u001c\u001a\n\u0010\u001f\u001a\u00020\u001e*\u00020\u001c\u001a\u0012\u0010 \u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t\u001a\u0012\u0010!\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f\u001a\u0012\u0010\"\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0012\u0010#\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u0012\u0010$\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0014\u001a\u0012\u0010%\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0016\u001a\u0012\u0010&\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0018\u001a\"\u0010'\u001a\u00020\u0006*\u00020\u00072\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001e\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006+"}, d2 = {"gestures", "Lcom/mapbox/maps/plugin/gestures/GesturesPlugin;", "Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;", "getGestures", "(Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;)Lcom/mapbox/maps/plugin/gestures/GesturesPlugin;", "addOnFlingListener", "", "Lcom/mapbox/maps/plugin/delegates/MapPluginExtensionsDelegate;", "onFlingListener", "Lcom/mapbox/maps/plugin/gestures/OnFlingListener;", "addOnMapClickListener", "onMapClickListener", "Lcom/mapbox/maps/plugin/gestures/OnMapClickListener;", "addOnMapLongClickListener", "onMapLongClickListener", "Lcom/mapbox/maps/plugin/gestures/OnMapLongClickListener;", "addOnMoveListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/plugin/gestures/OnMoveListener;", "addOnRotateListener", "Lcom/mapbox/maps/plugin/gestures/OnRotateListener;", "addOnScaleListener", "Lcom/mapbox/maps/plugin/gestures/OnScaleListener;", "addOnShoveListener", "Lcom/mapbox/maps/plugin/gestures/OnShoveListener;", "getGesturesManager", "Lcom/mapbox/android/gestures/AndroidGesturesManager;", "getGesturesSettings", "Lcom/mapbox/maps/plugin/gestures/generated/GesturesSettings;", "isScrollHorizontallyLimited", "", "isScrollVerticallyLimited", "removeOnFlingListener", "removeOnMapClickListener", "removeOnMapLongClickListener", "removeOnMoveListener", "removeOnRotateListener", "removeOnScaleListener", "removeOnShoveListener", "setGesturesManager", "androidGesturesManager", "attachDefaultListeners", "setDefaultMutuallyExclusives", "plugin-gestures_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "GesturesUtils")
public final class GesturesUtils {
    public static final void addOnFlingListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnFlingListener onFlingListener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(onFlingListener, "onFlingListener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.addOnFlingListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.addOnFlingListener(onFlingListener);
            }
        });
    }

    public static final void addOnMapClickListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnMapClickListener onMapClickListener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(onMapClickListener, "onMapClickListener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.addOnMapClickListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.addOnMapClickListener(onMapClickListener);
            }
        });
    }

    public static final void addOnMapLongClickListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnMapLongClickListener onMapLongClickListener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(onMapLongClickListener, "onMapLongClickListener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.addOnMapLongClickListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.addOnMapLongClickListener(onMapLongClickListener);
            }
        });
    }

    public static final void addOnMoveListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnMoveListener listener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(listener, "listener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.addOnMoveListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.addOnMoveListener(listener);
            }
        });
    }

    public static final void addOnRotateListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnRotateListener listener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(listener, "listener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.addOnRotateListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.addOnRotateListener(listener);
            }
        });
    }

    public static final void addOnScaleListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnScaleListener listener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(listener, "listener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.addOnScaleListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.addOnScaleListener(listener);
            }
        });
    }

    public static final void addOnShoveListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnShoveListener listener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(listener, "listener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.addOnShoveListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.addOnShoveListener(listener);
            }
        });
    }

    @JvmName(name = "getGestures")
    @NotNull
    public static final GesturesPlugin getGestures(@NotNull MapPluginProviderDelegate mapPluginProviderDelegate) {
        Intrinsics.j(mapPluginProviderDelegate, "<this>");
        MapPlugin plugin = mapPluginProviderDelegate.getPlugin(Plugin.MAPBOX_GESTURES_PLUGIN_ID);
        Intrinsics.g(plugin);
        return (GesturesPlugin) plugin;
    }

    @Nullable
    public static final AndroidGesturesManager getGesturesManager(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        return (AndroidGesturesManager) mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Object>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.getGesturesManager.1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Object invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                return gesturesPlugin.getGesturesManager();
            }
        });
    }

    @Deprecated(message = "Gesture plugin instance obtained from MapView should be used instead to get a copy of current settings object. In order to set particular setting same gesture plugin instance should be used e.g. mapView.gestures.rotateEnabled = false", replaceWith = @ReplaceWith(expression = "mapView.gestures.getSettings()", imports = {}))
    @Nullable
    public static final GesturesSettings getGesturesSettings(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        return (GesturesSettings) mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Object>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.getGesturesSettings.1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Object invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                return gesturesPlugin.getSettings();
            }
        });
    }

    public static final boolean isScrollHorizontallyLimited(@NotNull GesturesSettings gesturesSettings) {
        Intrinsics.j(gesturesSettings, "<this>");
        return gesturesSettings.getScrollMode() == ScrollMode.VERTICAL;
    }

    public static final boolean isScrollVerticallyLimited(@NotNull GesturesSettings gesturesSettings) {
        Intrinsics.j(gesturesSettings, "<this>");
        return gesturesSettings.getScrollMode() == ScrollMode.HORIZONTAL;
    }

    public static final void removeOnFlingListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnFlingListener onFlingListener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(onFlingListener, "onFlingListener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.removeOnFlingListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.removeOnFlingListener(onFlingListener);
            }
        });
    }

    public static final void removeOnMapClickListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnMapClickListener onMapClickListener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(onMapClickListener, "onMapClickListener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.removeOnMapClickListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.removeOnMapClickListener(onMapClickListener);
            }
        });
    }

    public static final void removeOnMapLongClickListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnMapLongClickListener onMapLongClickListener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(onMapLongClickListener, "onMapLongClickListener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.removeOnMapLongClickListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.removeOnMapLongClickListener(onMapLongClickListener);
            }
        });
    }

    public static final void removeOnMoveListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnMoveListener listener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(listener, "listener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.removeOnMoveListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.removeOnMoveListener(listener);
            }
        });
    }

    public static final void removeOnRotateListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnRotateListener listener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(listener, "listener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.removeOnRotateListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.removeOnRotateListener(listener);
            }
        });
    }

    public static final void removeOnScaleListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnScaleListener listener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(listener, "listener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.removeOnScaleListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.removeOnScaleListener(listener);
            }
        });
    }

    public static final void removeOnShoveListener(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final OnShoveListener listener) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(listener, "listener");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.removeOnShoveListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.removeOnShoveListener(listener);
            }
        });
    }

    public static final void setGesturesManager(@NotNull MapPluginExtensionsDelegate mapPluginExtensionsDelegate, @NotNull final AndroidGesturesManager androidGesturesManager, final boolean z6, final boolean z7) {
        Intrinsics.j(mapPluginExtensionsDelegate, "<this>");
        Intrinsics.j(androidGesturesManager, "androidGesturesManager");
        mapPluginExtensionsDelegate.gesturesPlugin(new Function1<GesturesPlugin, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesUtils.setGesturesManager.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GesturesPlugin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GesturesPlugin gesturesPlugin) {
                Intrinsics.j(gesturesPlugin, "$this$gesturesPlugin");
                gesturesPlugin.setGesturesManager(androidGesturesManager, z6, z7);
            }
        });
    }
}
