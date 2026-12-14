package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g2 extends f0 implements f1, u1 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public h2 f53025h0;

    public final h2 D() {
        h2 h2Var = this.f53025h0;
        if (h2Var != null) {
            return h2Var;
        }
        Intrinsics.B("job");
        return null;
    }

    public final void E(h2 h2Var) {
        this.f53025h0 = h2Var;
    }

    @Override // kotlinx.coroutines.u1
    public m2 c() {
        return null;
    }

    @Override // kotlinx.coroutines.f1
    public void dispose() {
        D().A0(this);
    }

    @Override // kotlinx.coroutines.u1
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.m
    public String toString() {
        return r0.a(this) + '@' + r0.b(this) + "[job@" + r0.b(D()) + ']';
    }
}
