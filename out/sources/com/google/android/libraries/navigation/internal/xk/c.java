package com.google.android.libraries.navigation.internal.xk;

import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.g;
import com.google.android.libraries.navigation.internal.ael.p;
import com.google.android.libraries.navigation.internal.xi.au;
import com.google.android.libraries.navigation.internal.xi.q;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f39288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f39289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f39290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f39291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f39292e;

    public c(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5) {
        this.f39288a = aVar;
        this.f39289b = aVar2;
        this.f39290c = aVar3;
        this.f39291d = aVar4;
        this.f39292e = aVar5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Executor executor = (Executor) this.f39288a.a();
        com.google.android.libraries.navigation.internal.wz.f fVar = (com.google.android.libraries.navigation.internal.wz.f) this.f39289b.a();
        Object obj = ((g) this.f39291d).f18183a;
        Set setA = ((p) this.f39290c).a();
        an anVar = (an) obj;
        an anVar2 = (an) ((g) this.f39292e).f18183a;
        q qVar = new q();
        qVar.f39273a = executor;
        qVar.f39274b = fVar;
        if (anVar.g()) {
            com.google.android.libraries.navigation.internal.xm.a aVar = (com.google.android.libraries.navigation.internal.xm.a) anVar.c();
            com.google.android.libraries.navigation.internal.xo.a aVar2 = (com.google.android.libraries.navigation.internal.xo.a) anVar2.f();
            qVar.f39276d = aVar;
            qVar.f39275c = aVar2;
        }
        er erVarO = er.o(setA);
        int size = erVarO.size();
        for (int i7 = 0; i7 < size; i7++) {
            qVar.b((au) erVarO.get(i7));
        }
        return qVar.a();
    }
}
