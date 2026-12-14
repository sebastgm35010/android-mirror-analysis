package j$.time;

import j$.time.chrono.AbstractC0885a;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements j$.time.temporal.m, j$.time.temporal.n, Comparable, Serializable {
    private static final long serialVersionUID = -939150713474957432L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48305b;

    static {
        j$.time.format.q qVar = new j$.time.format.q();
        qVar.f("--");
        qVar.k(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        qVar.e('-');
        qVar.k(j$.time.temporal.a.DAY_OF_MONTH, 2);
        qVar.v();
    }

    private q(int i7, int i8) {
        this.f48304a = i7;
        this.f48305b = i8;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    static q v(DataInput dataInput) throws IOException {
        byte b7 = dataInput.readByte();
        byte b8 = dataInput.readByte();
        o oVarJ = o.J(b7);
        Objects.requireNonNull(oVarJ, "month");
        j$.time.temporal.a.DAY_OF_MONTH.Z(b8);
        if (b8 <= oVarJ.H()) {
            return new q(oVarJ.n(), b8);
        }
        throw new C0884c("Illegal value for DayOfMonth field, value " + ((int) b8) + " is not valid for month " + oVarJ.name());
    }

    private Object writeReplace() {
        return new v((byte) 13, this);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        return sVar == j$.time.temporal.r.a() ? j$.time.chrono.t.f48208d : super.b(sVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        if (!((AbstractC0885a) j$.time.chrono.m.Q(lVar)).equals(j$.time.chrono.t.f48208d)) {
            throw new C0884c("Adjustment only supported on ISO date-time");
        }
        j$.time.temporal.l lVarL = lVar.l(this.f48304a, j$.time.temporal.a.MONTH_OF_YEAR);
        j$.time.temporal.a aVar = j$.time.temporal.a.DAY_OF_MONTH;
        return lVarL.l(Math.min(lVarL.e(aVar).d(), this.f48305b), aVar);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        q qVar = (q) obj;
        int i7 = this.f48304a - qVar.f48304a;
        return i7 == 0 ? this.f48305b - qVar.f48305b : i7;
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar == j$.time.temporal.a.MONTH_OF_YEAR || pVar == j$.time.temporal.a.DAY_OF_MONTH;
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        int i7;
        if (pVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return pVar.v();
        }
        if (pVar != j$.time.temporal.a.DAY_OF_MONTH) {
            return super.e(pVar);
        }
        int i8 = this.f48304a;
        o oVarJ = o.J(i8);
        oVarJ.getClass();
        int i9 = n.f48300a[oVarJ.ordinal()];
        if (i9 != 1) {
            i7 = (i9 == 2 || i9 == 3 || i9 == 4 || i9 == 5) ? 30 : 31;
        } else {
            i7 = 28;
        }
        return j$.time.temporal.u.k(i7, o.J(i8).H());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f48304a == qVar.f48304a && this.f48305b == qVar.f48305b;
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        int i7;
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        int i8 = p.f48303a[((j$.time.temporal.a) pVar).ordinal()];
        if (i8 == 1) {
            i7 = this.f48305b;
        } else {
            if (i8 != 2) {
                throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
            }
            i7 = this.f48304a;
        }
        return i7;
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        return e(pVar).a(f(pVar), pVar);
    }

    public final int hashCode() {
        return (this.f48304a << 6) + this.f48305b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(10);
        sb.append("--");
        int i7 = this.f48304a;
        sb.append(i7 < 10 ? "0" : "");
        sb.append(i7);
        int i8 = this.f48305b;
        sb.append(i8 < 10 ? "-0" : "-");
        sb.append(i8);
        return sb.toString();
    }

    final void x(DataOutput dataOutput) {
        dataOutput.writeByte(this.f48304a);
        dataOutput.writeByte(this.f48305b);
    }
}
