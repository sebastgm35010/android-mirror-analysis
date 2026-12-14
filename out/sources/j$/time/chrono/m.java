package j$.time.chrono;

import j$.time.C0884c;
import j$.time.Instant;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface m extends Comparable {
    static m Q(j$.time.temporal.m mVar) {
        Objects.requireNonNull(mVar, "temporal");
        m mVar2 = (m) mVar.b(j$.time.temporal.r.a());
        t tVar = t.f48208d;
        if (mVar2 != null) {
            return mVar2;
        }
        Objects.requireNonNull(tVar, "defaultObj");
        return tVar;
    }

    String F();

    String L();

    n T(int i7);

    InterfaceC0886b o(j$.time.temporal.m mVar);

    default InterfaceC0889e s(j$.time.k kVar) {
        try {
            return o(kVar).S(j$.time.m.H(kVar));
        } catch (C0884c e7) {
            throw new C0884c("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + j$.time.k.class, e7);
        }
    }

    InterfaceC0894j t(Instant instant, j$.time.A a7);
}
