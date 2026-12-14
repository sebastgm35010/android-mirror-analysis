package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yv.ex;
import java.security.SecureRandom;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ex f35689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f35695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f35697i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f35698j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f35699k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f35700l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public er f35701m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f35702n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f35703o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f35704p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f35705q;

    public aa(ex exVar, long j7, long j8, String str, int i7, int i8, String str2, String str3, String str4, String str5, boolean z6, long j9, long j10, boolean z7, int i9) {
        int i10 = er.f39868d;
        this.f35701m = lr.f40142a;
        this.f35689a = exVar;
        this.f35690b = j7;
        this.f35691c = j8;
        this.f35692d = str;
        this.f35693e = i7;
        this.f35694f = i8;
        this.f35703o = str2;
        this.f35704p = str3;
        this.f35705q = str4;
        this.f35695g = str5;
        this.f35696h = z6;
        this.f35697i = j9;
        this.f35698j = j10;
        this.f35700l = z7;
        this.f35702n = i9;
    }

    public static aa d(ex exVar, String str, String str2, String str3, String str4, boolean z6, String str5, Long l6, long j7, long j8, boolean z7, int i7) {
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        long jLongValue = l6 != null ? l6.longValue() : secureRandom.nextLong();
        int i8 = exVar.f41826k;
        int i9 = exVar.f41825j;
        int i10 = (i8 - i9) + 1;
        return new aa(exVar, jNextLong, jLongValue, str5, i9 + secureRandom.nextInt(i10), exVar.f41825j + secureRandom.nextInt(i10), str, str2, str3, str4, z6, j7, j8, z7, i7);
    }

    public final long a() {
        if (this.f35699k) {
            return this.f35690b;
        }
        return 0L;
    }

    public final void b() {
        this.f35699k = false;
    }

    public final synchronized void c(List list) {
        this.f35701m = er.o(list);
    }

    public final String toString() {
        return String.format(Locale.US, "sessionId: 0x%016x, sessionNonce: 0x%016x, extendedSessionId: %s, startScrubbingDistanceM: %d, endScrubbingDistanceM: %d, softwareVersion: %s, platformId: %s, applicationName: %s, referrerName: %s, isThirdParty: %b, userShownRtNavdataDisclosure: %b, deviceTier: %s", Long.valueOf(this.f35690b), Long.valueOf(this.f35691c), this.f35692d, Integer.valueOf(this.f35693e), Integer.valueOf(this.f35694f), this.f35703o, this.f35704p, this.f35705q, this.f35695g, Boolean.valueOf(this.f35696h), Boolean.valueOf(this.f35700l), com.google.android.libraries.navigation.internal.gc.n.a(this.f35702n));
    }
}
