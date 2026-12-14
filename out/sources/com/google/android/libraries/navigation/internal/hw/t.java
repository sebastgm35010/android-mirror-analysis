package com.google.android.libraries.navigation.internal.hw;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spanned;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f26119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference f26120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal f26121c;

    static {
        Locale locale = Locale.ENGLISH;
        new SimpleDateFormat("MMM d, y h:mm:ss a z", locale);
        new SimpleDateFormat("h:mm:ss a z", locale);
        f26120b = new AtomicReference();
        f26119a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.hw.t");
        TimeUnit.MINUTES.toSeconds(5L);
        f26121c = new p();
    }

    public static String a(Context context, long j7) {
        return b(context, j7, TimeZone.getDefault());
    }

    @Deprecated
    public static String b(Context context, long j7, TimeZone timeZone) {
        AtomicReference atomicReference = f26120b;
        o oVar = (o) atomicReference.get();
        if (oVar == null || !oVar.a(context)) {
            oVar = new o(context);
            atomicReference.set(oVar);
        }
        Intrinsics.j(timeZone, "timeZone");
        DateFormat dateFormat = oVar.f26106b;
        dateFormat.setTimeZone(timeZone);
        String str = dateFormat.format(Long.valueOf(j7 * 1000));
        Intrinsics.i(str, "format(...)");
        return str;
    }

    public static Spanned c(Resources resources, int i7, int i8) {
        return d(resources, i7, i8, null);
    }

    public static Spanned d(Resources resources, int i7, int i8, m.a aVar) {
        int i9;
        int i10;
        int i11;
        l lVarH;
        if (aVar == null) {
            aVar = new m.a();
            aVar.c();
        }
        m.a aVar2 = aVar;
        q qVar = new q(i7, i8);
        m mVar = new m(resources);
        new l("");
        int i12 = com.google.android.libraries.navigation.internal.f.g.f24267a;
        Locale locale = resources.getConfiguration().locale;
        int i13 = qVar.f26112a;
        int i14 = qVar.f26113b;
        int i15 = qVar.f26114c;
        if (i8 - 1 != 1) {
            i9 = com.google.android.libraries.navigation.internal.f.g.f24269c;
            i10 = com.google.android.libraries.navigation.internal.f.g.f24273g;
            i11 = com.google.android.libraries.navigation.internal.f.g.f24276j;
        } else {
            i9 = com.google.android.libraries.navigation.internal.f.g.f24268b;
            i10 = com.google.android.libraries.navigation.internal.f.g.f24272f;
            i11 = com.google.android.libraries.navigation.internal.f.g.f24275i;
        }
        int i16 = i9;
        int i17 = i11;
        if (i13 > 0) {
            lVarH = i14 == 0 ? h(mVar, aVar2, locale, i16, i13) : g(mVar, aVar2, locale, com.google.android.libraries.navigation.internal.f.h.B, i16, i13, i10, i14);
        } else if (i14 > 0) {
            lVarH = i15 == 0 ? h(mVar, aVar2, locale, i10, i14) : g(mVar, aVar2, locale, com.google.android.libraries.navigation.internal.f.h.C, i10, i14, i17, i15);
        } else {
            lVarH = h(mVar, aVar2, locale, i17, i15);
        }
        return lVarH.b();
    }

    public static int e(int i7, boolean z6) {
        if (Math.abs(i7) < 60) {
            return 2;
        }
        if (z6) {
            return i7 < 0 ? 1 : 3;
        }
        if (i7 < -179) {
            return 1;
        }
        return i7 > 0 ? 3 : 2;
    }

    private static l f(m mVar, m.a aVar, Locale locale, int i7) {
        s sVar = (s) f26121c.get();
        if (!locale.equals(sVar.f26118b)) {
            sVar.f26118b = locale;
            sVar.f26117a = NumberFormat.getInstance(locale);
        }
        l lVar = new l(sVar.f26117a.format(i7));
        lVar.d(aVar);
        return lVar;
    }

    private static l g(m mVar, m.a aVar, Locale locale, int i7, int i8, int i9, int i10, int i11) {
        l lVarF = f(mVar, aVar, locale, i9);
        l lVarF2 = f(mVar, aVar, locale, i11);
        k kVarF = mVar.f(i8, i9);
        kVarF.a(lVarF);
        k kVarF2 = mVar.f(i10, i11);
        kVarF2.a(lVarF2);
        k kVarE = mVar.e(i7);
        kVarE.a(kVarF, kVarF2);
        return kVarE;
    }

    private static l h(m mVar, m.a aVar, Locale locale, int i7, int i8) {
        l lVarF = f(mVar, aVar, locale, i8);
        String string = mVar.f(i7, i8).b().toString();
        if (string.startsWith("%s ")) {
            lVarF.f(string.substring(2));
            return lVarF;
        }
        k kVar = new k(mVar, string);
        kVar.a(lVarF);
        return kVar;
    }
}
