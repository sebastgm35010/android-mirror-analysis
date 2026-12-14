package com.google.android.libraries.navigation.internal.aak;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.TileProvider;
import com.google.android.libraries.navigation.internal.aaf.ev;
import com.google.android.libraries.navigation.internal.aaf.ew;
import com.google.android.libraries.navigation.internal.aaf.fb;
import com.google.android.libraries.navigation.internal.aaf.fq;
import com.google.android.libraries.navigation.internal.aaf.fr;
import com.google.android.libraries.navigation.internal.aaf.ga;
import com.google.android.libraries.navigation.internal.aaf.gb;
import com.google.android.libraries.navigation.internal.aaf.gc;
import com.google.android.libraries.navigation.internal.aaf.hq;
import com.google.android.libraries.navigation.internal.aaf.hr;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class da implements fr, fb, com.google.android.libraries.navigation.internal.nu.ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f7443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final co f7444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    final Map f7445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    final List f7446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    int f7447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    aj f7448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    ct f7449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f7450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.nu.y f7451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.nw.h f7452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aaf.ac f7453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    private final cz f7454l;

    public da(float f7, @NonNull View view, @NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull com.google.android.libraries.navigation.internal.nw.h hVar, @NonNull com.google.android.libraries.navigation.internal.aaf.ac acVar, @NonNull co coVar) {
        cz czVar = cz.f7440a;
        this.f7445c = new HashMap();
        this.f7446d = new ArrayList();
        this.f7450h = f7;
        this.f7443a = view;
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "googleMapV2");
        this.f7451i = yVar;
        this.f7452j = hVar;
        this.f7453k = acVar;
        this.f7444b = coVar;
        this.f7454l = czVar;
        synchronized (this) {
            this.f7447e = Integer.MIN_VALUE;
            this.f7448f = null;
            this.f7449g = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ak
    public final synchronized void a(com.google.android.libraries.navigation.internal.pf.cj cjVar) {
        try {
            this.f7446d.clear();
            for (com.google.android.libraries.navigation.internal.nu.am amVar : cjVar.f31623a.values()) {
                int i7 = amVar.i();
                if (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4) {
                    ed edVarF = amVar.f();
                    if (!amVar.h()) {
                        List list = this.f7446d;
                        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.U);
                        edVarF.h(bhVarS);
                        Object objK = edVarF.A.k(bhVarS.f15126d);
                        list.add(((fu) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f12093c);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fb
    public final ev b(@NonNull ew ewVar) {
        return new ct(this.f7451i, this, ewVar, this.f7453k);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fb
    public final List c() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                for (String str : this.f7446d) {
                    ct ctVar = (ct) this.f7445c.get(str);
                    if (ctVar != null) {
                        arrayList.add(new cy(str, ctVar.f7404a.c(), ctVar.l(), Integer.parseInt(ctVar.f7404a.f6630a.substring(1))));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList, cy.f7435a);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ct ctVar2 = (ct) this.f7445c.get(((cy) arrayList.get(i7)).f7436b);
            if (ctVar2 != null) {
                arrayList2.add(ctVar2.f7404a);
            }
        }
        return arrayList2;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fb
    public final List d() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f7446d.iterator();
                while (it.hasNext()) {
                    ct ctVar = (ct) this.f7445c.get((String) it.next());
                    if (ctVar != null) {
                        arrayList.add(ctVar.f7404a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fr
    @Nullable
    public final com.google.android.libraries.navigation.internal.aaf.cp e(@NonNull com.google.android.libraries.navigation.internal.aaf.cq cqVar) {
        aa aaVar = new aa(this.f7451i, cqVar, j());
        aaVar.f7243f.a();
        boolean z6 = aaVar.f7247j;
        boolean z7 = false;
        if (!z6 && !aaVar.f7248k) {
            z7 = true;
        }
        com.google.android.libraries.navigation.internal.aad.s.e(z7, "isInitialized=%s isRemoved=%s", Boolean.valueOf(z6), Boolean.valueOf(aaVar.f7248k));
        com.google.android.libraries.navigation.internal.ace.an anVar = aaVar.f7245h;
        int i7 = aaVar.f7244g;
        if (!anVar.f15117b.G()) {
            anVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ao aoVar = (com.google.android.libraries.navigation.internal.ace.ao) anVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.ao aoVar2 = com.google.android.libraries.navigation.internal.ace.ao.f11484a;
        aoVar.f11486b |= 512;
        aoVar.f11495k = i7;
        aaVar.e();
        com.google.android.libraries.navigation.internal.ace.an anVar2 = aaVar.f7245h;
        cu cuVar = aaVar.f7242e;
        com.google.android.libraries.navigation.internal.nu.y yVar = aaVar.f7240c;
        com.google.android.libraries.navigation.internal.aaf.cq cqVar2 = aaVar.f7241d;
        int iA = cuVar.a(yVar, cqVar2.C(), cqVar2.B());
        if (!anVar2.f15117b.G()) {
            anVar2.x();
        }
        com.google.android.libraries.navigation.internal.ace.ao aoVar3 = (com.google.android.libraries.navigation.internal.ace.ao) anVar2.f15117b;
        aoVar3.f11486b |= 128;
        aoVar3.f11493i = iA;
        aaVar.f7246i.c((com.google.android.libraries.navigation.internal.ace.ao) aaVar.f7245h.v(), aa.f7238a, aaVar.d(), aaVar.c());
        aaVar.f7247j = true;
        return aaVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fr
    @Nullable
    public final fq f(@NonNull com.google.android.libraries.navigation.internal.aaf.au auVar) {
        dh dhVar = new dh(this.f7450h, this.f7451i, auVar, j());
        dhVar.d();
        return dhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fr
    @Nullable
    public final fq g(@NonNull ga gaVar) {
        dh dhVar = new dh(this.f7450h, this.f7451i, gaVar, j());
        dhVar.d();
        return dhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fr
    @Nullable
    public final gb h(@NonNull gc gcVar) {
        dm dmVar = new dm(this.f7450h, this.f7451i, gcVar, this.f7452j, j());
        if (!dmVar.f7490d) {
            dmVar.e();
            dmVar.f(null);
        }
        return dmVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fr
    @Nullable
    public final hq i(@NonNull hr hrVar) {
        dr drVar = new dr(this.f7451i, hrVar, j());
        drVar.f7523c.a();
        if (drVar.f7526f == null) {
            com.google.android.libraries.navigation.internal.nu.y yVar = drVar.f7521a;
            hr hrVar2 = drVar.f7522b;
            TileProvider tileProvider = hrVar2.f6935c;
            com.google.android.libraries.navigation.internal.nu.ah ahVarC = yVar.c();
            com.google.android.libraries.navigation.internal.aad.s.k(tileProvider, "tileProvider");
            String strConcat = "mapview-tileoverlay-".concat(String.valueOf(hrVar2.f6933a));
            com.google.android.libraries.navigation.internal.aad.s.k(strConcat, "tileProviderNameForPhoenix");
            d dVar = new d(strConcat, tileProvider);
            hr hrVar3 = drVar.f7522b;
            drVar.f7526f = ahVarC.a(dVar, hrVar3.p(), drVar.f7525e);
            drVar.b();
            drVar.a();
        }
        return drVar;
    }

    @VisibleForTesting
    final synchronized int j() {
        int i7;
        try {
            i7 = this.f7447e;
            if (i7 == 2147483644) {
                this.f7447e = Integer.MIN_VALUE;
            } else {
                this.f7447e = i7 + 1;
            }
        } catch (Throwable th) {
            throw th;
        }
        return i7;
    }

    public final void k() {
        aj ajVar;
        ct ctVar;
        synchronized (this) {
            ajVar = this.f7448f;
            ctVar = this.f7449g;
        }
        if (ajVar == null || ajVar.f7263c == null) {
            return;
        }
        l(ajVar, ctVar);
    }

    public final void l(@NonNull final aj ajVar, @NonNull ct ctVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(ajVar, "infoWindowRenderer");
        com.google.android.libraries.navigation.internal.aad.s.k(ctVar, "markerRenderer");
        ajVar.d();
        ajVar.f7262b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.ah
            @Override // java.lang.Runnable
            public final void run() {
                ew ewVar = ajVar.f7261a;
                ewVar.f6631b.g(ewVar);
            }
        });
        dw dwVar = ctVar.f7408e;
        com.google.android.libraries.navigation.internal.adh.bi biVar = dwVar.f15117b;
        if (((ed) biVar).f11880n != 2147483645) {
            if (!biVar.G()) {
                dwVar.x();
            }
            ed edVar = (ed) dwVar.f15117b;
            edVar.f11868b |= 32768;
            edVar.f11880n = 2147483645;
            ctVar.n();
        }
        synchronized (this) {
            try {
                if (this.f7448f == ajVar) {
                    this.f7448f = null;
                    this.f7449g = null;
                } else {
                    com.google.android.libraries.navigation.internal.aad.p.a(5, "closing unexpected info window", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(@NonNull aj ajVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(ajVar, "infoWindowRenderer");
        View view = this.f7443a;
        int width = view.getWidth();
        int height = view.getHeight();
        ajVar.d();
        ajVar.c(width, height);
        ajVar.e();
    }

    public final synchronized boolean n(@NonNull aj ajVar) {
        return ajVar == this.f7448f && ajVar.f7263c != null;
    }
}
