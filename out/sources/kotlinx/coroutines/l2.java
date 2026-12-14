package kotlinx.coroutines;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l2 extends j0 {
    @Override // kotlinx.coroutines.j0
    public j0 limitedParallelism(int i7) {
        kotlinx.coroutines.internal.j.a(i7);
        return this;
    }

    public abstract l2 p();

    protected final String q() {
        l2 l2VarP;
        l2 l2VarC = d1.c();
        if (this == l2VarC) {
            return "Dispatchers.Main";
        }
        try {
            l2VarP = l2VarC.p();
        } catch (UnsupportedOperationException unused) {
            l2VarP = null;
        }
        if (this == l2VarP) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
