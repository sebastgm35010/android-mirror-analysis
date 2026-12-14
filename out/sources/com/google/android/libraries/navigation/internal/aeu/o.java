package com.google.android.libraries.navigation.internal.aeu;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
final class o extends com.google.android.libraries.navigation.internal.aer.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f18851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f18852b;

    public o(p pVar, er erVar) {
        com.google.android.libraries.navigation.internal.ya.ar.r(pVar, "tracer");
        this.f18851a = pVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(erVar, "time");
        this.f18852b = erVar;
    }

    public static Level c(int i7) {
        int i8 = i7 - 1;
        if (i8 != 1) {
            return (i8 == 2 || i8 == 3) ? Level.FINE : Level.FINEST;
        }
        return Level.FINER;
    }

    static void d(com.google.android.libraries.navigation.internal.aer.aj ajVar, int i7, String str) {
        Level levelC = c(i7);
        if (p.f18853a.isLoggable(levelC)) {
            p.a(ajVar, levelC, str);
        }
    }

    private final boolean e(int i7) {
        if (i7 == 1) {
            return false;
        }
        synchronized (this.f18851a.f18854b) {
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.g
    public final void a(int i7, String str) {
        com.google.android.libraries.navigation.internal.aer.ae aeVar;
        d(this.f18851a.f18855c, i7, str);
        if (!e(i7) || i7 == 1) {
            return;
        }
        p pVar = this.f18851a;
        com.google.android.libraries.navigation.internal.aer.ad adVar = new com.google.android.libraries.navigation.internal.aer.ad();
        adVar.f18313a = str;
        int i8 = i7 - 1;
        if (i8 != 2) {
            aeVar = i8 != 3 ? com.google.android.libraries.navigation.internal.aer.ae.CT_INFO : com.google.android.libraries.navigation.internal.aer.ae.CT_ERROR;
        } else {
            aeVar = com.google.android.libraries.navigation.internal.aer.ae.CT_WARNING;
        }
        adVar.f18314b = aeVar;
        adVar.b(this.f18852b.a());
        pVar.c(adVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.aer.g
    public final void b(int i7, String str, Object... objArr) {
        a(i7, (e(i7) || p.f18853a.isLoggable(c(i7))) ? MessageFormat.format(str, objArr) : null);
    }
}
