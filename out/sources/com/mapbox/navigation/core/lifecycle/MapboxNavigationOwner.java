package com.mapbox.navigation.core.lifecycle;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.MapboxNavigationProvider;
import com.mapbox.navigation.utils.internal.DefaultLifecycleObserver;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.m;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u0011\u001a\u00020\u0012J#\u0010\u0013\u001a\u0002H\u0014\"\b\b\u0000\u0010\u0014*\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0016¢\u0006\u0002\u0010\u0017J#\u0010\u0013\u001a\u0002H\u0014\"\b\b\u0000\u0010\u0014*\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0018¢\u0006\u0002\u0010\u0019J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001b\"\b\b\u0000\u0010\u0014*\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0016J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001b\"\b\b\u0000\u0010\u0014*\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0018J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u000fJ\u000e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationOwner;", "", "()V", "attached", "", "carAppLifecycleObserver", "Lcom/mapbox/navigation/utils/internal/DefaultLifecycleObserver;", "getCarAppLifecycleObserver$libnavigation_core_release", "()Lcom/mapbox/navigation/utils/internal/DefaultLifecycleObserver;", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "navigationOptionsProvider", "Lcom/mapbox/navigation/core/lifecycle/NavigationOptionsProvider;", "services", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "current", "disable", "", "getObserver", ExifInterface.GPS_DIRECTION_TRUE, "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "getObservers", "", "register", "mapboxNavigationObserver", "setup", "unregister", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationOwner {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "MapboxNavigationOwner";
    private boolean attached;

    @Nullable
    private MapboxNavigation mapboxNavigation;
    private NavigationOptionsProvider navigationOptionsProvider;

    @NotNull
    private final CopyOnWriteArraySet<MapboxNavigationObserver> services = new CopyOnWriteArraySet<>();

    @NotNull
    private final DefaultLifecycleObserver carAppLifecycleObserver = new DefaultLifecycleObserver() { // from class: com.mapbox.navigation.core.lifecycle.MapboxNavigationOwner$carAppLifecycleObserver$1
        @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
        public void onStart(@NotNull LifecycleOwner owner) {
            Intrinsics.j(owner, "owner");
            LoggerProviderKt.logI("onStart", "MapboxNavigationOwner");
            if (!(!MapboxNavigationProvider.isCreated())) {
                throw new IllegalStateException("MapboxNavigation should only be created by the MapboxNavigationOwner".toString());
            }
            NavigationOptionsProvider navigationOptionsProvider = this.this$0.navigationOptionsProvider;
            if (navigationOptionsProvider == null) {
                Intrinsics.B("navigationOptionsProvider");
                navigationOptionsProvider = null;
            }
            MapboxNavigation mapboxNavigationCreate = MapboxNavigationProvider.create(navigationOptionsProvider.createNavigationOptions());
            this.this$0.mapboxNavigation = mapboxNavigationCreate;
            this.this$0.attached = true;
            Iterator it = this.this$0.services.iterator();
            while (it.hasNext()) {
                ((MapboxNavigationObserver) it.next()).onAttached(mapboxNavigationCreate);
            }
        }

        @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
        public void onStop(@NotNull LifecycleOwner owner) {
            Intrinsics.j(owner, "owner");
            LoggerProviderKt.logI("onStop", "MapboxNavigationOwner");
            this.this$0.attached = false;
            CopyOnWriteArraySet<MapboxNavigationObserver> copyOnWriteArraySet = this.this$0.services;
            MapboxNavigationOwner mapboxNavigationOwner = this.this$0;
            for (MapboxNavigationObserver mapboxNavigationObserver : copyOnWriteArraySet) {
                MapboxNavigation mapboxNavigation = mapboxNavigationOwner.mapboxNavigation;
                Intrinsics.g(mapboxNavigation);
                mapboxNavigationObserver.onDetached(mapboxNavigation);
            }
            MapboxNavigationProvider.destroy();
            this.this$0.mapboxNavigation = null;
        }
    };

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationOwner$Companion;", "", "()V", "LOG_CATEGORY", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Nullable
    /* JADX INFO: renamed from: current, reason: from getter */
    public final MapboxNavigation getMapboxNavigation() {
        return this.mapboxNavigation;
    }

    public final void disable() {
        if (this.attached) {
            this.attached = false;
            for (MapboxNavigationObserver mapboxNavigationObserver : this.services) {
                MapboxNavigation mapboxNavigation = this.mapboxNavigation;
                Intrinsics.g(mapboxNavigation);
                mapboxNavigationObserver.onDetached(mapboxNavigation);
            }
            MapboxNavigationProvider.destroy();
            this.mapboxNavigation = null;
            LoggerProviderKt.logI("disabled " + this.services.size() + " observers", LOG_CATEGORY);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getCarAppLifecycleObserver$libnavigation_core_release, reason: from getter */
    public final DefaultLifecycleObserver getCarAppLifecycleObserver() {
        return this.carAppLifecycleObserver;
    }

    @NotNull
    public final <T extends MapboxNavigationObserver> T getObserver(@NotNull KClass<T> clazz) throws IllegalStateException {
        Intrinsics.j(clazz, "clazz");
        return (T) getObserver(JvmClassMappingKt.b(clazz));
    }

    @NotNull
    public final <T extends MapboxNavigationObserver> List<T> getObservers(@NotNull KClass<T> clazz) {
        Intrinsics.j(clazz, "clazz");
        return getObservers(JvmClassMappingKt.b(clazz));
    }

    @NotNull
    public final MapboxNavigationOwner register(@NotNull MapboxNavigationObserver mapboxNavigationObserver) {
        MapboxNavigation mapboxNavigation;
        Intrinsics.j(mapboxNavigationObserver, "mapboxNavigationObserver");
        if (this.services.add(mapboxNavigationObserver) && (mapboxNavigation = this.mapboxNavigation) != null) {
            mapboxNavigationObserver.onAttached(mapboxNavigation);
        }
        return this;
    }

    public final void setup(@NotNull NavigationOptionsProvider navigationOptionsProvider) {
        Intrinsics.j(navigationOptionsProvider, "navigationOptionsProvider");
        this.navigationOptionsProvider = navigationOptionsProvider;
    }

    public final void unregister(@NotNull MapboxNavigationObserver mapboxNavigationObserver) {
        MapboxNavigation mapboxNavigation;
        Intrinsics.j(mapboxNavigationObserver, "mapboxNavigationObserver");
        if (!this.services.remove(mapboxNavigationObserver) || (mapboxNavigation = this.mapboxNavigation) == null) {
            return;
        }
        mapboxNavigationObserver.onDetached(mapboxNavigation);
    }

    @NotNull
    public final <T extends MapboxNavigationObserver> T getObserver(@NotNull Class<T> clazz) throws IllegalStateException {
        Intrinsics.j(clazz, "clazz");
        T t6 = (T) CollectionsKt___CollectionsKt.i0(getObservers(clazz));
        if (t6 != null) {
            return t6;
        }
        throw new IllegalStateException(("Class " + ((Object) clazz.getSimpleName()) + " is not been registered to MapboxNavigationApp").toString());
    }

    @NotNull
    public final <T extends MapboxNavigationObserver> List<T> getObservers(@NotNull Class<T> clazz) {
        Intrinsics.j(clazz, "clazz");
        return m.S(this.services, clazz);
    }
}
