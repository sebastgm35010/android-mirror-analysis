package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class aa implements com.google.android.libraries.navigation.internal.rp.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f34205a;

    public aa(ae aeVar) {
        this.f34205a = aeVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.j
    public final void a() {
        final ae aeVar = this.f34205a;
        aeVar.f34219h.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.r
            @Override // java.lang.Runnable
            public final void run() {
                ae aeVar2 = aeVar;
                dv dvVar = aeVar2.f34226o;
                if (dvVar != null && aeVar2.f34216e.e(dvVar.f34510k)) {
                    aeVar2.l();
                }
                dv dvVar2 = aeVar2.f34225n;
                if (dvVar2 == null || !aeVar2.f34216e.e(dvVar2.f34510k)) {
                    return;
                }
                aeVar2.k();
            }
        });
    }
}
