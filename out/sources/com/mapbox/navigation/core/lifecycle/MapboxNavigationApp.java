package com.mapbox.navigation.core.lifecycle;

import android.app.Application;
import androidx.annotation.UiThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.exoplayer2.util.MimeTypes;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.core.MapboxNavigation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H\u0007J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0016\u001a\u00020\u0000H\u0007J%\u0010\u0017\u001a\u0002H\u0018\"\b\b\u0000\u0010\u0018*\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001bH\u0007¢\u0006\u0002\u0010\u001cJ%\u0010\u0017\u001a\u0002H\u0018\"\b\b\u0000\u0010\u0018*\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001eH\u0007¢\u0006\u0002\u0010\u001fJ&\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u00180!\"\b\b\u0000\u0010\u0018*\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001bH\u0007J&\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u00180!\"\b\b\u0000\u0010\u0018*\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001eH\u0007J\b\u0010\"\u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0019H\u0007J\u0010\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(H\u0007J\u0010\u0010&\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*H\u0007J\u0010\u0010+\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0019H\u0007R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006,"}, d2 = {"Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationApp;", "", "()V", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner$annotations", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner$delegate", "Lkotlin/Lazy;", "mapboxNavigationAppDelegate", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationAppDelegate;", "getMapboxNavigationAppDelegate", "()Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationAppDelegate;", "mapboxNavigationAppDelegate$delegate", "attach", "attachAllActivities", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "current", "Lcom/mapbox/navigation/core/MapboxNavigation;", "detach", "disable", "getObserver", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "kClass", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "getObservers", "", "isSetup", "", "registerObserver", "mapboxNavigationObserver", "setup", "navigationOptions", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "navigationOptionsProvider", "Lcom/mapbox/navigation/core/lifecycle/NavigationOptionsProvider;", "unregisterObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationApp {

    @NotNull
    public static final MapboxNavigationApp INSTANCE = new MapboxNavigationApp();

    /* JADX INFO: renamed from: mapboxNavigationAppDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy mapboxNavigationAppDelegate = LazyKt__LazyJVMKt.b(new Function0<MapboxNavigationAppDelegate>() { // from class: com.mapbox.navigation.core.lifecycle.MapboxNavigationApp$mapboxNavigationAppDelegate$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MapboxNavigationAppDelegate invoke() {
            return new MapboxNavigationAppDelegate();
        }
    });

    /* JADX INFO: renamed from: lifecycleOwner$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy lifecycleOwner = LazyKt__LazyJVMKt.b(new Function0<LifecycleOwner>() { // from class: com.mapbox.navigation.core.lifecycle.MapboxNavigationApp$lifecycleOwner$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LifecycleOwner invoke() {
            return MapboxNavigationApp.INSTANCE.getMapboxNavigationAppDelegate().getLifecycleOwner();
        }
    });

    private MapboxNavigationApp() {
    }

    @JvmStatic
    @UiThread
    @NotNull
    public static final MapboxNavigationApp attach(@NotNull LifecycleOwner lifecycleOwner2) {
        Intrinsics.j(lifecycleOwner2, "lifecycleOwner");
        MapboxNavigationApp mapboxNavigationApp = INSTANCE;
        mapboxNavigationApp.getMapboxNavigationAppDelegate().attach(lifecycleOwner2);
        return mapboxNavigationApp;
    }

    @JvmStatic
    @NotNull
    public static final MapboxNavigationApp attachAllActivities(@NotNull Application application) {
        Intrinsics.j(application, "application");
        MapboxNavigationApp mapboxNavigationApp = INSTANCE;
        mapboxNavigationApp.getMapboxNavigationAppDelegate().attachAllActivities(application);
        return mapboxNavigationApp;
    }

    @JvmStatic
    @Nullable
    public static final MapboxNavigation current() {
        return INSTANCE.getMapboxNavigationAppDelegate().current();
    }

    @JvmStatic
    @UiThread
    @NotNull
    public static final MapboxNavigationApp detach(@NotNull LifecycleOwner lifecycleOwner2) {
        Intrinsics.j(lifecycleOwner2, "lifecycleOwner");
        MapboxNavigationApp mapboxNavigationApp = INSTANCE;
        mapboxNavigationApp.getMapboxNavigationAppDelegate().detach(lifecycleOwner2);
        return mapboxNavigationApp;
    }

    @JvmStatic
    @UiThread
    @NotNull
    public static final MapboxNavigationApp disable() {
        MapboxNavigationApp mapboxNavigationApp = INSTANCE;
        mapboxNavigationApp.getMapboxNavigationAppDelegate().disable();
        return mapboxNavigationApp;
    }

    @NotNull
    public static final LifecycleOwner getLifecycleOwner() {
        return (LifecycleOwner) lifecycleOwner.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @JvmStatic
    public static /* synthetic */ void getLifecycleOwner$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MapboxNavigationAppDelegate getMapboxNavigationAppDelegate() {
        return (MapboxNavigationAppDelegate) mapboxNavigationAppDelegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @JvmStatic
    @NotNull
    public static final <T extends MapboxNavigationObserver> T getObserver(@NotNull KClass<T> kClass) throws IllegalStateException {
        Intrinsics.j(kClass, "kClass");
        return (T) INSTANCE.getMapboxNavigationAppDelegate().getObserver(kClass);
    }

    @JvmStatic
    @NotNull
    public static final <T extends MapboxNavigationObserver> List<T> getObservers(@NotNull KClass<T> kClass) {
        Intrinsics.j(kClass, "kClass");
        return INSTANCE.getMapboxNavigationAppDelegate().getObservers(kClass);
    }

    @JvmStatic
    @UiThread
    public static final boolean isSetup() {
        return INSTANCE.getMapboxNavigationAppDelegate().getIsSetup();
    }

    @JvmStatic
    @UiThread
    @NotNull
    public static final MapboxNavigationApp registerObserver(@NotNull MapboxNavigationObserver mapboxNavigationObserver) {
        Intrinsics.j(mapboxNavigationObserver, "mapboxNavigationObserver");
        MapboxNavigationApp mapboxNavigationApp = INSTANCE;
        mapboxNavigationApp.getMapboxNavigationAppDelegate().registerObserver(mapboxNavigationObserver);
        return mapboxNavigationApp;
    }

    @JvmStatic
    @UiThread
    @NotNull
    public static final MapboxNavigationApp setup(@NotNull final NavigationOptions navigationOptions) {
        Intrinsics.j(navigationOptions, "navigationOptions");
        MapboxNavigationApp mapboxNavigationApp = INSTANCE;
        mapboxNavigationApp.getMapboxNavigationAppDelegate().setup(new NavigationOptionsProvider() { // from class: com.mapbox.navigation.core.lifecycle.a
            @Override // com.mapbox.navigation.core.lifecycle.NavigationOptionsProvider
            public final NavigationOptions createNavigationOptions() {
                return MapboxNavigationApp.m2015setup$lambda1$lambda0(navigationOptions);
            }
        });
        return mapboxNavigationApp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setup$lambda-1$lambda-0, reason: not valid java name */
    public static final NavigationOptions m2015setup$lambda1$lambda0(NavigationOptions navigationOptions) {
        Intrinsics.j(navigationOptions, "$navigationOptions");
        return navigationOptions;
    }

    @JvmStatic
    @UiThread
    @NotNull
    public static final MapboxNavigationApp unregisterObserver(@NotNull MapboxNavigationObserver mapboxNavigationObserver) {
        Intrinsics.j(mapboxNavigationObserver, "mapboxNavigationObserver");
        MapboxNavigationApp mapboxNavigationApp = INSTANCE;
        mapboxNavigationApp.getMapboxNavigationAppDelegate().unregisterObserver(mapboxNavigationObserver);
        return mapboxNavigationApp;
    }

    @JvmStatic
    @NotNull
    public static final <T extends MapboxNavigationObserver> T getObserver(@NotNull Class<T> clazz) throws IllegalStateException {
        Intrinsics.j(clazz, "clazz");
        return (T) INSTANCE.getMapboxNavigationAppDelegate().getObserver(clazz);
    }

    @JvmStatic
    @NotNull
    public static final <T extends MapboxNavigationObserver> List<T> getObservers(@NotNull Class<T> clazz) {
        Intrinsics.j(clazz, "clazz");
        return INSTANCE.getMapboxNavigationAppDelegate().getObservers(clazz);
    }

    @JvmStatic
    @UiThread
    @NotNull
    public static final MapboxNavigationApp setup(@NotNull NavigationOptionsProvider navigationOptionsProvider) {
        Intrinsics.j(navigationOptionsProvider, "navigationOptionsProvider");
        MapboxNavigationApp mapboxNavigationApp = INSTANCE;
        mapboxNavigationApp.getMapboxNavigationAppDelegate().setup(navigationOptionsProvider);
        return mapboxNavigationApp;
    }
}
