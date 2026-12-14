package com.google.android.libraries.navigation.internal.wn;

import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.gy.ai;
import com.google.android.libraries.navigation.internal.gy.aj;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements com.google.android.libraries.navigation.internal.gz.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f38764b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f38765c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.wn.t");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f38766d = ac.INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f38767a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final cy f38768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f38769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e6.b f38770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final aj f38771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m f38772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f38773j;

    public t(cy cyVar, String str, e6.b bVar, aj ajVar, m mVar, com.google.android.libraries.navigation.internal.mb.b bVar2, Executor executor) {
        this.f38768e = cyVar;
        this.f38769f = str;
        this.f38770g = bVar;
        this.f38771h = ajVar;
        this.f38772i = mVar;
        this.f38773j = bVar2;
        ar.r(executor, "'finishingExecutor' can not be null)");
        this.f38767a = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.gz.l
    public final bh a(ai aiVar, com.google.android.libraries.navigation.internal.gs.k kVar) {
        by byVar = new by();
        this.f38771h.b(aiVar);
        try {
            URL url = new URL(this.f38769f);
            cy cyVarV = this.f38768e;
            if (cyVarV instanceof com.google.android.libraries.navigation.internal.aca.d) {
                com.google.android.libraries.navigation.internal.aca.a aVar = (com.google.android.libraries.navigation.internal.aca.a) com.google.android.libraries.navigation.internal.aca.d.f11203a.r((com.google.android.libraries.navigation.internal.aca.d) cyVarV);
                int i7 = com.google.android.libraries.navigation.internal.aca.b.f11192b;
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                ((com.google.android.libraries.navigation.internal.aca.d) aVar.f15117b).f11213j = com.google.android.libraries.navigation.internal.aca.b.a(i7);
                String strA = this.f38772i.a();
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                com.google.android.libraries.navigation.internal.aca.d dVar = (com.google.android.libraries.navigation.internal.aca.d) aVar.f15117b;
                strA.getClass();
                dVar.f11211h = strA;
                com.google.android.libraries.navigation.internal.gt.b bVarA = aiVar.a("apiToken");
                if (bVarA != null) {
                    String str = (String) bVarA.a();
                    if (!aVar.f15117b.G()) {
                        aVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aca.d dVar2 = (com.google.android.libraries.navigation.internal.aca.d) aVar.f15117b;
                    str.getClass();
                    dVar2.f11210g = str;
                }
                com.google.android.libraries.navigation.internal.gt.b bVarA2 = aiVar.a("ZwiebackCookie");
                if (bVarA2 != null) {
                    String str2 = (String) bVarA2.a();
                    if (!aVar.f15117b.G()) {
                        aVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aca.d dVar3 = (com.google.android.libraries.navigation.internal.aca.d) aVar.f15117b;
                    str2.getClass();
                    dVar3.f11206c = str2;
                }
                cyVarV = aVar.v();
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            cyVarV.l(byteArrayOutputStream);
            com.google.android.libraries.navigation.internal.hf.c cVar = new com.google.android.libraries.navigation.internal.hf.c(byteArrayOutputStream, kVar, this.f38773j);
            s sVar = new s(this, byVar);
            e6.b bVar = this.f38770g;
            String string = url.toString();
            Executor executor = f38766d;
            e6.q.a aVarB = bVar.f(string, sVar, executor).b();
            aVarB.i(cVar, executor);
            aVarB.d("POST").a("Content-Type", "application/x-protobuf").a("X-Goog-Api-Key", (String) this.f38772i.f38753a.a()).a("X-Android-Package", this.f38772i.a()).a("X-Android-Cert", (String) this.f38772i.f38754b.a());
            aVarB.g().d();
        } catch (Exception e7) {
            byVar.an(e7);
        }
        return byVar;
    }
}
