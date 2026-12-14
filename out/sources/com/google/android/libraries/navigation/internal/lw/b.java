package com.google.android.libraries.navigation.internal.lw;

/* JADX INFO: loaded from: classes4.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f28569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f28570b;

    public b(c cVar, o oVar) {
        this.f28569a = oVar;
        this.f28570b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((u) this.f28569a).f28598d) {
            u uVar = this.f28570b.f28572b;
            synchronized (uVar.f28595a) {
                try {
                    if (uVar.f28597c) {
                        return;
                    }
                    uVar.f28597c = true;
                    uVar.f28598d = true;
                    uVar.f28596b.b(uVar);
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        try {
            this.f28570b.f28572b.k(this.f28570b.f28571a.a(this.f28569a));
        } catch (n e7) {
            if (!(e7.getCause() instanceof Exception)) {
                this.f28570b.f28572b.j(e7);
                return;
            }
            c cVar = this.f28570b;
            cVar.f28572b.j((Exception) e7.getCause());
        } catch (Exception e8) {
            this.f28570b.f28572b.j(e8);
        }
    }
}
