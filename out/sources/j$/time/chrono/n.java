package j$.time.chrono;

import j$.time.AbstractC0896d;
import j$.time.temporal.ChronoUnit;

/* JADX INFO: loaded from: classes2.dex */
public interface n extends j$.time.temporal.m, j$.time.temporal.n {
    @Override // j$.time.temporal.m
    default Object b(j$.time.temporal.s sVar) {
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.ERAS : super.b(sVar);
    }

    @Override // j$.time.temporal.n
    default j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.l(n(), j$.time.temporal.a.ERA);
    }

    @Override // j$.time.temporal.m
    default boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar == j$.time.temporal.a.ERA;
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.m
    default j$.time.temporal.u e(j$.time.temporal.p pVar) {
        return super.e(pVar);
    }

    @Override // j$.time.temporal.m
    default long f(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.ERA) {
            return n();
        }
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.m
    default int h(j$.time.temporal.p pVar) {
        return pVar == j$.time.temporal.a.ERA ? n() : super.h(pVar);
    }

    int n();
}
