package j$.time;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.blankj.utilcode.constant.CacheConstants;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends A implements j$.time.temporal.m, j$.time.temporal.n, Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap f48138c = new ConcurrentHashMap(16, 0.75f, 4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentHashMap f48139d = new ConcurrentHashMap(16, 0.75f, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final B f48140e = b0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final B f48141f = b0(-64800);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final B f48142g = b0(64800);
    private static final long serialVersionUID = 2357656521762053153L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient String f48144b;

    private B(int i7) {
        String string;
        this.f48143a = i7;
        if (i7 == 0) {
            string = "Z";
        } else {
            int iAbs = Math.abs(i7);
            StringBuilder sb = new StringBuilder();
            int i8 = iAbs / CacheConstants.HOUR;
            int i9 = (iAbs / 60) % 60;
            sb.append(i7 < 0 ? "-" : "+");
            sb.append(i8 < 10 ? "0" : "");
            sb.append(i8);
            sb.append(i9 < 10 ? ":0" : ":");
            sb.append(i9);
            int i10 = iAbs % 60;
            if (i10 != 0) {
                sb.append(i10 < 10 ? ":0" : ":");
                sb.append(i10);
            }
            string = sb.toString();
        }
        this.f48144b = string;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    public static B Z(String str) {
        int iC0;
        int iC1;
        int iC2;
        char cCharAt;
        Objects.requireNonNull(str, "offsetId");
        B b7 = (B) f48139d.get(str);
        if (b7 != null) {
            return b7;
        }
        int length = str.length();
        if (length != 2) {
            if (length != 3) {
                if (length == 5) {
                    iC0 = c0(str, 1, false);
                    iC1 = c0(str, 3, false);
                } else if (length == 6) {
                    iC0 = c0(str, 1, false);
                    iC1 = c0(str, 4, true);
                } else if (length == 7) {
                    iC0 = c0(str, 1, false);
                    iC1 = c0(str, 3, false);
                    iC2 = c0(str, 5, false);
                } else {
                    if (length != 9) {
                        throw new C0884c("Invalid ID for ZoneOffset, invalid format: ".concat(str));
                    }
                    iC0 = c0(str, 1, false);
                    iC1 = c0(str, 4, true);
                    iC2 = c0(str, 7, true);
                }
                iC2 = 0;
            }
            cCharAt = str.charAt(0);
            if (cCharAt != '+' || cCharAt == '-') {
                return cCharAt == '-' ? a0(-iC0, -iC1, -iC2) : a0(iC0, iC1, iC2);
            }
            throw new C0884c("Invalid ID for ZoneOffset, plus/minus not found when expected: ".concat(str));
        }
        str = str.charAt(0) + "0" + str.charAt(1);
        iC0 = c0(str, 1, false);
        iC1 = 0;
        iC2 = 0;
        cCharAt = str.charAt(0);
        if (cCharAt != '+') {
        }
        if (cCharAt == '-') {
        }
    }

    public static B a0(int i7, int i8, int i9) {
        if (i7 < -18 || i7 > 18) {
            throw new C0884c("Zone offset hours not in valid range: value " + i7 + " is not in the range -18 to 18");
        }
        if (i7 > 0) {
            if (i8 < 0 || i9 < 0) {
                throw new C0884c("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i7 < 0) {
            if (i8 > 0 || i9 > 0) {
                throw new C0884c("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i8 > 0 && i9 < 0) || (i8 < 0 && i9 > 0)) {
            throw new C0884c("Zone offset minutes and seconds must have the same sign");
        }
        if (i8 < -59 || i8 > 59) {
            throw new C0884c("Zone offset minutes not in valid range: value " + i8 + " is not in the range -59 to 59");
        }
        if (i9 < -59 || i9 > 59) {
            throw new C0884c("Zone offset seconds not in valid range: value " + i9 + " is not in the range -59 to 59");
        }
        if (Math.abs(i7) == 18 && (i8 | i9) != 0) {
            throw new C0884c("Zone offset not in valid range: -18:00 to +18:00");
        }
        return b0((i8 * 60) + (i7 * CacheConstants.HOUR) + i9);
    }

    public static B b0(int i7) {
        if (i7 < -64800 || i7 > 64800) {
            throw new C0884c("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (i7 % TypedValues.Custom.TYPE_INT != 0) {
            return new B(i7);
        }
        Integer numValueOf = Integer.valueOf(i7);
        ConcurrentHashMap concurrentHashMap = f48138c;
        B b7 = (B) concurrentHashMap.get(numValueOf);
        if (b7 != null) {
            return b7;
        }
        concurrentHashMap.putIfAbsent(numValueOf, new B(i7));
        B b8 = (B) concurrentHashMap.get(numValueOf);
        f48139d.putIfAbsent(b8.f48144b, b8);
        return b8;
    }

    private static int c0(CharSequence charSequence, int i7, boolean z6) {
        if (z6 && charSequence.charAt(i7 - 1) != ':') {
            throw new C0884c("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) charSequence));
        }
        char cCharAt = charSequence.charAt(i7);
        char cCharAt2 = charSequence.charAt(i7 + 1);
        if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9') {
            return (cCharAt2 - '0') + ((cCharAt - '0') * 10);
        }
        throw new C0884c("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) charSequence));
    }

    static B d0(DataInput dataInput) throws IOException {
        byte b7 = dataInput.readByte();
        return b7 == 127 ? b0(dataInput.readInt()) : b0(b7 * 900);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new v((byte) 8, this);
    }

    @Override // j$.time.A
    final void K(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(8);
        e0(dataOutput);
    }

    @Override // j$.time.A
    public final String L() {
        return this.f48144b;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final int compareTo(B b7) {
        return b7.f48143a - this.f48143a;
    }

    public final int Y() {
        return this.f48143a;
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        return (sVar == j$.time.temporal.r.d() || sVar == j$.time.temporal.r.f()) ? this : super.b(sVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.l(this.f48143a, j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar == j$.time.temporal.a.OFFSET_SECONDS;
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        return super.e(pVar);
    }

    final void e0(DataOutput dataOutput) throws IOException {
        int i7 = this.f48143a;
        int i8 = i7 % TypedValues.Custom.TYPE_INT == 0 ? i7 / TypedValues.Custom.TYPE_INT : 127;
        dataOutput.writeByte(i8);
        if (i8 == 127) {
            dataOutput.writeInt(i7);
        }
    }

    @Override // j$.time.A
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof B) {
            return this.f48143a == ((B) obj).f48143a;
        }
        return false;
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.f48143a;
        }
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.f48143a;
        }
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        return super.e(pVar).a(f(pVar), pVar);
    }

    @Override // j$.time.A
    public final int hashCode() {
        return this.f48143a;
    }

    @Override // j$.time.A
    public final String toString() {
        return this.f48144b;
    }

    @Override // j$.time.A
    public final j$.time.zone.f v() {
        return j$.time.zone.f.i(this);
    }
}
