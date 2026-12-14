package com.google.android.libraries.navigation.internal.ii;

import com.google.android.libraries.navigation.internal.aef.be;
import com.google.android.libraries.navigation.internal.na.p;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
class a implements Function {
    public static final p a(be beVar) {
        com.google.android.libraries.navigation.internal.na.k kVar = (com.google.android.libraries.navigation.internal.na.k) p.f29209a.q();
        if ((beVar.f16464b & 2) != 0) {
            int i7 = beVar.f16465c;
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar = (p) kVar.f15117b;
            pVar.f29211b |= 1;
            pVar.f29212c = i7;
        }
        if ((beVar.f16464b & 4) != 0) {
            int i8 = beVar.f16466d;
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar2 = (p) kVar.f15117b;
            pVar2.f29211b |= 2;
            pVar2.f29213d = i8;
        }
        return (p) kVar.v();
    }

    @Override // java.util.function.Function
    public final /* bridge */ /* synthetic */ Object apply(Object obj) {
        throw null;
    }
}
