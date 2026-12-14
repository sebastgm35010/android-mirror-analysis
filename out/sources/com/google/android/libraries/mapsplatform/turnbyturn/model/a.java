package com.google.android.libraries.mapsplatform.turnbyturn.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class a extends Lane.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f5565a;

    @Override // com.google.android.libraries.mapsplatform.turnbyturn.model.Lane.Builder
    public final Lane build() {
        List list = this.f5565a;
        if (list != null) {
            return new b(list);
        }
        throw new IllegalStateException("Missing required properties: laneDirections");
    }

    @Override // com.google.android.libraries.mapsplatform.turnbyturn.model.Lane.Builder
    public final Lane.Builder setLaneDirections(List<LaneDirection> list) {
        if (list == null) {
            throw new NullPointerException("Null laneDirections");
        }
        this.f5565a = list;
        return this;
    }
}
