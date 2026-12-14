package com.mapbox.common.location.compat;

import android.location.Location;
import com.mapbox.common.location.LocationServiceUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001H\u0002¨\u0006\u0004"}, d2 = {"toAndroidLocations", "", "Landroid/location/Location;", "Lcom/mapbox/common/location/Location;", "common_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LocationEngineImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Location> toAndroidLocations(List<? extends com.mapbox.common.location.Location> list) {
        List<? extends com.mapbox.common.location.Location> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(LocationServiceUtilsKt.toAndroidLocation((com.mapbox.common.location.Location) it.next()));
        }
        return arrayList;
    }
}
