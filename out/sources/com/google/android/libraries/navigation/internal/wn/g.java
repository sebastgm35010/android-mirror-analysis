package com.google.android.libraries.navigation.internal.wn;

import com.google.android.libraries.navigation.internal.gy.ai;
import com.google.android.libraries.navigation.internal.gy.aj;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class g implements com.google.android.libraries.navigation.internal.gz.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Executor f38736b = ac.INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f38737a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f38738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e6.b f38739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final aj f38740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f38741f = "https://mapsmobilesdks-pa.googleapis.com/maps/api/sdks:getProjectProperties";

    public g(com.google.android.libraries.navigation.internal.mb.b bVar, e6.b bVar2, Executor executor, aj ajVar) {
        this.f38738c = bVar;
        this.f38739d = bVar2;
        this.f38737a = executor;
        this.f38740e = ajVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gz.l
    public final bh a(ai aiVar, com.google.android.libraries.navigation.internal.gs.k kVar) {
        this.f38740e.b(aiVar);
        try {
            URL url = new URL(this.f38741f);
            try {
                ar.r(aiVar.a("apiToken"), "Android API token not available.");
                com.google.android.libraries.navigation.internal.adn.c cVar = (com.google.android.libraries.navigation.internal.adn.c) com.google.android.libraries.navigation.internal.adn.d.f15411a.q();
                String str = (String) aiVar.a("apiToken").a();
                if (!cVar.f15117b.G()) {
                    cVar.x();
                }
                com.google.android.libraries.navigation.internal.adn.d dVar = (com.google.android.libraries.navigation.internal.adn.d) cVar.f15117b;
                str.getClass();
                dVar.f15413b = str;
                com.google.android.libraries.navigation.internal.adn.e eVar = (com.google.android.libraries.navigation.internal.adn.e) com.google.android.libraries.navigation.internal.adn.h.f15416a.q();
                if (!eVar.f15117b.G()) {
                    eVar.x();
                }
                com.google.android.libraries.navigation.internal.adn.h hVar = (com.google.android.libraries.navigation.internal.adn.h) eVar.f15117b;
                com.google.android.libraries.navigation.internal.adn.d dVar2 = (com.google.android.libraries.navigation.internal.adn.d) cVar.v();
                dVar2.getClass();
                hVar.f15419c = dVar2;
                hVar.f15418b = 1;
                com.google.android.libraries.navigation.internal.adn.b bVar = (com.google.android.libraries.navigation.internal.adn.b) com.google.android.libraries.navigation.internal.adn.i.f15420a.q();
                int i7 = com.google.android.libraries.navigation.internal.adn.a.f15407d;
                if (!bVar.f15117b.G()) {
                    bVar.x();
                }
                ((com.google.android.libraries.navigation.internal.adn.i) bVar.f15117b).f15423c = com.google.android.libraries.navigation.internal.adn.a.a(i7);
                if (!bVar.f15117b.G()) {
                    bVar.x();
                }
                com.google.android.libraries.navigation.internal.adn.i iVar = (com.google.android.libraries.navigation.internal.adn.i) bVar.f15117b;
                com.google.android.libraries.navigation.internal.adn.h hVar2 = (com.google.android.libraries.navigation.internal.adn.h) eVar.v();
                hVar2.getClass();
                iVar.f15424d = hVar2;
                iVar.f15422b |= 1;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ((com.google.android.libraries.navigation.internal.adn.i) bVar.v()).l(byteArrayOutputStream);
                by byVar = new by();
                com.google.android.libraries.navigation.internal.hf.c cVar2 = new com.google.android.libraries.navigation.internal.hf.c(byteArrayOutputStream, kVar, this.f38738c);
                f fVar = new f(this, byVar);
                e6.b bVar2 = this.f38739d;
                String string = url.toString();
                Executor executor = f38736b;
                e6.q.a aVarB = bVar2.f(string, fVar, executor).b();
                aVarB.i(cVar2, executor);
                aVarB.d("POST").a("Content-Type", "application/x-protobuf").a("X-Goog-Api-Key", "AIzaSyCbgGF3G_6xKd0tM6d5xMe_x6HZWvPN51Q");
                aVarB.g().d();
                return byVar;
            } catch (IOException e7) {
                return ax.f(e7);
            }
        } catch (MalformedURLException e8) {
            return ax.f(e8);
        }
    }
}
