package com.mapbox.navigation.core.lifecycle;

import androidx.lifecycle.LifecycleOwner;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.utils.internal.DefaultLifecycleObserver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u000f\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BC\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0096\u0002R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/lifecycle/RequireMapboxNavigationDelegate;", "Lkotlin/properties/ReadOnlyProperty;", "", "Lcom/mapbox/navigation/core/MapboxNavigation;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "onCreatedObserver", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "onStartedObserver", "onResumedObserver", "onInitialize", "Lkotlin/Function0;", "", "(Landroidx/lifecycle/LifecycleOwner;Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;Lkotlin/jvm/functions/Function0;)V", "lifecycleObserver", "com/mapbox/navigation/core/lifecycle/RequireMapboxNavigationDelegate$lifecycleObserver$1", "Lcom/mapbox/navigation/core/lifecycle/RequireMapboxNavigationDelegate$lifecycleObserver$1;", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RequireMapboxNavigationDelegate implements ReadOnlyProperty<Object, MapboxNavigation> {

    @NotNull
    private final RequireMapboxNavigationDelegate$lifecycleObserver$1 lifecycleObserver;

    @Nullable
    private final MapboxNavigationObserver onCreatedObserver;

    @Nullable
    private final Function0<Unit> onInitialize;

    @Nullable
    private final MapboxNavigationObserver onResumedObserver;

    @Nullable
    private final MapboxNavigationObserver onStartedObserver;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.lifecycle.LifecycleObserver, com.mapbox.navigation.core.lifecycle.RequireMapboxNavigationDelegate$lifecycleObserver$1] */
    public RequireMapboxNavigationDelegate(@NotNull LifecycleOwner lifecycleOwner, @Nullable MapboxNavigationObserver mapboxNavigationObserver, @Nullable MapboxNavigationObserver mapboxNavigationObserver2, @Nullable MapboxNavigationObserver mapboxNavigationObserver3, @Nullable Function0<Unit> function0) {
        Intrinsics.j(lifecycleOwner, "lifecycleOwner");
        this.onCreatedObserver = mapboxNavigationObserver;
        this.onStartedObserver = mapboxNavigationObserver2;
        this.onResumedObserver = mapboxNavigationObserver3;
        this.onInitialize = function0;
        ?? r6 = new DefaultLifecycleObserver() { // from class: com.mapbox.navigation.core.lifecycle.RequireMapboxNavigationDelegate$lifecycleObserver$1
            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onCreate(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                Function0 function1 = this.this$0.onInitialize;
                if (function1 != null) {
                    function1.invoke();
                }
                MapboxNavigationObserver mapboxNavigationObserver4 = this.this$0.onCreatedObserver;
                if (mapboxNavigationObserver4 == null) {
                    return;
                }
                MapboxNavigationApp.registerObserver(mapboxNavigationObserver4);
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onDestroy(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                MapboxNavigationObserver mapboxNavigationObserver4 = this.this$0.onCreatedObserver;
                if (mapboxNavigationObserver4 == null) {
                    return;
                }
                MapboxNavigationApp.unregisterObserver(mapboxNavigationObserver4);
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onPause(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                MapboxNavigationObserver mapboxNavigationObserver4 = this.this$0.onResumedObserver;
                if (mapboxNavigationObserver4 == null) {
                    return;
                }
                MapboxNavigationApp.unregisterObserver(mapboxNavigationObserver4);
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onResume(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                MapboxNavigationObserver mapboxNavigationObserver4 = this.this$0.onResumedObserver;
                if (mapboxNavigationObserver4 == null) {
                    return;
                }
                MapboxNavigationApp.registerObserver(mapboxNavigationObserver4);
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onStart(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                MapboxNavigationObserver mapboxNavigationObserver4 = this.this$0.onStartedObserver;
                if (mapboxNavigationObserver4 == null) {
                    return;
                }
                MapboxNavigationApp.registerObserver(mapboxNavigationObserver4);
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onStop(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                MapboxNavigationObserver mapboxNavigationObserver4 = this.this$0.onStartedObserver;
                if (mapboxNavigationObserver4 == null) {
                    return;
                }
                MapboxNavigationApp.unregisterObserver(mapboxNavigationObserver4);
            }
        };
        this.lifecycleObserver = r6;
        MapboxNavigationApp.attach(lifecycleOwner);
        lifecycleOwner.getViewLifecycleRegistry().addObserver(r6);
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
        return getValue(obj, (KProperty<?>) kProperty);
    }

    @Override // kotlin.properties.ReadOnlyProperty
    @NotNull
    public MapboxNavigation getValue(@NotNull Object thisRef, @NotNull KProperty<?> property) {
        Intrinsics.j(thisRef, "thisRef");
        Intrinsics.j(property, "property");
        MapboxNavigation mapboxNavigationCurrent = MapboxNavigationApp.current();
        if (mapboxNavigationCurrent != null) {
            return mapboxNavigationCurrent;
        }
        throw new IllegalStateException("MapboxNavigation cannot be null. Ensure that MapboxNavigationApp is setup and an attached lifecycle is at least CREATED.".toString());
    }

    public /* synthetic */ RequireMapboxNavigationDelegate(LifecycleOwner lifecycleOwner, MapboxNavigationObserver mapboxNavigationObserver, MapboxNavigationObserver mapboxNavigationObserver2, MapboxNavigationObserver mapboxNavigationObserver3, Function0 function0, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(lifecycleOwner, (i7 & 2) != 0 ? null : mapboxNavigationObserver, (i7 & 4) != 0 ? null : mapboxNavigationObserver2, (i7 & 8) != 0 ? null : mapboxNavigationObserver3, (i7 & 16) != 0 ? null : function0);
    }
}
