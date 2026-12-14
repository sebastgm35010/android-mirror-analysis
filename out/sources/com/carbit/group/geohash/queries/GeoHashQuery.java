package com.carbit.group.geohash.queries;

import androidx.annotation.NonNull;
import com.carbit.group.geohash.GeoHash;
import com.carbit.group.geohash.WGS84Point;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface GeoHashQuery {
    boolean contains(GeoHash geoHash);

    boolean contains(WGS84Point wGS84Point);

    @NonNull
    List<GeoHash> getSearchHashes();

    @NonNull
    String getWktBox();
}
