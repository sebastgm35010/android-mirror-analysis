package com.google.android.libraries.navigation.internal.aaf;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import com.google.android.datatransport.BuildConfig;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.File;
import java.util.HashSet;
import java.util.Random;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f6303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f6304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.b.w f6305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aae.y f6306e;

    public bc(final Context context, final Cif cif, final com.google.android.libraries.navigation.internal.aae.f fVar, @Nullable final com.google.android.libraries.navigation.internal.vf.b bVar, final com.google.android.libraries.navigation.internal.vy.c cVar) {
        com.google.android.libraries.navigation.internal.aae.y yVar = com.google.android.libraries.navigation.internal.aae.y.f6206a;
        this.f6302a = context;
        this.f6304c = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.aaf.aw
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                String str = Build.VERSION.SDK;
                String strValueOf = String.valueOf(com.google.android.libraries.navigation.internal.aad.e.f6097g);
                Context context2 = context;
                String packageName = context2.getPackageName();
                com.google.android.libraries.navigation.internal.aae.x xVar = com.google.android.libraries.navigation.internal.aae.x.f6204b;
                return String.format("Mozilla/5.0 (%s; U; %s; %s; ) AppleWebKit/0.0 (KHTML, like Gecko) Version/0.0; GmmClient:%s/%s/%s/%s/%s/%s", AnalyticsConstants.SDK_TYPE, str, strValueOf, "android", packageName, BuildConfig.VERSION_NAME, "Mobile", xVar.c(com.google.android.libraries.navigation.internal.aad.e.f6098h), xVar.b(context2)).concat(String.format("/%s/%s/%s", "", String.valueOf(xVar.a(context2, packageName).versionCode), "9.0.0"));
            }
        });
        this.f6306e = yVar;
        new bb(this);
        this.f6303b = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.aaf.ax
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                final Context context2 = context;
                String packageName = context2.getPackageName();
                com.google.android.libraries.navigation.internal.aae.x xVar = com.google.android.libraries.navigation.internal.aae.x.f6204b;
                String strValueOf = String.valueOf(xVar.a(context2, packageName).versionCode);
                String strC = xVar.c(com.google.android.libraries.navigation.internal.aad.e.f6098h);
                int i7 = cif.f6979c;
                com.google.android.libraries.navigation.internal.b.w wVarA = this.f6293a.a();
                com.google.android.libraries.navigation.internal.ku.h hVar = com.google.android.libraries.navigation.internal.ku.h.f27870a;
                int iA = com.google.android.libraries.navigation.internal.ku.ai.a(context2);
                com.google.android.libraries.navigation.internal.aad.s.k(context2, "Context");
                if (com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aae.p.f6152a, 4)) {
                    com.google.android.libraries.navigation.internal.aeo.ah.c();
                }
                String strC2 = com.google.android.libraries.navigation.internal.aeo.ah.c();
                com.google.android.libraries.navigation.internal.ya.br brVarA = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.aae.o
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        String str = p.f6152a;
                        return x.f6204b.b(context2);
                    }
                });
                com.google.android.libraries.navigation.internal.aad.w wVar = com.google.android.libraries.navigation.internal.aad.w.f6123a;
                StrictMode.ThreadPolicy threadPolicyB = wVar.b();
                try {
                    SharedPreferences sharedPreferences = context2.getSharedPreferences("com.google.maps.api.android.lib6.drd.PREFERENCES_FILE", 0);
                    wVar.d(threadPolicyB);
                    int i8 = com.google.android.libraries.navigation.internal.aad.e.f6093c;
                    com.google.android.libraries.navigation.internal.aad.s.k(context2, "context");
                    com.google.android.libraries.navigation.internal.aad.s.k(packageName, "applicationName");
                    com.google.android.libraries.navigation.internal.aef.aa aaVar = (com.google.android.libraries.navigation.internal.aef.aa) com.google.android.libraries.navigation.internal.aef.ad.f16291a.q();
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad adVar = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
                    packageName.getClass();
                    adVar.f16292b |= 1024;
                    adVar.f16298h = packageName;
                    int i9 = com.google.android.libraries.navigation.internal.aef.n.f17627d;
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar = aaVar.f15117b;
                    com.google.android.libraries.navigation.internal.aef.ad adVar2 = (com.google.android.libraries.navigation.internal.aef.ad) biVar;
                    int i10 = i9 - 1;
                    if (i9 == 0) {
                        throw null;
                    }
                    adVar2.E = i10;
                    adVar2.f16293c |= 67108864;
                    if (!biVar.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar2 = aaVar.f15117b;
                    com.google.android.libraries.navigation.internal.aef.ad adVar3 = (com.google.android.libraries.navigation.internal.aef.ad) biVar2;
                    adVar3.f16293c |= 4096;
                    adVar3.A = 0;
                    if (!biVar2.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar3 = aaVar.f15117b;
                    com.google.android.libraries.navigation.internal.aef.ad adVar4 = (com.google.android.libraries.navigation.internal.aef.ad) biVar3;
                    adVar4.f16293c |= 8192;
                    adVar4.B = iA;
                    if (strValueOf != null) {
                        if (!biVar3.G()) {
                            aaVar.x();
                        }
                        com.google.android.libraries.navigation.internal.aef.ad adVar5 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
                        adVar5.f16293c |= 64;
                        adVar5.f16312v = strValueOf;
                    }
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad adVar6 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
                    String str = Build.VERSION.SDK;
                    str.getClass();
                    adVar6.f16292b |= NTLMConstants.FLAG_UNIDENTIFIED_8;
                    adVar6.f16307q = str;
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad.i((com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b);
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad.e((com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b);
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aef.ad.h((com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b);
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar4 = aaVar.f15117b;
                    com.google.android.libraries.navigation.internal.aef.ad adVar7 = (com.google.android.libraries.navigation.internal.aef.ad) biVar4;
                    adVar7.f16293c |= 128;
                    adVar7.f16313w = "9.0.0";
                    if (i8 > 200) {
                        int i11 = com.google.android.libraries.navigation.internal.aef.ac.f16288c;
                        if (!biVar4.G()) {
                            aaVar.x();
                        }
                        com.google.android.libraries.navigation.internal.aef.ad adVar8 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
                        if (i11 == 0) {
                            throw null;
                        }
                        adVar8.f16304n = i11;
                        adVar8.f16292b |= 2097152;
                    } else {
                        int i12 = com.google.android.libraries.navigation.internal.aef.ac.f16286a;
                        if (!biVar4.G()) {
                            aaVar.x();
                        }
                        com.google.android.libraries.navigation.internal.aef.ad adVar9 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
                        if (i12 == 0) {
                            throw null;
                        }
                        adVar9.f16304n = i12;
                        adVar9.f16292b |= 2097152;
                    }
                    TelephonyManager telephonyManager = (TelephonyManager) context2.getSystemService(PalaceGridItemLocal.KEY_PHONE);
                    if (telephonyManager != null) {
                        String simCountryIso = telephonyManager.getSimCountryIso();
                        if (!com.google.android.libraries.navigation.internal.aad.x.a(simCountryIso)) {
                            if (!aaVar.f15117b.G()) {
                                aaVar.x();
                            }
                            com.google.android.libraries.navigation.internal.aef.ad adVar10 = (com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b;
                            simCountryIso.getClass();
                            adVar10.f16292b |= 16;
                            adVar10.f16297g = simCountryIso;
                        }
                    }
                    if (com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().g()) {
                        if (!aaVar.f15117b.G()) {
                            aaVar.x();
                        }
                        com.google.android.libraries.navigation.internal.aef.ad.g((com.google.android.libraries.navigation.internal.aef.ad) aaVar.f15117b);
                    }
                    com.google.android.libraries.navigation.internal.vy.c cVar2 = cVar;
                    com.google.android.libraries.navigation.internal.aae.p pVar = new com.google.android.libraries.navigation.internal.aae.p(strC2, strC, brVarA, (com.google.android.libraries.navigation.internal.aef.ad) aaVar.v(), sharedPreferences, wVarA, fVar, com.google.android.libraries.navigation.internal.aad.a.f6067a, new Random(), com.google.android.libraries.navigation.internal.aad.ah.f("DataRequestDispatcher"), bVar, cVar2);
                    pVar.m();
                    pVar.f6158d.addIfAbsent(new ba());
                    return pVar;
                } catch (Throwable th) {
                    com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyB);
                    throw th;
                }
            }
        });
        synchronized (this) {
            new HashSet();
            this.f6305d = null;
        }
    }

    public final synchronized com.google.android.libraries.navigation.internal.b.w a() {
        try {
            if (this.f6305d == null) {
                Context context = this.f6302a;
                com.google.android.libraries.navigation.internal.c.b bVar = new com.google.android.libraries.navigation.internal.c.b(new com.google.android.libraries.navigation.internal.c.l());
                com.google.android.libraries.navigation.internal.aad.w wVar = com.google.android.libraries.navigation.internal.aad.w.f6123a;
                StrictMode.ThreadPolicy threadPolicyA = wVar.a();
                try {
                    com.google.android.libraries.navigation.internal.aae.l lVar = new com.google.android.libraries.navigation.internal.aae.l(new com.google.android.libraries.navigation.internal.c.h(new File(context.getCacheDir(), "com.google.android.gms.maps.volley")), bVar, new com.google.android.libraries.navigation.internal.aae.j((((ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY)).getMemoryClass() * 1048576) / 8), new com.google.android.libraries.navigation.internal.b.j(new Handler(Looper.getMainLooper())));
                    wVar.d(threadPolicyA);
                    this.f6305d = lVar;
                    com.google.android.libraries.navigation.internal.b.e eVar = lVar.f20440h;
                    if (eVar != null) {
                        eVar.a();
                    }
                    com.google.android.libraries.navigation.internal.b.m[] mVarArr = lVar.f20439g;
                    for (int i7 = 0; i7 < 4; i7++) {
                        com.google.android.libraries.navigation.internal.b.m mVar = mVarArr[i7];
                        if (mVar != null) {
                            mVar.f20406a = true;
                            mVar.interrupt();
                        }
                    }
                    com.google.android.libraries.navigation.internal.b.e eVar2 = new com.google.android.libraries.navigation.internal.b.e(lVar.f20434b, lVar.f20435c, lVar.f20436d, lVar.f20438f);
                    lVar.f20440h = eVar2;
                    eVar2.start();
                    for (int i8 = 0; i8 < 4; i8++) {
                        com.google.android.libraries.navigation.internal.b.m mVar2 = new com.google.android.libraries.navigation.internal.b.m(lVar.f20435c, lVar.f20437e, lVar.f20436d, lVar.f20438f);
                        lVar.f20439g[i8] = mVar2;
                        mVar2.start();
                    }
                } catch (Throwable th) {
                    com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyA);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f6305d;
    }
}
