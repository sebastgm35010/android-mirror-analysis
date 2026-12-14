package com.mapbox.search.offline;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.BaseResponseInfo;
import com.mapbox.search.base.BaseSearchCallback;
import com.mapbox.search.base.result.BaseRawResultType;
import com.mapbox.search.base.result.BaseRawSearchResult;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.turf.TurfMeasurement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002J\u0014\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000fH\u0016J\u001e\u0010\u0010\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\f\u0010\u0013\u001a\u00020\u0014*\u00020\u0003H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchResultCallbackAdapter;", "Lcom/mapbox/search/base/BaseSearchCallback;", "feature", "Lcom/mapbox/geojson/Feature;", "callback", "Lcom/mapbox/search/offline/OfflineSearchResultCallback;", "(Lcom/mapbox/geojson/Feature;Lcom/mapbox/search/offline/OfflineSearchResultCallback;)V", "bestMatch", "Lcom/mapbox/search/base/result/BaseSearchResult;", "results", "", "onError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onResults", "responseInfo", "Lcom/mapbox/search/base/BaseResponseInfo;", "toBaseRawSearchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "Companion", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineSearchResultCallbackAdapter implements BaseSearchCallback {

    @Deprecated
    private static final double MAX_DISTANCE_KM = 200.0d;

    @NotNull
    private final OfflineSearchResultCallback callback;

    @NotNull
    private final Feature feature;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final Regex REMOVE_PUNCTUATION_REGEX = new Regex("[^\\w\\s]");

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchResultCallbackAdapter$Companion;", "", "()V", "MAX_DISTANCE_KM", "", "REMOVE_PUNCTUATION_REGEX", "Lkotlin/text/Regex;", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public OfflineSearchResultCallbackAdapter(@NotNull Feature feature, @NotNull OfflineSearchResultCallback callback) {
        Intrinsics.j(feature, "feature");
        Intrinsics.j(callback, "callback");
        this.feature = feature;
        this.callback = callback;
    }

    private final BaseSearchResult bestMatch(List<? extends BaseSearchResult> results) {
        Object obj;
        Object next;
        String strE;
        Regex regex = REMOVE_PUNCTUATION_REGEX;
        String stringProperty = this.feature.getStringProperty("name");
        Intrinsics.i(stringProperty, "feature.getStringProperty(\"name\")");
        String lowerCase = stringProperty.toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
        String strE2 = regex.e(lowerCase, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : results) {
            BaseSearchResult baseSearchResult = (BaseSearchResult) obj2;
            if (baseSearchResult.getDistanceMeters() != null) {
                Double distanceMeters = baseSearchResult.getDistanceMeters();
                Intrinsics.g(distanceMeters);
                if (Double.compare(distanceMeters.doubleValue(), MAX_DISTANCE_KM) < 0) {
                    arrayList.add(obj2);
                }
            }
        }
        Iterator it = arrayList.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                Regex regex2 = REMOVE_PUNCTUATION_REGEX;
                String name = ((BaseSearchResult) next).getName();
                if (name == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase2 = name.toLowerCase(Locale.ROOT);
                Intrinsics.i(lowerCase2, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                strE = regex2.e(lowerCase2, "");
            }
            return (BaseSearchResult) obj;
        } while (!(m.I(strE2, strE, false, 2, null) | Intrinsics.e(strE2, strE) | m.I(strE, strE2, false, 2, null)));
        obj = next;
        return (BaseSearchResult) obj;
    }

    private final BaseRawSearchResult toBaseRawSearchResult(Feature feature) {
        Point point;
        List listE = kotlin.collections.e.e(BaseRawResultType.PLACE);
        List listE2 = kotlin.collections.e.e(feature.getStringProperty("name"));
        List listK = kotlin.collections.f.k();
        List listK2 = kotlin.collections.f.k();
        Geometry geometry = feature.geometry();
        if (geometry instanceof Point) {
            point = (Point) geometry;
        } else {
            Geometry geometry2 = TurfMeasurement.center(feature).geometry();
            if (geometry2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.Point");
            }
            point = (Point) geometry2;
        }
        return new BaseRawSearchResult("", null, listE, listE2, listK, listK2, null, null, null, null, point, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null);
    }

    @Override // com.mapbox.search.base.BaseSearchCallback
    public void onError(@NotNull Exception e7) {
        Intrinsics.j(e7, "e");
        this.callback.onError(e7);
    }

    @Override // com.mapbox.search.base.BaseSearchCallback
    public void onResults(@NotNull List<? extends BaseSearchResult> results, @NotNull BaseResponseInfo responseInfo) {
        Intrinsics.j(results, "results");
        Intrinsics.j(responseInfo, "responseInfo");
        BaseSearchResult baseSearchResultBestMatch = bestMatch(results);
        BaseRawSearchResult rawSearchResult = baseSearchResultBestMatch == null ? null : baseSearchResultBestMatch.getRawSearchResult();
        if (rawSearchResult == null) {
            rawSearchResult = toBaseRawSearchResult(this.feature);
        }
        this.callback.onResult(new OfflineSearchResult(rawSearchResult), new OfflineResponseInfo(OfflineRequestOptionsKt.mapToOfflineSdkType(responseInfo.getRequestOptions().getCore())));
    }
}
