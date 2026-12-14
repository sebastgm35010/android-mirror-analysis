package com.google.android.libraries.navigation.internal.qm;

import com.google.android.libraries.navigation.internal.ace.ep;
import com.google.android.libraries.navigation.internal.ace.eq;
import com.google.android.libraries.navigation.internal.ace.ev;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e implements g {
    public static e c(int i7) {
        ep epVar = (ep) eq.f11935a.q();
        if (!epVar.f15117b.G()) {
            epVar.x();
        }
        eq eqVar = (eq) epVar.f15117b;
        eqVar.f11937b |= 1;
        eqVar.f11938c = i7;
        return new b((eq) epVar.v());
    }

    public static e d(ev evVar) {
        ep epVar = (ep) eq.f11935a.q();
        if (!epVar.f15117b.G()) {
            epVar.x();
        }
        int i7 = evVar.BP;
        eq eqVar = (eq) epVar.f15117b;
        eqVar.f11937b |= 1;
        eqVar.f11938c = i7;
        return new b((eq) epVar.v());
    }

    public abstract eq a();

    @Override // com.google.android.libraries.navigation.internal.qm.g
    public final int b() {
        return 1;
    }
}
