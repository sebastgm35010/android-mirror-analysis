package com.google.android.libraries.navigation.internal.jv;

import androidx.annotation.CallSuper;
import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yu.ah;
import com.google.android.libraries.navigation.internal.yu.ai;
import com.google.android.libraries.navigation.internal.yu.de;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f27014c;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private al f27015k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f27016l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f27017m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Integer f27018n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f27019o = false;

    public c(long j7, long j8) {
        this.f27013b = j7;
        this.f27014c = j8;
    }

    @CallSuper
    public synchronized void b(lb lbVar) {
        try {
            this.f27019o = true;
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            long j7 = this.f27013b;
            bi biVar = lbVar.f15117b;
            lc lcVar = (lc) biVar;
            lc lcVar2 = lc.f17489a;
            lcVar.f17491b |= 1;
            lcVar.f17493d = j7;
            al alVar = this.f27015k;
            if (alVar != null) {
                if (!biVar.G()) {
                    lbVar.x();
                }
                lc lcVar3 = (lc) lbVar.f15117b;
                lcVar3.f17495f = alVar;
                lcVar3.f17491b |= 4;
            }
            String str = this.f27016l;
            if (str != null) {
                if (!lbVar.f15117b.G()) {
                    lbVar.x();
                }
                lc lcVar4 = (lc) lbVar.f15117b;
                lcVar4.f17491b |= 2;
                lcVar4.f17494e = str;
            }
            if (this.f27017m) {
                if (!lbVar.f15117b.G()) {
                    lbVar.x();
                }
                lc lcVar5 = (lc) lbVar.f15117b;
                lcVar5.f17491b |= 32;
                lcVar5.f17497h = true;
            }
            Integer num = this.f27018n;
            if (num != null) {
                ah ahVar = (ah) ai.f40968a.q();
                int iIntValue = num.intValue();
                if (!ahVar.f15117b.G()) {
                    ahVar.x();
                }
                ai aiVar = (ai) ahVar.f15117b;
                aiVar.f40970b = 1 | aiVar.f40970b;
                aiVar.f40971c = iIntValue;
                ai aiVar2 = (ai) ahVar.v();
                if (!lbVar.f15117b.G()) {
                    lbVar.x();
                }
                lc lcVar6 = (lc) lbVar.f15117b;
                aiVar2.getClass();
                lcVar6.f17499j = aiVar2;
                lcVar6.f17491b |= 64;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    protected final synchronized ak c() {
        al alVar = this.f27015k;
        if (alVar == null) {
            return (ak) al.f13174a.q();
        }
        bb bbVar = (bb) alVar.H(5);
        bbVar.z(alVar);
        return (ak) bbVar;
    }

    public final synchronized al d() {
        return this.f27015k;
    }

    public final synchronized lc e() {
        lb lbVar;
        lbVar = (lb) lc.f17489a.q();
        b(lbVar);
        ar.k(this.f27019o);
        this.f27019o = false;
        return (lc) lbVar.v();
    }

    public final synchronized String f() {
        return this.f27016l;
    }

    public final synchronized void g() {
        this.f27017m = true;
    }

    public final synchronized void h(String str) {
        this.f27016l = str;
    }

    @Deprecated
    public final synchronized void i(al alVar) {
        this.f27015k = alVar;
    }

    public final synchronized void j(de deVar) {
        if (deVar != null) {
            try {
                ak akVarC = c();
                if (!akVarC.f15117b.G()) {
                    akVarC.x();
                }
                al alVar = (al) akVarC.f15117b;
                al alVar2 = al.f13174a;
                alVar.f13183i = deVar;
                alVar.f13176b |= 4194304;
                this.f27015k = (al) akVarC.v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean k() {
        return false;
    }

    public final synchronized void l(int i7) {
        this.f27018n = Integer.valueOf(i7);
    }

    public final synchronized void m(int i7) {
        if (this.f27018n == null) {
            l(i7);
        }
    }
}
