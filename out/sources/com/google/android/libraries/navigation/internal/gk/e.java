package com.google.android.libraries.navigation.internal.gk;

import com.google.android.libraries.navigation.internal.abb.ll;
import com.google.android.libraries.navigation.internal.abb.qp;
import com.google.android.libraries.navigation.internal.abd.ao;
import com.google.android.libraries.navigation.internal.abd.bb;
import com.google.android.libraries.navigation.internal.abd.bh;
import com.google.android.libraries.navigation.internal.abd.bj;
import com.google.android.libraries.navigation.internal.abd.bl;
import com.google.android.libraries.navigation.internal.abd.cq;
import com.google.android.libraries.navigation.internal.abd.cs;
import com.google.android.libraries.navigation.internal.abd.cx;
import com.google.android.libraries.navigation.internal.abd.dd;
import com.google.android.libraries.navigation.internal.abd.dh;
import com.google.android.libraries.navigation.internal.abd.dj;
import com.google.android.libraries.navigation.internal.abd.eg;
import com.google.android.libraries.navigation.internal.abd.fd;
import com.google.android.libraries.navigation.internal.abd.fe;
import com.google.android.libraries.navigation.internal.abd.z;
import com.google.android.libraries.navigation.internal.acg.af;
import com.google.android.libraries.navigation.internal.aef.Cdo;
import com.google.android.libraries.navigation.internal.aef.al;
import com.google.android.libraries.navigation.internal.aef.ar;
import com.google.android.libraries.navigation.internal.aef.be;
import com.google.android.libraries.navigation.internal.aef.bs;
import com.google.android.libraries.navigation.internal.aef.ca;
import com.google.android.libraries.navigation.internal.aef.cc;
import com.google.android.libraries.navigation.internal.aef.ce;
import com.google.android.libraries.navigation.internal.aef.cu;
import com.google.android.libraries.navigation.internal.aef.dr;
import com.google.android.libraries.navigation.internal.aef.em;
import com.google.android.libraries.navigation.internal.aef.es;
import com.google.android.libraries.navigation.internal.aef.fg;
import com.google.android.libraries.navigation.internal.aef.gg;
import com.google.android.libraries.navigation.internal.aef.gi;
import com.google.android.libraries.navigation.internal.aef.gq;
import com.google.android.libraries.navigation.internal.aef.kd;
import com.google.android.libraries.navigation.internal.aef.kg;
import com.google.android.libraries.navigation.internal.aef.ku;
import com.google.android.libraries.navigation.internal.aef.kw;
import com.google.android.libraries.navigation.internal.aef.ky;
import com.google.android.libraries.navigation.internal.aef.mf;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e implements d {
    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ be A() {
        be beVar = I(em.FEEDBACK).f16818s;
        return beVar == null ? be.f16462a : beVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ bs B() {
        bs bsVar = I(em.LOCATION).f16824y;
        return bsVar == null ? bs.f16505a : bsVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ ca C() {
        return b.c(this);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ cc D() {
        cc ccVar = I(em.MAP_CONTENT_ANNOTATIONS).N;
        return ccVar == null ? cc.f16561a : ccVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ ce E() {
        ce ceVar = I(em.MAP_LAYERS).M;
        return ceVar == null ? ce.f16569a : ceVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ cu F() {
        cu cuVar = I(em.MEMORY_MANAGEMENT).f16817r;
        return cuVar == null ? cu.f16611a : cuVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ Cdo G() {
        return b.d(this);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ dr H() {
        dr drVar = I(em.NAVIGATION_SDK).J;
        return drVar == null ? dr.f16702a : drVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ es J() {
        return b.e(this);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ fg K() {
        fg fgVar = I(em.PROMOTED_PLACES).E;
        return fgVar == null ? fg.f16895a : fgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ gg L() {
        gg ggVar = I(em.SATELLITE).B;
        return ggVar == null ? gg.f16977a : ggVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ gi M() {
        gi giVar = I(em.SAVED_STATE_EXPIRATION).f16825z;
        return giVar == null ? gi.f16982a : giVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ gq N() {
        gq gqVar = I(em.SQLITE_TILE_CACHE).G;
        return gqVar == null ? gq.f17004a : gqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ kd O() {
        kd kdVar = I(em.TEXT_TO_SPEECH).f16820u;
        return kdVar == null ? kd.f17365a : kdVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ kg P() {
        kg kgVar = I(em.TILE_TYPE_EXPIRATION).f16815p;
        return kgVar == null ? kg.f17386b : kgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ ku Q() {
        ku kuVar = I(em.TRAFFIC).C;
        return kuVar == null ? ku.f17469a : kuVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final kw R() {
        kw kwVar = I(em.TRANSIT_PAGES).H;
        return kwVar == null ? kw.f17473a : kwVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final ky S() {
        ky kyVar = I(em.TRANSIT_TRACKING).K;
        return kyVar == null ? ky.f17475a : kyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ mf T() {
        mf mfVar = I(em.VECTOR_MAPS).f16809j;
        return mfVar == null ? mf.f17574a : mfVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ ll c() {
        ll llVar = I(em.NETWORK).f16821v;
        return llVar == null ? ll.f9329a : llVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ qp d() {
        qp qpVar = I(em.TRIGGER_EXPERIMENT_ID).L;
        return qpVar == null ? qp.f9720a : qpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ com.google.android.libraries.navigation.internal.abd.i e() {
        com.google.android.libraries.navigation.internal.ih.g gVarAa = aa();
        com.google.android.libraries.navigation.internal.abd.h hVar = I(em.BLUE_DOT).V;
        if (hVar == null) {
            hVar = com.google.android.libraries.navigation.internal.abd.h.f10356a;
        }
        return gVarAa.a(hVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ com.google.android.libraries.navigation.internal.abd.k f() {
        com.google.android.libraries.navigation.internal.abd.k kVar = I(em.CRISIS).U;
        return kVar == null ? com.google.android.libraries.navigation.internal.abd.k.f10358a : kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ com.google.android.libraries.navigation.internal.abd.m g() {
        return b.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ z h() {
        z zVar = I(em.EXPLORE_MAP).I;
        return zVar == null ? z.f10403a : zVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ ao i() {
        ao aoVar = I(em.LIVE_TRIPS).Y;
        return aoVar == null ? ao.f9956a : aoVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ bb j() {
        bb bbVar = I(em.LOCATION_SHARING).F;
        return bbVar == null ? bb.f9981a : bbVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ bh k() {
        bh bhVar = I(em.MAP_CONTENT).T;
        return bhVar == null ? bh.f9993a : bhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ bj l() {
        bj bjVar = I(em.MAP_CORE_GEO_CONSUMER).ab;
        return bjVar == null ? bj.f10012a : bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ bl m() {
        bl blVar = I(em.MAP_CORE).aa;
        return blVar == null ? bl.f10017a : blVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ cq n() {
        cq cqVar = I(em.NAVIGATION2).ac;
        return cqVar == null ? cq.f10106a : cqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ cs o() {
        cs csVar = I(em.NOTIFICATIONS).A;
        return csVar == null ? cs.f10121a : csVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ cx p() {
        cx cxVar = I(em.PLATFORM).X;
        return cxVar == null ? cx.f10144a : cxVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ dd q() {
        dd ddVar = I(em.SYSTEM_HEALTH).R;
        return ddVar == null ? dd.f10166a : ddVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ dh r() {
        dh dhVar = I(em.TERRA).W;
        return dhVar == null ? dh.f10192a : dhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ dj s() {
        dj djVar = I(em.TRANSIT_DIRECTIONS).O;
        return djVar == null ? dj.f10196a : djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ eg t() {
        eg egVar = I(em.UGC_MIDTRIP).Z;
        return egVar == null ? eg.f10250a : egVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ fe u() {
        com.google.android.libraries.navigation.internal.ih.g gVarAa = aa();
        fd fdVar = I(em.USER_GENERATED_CONTENT).f16814o;
        if (fdVar == null) {
            fdVar = fd.f10342a;
        }
        return gVarAa.b(fdVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ com.google.android.libraries.navigation.internal.abd.fg v() {
        com.google.android.libraries.navigation.internal.abd.fg fgVar = I(em.VMS_DATA_BACK).S;
        return fgVar == null ? com.google.android.libraries.navigation.internal.abd.fg.f10354a : fgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ af w() {
        return b.b(this);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ com.google.android.libraries.navigation.internal.aef.l x() {
        com.google.android.libraries.navigation.internal.aef.l lVar = I(em.CAR).f16822w;
        return lVar == null ? com.google.android.libraries.navigation.internal.aef.l.f17481a : lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ al y() {
        al alVar = I(em.DIRECTIONS_EXPERIMENTS).D;
        return alVar == null ? al.f16363a : alVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final /* synthetic */ ar z() {
        ar arVar = I(em.DIRECTIONS_PAGE).f16813n;
        return arVar == null ? ar.f16386a : arVar;
    }
}
