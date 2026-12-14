package com.google.android.libraries.navigation.internal.mh;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.ku.i;
import com.google.android.libraries.navigation.internal.kv.ac;
import com.google.android.libraries.navigation.internal.kv.l;
import com.google.android.libraries.navigation.internal.kw.bd;
import com.google.android.libraries.navigation.internal.kw.bj;
import com.google.android.libraries.navigation.internal.ls.aj;
import com.google.android.libraries.navigation.internal.lw.j;
import com.google.android.libraries.navigation.internal.lw.m;
import com.google.android.libraries.navigation.internal.lw.o;
import com.google.android.libraries.navigation.internal.lw.u;
import com.google.android.libraries.navigation.internal.mf.e;
import com.google.android.libraries.navigation.internal.mf.g;
import com.google.android.libraries.navigation.internal.ze.ca;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f28703c = {"COLLECTION_BASIS_VERIFIER"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f28701a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f28702b = new Object();

    public static void a(e eVar, com.google.android.libraries.navigation.internal.mi.a aVar) {
        final Executor threadPoolExecutor;
        com.google.android.libraries.navigation.internal.mf.b bVar = (com.google.android.libraries.navigation.internal.mf.b) eVar;
        final aj ajVar = new aj(bVar.f28681a);
        String strValueOf = String.valueOf(bVar.f28681a.getPackageName());
        Integer num = aVar.f28704a;
        Context context = bVar.f28681a;
        if (num == null) {
            try {
                aVar.f28704a = Integer.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
                aVar.f28704a = -1;
            }
        }
        final String strConcat = "com.google.android.libraries.consentverifier#".concat(strValueOf);
        o oVarA = ajVar.a(strConcat, aVar.f28704a.intValue(), f28703c);
        if (g.a(bVar.f28681a)) {
            com.google.android.libraries.navigation.internal.ll.a aVar2 = com.google.android.libraries.navigation.internal.ll.b.f28333a;
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(10, 10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory());
            threadPoolExecutor2.allowCoreThreadTimeOut(true);
            threadPoolExecutor = Executors.unconfigurableExecutorService(threadPoolExecutor2);
        } else {
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
            ca caVar = new ca();
            caVar.f42353a = "ConsentVerifierLibraryThread-%d";
            threadPoolExecutor = new ThreadPoolExecutor(0, 10, 10L, TimeUnit.SECONDS, linkedBlockingQueue, ca.a(caVar), com.google.android.libraries.navigation.internal.mj.a.f28707a);
        }
        try {
            oVarA.i(threadPoolExecutor, new m() { // from class: com.google.android.libraries.navigation.internal.mh.b
                @Override // com.google.android.libraries.navigation.internal.lw.m
                public final void a(Object obj) {
                    o oVarE;
                    boolean z6 = d.f28701a;
                    aj ajVar2 = ajVar;
                    int iF = i.f27874d.f(ajVar2.f27927b, 12451000);
                    final String str = strConcat;
                    if (iF == 0) {
                        bj bjVar = new bj();
                        bjVar.f28040a = new bd() { // from class: com.google.android.libraries.navigation.internal.ls.ac

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ String f28481b = "";

                            @Override // com.google.android.libraries.navigation.internal.kw.bd
                            public final void a(Object obj2, Object obj3) throws RemoteException {
                                ai aiVar = new ai((com.google.android.libraries.navigation.internal.lw.r) obj3);
                                ((com.google.android.libraries.navigation.internal.lt.h) ((com.google.android.libraries.navigation.internal.lt.i) obj2).u()).e(aiVar, "CURRENT:" + this.f28481b + ":" + str);
                            }
                        };
                        oVarE = ajVar2.e(bjVar.a());
                    } else {
                        l lVar = new l(new ac(16));
                        u uVar = new u();
                        uVar.j(lVar);
                        oVarE = uVar;
                    }
                    oVarE.g(threadPoolExecutor, new j() { // from class: com.google.android.libraries.navigation.internal.mh.a
                        @Override // com.google.android.libraries.navigation.internal.lw.j
                        public final void a(Exception exc) {
                            boolean z7 = d.f28701a;
                        }
                    });
                }
            });
            oVarA.g(threadPoolExecutor, new j() { // from class: com.google.android.libraries.navigation.internal.mh.c
                @Override // com.google.android.libraries.navigation.internal.lw.j
                public final void a(Exception exc) {
                    boolean z6 = d.f28701a;
                }
            });
        } catch (RejectedExecutionException unused2) {
        }
    }
}
