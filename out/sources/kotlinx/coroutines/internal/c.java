package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53065a = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_consensus");

    @NotNull
    private volatile /* synthetic */ Object _consensus = b.f53062a;

    @Override // kotlinx.coroutines.internal.u
    public c a() {
        return this;
    }

    @Override // kotlinx.coroutines.internal.u
    public final Object c(Object obj) {
        Object objE = this._consensus;
        if (objE == b.f53062a) {
            objE = e(g(obj));
        }
        d(obj, objE);
        return objE;
    }

    public abstract void d(Object obj, Object obj2);

    public final Object e(Object obj) {
        Object obj2 = this._consensus;
        Object obj3 = b.f53062a;
        if (obj2 != obj3) {
            return obj2;
        }
        return androidx.concurrent.futures.a.a(f53065a, this, obj3, obj) ? obj : this._consensus;
    }

    public long f() {
        return 0L;
    }

    public abstract Object g(Object obj);
}
