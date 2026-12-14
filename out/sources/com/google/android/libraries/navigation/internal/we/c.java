package com.google.android.libraries.navigation.internal.we;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.yu.br;
import com.google.android.libraries.navigation.internal.yu.bs;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jp.n f38210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f38211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final aa f38212c;

    public c(com.google.android.libraries.navigation.internal.jp.n nVar, aa aaVar, Executor executor) {
        this.f38210a = nVar;
        this.f38212c = aaVar;
        this.f38211b = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.we.a
    public final void a(com.google.android.libraries.navigation.internal.ys.p pVar) {
        com.google.android.libraries.navigation.internal.ju.g gVar = new com.google.android.libraries.navigation.internal.ju.g();
        gVar.b(pVar);
        this.f38210a.n(gVar.a());
        if (com.google.android.libraries.navigation.internal.aeq.j.c()) {
            this.f38212c.a(pVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.we.a
    public final void b(final com.google.android.libraries.navigation.internal.ys.p pVar) {
        this.f38211b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.we.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f38208a.a(pVar);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.we.a
    public final void c(com.google.android.libraries.navigation.internal.ys.p pVar, List list) {
        br brVar = (br) bs.f41100a.q();
        if (!brVar.f15117b.G()) {
            brVar.x();
        }
        bs bsVar = (bs) brVar.f15117b;
        bz bzVar = bsVar.f41103c;
        if (!bzVar.c()) {
            bsVar.f41103c = bi.y(bzVar);
        }
        com.google.android.libraries.navigation.internal.adh.b.n(list, bsVar.f41103c);
        bs bsVar2 = (bs) brVar.v();
        com.google.android.libraries.navigation.internal.jp.n nVar = this.f38210a;
        com.google.android.libraries.navigation.internal.ju.g gVar = new com.google.android.libraries.navigation.internal.ju.g();
        gVar.b(pVar);
        gVar.f26971a = bsVar2;
        nVar.n(gVar.a());
        if (com.google.android.libraries.navigation.internal.aeq.j.c()) {
            this.f38212c.b(pVar, list);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.we.a
    public final void d() {
    }
}
