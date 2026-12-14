package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class ce implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aer.ax f18627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aer.r f18628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cf f18629c;

    public ce(cf cfVar, com.google.android.libraries.navigation.internal.aer.ax axVar, com.google.android.libraries.navigation.internal.aer.r rVar) {
        this.f18627a = axVar;
        this.f18628b = rVar;
        this.f18629c = cfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cf cfVar = this.f18629c;
        co coVar = cfVar.f18631b;
        if (cfVar != coVar.f18671p) {
            return;
        }
        coVar.h(this.f18627a);
        com.google.android.libraries.navigation.internal.aer.r rVar = this.f18628b;
        if (rVar != com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN) {
            cf cfVar2 = this.f18629c;
            cfVar2.f18631b.f18680y.b(2, "Entering {0} state with picker: {1}", rVar, this.f18627a);
            cf cfVar3 = this.f18629c;
            cfVar3.f18631b.f18667l.a(this.f18628b);
        }
    }
}
