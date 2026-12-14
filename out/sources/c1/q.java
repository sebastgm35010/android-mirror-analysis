package c1;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.j0;

/* JADX INFO: loaded from: classes7.dex */
public class q extends a {
    public q(Function1 function1) {
        super(function1);
    }

    @Override // c1.a
    protected final boolean L() {
        return true;
    }

    @Override // c1.a
    protected final boolean M() {
        return true;
    }

    @Override // c1.a
    protected void P(Object obj, m mVar) {
        j0 j0VarC = null;
        if (obj != null) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                j0 j0VarC2 = null;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    y yVar = (y) arrayList.get(size);
                    if (yVar instanceof c.a) {
                        Function1 function1 = this.f1780b;
                        j0VarC2 = function1 != null ? kotlinx.coroutines.internal.t.c(function1, ((c.a) yVar).f1782h0, j0VarC2) : null;
                    } else {
                        yVar.E(mVar);
                    }
                }
                j0VarC = j0VarC2;
            } else {
                y yVar2 = (y) obj;
                if (yVar2 instanceof c.a) {
                    Function1 function2 = this.f1780b;
                    if (function2 != null) {
                        j0VarC = kotlinx.coroutines.internal.t.c(function2, ((c.a) yVar2).f1782h0, null);
                    }
                } else {
                    yVar2.E(mVar);
                }
            }
        }
        if (j0VarC != null) {
            throw j0VarC;
        }
    }

    @Override // c1.c
    protected final boolean u() {
        return false;
    }

    @Override // c1.c
    protected final boolean v() {
        return false;
    }

    @Override // c1.c
    protected Object x(Object obj) {
        w wVarZ;
        do {
            Object objX = super.x(obj);
            kotlinx.coroutines.internal.z zVar = b.f1773b;
            if (objX == zVar) {
                return zVar;
            }
            if (objX != b.f1774c) {
                if (objX instanceof m) {
                    return objX;
                }
                throw new IllegalStateException(("Invalid offerInternal result " + objX).toString());
            }
            wVarZ = z(obj);
            if (wVarZ == null) {
                return zVar;
            }
        } while (!(wVarZ instanceof m));
        return wVarZ;
    }
}
