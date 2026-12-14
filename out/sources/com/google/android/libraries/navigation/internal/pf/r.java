package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class r extends dx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f31836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f31837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f31838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f31839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f31840h;

    public r(int i7, int i8, int i9, int i10, int i11, int i12, long j7, long j8) {
        this.f31833a = i7;
        this.f31834b = i8;
        this.f31835c = i9;
        this.f31836d = i10;
        this.f31837e = i11;
        this.f31838f = i12;
        this.f31839g = j7;
        this.f31840h = j8;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dx
    public final int a() {
        return this.f31835c;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dx
    public final int b() {
        return this.f31838f;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dx
    public final int c() {
        return this.f31837e;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dx
    public final int d() {
        return this.f31834b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dx
    public final int e() {
        return this.f31833a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dx) {
            dx dxVar = (dx) obj;
            if (this.f31833a == dxVar.e() && this.f31834b == dxVar.d() && this.f31835c == dxVar.a() && this.f31836d == dxVar.f() && this.f31837e == dxVar.c() && this.f31838f == dxVar.b() && this.f31839g == dxVar.h() && this.f31840h == dxVar.g()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dx
    public final int f() {
        return this.f31836d;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dx
    public final long g() {
        return this.f31840h;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dx
    public final long h() {
        return this.f31839g;
    }

    public final int hashCode() {
        long j7 = this.f31840h;
        int i7 = this.f31833a;
        long j8 = this.f31839g;
        return ((int) (j7 ^ (j7 >>> 32))) ^ ((((((((((((((i7 ^ 1000003) * 1000003) ^ this.f31834b) * 1000003) ^ this.f31835c) * 1000003) ^ this.f31836d) * 1000003) ^ this.f31837e) * 1000003) ^ this.f31838f) * 1000003) ^ ((int) ((j8 >>> 32) ^ j8))) * 1000003);
    }

    public final String toString() {
        return "LastLabelingPassStats{totalLabelCount=" + this.f31833a + ", totalCalloutCount=" + this.f31834b + ", addedLabelCount=" + this.f31835c + ", updatedLabelCount=" + this.f31836d + ", removedLabelCount=" + this.f31837e + ", placeableLabelsCount=" + this.f31838f + ", passStartTimeMillis=" + this.f31839g + ", passEndTimeMillis=" + this.f31840h + "}";
    }
}
