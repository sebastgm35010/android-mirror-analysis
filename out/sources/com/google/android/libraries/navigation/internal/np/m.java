package com.google.android.libraries.navigation.internal.np;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m {
    public static l g() {
        c cVar = new c();
        cVar.f29422e = 1;
        cVar.a(false);
        cVar.f29421d = (byte) (1 | cVar.f29421d);
        cVar.f29420c = "GL-Map";
        cVar.f29419b = new q() { // from class: com.google.android.libraries.navigation.internal.np.j
            @Override // com.google.android.libraries.navigation.internal.np.q
            public final boolean a(an anVar) {
                return true;
            }
        };
        cVar.f29418a = new br() { // from class: com.google.android.libraries.navigation.internal.np.k
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.TRUE;
            }
        };
        return cVar;
    }

    public abstract q a();

    public abstract br b();

    public abstract String c();

    public abstract boolean d();

    public abstract int e();

    public abstract void f();

    public final boolean i() {
        return false;
    }
}
