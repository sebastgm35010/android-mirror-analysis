package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes7.dex */
final class z extends h2 implements y {
    public z(z1 z1Var) {
        super(true);
        j0(z1Var);
    }

    @Override // kotlinx.coroutines.u0
    public Object c(Continuation continuation) throws Throwable {
        Object objL = L(continuation);
        kotlin.coroutines.intrinsics.a.c();
        return objL;
    }

    @Override // kotlinx.coroutines.h2
    public boolean d0() {
        return true;
    }

    @Override // kotlinx.coroutines.u0
    public Object getCompleted() {
        return Z();
    }

    @Override // kotlinx.coroutines.y
    public boolean j(Throwable th) {
        return o0(new d0(th, false, 2, null));
    }

    @Override // kotlinx.coroutines.y
    public boolean l(Object obj) {
        return o0(obj);
    }
}
