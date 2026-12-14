package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes7.dex */
public abstract class s {
    public static final void a(p pVar, f1 f1Var) {
        pVar.w(new g1(f1Var));
    }

    public static final q b(Continuation continuation) {
        if (!(continuation instanceof kotlinx.coroutines.internal.f)) {
            return new q(continuation, 1);
        }
        q qVarK = ((kotlinx.coroutines.internal.f) continuation).k();
        if (qVarK != null) {
            if (!qVarK.J()) {
                qVarK = null;
            }
            if (qVarK != null) {
                return qVarK;
            }
        }
        return new q(continuation, 2);
    }

    public static final void c(p pVar, kotlinx.coroutines.internal.m mVar) {
        pVar.w(new r2(mVar));
    }
}
