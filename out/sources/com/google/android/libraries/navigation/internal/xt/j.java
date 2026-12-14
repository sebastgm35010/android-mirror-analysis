package com.google.android.libraries.navigation.internal.xt;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Trace;
import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f39375a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.wx.a f39376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f39377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f39378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Deque f39379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Deque f39380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f39381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Runnable f39382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final fu f39383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final fu f39384j;

    @TargetApi(29)
    final class a {
        public static boolean a() {
            return Trace.isEnabled();
        }
    }

    static {
        fu fuVarQ = fu.q("androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut");
        f39383i = fuVarQ;
        f39384j = fuVarQ;
        f39376b = new com.google.android.libraries.navigation.internal.wx.a();
        f39377c = new WeakHashMap();
        new m();
        f39378d = new i();
        f39379e = new ArrayDeque();
        f39380f = new ArrayDeque();
        f39381g = new Object();
        f39382h = new Runnable() { // from class: com.google.android.libraries.navigation.internal.xt.h
            @Override // java.lang.Runnable
            public final void run() {
                Object objRemove = j.f39379e.remove();
                if (objRemove == j.f39381g) {
                    j.f39380f.pop();
                } else {
                    j.f39380f.push((af) objRemove);
                }
            }
        };
    }

    static ae a() {
        return (ae) f39378d.get();
    }

    public static af b() {
        return a().f39344b;
    }

    public static af c() {
        af afVarB = b();
        if (afVarB != null) {
            return afVarB;
        }
        q qVar = new q();
        if (!g(qVar.f39389b)) {
            return qVar;
        }
        return new s(s.f39392a, y.f39401a);
    }

    static af d(af afVar) {
        return e(a(), afVar);
    }

    static af e(ae aeVar, af afVar) {
        af afVar2;
        boolean zEquals;
        af afVar3 = aeVar.f39344b;
        if (afVar3 == afVar) {
            return afVar;
        }
        if (afVar3 == null) {
            if (Build.VERSION.SDK_INT >= 29) {
                zEquals = a.a();
            } else {
                String str = f39376b.f39122a;
                String str2 = DirectionsCriteria.OVERVIEW_FALSE;
                try {
                    str2 = (String) com.google.android.libraries.navigation.internal.wy.b.f39123a.invoke(null, str, DirectionsCriteria.OVERVIEW_FALSE);
                } catch (Exception unused) {
                }
                zEquals = "true".equals(str2);
            }
            aeVar.f39343a = zEquals;
        }
        if (aeVar.f39343a) {
            if (afVar3 != null) {
                if (afVar == null) {
                    afVar2 = null;
                } else if (afVar3.a() == afVar) {
                    Trace.endSection();
                } else if (afVar3 == afVar.a()) {
                    j(afVar.b());
                } else {
                    afVar2 = afVar;
                }
                l(afVar3);
            } else {
                afVar2 = afVar;
            }
            if (afVar2 != null) {
                k(afVar2);
            }
        }
        if (afVar == null) {
            afVar = null;
        }
        aeVar.f39344b = afVar;
        return afVar3;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x019f  */
    public static String f(String[] strArr) {
        int length;
        aa aaVar;
        ev evVar = new ev();
        nj njVarE = fu.o(strArr).listIterator();
        int i7 = 0;
        int i8 = 0;
        while (njVarE.hasNext()) {
            evVar.e(njVarE.next(), Integer.valueOf(i8));
            i8++;
        }
        ez ezVarD = evVar.d();
        int size = ezVarD.size();
        int length2 = strArr.length;
        ac acVar = null;
        if (size <= (length2 >> 2)) {
            int i9 = length2 + 1;
            int[] iArr = new int[i9];
            int i10 = 0;
            while (true) {
                length = strArr.length;
                if (i10 >= length) {
                    break;
                }
                iArr[i10] = ((Integer) ezVarD.get(strArr[i10])).intValue();
                i10++;
            }
            iArr[length] = ezVarD.size();
            ad adVar = new ad(iArr);
            for (int i11 = 0; i11 < i9; i11++) {
                adVar.f39342f++;
                int i12 = adVar.f39337a[i11];
                while (true) {
                    ab abVar = null;
                    while (true) {
                        if (adVar.f39342f <= 0) {
                            break;
                        }
                        if (adVar.f39341e == 0) {
                            break;
                        }
                        int[] iArr2 = adVar.f39337a;
                        int i13 = ((ab) adVar.f39339c.f39333d.get(Integer.valueOf(iArr2[adVar.f39340d]))).f39330a;
                        int i14 = adVar.f39341e;
                        if (iArr2[i13 + i14] == i12) {
                            if (abVar != null) {
                                abVar.f39332c = adVar.f39339c;
                            }
                            adVar.f39341e = i14 + 1;
                            adVar.b();
                            break;
                        }
                        ab abVar2 = (ab) adVar.f39339c.f39333d.get(Integer.valueOf(adVar.f39337a[adVar.f39340d]));
                        int i15 = abVar2.f39330a;
                        ab abVar3 = new ab(i15, (adVar.f39341e + i15) - 1);
                        adVar.f39339c.f39333d.put(Integer.valueOf(adVar.f39337a[adVar.f39340d]), abVar3);
                        abVar3.f39333d.put(Integer.valueOf(adVar.f39337a[abVar3.f39331b + 1]), abVar2);
                        abVar2.f39330a = abVar3.f39331b + 1;
                        if (abVar != null) {
                            abVar.f39332c = abVar3;
                        }
                        abVar3.f39333d.put(Integer.valueOf(i12), new ab(i11, 1073741824));
                        adVar.f39342f--;
                        adVar.a();
                        abVar = abVar3;
                    }
                    Map map = adVar.f39339c.f39333d;
                    Integer numValueOf = Integer.valueOf(i12);
                    if (map.containsKey(numValueOf)) {
                        if (abVar != null) {
                            abVar.f39332c = adVar.f39339c;
                        }
                        adVar.f39340d = i11;
                        adVar.f39341e++;
                        adVar.b();
                        break;
                    }
                    adVar.f39339c.f39333d.put(numValueOf, new ab(i11, 1073741824));
                    if (abVar != null) {
                        abVar.f39332c = adVar.f39339c;
                    }
                    adVar.f39342f--;
                    adVar.a();
                }
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            aa aaVar2 = new aa(adVar.f39338b, 0, -1, -1);
            arrayDeque.push(aaVar2);
            while (!arrayDeque.isEmpty()) {
                aa aaVar3 = (aa) arrayDeque.pop();
                for (ab abVar4 : aaVar3.f39329d.f39333d.values()) {
                    if (adVar.c(aaVar3.f39327b, aaVar3.f39328c, abVar4.f39330a, abVar4.f39331b)) {
                        aaVar = new aa(abVar4, aaVar3.f39326a + 1, aaVar3.f39327b, aaVar3.f39328c);
                    } else {
                        if (abVar4.f39333d.isEmpty()) {
                            int i16 = aaVar3.f39327b;
                            int i17 = aaVar3.f39328c;
                            int i18 = abVar4.f39330a;
                            if (adVar.c(i16, i17, i18, (i18 + i17) - i16)) {
                                aaVar = new aa(abVar4, aaVar3.f39326a + 1, aaVar3.f39327b, aaVar3.f39328c);
                            }
                        }
                        aaVar = new aa(abVar4, 1, abVar4.f39330a, abVar4.f39331b);
                    }
                    if (aaVar2.f39326a < aaVar.f39326a) {
                        aaVar2 = aaVar;
                    }
                    arrayDeque.push(aaVar);
                }
            }
            int[] iArr3 = adVar.f39337a;
            int i19 = aaVar2.f39328c + 1;
            ab abVar5 = adVar.f39338b;
            int iMin = Math.min(iArr3.length, i19);
            loop7: while (true) {
                int[] iArr4 = adVar.f39337a;
                int i20 = aaVar2.f39327b;
                abVar5 = (ab) abVar5.f39333d.get(Integer.valueOf(iArr4[i20 + (i7 % (iMin - i20))]));
                if (abVar5 == null) {
                    break;
                }
                for (int i21 = abVar5.f39330a; i21 < abVar5.f39331b + 1; i21++) {
                    int[] iArr5 = adVar.f39337a;
                    if (i21 >= iArr5.length) {
                        break;
                    }
                    int i22 = aaVar2.f39327b;
                    if (iArr5[i22 + (i7 % (iMin - i22))] != iArr5[i21]) {
                        break loop7;
                    }
                    i7++;
                }
            }
            int i23 = aaVar2.f39327b;
            ac acVar2 = new ac(i23, iMin, i7 / (iMin - i23));
            if (acVar2.f39336c * (acVar2.f39335b - acVar2.f39334a) >= (strArr.length >> 2)) {
                acVar = acVar2;
            }
        }
        if (acVar == null) {
            return "";
        }
        int i24 = acVar.f39334a;
        String strConcat = i24 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i24))).concat(" -> ") : "";
        int i25 = acVar.f39334a;
        int i26 = acVar.f39335b;
        int i27 = acVar.f39336c;
        int length3 = strArr.length;
        int i28 = i25 + ((i26 - i25) * i27);
        return String.format(Locale.US, "%s{%s}x%d%s", strConcat, TextUtils.join(" -> ", Arrays.copyOfRange(strArr, acVar.f39334a, acVar.f39335b)), Integer.valueOf(acVar.f39336c), i28 < length3 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i28, length3)))) : "");
    }

    static boolean g(Throwable th) {
        if (f39384j.isEmpty()) {
            return false;
        }
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            nj njVarE = f39384j.listIterator();
            while (njVarE.hasNext()) {
                if (stackTraceElement.toString().startsWith((String) njVarE.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h() {
        af afVarB = b();
        return (afVarB == null || afVarB == u.f39393a) ? false : true;
    }

    static void i() {
        IllegalStateException illegalStateException;
        if (ag.a()) {
            af afVarB = b();
            if (afVarB == null || (afVarB instanceof u)) {
                illegalStateException = new IllegalStateException("Was supposed to have a trace - did you forget to propagate or create one? See http://go/tiktok-tracing for more details.");
            } else {
                illegalStateException = afVarB instanceof d ? new IllegalStateException("Was supposed to have a trace - did you forget to propagate or create one? See this exception's cause for the last place a trace was missing. See http://go/tiktok-tracing for more details.", ((d) afVarB).e()) : null;
            }
            if (illegalStateException != null) {
                g(illegalStateException);
            }
        }
    }

    private static void j(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    private static void k(af afVar) {
        if (afVar.a() != null) {
            k(afVar.a());
        }
        j(afVar.b());
    }

    private static void l(af afVar) {
        Trace.endSection();
        if (afVar.a() != null) {
            l(afVar.a());
        }
    }
}
