package com.google.android.libraries.navigation.internal.wu;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.adh.dr;
import com.google.android.libraries.navigation.internal.adh.ee;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f39087a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f39088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bc f39089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bc f39090d;

    public g(boolean z6, Set set, bc bcVar, bc bcVar2) {
        this.f39088b = set;
        this.f39089c = bcVar;
        this.f39090d = bcVar2;
    }

    private final aa d(final com.google.android.libraries.navigation.internal.wp.x xVar, final String str) {
        final Set set = this.f39088b;
        z zVar = aa.f38954a;
        com.google.android.libraries.navigation.internal.ya.br brVar = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.wu.w

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f39114c = "";

            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return new aa(xVar, str, this.f39114c, set);
            }
        };
        com.google.android.libraries.navigation.internal.ya.ao aoVar = new com.google.android.libraries.navigation.internal.ya.ao(str, "");
        Object objA = (aa) zVar.f39118a.get(aoVar);
        if (objA == null) {
            objA = brVar.a();
            aa aaVar = (aa) zVar.f39118a.putIfAbsent(aoVar, objA);
            if (aaVar == null) {
                Context context = xVar.f38861d;
                as.f39007c.putIfAbsent(aoVar, new x((aa) objA));
                if (!as.f39006b) {
                    synchronized (as.f39005a) {
                        try {
                            if (!as.f39006b && !Objects.equals(context.getPackageName(), "com.google.android.gms")) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    context.registerReceiver(new as(), new IntentFilter("com.google.android.gms.phenotype.UPDATE"), 2);
                                } else {
                                    context.registerReceiver(new as(), new IntentFilter("com.google.android.gms.phenotype.UPDATE"));
                                }
                                as.f39006b = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                Objects.requireNonNull(objA);
                final aa aaVar2 = (aa) objA;
                ai.f38983a.putIfAbsent(aoVar, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.wu.y
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        z zVar2 = aa.f38954a;
                        return aaVar2.b();
                    }
                });
            } else {
                objA = aaVar;
            }
        }
        aa aaVar3 = (aa) objA;
        com.google.android.libraries.navigation.internal.ya.ar.f(true, "Package %s cannot be registered both with and without stickyAccountSupport", str);
        return aaVar3;
    }

    public final Object a(String str) {
        try {
            return this.f39089c.a(str);
        } catch (IOException | IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    @Override // com.google.android.libraries.navigation.internal.wu.n
    public final Object b(final com.google.android.libraries.navigation.internal.wp.x xVar, String str, String str2) {
        Object objA;
        com.google.android.libraries.navigation.internal.ya.an anVarA = com.google.android.libraries.navigation.internal.wp.m.a(xVar.f38861d);
        Object objA2 = null;
        if (anVarA.g()) {
            String strA = ((com.google.android.libraries.navigation.internal.wp.f) anVarA.c()).a(com.google.android.libraries.navigation.internal.wp.o.a(str), null, str2);
            if (strA == null) {
                objA = null;
            } else {
                objA = a(strA);
            }
        } else {
            objA = null;
        }
        final String strB = com.google.android.libraries.navigation.internal.wp.o.b(xVar.f38861d, str);
        al.a(xVar.d().submit(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wu.f
            @Override // java.lang.Runnable
            public final void run() throws cc {
                if (Build.VERSION.SDK_INT >= 26) {
                    com.google.android.libraries.navigation.internal.wp.x xVar2 = xVar;
                    if (xVar2.f38861d.getPackageName().equals("com.android.vending")) {
                        return;
                    }
                    Context context = xVar2.f38861d;
                    Map map = ad.f38969b;
                    if (map == null) {
                        synchronized (ad.f38968a) {
                            map = ad.f38969b;
                            if (map == null) {
                                ev evVar = new ev();
                                try {
                                    String[] list = context.getAssets().list("phenotype");
                                    if (list != null) {
                                        for (String str3 : list) {
                                            if (str3.endsWith("_package_metadata.binarypb")) {
                                                try {
                                                    InputStream inputStreamOpen = context.getAssets().open("phenotype/" + str3);
                                                    try {
                                                        com.google.android.libraries.navigation.internal.adh.ar arVar = com.google.android.libraries.navigation.internal.adh.ar.f15069a;
                                                        di diVar = di.f15213a;
                                                        com.google.android.libraries.navigation.internal.adh.ar arVar2 = com.google.android.libraries.navigation.internal.adh.ar.f15069a;
                                                        af afVar = af.f38971a;
                                                        com.google.android.libraries.navigation.internal.adh.ac acVarJ = com.google.android.libraries.navigation.internal.adh.ac.J(inputStreamOpen);
                                                        com.google.android.libraries.navigation.internal.adh.bi biVarU = afVar.u();
                                                        try {
                                                            try {
                                                                dr drVarB = di.f15213a.b(biVarU);
                                                                drVarB.h(biVarU, com.google.android.libraries.navigation.internal.adh.ad.p(acVarJ), arVar2);
                                                                drVarB.f(biVarU);
                                                                com.google.android.libraries.navigation.internal.adh.bi.I(biVarU);
                                                                ad adVar = new ad(context, (af) biVarU);
                                                                evVar.e(adVar.f38970c, adVar);
                                                                if (inputStreamOpen != null) {
                                                                    inputStreamOpen.close();
                                                                }
                                                            } catch (cc e7) {
                                                                if (!e7.f15145a) {
                                                                    throw e7;
                                                                }
                                                                throw new cc(e7);
                                                            } catch (IOException e8) {
                                                                if (!(e8.getCause() instanceof cc)) {
                                                                    throw new cc(e8);
                                                                }
                                                                throw ((cc) e8.getCause());
                                                            }
                                                        } catch (ee e9) {
                                                            throw e9.a();
                                                        } catch (RuntimeException e10) {
                                                            if (!(e10.getCause() instanceof cc)) {
                                                                throw e10;
                                                            }
                                                            throw ((cc) e10.getCause());
                                                        }
                                                    } catch (Throwable th) {
                                                        if (inputStreamOpen != null) {
                                                            try {
                                                                inputStreamOpen.close();
                                                            } catch (Throwable th2) {
                                                                th.addSuppressed(th2);
                                                            }
                                                        }
                                                        throw th;
                                                    }
                                                } catch (cc unused) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } catch (IOException unused2) {
                                }
                                ez ezVarD = evVar.d();
                                ad.f38969b = ezVarD;
                                map = ezVarD;
                            }
                        }
                    }
                    map.containsKey(strB);
                }
            }
        }));
        Object obj = d(xVar, strB).a().f39037c.get(str2);
        if (obj != null) {
            try {
                objA2 = this.f39090d.a(obj);
            } catch (IOException | ClassCastException unused) {
            }
        }
        return anVarA.g() ? objA : objA2;
    }

    @Override // com.google.android.libraries.navigation.internal.wu.n
    public final ag c(com.google.android.libraries.navigation.internal.wp.x xVar, String str) {
        com.google.android.libraries.navigation.internal.wp.x.f();
        return d(xVar, com.google.android.libraries.navigation.internal.wp.o.b(xVar.f38861d, str)).f38960g;
    }
}
