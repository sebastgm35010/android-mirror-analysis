package com.google.android.libraries.navigation.internal.pz;

/* JADX INFO: loaded from: classes4.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qt.c f33168a = new com.google.android.libraries.navigation.internal.qt.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qt.d f33169b = new com.google.android.libraries.navigation.internal.qt.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qt.d f33170c = new com.google.android.libraries.navigation.internal.qt.d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f33171d = new com.google.android.libraries.geo.mapcore.api.model.z();

    final com.google.android.libraries.geo.mapcore.api.model.z a(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.qt.c cVar) {
        com.google.android.libraries.navigation.internal.qt.c cVar2 = this.f33168a;
        if (cVar2 != cVar) {
            cVar2.d(cVar);
            com.google.android.libraries.navigation.internal.qt.c cVar3 = this.f33168a;
            if (cVar3.f33886b) {
                this.f33171d.U(zVar);
            } else {
                com.google.android.libraries.navigation.internal.qt.d dVar = this.f33169b;
                float f7 = zVar.f3783a;
                float f8 = zVar.f3784b;
                float[] fArr = dVar.f33887a;
                fArr[0] = f7;
                fArr[1] = f8;
                fArr[2] = 1.0f;
                com.google.android.libraries.navigation.internal.qt.d dVar2 = this.f33170c;
                fArr[3] = 1.0f;
                com.google.android.libraries.navigation.internal.qw.f.e(dVar2.f33887a, 0, cVar3.f33885a, fArr);
                com.google.android.libraries.geo.mapcore.api.model.z zVar2 = this.f33171d;
                float[] fArr2 = this.f33170c.f33887a;
                zVar2.J((int) fArr2[0], (int) fArr2[1]);
            }
        }
        return this.f33171d;
    }
}
