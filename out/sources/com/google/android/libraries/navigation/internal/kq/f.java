package com.google.android.libraries.navigation.internal.kq;

import android.os.SystemClock;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.ArrayList;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f27768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aee.a f27769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f27770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f27771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f27772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f27773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Set f27774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f27775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f27776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final bh f27777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f27778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f27779l;

    protected f(e eVar) {
        com.google.android.libraries.navigation.internal.aee.a aVar = (com.google.android.libraries.navigation.internal.aee.a) com.google.android.libraries.navigation.internal.aee.b.f16070a.q();
        this.f27769b = aVar;
        this.f27770c = false;
        this.f27771d = null;
        this.f27772e = null;
        this.f27773f = true;
        this.f27778k = false;
        this.f27768a = eVar;
        this.f27775h = eVar.f27761h;
        m mVar = eVar.f27759f.getApplicationContext() instanceof m ? (m) eVar.f27759f.getApplicationContext() : (m) o.f27785a.get();
        p pVarA = mVar != null ? mVar.a() : null;
        if (pVarA == null) {
            this.f27776i = null;
        } else if (pVarA.a() == com.google.android.libraries.navigation.internal.aee.f.CPS_APP_PROCESS_GLOBAL_PROVIDER || pVarA.a() == com.google.android.libraries.navigation.internal.aee.f.NON_CPS_APP_PROCESS_GLOBAL_PROVIDER) {
            this.f27776i = pVarA;
        } else {
            this.f27776i = null;
        }
        this.f27777j = mVar != null ? mVar.b() : null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        bi biVar = aVar.f15117b;
        com.google.android.libraries.navigation.internal.aee.b bVar = (com.google.android.libraries.navigation.internal.aee.b) biVar;
        bVar.f16072b |= 1;
        bVar.f16073c = jCurrentTimeMillis;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(TimeZone.getDefault().getOffset(((com.google.android.libraries.navigation.internal.aee.b) biVar).f16073c));
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.aee.b bVar2 = (com.google.android.libraries.navigation.internal.aee.b) aVar.f15117b;
        bVar2.f16072b |= 131072;
        bVar2.f16077g = seconds;
        if (com.google.android.libraries.navigation.internal.mv.a.b(eVar.f27759f)) {
            if (!aVar.f15117b.G()) {
                aVar.x();
            }
            com.google.android.libraries.navigation.internal.aee.b bVar3 = (com.google.android.libraries.navigation.internal.aee.b) aVar.f15117b;
            bVar3.f16072b |= 8388608;
            bVar3.f16078h = true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime != 0) {
            if (!aVar.f15117b.G()) {
                aVar.x();
            }
            com.google.android.libraries.navigation.internal.aee.b bVar4 = (com.google.android.libraries.navigation.internal.aee.b) aVar.f15117b;
            bVar4.f16072b |= 2;
            bVar4.f16074d = jElapsedRealtime;
        }
    }

    public final f a(int[] iArr) {
        if (this.f27768a.c()) {
            throw new IllegalArgumentException("addExperimentIds forbidden on deidentified logger");
        }
        if (iArr != null && (iArr.length) != 0) {
            if (this.f27771d == null) {
                this.f27771d = new ArrayList();
            }
            for (int i7 : iArr) {
                this.f27771d.add(Integer.valueOf(i7));
            }
        }
        return this;
    }

    public abstract com.google.android.libraries.navigation.internal.kv.t b();

    public final void c(p pVar) {
        com.google.android.libraries.navigation.internal.aee.g gVar = ((com.google.android.libraries.navigation.internal.aee.b) this.f27769b.f15117b).f16079i;
        if (gVar == null) {
            gVar = com.google.android.libraries.navigation.internal.aee.g.f16101a;
        }
        bb bbVar = (bb) gVar.H(5);
        bbVar.z(gVar);
        com.google.android.libraries.navigation.internal.aee.d dVar = (com.google.android.libraries.navigation.internal.aee.d) bbVar;
        com.google.android.libraries.navigation.internal.aee.f fVarA = pVar.a();
        if (!dVar.f15117b.G()) {
            dVar.x();
        }
        bi biVar = dVar.f15117b;
        com.google.android.libraries.navigation.internal.aee.g gVar2 = (com.google.android.libraries.navigation.internal.aee.g) biVar;
        gVar2.f16105d = fVarA.f16100l;
        gVar2.f16103b |= 2;
        com.google.android.libraries.navigation.internal.adv.d dVar2 = ((com.google.android.libraries.navigation.internal.aee.g) biVar).f16104c;
        if (dVar2 == null) {
            dVar2 = com.google.android.libraries.navigation.internal.adv.d.f15772a;
        }
        bb bbVar2 = (bb) dVar2.H(5);
        bbVar2.z(dVar2);
        com.google.android.libraries.navigation.internal.adv.c cVar = (com.google.android.libraries.navigation.internal.adv.c) bbVar2;
        com.google.android.libraries.navigation.internal.adv.b bVar = ((com.google.android.libraries.navigation.internal.adv.d) cVar.f15117b).f15775c;
        if (bVar == null) {
            bVar = com.google.android.libraries.navigation.internal.adv.b.f15768a;
        }
        bb bbVar3 = (bb) bVar.H(5);
        bbVar3.z(bVar);
        com.google.android.libraries.navigation.internal.adv.a aVar = (com.google.android.libraries.navigation.internal.adv.a) bbVar3;
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.adv.b bVar2 = (com.google.android.libraries.navigation.internal.adv.b) aVar.f15117b;
        bVar2.f15770b |= 1;
        bVar2.f15771c = 79508299;
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.adv.d dVar3 = (com.google.android.libraries.navigation.internal.adv.d) cVar.f15117b;
        com.google.android.libraries.navigation.internal.adv.b bVar3 = (com.google.android.libraries.navigation.internal.adv.b) aVar.v();
        bVar3.getClass();
        dVar3.f15775c = bVar3;
        dVar3.f15774b |= 1;
        com.google.android.libraries.navigation.internal.aee.a aVar2 = this.f27769b;
        if (!dVar.f15117b.G()) {
            dVar.x();
        }
        com.google.android.libraries.navigation.internal.aee.g gVar3 = (com.google.android.libraries.navigation.internal.aee.g) dVar.f15117b;
        com.google.android.libraries.navigation.internal.adv.d dVar4 = (com.google.android.libraries.navigation.internal.adv.d) cVar.v();
        dVar4.getClass();
        gVar3.f16104c = dVar4;
        gVar3.f16103b |= 1;
        com.google.android.libraries.navigation.internal.aee.g gVar4 = (com.google.android.libraries.navigation.internal.aee.g) dVar.v();
        if (!aVar2.f15117b.G()) {
            aVar2.x();
        }
        com.google.android.libraries.navigation.internal.aee.b bVar4 = (com.google.android.libraries.navigation.internal.aee.b) aVar2.f15117b;
        gVar4.getClass();
        bVar4.f16079i = gVar4;
        bVar4.f16072b |= 134217728;
    }

    public final int d() {
        int i7 = this.f27779l;
        return i7 != 0 ? i7 : this.f27768a.f27767n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AbstractLogEventBuilder");
        sb.append("uploadAccount: ");
        sb.append((String) null);
        sb.append(", logSourceName: ");
        sb.append(this.f27775h);
        sb.append(", qosTier: ");
        int iD = d();
        int i7 = iD - 1;
        if (iD == 0) {
            throw null;
        }
        sb.append(i7);
        sb.append(", veMessage: ");
        sb.append((Object) null);
        sb.append(", testCodes: null, mendelPackages: null, experimentIds: ");
        ArrayList arrayList = this.f27771d;
        sb.append(arrayList != null ? e.a(arrayList) : null);
        sb.append(", experimentTokens: ");
        ArrayList arrayList2 = this.f27772e;
        sb.append(arrayList2 != null ? e.a(arrayList2) : null);
        sb.append(", addPhenotype: ");
        sb.append(true);
        sb.append("]");
        return sb.toString();
    }
}
