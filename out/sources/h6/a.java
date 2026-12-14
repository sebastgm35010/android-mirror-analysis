package h6;

import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class a extends DateTimeZone {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final int f47860h0;
    private static final long serialVersionUID = 5472298452022250685L;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final DateTimeZone f47861f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final transient C0215a[] f47862g0;

    /* JADX INFO: renamed from: h6.a$a, reason: collision with other inner class name */
    private static final class C0215a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f47863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final DateTimeZone f47864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        C0215a f47865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f47866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f47867e = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f47868f = Integer.MIN_VALUE;

        C0215a(DateTimeZone dateTimeZone, long j7) {
            this.f47863a = j7;
            this.f47864b = dateTimeZone;
        }

        public String a(long j7) {
            C0215a c0215a = this.f47865c;
            if (c0215a != null && j7 >= c0215a.f47863a) {
                return c0215a.a(j7);
            }
            if (this.f47866d == null) {
                this.f47866d = this.f47864b.getNameKey(this.f47863a);
            }
            return this.f47866d;
        }

        public int b(long j7) {
            C0215a c0215a = this.f47865c;
            if (c0215a != null && j7 >= c0215a.f47863a) {
                return c0215a.b(j7);
            }
            if (this.f47867e == Integer.MIN_VALUE) {
                this.f47867e = this.f47864b.getOffset(this.f47863a);
            }
            return this.f47867e;
        }

        public int c(long j7) {
            C0215a c0215a = this.f47865c;
            if (c0215a != null && j7 >= c0215a.f47863a) {
                return c0215a.c(j7);
            }
            if (this.f47868f == Integer.MIN_VALUE) {
                this.f47868f = this.f47864b.getStandardOffset(this.f47863a);
            }
            return this.f47868f;
        }
    }

    static {
        Integer integer;
        int i7;
        try {
            integer = Integer.getInteger("org.joda.time.tz.CachedDateTimeZone.size");
        } catch (SecurityException unused) {
            integer = null;
        }
        if (integer == null) {
            i7 = 512;
        } else {
            int i8 = 0;
            for (int iIntValue = integer.intValue() - 1; iIntValue > 0; iIntValue >>= 1) {
                i8++;
            }
            i7 = 1 << i8;
        }
        f47860h0 = i7 - 1;
    }

    private a(DateTimeZone dateTimeZone) {
        super(dateTimeZone.getID());
        this.f47862g0 = new C0215a[f47860h0 + 1];
        this.f47861f0 = dateTimeZone;
    }

    private C0215a k(long j7) {
        long j8 = j7 & (-4294967296L);
        C0215a c0215a = new C0215a(this.f47861f0, j8);
        long j9 = 4294967295L | j8;
        C0215a c0215a2 = c0215a;
        while (true) {
            long jNextTransition = this.f47861f0.nextTransition(j8);
            if (jNextTransition == j8 || jNextTransition > j9) {
                break;
            }
            C0215a c0215a3 = new C0215a(this.f47861f0, jNextTransition);
            c0215a2.f47865c = c0215a3;
            c0215a2 = c0215a3;
            j8 = jNextTransition;
        }
        return c0215a;
    }

    public static a l(DateTimeZone dateTimeZone) {
        return dateTimeZone instanceof a ? (a) dateTimeZone : new a(dateTimeZone);
    }

    private C0215a m(long j7) {
        int i7 = (int) (j7 >> 32);
        C0215a[] c0215aArr = this.f47862g0;
        int i8 = f47860h0 & i7;
        C0215a c0215a = c0215aArr[i8];
        if (c0215a != null && ((int) (c0215a.f47863a >> 32)) == i7) {
            return c0215a;
        }
        C0215a c0215aK = k(j7);
        c0215aArr[i8] = c0215aK;
        return c0215aK;
    }

    @Override // org.joda.time.DateTimeZone
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f47861f0.equals(((a) obj).f47861f0);
        }
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public String getNameKey(long j7) {
        return m(j7).a(j7);
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffset(long j7) {
        return m(j7).b(j7);
    }

    @Override // org.joda.time.DateTimeZone
    public int getStandardOffset(long j7) {
        return m(j7).c(j7);
    }

    @Override // org.joda.time.DateTimeZone
    public int hashCode() {
        return this.f47861f0.hashCode();
    }

    @Override // org.joda.time.DateTimeZone
    public boolean isFixed() {
        return this.f47861f0.isFixed();
    }

    @Override // org.joda.time.DateTimeZone
    public long nextTransition(long j7) {
        return this.f47861f0.nextTransition(j7);
    }

    @Override // org.joda.time.DateTimeZone
    public long previousTransition(long j7) {
        return this.f47861f0.previousTransition(j7);
    }
}
