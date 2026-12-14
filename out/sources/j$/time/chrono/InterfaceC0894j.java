package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.chrono.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0894j extends j$.time.temporal.l, Comparable {
    @Override // 
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    default InterfaceC0894j i(j$.time.temporal.n nVar) {
        return l.v(g(), nVar.c(this));
    }

    j$.time.A E();

    InterfaceC0889e P();

    default long V() {
        return ((k().M() * 86400) + ((long) j().k0())) - ((long) w().Y());
    }

    default InterfaceC0894j a(long j7, TemporalUnit temporalUnit) {
        return l.v(g(), super.a(j7, temporalUnit));
    }

    @Override // j$.time.temporal.m
    default Object b(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.f() || sVar == j$.time.temporal.r.g()) {
            return E();
        }
        if (sVar == j$.time.temporal.r.d()) {
            return w();
        }
        if (sVar == j$.time.temporal.r.c()) {
            return j();
        }
        if (sVar == j$.time.temporal.r.a()) {
            return g();
        }
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.NANOS : sVar.a(this);
    }

    @Override // j$.time.temporal.m
    default j$.time.temporal.u e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return (pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.OFFSET_SECONDS) ? pVar.v() : P().e(pVar);
        }
        return pVar.R(this);
    }

    @Override // j$.time.temporal.m
    default long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        int i7 = AbstractC0893i.f48184a[((j$.time.temporal.a) pVar).ordinal()];
        if (i7 != 1) {
            return i7 != 2 ? P().f(pVar) : w().Y();
        }
        return V();
    }

    default m g() {
        return k().g();
    }

    @Override // j$.time.temporal.m
    default int h(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return super.h(pVar);
        }
        int i7 = AbstractC0893i.f48184a[((j$.time.temporal.a) pVar).ordinal()];
        if (i7 != 1) {
            return i7 != 2 ? P().h(pVar) : w().Y();
        }
        throw new j$.time.temporal.t("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    default j$.time.m j() {
        return P().j();
    }

    default InterfaceC0886b k() {
        return P().k();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    default int compareTo(InterfaceC0894j interfaceC0894j) {
        int iCompare = Long.compare(V(), interfaceC0894j.V());
        if (iCompare != 0) {
            return iCompare;
        }
        int iY = j().Y() - interfaceC0894j.j().Y();
        if (iY != 0) {
            return iY;
        }
        int iCompareTo = P().compareTo(interfaceC0894j.P());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = E().L().compareTo(interfaceC0894j.E().L());
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        return ((AbstractC0885a) g()).L().compareTo(interfaceC0894j.g().L());
    }

    j$.time.B w();

    InterfaceC0894j y(j$.time.A a7);
}
