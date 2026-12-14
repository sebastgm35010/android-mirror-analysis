package j$.time.zone;

import j$.time.AbstractC0883b;
import j$.time.B;
import j$.time.Instant;
import j$.time.k;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long[] f48380i = new long[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final e[] f48381j = new e[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final k[] f48382k = new k[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b[] f48383l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f48384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B[] f48385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f48386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k[] f48387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B[] f48388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e[] f48389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeZone f48390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient ConcurrentHashMap f48391h = new ConcurrentHashMap();

    private f(B b7) {
        B[] bArr = {b7};
        this.f48385b = bArr;
        long[] jArr = f48380i;
        this.f48384a = jArr;
        this.f48386c = jArr;
        this.f48387d = f48382k;
        this.f48388e = bArr;
        this.f48389f = f48381j;
        this.f48390g = null;
    }

    f(TimeZone timeZone) {
        B[] bArr = {j(timeZone.getRawOffset())};
        this.f48385b = bArr;
        long[] jArr = f48380i;
        this.f48384a = jArr;
        this.f48386c = jArr;
        this.f48387d = f48382k;
        this.f48388e = bArr;
        this.f48389f = f48381j;
        this.f48390g = timeZone;
    }

    private f(long[] jArr, B[] bArr, long[] jArr2, B[] bArr2, e[] eVarArr) {
        k kVarV;
        this.f48384a = jArr;
        this.f48385b = bArr;
        this.f48386c = jArr2;
        this.f48388e = bArr2;
        this.f48389f = eVarArr;
        if (jArr2.length == 0) {
            this.f48387d = f48382k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i7 = 0;
            while (i7 < jArr2.length) {
                int i8 = i7 + 1;
                b bVar = new b(jArr2[i7], bArr2[i7], bArr2[i8]);
                if (bVar.R()) {
                    arrayList.add(bVar.v());
                    kVarV = bVar.n();
                } else {
                    arrayList.add(bVar.n());
                    kVarV = bVar.v();
                }
                arrayList.add(kVarV);
                i7 = i8;
            }
            this.f48387d = (k[]) arrayList.toArray(new k[arrayList.size()]);
        }
        this.f48390g = null;
    }

    private static Object a(k kVar, b bVar) {
        k kVarV = bVar.v();
        boolean zR = bVar.R();
        boolean zC0 = kVar.c0(kVarV);
        if (zR) {
            if (zC0) {
                return bVar.J();
            }
            return kVar.c0(bVar.n()) ? bVar : bVar.H();
        }
        if (zC0) {
            return kVar.c0(bVar.n()) ? bVar.J() : bVar;
        }
        return bVar.H();
    }

    private b[] b(int i7) {
        long j7;
        Integer numValueOf = Integer.valueOf(i7);
        ConcurrentHashMap concurrentHashMap = this.f48391h;
        b[] bVarArr = (b[]) concurrentHashMap.get(numValueOf);
        if (bVarArr != null) {
            return bVarArr;
        }
        TimeZone timeZone = this.f48390g;
        if (timeZone == null) {
            e[] eVarArr = this.f48389f;
            b[] bVarArr2 = new b[eVarArr.length];
            for (int i8 = 0; i8 < eVarArr.length; i8++) {
                bVarArr2[i8] = eVarArr[i8].a(i7);
            }
            if (i7 < 2100) {
                concurrentHashMap.putIfAbsent(numValueOf, bVarArr2);
            }
            return bVarArr2;
        }
        b[] bVarArr3 = f48383l;
        if (i7 < 1800) {
            return bVarArr3;
        }
        long jX = k.d0(i7 - 1).X(this.f48385b[0]);
        int offset = timeZone.getOffset(jX * 1000);
        long j8 = 31968000 + jX;
        while (jX < j8) {
            long j9 = 7776000 + jX;
            long j10 = jX;
            if (offset != timeZone.getOffset(j9 * 1000)) {
                jX = j10;
                while (j9 - jX > 1) {
                    int i9 = offset;
                    long j11 = j8;
                    long jFloorDiv = Math.floorDiv(j9 + jX, 2L);
                    if (timeZone.getOffset(jFloorDiv * 1000) == i9) {
                        jX = jFloorDiv;
                    } else {
                        j9 = jFloorDiv;
                    }
                    offset = i9;
                    j8 = j11;
                }
                j7 = j8;
                int i10 = offset;
                if (timeZone.getOffset(jX * 1000) == i10) {
                    jX = j9;
                }
                B bJ = j(i10);
                offset = timeZone.getOffset(jX * 1000);
                B bJ2 = j(offset);
                if (c(jX, bJ2) == i7) {
                    bVarArr3 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length + 1);
                    bVarArr3[bVarArr3.length - 1] = new b(jX, bJ, bJ2);
                }
            } else {
                j7 = j8;
                jX = j9;
            }
            j8 = j7;
        }
        if (1916 <= i7 && i7 < 2100) {
            concurrentHashMap.putIfAbsent(numValueOf, bVarArr3);
        }
        return bVarArr3;
    }

    private static int c(long j7, B b7) {
        return j$.time.i.g0(Math.floorDiv(j7 + ((long) b7.Y()), 86400)).a0();
    }

    private Object e(k kVar) {
        Object obj = null;
        B[] bArr = this.f48385b;
        int i7 = 0;
        TimeZone timeZone = this.f48390g;
        if (timeZone != null) {
            b[] bVarArrB = b(kVar.a0());
            if (bVarArrB.length == 0) {
                return j(timeZone.getOffset(kVar.X(bArr[0]) * 1000));
            }
            int length = bVarArrB.length;
            while (i7 < length) {
                b bVar = bVarArrB[i7];
                Object objA = a(kVar, bVar);
                if ((objA instanceof b) || objA.equals(bVar.J())) {
                    return objA;
                }
                i7++;
                obj = objA;
            }
            return obj;
        }
        if (this.f48386c.length == 0) {
            return bArr[0];
        }
        int length2 = this.f48389f.length;
        k[] kVarArr = this.f48387d;
        if (length2 > 0 && kVar.b0(kVarArr[kVarArr.length - 1])) {
            b[] bVarArrB2 = b(kVar.a0());
            int length3 = bVarArrB2.length;
            while (i7 < length3) {
                b bVar2 = bVarArrB2[i7];
                Object objA2 = a(kVar, bVar2);
                if ((objA2 instanceof b) || objA2.equals(bVar2.J())) {
                    return objA2;
                }
                i7++;
                obj = objA2;
            }
            return obj;
        }
        int iBinarySearch = Arrays.binarySearch(kVarArr, kVar);
        B[] bArr2 = this.f48388e;
        if (iBinarySearch == -1) {
            return bArr2[0];
        }
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        } else if (iBinarySearch < kVarArr.length - 1) {
            int i8 = iBinarySearch + 1;
            if (kVarArr[iBinarySearch].equals(kVarArr[i8])) {
                iBinarySearch = i8;
            }
        }
        if ((iBinarySearch & 1) != 0) {
            return bArr2[(iBinarySearch / 2) + 1];
        }
        k kVar2 = kVarArr[iBinarySearch];
        k kVar3 = kVarArr[iBinarySearch + 1];
        int i9 = iBinarySearch / 2;
        B b7 = bArr2[i9];
        B b8 = bArr2[i9 + 1];
        return b8.Y() > b7.Y() ? new b(kVar2, b7, b8) : new b(kVar3, b7, b8);
    }

    public static f i(B b7) {
        Objects.requireNonNull(b7, "offset");
        return new f(b7);
    }

    private static B j(int i7) {
        return B.b0(i7 / 1000);
    }

    static f k(DataInput dataInput) throws IOException {
        int i7 = dataInput.readInt();
        long[] jArr = f48380i;
        long[] jArr2 = i7 == 0 ? jArr : new long[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            jArr2[i8] = a.a(dataInput);
        }
        int i9 = i7 + 1;
        B[] bArr = new B[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            bArr[i10] = a.b(dataInput);
        }
        int i11 = dataInput.readInt();
        if (i11 != 0) {
            jArr = new long[i11];
        }
        long[] jArr3 = jArr;
        for (int i12 = 0; i12 < i11; i12++) {
            jArr3[i12] = a.a(dataInput);
        }
        int i13 = i11 + 1;
        B[] bArr2 = new B[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            bArr2[i14] = a.b(dataInput);
        }
        int i15 = dataInput.readByte();
        e[] eVarArr = i15 == 0 ? f48381j : new e[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            eVarArr[i16] = e.b(dataInput);
        }
        return new f(jArr2, bArr, jArr3, bArr2, eVarArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.f48390g != null ? (byte) 100 : (byte) 1, this);
    }

    public final B d(Instant instant) {
        TimeZone timeZone = this.f48390g;
        if (timeZone != null) {
            return j(timeZone.getOffset(instant.toEpochMilli()));
        }
        long[] jArr = this.f48386c;
        if (jArr.length == 0) {
            return this.f48385b[0];
        }
        long epochSecond = instant.getEpochSecond();
        int length = this.f48389f.length;
        B[] bArr = this.f48388e;
        if (length <= 0 || epochSecond <= jArr[jArr.length - 1]) {
            int iBinarySearch = Arrays.binarySearch(jArr, epochSecond);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            return bArr[iBinarySearch + 1];
        }
        b[] bVarArrB = b(c(epochSecond, bArr[bArr.length - 1]));
        b bVar = null;
        for (int i7 = 0; i7 < bVarArrB.length; i7++) {
            bVar = bVarArrB[i7];
            if (epochSecond < bVar.V()) {
                return bVar.J();
            }
        }
        return bVar.H();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Objects.equals(this.f48390g, fVar.f48390g) && Arrays.equals(this.f48384a, fVar.f48384a) && Arrays.equals(this.f48385b, fVar.f48385b) && Arrays.equals(this.f48386c, fVar.f48386c) && Arrays.equals(this.f48388e, fVar.f48388e) && Arrays.equals(this.f48389f, fVar.f48389f);
    }

    public final b f(k kVar) {
        Object objE = e(kVar);
        if (objE instanceof b) {
            return (b) objE;
        }
        return null;
    }

    public final List g(k kVar) {
        Object objE = e(kVar);
        return objE instanceof b ? ((b) objE).K() : Collections.singletonList((B) objE);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00da  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public final boolean h() {
        b bVar;
        TimeZone timeZone = this.f48390g;
        if (timeZone == null) {
            return this.f48386c.length == 0;
        }
        if (timeZone.useDaylightTime() || timeZone.getDSTSavings() != 0) {
            return false;
        }
        Instant instantNow = Instant.now();
        long epochSecond = instantNow.getEpochSecond();
        if (instantNow.getNano() > 0 && epochSecond < Long.MAX_VALUE) {
            epochSecond++;
        }
        int iC = c(epochSecond, d(instantNow));
        b[] bVarArrB = b(iC);
        for (int length = bVarArrB.length - 1; length >= 0; length--) {
            if (epochSecond > bVarArrB[length].V()) {
                bVar = bVarArrB[length];
                if (bVar == null) {
                    return true;
                }
                return false;
            }
        }
        if (iC > 1800) {
            b[] bVarArrB2 = b(iC - 1);
            for (int length2 = bVarArrB2.length - 1; length2 >= 0; length2--) {
                if (epochSecond > bVarArrB2[length2].V()) {
                    bVar = bVarArrB2[length2];
                }
            }
            int offset = timeZone.getOffset((epochSecond - 1) * 1000);
            long jM = j$.time.i.e0(1800, 1, 1).M() * 86400;
            for (long jMin = Math.min(epochSecond - 31104000, (AbstractC0883b.b().a() / 1000) + 31968000); jM <= jMin; jMin -= 7776000) {
                int offset2 = timeZone.getOffset(jMin * 1000);
                if (offset != offset2) {
                    int iC2 = c(jMin, j(offset2));
                    b[] bVarArrB3 = b(iC2 + 1);
                    for (int length3 = bVarArrB3.length - 1; length3 >= 0; length3--) {
                        if (epochSecond > bVarArrB3[length3].V()) {
                            bVar = bVarArrB3[length3];
                        }
                    }
                    b[] bVarArrB4 = b(iC2);
                    bVar = bVarArrB4[bVarArrB4.length - 1];
                }
            }
            bVar = null;
        } else {
            bVar = null;
        }
        if (bVar == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f48390g) ^ Arrays.hashCode(this.f48384a)) ^ Arrays.hashCode(this.f48385b)) ^ Arrays.hashCode(this.f48386c)) ^ Arrays.hashCode(this.f48388e)) ^ Arrays.hashCode(this.f48389f);
    }

    final void l(DataOutput dataOutput) throws IOException {
        long[] jArr = this.f48384a;
        dataOutput.writeInt(jArr.length);
        for (long j7 : jArr) {
            a.c(j7, dataOutput);
        }
        for (B b7 : this.f48385b) {
            a.d(b7, dataOutput);
        }
        long[] jArr2 = this.f48386c;
        dataOutput.writeInt(jArr2.length);
        for (long j8 : jArr2) {
            a.c(j8, dataOutput);
        }
        for (B b8 : this.f48388e) {
            a.d(b8, dataOutput);
        }
        e[] eVarArr = this.f48389f;
        dataOutput.writeByte(eVarArr.length);
        for (e eVar : eVarArr) {
            eVar.c(dataOutput);
        }
    }

    final void m(DataOutput dataOutput) throws IOException {
        dataOutput.writeUTF(this.f48390g.getID());
    }

    public final String toString() {
        StringBuilder sb;
        TimeZone timeZone = this.f48390g;
        if (timeZone != null) {
            String id = timeZone.getID();
            sb = new StringBuilder("ZoneRules[timeZone=");
            sb.append(id);
        } else {
            B[] bArr = this.f48385b;
            B b7 = bArr[bArr.length - 1];
            sb = new StringBuilder("ZoneRules[currentStandardOffset=");
            sb.append(b7);
        }
        sb.append("]");
        return sb.toString();
    }
}
