package com.google.android.libraries.navigation.internal.adj;

import com.google.android.exoplayer2.PlaybackException;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.ec;
import com.google.android.libraries.navigation.internal.adh.ed;
import com.google.android.libraries.navigation.internal.yy.g;
import com.google.android.libraries.navigation.internal.yy.h;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f15363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f15364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f15365c;

    static {
        ed edVar = ed.f15260a;
        ec ecVar = (ec) edVar.q();
        if (!ecVar.f15117b.G()) {
            ecVar.x();
        }
        bi biVar = ecVar.f15117b;
        ((ed) biVar).f15262b = -62135596800L;
        if (!biVar.G()) {
            ecVar.x();
        }
        ((ed) ecVar.f15117b).f15263c = 0;
        ec ecVar2 = (ec) edVar.q();
        if (!ecVar2.f15117b.G()) {
            ecVar2.x();
        }
        bi biVar2 = ecVar2.f15117b;
        ((ed) biVar2).f15262b = 253402300799L;
        if (!biVar2.G()) {
            ecVar2.x();
        }
        ((ed) ecVar2.f15117b).f15263c = 999999999;
        ec ecVar3 = (ec) edVar.q();
        if (!ecVar3.f15117b.G()) {
            ecVar3.x();
        }
        bi biVar3 = ecVar3.f15117b;
        ((ed) biVar3).f15262b = 0L;
        if (!biVar3.G()) {
            ecVar3.x();
        }
        ((ed) ecVar3.f15117b).f15263c = 0;
        new c();
        f15363a = e("now");
        f15364b = e("getEpochSecond");
        f15365c = e("getNano");
    }

    public static long a(ed edVar) {
        d(edVar);
        return g.b(g.c(edVar.f15262b, 1000L), edVar.f15263c / PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    public static ed b(long j7) {
        return c(j7 / 1000, (int) ((j7 % 1000) * 1000000));
    }

    public static ed c(long j7, int i7) {
        if (!f(j7)) {
            throw new IllegalArgumentException(String.format("Timestamp is not valid. Input seconds is too large. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. ", Long.valueOf(j7)));
        }
        if (i7 <= -1000000000 || i7 >= 1000000000) {
            j7 = g.b(j7, i7 / 1000000000);
            i7 %= 1000000000;
        }
        long j8 = j7;
        if (i7 < 0) {
            i7 += 1000000000;
            long j9 = (-1) + j8;
            h.b(((j8 ^ j9) >= 0) | ((1 ^ j8) >= 0), "checkedSubtract", j8, 1L);
            j8 = j9;
        }
        ec ecVar = (ec) ed.f15260a.q();
        if (!ecVar.f15117b.G()) {
            ecVar.x();
        }
        bi biVar = ecVar.f15117b;
        ((ed) biVar).f15262b = j8;
        if (!biVar.G()) {
            ecVar.x();
        }
        ((ed) ecVar.f15117b).f15263c = i7;
        ed edVar = (ed) ecVar.v();
        d(edVar);
        return edVar;
    }

    public static void d(ed edVar) {
        long j7 = edVar.f15262b;
        boolean zF = f(j7);
        int i7 = edVar.f15263c;
        if (!zF || i7 < 0 || i7 >= 1000000000) {
            throw new IllegalArgumentException(String.format("Timestamp is not valid. See proto definition for valid values. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. Nanos (%s) must be in range [0, +999,999,999].", Long.valueOf(j7), Integer.valueOf(i7)));
        }
    }

    private static Method e(String str) {
        try {
            return Class.forName("java.time.Instant").getMethod(str, new Class[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean f(long j7) {
        return j7 >= -62135596800L && j7 <= 253402300799L;
    }
}
