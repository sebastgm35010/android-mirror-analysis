package com.google.android.libraries.navigation.internal.ks;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.kq.an;
import com.google.android.libraries.navigation.internal.wp.ad;
import com.google.android.libraries.navigation.internal.wp.ae;
import com.google.android.libraries.navigation.internal.wp.af;
import com.google.android.libraries.navigation.internal.wp.ag;
import com.google.android.libraries.navigation.internal.wp.aj;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f27821a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    static Boolean f27822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    static Long f27823c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ae f27824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentHashMap f27825f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f27826d;

    static {
        ae aeVar = new ae(com.google.android.libraries.navigation.internal.wp.o.a("com.google.android.gms.clearcut.public"), "", "");
        ae aeVar2 = new ae(aeVar.f38799a, "gms:playlog:service:samplingrules_", aeVar.f38801c);
        f27824e = new ae(aeVar2.f38799a, aeVar2.f38800b, "LogSamplingRulesV2__");
        f27825f = new ConcurrentHashMap();
        f27822b = null;
        f27823c = null;
    }

    public v(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f27826d = applicationContext;
        if (applicationContext != null) {
            ag.f(applicationContext);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072 A[PHI: r3
  0x0072: PHI (r3v1 com.google.android.libraries.navigation.internal.ya.an) = 
  (r3v0 com.google.android.libraries.navigation.internal.ya.an)
  (r3v7 com.google.android.libraries.navigation.internal.ya.an)
 binds: [B:17:0x0049, B:19:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9  */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.google.android.libraries.navigation.internal.ks.u] */
    @VisibleForTesting
    final List a(String str) {
        String strA;
        com.google.android.libraries.navigation.internal.wp.i iVar;
        Object objA;
        boolean z6;
        boolean zBooleanValue;
        if (this.f27826d == null) {
            return Collections.emptyList();
        }
        ConcurrentHashMap concurrentHashMap = f27825f;
        ag agVar = (ag) concurrentHashMap.get(str);
        if (agVar == null) {
            ad adVar = new ad(f27824e, str, com.google.android.libraries.navigation.internal.aee.q.f16131a, new Object() { // from class: com.google.android.libraries.navigation.internal.ks.u
            });
            agVar = (ag) concurrentHashMap.putIfAbsent(str, adVar);
            if (agVar == null) {
                agVar = adVar;
            }
        }
        boolean z7 = ag.f38805d.f38900a;
        ar.l(true, "Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.");
        int i7 = ag.f38806e.get();
        if (agVar.f38809h < i7) {
            synchronized (agVar) {
                try {
                    if (agVar.f38809h < i7) {
                        af afVar = ag.f38803b;
                        com.google.android.libraries.navigation.internal.ya.an anVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                        if (afVar != null) {
                            anVar = (com.google.android.libraries.navigation.internal.ya.an) ((com.google.android.libraries.navigation.internal.wp.a) afVar).f38796b.a();
                            if (anVar.g()) {
                                com.google.android.libraries.navigation.internal.wp.f fVar = (com.google.android.libraries.navigation.internal.wp.f) anVar.c();
                                ae aeVar = agVar.f38807f;
                                strA = fVar.a(aeVar.f38799a, aeVar.f38801c, agVar.f38808g);
                            } else {
                                strA = null;
                            }
                        } else {
                            strA = null;
                        }
                        ar.l(afVar != null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        Uri uri = agVar.f38807f.f38799a;
                        if (uri != null) {
                            Context context = ((com.google.android.libraries.navigation.internal.wp.a) afVar).f38795a;
                            com.google.android.libraries.navigation.internal.ya.an anVar2 = com.google.android.libraries.navigation.internal.wp.n.f38839a;
                            if ("com.google.android.gms.phenotype".equals(uri.getAuthority())) {
                                if (com.google.android.libraries.navigation.internal.wp.n.f38839a.g()) {
                                    zBooleanValue = ((Boolean) com.google.android.libraries.navigation.internal.wp.n.f38839a.c()).booleanValue();
                                } else {
                                    synchronized (com.google.android.libraries.navigation.internal.wp.n.f38840b) {
                                        try {
                                            if (com.google.android.libraries.navigation.internal.wp.n.f38839a.g()) {
                                                zBooleanValue = ((Boolean) com.google.android.libraries.navigation.internal.wp.n.f38839a.c()).booleanValue();
                                            } else {
                                                if (!"com.google.android.gms".equals(context.getPackageName())) {
                                                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                                                    if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                                                        try {
                                                            z6 = (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0;
                                                        } catch (PackageManager.NameNotFoundException unused) {
                                                        }
                                                    }
                                                } else if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                                                }
                                                com.google.android.libraries.navigation.internal.wp.n.f38839a = com.google.android.libraries.navigation.internal.ya.an.i(Boolean.valueOf(z6));
                                                zBooleanValue = ((Boolean) com.google.android.libraries.navigation.internal.wp.n.f38839a.c()).booleanValue();
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                if (zBooleanValue) {
                                    ContentResolver contentResolver = ((com.google.android.libraries.navigation.internal.wp.a) afVar).f38795a.getContentResolver();
                                    Uri uri2 = agVar.f38807f.f38799a;
                                    Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.wp.aa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ag.e();
                                        }
                                    };
                                    Map map = com.google.android.libraries.navigation.internal.wp.d.f38823a;
                                    synchronized (com.google.android.libraries.navigation.internal.wp.d.class) {
                                        Map map2 = com.google.android.libraries.navigation.internal.wp.d.f38823a;
                                        iVar = (com.google.android.libraries.navigation.internal.wp.d) map2.get(uri2);
                                        if (iVar == null) {
                                            try {
                                                com.google.android.libraries.navigation.internal.wp.d dVar = new com.google.android.libraries.navigation.internal.wp.d(contentResolver, uri2, runnable);
                                                try {
                                                    map2.put(uri2, dVar);
                                                } catch (SecurityException unused2) {
                                                }
                                                iVar = dVar;
                                            } catch (SecurityException unused3) {
                                            }
                                        }
                                    }
                                } else {
                                    iVar = null;
                                }
                            } else {
                                iVar = null;
                            }
                        } else {
                            Context context2 = ((com.google.android.libraries.navigation.internal.wp.a) afVar).f38795a;
                            Map map3 = aj.f38818a;
                            if (com.google.android.libraries.navigation.internal.mv.a.c()) {
                                throw null;
                            }
                            synchronized (aj.class) {
                                iVar = (aj) aj.f38818a.get(null);
                                if (iVar == null) {
                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                    try {
                                        throw null;
                                    } catch (Throwable th2) {
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                        throw th2;
                                    }
                                }
                            }
                        }
                        Object objA2 = (iVar == null || (objA = iVar.a(agVar.c())) == null) ? null : agVar.a(objA);
                        if (objA2 == null) {
                            String strA2 = com.google.android.libraries.navigation.internal.wp.l.b(((com.google.android.libraries.navigation.internal.wp.a) afVar).f38795a).a(agVar.d(agVar.f38807f.f38800b));
                            Object objA3 = strA2 != null ? agVar.a(strA2) : null;
                            objA2 = objA3 == null ? agVar.b() : objA3;
                        }
                        if (anVar.g()) {
                            objA2 = strA == null ? agVar.b() : agVar.a(strA);
                        }
                        agVar.f38810i = objA2;
                        agVar.f38809h = i7;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return ((com.google.android.libraries.navigation.internal.aee.q) agVar.f38810i).f16133b;
    }
}
