package com.google.android.libraries.navigation.internal.ix;

import com.google.android.libraries.navigation.internal.ael.j;
import com.google.android.libraries.navigation.internal.gh.p;
import com.google.android.libraries.navigation.internal.gh.q;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.zi.n;
import io.grpc.internal.GrpcUtil;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26753c;

    public d(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3) {
        this.f26751a = aVar;
        this.f26752b = aVar2;
        this.f26753c = aVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        ((q) this.f26751a).a();
        ((com.google.android.libraries.navigation.internal.gu.b) this.f26752b).a();
        Set set = (Set) ((com.google.android.libraries.navigation.internal.ael.g) this.f26753c).f18183a;
        fs fsVar = new fs();
        fsVar.c(c.a(com.google.android.libraries.navigation.internal.gu.a.b("https://mobilemaps-pa.googleapis.com:443")));
        fsVar.c(c.a(p.b()));
        fsVar.c(new com.google.android.libraries.navigation.internal.zi.c("any.googlevideo.com", GrpcUtil.DEFAULT_PORT_SSL, GrpcUtil.DEFAULT_PORT_SSL));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            fsVar.c(n.d((String) it.next()));
        }
        fu fuVarI = fsVar.i();
        j.d(fuVarI);
        return fuVarI;
    }
}
