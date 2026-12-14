package j$.time.chrono;

import j$.time.Instant;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends AbstractC0885a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f48211d = new w();
    private static final long serialVersionUID = 459996390165777884L;

    private w() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final String F() {
        return "japanese";
    }

    @Override // j$.time.chrono.m
    public final String L() {
        return "Japanese";
    }

    @Override // j$.time.chrono.m
    public final n T(int i7) {
        return z.t(i7);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0886b o(j$.time.temporal.m mVar) {
        return mVar instanceof y ? (y) mVar : new y(j$.time.i.H(mVar));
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
        long jA0;
        long jN;
        switch (v.f48210a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new j$.time.temporal.t("Unsupported field: " + aVar);
            case 5:
                return j$.time.temporal.u.k(z.x(), 999999999 - z.q().r().a0());
            case 6:
                return j$.time.temporal.u.k(z.v(), j$.time.temporal.a.DAY_OF_YEAR.v().d());
            case 7:
                jA0 = y.f48213d.a0();
                jN = 999999999;
                break;
            case 8:
                jA0 = z.f48217d.n();
                jN = z.q().n();
                break;
            default:
                return aVar.v();
        }
        return j$.time.temporal.u.j(jA0, jN);
    }
}
