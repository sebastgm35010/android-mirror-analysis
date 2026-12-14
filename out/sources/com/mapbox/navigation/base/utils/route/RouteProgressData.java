package com.mapbox.navigation.base.utils.route;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/base/utils/route/RouteProgressData;", "", "currentLegIndex", "", "currentGeometryLegIndex", "(II)V", "getCurrentGeometryLegIndex", "()I", "getCurrentLegIndex", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class RouteProgressData {
    private final int currentGeometryLegIndex;
    private final int currentLegIndex;

    public RouteProgressData(int i7, int i8) {
        this.currentLegIndex = i7;
        this.currentGeometryLegIndex = i8;
    }

    public final int getCurrentGeometryLegIndex() {
        return this.currentGeometryLegIndex;
    }

    public final int getCurrentLegIndex() {
        return this.currentLegIndex;
    }
}
