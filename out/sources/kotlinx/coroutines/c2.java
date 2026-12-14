package kotlinx.coroutines;

/* JADX INFO: loaded from: classes7.dex */
public class c2 extends h2 implements b0 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final boolean f52816f0;

    public c2(z1 z1Var) {
        super(true);
        j0(z1Var);
        this.f52816f0 = M0();
    }

    private final boolean M0() {
        h2 h2VarD;
        v vVarF0 = f0();
        w wVar = vVarF0 instanceof w ? (w) vVarF0 : null;
        if (wVar != null && (h2VarD = wVar.D()) != null) {
            while (!h2VarD.c0()) {
                v vVarF1 = h2VarD.f0();
                w wVar2 = vVarF1 instanceof w ? (w) vVarF1 : null;
                if (wVar2 == null || (h2VarD = wVar2.D()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.h2
    public boolean c0() {
        return this.f52816f0;
    }

    @Override // kotlinx.coroutines.h2
    public boolean d0() {
        return true;
    }
}
