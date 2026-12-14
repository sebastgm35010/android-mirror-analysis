package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53103a = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_cur");

    @NotNull
    private volatile /* synthetic */ Object _cur;

    public n(boolean z6) {
        this._cur = new o(8, z6);
    }

    public final boolean a(Object obj) {
        while (true) {
            o oVar = (o) this._cur;
            int iA = oVar.a(obj);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                androidx.concurrent.futures.a.a(f53103a, this, oVar, oVar.i());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            o oVar = (o) this._cur;
            if (oVar.d()) {
                return;
            } else {
                androidx.concurrent.futures.a.a(f53103a, this, oVar, oVar.i());
            }
        }
    }

    public final int c() {
        return ((o) this._cur).f();
    }

    public final Object d() {
        while (true) {
            o oVar = (o) this._cur;
            Object objJ = oVar.j();
            if (objJ != o.f53107h) {
                return objJ;
            }
            androidx.concurrent.futures.a.a(f53103a, this, oVar, oVar.i());
        }
    }
}
