package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
final class o implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j$.time.temporal.p f48250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f48251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f48252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile k f48253d;

    o(j$.time.temporal.a aVar, y yVar, c cVar) {
        this.f48250a = aVar;
        this.f48251b = yVar;
        this.f48252c = cVar;
    }

    @Override // j$.time.format.h
    public final boolean n(s sVar, StringBuilder sb) {
        Long lE = sVar.e(this.f48250a);
        if (lE == null) {
            return false;
        }
        j$.time.chrono.m mVar = (j$.time.chrono.m) sVar.d().b(j$.time.temporal.r.a());
        String strC = (mVar == null || mVar == j$.time.chrono.t.f48208d) ? this.f48252c.c(this.f48250a, lE.longValue(), this.f48251b, sVar.c()) : this.f48252c.b(mVar, this.f48250a, lE.longValue(), this.f48251b, sVar.c());
        if (strC != null) {
            sb.append(strC);
            return true;
        }
        if (this.f48253d == null) {
            this.f48253d = new k(this.f48250a, 1, 19, x.NORMAL);
        }
        return this.f48253d.n(sVar, sb);
    }

    public final String toString() {
        StringBuilder sb;
        y yVar = y.FULL;
        j$.time.temporal.p pVar = this.f48250a;
        y yVar2 = this.f48251b;
        if (yVar2 == yVar) {
            sb = new StringBuilder("Text(");
            sb.append(pVar);
        } else {
            sb = new StringBuilder("Text(");
            sb.append(pVar);
            sb.append(",");
            sb.append(yVar2);
        }
        sb.append(")");
        return sb.toString();
    }
}
