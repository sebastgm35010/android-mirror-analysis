package com.google.android.libraries.navigation.internal.ii;

import com.google.android.libraries.navigation.internal.abd.dd;
import com.google.android.libraries.navigation.internal.na.p;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
class c implements Function {
    public static final p a(dd ddVar) {
        com.google.android.libraries.navigation.internal.na.k kVar = (com.google.android.libraries.navigation.internal.na.k) p.f29209a.q();
        if ((ddVar.f10168b & 16384) != 0) {
            boolean z6 = ddVar.f10170d;
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar = (p) kVar.f15117b;
            pVar.f29211b |= 2048;
            pVar.f29223n = z6;
        }
        return (p) kVar.v();
    }

    @Override // java.util.function.Function
    public final /* bridge */ /* synthetic */ Object apply(Object obj) {
        throw null;
    }
}
