package com.google.android.libraries.navigation.internal.sa;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements com.google.android.libraries.navigation.internal.ya.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ag f35095a;

    public /* synthetic */ r(ag agVar) {
        this.f35095a = agVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    public final boolean a(Object obj) {
        Exception exc = (Exception) obj;
        if (exc instanceof com.google.android.libraries.navigation.internal.sc.y) {
            com.google.android.libraries.navigation.internal.gh.j jVar = ((com.google.android.libraries.navigation.internal.sc.y) exc).f35322e;
            if (jVar != null && !jVar.f24911s) {
                return true;
            }
        } else if (exc instanceof com.google.android.libraries.navigation.internal.sc.z) {
            ag agVar = this.f35095a;
            agVar.f34915s = false;
            if (agVar.F.f34891c != null && !agVar.y()) {
                agVar.H(com.google.android.libraries.geo.navcore.guidance.impl.aq.f5260b, null);
            }
            com.google.android.libraries.navigation.internal.gh.j jVar2 = ((com.google.android.libraries.navigation.internal.sc.z) exc).f35324a;
            if (jVar2 != null && !jVar2.f24911s) {
                return true;
            }
        }
        return false;
    }
}
