package no.nordicsemi.android.support.v18.scanner;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
class o extends z5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f58952a;

    o(z5.l lVar) {
        this.f58952a = new WeakReference(lVar);
    }

    @Override // z5.l
    public void a(List list) {
        z5.l lVar = (z5.l) this.f58952a.get();
        if (lVar != null) {
            lVar.a(list);
        }
    }

    @Override // z5.l
    public void b(int i7) {
        z5.l lVar = (z5.l) this.f58952a.get();
        if (lVar != null) {
            lVar.b(i7);
        }
    }

    @Override // z5.l
    public void c(int i7, ScanResult scanResult) {
        z5.l lVar = (z5.l) this.f58952a.get();
        if (lVar != null) {
            lVar.c(i7, scanResult);
        }
    }

    z5.l d() {
        return (z5.l) this.f58952a.get();
    }

    boolean e() {
        return this.f58952a.get() == null;
    }
}
