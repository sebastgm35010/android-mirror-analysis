package com.google.android.libraries.navigation.internal.ti;

import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final er f36636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f36637g;

    protected q(a aVar) {
        super(aVar);
        this.f36636f = aVar.f36639f.g();
        k kVar = aVar.f36640g;
        ar.q(kVar);
        this.f36637g = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.k
    public final /* synthetic */ j a() {
        return new a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.ti.k
    protected final ak b() {
        ak akVarB = super.b();
        akVarB.g("routeIntervals", this.f36636f);
        akVarB.g("previousCameraParameters", this.f36637g);
        return akVarB;
    }

    public class a extends j {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.ye.j f36638h = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ti.q$a");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final em f36639f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public k f36640g;

        public a() {
            this.f36639f = new em();
        }

        @Override // com.google.android.libraries.navigation.internal.ti.j
        protected final void b() {
            k kVar;
            g gVar = this.f36625a;
            g gVar2 = g.INSPECT_ROUTE_SECTION;
            if (gVar != gVar2) {
                ((com.google.android.libraries.navigation.internal.ye.h) f36638h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1839)).s("CameraMode should be INSPECT_ROUTE_SECTION but was %s.", this.f36625a);
                this.f36625a = gVar2;
            }
            while (true) {
                kVar = this.f36640g;
                if (!(kVar instanceof q)) {
                    break;
                } else {
                    this.f36640g = ((q) kVar).f36637g;
                }
            }
            if (kVar == null) {
                this.f36640g = new j().a();
                return;
            }
            g gVar3 = kVar.f36630a;
            g gVar4 = g.FOLLOWING;
            if (gVar3 == gVar4 || gVar3 == g.OVERVIEW || gVar3 == g.INSPECT_RESULTS_ON_MAP_WITH_LOCATION || gVar3 == g.INSPECT_RESULTS_ON_MAP_WITHOUT_LOCATION) {
                return;
            }
            j jVar = new j(kVar);
            jVar.f36625a = gVar4;
            this.f36640g = jVar.a();
        }

        @Override // com.google.android.libraries.navigation.internal.ti.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final q a() {
            b();
            return new q(this);
        }

        public a(k kVar) {
            super(kVar);
            em emVar = new em();
            this.f36639f = emVar;
            if (kVar instanceof q) {
                q qVar = (q) kVar;
                emVar.j(qVar.f36636f);
                this.f36640g = qVar.f36637g;
            }
        }
    }
}
