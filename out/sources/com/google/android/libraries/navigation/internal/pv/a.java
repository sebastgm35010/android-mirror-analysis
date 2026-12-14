package com.google.android.libraries.navigation.internal.pv;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.gs.i;
import com.google.android.libraries.navigation.internal.gs.n;
import com.google.android.libraries.navigation.internal.kb.j;
import com.google.android.libraries.navigation.internal.kb.k;
import com.google.android.libraries.navigation.internal.kd.ao;
import com.google.android.libraries.navigation.internal.kd.q;
import com.google.android.libraries.navigation.internal.kd.x;
import com.google.android.libraries.navigation.internal.kd.y;
import com.google.android.libraries.navigation.internal.kd.z;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static void a(com.google.android.libraries.navigation.internal.kc.a aVar, an anVar, i iVar, ao aoVar) {
        z zVar = new z("NetworkFetchEndToEndLatency".concat(String.valueOf(q.b(anVar))), x.MAP);
        n nVar = iVar.f25157b;
        y yVarA = q.a(anVar);
        long j7 = nVar.f25211c - nVar.f25210b;
        ar.s((k) aVar.a(zVar), "No histogram for %s", zVar.f27321b);
        ((k) aVar.a(zVar)).a(j7);
        ((j) aVar.a(yVarA)).b(aoVar.f27465y);
    }

    public static void b(com.google.android.libraries.navigation.internal.kc.a aVar, an anVar, ao aoVar) {
        ((j) aVar.a(q.a(anVar))).b(aoVar.f27465y);
    }
}
