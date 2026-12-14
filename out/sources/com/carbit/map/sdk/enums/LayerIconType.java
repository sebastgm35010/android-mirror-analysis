package com.carbit.map.sdk.enums;

import com.carbit.map.sdk.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/carbit/map/sdk/enums/LayerIconType;", "", "strId", "", "resId", "(Ljava/lang/String;III)V", "getResId", "()I", "getStrId", "GENERAL", "WATER", "SUPPLIES", "CAUTION", "OBSTACLE", "CAMPSITE", "UNKNOWN_SIGHTING", "SCENIC_SPOTS", "DIRECTIONS", "HOUSE", "GAS_STATION", "PARKING", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum LayerIconType {
    GENERAL(R.string.point_general, R.drawable.ic_point_general),
    WATER(R.string.point_water, R.drawable.ic_point_water),
    SUPPLIES(R.string.point_supplies, R.drawable.ic_point_supplies),
    CAUTION(R.string.point_caution, R.drawable.ic_point_caution),
    OBSTACLE(R.string.point_obstacle, R.drawable.ic_point_obstacle),
    CAMPSITE(R.string.point_campsite, R.drawable.ic_point_campsite),
    UNKNOWN_SIGHTING(R.string.point_unknown_sighting, R.drawable.ic_point_unknown_sighting),
    SCENIC_SPOTS(R.string.point_scenic_spot, R.drawable.ic_point_scenic_spot),
    DIRECTIONS(R.string.point_directions, R.drawable.ic_point_directions),
    HOUSE(R.string.point_house, R.drawable.ic_point_house),
    GAS_STATION(R.string.point_gas_station, R.drawable.ic_point_gas_station),
    PARKING(R.string.point_parking, R.drawable.ic_point_parking);

    private final int resId;
    private final int strId;

    LayerIconType(int i7, int i8) {
        this.strId = i7;
        this.resId = i8;
    }

    public final int getResId() {
        return this.resId;
    }

    public final int getStrId() {
        return this.strId;
    }
}
