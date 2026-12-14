package com.google.android.libraries.mapsplatform.turnbyturn.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class b extends Lane {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5566a;

    public b(List list) {
        this.f5566a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Lane) {
            return this.f5566a.equals(((Lane) obj).laneDirections());
        }
        return false;
    }

    public final int hashCode() {
        return this.f5566a.hashCode() ^ 1000003;
    }

    @Override // com.google.android.libraries.mapsplatform.turnbyturn.model.Lane
    public final List<LaneDirection> laneDirections() {
        return this.f5566a;
    }

    public final String toString() {
        return "Lane{laneDirections=" + String.valueOf(this.f5566a) + "}";
    }
}
