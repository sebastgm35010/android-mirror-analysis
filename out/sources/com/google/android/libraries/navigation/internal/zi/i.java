package com.google.android.libraries.navigation.internal.zi;

import android.content.Context;
import android.os.StrictMode;
import com.google.android.libraries.navigation.internal.xt.at;
import com.google.android.libraries.navigation.internal.xt.au;
import com.google.android.libraries.navigation.internal.xt.w;
import com.google.android.libraries.navigation.internal.ya.an;
import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42463j;

    public i(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6, com.google.android.libraries.navigation.internal.aff.a aVar7, com.google.android.libraries.navigation.internal.aff.a aVar8, com.google.android.libraries.navigation.internal.aff.a aVar9, com.google.android.libraries.navigation.internal.aff.a aVar10) {
        this.f42454a = aVar;
        this.f42455b = aVar2;
        this.f42456c = aVar3;
        this.f42457d = aVar4;
        this.f42458e = aVar5;
        this.f42459f = aVar6;
        this.f42460g = aVar7;
        this.f42461h = aVar8;
        this.f42462i = aVar9;
        this.f42463j = aVar10;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f42454a.a();
        Object obj = ((com.google.android.libraries.navigation.internal.ael.g) this.f42456c).f18183a;
        Set setA = ((com.google.android.libraries.navigation.internal.ael.p) this.f42455b).a();
        Set set = (Set) obj;
        an anVar = (an) this.f42457d.a();
        an anVar2 = (an) ((com.google.android.libraries.navigation.internal.ael.g) this.f42458e).f18183a;
        an anVar3 = (an) ((com.google.android.libraries.navigation.internal.ael.g) this.f42459f).f18183a;
        an anVar4 = (an) ((com.google.android.libraries.navigation.internal.ael.g) this.f42463j).f18183a;
        w wVarB = at.b("CronetConfigurationModule#provideCronetEngine", au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        com.google.android.libraries.navigation.internal.aff.a aVar = this.f42461h;
        com.google.android.libraries.navigation.internal.aff.a aVar2 = this.f42460g;
        com.google.android.libraries.navigation.internal.aff.a aVar3 = this.f42462i;
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                try {
                    e6.e.a aVarA = f.a(context, setA, set, anVar, anVar2, anVar3, aVar2);
                    StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
                    if (anVar.g()) {
                        k kVar = (k) anVar.c();
                        if (kVar.g()) {
                            File file = new File(context.getCacheDir(), kVar.f());
                            file.mkdirs();
                            if (file.isDirectory()) {
                                aVarA.u(file.getAbsolutePath());
                                aVarA.p(2, kVar.a());
                            }
                        } else if (((Boolean) anVar4.e(Boolean.FALSE)).booleanValue()) {
                            File file2 = new File(context.getCacheDir(), kVar.f());
                            file2.mkdirs();
                            if (file2.isDirectory()) {
                                aVarA.u(file2.getAbsolutePath());
                            }
                        }
                        f.d(anVar, aVarA);
                    }
                    f.b(anVar, aVarA);
                    e6.e eVarO = aVarA.o();
                    f.c(anVar, eVarO, aVar, aVar3);
                    StrictMode.setThreadPolicy(threadPolicy);
                    wVarB.close();
                    com.google.android.libraries.navigation.internal.ael.j.d(eVarO);
                    return eVarO;
                } catch (IllegalStateException e7) {
                    if (anVar.g()) {
                    }
                    throw e7;
                }
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                wVarB.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
