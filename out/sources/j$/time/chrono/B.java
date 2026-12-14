package j$.time.chrono;

import j$.time.C0884c;
import j$.time.Instant;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends AbstractC0885a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B f48161d = new B();
    private static final long serialVersionUID = 1039765215346859963L;

    private B() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final String F() {
        return "roc";
    }

    @Override // j$.time.chrono.m
    public final String L() {
        return "Minguo";
    }

    @Override // j$.time.chrono.m
    public final n T(int i7) {
        if (i7 == 0) {
            return E.BEFORE_ROC;
        }
        if (i7 == 1) {
            return E.ROC;
        }
        throw new C0884c("Invalid era: " + i7);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0886b o(j$.time.temporal.m mVar) {
        return mVar instanceof D ? (D) mVar : new D(j$.time.i.H(mVar));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0889e s(j$.time.k kVar) {
        return super.s(kVar);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0894j t(Instant instant, j$.time.A a7) {
        return l.H(this, instant, a7);
    }

    Object writeReplace() {
        return new F((byte) 1, this);
    }

    public final j$.time.temporal.u x(j$.time.temporal.a aVar) {
        int i7 = A.f48160a[aVar.ordinal()];
        if (i7 == 1) {
            j$.time.temporal.u uVarV = j$.time.temporal.a.PROLEPTIC_MONTH.v();
            return j$.time.temporal.u.j(uVarV.e() - 22932, uVarV.d() - 22932);
        }
        if (i7 == 2) {
            j$.time.temporal.u uVarV2 = j$.time.temporal.a.YEAR.v();
            return j$.time.temporal.u.k(uVarV2.d() - 1911, (-uVarV2.e()) + 1912);
        }
        if (i7 != 3) {
            return aVar.v();
        }
        j$.time.temporal.u uVarV3 = j$.time.temporal.a.YEAR.v();
        return j$.time.temporal.u.j(uVarV3.e() - 1911, uVarV3.d() - 1911);
    }
}
