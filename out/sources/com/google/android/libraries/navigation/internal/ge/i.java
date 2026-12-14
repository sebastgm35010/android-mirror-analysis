package com.google.android.libraries.navigation.internal.ge;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.mirror.PalaceGridItemLocal;

/* JADX INFO: loaded from: classes4.dex */
public class i implements com.google.android.libraries.navigation.internal.gf.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24816g = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ge.i");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f24818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TelephonyManager f24819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final by f24820d = new by();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f24821e = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f24822f = "";

    public i(Context context, l lVar) {
        this.f24817a = context;
        this.f24818b = lVar;
        this.f24819c = (TelephonyManager) context.getSystemService(PalaceGridItemLocal.KEY_PHONE);
    }

    public static boolean e(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "device_provisioned", 0) != 0;
    }

    private static Object f(bh bhVar, long j7, br brVar) {
        try {
            return bhVar.get(j7, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 495)).p("Thread interrupted while trying to read persisted LegalInformation, returning defaults.");
            Thread.currentThread().interrupt();
            return brVar.a();
        } catch (CancellationException | ExecutionException | TimeoutException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 494)).p("Failed to read persisted LegalInformation, returning defaults.");
            return brVar.a();
        }
    }

    private static void g(bh bhVar) {
        try {
            bhVar.get(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 498)).p("Thread interrupted while trying to persist LegalInformation.");
            Thread.currentThread().interrupt();
        } catch (CancellationException e7) {
            e = e7;
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f24816g.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e)).F((char) 496)).p("Failed to persist LegalInformation.");
        } catch (ExecutionException e8) {
            e = e8;
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f24816g.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e)).F((char) 496)).p("Failed to persist LegalInformation.");
        } catch (TimeoutException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 497)).p("Timed out waiting to persist LegalInformation. Continuing.");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gf.a
    public final String a() {
        return b((k) f(this.f24818b.b(), 500L, new br() { // from class: com.google.android.libraries.navigation.internal.ge.g
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return new h();
            }
        }));
    }

    public final String b(k kVar) {
        String str = this.f24822f;
        if (!aq.c(str)) {
            return str;
        }
        String strD = kVar.d();
        this.f24822f = strD;
        if (!aq.c(strD)) {
            return strD;
        }
        String strC = kVar.c();
        this.f24822f = strC;
        if (!aq.c(strC)) {
            return strC;
        }
        String networkCountryIso = this.f24819c.getPhoneType() != 2 ? this.f24819c.getNetworkCountryIso() : "";
        if (aq.c(networkCountryIso)) {
            networkCountryIso = this.f24819c.getSimCountryIso();
        }
        if (aq.c(networkCountryIso)) {
            networkCountryIso = Locale.getDefault().getCountry();
        }
        this.f24822f = networkCountryIso.toUpperCase(Locale.ROOT);
        if (e(this.f24817a)) {
            this.f24818b.e(this.f24822f);
        }
        return this.f24822f;
    }

    @Override // com.google.android.libraries.navigation.internal.gf.a
    public final void c() {
        g(this.f24818b.g());
        this.f24821e.set(true);
        this.f24820d.d(null);
    }

    @Override // com.google.android.libraries.navigation.internal.gf.a
    public final boolean d() {
        throw null;
    }
}
