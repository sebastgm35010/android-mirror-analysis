package com.google.android.libraries.mapsplatform.turnbyturn.model;

/* JADX INFO: loaded from: classes4.dex */
final class d extends LaneDirection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Boolean f5570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5571b;

    public d(Boolean bool, int i7) {
        this.f5570a = bool;
        this.f5571b = i7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LaneDirection) {
            LaneDirection laneDirection = (LaneDirection) obj;
            if (this.f5570a.equals(laneDirection.isRecommended()) && this.f5571b == laneDirection.laneShape()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f5570a.hashCode() ^ 1000003) * 1000003) ^ this.f5571b;
    }

    @Override // com.google.android.libraries.mapsplatform.turnbyturn.model.LaneDirection
    public final Boolean isRecommended() {
        return this.f5570a;
    }

    @Override // com.google.android.libraries.mapsplatform.turnbyturn.model.LaneDirection
    public final int laneShape() {
        return this.f5571b;
    }

    public final String toString() {
        return "LaneDirection{isRecommended=" + this.f5570a + ", laneShape=" + this.f5571b + "}";
    }
}
