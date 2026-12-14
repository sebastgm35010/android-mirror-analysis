package com.mapbox.search.base.core;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.search.internal.bindgen.ImageInfo;
import com.mapbox.search.internal.bindgen.LonLatBBox;
import com.mapbox.search.internal.bindgen.OpenHours;
import com.mapbox.search.internal.bindgen.ParkingData;
import com.mapbox.search.internal.bindgen.QueryType;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import com.mapbox.search.internal.bindgen.ReverseGeoOptions;
import com.mapbox.search.internal.bindgen.ReverseMode;
import com.mapbox.search.internal.bindgen.SearchOptions;
import com.umeng.analytics.pro.bc;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\u001a»\u0001\u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0018\u00010\u000f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0014\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0002\u0010\u0019\u001aa\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u000f¢\u0006\u0002\u0010%\u001aý\u0001\u0010&\u001a\u00060'j\u0002`(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f2\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u000f2\b\b\u0002\u00101\u001a\u0002002\n\b\u0002\u00102\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000f2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00106\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u000108¢\u0006\u0002\u00109¨\u0006:"}, d2 = {"createCoreResultMetadata", "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "reviewCount", "", PalaceGridItemLocal.KEY_PHONE, "", "website", "avRating", "", "description", "openHours", "Lcom/mapbox/search/internal/bindgen/OpenHours;", "Lcom/mapbox/search/base/core/CoreOpenHours;", "primaryPhoto", "", "Lcom/mapbox/search/internal/bindgen/ImageInfo;", "Lcom/mapbox/search/base/core/CoreImageInfo;", "otherPhoto", "cpsJson", PlaceTypes.PARKING, "Lcom/mapbox/search/internal/bindgen/ParkingData;", "Lcom/mapbox/search/base/core/CoreParkingData;", "data", "Ljava/util/HashMap;", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lcom/mapbox/search/internal/bindgen/OpenHours;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/mapbox/search/internal/bindgen/ParkingData;Ljava/util/HashMap;)Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "createCoreReverseGeoOptions", "Lcom/mapbox/search/internal/bindgen/ReverseGeoOptions;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "reverseMode", "Lcom/mapbox/search/internal/bindgen/ReverseMode;", "countries", bc.N, MapboxMap.QFE_LIMIT, "types", "Lcom/mapbox/search/internal/bindgen/QueryType;", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/search/internal/bindgen/ReverseMode;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;)Lcom/mapbox/search/internal/bindgen/ReverseGeoOptions;", "createCoreSearchOptions", "Lcom/mapbox/search/internal/bindgen/SearchOptions;", "Lcom/mapbox/search/base/core/CoreSearchOptions;", "proximity", "origin", "navProfile", "etaType", "bbox", "Lcom/mapbox/search/internal/bindgen/LonLatBBox;", "fuzzyMatch", "", "ignoreUR", "urDistanceThreshold", "requestDebounce", PlaceTypes.ROUTE, "sarType", "timeDeviation", "addonAPI", "", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/geojson/Point;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/search/internal/bindgen/LonLatBBox;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;ZLjava/lang/Double;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;)Lcom/mapbox/search/internal/bindgen/SearchOptions;", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class CoreFactoryFunctionsKt {
    @NotNull
    public static final ResultMetadata createCoreResultMetadata(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Double d7, @Nullable String str3, @Nullable OpenHours openHours, @Nullable List<? extends ImageInfo> list, @Nullable List<? extends ImageInfo> list2, @Nullable String str4, @Nullable ParkingData parkingData, @NotNull HashMap<String, String> data) {
        Intrinsics.j(data, "data");
        return new ResultMetadata(num, str, str2, d7, str3, openHours, list, list2, str4, parkingData, data);
    }

    @NotNull
    public static final ReverseGeoOptions createCoreReverseGeoOptions(@NotNull Point point, @Nullable ReverseMode reverseMode, @Nullable List<String> list, @Nullable List<String> list2, @Nullable Integer num, @Nullable List<? extends QueryType> list3) {
        Intrinsics.j(point, "point");
        return new ReverseGeoOptions(point, reverseMode, list, list2, num, list3);
    }

    public static /* synthetic */ ReverseGeoOptions createCoreReverseGeoOptions$default(Point point, ReverseMode reverseMode, List list, List list2, Integer num, List list3, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            reverseMode = null;
        }
        if ((i7 & 4) != 0) {
            list = null;
        }
        if ((i7 & 8) != 0) {
            list2 = null;
        }
        if ((i7 & 16) != 0) {
            num = null;
        }
        if ((i7 & 32) != 0) {
            list3 = null;
        }
        return createCoreReverseGeoOptions(point, reverseMode, list, list2, num, list3);
    }

    @NotNull
    public static final SearchOptions createCoreSearchOptions(@Nullable Point point, @Nullable Point point2, @Nullable String str, @Nullable String str2, @Nullable LonLatBBox lonLatBBox, @Nullable List<String> list, @Nullable Boolean bool, @Nullable List<String> list2, @Nullable Integer num, @Nullable List<? extends QueryType> list3, boolean z6, @Nullable Double d7, @Nullable Integer num2, @Nullable List<Point> list4, @Nullable String str3, @Nullable Double d8, @Nullable Map<String, String> map) {
        HashMap map2 = null;
        if (map != null) {
            map2 = map instanceof HashMap ? (HashMap) map : null;
            if (map2 == null) {
                map2 = new HashMap(map);
            }
        }
        return new SearchOptions(point, point2, str, str2, lonLatBBox, list, bool, list2, num, list3, z6, d7, num2, list4, str3, d8, map2);
    }
}
