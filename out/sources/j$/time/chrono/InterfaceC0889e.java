package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.util.Objects;

/* JADX INFO: renamed from: j$.time.chrono.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0889e extends j$.time.temporal.l, j$.time.temporal.n, Comparable {
    InterfaceC0894j C(j$.time.B b7);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: I */
    default int compareTo(InterfaceC0889e interfaceC0889e) {
        int iCompareTo = k().compareTo(interfaceC0889e.k());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = j().compareTo(interfaceC0889e.j());
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        return ((AbstractC0885a) g()).L().compareTo(interfaceC0889e.g().L());
    }

    default long X(j$.time.B b7) {
        Objects.requireNonNull(b7, "offset");
        return ((k().M() * 86400) + ((long) j().k0())) - ((long) b7.Y());
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    default InterfaceC0889e a(long j7, TemporalUnit temporalUnit) {
        return C0891g.v(g(), super.a(j7, temporalUnit));
    }

    @Override // j$.time.temporal.m
    default Object b(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.g() || sVar == j$.time.temporal.r.f() || sVar == j$.time.temporal.r.d()) {
            return null;
        }
        if (sVar == j$.time.temporal.r.c()) {
            return j();
        }
        if (sVar == j$.time.temporal.r.a()) {
            return g();
        }
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.NANOS : sVar.a(this);
    }

    @Override // j$.time.temporal.n
    default j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.l(k().M(), j$.time.temporal.a.EPOCH_DAY).l(j().j0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default m g() {
        return k().g();
    }

    j$.time.m j();

    InterfaceC0886b k();
}
