package com.mapbox.search;

import com.mapbox.geojson.Point;
import com.mapbox.search.common.Country;
import com.mapbox.search.common.Language;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003H\u0000\u001a\u0010\u0010\u0000\u001a\u00060\u0004j\u0002`\u0005*\u00020\u0006H\u0000¨\u0006\u0007"}, d2 = {"mapToCore", "Lcom/mapbox/search/internal/bindgen/ReverseGeoOptions;", "Lcom/mapbox/search/base/core/CoreReverseGeoOptions;", "Lcom/mapbox/search/ReverseGeoOptions;", "Lcom/mapbox/search/internal/bindgen/ReverseMode;", "Lcom/mapbox/search/base/core/CoreReverseMode;", "Lcom/mapbox/search/ReverseMode;", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ReverseGeoOptionsKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReverseMode.values().length];
            iArr[ReverseMode.DISTANCE.ordinal()] = 1;
            iArr[ReverseMode.SCORE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ com.mapbox.search.internal.bindgen.ReverseMode mapToCore(ReverseMode reverseMode) {
        Intrinsics.j(reverseMode, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$0[reverseMode.ordinal()];
        if (i7 == 1) {
            return com.mapbox.search.internal.bindgen.ReverseMode.DISTANCE;
        }
        if (i7 == 2) {
            return com.mapbox.search.internal.bindgen.ReverseMode.SCORE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final /* synthetic */ com.mapbox.search.internal.bindgen.ReverseGeoOptions mapToCore(ReverseGeoOptions reverseGeoOptions) {
        ArrayList arrayList;
        Intrinsics.j(reverseGeoOptions, "<this>");
        Point center = reverseGeoOptions.getCenter();
        ReverseMode reverseMode = reverseGeoOptions.getReverseMode();
        ArrayList arrayList2 = null;
        com.mapbox.search.internal.bindgen.ReverseMode reverseModeMapToCore = reverseMode == null ? null : mapToCore(reverseMode);
        List<Country> countries = reverseGeoOptions.getCountries();
        if (countries == null) {
            arrayList = null;
        } else {
            List<Country> list = countries;
            arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Country) it.next()).getCode());
            }
        }
        List<Language> languages = reverseGeoOptions.getLanguages();
        if (languages != null) {
            List<Language> list2 = languages;
            arrayList2 = new ArrayList(kotlin.collections.g.v(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Language) it2.next()).getCode());
            }
        }
        return new com.mapbox.search.internal.bindgen.ReverseGeoOptions(center, reverseModeMapToCore, arrayList, arrayList2, reverseGeoOptions.getLimit(), QueryTypeKt.mapToCoreTypes(reverseGeoOptions.getTypes()));
    }
}
