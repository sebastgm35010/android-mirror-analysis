package com.mapbox.navigation.ui.maps;

import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.common.TileStore;
import com.mapbox.common.TilesetDescriptor;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.OfflineManagerInterface;
import com.mapbox.maps.Style;
import com.mapbox.maps.StyleObjectInfo;
import com.mapbox.maps.TilesetDescriptorOptions;
import com.mapbox.maps.extension.observable.eventdata.StyleLoadedEventData;
import com.mapbox.maps.plugin.delegates.listeners.OnStyleLoadedListener;
import com.mapbox.navigation.base.options.PredictiveCacheLocationOptions;
import com.mapbox.navigation.base.options.PredictiveCacheMapsOptions;
import com.mapbox.navigation.base.options.PredictiveCacheNavigationOptions;
import com.mapbox.navigation.base.options.PredictiveCacheOptions;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.MapboxNavigationProvider;
import com.mapbox.navigation.core.internal.PredictiveCache;
import com.mapbox.navigation.ui.maps.internal.offline.OfflineManagerProvider;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007B\u001d\b\u0017\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fB'\b\u0017\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eB\u0017\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00142\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0007J \u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#H\u0002J*\u0010$\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010%\u001a\u00020&2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0007J\u0012\u0010(\u001a\u00020\u001b2\b\u0010)\u001a\u0004\u0018\u00010\u001fH\u0002J\u0006\u0010*\u001a\u00020\u001bJ\u000e\u0010+\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0014J2\u0010,\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001b0.H\u0002J4\u0010/\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00142\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020#H\u0002R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/mapbox/navigation/ui/maps/PredictiveCacheController;", "", "predictiveCacheOptions", "Lcom/mapbox/navigation/base/options/PredictiveCacheOptions;", "(Lcom/mapbox/navigation/base/options/PredictiveCacheOptions;)V", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "(Lcom/mapbox/navigation/core/MapboxNavigation;Lcom/mapbox/navigation/base/options/PredictiveCacheOptions;)V", "predictiveCacheLocationOptions", "Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "predictiveCacheControllerErrorHandler", "Lcom/mapbox/navigation/ui/maps/PredictiveCacheControllerErrorHandler;", "(Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;Lcom/mapbox/navigation/ui/maps/PredictiveCacheControllerErrorHandler;)V", "predictiveCacheGuidanceLocationOptions", "(Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;Lcom/mapbox/navigation/ui/maps/PredictiveCacheControllerErrorHandler;)V", "predictiveCache", "Lcom/mapbox/navigation/core/internal/PredictiveCache;", "(Lcom/mapbox/navigation/base/options/PredictiveCacheOptions;Lcom/mapbox/navigation/core/internal/PredictiveCache;)V", "mapListeners", "", "Lcom/mapbox/maps/MapboxMap;", "Lcom/mapbox/maps/plugin/delegates/listeners/OnStyleLoadedListener;", "getPredictiveCacheControllerErrorHandler", "()Lcom/mapbox/navigation/ui/maps/PredictiveCacheControllerErrorHandler;", "setPredictiveCacheControllerErrorHandler", "(Lcom/mapbox/navigation/ui/maps/PredictiveCacheControllerErrorHandler;)V", "createMapControllers", "", "map", "sourceIdsToCache", "", "", "createMapsController", "styleURI", "tileStore", "Lcom/mapbox/common/TileStore;", "createStyleMapControllers", "cacheCurrentMapStyle", "", "styles", "handleError", "error", "onDestroy", "removeMapControllers", "traverseMapSources", "fn", "Lkotlin/Function1;", "updateMapsControllers", "currentMapSources", "attachedMapSources", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class PredictiveCacheController {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private Map<MapboxMap, OnStyleLoadedListener> mapListeners;

    @NotNull
    private final PredictiveCache predictiveCache;

    @Nullable
    private volatile PredictiveCacheControllerErrorHandler predictiveCacheControllerErrorHandler;

    @NotNull
    private final PredictiveCacheOptions predictiveCacheOptions;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/maps/PredictiveCacheController$Companion;", "", "()V", "tryToRetrieveMapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MapboxNavigation tryToRetrieveMapboxNavigation() {
            if (MapboxNavigationProvider.isCreated()) {
                return MapboxNavigationProvider.retrieve();
            }
            throw new IllegalStateException("Instantiate MapboxNavigation first".toString());
        }

        private Companion() {
        }
    }

    @Deprecated(message = "This constructor is deprecated", replaceWith = @ReplaceWith(expression = "PredictiveCacheController(MapboxNavigation, PredictiveCacheOptions)", imports = {}))
    @JvmOverloads
    public PredictiveCacheController() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void createMapControllers$default(PredictiveCacheController predictiveCacheController, MapboxMap mapboxMap, List list, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            list = kotlin.collections.f.k();
        }
        predictiveCacheController.createMapControllers(mapboxMap, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createMapControllers$lambda-4, reason: not valid java name */
    public static final void m2099createMapControllers$lambda4(PredictiveCacheController this$0, MapboxMap map, List sourceIdsToCache, TileStore tileStore, StyleLoadedEventData it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(map, "$map");
        Intrinsics.j(sourceIdsToCache, "$sourceIdsToCache");
        Intrinsics.j(it, "it");
        final ArrayList arrayList = new ArrayList();
        this$0.traverseMapSources(map, sourceIdsToCache, new Function1<String, Unit>() { // from class: com.mapbox.navigation.ui.maps.PredictiveCacheController$createMapControllers$onStyleLoadedListener$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull String tileVariant) {
                Intrinsics.j(tileVariant, "tileVariant");
                arrayList.add(tileVariant);
            }
        });
        this$0.updateMapsControllers(map, arrayList, this$0.predictiveCache.currentMapsPredictiveCacheControllers(map), tileStore);
    }

    private final void createMapsController(String styleURI, MapboxMap map, TileStore tileStore) {
        OfflineManagerInterface offlineManagerInterfaceProvideOfflineManager = OfflineManagerProvider.INSTANCE.provideOfflineManager(map.getResourceOptions());
        if (!m.I(styleURI, "mapbox://", false, 2, null)) {
            handleError(kotlin.text.f.f("\n                    Style URI: \"" + styleURI + "\" does not start with \"mapbox://\".\n                    Only styles hosted on Mapbox Services are supported.\n                "));
            return;
        }
        List<PredictiveCacheMapsOptions> predictiveCacheMapsOptionsList = this.predictiveCacheOptions.getPredictiveCacheMapsOptionsList();
        ArrayList arrayList = new ArrayList(g.v(predictiveCacheMapsOptionsList, 10));
        for (PredictiveCacheMapsOptions predictiveCacheMapsOptions : predictiveCacheMapsOptionsList) {
            TilesetDescriptor tilesetDescriptorCreateTilesetDescriptor = offlineManagerInterfaceProvideOfflineManager.createTilesetDescriptor(new TilesetDescriptorOptions.Builder().styleURI(styleURI).minZoom(predictiveCacheMapsOptions.getMinZoom()).maxZoom(predictiveCacheMapsOptions.getMaxZoom()).build());
            Intrinsics.i(tilesetDescriptorCreateTilesetDescriptor, "offlineManager.createTil…riptor(descriptorOptions)");
            arrayList.add(TuplesKt.a(tilesetDescriptorCreateTilesetDescriptor, predictiveCacheMapsOptions.getPredictiveCacheLocationOptions()));
        }
        this.predictiveCache.createMapsControllers(map, tileStore, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void createStyleMapControllers$default(PredictiveCacheController predictiveCacheController, MapboxMap mapboxMap, boolean z6, List list, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = true;
        }
        if ((i7 & 4) != 0) {
            list = kotlin.collections.f.k();
        }
        predictiveCacheController.createStyleMapControllers(mapboxMap, z6, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createStyleMapControllers$lambda-8, reason: not valid java name */
    public static final void m2100createStyleMapControllers$lambda8(boolean z6, MapboxMap map, PredictiveCacheController this$0, TileStore tileStore, StyleLoadedEventData it) {
        Style style;
        String styleURI;
        Intrinsics.j(map, "$map");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        if (!z6 || (style = map.getStyle()) == null || (styleURI = style.getStyleURI()) == null) {
            return;
        }
        this$0.createMapsController(styleURI, map, tileStore);
    }

    private final void handleError(String error) {
        LoggerProviderKt.logE(error == null ? com.google.maps.android.BuildConfig.TRAVIS : error, "PredictiveCacheController");
        PredictiveCacheControllerErrorHandler predictiveCacheControllerErrorHandler = this.predictiveCacheControllerErrorHandler;
        if (predictiveCacheControllerErrorHandler == null) {
            return;
        }
        predictiveCacheControllerErrorHandler.onError(error);
    }

    private final void traverseMapSources(MapboxMap map, List<String> sourceIdsToCache, Function1<? super String, Unit> fn) {
        List<StyleObjectInfo> styleSources;
        List arrayList;
        List<String> arrayList2 = sourceIdsToCache;
        if (arrayList2.isEmpty()) {
            Style style = map.getStyle();
            if (style == null || (styleSources = style.getStyleSources()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj : styleSources) {
                    StyleObjectInfo styleObjectInfo = (StyleObjectInfo) obj;
                    if (Intrinsics.e(styleObjectInfo.getType(), "vector") || Intrinsics.e(styleObjectInfo.getType(), "raster")) {
                        arrayList.add(obj);
                    }
                }
            }
            if (arrayList == null) {
                arrayList = kotlin.collections.f.k();
            }
            List list = arrayList;
            arrayList2 = new ArrayList(g.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((StyleObjectInfo) it.next()).getId());
            }
        }
        for (String str : arrayList2) {
            Style style2 = map.getStyle();
            Expected<String, Value> styleSourceProperties = style2 == null ? null : style2.getStyleSourceProperties(str);
            if (styleSourceProperties != null) {
                if (styleSourceProperties.isError()) {
                    handleError(styleSourceProperties.getError());
                } else {
                    Value value = styleSourceProperties.getValue();
                    Intrinsics.g(value);
                    Object contents = value.getContents();
                    if (contents == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
                    }
                    String strValueOf = String.valueOf(((HashMap) contents).get("url"));
                    if (m.I(strValueOf, "mapbox://", false, 2, null)) {
                        fn.invoke(StringsKt__StringsKt.u0(strValueOf, "mapbox://"));
                    } else {
                        handleError(kotlin.text.f.f("\n                                Source URL: \"" + strValueOf + "\" does not start with \"mapbox://\".\n                                Only sources hosted on Mapbox Services are supported.\n                            "));
                    }
                }
            }
        }
    }

    private final void updateMapsControllers(MapboxMap map, List<String> currentMapSources, List<String> attachedMapSources, TileStore tileStore) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : attachedMapSources) {
            if (!currentMapSources.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.predictiveCache.removeMapControllers(map, (String) it.next());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : currentMapSources) {
            if (!attachedMapSources.contains((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            this.predictiveCache.createMapsController(map, tileStore, (String) it2.next(), this.predictiveCacheOptions.getPredictiveCacheMapsOptions().getPredictiveCacheLocationOptions());
        }
    }

    @Deprecated(message = "Use createStyleMapControllers(map, styles) instead.")
    @JvmOverloads
    public final void createMapControllers(@NotNull MapboxMap map) {
        Intrinsics.j(map, "map");
        createMapControllers$default(this, map, null, 2, null);
    }

    @JvmOverloads
    public final void createStyleMapControllers(@NotNull MapboxMap map) {
        Intrinsics.j(map, "map");
        createStyleMapControllers$default(this, map, false, null, 6, null);
    }

    @Nullable
    public final PredictiveCacheControllerErrorHandler getPredictiveCacheControllerErrorHandler() {
        return this.predictiveCacheControllerErrorHandler;
    }

    public final void onDestroy() {
        for (Map.Entry<MapboxMap, OnStyleLoadedListener> entry : this.mapListeners.entrySet()) {
            MapboxMap key = entry.getKey();
            OnStyleLoadedListener value = entry.getValue();
            if (key.getIsMapValid()) {
                key.removeOnStyleLoadedListener(value);
            }
        }
        this.mapListeners.clear();
        this.predictiveCache.clean();
    }

    public final void removeMapControllers(@NotNull MapboxMap map) {
        Intrinsics.j(map, "map");
        OnStyleLoadedListener onStyleLoadedListener = this.mapListeners.get(map);
        if (onStyleLoadedListener != null) {
            if (map.getIsMapValid()) {
                map.removeOnStyleLoadedListener(onStyleLoadedListener);
            }
            this.mapListeners.remove(map);
        }
        this.predictiveCache.removeAllMapControllersFromTileVariants(map);
        this.predictiveCache.removeAllMapControllersFromDescriptors(map);
    }

    public final void setPredictiveCacheControllerErrorHandler(@Nullable PredictiveCacheControllerErrorHandler predictiveCacheControllerErrorHandler) {
        this.predictiveCacheControllerErrorHandler = predictiveCacheControllerErrorHandler;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "This constructor is deprecated", replaceWith = @ReplaceWith(expression = "PredictiveCacheController(MapboxNavigation, PredictiveCacheOptions)", imports = {}))
    @JvmOverloads
    public PredictiveCacheController(@NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions) {
        this(predictiveCacheLocationOptions, null, null, 6, null);
        Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
    }

    @Deprecated(message = "Use createStyleMapControllers(map, styles) instead.")
    @JvmOverloads
    public final void createMapControllers(@NotNull final MapboxMap map, @NotNull final List<String> sourceIdsToCache) {
        Intrinsics.j(map, "map");
        Intrinsics.j(sourceIdsToCache, "sourceIdsToCache");
        final TileStore tileStore = map.getResourceOptions().getTileStore();
        if (tileStore == null) {
            handleError("TileStore instance not configured for the Map.");
            return;
        }
        if (this.mapListeners.get(map) != null) {
            removeMapControllers(map);
        }
        traverseMapSources(map, sourceIdsToCache, new Function1<String, Unit>() { // from class: com.mapbox.navigation.ui.maps.PredictiveCacheController.createMapControllers.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull String tileVariant) {
                Intrinsics.j(tileVariant, "tileVariant");
                PredictiveCacheController.this.predictiveCache.createMapsController(map, tileStore, tileVariant, PredictiveCacheController.this.predictiveCacheOptions.getPredictiveCacheMapsOptions().getPredictiveCacheLocationOptions());
            }
        });
        OnStyleLoadedListener onStyleLoadedListener = new OnStyleLoadedListener() { // from class: com.mapbox.navigation.ui.maps.e
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnStyleLoadedListener
            public final void onStyleLoaded(StyleLoadedEventData styleLoadedEventData) {
                PredictiveCacheController.m2099createMapControllers$lambda4(this.f45339a, map, sourceIdsToCache, tileStore, styleLoadedEventData);
            }
        };
        map.addOnStyleLoadedListener(onStyleLoadedListener);
        this.mapListeners.put(map, onStyleLoadedListener);
    }

    @JvmOverloads
    public final void createStyleMapControllers(@NotNull MapboxMap map, boolean z6) {
        Intrinsics.j(map, "map");
        createStyleMapControllers$default(this, map, z6, null, 4, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "This constructor is deprecated", replaceWith = @ReplaceWith(expression = "PredictiveCacheController(MapboxNavigation, PredictiveCacheOptions)", imports = {}))
    @JvmOverloads
    public PredictiveCacheController(@NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions, @NotNull PredictiveCacheLocationOptions predictiveCacheGuidanceLocationOptions) {
        this(predictiveCacheLocationOptions, predictiveCacheGuidanceLocationOptions, null, 4, null);
        Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
        Intrinsics.j(predictiveCacheGuidanceLocationOptions, "predictiveCacheGuidanceLocationOptions");
    }

    @JvmOverloads
    public final void createStyleMapControllers(@NotNull final MapboxMap map, final boolean cacheCurrentMapStyle, @NotNull List<String> styles) {
        Intrinsics.j(map, "map");
        Intrinsics.j(styles, "styles");
        final TileStore tileStore = map.getResourceOptions().getTileStore();
        if (tileStore == null) {
            handleError("TileStore instance not configured for the Map.");
            return;
        }
        if (this.mapListeners.get(map) != null) {
            removeMapControllers(map);
        }
        Iterator<T> it = styles.iterator();
        while (it.hasNext()) {
            createMapsController((String) it.next(), map, tileStore);
        }
        OnStyleLoadedListener onStyleLoadedListener = new OnStyleLoadedListener() { // from class: com.mapbox.navigation.ui.maps.f
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnStyleLoadedListener
            public final void onStyleLoaded(StyleLoadedEventData styleLoadedEventData) {
                PredictiveCacheController.m2100createStyleMapControllers$lambda8(cacheCurrentMapStyle, map, this, tileStore, styleLoadedEventData);
            }
        };
        map.addOnStyleLoadedListener(onStyleLoadedListener);
        this.mapListeners.put(map, onStyleLoadedListener);
    }

    @VisibleForTesting
    public PredictiveCacheController(@NotNull PredictiveCacheOptions predictiveCacheOptions, @NotNull PredictiveCache predictiveCache) {
        Intrinsics.j(predictiveCacheOptions, "predictiveCacheOptions");
        Intrinsics.j(predictiveCache, "predictiveCache");
        this.predictiveCacheOptions = predictiveCacheOptions;
        this.predictiveCache = predictiveCache;
        this.mapListeners = new LinkedHashMap();
        predictiveCache.createNavigationController(predictiveCacheOptions.getPredictiveCacheNavigationOptions().getPredictiveCacheLocationOptions());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "This constructor is deprecated", replaceWith = @ReplaceWith(expression = "PredictiveCacheController(MapboxNavigation, PredictiveCacheOptions)", imports = {}))
    public PredictiveCacheController(@NotNull PredictiveCacheOptions predictiveCacheOptions) {
        this(predictiveCacheOptions, new PredictiveCache(Companion.tryToRetrieveMapboxNavigation()));
        Intrinsics.j(predictiveCacheOptions, "predictiveCacheOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PredictiveCacheController(@NotNull MapboxNavigation mapboxNavigation, @NotNull PredictiveCacheOptions predictiveCacheOptions) {
        this(predictiveCacheOptions, new PredictiveCache(mapboxNavigation));
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(predictiveCacheOptions, "predictiveCacheOptions");
    }

    public /* synthetic */ PredictiveCacheController(PredictiveCacheLocationOptions predictiveCacheLocationOptions, PredictiveCacheControllerErrorHandler predictiveCacheControllerErrorHandler, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new PredictiveCacheLocationOptions.Builder().build() : predictiveCacheLocationOptions, (i7 & 2) != 0 ? null : predictiveCacheControllerErrorHandler);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "This constructor is deprecated", replaceWith = @ReplaceWith(expression = "PredictiveCacheController(MapboxNavigation, PredictiveCacheOptions)", imports = {}))
    public PredictiveCacheController(@NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions, @Nullable PredictiveCacheControllerErrorHandler predictiveCacheControllerErrorHandler) {
        this(predictiveCacheLocationOptions, predictiveCacheLocationOptions, predictiveCacheControllerErrorHandler);
        Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
    }

    public /* synthetic */ PredictiveCacheController(PredictiveCacheLocationOptions predictiveCacheLocationOptions, PredictiveCacheLocationOptions predictiveCacheLocationOptions2, PredictiveCacheControllerErrorHandler predictiveCacheControllerErrorHandler, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new PredictiveCacheLocationOptions.Builder().build() : predictiveCacheLocationOptions, (i7 & 2) != 0 ? new PredictiveCacheLocationOptions.Builder().build() : predictiveCacheLocationOptions2, (i7 & 4) != 0 ? null : predictiveCacheControllerErrorHandler);
    }

    @Deprecated(message = "This constructor is deprecated", replaceWith = @ReplaceWith(expression = "PredictiveCacheController(MapboxNavigation, PredictiveCacheOptions)", imports = {}))
    @JvmOverloads
    public PredictiveCacheController(@NotNull PredictiveCacheLocationOptions predictiveCacheLocationOptions, @NotNull PredictiveCacheLocationOptions predictiveCacheGuidanceLocationOptions, @Nullable PredictiveCacheControllerErrorHandler predictiveCacheControllerErrorHandler) {
        Intrinsics.j(predictiveCacheLocationOptions, "predictiveCacheLocationOptions");
        Intrinsics.j(predictiveCacheGuidanceLocationOptions, "predictiveCacheGuidanceLocationOptions");
        PredictiveCacheOptions.Builder builder = new PredictiveCacheOptions.Builder();
        PredictiveCacheNavigationOptions.Builder builder2 = new PredictiveCacheNavigationOptions.Builder();
        builder2.predictiveCacheLocationOptions(predictiveCacheGuidanceLocationOptions);
        Unit unit = Unit.f48771a;
        builder.predictiveCacheNavigationOptions(builder2.build());
        PredictiveCacheMapsOptions.Builder builder3 = new PredictiveCacheMapsOptions.Builder();
        builder3.predictiveCacheLocationOptions(predictiveCacheLocationOptions);
        builder.predictiveCacheMapsOptions(builder3.build());
        this(builder.build(), new PredictiveCache(Companion.tryToRetrieveMapboxNavigation()));
        this.predictiveCacheControllerErrorHandler = predictiveCacheControllerErrorHandler;
    }
}
