package com.google.android.libraries.navigation.internal.gz;

/* JADX INFO: loaded from: classes4.dex */
final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f25580a;

    public c(e eVar) {
        this.f25580a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            e eVar = this.f25580a;
            this.f25580a.f25583a.d(eVar.f25584b.a(eVar.f25585c));
            i iVar = this.f25580a.f25586d;
            byte[] bArrE = ((e6.b) iVar.f25596b.a()).e();
            if (bArrE == null || bArrE.length <= 0) {
                return;
            }
            iVar.f25602h.j();
        } catch (Exception e7) {
            int i7 = i.f25592l;
            this.f25580a.f25583a.an(e7);
        }
    }
}
