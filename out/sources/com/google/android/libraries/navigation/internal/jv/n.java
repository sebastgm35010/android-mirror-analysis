package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.ex;
import com.google.android.libraries.navigation.internal.aef.ez;
import com.google.android.libraries.navigation.internal.aef.fa;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ez f27039a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f27040d;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(ez ezVar, String str, com.google.android.libraries.navigation.internal.mb.b bVar) {
        long jC = bVar.c();
        super(jC, jC);
        ar.q(ezVar);
        this.f27039a = ezVar;
        this.f27040d = str;
    }

    @Override // com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            ex exVar = (ex) fa.f16884a.q();
            if (!exVar.f15117b.G()) {
                exVar.x();
            }
            ez ezVar = this.f27039a;
            bi biVar = exVar.f15117b;
            fa faVar = (fa) biVar;
            faVar.f16887c = ezVar.f16857j;
            faVar.f16886b |= 1;
            String str = this.f27040d;
            if (!biVar.G()) {
                exVar.x();
            }
            fa faVar2 = (fa) exVar.f15117b;
            faVar2.f16886b |= 2;
            faVar2.f16888d = str;
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar = (lc) lbVar.f15117b;
            fa faVar3 = (fa) exVar.v();
            lc lcVar2 = lc.f17489a;
            faVar3.getClass();
            lcVar.f17501l = faVar3;
            lcVar.f17491b |= 256;
        } catch (Throwable th) {
            throw th;
        }
    }
}
