package com.google.android.libraries.navigation.internal.wu;

import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import androidx.work.WorkRequest;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class bx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f39069a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f39070b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f39071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f39072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f39073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f39074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f39075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f39076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Uri f39077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.wt.n f39078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f39079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.wt.p f39080l;

    public bx(Context context, final com.google.android.libraries.navigation.internal.ya.br brVar, com.google.android.libraries.navigation.internal.ya.br brVar2, com.google.android.libraries.navigation.internal.ya.br brVar3) {
        this.f39071c = context;
        this.f39073e = brVar;
        this.f39072d = brVar3;
        this.f39074f = brVar2;
        com.google.android.libraries.navigation.internal.xa.f fVar = new com.google.android.libraries.navigation.internal.xa.f(context);
        fVar.b("phenotype_storage_info");
        fVar.c("storage-info.pb");
        this.f39077i = fVar.a();
        com.google.android.libraries.navigation.internal.xa.f fVar2 = new com.google.android.libraries.navigation.internal.xa.f(context);
        fVar2.b("phenotype_storage_info");
        fVar2.c("device-encrypted-storage-info.pb");
        if (com.google.android.libraries.navigation.internal.mv.a.c()) {
            Set set = com.google.android.libraries.navigation.internal.xa.g.f39160d;
            com.google.android.libraries.navigation.internal.xd.f.a(set.contains("directboot-files"), "The only supported locations are %s: %s", set, "directboot-files");
            fVar2.f39151a = "directboot-files";
        }
        this.f39079k = fVar2.a();
        this.f39075g = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.wu.bu
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                final bx bxVar = this.f39067a;
                com.google.android.libraries.navigation.internal.ze.bl blVar = (com.google.android.libraries.navigation.internal.ze.bl) bxVar.f39073e.a();
                com.google.android.libraries.navigation.internal.ya.ar.q(blVar);
                com.google.android.libraries.navigation.internal.wq.f fVar3 = (com.google.android.libraries.navigation.internal.wq.f) bxVar.f39072d.a();
                com.google.android.libraries.navigation.internal.ya.ar.q(fVar3);
                final com.google.android.libraries.navigation.internal.ze.bh bhVarH = com.google.android.libraries.navigation.internal.ze.j.h(com.google.android.libraries.navigation.internal.ze.c.h(com.google.android.libraries.navigation.internal.ze.an.q(fVar3.c()), com.google.android.libraries.navigation.internal.wq.g.class, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.wu.bq
                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                    public final Object a(Object obj) {
                        com.google.android.libraries.navigation.internal.wq.g gVar = (com.google.android.libraries.navigation.internal.wq.g) obj;
                        if (gVar.f38897a != 29514) {
                            throw gVar;
                        }
                        com.google.android.libraries.navigation.internal.wt.s sVar = (com.google.android.libraries.navigation.internal.wt.s) com.google.android.libraries.navigation.internal.wt.t.f38949a.q();
                        com.google.android.libraries.navigation.internal.wt.m mVar = (com.google.android.libraries.navigation.internal.wt.m) com.google.android.libraries.navigation.internal.wt.n.f38931b.q();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (!mVar.f15117b.G()) {
                            mVar.x();
                        }
                        com.google.android.libraries.navigation.internal.wt.n nVar = (com.google.android.libraries.navigation.internal.wt.n) mVar.f15117b;
                        nVar.f38933c |= 8;
                        nVar.f38937g = jCurrentTimeMillis;
                        if (!sVar.f15117b.G()) {
                            sVar.x();
                        }
                        com.google.android.libraries.navigation.internal.wt.t tVar = (com.google.android.libraries.navigation.internal.wt.t) sVar.f15117b;
                        com.google.android.libraries.navigation.internal.wt.n nVar2 = (com.google.android.libraries.navigation.internal.wt.n) mVar.v();
                        nVar2.getClass();
                        tVar.f38952c = nVar2;
                        tVar.f38951b |= 1;
                        return (com.google.android.libraries.navigation.internal.wt.t) sVar.v();
                    }
                }, blVar), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.wu.br
                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                    public final Object a(Object obj) {
                        com.google.android.libraries.navigation.internal.wt.t tVar = (com.google.android.libraries.navigation.internal.wt.t) obj;
                        com.google.android.libraries.navigation.internal.xb.a aVar = new com.google.android.libraries.navigation.internal.xb.a();
                        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().build());
                        bx bxVar2 = bxVar;
                        try {
                            try {
                                synchronized (bx.f39069a) {
                                    try {
                                        com.google.android.libraries.navigation.internal.wz.f fVar4 = (com.google.android.libraries.navigation.internal.wz.f) bxVar2.f39074f.a();
                                        Uri uri = bxVar2.f39077i;
                                        com.google.android.libraries.navigation.internal.wt.n nVar = tVar.f38952c;
                                        if (nVar == null) {
                                            nVar = com.google.android.libraries.navigation.internal.wt.n.f38931b;
                                        }
                                        com.google.android.libraries.navigation.internal.xf.e eVar = new com.google.android.libraries.navigation.internal.xf.e(nVar);
                                        eVar.f39182a = new com.google.android.libraries.navigation.internal.xb.a[]{aVar};
                                        fVar4.b(uri, eVar);
                                        com.google.android.libraries.navigation.internal.wt.n nVar2 = tVar.f38952c;
                                        if (nVar2 == null) {
                                            nVar2 = com.google.android.libraries.navigation.internal.wt.n.f38931b;
                                        }
                                        bxVar2.f39078j = nVar2;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                synchronized (bx.f39070b) {
                                    try {
                                        com.google.android.libraries.navigation.internal.wz.f fVar5 = (com.google.android.libraries.navigation.internal.wz.f) bxVar2.f39074f.a();
                                        Uri uri2 = bxVar2.f39079k;
                                        com.google.android.libraries.navigation.internal.wt.p pVar = tVar.f38953d;
                                        if (pVar == null) {
                                            pVar = com.google.android.libraries.navigation.internal.wt.p.f38942a;
                                        }
                                        com.google.android.libraries.navigation.internal.xf.e eVar2 = new com.google.android.libraries.navigation.internal.xf.e(pVar);
                                        eVar2.f39182a = new com.google.android.libraries.navigation.internal.xb.a[]{aVar};
                                        fVar5.b(uri2, eVar2);
                                        com.google.android.libraries.navigation.internal.wt.p pVar2 = tVar.f38953d;
                                        if (pVar2 == null) {
                                            pVar2 = com.google.android.libraries.navigation.internal.wt.p.f38942a;
                                        }
                                        bxVar2.f39080l = pVar2;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                StrictMode.setThreadPolicy(threadPolicy);
                                return null;
                            } catch (IOException e7) {
                                throw new RuntimeException(e7);
                            }
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(threadPolicy);
                            throw th3;
                        }
                    }
                }, blVar);
                bhVarH.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wu.bs
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            com.google.android.libraries.navigation.internal.ze.ax.l(bhVarH);
                        } catch (Exception unused) {
                            Log.isLoggable("StorageInfoHandler", 3);
                        }
                    }
                }, blVar);
                return bhVarH;
            }
        });
        this.f39076h = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.wu.bv
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.ze.bl blVar = (com.google.android.libraries.navigation.internal.ze.bl) brVar.a();
                com.google.android.libraries.navigation.internal.ya.ar.q(blVar);
                return blVar.schedule(new Callable() { // from class: com.google.android.libraries.navigation.internal.wu.bw
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return null;
                    }
                }, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS);
            }
        });
    }

    public final com.google.android.libraries.navigation.internal.wt.n a() {
        com.google.android.libraries.navigation.internal.wt.n nVar = this.f39078j;
        if (nVar == null) {
            synchronized (f39069a) {
                try {
                    nVar = this.f39078j;
                    if (nVar == null) {
                        nVar = com.google.android.libraries.navigation.internal.wt.n.f38931b;
                        com.google.android.libraries.navigation.internal.xf.b bVarB = com.google.android.libraries.navigation.internal.xf.b.b(nVar);
                        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                        try {
                            com.google.android.libraries.navigation.internal.wt.n nVar2 = (com.google.android.libraries.navigation.internal.wt.n) ((com.google.android.libraries.navigation.internal.wz.f) this.f39074f.a()).b(this.f39077i, bVarB);
                            StrictMode.setThreadPolicy(threadPolicy);
                            nVar = nVar2;
                        } catch (IOException unused) {
                            StrictMode.setThreadPolicy(threadPolicy);
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicy);
                            throw th;
                        }
                        this.f39078j = nVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return nVar;
    }
}
