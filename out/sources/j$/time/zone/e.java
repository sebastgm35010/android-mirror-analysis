package j$.time.zone;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.blankj.utilcode.constant.CacheConstants;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.search.result.SearchAddress;
import j$.time.B;
import j$.time.EnumC0897e;
import j$.time.chrono.t;
import j$.time.k;
import j$.time.m;
import j$.time.o;
import j$.time.temporal.n;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f48371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f48372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC0897e f48373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f48374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f48375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f48376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final B f48377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final B f48378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final B f48379i;

    e(o oVar, int i7, EnumC0897e enumC0897e, m mVar, boolean z6, d dVar, B b7, B b8, B b9) {
        this.f48371a = oVar;
        this.f48372b = (byte) i7;
        this.f48373c = enumC0897e;
        this.f48374d = mVar;
        this.f48375e = z6;
        this.f48376f = dVar;
        this.f48377g = b7;
        this.f48378h = b8;
        this.f48379i = b9;
    }

    static e b(DataInput dataInput) {
        B bB0;
        B bB1;
        int i7 = dataInput.readInt();
        o oVarJ = o.J(i7 >>> 28);
        int i8 = ((264241152 & i7) >>> 22) - 32;
        int i9 = (3670016 & i7) >>> 19;
        EnumC0897e enumC0897eV = i9 == 0 ? null : EnumC0897e.v(i9);
        int i10 = (507904 & i7) >>> 14;
        d dVar = d.values()[(i7 & 12288) >>> 12];
        int i11 = (i7 & 4080) >>> 4;
        int i12 = (i7 & 12) >>> 2;
        int i13 = i7 & 3;
        m mVarC0 = i10 == 31 ? m.c0(dataInput.readInt()) : m.a0(i10 % 24);
        B bB2 = B.b0(i11 == 255 ? dataInput.readInt() : (i11 - 128) * TypedValues.Custom.TYPE_INT);
        if (i12 == 3) {
            bB0 = B.b0(dataInput.readInt());
        } else {
            bB0 = B.b0((i12 * 1800) + bB2.Y());
        }
        B b7 = bB0;
        if (i13 == 3) {
            bB1 = B.b0(dataInput.readInt());
        } else {
            bB1 = B.b0((i13 * 1800) + bB2.Y());
        }
        boolean z6 = i10 == 24;
        Objects.requireNonNull(oVarJ, "month");
        Objects.requireNonNull(mVarC0, "time");
        Objects.requireNonNull(dVar, "timeDefnition");
        if (i8 < -28 || i8 > 31 || i8 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z6 && !mVarC0.equals(m.f48294g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (mVarC0.Y() == 0) {
            return new e(oVarJ, i8, enumC0897eV, mVarC0, z6, dVar, bB2, b7, bB1);
        }
        throw new IllegalArgumentException("Time's nano-of-second must be zero");
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final b a(int i7) {
        j$.time.i iVarF0;
        n nVar;
        int iY;
        B b7;
        EnumC0897e enumC0897e = this.f48373c;
        o oVar = this.f48371a;
        final int i8 = 1;
        byte b8 = this.f48372b;
        if (b8 < 0) {
            t.f48208d.getClass();
            iVarF0 = j$.time.i.f0(i7, oVar, oVar.x(t.x(i7)) + 1 + b8);
            if (enumC0897e != null) {
                final int iN = enumC0897e.n();
                nVar = new n() { // from class: j$.time.temporal.o
                    @Override // j$.time.temporal.n
                    public final l c(l lVar) {
                        int i9 = i8;
                        int i10 = iN;
                        switch (i9) {
                            case 0:
                                int iH = lVar.h(a.DAY_OF_WEEK);
                                if (iH == i10) {
                                    return lVar;
                                }
                                int i11 = iH - i10;
                                return lVar.m(i11 >= 0 ? 7 - i11 : -i11, ChronoUnit.DAYS);
                            default:
                                int iH2 = lVar.h(a.DAY_OF_WEEK);
                                if (iH2 == i10) {
                                    return lVar;
                                }
                                int i12 = i10 - iH2;
                                return lVar.a(i12 >= 0 ? 7 - i12 : -i12, ChronoUnit.DAYS);
                        }
                    }
                };
                iVarF0 = iVarF0.i(nVar);
            }
        } else {
            iVarF0 = j$.time.i.f0(i7, oVar, b8);
            if (enumC0897e != null) {
                final int iN2 = enumC0897e.n();
                final int i9 = 0;
                nVar = new n() { // from class: j$.time.temporal.o
                    @Override // j$.time.temporal.n
                    public final l c(l lVar) {
                        int i10 = i9;
                        int i11 = iN2;
                        switch (i10) {
                            case 0:
                                int iH = lVar.h(a.DAY_OF_WEEK);
                                if (iH == i11) {
                                    return lVar;
                                }
                                int i12 = iH - i11;
                                return lVar.m(i12 >= 0 ? 7 - i12 : -i12, ChronoUnit.DAYS);
                            default:
                                int iH2 = lVar.h(a.DAY_OF_WEEK);
                                if (iH2 == i11) {
                                    return lVar;
                                }
                                int i13 = i11 - iH2;
                                return lVar.a(i13 >= 0 ? 7 - i13 : -i13, ChronoUnit.DAYS);
                        }
                    }
                };
                iVarF0 = iVarF0.i(nVar);
            }
        }
        if (this.f48375e) {
            iVarF0 = iVarF0.i0(1L);
        }
        k kVarE0 = k.e0(iVarF0, this.f48374d);
        d dVar = this.f48376f;
        dVar.getClass();
        int i10 = c.f48369a[dVar.ordinal()];
        B b9 = this.f48378h;
        if (i10 != 1) {
            if (i10 == 2) {
                iY = b9.Y();
                b7 = this.f48377g;
            }
            return new b(kVarE0, b9, this.f48379i);
        }
        iY = b9.Y();
        b7 = B.f48140e;
        kVarE0 = kVarE0.h0(iY - b7.Y());
        return new b(kVarE0, b9, this.f48379i);
    }

    final void c(DataOutput dataOutput) {
        int iK;
        m mVar = this.f48374d;
        boolean z6 = this.f48375e;
        int iK0 = z6 ? 86400 : mVar.k0();
        int iY = this.f48377g.Y();
        B b7 = this.f48378h;
        int iY2 = b7.Y() - iY;
        B b8 = this.f48379i;
        int iY3 = b8.Y() - iY;
        if (iK0 % CacheConstants.HOUR == 0) {
            iK = z6 ? 24 : mVar.K();
        } else {
            iK = 31;
        }
        int i7 = iY % TypedValues.Custom.TYPE_INT == 0 ? (iY / TypedValues.Custom.TYPE_INT) + 128 : 255;
        int i8 = (iY2 == 0 || iY2 == 1800 || iY2 == 3600) ? iY2 / 1800 : 3;
        int i9 = (iY3 == 0 || iY3 == 1800 || iY3 == 3600) ? iY3 / 1800 : 3;
        EnumC0897e enumC0897e = this.f48373c;
        dataOutput.writeInt((this.f48371a.n() << 28) + ((this.f48372b + 32) << 22) + ((enumC0897e == null ? 0 : enumC0897e.n()) << 19) + (iK << 14) + (this.f48376f.ordinal() << 12) + (i7 << 4) + (i8 << 2) + i9);
        if (iK == 31) {
            dataOutput.writeInt(iK0);
        }
        if (i7 == 255) {
            dataOutput.writeInt(iY);
        }
        if (i8 == 3) {
            dataOutput.writeInt(b7.Y());
        }
        if (i9 == 3) {
            dataOutput.writeInt(b8.Y());
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f48371a == eVar.f48371a && this.f48372b == eVar.f48372b && this.f48373c == eVar.f48373c && this.f48376f == eVar.f48376f && this.f48374d.equals(eVar.f48374d) && this.f48375e == eVar.f48375e && this.f48377g.equals(eVar.f48377g) && this.f48378h.equals(eVar.f48378h) && this.f48379i.equals(eVar.f48379i);
    }

    public final int hashCode() {
        int iK0 = ((this.f48374d.k0() + (this.f48375e ? 1 : 0)) << 15) + (this.f48371a.ordinal() << 11) + ((this.f48372b + 32) << 5);
        EnumC0897e enumC0897e = this.f48373c;
        return ((this.f48377g.hashCode() ^ (this.f48376f.ordinal() + (iK0 + ((enumC0897e == null ? 7 : enumC0897e.ordinal()) << 2)))) ^ this.f48378h.hashCode()) ^ this.f48379i.hashCode();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TransitionRule[");
        B b7 = this.f48378h;
        B b8 = this.f48379i;
        sb.append(b7.compareTo(b8) > 0 ? "Gap " : "Overlap ");
        sb.append(b7);
        sb.append(" to ");
        sb.append(b8);
        sb.append(SearchAddress.SEPARATOR);
        o oVar = this.f48371a;
        byte b9 = this.f48372b;
        EnumC0897e enumC0897e = this.f48373c;
        if (enumC0897e == null) {
            sb.append(oVar.name());
            sb.append(' ');
            sb.append((int) b9);
        } else {
            if (b9 == -1) {
                sb.append(enumC0897e.name());
                str = " on or before last day of ";
            } else if (b9 < 0) {
                sb.append(enumC0897e.name());
                sb.append(" on or before last day minus ");
                sb.append((-b9) - 1);
                str = " of ";
            } else {
                sb.append(enumC0897e.name());
                sb.append(" on or after ");
                sb.append(oVar.name());
                sb.append(' ');
                sb.append((int) b9);
            }
            sb.append(str);
            sb.append(oVar.name());
        }
        sb.append(" at ");
        sb.append(this.f48375e ? "24:00" : this.f48374d.toString());
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb.append(this.f48376f);
        sb.append(", standard offset ");
        sb.append(this.f48377g);
        sb.append(']');
        return sb.toString();
    }
}
