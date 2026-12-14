package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
public final class bf implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.libraries.geo.mapcore.api.model.z f32512a = new com.google.android.libraries.geo.mapcore.api.model.z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f32513b = Double.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f32514c = -1;

    public final com.google.android.libraries.geo.mapcore.api.model.an a(com.google.android.libraries.geo.mapcore.api.model.ak akVar, int i7, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.geo.mapcore.api.model.z zVar2) {
        double d7;
        float fC;
        int iMin = Math.min(i7, akVar.e() - 1);
        int i8 = this.f32514c;
        if (i8 >= iMin) {
            if (iMin > 0) {
                akVar.t(i8 - 1, zVar);
                akVar.t(this.f32514c, zVar2);
                fC = com.google.android.libraries.geo.mapcore.api.model.aa.c(zVar, zVar2);
            } else {
                d7 = 0.0d;
            }
            double d8 = d7;
            com.google.android.libraries.geo.mapcore.api.model.z zVar3 = this.f32512a;
            return new com.google.android.libraries.geo.mapcore.api.model.an(zVar3, d8, this.f32513b / zVar3.e(), this.f32514c);
        }
        akVar.t(i8, zVar);
        akVar.t(this.f32514c + 1, zVar2);
        fC = com.google.android.libraries.geo.mapcore.api.model.aa.c(zVar, zVar2);
        d7 = fC;
        double d9 = d7;
        com.google.android.libraries.geo.mapcore.api.model.z zVar4 = this.f32512a;
        return new com.google.android.libraries.geo.mapcore.api.model.an(zVar4, d9, this.f32513b / zVar4.e(), this.f32514c);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Double.compare(this.f32513b, ((bf) obj).f32513b);
    }
}
