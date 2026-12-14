package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;
import com.google.android.libraries.navigation.internal.yu.dg;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p extends g {
    public p(com.google.android.libraries.navigation.internal.mb.b bVar) {
        super(bVar.c());
    }

    protected abstract dg a();

    @Override // com.google.android.libraries.navigation.internal.jv.g
    public final synchronized void y(at atVar) {
        try {
            super.y(atVar);
            dg dgVarA = a();
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            au auVar2 = au.f41011a;
            auVar.f41029r = dgVarA;
            auVar.f41013b |= 2097152;
        } catch (Throwable th) {
            throw th;
        }
    }
}
