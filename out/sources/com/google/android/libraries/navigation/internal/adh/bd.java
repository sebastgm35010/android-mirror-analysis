package com.google.android.libraries.navigation.internal.adh;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bd extends bb implements bf {
    protected bd(be beVar) {
        super(beVar);
    }

    private final av c() {
        av avVar = ((be) this.f15117b).A;
        if (!avVar.f15077c) {
            return avVar;
        }
        av avVarC = avVar.clone();
        ((be) this.f15117b).A = avVarC;
        return avVarC;
    }

    private final void d(bh bhVar) {
        if (bhVar.f15123a != this.f15116a) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bf
    public final boolean B(ap apVar) {
        be beVar = (be) this.f15117b;
        bh bhVarS = bi.s(apVar);
        beVar.h(bhVarS);
        return beVar.A.n(bhVarS.f15126d);
    }

    public final void C(ap apVar, Object obj) {
        bh bhVarS = bi.s(apVar);
        d(bhVarS);
        if (!this.f15117b.G()) {
            x();
        }
        c().l(bhVarS.f15126d, bhVarS.e(obj));
    }

    public final void D(ap apVar) {
        bh bhVarS = bi.s(apVar);
        d(bhVarS);
        if (!this.f15117b.G()) {
            x();
        }
        av avVarC = c();
        avVarC.f15076b.remove(bhVarS.f15126d);
        if (avVarC.f15076b.isEmpty()) {
            avVarC.f15078d = false;
        }
    }

    public final void E(ap apVar, Object obj) {
        bh bhVarS = bi.s(apVar);
        d(bhVarS);
        if (!this.f15117b.G()) {
            x();
        }
        av avVarC = c();
        bg bgVar = bhVarS.f15126d;
        if (!bgVar.f15122d) {
            obj = bhVarS.e(obj);
        } else if (bgVar.c() == et.ENUM) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(bhVarS.e(it.next()));
            }
            obj = arrayList;
        }
        avVarC.m(bgVar, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bb, com.google.android.libraries.navigation.internal.adh.cx
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final be w() {
        if (!((be) this.f15117b).G()) {
            return (be) this.f15117b;
        }
        ((be) this.f15117b).A.e();
        return (be) super.w();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bf
    public final Object i(ap apVar) {
        be beVar = (be) this.f15117b;
        bh bhVarS = bi.s(apVar);
        beVar.h(bhVarS);
        Object objK = beVar.A.k(bhVarS.f15126d);
        return objK == null ? bhVarS.f15124b : bhVarS.c(objK);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bb
    public final void x() {
        super.x();
        bi biVar = this.f15117b;
        if (((be) biVar).A != av.f15075a) {
            be beVar = (be) biVar;
            beVar.A = beVar.A.clone();
        }
    }
}
