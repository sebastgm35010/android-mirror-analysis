package com.google.android.libraries.navigation.internal.ti;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ol.i f36607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f36608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36610d;

    @Override // com.google.android.libraries.navigation.internal.ti.m
    public final n a() {
        if (this.f36608b != 0 && this.f36609c != 0 && this.f36610d != 0 && this.f36607a != null) {
            return new d(this.f36608b, this.f36609c, this.f36610d, this.f36607a);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f36608b == 0) {
            sb.append(" cameraMoment");
        }
        if (this.f36609c == 0) {
            sb.append(" cameraMode");
        }
        if (this.f36610d == 0) {
            sb.append(" cameraOrientation");
        }
        if (this.f36607a == null) {
            sb.append(" relativeCameraPosition");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.ti.m
    public final void b(int i7) {
        if (i7 == 0) {
            throw new NullPointerException("Null cameraMode");
        }
        this.f36609c = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.m
    public final void c(int i7) {
        if (i7 == 0) {
            throw new NullPointerException("Null cameraMoment");
        }
        this.f36608b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.m
    public final void d(int i7) {
        if (i7 == 0) {
            throw new NullPointerException("Null cameraOrientation");
        }
        this.f36610d = i7;
    }
}
