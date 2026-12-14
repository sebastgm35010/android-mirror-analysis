package com.google.android.libraries.navigation.internal.aak;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.environment.NavApiEnvironmentManager;
import com.google.android.libraries.navigation.internal.aaf.fy;

/* JADX INFO: loaded from: classes4.dex */
final class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static bd f7277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static com.google.android.libraries.navigation.internal.oe.k f7278b;

    public static synchronized com.google.android.libraries.navigation.internal.oe.k a(com.google.android.libraries.navigation.internal.aaf.be beVar, com.google.android.libraries.navigation.internal.aaf.m mVar, fy fyVar) {
        try {
            d(beVar);
            if (f7278b == null) {
                c(beVar, mVar, fyVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7278b;
    }

    @Nullable
    public static synchronized bd b() {
        return f7277a;
    }

    private static synchronized void c(com.google.android.libraries.navigation.internal.aaf.be beVar, com.google.android.libraries.navigation.internal.aaf.m mVar, fy fyVar) {
        try {
            StrictMode.ThreadPolicy threadPolicyC = com.google.android.libraries.navigation.internal.aad.w.f6123a.c();
            if (com.google.android.libraries.navigation.internal.aeo.m.f18270a.a().a()) {
                i iVar = new i();
                com.google.android.libraries.navigation.internal.ael.j.b(beVar);
                iVar.f7549a = beVar;
                com.google.android.libraries.navigation.internal.ael.j.b(mVar);
                iVar.f7550b = mVar;
                iVar.f7551c = fyVar;
                com.google.android.libraries.navigation.internal.ael.j.a(iVar.f7549a, com.google.android.libraries.navigation.internal.aaf.be.class);
                com.google.android.libraries.navigation.internal.ael.j.a(iVar.f7550b, com.google.android.libraries.navigation.internal.aaf.m.class);
                com.google.android.libraries.navigation.internal.ael.j.a(iVar.f7551c, fy.class);
                o oVar = new o(iVar.f7549a, iVar.f7550b, iVar.f7551c);
                f7277a = oVar;
                f7278b = oVar;
            } else {
                Context baseContext = beVar.f6308a;
                while (baseContext instanceof ContextWrapper) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
                Context applicationContext = baseContext.getApplicationContext();
                String packageName = beVar.f6308a.getPackageName();
                Resources resourcesJ = beVar.j();
                com.google.android.libraries.navigation.internal.ya.an anVarI = com.google.android.libraries.navigation.internal.ya.an.i(new b(mVar.f7003g));
                com.google.android.libraries.navigation.internal.kb.e eVar = new com.google.android.libraries.navigation.internal.kb.e();
                g gVar = new g(beVar);
                com.google.android.libraries.navigation.internal.nv.q qVar = mVar.f7005i;
                dd ddVar = new dd(fyVar);
                com.google.android.libraries.navigation.internal.od.k kVar = new com.google.android.libraries.navigation.internal.od.k(resourcesJ, gVar, qVar);
                com.google.android.libraries.navigation.internal.od.ah ahVar = new com.google.android.libraries.navigation.internal.od.ah();
                com.google.android.libraries.navigation.internal.hi.l lVarA = com.google.android.libraries.navigation.internal.hi.l.A(applicationContext);
                com.google.android.libraries.navigation.internal.mc.c cVar = new com.google.android.libraries.navigation.internal.mc.c();
                com.google.android.libraries.navigation.internal.my.b bVar = new com.google.android.libraries.navigation.internal.my.b();
                com.google.android.libraries.navigation.internal.od.a aVar = new com.google.android.libraries.navigation.internal.od.a();
                aVar.f29717c = anVarI;
                com.google.android.libraries.navigation.internal.ael.j.b(applicationContext);
                aVar.f29716b = applicationContext;
                com.google.android.libraries.navigation.internal.ael.j.b(packageName);
                aVar.f29715a = packageName;
                aVar.f29718d = eVar;
                aVar.f29720f = kVar;
                aVar.f29719e = ahVar;
                aVar.f29721g = lVarA;
                aVar.f29724j = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.od.h
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        return com.google.android.libraries.navigation.internal.ya.a.f39427a;
                    }
                };
                aVar.f29722h = cVar;
                aVar.f29723i = bVar;
                aVar.f29725k = ddVar;
                com.google.android.libraries.navigation.internal.ael.j.a(aVar.f29715a, String.class);
                com.google.android.libraries.navigation.internal.ael.j.a(aVar.f29716b, Context.class);
                com.google.android.libraries.navigation.internal.ael.j.a(aVar.f29717c, com.google.android.libraries.navigation.internal.ya.an.class);
                com.google.android.libraries.navigation.internal.ael.j.a(aVar.f29718d, com.google.android.libraries.navigation.internal.kc.b.class);
                com.google.android.libraries.navigation.internal.ael.j.a(aVar.f29719e, com.google.android.libraries.navigation.internal.od.ah.class);
                com.google.android.libraries.navigation.internal.ael.j.a(aVar.f29720f, com.google.android.libraries.navigation.internal.od.k.class);
                com.google.android.libraries.navigation.internal.ael.j.a(aVar.f29721g, com.google.android.libraries.navigation.internal.hi.d.class);
                com.google.android.libraries.navigation.internal.ael.j.a(aVar.f29722h, com.google.android.libraries.navigation.internal.mb.f.class);
                com.google.android.libraries.navigation.internal.ael.j.a(aVar.f29723i, com.google.android.libraries.navigation.internal.my.a.class);
                com.google.android.libraries.navigation.internal.ael.j.a(aVar.f29724j, com.google.android.libraries.navigation.internal.ya.br.class);
                f7278b = new com.google.android.libraries.navigation.internal.od.b(aVar.f29720f, aVar.f29719e, aVar.f29715a, aVar.f29716b, aVar.f29717c, aVar.f29718d, aVar.f29721g, aVar.f29722h, aVar.f29723i, aVar.f29724j, aVar.f29725k);
            }
            com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyC);
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized void d(com.google.android.libraries.navigation.internal.aaf.be beVar) {
        if (f7278b == null) {
            try {
                boolean z6 = NavApiEnvironmentManager.f5749a;
                f7278b = (com.google.android.libraries.navigation.internal.oe.k) NavApiEnvironmentManager.class.getMethod("getOrCreate", Application.class).invoke(null, com.google.android.libraries.navigation.internal.aad.b.a(beVar.f6308a));
            } catch (ReflectiveOperationException unused) {
            }
        }
    }
}
