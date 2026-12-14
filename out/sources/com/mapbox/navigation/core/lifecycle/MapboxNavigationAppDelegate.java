package com.mapbox.navigation.core.lifecycle;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.exoplayer2.util.MimeTypes;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.lifecycle.CarAppLifecycleOwner;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u000e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010 \u001a\u00020\u0019J#\u0010!\u001a\u0002H\"\"\b\b\u0000\u0010\"*\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\"0%¢\u0006\u0002\u0010&J#\u0010!\u001a\u0002H\"\"\b\b\u0000\u0010\"*\u00020#2\f\u0010'\u001a\b\u0012\u0004\u0012\u0002H\"0(¢\u0006\u0002\u0010)J$\u0010*\u001a\b\u0012\u0004\u0012\u0002H\"0+\"\b\b\u0000\u0010\"*\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\"0%J$\u0010*\u001a\b\u0012\u0004\u0012\u0002H\"0+\"\b\b\u0000\u0010\"*\u00020#2\f\u0010'\u001a\b\u0012\u0004\u0012\u0002H\"0(J\u000e\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020#J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u00020\u00192\u0006\u0010-\u001a\u00020#R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016¨\u00062"}, d2 = {"Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationAppDelegate;", "", "()V", "carAppLifecycleOwner", "Lcom/mapbox/navigation/core/internal/lifecycle/CarAppLifecycleOwner;", "getCarAppLifecycleOwner", "()Lcom/mapbox/navigation/core/internal/lifecycle/CarAppLifecycleOwner;", "carAppLifecycleOwner$delegate", "Lkotlin/Lazy;", "isSetup", "", "()Z", "setSetup", "(Z)V", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner$delegate", "mapboxNavigationOwner", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationOwner;", "getMapboxNavigationOwner", "()Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationOwner;", "mapboxNavigationOwner$delegate", "attach", "", "attachAllActivities", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "current", "Lcom/mapbox/navigation/core/MapboxNavigation;", "detach", "disable", "getObserver", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "kClass", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "getObservers", "", "registerObserver", "mapboxNavigationObserver", "setup", "navigationOptionsProvider", "Lcom/mapbox/navigation/core/lifecycle/NavigationOptionsProvider;", "unregisterObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationAppDelegate {
    private boolean isSetup;

    /* JADX INFO: renamed from: mapboxNavigationOwner$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapboxNavigationOwner = LazyKt__LazyJVMKt.b(new Function0<MapboxNavigationOwner>() { // from class: com.mapbox.navigation.core.lifecycle.MapboxNavigationAppDelegate$mapboxNavigationOwner$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MapboxNavigationOwner invoke() {
            return new MapboxNavigationOwner();
        }
    });

    /* JADX INFO: renamed from: carAppLifecycleOwner$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carAppLifecycleOwner = LazyKt__LazyJVMKt.b(new Function0<CarAppLifecycleOwner>() { // from class: com.mapbox.navigation.core.lifecycle.MapboxNavigationAppDelegate$carAppLifecycleOwner$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CarAppLifecycleOwner invoke() {
            return new CarAppLifecycleOwner();
        }
    });

    /* JADX INFO: renamed from: lifecycleOwner$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lifecycleOwner = LazyKt__LazyJVMKt.b(new Function0<CarAppLifecycleOwner>() { // from class: com.mapbox.navigation.core.lifecycle.MapboxNavigationAppDelegate$lifecycleOwner$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CarAppLifecycleOwner invoke() {
            return this.this$0.getCarAppLifecycleOwner();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final CarAppLifecycleOwner getCarAppLifecycleOwner() {
        return (CarAppLifecycleOwner) this.carAppLifecycleOwner.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final MapboxNavigationOwner getMapboxNavigationOwner() {
        return (MapboxNavigationOwner) this.mapboxNavigationOwner.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    public final void attach(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.j(lifecycleOwner, "lifecycleOwner");
        getCarAppLifecycleOwner().attach(lifecycleOwner);
    }

    public final void attachAllActivities(@NotNull Application application) {
        Intrinsics.j(application, "application");
        getCarAppLifecycleOwner().attachAllActivities(application);
    }

    @Nullable
    public final MapboxNavigation current() {
        return getMapboxNavigationOwner().getMapboxNavigation();
    }

    public final void detach(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.j(lifecycleOwner, "lifecycleOwner");
        getCarAppLifecycleOwner().detach(lifecycleOwner);
    }

    public final void disable() {
        this.isSetup = false;
        getCarAppLifecycleOwner().getViewLifecycleRegistry().removeObserver(getMapboxNavigationOwner().getCarAppLifecycleObserver());
        getMapboxNavigationOwner().disable();
    }

    @NotNull
    public final LifecycleOwner getLifecycleOwner() {
        return (LifecycleOwner) this.lifecycleOwner.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public final <T extends MapboxNavigationObserver> T getObserver(@NotNull Class<T> clazz) throws IllegalStateException {
        Intrinsics.j(clazz, "clazz");
        return (T) getMapboxNavigationOwner().getObserver(clazz);
    }

    @NotNull
    public final <T extends MapboxNavigationObserver> List<T> getObservers(@NotNull Class<T> clazz) {
        Intrinsics.j(clazz, "clazz");
        return getMapboxNavigationOwner().getObservers(clazz);
    }

    /* JADX INFO: renamed from: isSetup, reason: from getter */
    public final boolean getIsSetup() {
        return this.isSetup;
    }

    public final void registerObserver(@NotNull MapboxNavigationObserver mapboxNavigationObserver) {
        Intrinsics.j(mapboxNavigationObserver, "mapboxNavigationObserver");
        getMapboxNavigationOwner().register(mapboxNavigationObserver);
    }

    public final void setSetup(boolean z6) {
        this.isSetup = z6;
    }

    @NotNull
    public final MapboxNavigationAppDelegate setup(@NotNull NavigationOptionsProvider navigationOptionsProvider) {
        Intrinsics.j(navigationOptionsProvider, "navigationOptionsProvider");
        if (getCarAppLifecycleOwner().isConfigurationChanging()) {
            return this;
        }
        if (getIsSetup()) {
            disable();
        }
        getMapboxNavigationOwner().setup(navigationOptionsProvider);
        getCarAppLifecycleOwner().getViewLifecycleRegistry().addObserver(getMapboxNavigationOwner().getCarAppLifecycleObserver());
        setSetup(true);
        return this;
    }

    public final void unregisterObserver(@NotNull MapboxNavigationObserver mapboxNavigationObserver) {
        Intrinsics.j(mapboxNavigationObserver, "mapboxNavigationObserver");
        getMapboxNavigationOwner().unregister(mapboxNavigationObserver);
    }

    @NotNull
    public final <T extends MapboxNavigationObserver> T getObserver(@NotNull KClass<T> kClass) throws IllegalStateException {
        Intrinsics.j(kClass, "kClass");
        return (T) getMapboxNavigationOwner().getObserver(kClass);
    }

    @NotNull
    public final <T extends MapboxNavigationObserver> List<T> getObservers(@NotNull KClass<T> kClass) {
        Intrinsics.j(kClass, "kClass");
        return getMapboxNavigationOwner().getObservers(kClass);
    }
}
