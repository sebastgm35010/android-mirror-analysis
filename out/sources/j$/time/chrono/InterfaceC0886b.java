package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.chrono.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0886b extends j$.time.temporal.l, j$.time.temporal.n, Comparable {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: G */
    default int compareTo(InterfaceC0886b interfaceC0886b) {
        int iCompare = Long.compare(M(), interfaceC0886b.M());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((AbstractC0885a) g()).L().compareTo(interfaceC0886b.g().L());
    }

    default long M() {
        return f(j$.time.temporal.a.EPOCH_DAY);
    }

    default InterfaceC0889e S(j$.time.m mVar) {
        return C0891g.x(this, mVar);
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    default InterfaceC0886b a(long j7, TemporalUnit temporalUnit) {
        return AbstractC0888d.v(g(), super.a(j7, temporalUnit));
    }

    @Override // j$.time.temporal.m
    default Object b(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.g() || sVar == j$.time.temporal.r.f() || sVar == j$.time.temporal.r.d() || sVar == j$.time.temporal.r.c()) {
            return null;
        }
        if (sVar == j$.time.temporal.r.a()) {
            return g();
        }
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.DAYS : sVar.a(this);
    }

    @Override // j$.time.temporal.n
    default j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.l(M(), j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.m
    default boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar.n();
        }
        return pVar != null && pVar.H(this);
    }

    m g();

    int hashCode();

    @Override // j$.time.temporal.l
    InterfaceC0886b l(long j7, j$.time.temporal.p pVar);

    @Override // j$.time.temporal.l
    InterfaceC0886b m(long j7, TemporalUnit temporalUnit);

    default n p() {
        return g().T(h(j$.time.temporal.a.ERA));
    }

    String toString();
}
