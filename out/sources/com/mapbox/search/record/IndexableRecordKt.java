package com.mapbox.search.record;

import com.mapbox.geojson.Point;
import com.mapbox.search.SearchResultMetadata;
import com.mapbox.search.base.record.BaseIndexableRecord;
import com.mapbox.search.base.result.BaseSearchAddress;
import com.mapbox.search.base.result.BaseSearchResultType;
import com.mapbox.search.base.utils.extension.RoutablePointKt;
import com.mapbox.search.common.RoutablePoint;
import com.mapbox.search.internal.bindgen.UserRecord;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.search.result.SearchAddressKt;
import com.mapbox.search.result.SearchResultTypeKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0010\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005*\u00020\u0002H\u0000¨\u0006\u0006"}, d2 = {"mapToBase", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "Lcom/mapbox/search/record/IndexableRecord;", "mapToCore", "Lcom/mapbox/search/internal/bindgen/UserRecord;", "Lcom/mapbox/search/base/core/CoreUserRecord;", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class IndexableRecordKt {
    public static final /* synthetic */ BaseIndexableRecord mapToBase(IndexableRecord indexableRecord) {
        ArrayList arrayList;
        Intrinsics.j(indexableRecord, "<this>");
        String id = indexableRecord.getId();
        String name = indexableRecord.getName();
        String descriptionText = indexableRecord.getDescriptionText();
        SearchAddress address = indexableRecord.getAddress();
        BaseSearchAddress baseSearchAddressMapToBase = address == null ? null : SearchAddressKt.mapToBase(address);
        List<RoutablePoint> routablePoints = indexableRecord.getRoutablePoints();
        if (routablePoints == null) {
            arrayList = null;
        } else {
            List<RoutablePoint> list = routablePoints;
            arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(RoutablePointKt.mapToCore((RoutablePoint) it.next()));
            }
        }
        List<String> categories = indexableRecord.getCategories();
        String makiIcon = indexableRecord.getMakiIcon();
        Point coordinate = indexableRecord.getCoordinate();
        BaseSearchResultType baseSearchResultTypeMapToBase = SearchResultTypeKt.mapToBase(indexableRecord.getType());
        SearchResultMetadata metadata = indexableRecord.getMetadata();
        return new BaseIndexableRecord(id, name, descriptionText, baseSearchAddressMapToBase, arrayList, categories, makiIcon, coordinate, baseSearchResultTypeMapToBase, metadata == null ? null : metadata.getCoreMetadata(), indexableRecord.getIndexTokens(), indexableRecord);
    }

    public static final /* synthetic */ UserRecord mapToCore(IndexableRecord indexableRecord) {
        Intrinsics.j(indexableRecord, "<this>");
        String id = indexableRecord.getId();
        String name = indexableRecord.getName();
        Point coordinate = indexableRecord.getCoordinate();
        SearchAddress address = indexableRecord.getAddress();
        return new UserRecord(id, name, coordinate, address == null ? null : SearchAddressKt.mapToCore(address), indexableRecord.getCategories(), indexableRecord.getIndexTokens(), SearchResultTypeKt.mapToCore(indexableRecord.getType()));
    }
}
