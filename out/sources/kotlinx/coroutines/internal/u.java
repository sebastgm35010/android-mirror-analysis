package kotlinx.coroutines.internal;

import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class u {
    public abstract c a();

    public final boolean b(u uVar) {
        c cVarA;
        c cVarA2 = a();
        return (cVarA2 == null || (cVarA = uVar.a()) == null || cVarA2.f() >= cVarA.f()) ? false : true;
    }

    public abstract Object c(Object obj);

    public String toString() {
        return r0.a(this) + '@' + r0.b(this);
    }
}
