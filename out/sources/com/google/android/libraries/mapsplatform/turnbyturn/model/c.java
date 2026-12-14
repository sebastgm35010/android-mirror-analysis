package com.google.android.libraries.mapsplatform.turnbyturn.model;

/* JADX INFO: loaded from: classes4.dex */
final class c extends LaneDirection.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f5567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f5569c;

    @Override // com.google.android.libraries.mapsplatform.turnbyturn.model.LaneDirection.Builder
    public final LaneDirection build() {
        Boolean bool;
        if (this.f5569c == 1 && (bool = this.f5567a) != null) {
            return new d(bool, this.f5568b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f5567a == null) {
            sb.append(" isRecommended");
        }
        if (this.f5569c == 0) {
            sb.append(" laneShape");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.mapsplatform.turnbyturn.model.LaneDirection.Builder
    public final LaneDirection.Builder setIsRecommended(Boolean bool) {
        if (bool == null) {
            throw new NullPointerException("Null isRecommended");
        }
        this.f5567a = bool;
        return this;
    }

    @Override // com.google.android.libraries.mapsplatform.turnbyturn.model.LaneDirection.Builder
    public final LaneDirection.Builder setLaneShape(int i7) {
        this.f5568b = i7;
        this.f5569c = (byte) 1;
        return this;
    }
}
