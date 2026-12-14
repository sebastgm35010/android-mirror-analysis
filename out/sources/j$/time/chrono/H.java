package j$.time.chrono;

import j$.time.C0884c;
import j$.time.Instant;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends AbstractC0885a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final H f48168d = new H();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    private H() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final String F() {
        return "buddhist";
    }

    @Override // j$.time.chrono.m
    public final String L() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.m
    public final n T(int i7) {
        if (i7 == 0) {
            return K.BEFORE_BE;
        }
        if (i7 == 1) {
            return K.BE;
        }
        throw new C0884c("Invalid era: " + i7);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0886b o(j$.time.temporal.m mVar) {
        return mVar instanceof J ? (J) mVar : new J(j$.time.i.H(mVar));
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
        int i7 = G.f48167a[aVar.ordinal()];
        if (i7 == 1) {
            j$.time.temporal.u uVarV = j$.time.temporal.a.PROLEPTIC_MONTH.v();
            return j$.time.temporal.u.j(uVarV.e() + 6516, uVarV.d() + 6516);
        }
        if (i7 == 2) {
            j$.time.temporal.u uVarV2 = j$.time.temporal.a.YEAR.v();
            return j$.time.temporal.u.k((-(uVarV2.e() + 543)) + 1, uVarV2.d() + 543);
        }
        if (i7 != 3) {
            return aVar.v();
        }
        j$.time.temporal.u uVarV3 = j$.time.temporal.a.YEAR.v();
        return j$.time.temporal.u.j(uVarV3.e() + 543, uVarV3.d() + 543);
    }
}
