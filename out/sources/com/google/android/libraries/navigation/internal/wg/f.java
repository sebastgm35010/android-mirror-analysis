package com.google.android.libraries.navigation.internal.wg;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.google.android.libraries.navigation.internal.aef.dr;
import com.google.android.libraries.navigation.internal.nh.p;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.mirror.PalaceGridItemLocal;

/* JADX INFO: loaded from: classes4.dex */
public class f implements com.google.android.libraries.navigation.internal.gf.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f38653g = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.wg.f");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ge.l f38655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TelephonyManager f38656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final by f38657d = new by();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f38658e = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f38659f = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f38660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.wi.d f38661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Executor f38662j;

    public f(Context context, com.google.android.libraries.navigation.internal.ge.l lVar, com.google.android.libraries.navigation.internal.p003if.h hVar, com.google.android.libraries.navigation.internal.wi.d dVar, Executor executor) {
        new p(com.google.android.libraries.navigation.internal.ya.a.f39427a);
        this.f38654a = context;
        this.f38655b = lVar;
        this.f38656c = (TelephonyManager) context.getSystemService(PalaceGridItemLocal.KEY_PHONE);
        this.f38660h = hVar;
        this.f38661i = dVar;
        this.f38662j = executor;
    }

    public static void b(bh bhVar) {
        try {
            bhVar.get(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1946)).p("Thread interrupted while trying to persist LegalInformation.");
            Thread.currentThread().interrupt();
        } catch (CancellationException e7) {
            e = e7;
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f38653g.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e)).F((char) 1944)).p("Failed to persist LegalInformation.");
        } catch (ExecutionException e8) {
            e = e8;
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f38653g.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e)).F((char) 1944)).p("Failed to persist LegalInformation.");
        } catch (TimeoutException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1945)).p("Timed out waiting to persist LegalInformation. Continuing.");
        }
    }

    private static Object f(bh bhVar) {
        try {
            return bhVar.get(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1943)).p("Thread interrupted while trying to read persisted LegalInformation, returning defaults.");
            Thread.currentThread().interrupt();
            return Boolean.FALSE;
        } catch (CancellationException | ExecutionException | TimeoutException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1942)).p("Failed to read persisted LegalInformation, returning defaults.");
            return Boolean.FALSE;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gf.a
    public final String a() {
        return this.f38659f;
    }

    @Override // com.google.android.libraries.navigation.internal.gf.a
    public final synchronized void c() {
    }

    @Override // com.google.android.libraries.navigation.internal.gf.a
    public final boolean d() {
        final by byVar = new by();
        if (e()) {
            this.f38661i.c(new e(byVar), this.f38662j);
        } else {
            byVar.d(Boolean.FALSE);
        }
        return ((Boolean) f(new com.google.android.libraries.navigation.internal.xw.b(ax.b(byVar, this.f38655b.b())).f39412a.a(com.google.android.libraries.navigation.internal.xw.f.c(new Callable() { // from class: com.google.android.libraries.navigation.internal.wg.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                f fVar = this.f38650a;
                com.google.android.libraries.navigation.internal.ge.k kVar = (com.google.android.libraries.navigation.internal.ge.k) ax.l(fVar.f38655b.b());
                boolean zBooleanValue = ((Boolean) ax.l(byVar)).booleanValue();
                String strD = fVar.f38659f;
                if (aq.c(strD)) {
                    strD = kVar.d();
                    fVar.f38659f = strD;
                    if (aq.c(strD)) {
                        strD = kVar.c();
                        fVar.f38659f = strD;
                        if (aq.c(strD)) {
                            String networkCountryIso = fVar.f38656c.getPhoneType() != 2 ? fVar.f38656c.getNetworkCountryIso() : "";
                            if (aq.c(networkCountryIso)) {
                                networkCountryIso = fVar.f38656c.getSimCountryIso();
                            }
                            if (aq.c(networkCountryIso)) {
                                networkCountryIso = Locale.getDefault().getCountry();
                            }
                            fVar.f38659f = networkCountryIso.toUpperCase(Locale.ROOT);
                            if (Settings.System.getInt(fVar.f38654a.getContentResolver(), "device_provisioned", 0) != 0) {
                                fVar.f38655b.e(fVar.f38659f);
                            }
                            strD = fVar.f38659f;
                        }
                    }
                }
                if (Locale.KOREA.getCountry().equals(strD)) {
                    return Boolean.valueOf(kVar.b() == 1);
                }
                return Boolean.valueOf(kVar.a() >= ((!fVar.e() || zBooleanValue) ? 1 : 2));
            }
        }), ac.INSTANCE))).booleanValue();
    }

    public final boolean e() {
        return ((dr) this.f38660h.b()).f16710h;
    }
}
