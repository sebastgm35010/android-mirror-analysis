package no.nordicsemi.android.support.v18.scanner;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.WorkRequest;

/* JADX INFO: loaded from: classes8.dex */
public final class ScanSettings implements Parcelable {
    public static final Parcelable.Creator<ScanSettings> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f58875b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final long f58876f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f58877g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final int f58878h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final long f58879i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final int f58880j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final int f58881k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final boolean f58882l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final boolean f58883m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f58884n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final long f58885o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final long f58886p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final boolean f58887q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final int f58888r0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScanSettings createFromParcel(Parcel parcel) {
            return new ScanSettings(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScanSettings[] newArray(int i7) {
            return new ScanSettings[i7];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f58889a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f58890b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f58891c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f58892d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f58893e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f58894f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f58895g = 255;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f58896h = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f58897i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f58898j = true;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f58899k = WorkRequest.MIN_BACKOFF_MILLIS;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f58900l = WorkRequest.MIN_BACKOFF_MILLIS;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f58901m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f58902n = 0;

        private boolean b(int i7) {
            return i7 == 1 || i7 == 2 || i7 == 4 || i7 == 6;
        }

        private void n() {
            int i7 = this.f58889a;
            if (i7 == 1) {
                this.f58902n = 2000L;
                this.f58901m = 3000L;
            } else if (i7 != 2) {
                this.f58902n = 500L;
                this.f58901m = 4500L;
            } else {
                this.f58902n = 0L;
                this.f58901m = 0L;
            }
        }

        public ScanSettings a() {
            if (this.f58901m == 0 && this.f58902n == 0) {
                n();
            }
            return new ScanSettings(this.f58889a, this.f58890b, this.f58891c, this.f58892d, this.f58893e, this.f58894f, this.f58895g, this.f58896h, this.f58897i, this.f58898j, this.f58899k, this.f58900l, this.f58902n, this.f58901m, null);
        }

        public b c(int i7) {
            if (b(i7)) {
                this.f58890b = i7;
                return this;
            }
            throw new IllegalArgumentException("invalid callback type - " + i7);
        }

        public b d(boolean z6) {
            this.f58894f = z6;
            return this;
        }

        public b e(int i7) {
            if (i7 >= 1 && i7 <= 2) {
                this.f58892d = i7;
                return this;
            }
            throw new IllegalArgumentException("invalid matchMode " + i7);
        }

        public b f(long j7, long j8) {
            if (j7 <= 0 || j8 <= 0) {
                throw new IllegalArgumentException("maxDeviceAgeMillis and taskIntervalMillis must be > 0");
            }
            this.f58899k = j7;
            this.f58900l = j8;
            return this;
        }

        public b g(int i7) {
            if (i7 >= 1 && i7 <= 3) {
                this.f58893e = i7;
                return this;
            }
            throw new IllegalArgumentException("invalid numOfMatches " + i7);
        }

        public b h(int i7) {
            this.f58895g = i7;
            return this;
        }

        public b i(long j7) {
            if (j7 < 0) {
                throw new IllegalArgumentException("reportDelay must be > 0");
            }
            this.f58891c = j7;
            return this;
        }

        public b j(int i7) {
            if (i7 >= -1 && i7 <= 2) {
                this.f58889a = i7;
                return this;
            }
            throw new IllegalArgumentException("invalid scan mode " + i7);
        }

        public b k(boolean z6) {
            this.f58897i = z6;
            return this;
        }

        public b l(boolean z6) {
            this.f58898j = z6;
            return this;
        }

        public b m(boolean z6) {
            this.f58896h = z6;
            return this;
        }
    }

    /* synthetic */ ScanSettings(int i7, int i8, long j7, int i9, int i10, boolean z6, int i11, boolean z7, boolean z8, boolean z9, long j8, long j9, long j10, long j11, a aVar) {
        this(i7, i8, j7, i9, i10, z6, i11, z7, z8, z9, j8, j9, j10, j11);
    }

    void a() {
        this.f58884n0 = false;
    }

    public int b() {
        return this.f58878h0;
    }

    public boolean c() {
        return this.f58887q0;
    }

    public long d() {
        return this.f58885o0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long e() {
        return this.f58886p0;
    }

    public int f() {
        return this.f58880j0;
    }

    public int g() {
        return this.f58881k0;
    }

    public int h() {
        return this.f58888r0;
    }

    public long i() {
        return this.f58879i0;
    }

    public int j() {
        return this.f58877g0;
    }

    public boolean k() {
        return this.f58883m0;
    }

    public boolean l() {
        return this.f58884n0;
    }

    public boolean m() {
        return this.f58882l0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f58877g0);
        parcel.writeInt(this.f58878h0);
        parcel.writeLong(this.f58879i0);
        parcel.writeInt(this.f58880j0);
        parcel.writeInt(this.f58881k0);
        parcel.writeInt(this.f58887q0 ? 1 : 0);
        parcel.writeInt(this.f58888r0);
        parcel.writeInt(this.f58882l0 ? 1 : 0);
        parcel.writeInt(this.f58883m0 ? 1 : 0);
        parcel.writeLong(this.f58885o0);
        parcel.writeLong(this.f58886p0);
        parcel.writeLong(this.f58875b);
        parcel.writeLong(this.f58876f0);
    }

    /* synthetic */ ScanSettings(Parcel parcel, a aVar) {
        this(parcel);
    }

    private ScanSettings(int i7, int i8, long j7, int i9, int i10, boolean z6, int i11, boolean z7, boolean z8, boolean z9, long j8, long j9, long j10, long j11) {
        this.f58877g0 = i7;
        this.f58878h0 = i8;
        this.f58879i0 = j7;
        this.f58881k0 = i10;
        this.f58880j0 = i9;
        this.f58887q0 = z6;
        this.f58888r0 = i11;
        this.f58882l0 = z7;
        this.f58883m0 = z8;
        this.f58884n0 = z9;
        this.f58885o0 = 1000000 * j8;
        this.f58886p0 = j9;
        this.f58875b = j10;
        this.f58876f0 = j11;
    }

    private ScanSettings(Parcel parcel) {
        this.f58877g0 = parcel.readInt();
        this.f58878h0 = parcel.readInt();
        this.f58879i0 = parcel.readLong();
        this.f58880j0 = parcel.readInt();
        this.f58881k0 = parcel.readInt();
        this.f58887q0 = parcel.readInt() != 0;
        this.f58888r0 = parcel.readInt();
        this.f58882l0 = parcel.readInt() == 1;
        this.f58883m0 = parcel.readInt() == 1;
        this.f58885o0 = parcel.readLong();
        this.f58886p0 = parcel.readLong();
        this.f58875b = parcel.readLong();
        this.f58876f0 = parcel.readLong();
    }
}
