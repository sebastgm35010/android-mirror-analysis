package j$.time.chrono;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import j$.time.AbstractC0896d;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.Serializable;

/* JADX INFO: renamed from: j$.time.chrono.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0888d implements InterfaceC0886b, j$.time.temporal.l, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    AbstractC0888d() {
    }

    static InterfaceC0886b v(m mVar, j$.time.temporal.l lVar) {
        InterfaceC0886b interfaceC0886b = (InterfaceC0886b) lVar;
        AbstractC0885a abstractC0885a = (AbstractC0885a) mVar;
        if (abstractC0885a.equals(interfaceC0886b.g())) {
            return interfaceC0886b;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + abstractC0885a.L() + ", actual: " + interfaceC0886b.g().L());
    }

    abstract InterfaceC0886b H(long j7);

    abstract InterfaceC0886b J(long j7);

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public InterfaceC0886b i(j$.time.temporal.n nVar) {
        return v(g(), nVar.c(this));
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public InterfaceC0886b a(long j7, TemporalUnit temporalUnit) {
        return super.a(j7, temporalUnit);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC0886b) && compareTo((InterfaceC0886b) obj) == 0;
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public int hashCode() {
        long jM = M();
        return ((int) (jM ^ (jM >>> 32))) ^ ((AbstractC0885a) g()).hashCode();
    }

    @Override // j$.time.temporal.l
    public InterfaceC0886b l(long j7, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        return v(g(), pVar.J(this, j7));
    }

    @Override // j$.time.temporal.l
    public InterfaceC0886b m(long j7, TemporalUnit temporalUnit) {
        boolean z6 = temporalUnit instanceof ChronoUnit;
        if (!z6) {
            if (!z6) {
                return v(g(), temporalUnit.x(this, j7));
            }
            throw new j$.time.temporal.t("Unsupported unit: " + temporalUnit);
        }
        switch (AbstractC0887c.f48175a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return x(j7);
            case 2:
                return x(Math.multiplyExact(j7, 7));
            case 3:
                return H(j7);
            case 4:
                return J(j7);
            case 5:
                return J(Math.multiplyExact(j7, 10));
            case 6:
                return J(Math.multiplyExact(j7, 100));
            case 7:
                return J(Math.multiplyExact(j7, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return l(Math.addExact(f(aVar), j7), (j$.time.temporal.p) aVar);
            default:
                throw new j$.time.temporal.t("Unsupported unit: " + temporalUnit);
        }
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public String toString() {
        long jF = f(j$.time.temporal.a.YEAR_OF_ERA);
        long jF2 = f(j$.time.temporal.a.MONTH_OF_YEAR);
        long jF3 = f(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(((AbstractC0885a) g()).L());
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb.append(p());
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb.append(jF);
        sb.append(jF2 < 10 ? "-0" : "-");
        sb.append(jF2);
        sb.append(jF3 < 10 ? "-0" : "-");
        sb.append(jF3);
        return sb.toString();
    }

    abstract InterfaceC0886b x(long j7);
}
