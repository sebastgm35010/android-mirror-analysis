package com.google.android.libraries.navigation.internal.adh;

/* JADX INFO: loaded from: classes4.dex */
public abstract class be extends bi implements bf {
    public av A = av.f15075a;

    @Override // com.google.android.libraries.navigation.internal.adh.bf
    public final boolean B(ap apVar) {
        throw null;
    }

    final av g() {
        av avVar = this.A;
        if (avVar.f15077c) {
            this.A = avVar.clone();
        }
        return this.A;
    }

    public final void h(bh bhVar) {
        if (bhVar.f15123a != ((bi) H(6))) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bf
    public final Object i(ap apVar) {
        bh bhVarS = bi.s(apVar);
        h(bhVarS);
        Object objK = this.A.k(bhVarS.f15126d);
        return objK == null ? bhVarS.f15124b : bhVarS.c(objK);
    }
}
