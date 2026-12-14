package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a0 {
    public static final y a(z1 z1Var) {
        return new z(z1Var);
    }

    public static /* synthetic */ y b(z1 z1Var, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z1Var = null;
        }
        return a(z1Var);
    }

    public static final boolean c(y yVar, Object obj) {
        Throwable thD = Result.d(obj);
        return thD == null ? yVar.l(obj) : yVar.j(thD);
    }
}
