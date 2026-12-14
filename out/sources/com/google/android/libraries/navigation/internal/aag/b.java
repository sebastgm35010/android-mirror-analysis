package com.google.android.libraries.navigation.internal.aag;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f7035a;

    public b(int i7, j jVar) {
        super(i7);
        this.f7035a = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.l
    public final float a() {
        j jVar = this.f7035a;
        float f7 = jVar.f7078k;
        if (f7 != -1.0f) {
            return f7;
        }
        float f8 = jVar.f7076i;
        float f9 = jVar.f7077j;
        float fSqrt = (float) Math.sqrt((f8 * f8) + (f9 * f9));
        jVar.f7078k = fSqrt;
        return fSqrt;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.l
    public final float b() {
        j jVar = this.f7035a;
        float f7 = jVar.f7079l;
        if (f7 != -1.0f) {
            return f7;
        }
        float f8 = jVar.f7074g;
        float f9 = jVar.f7075h;
        float fSqrt = (float) Math.sqrt((f8 * f8) + (f9 * f9));
        jVar.f7079l = fSqrt;
        return fSqrt;
    }
}
