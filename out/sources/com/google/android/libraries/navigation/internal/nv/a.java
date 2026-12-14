package com.google.android.libraries.navigation.internal.nv;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f29524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f29526c;

    @Override // com.google.android.libraries.navigation.internal.nv.i
    public final j a() {
        if (this.f29526c == 3) {
            return new b(this.f29524a, this.f29525b);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f29526c & 1) == 0) {
            sb.append(" maxCameraTilt");
        }
        if ((this.f29526c & 2) == 0) {
            sb.append(" animateCameraPositionEnabled");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.nv.i
    public final void b(boolean z6) {
        this.f29525b = z6;
        this.f29526c = (byte) (this.f29526c | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.i
    public final void c(float f7) {
        this.f29524a = f7;
        this.f29526c = (byte) (this.f29526c | 1);
    }
}
