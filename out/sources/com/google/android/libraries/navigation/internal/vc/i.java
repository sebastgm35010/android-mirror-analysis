package com.google.android.libraries.navigation.internal.vc;

import com.google.android.libraries.navigation.internal.acr.m;
import com.google.android.libraries.navigation.internal.en.u;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.nj;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ez f37930a;

    public final synchronized ez a() {
        try {
            if (this.f37930a == null) {
                ev evVar = new ev();
                nj njVarE = u.f24121a.keySet().listIterator();
                while (njVarE.hasNext()) {
                    Integer num = (Integer) njVarE.next();
                    com.google.android.libraries.navigation.internal.ew.a aVar = num.intValue() == m.NAVIGATION_STATUS.eP ? new com.google.android.libraries.navigation.internal.ew.a() : null;
                    if (aVar != null) {
                        evVar.e(num, aVar);
                    }
                }
                this.f37930a = evVar.d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f37930a;
    }
}
