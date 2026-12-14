package com.google.android.libraries.navigation.internal.np;

import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
final class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final br f29424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f29425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f29426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f29427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f29428e = 1;

    public d(br brVar, int i7, q qVar, boolean z6, String str) {
        this.f29424a = brVar;
        this.f29425b = qVar;
        this.f29426c = z6;
        this.f29427d = str;
    }

    @Override // com.google.android.libraries.navigation.internal.np.m
    public final q a() {
        return this.f29425b;
    }

    @Override // com.google.android.libraries.navigation.internal.np.m
    public final br b() {
        return this.f29424a;
    }

    @Override // com.google.android.libraries.navigation.internal.np.m
    public final String c() {
        return this.f29427d;
    }

    @Override // com.google.android.libraries.navigation.internal.np.m
    public final boolean d() {
        return this.f29426c;
    }

    @Override // com.google.android.libraries.navigation.internal.np.m
    public final int e() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f29424a.equals(mVar.b())) {
                mVar.e();
                if (this.f29425b.equals(mVar.a())) {
                    mVar.f();
                    if (this.f29426c == mVar.d() && this.f29427d.equals(mVar.c())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.np.m
    public final void f() {
    }

    public final int hashCode() {
        return ((((((((((this.f29424a.hashCode() ^ 1000003) * 1000003) ^ 1) * 1000003) ^ this.f29425b.hashCode()) * 1000003) ^ 1237) * 1000003) ^ (true != this.f29426c ? 1237 : 1231)) * 1000003) ^ this.f29427d.hashCode();
    }

    public final String toString() {
        return "MapConfig{useSurfaceView=" + String.valueOf(this.f29424a) + ", mapRuntimeType=DEFAULT, mapPipesConfig=" + String.valueOf(this.f29425b) + ", usePlaceResolver=false, forceHardwareAccelerated=" + this.f29426c + ", glMapThreadName=" + this.f29427d + "}";
    }
}
