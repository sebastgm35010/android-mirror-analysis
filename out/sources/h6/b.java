package h6;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.joda.time.DateTimeZone;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    private static final class a extends DateTimeZone {
        private static final long serialVersionUID = 6941492635554961361L;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final int f47869f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final d f47870g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final d f47871h0;

        a(String str, int i7, d dVar, d dVar2) {
            super(str);
            this.f47869f0 = i7;
            this.f47870g0 = dVar;
            this.f47871h0 = dVar2;
        }

        private d k(long j7) {
            long jC;
            int i7 = this.f47869f0;
            d dVar = this.f47870g0;
            d dVar2 = this.f47871h0;
            try {
                jC = dVar.c(j7, i7, dVar2.b());
            } catch (ArithmeticException | IllegalArgumentException unused) {
                jC = j7;
            }
            try {
                j7 = dVar2.c(j7, i7, dVar.b());
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            return jC > j7 ? dVar : dVar2;
        }

        static a l(DataInput dataInput, String str) {
            return new a(str, (int) b.c(dataInput), d.e(dataInput), d.e(dataInput));
        }

        @Override // org.joda.time.DateTimeZone
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return getID().equals(aVar.getID()) && this.f47869f0 == aVar.f47869f0 && this.f47870g0.equals(aVar.f47870g0) && this.f47871h0.equals(aVar.f47871h0);
        }

        @Override // org.joda.time.DateTimeZone
        public String getNameKey(long j7) {
            return k(j7).a();
        }

        @Override // org.joda.time.DateTimeZone
        public int getOffset(long j7) {
            return this.f47869f0 + k(j7).b();
        }

        @Override // org.joda.time.DateTimeZone
        public int getStandardOffset(long j7) {
            return this.f47869f0;
        }

        @Override // org.joda.time.DateTimeZone
        public boolean isFixed() {
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public long nextTransition(long j7) {
            long jC;
            int i7 = this.f47869f0;
            d dVar = this.f47870g0;
            d dVar2 = this.f47871h0;
            try {
                jC = dVar.c(j7, i7, dVar2.b());
                if (j7 > 0 && jC < 0) {
                    jC = j7;
                }
            } catch (ArithmeticException | IllegalArgumentException unused) {
            }
            try {
                long jC2 = dVar2.c(j7, i7, dVar.b());
                if (j7 <= 0 || jC2 >= 0) {
                    j7 = jC2;
                }
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            return jC > j7 ? j7 : jC;
        }

        @Override // org.joda.time.DateTimeZone
        public long previousTransition(long j7) {
            long jD;
            long j8 = j7 + 1;
            int i7 = this.f47869f0;
            d dVar = this.f47870g0;
            d dVar2 = this.f47871h0;
            try {
                jD = dVar.d(j8, i7, dVar2.b());
                if (j8 < 0 && jD > 0) {
                    jD = j8;
                }
            } catch (ArithmeticException | IllegalArgumentException unused) {
            }
            try {
                long jD2 = dVar2.d(j8, i7, dVar.b());
                if (j8 >= 0 || jD2 <= 0) {
                    j8 = jD2;
                }
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            if (jD <= j8) {
                jD = j8;
            }
            return jD - 1;
        }
    }

    /* JADX INFO: renamed from: h6.b$b, reason: collision with other inner class name */
    private static final class C0216b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final char f47872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f47873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f47874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f47875d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f47876e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f47877f;

        C0216b(char c7, int i7, int i8, int i9, boolean z6, int i10) {
            if (c7 != 'u' && c7 != 'w' && c7 != 's') {
                throw new IllegalArgumentException("Unknown mode: " + c7);
            }
            this.f47872a = c7;
            this.f47873b = i7;
            this.f47874c = i8;
            this.f47875d = i9;
            this.f47876e = z6;
            this.f47877f = i10;
        }

        static C0216b c(DataInput dataInput) {
            return new C0216b((char) dataInput.readUnsignedByte(), dataInput.readUnsignedByte(), dataInput.readByte(), dataInput.readUnsignedByte(), dataInput.readBoolean(), (int) b.c(dataInput));
        }

        private long d(org.joda.time.a aVar, long j7) {
            if (this.f47874c >= 0) {
                return aVar.j().x(j7, this.f47874c);
            }
            return aVar.j().a(aVar.B().a(aVar.j().x(j7, 1), 1), this.f47874c);
        }

        private long e(org.joda.time.a aVar, long j7) {
            try {
                return d(aVar, j7);
            } catch (IllegalArgumentException e7) {
                if (this.f47873b != 2 || this.f47874c != 29) {
                    throw e7;
                }
                while (!aVar.N().o(j7)) {
                    j7 = aVar.N().a(j7, 1);
                }
                return d(aVar, j7);
            }
        }

        private long f(org.joda.time.a aVar, long j7) {
            try {
                return d(aVar, j7);
            } catch (IllegalArgumentException e7) {
                if (this.f47873b != 2 || this.f47874c != 29) {
                    throw e7;
                }
                while (!aVar.N().o(j7)) {
                    j7 = aVar.N().a(j7, -1);
                }
                return d(aVar, j7);
            }
        }

        private long g(org.joda.time.a aVar, long j7) {
            int iB = this.f47875d - aVar.k().b(j7);
            if (iB == 0) {
                return j7;
            }
            if (this.f47876e) {
                if (iB < 0) {
                    iB += 7;
                }
            } else if (iB > 0) {
                iB -= 7;
            }
            return aVar.k().a(j7, iB);
        }

        public long a(long j7, int i7, int i8) {
            char c7 = this.f47872a;
            if (c7 == 'w') {
                i7 += i8;
            } else if (c7 != 's') {
                i7 = 0;
            }
            long j8 = i7;
            long j9 = j7 + j8;
            ISOChronology iSOChronologyX = ISOChronology.X();
            long jE = e(iSOChronologyX, iSOChronologyX.w().a(iSOChronologyX.w().x(iSOChronologyX.B().x(j9, this.f47873b), 0), Math.min(this.f47877f, 86399999)));
            if (this.f47875d != 0) {
                jE = g(iSOChronologyX, jE);
                if (jE <= j9) {
                    jE = g(iSOChronologyX, e(iSOChronologyX, iSOChronologyX.B().x(iSOChronologyX.N().a(jE, 1), this.f47873b)));
                }
            } else if (jE <= j9) {
                jE = e(iSOChronologyX, iSOChronologyX.N().a(jE, 1));
            }
            return iSOChronologyX.w().a(iSOChronologyX.w().x(jE, 0), this.f47877f) - j8;
        }

        public long b(long j7, int i7, int i8) {
            char c7 = this.f47872a;
            if (c7 == 'w') {
                i7 += i8;
            } else if (c7 != 's') {
                i7 = 0;
            }
            long j8 = i7;
            long j9 = j7 + j8;
            ISOChronology iSOChronologyX = ISOChronology.X();
            long jF = f(iSOChronologyX, iSOChronologyX.w().a(iSOChronologyX.w().x(iSOChronologyX.B().x(j9, this.f47873b), 0), this.f47877f));
            if (this.f47875d != 0) {
                jF = g(iSOChronologyX, jF);
                if (jF >= j9) {
                    jF = g(iSOChronologyX, f(iSOChronologyX, iSOChronologyX.B().x(iSOChronologyX.N().a(jF, -1), this.f47873b)));
                }
            } else if (jF >= j9) {
                jF = f(iSOChronologyX, iSOChronologyX.N().a(jF, -1));
            }
            return iSOChronologyX.w().a(iSOChronologyX.w().x(jF, 0), this.f47877f) - j8;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0216b)) {
                return false;
            }
            C0216b c0216b = (C0216b) obj;
            return this.f47872a == c0216b.f47872a && this.f47873b == c0216b.f47873b && this.f47874c == c0216b.f47874c && this.f47875d == c0216b.f47875d && this.f47876e == c0216b.f47876e && this.f47877f == c0216b.f47877f;
        }

        public String toString() {
            return "[OfYear]\nMode: " + this.f47872a + "\nMonthOfYear: " + this.f47873b + "\nDayOfMonth: " + this.f47874c + "\nDayOfWeek: " + this.f47875d + "\nAdvanceDayOfWeek: " + this.f47876e + "\nMillisOfDay: " + this.f47877f + '\n';
        }
    }

    private static final class c extends DateTimeZone {
        private static final long serialVersionUID = 7811976468055766265L;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final long[] f47878f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final int[] f47879g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final int[] f47880h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final String[] f47881i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private final a f47882j0;

        private c(String str, long[] jArr, int[] iArr, int[] iArr2, String[] strArr, a aVar) {
            super(str);
            this.f47878f0 = jArr;
            this.f47879g0 = iArr;
            this.f47880h0 = iArr2;
            this.f47881i0 = strArr;
            this.f47882j0 = aVar;
        }

        static c k(DataInput dataInput, String str) throws IOException {
            int unsignedByte;
            int unsignedShort = dataInput.readUnsignedShort();
            String[] strArr = new String[unsignedShort];
            for (int i7 = 0; i7 < unsignedShort; i7++) {
                strArr[i7] = dataInput.readUTF();
            }
            int i8 = dataInput.readInt();
            long[] jArr = new long[i8];
            int[] iArr = new int[i8];
            int[] iArr2 = new int[i8];
            String[] strArr2 = new String[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                jArr[i9] = b.c(dataInput);
                iArr[i9] = (int) b.c(dataInput);
                iArr2[i9] = (int) b.c(dataInput);
                if (unsignedShort < 256) {
                    try {
                        unsignedByte = dataInput.readUnsignedByte();
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        throw new IOException("Invalid encoding");
                    }
                } else {
                    unsignedByte = dataInput.readUnsignedShort();
                }
                strArr2[i9] = strArr[unsignedByte];
            }
            return new c(str, jArr, iArr, iArr2, strArr2, dataInput.readBoolean() ? a.l(dataInput, str) : null);
        }

        @Override // org.joda.time.DateTimeZone
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (getID().equals(cVar.getID()) && Arrays.equals(this.f47878f0, cVar.f47878f0) && Arrays.equals(this.f47881i0, cVar.f47881i0) && Arrays.equals(this.f47879g0, cVar.f47879g0) && Arrays.equals(this.f47880h0, cVar.f47880h0)) {
                a aVar = this.f47882j0;
                a aVar2 = cVar.f47882j0;
                if (aVar == null) {
                    if (aVar2 == null) {
                        return true;
                    }
                } else if (aVar.equals(aVar2)) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public String getNameKey(long j7) {
            long[] jArr = this.f47878f0;
            int iBinarySearch = Arrays.binarySearch(jArr, j7);
            if (iBinarySearch >= 0) {
                return this.f47881i0[iBinarySearch];
            }
            int i7 = ~iBinarySearch;
            if (i7 < jArr.length) {
                return i7 > 0 ? this.f47881i0[i7 - 1] : "UTC";
            }
            a aVar = this.f47882j0;
            return aVar == null ? this.f47881i0[i7 - 1] : aVar.getNameKey(j7);
        }

        @Override // org.joda.time.DateTimeZone
        public int getOffset(long j7) {
            long[] jArr = this.f47878f0;
            int iBinarySearch = Arrays.binarySearch(jArr, j7);
            if (iBinarySearch >= 0) {
                return this.f47879g0[iBinarySearch];
            }
            int i7 = ~iBinarySearch;
            if (i7 >= jArr.length) {
                a aVar = this.f47882j0;
                return aVar == null ? this.f47879g0[i7 - 1] : aVar.getOffset(j7);
            }
            if (i7 > 0) {
                return this.f47879g0[i7 - 1];
            }
            return 0;
        }

        @Override // org.joda.time.DateTimeZone
        public int getStandardOffset(long j7) {
            long[] jArr = this.f47878f0;
            int iBinarySearch = Arrays.binarySearch(jArr, j7);
            if (iBinarySearch >= 0) {
                return this.f47880h0[iBinarySearch];
            }
            int i7 = ~iBinarySearch;
            if (i7 >= jArr.length) {
                a aVar = this.f47882j0;
                return aVar == null ? this.f47880h0[i7 - 1] : aVar.getStandardOffset(j7);
            }
            if (i7 > 0) {
                return this.f47880h0[i7 - 1];
            }
            return 0;
        }

        @Override // org.joda.time.DateTimeZone
        public boolean isFixed() {
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public long nextTransition(long j7) {
            long[] jArr = this.f47878f0;
            int iBinarySearch = Arrays.binarySearch(jArr, j7);
            int i7 = iBinarySearch >= 0 ? iBinarySearch + 1 : ~iBinarySearch;
            if (i7 < jArr.length) {
                return jArr[i7];
            }
            a aVar = this.f47882j0;
            if (aVar == null) {
                return j7;
            }
            long j8 = jArr[jArr.length - 1];
            if (j7 < j8) {
                j7 = j8;
            }
            return aVar.nextTransition(j7);
        }

        @Override // org.joda.time.DateTimeZone
        public long previousTransition(long j7) {
            long[] jArr = this.f47878f0;
            int iBinarySearch = Arrays.binarySearch(jArr, j7);
            if (iBinarySearch >= 0) {
                return j7 > Long.MIN_VALUE ? j7 - 1 : j7;
            }
            int i7 = ~iBinarySearch;
            if (i7 < jArr.length) {
                if (i7 > 0) {
                    long j8 = jArr[i7 - 1];
                    if (j8 > Long.MIN_VALUE) {
                        return j8 - 1;
                    }
                }
                return j7;
            }
            a aVar = this.f47882j0;
            if (aVar != null) {
                long jPreviousTransition = aVar.previousTransition(j7);
                if (jPreviousTransition < j7) {
                    return jPreviousTransition;
                }
            }
            long j9 = jArr[i7 - 1];
            return j9 > Long.MIN_VALUE ? j9 - 1 : j7;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final C0216b f47883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f47884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f47885c;

        d(C0216b c0216b, String str, int i7) {
            this.f47883a = c0216b;
            this.f47884b = str;
            this.f47885c = i7;
        }

        static d e(DataInput dataInput) {
            return new d(C0216b.c(dataInput), dataInput.readUTF(), (int) b.c(dataInput));
        }

        public String a() {
            return this.f47884b;
        }

        public int b() {
            return this.f47885c;
        }

        public long c(long j7, int i7, int i8) {
            return this.f47883a.a(j7, i7, i8);
        }

        public long d(long j7, int i7, int i8) {
            return this.f47883a.b(j7, i7, i8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f47885c == dVar.f47885c && this.f47884b.equals(dVar.f47884b) && this.f47883a.equals(dVar.f47883a);
        }

        public String toString() {
            return this.f47883a + " named " + this.f47884b + " at " + this.f47885c;
        }
    }

    public static DateTimeZone a(DataInput dataInput, String str) throws IOException {
        int unsignedByte = dataInput.readUnsignedByte();
        if (unsignedByte == 67) {
            return h6.a.l(c.k(dataInput, str));
        }
        if (unsignedByte != 70) {
            if (unsignedByte == 80) {
                return c.k(dataInput, str);
            }
            throw new IOException("Invalid encoding");
        }
        h6.d dVar = new h6.d(str, dataInput.readUTF(), (int) c(dataInput), (int) c(dataInput));
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        return dVar.equals(dateTimeZone) ? dateTimeZone : dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DateTimeZone b(InputStream inputStream, String str) {
        return inputStream instanceof DataInput ? a((DataInput) inputStream, str) : a(new DataInputStream(inputStream), str);
    }

    static long c(DataInput dataInput) throws IOException {
        long unsignedByte;
        long j7;
        int unsignedByte2 = dataInput.readUnsignedByte();
        int i7 = unsignedByte2 >> 6;
        if (i7 == 1) {
            unsignedByte = dataInput.readUnsignedByte() | ((unsignedByte2 << 26) >> 2) | (dataInput.readUnsignedByte() << 16) | (dataInput.readUnsignedByte() << 8);
            j7 = 60000;
        } else if (i7 == 2) {
            unsignedByte = ((((long) unsignedByte2) << 58) >> 26) | ((long) (dataInput.readUnsignedByte() << 24)) | ((long) (dataInput.readUnsignedByte() << 16)) | ((long) (dataInput.readUnsignedByte() << 8)) | ((long) dataInput.readUnsignedByte());
            j7 = 1000;
        } else {
            if (i7 == 3) {
                return dataInput.readLong();
            }
            unsignedByte = (unsignedByte2 << 26) >> 26;
            j7 = 1800000;
        }
        return unsignedByte * j7;
    }
}
