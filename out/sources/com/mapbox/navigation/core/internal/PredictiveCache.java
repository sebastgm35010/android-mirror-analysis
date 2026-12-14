package com.mapbox.navigation.core.internal;

import com.mapbox.common.TileStore;
import com.mapbox.common.TilesetDescriptor;
import com.mapbox.navigation.base.options.PredictiveCacheLocationOptions;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.PredictiveCache;
import com.mapbox.navigation.navigator.internal.NativeNavigatorRecreationObserver;
import com.mapbox.navigator.PredictiveCacheController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001c\u001a\u00020\u001dJ(\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0016H\u0007J0\u0010#\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00152\u0018\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\b0\u0007J\u000e\u0010%\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u0016J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\u001f\u001a\u00020\u0001H\u0007J\u000e\u0010'\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0001J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0001H\u0007J\u0018\u0010)\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u000eH\u0007R2\u0010\u0005\u001a \u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR,\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u00060\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0014\u001a,\u0012\u0004\u0012\u00020\u0001\u0012\"\u0012 \u0012\u0004\u0012\u00020\u0015\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\b0\u00070\b0\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR8\u0010\u0018\u001a&\u0012\u0004\u0012\u00020\u0001\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\b0\u00060\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006*"}, d2 = {"Lcom/mapbox/navigation/core/internal/PredictiveCache;", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "cachedMapsPredictiveCacheControllers", "", "", "Lkotlin/Pair;", "Lcom/mapbox/common/TilesetDescriptor;", "Lcom/mapbox/navigator/PredictiveCacheController;", "getCachedMapsPredictiveCacheControllers$libnavigation_core_release", "()Ljava/util/Map;", "cachedMapsPredictiveCacheControllersTileVariant", "", "getCachedMapsPredictiveCacheControllersTileVariant$libnavigation_core_release", "cachedNavigationPredictiveCacheControllers", "", "getCachedNavigationPredictiveCacheControllers$libnavigation_core_release", "()Ljava/util/Set;", "mapsPredictiveCacheLocationOptions", "Lcom/mapbox/common/TileStore;", "Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "getMapsPredictiveCacheLocationOptions$libnavigation_core_release", "mapsPredictiveCacheLocationOptionsTileVariant", "getMapsPredictiveCacheLocationOptionsTileVariant$libnavigation_core_release", "navPredictiveCacheLocationOptions", "getNavPredictiveCacheLocationOptions$libnavigation_core_release", "clean", "", "createMapsController", "mapboxMap", "tileStore", "tileVariant", "predictiveCacheLocationOptions", "createMapsControllers", "descriptorsAndOptions", "createNavigationController", "currentMapsPredictiveCacheControllers", "removeAllMapControllersFromDescriptors", "removeAllMapControllersFromTileVariants", "removeMapControllers", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PredictiveCache {

    @NotNull
    private final Map<Object, List<Pair<TilesetDescriptor, PredictiveCacheController>>> cachedMapsPredictiveCacheControllers;

    @NotNull
    private final Map<Object, Map<String, PredictiveCacheController>> cachedMapsPredictiveCacheControllersTileVariant;

    @NotNull
    private final Set<PredictiveCacheController> cachedNavigationPredictiveCacheControllers;

    @NotNull
    private final MapboxNavigation mapboxNavigation;

    @NotNull
    private final Map<Object, Pair<TileStore, List<Pair<TilesetDescriptor, PredictiveCacheLocationOptions>>>> mapsPredictiveCacheLocationOptions;

    @NotNull
    private final Map<Object, Map<String, Pair<TileStore, PredictiveCacheLocationOptions>>> mapsPredictiveCacheLocationOptionsTileVariant;

    @NotNull
    private final Set<PredictiveCacheLocationOptions> navPredictiveCacheLocationOptions;

    public PredictiveCache(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        this.mapboxNavigation = mapboxNavigation;
        this.cachedNavigationPredictiveCacheControllers = new LinkedHashSet();
        this.cachedMapsPredictiveCacheControllers = new LinkedHashMap();
        this.cachedMapsPredictiveCacheControllersTileVariant = new LinkedHashMap();
        this.navPredictiveCacheLocationOptions = new LinkedHashSet();
        this.mapsPredictiveCacheLocationOptions = new LinkedHashMap();
        this.mapsPredictiveCacheLocationOptionsTileVariant = new LinkedHashMap();
        mapboxNavigation.getNavigator$libnavigation_core_release().setNativeNavigatorRecreationObserver(new NativeNavigatorRecreationObserver() { // from class: s.a
            @Override // com.mapbox.navigation.navigator.internal.NativeNavigatorRecreationObserver
            public final void onNativeNavigatorRecreated() {
                PredictiveCache.m1996_init_$lambda5(this.f60141a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-5, reason: not valid java name */
    public static final void m1996_init_$lambda5(PredictiveCache this$0) {
        Intrinsics.j(this$0, "this$0");
        Set setW0 = CollectionsKt___CollectionsKt.W0(this$0.getNavPredictiveCacheLocationOptions$libnavigation_core_release());
        Map mapU = t.u(this$0.getMapsPredictiveCacheLocationOptions$libnavigation_core_release());
        Map mapU2 = t.u(this$0.getMapsPredictiveCacheLocationOptionsTileVariant$libnavigation_core_release());
        this$0.clean();
        Iterator it = setW0.iterator();
        while (it.hasNext()) {
            this$0.createNavigationController((PredictiveCacheLocationOptions) it.next());
        }
        for (Map.Entry entry : mapU.entrySet()) {
            Pair pair = (Pair) entry.getValue();
            this$0.createMapsControllers(entry.getKey(), (TileStore) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), (List) pair.getSecond());
        }
        for (Map.Entry entry2 : mapU2.entrySet()) {
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                this$0.createMapsController(entry2.getKey(), (TileStore) ((Pair) entry3.getValue()).h(), (String) entry3.getKey(), (PredictiveCacheLocationOptions) ((Pair) entry3.getValue()).i());
            }
        }
    }

    public final void clean() {
        this.cachedNavigationPredictiveCacheControllers.clear();
        this.cachedMapsPredictiveCacheControllers.clear();
        this.cachedMapsPredictiveCacheControllersTileVariant.clear();
        this.navPredictiveCacheLocationOptions.clear();
        this.mapsPredictiveCacheLocationOptions.clear();
        this.mapsPredictiveCacheLocationOptionsTileVariant.clear();
    }

    @Deprecated(message = "Use createMapsControllers(mapboxMap, tileStore, descriptorsAndOptions) instead.")
    public final void createMapsController(@NotNull Object mapboxMap, @NotNull TileStore tileStore, @NotNull String tileVariant, @NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(tileStore, "tileStore");
        Intrinsics.j(tileVariant, "tileVariant");
        Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
        PredictiveCacheController predictiveCacheControllerCreateMapsPredictiveCacheControllerTileVariant = this.mapboxNavigation.getNavigator$libnavigation_core_release().createMapsPredictiveCacheControllerTileVariant(tileStore, tileVariant, predictiveCacheLocationOptions);
        Map<String, PredictiveCacheController> linkedHashMap = this.cachedMapsPredictiveCacheControllersTileVariant.get(mapboxMap);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put(tileVariant, predictiveCacheControllerCreateMapsPredictiveCacheControllerTileVariant);
        this.cachedMapsPredictiveCacheControllersTileVariant.put(mapboxMap, linkedHashMap);
        Map<String, Pair<TileStore, PredictiveCacheLocationOptions>> linkedHashMap2 = this.mapsPredictiveCacheLocationOptionsTileVariant.get(mapboxMap);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        linkedHashMap2.put(tileVariant, new Pair<>(tileStore, predictiveCacheLocationOptions));
        this.mapsPredictiveCacheLocationOptionsTileVariant.put(mapboxMap, linkedHashMap2);
    }

    public final void createMapsControllers(@NotNull Object mapboxMap, @NotNull TileStore tileStore, @NotNull List<? extends Pair<? extends TilesetDescriptor, PredictiveCacheLocationOptions>> descriptorsAndOptions) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(tileStore, "tileStore");
        Intrinsics.j(descriptorsAndOptions, "descriptorsAndOptions");
        List<? extends Pair<? extends TilesetDescriptor, PredictiveCacheLocationOptions>> list = descriptorsAndOptions;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(TuplesKt.a(pair.h(), this.mapboxNavigation.getNavigator$libnavigation_core_release().createMapsPredictiveCacheController(tileStore, (TilesetDescriptor) pair.h(), (PredictiveCacheLocationOptions) pair.i())));
        }
        this.cachedMapsPredictiveCacheControllers.put(mapboxMap, arrayList);
        this.mapsPredictiveCacheLocationOptions.put(mapboxMap, TuplesKt.a(tileStore, descriptorsAndOptions));
    }

    public final void createNavigationController(@NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions) {
        Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
        this.navPredictiveCacheLocationOptions.add(predictiveCacheLocationOptions);
        this.cachedNavigationPredictiveCacheControllers.add(this.mapboxNavigation.getNavigator$libnavigation_core_release().createNavigationPredictiveCacheController(predictiveCacheLocationOptions));
    }

    @Deprecated(message = "Will be removed with other TileVariant logic")
    @NotNull
    public final List<String> currentMapsPredictiveCacheControllers(@NotNull Object mapboxMap) {
        Set<String> setKeySet;
        Intrinsics.j(mapboxMap, "mapboxMap");
        Map<String, PredictiveCacheController> map = this.cachedMapsPredictiveCacheControllersTileVariant.get(mapboxMap);
        List<String> listS0 = null;
        if (map != null && (setKeySet = map.keySet()) != null) {
            listS0 = CollectionsKt___CollectionsKt.S0(setKeySet);
        }
        return listS0 == null ? f.k() : listS0;
    }

    @NotNull
    public final Map<Object, List<Pair<TilesetDescriptor, PredictiveCacheController>>> getCachedMapsPredictiveCacheControllers$libnavigation_core_release() {
        return this.cachedMapsPredictiveCacheControllers;
    }

    @NotNull
    public final Map<Object, Map<String, PredictiveCacheController>> getCachedMapsPredictiveCacheControllersTileVariant$libnavigation_core_release() {
        return this.cachedMapsPredictiveCacheControllersTileVariant;
    }

    @NotNull
    public final Set<PredictiveCacheController> getCachedNavigationPredictiveCacheControllers$libnavigation_core_release() {
        return this.cachedNavigationPredictiveCacheControllers;
    }

    @NotNull
    public final Map<Object, Pair<TileStore, List<Pair<TilesetDescriptor, PredictiveCacheLocationOptions>>>> getMapsPredictiveCacheLocationOptions$libnavigation_core_release() {
        return this.mapsPredictiveCacheLocationOptions;
    }

    @NotNull
    public final Map<Object, Map<String, Pair<TileStore, PredictiveCacheLocationOptions>>> getMapsPredictiveCacheLocationOptionsTileVariant$libnavigation_core_release() {
        return this.mapsPredictiveCacheLocationOptionsTileVariant;
    }

    @NotNull
    public final Set<PredictiveCacheLocationOptions> getNavPredictiveCacheLocationOptions$libnavigation_core_release() {
        return this.navPredictiveCacheLocationOptions;
    }

    public final void removeAllMapControllersFromDescriptors(@NotNull Object mapboxMap) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        this.cachedMapsPredictiveCacheControllers.remove(mapboxMap);
        this.mapsPredictiveCacheLocationOptions.remove(mapboxMap);
    }

    @Deprecated(message = "Will be removed with other TileVariant logic")
    public final void removeAllMapControllersFromTileVariants(@NotNull Object mapboxMap) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        this.cachedMapsPredictiveCacheControllersTileVariant.remove(mapboxMap);
        this.mapsPredictiveCacheLocationOptionsTileVariant.remove(mapboxMap);
    }

    @Deprecated(message = "Will be removed with other TileVariant logic")
    public final void removeMapControllers(@NotNull Object mapboxMap, @NotNull String tileVariant) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(tileVariant, "tileVariant");
        Map<String, PredictiveCacheController> map = this.cachedMapsPredictiveCacheControllersTileVariant.get(mapboxMap);
        if (map != null) {
            map.remove(tileVariant);
            if (map.isEmpty()) {
                getCachedMapsPredictiveCacheControllersTileVariant$libnavigation_core_release().remove(mapboxMap);
            }
        }
        Map<String, Pair<TileStore, PredictiveCacheLocationOptions>> map2 = this.mapsPredictiveCacheLocationOptionsTileVariant.get(mapboxMap);
        if (map2 == null) {
            return;
        }
        map2.remove(tileVariant);
        if (map2.isEmpty()) {
            getMapsPredictiveCacheLocationOptionsTileVariant$libnavigation_core_release().remove(mapboxMap);
        }
    }
}
