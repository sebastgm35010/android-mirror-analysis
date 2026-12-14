package com.google.android.libraries.navigation.internal.lm;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.kz.az;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.mapbox.search.result.SearchAddress;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {
    public static final Parcelable.Creator<z> CREATOR = new aa();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f28396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f28397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f28398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f28399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f28401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f28403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f28404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f28405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f28406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final WorkSource f28407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final com.google.android.libraries.navigation.internal.lj.a f28408n;

    @Deprecated
    public z() {
        this(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
    }

    private static String d(long j7) {
        String string;
        if (j7 == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb = com.google.android.libraries.navigation.internal.lo.a.f28457b;
        synchronized (sb) {
            sb.setLength(0);
            com.google.android.libraries.navigation.internal.lo.a.a(j7, sb);
            string = sb.toString();
        }
        return string;
    }

    public final boolean a() {
        long j7 = this.f28398d;
        return j7 > 0 && (j7 >> 1) >= this.f28396b;
    }

    public final boolean b() {
        return this.f28395a == 105;
    }

    @Deprecated
    public final void c(int i7) {
        ag.b(i7);
        this.f28395a = i7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof z) {
            z zVar = (z) obj;
            boolean zA = a();
            if (this.f28395a == zVar.f28395a && ((b() || this.f28396b == zVar.f28396b) && this.f28397c == zVar.f28397c && zA == zVar.a() && ((!zA || this.f28398d == zVar.f28398d) && this.f28399e == zVar.f28399e && this.f28400f == zVar.f28400f && this.f28401g == zVar.f28401g && this.f28402h == zVar.f28402h && this.f28404j == zVar.f28404j && this.f28405k == zVar.f28405k && this.f28406l == zVar.f28406l && this.f28407m.equals(zVar.f28407m) && az.a(this.f28408n, zVar.f28408n)))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f28395a), Long.valueOf(this.f28396b), Long.valueOf(this.f28397c), this.f28407m});
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0154  */
    /* JADX WARN: Code duplicated, block: B:83:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final String toString() {
        Method method;
        Object objInvoke;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (b()) {
            sb.append(ag.a(this.f28395a));
            if (this.f28398d > 0) {
                sb.append("/");
                com.google.android.libraries.navigation.internal.lo.a.a(this.f28398d, sb);
            }
        } else {
            sb.append("@");
            if (a()) {
                com.google.android.libraries.navigation.internal.lo.a.a(this.f28396b, sb);
                sb.append("/");
                com.google.android.libraries.navigation.internal.lo.a.a(this.f28398d, sb);
            } else {
                com.google.android.libraries.navigation.internal.lo.a.a(this.f28396b, sb);
            }
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(ag.a(this.f28395a));
        }
        if (b() || this.f28397c != this.f28396b) {
            sb.append(", minUpdateInterval=");
            sb.append(d(this.f28397c));
        }
        if (this.f28401g > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f28401g);
        }
        if (!b() ? this.f28403i != this.f28396b : this.f28403i != Long.MAX_VALUE) {
            sb.append(", maxUpdateAge=");
            sb.append(d(this.f28403i));
        }
        if (this.f28399e != Long.MAX_VALUE) {
            sb.append(", duration=");
            com.google.android.libraries.navigation.internal.lo.a.a(this.f28399e, sb);
        }
        if (this.f28400f != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.f28400f);
        }
        if (this.f28405k != 0) {
            sb.append(SearchAddress.SEPARATOR);
            int i7 = this.f28405k;
            if (i7 == 0) {
                str2 = "THROTTLE_BACKGROUND";
            } else if (i7 == 1) {
                str2 = "THROTTLE_ALWAYS";
            } else {
                if (i7 != 2) {
                    throw new IllegalArgumentException();
                }
                str2 = "THROTTLE_NEVER";
            }
            sb.append(str2);
        }
        if (this.f28404j != 0) {
            sb.append(SearchAddress.SEPARATOR);
            int i8 = this.f28404j;
            if (i8 == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i8 == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i8 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "GRANULARITY_FINE";
            }
            sb.append(str);
        }
        if (this.f28402h) {
            sb.append(", waitForAccurateLocation");
        }
        if (this.f28406l) {
            sb.append(", bypass");
        }
        WorkSource workSource = this.f28407m;
        Method method2 = com.google.android.libraries.navigation.internal.ld.k.f28272d;
        if (method2 != null) {
            try {
                Object objInvoke2 = method2.invoke(workSource, new Object[0]);
                ba.j(objInvoke2);
                if (!((Boolean) objInvoke2).booleanValue()) {
                    sb.append(SearchAddress.SEPARATOR);
                    sb.append(this.f28407m);
                }
            } catch (Exception unused) {
                method = com.google.android.libraries.navigation.internal.ld.k.f28271c;
                if (method != null) {
                    try {
                        objInvoke = method.invoke(workSource, new Object[0]);
                        ba.j(objInvoke);
                        if (((Integer) objInvoke).intValue() != 0) {
                            sb.append(SearchAddress.SEPARATOR);
                            sb.append(this.f28407m);
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        } else {
            method = com.google.android.libraries.navigation.internal.ld.k.f28271c;
            if (method != null) {
                objInvoke = method.invoke(workSource, new Object[0]);
                ba.j(objInvoke);
                if (((Integer) objInvoke).intValue() != 0) {
                    sb.append(SearchAddress.SEPARATOR);
                    sb.append(this.f28407m);
                }
            }
        }
        if (this.f28408n != null) {
            sb.append(", impersonation=");
            sb.append(this.f28408n);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28395a);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 2, this.f28396b);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 3, this.f28397c);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 6, this.f28400f);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 7, this.f28401g);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 8, this.f28398d);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 9, this.f28402h);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 10, this.f28399e);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 11, this.f28403i);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 12, this.f28404j);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 13, this.f28405k);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 15, this.f28406l);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 16, this.f28407m, i7);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 17, this.f28408n, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public z(int i7, long j7, long j8, long j9, long j10, long j11, int i8, float f7, boolean z6, long j12, int i9, int i10, boolean z7, WorkSource workSource, @Nullable com.google.android.libraries.navigation.internal.lj.a aVar) {
        long j13;
        this.f28395a = i7;
        if (i7 == 105) {
            this.f28396b = Long.MAX_VALUE;
            j13 = j7;
        } else {
            j13 = j7;
            this.f28396b = j13;
        }
        this.f28397c = j8;
        this.f28398d = j9;
        this.f28399e = j10 == Long.MAX_VALUE ? j11 : Math.min(Math.max(1L, j10 - SystemClock.elapsedRealtime()), j11);
        this.f28400f = i8;
        this.f28401g = f7;
        this.f28402h = z6;
        this.f28403i = j12 != -1 ? j12 : j13;
        this.f28404j = i9;
        this.f28405k = i10;
        this.f28406l = z7;
        this.f28407m = workSource;
        this.f28408n = aVar;
    }
}
