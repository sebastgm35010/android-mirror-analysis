package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class dq implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dv f34495a;

    public dq(dv dvVar) {
        this.f34495a = dvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.a
    public final void a(c cVar) {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        this.f34495a.f34516q.m();
        dv dvVar = this.f34495a;
        if (dvVar.f34509j != null) {
            if (dvVar.f34517r.get()) {
                this.f34495a.f34509j.b(com.google.android.libraries.navigation.internal.rp.b.f34662b);
                return;
            }
            int iE = cVar.e();
            int i7 = iE - 1;
            if (iE == 0) {
                throw null;
            }
            if (i7 != 3) {
                this.f34495a.f34509j.b(com.google.android.libraries.navigation.internal.rp.b.f34663c);
            } else {
                this.f34495a.f34509j.b(com.google.android.libraries.navigation.internal.rp.b.f34664d);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.a
    public final void b(c cVar) {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        com.google.android.libraries.navigation.internal.rp.c cVar2 = this.f34495a.f34509j;
        if (cVar2 != null) {
            cVar2.a(cVar.a());
        }
        dv dvVar = this.f34495a;
        dvVar.f34504e.c(dvVar.f34510k.c());
    }
}
