package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 extends d1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f52852a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Continuation f52853b;

    @Override // d1.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(z zVar) {
        if (this.f52852a >= 0) {
            return false;
        }
        this.f52852a = zVar.X();
        return true;
    }

    @Override // d1.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Continuation[] b(z zVar) {
        long j7 = this.f52852a;
        this.f52852a = -1L;
        this.f52853b = null;
        return zVar.W(j7);
    }
}
