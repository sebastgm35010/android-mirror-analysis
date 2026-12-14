package com.google.android.libraries.navigation.internal.uy;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.di.p;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.wf.fu;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ye.j;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f37811b = j.e("com.google.android.libraries.navigation.internal.uy.d");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f37813c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f37816f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final CopyOnWriteArraySet f37812a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f37814d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f37815e = new c(this);

    public d(com.google.android.libraries.navigation.internal.ir.e eVar, a aVar) {
        this.f37813c = eVar;
        this.f37816f = aVar;
    }

    public final synchronized void a() {
        a aVar = this.f37816f;
        if (aVar == null || !aVar.g()) {
            return;
        }
        this.f37816f.f();
    }

    public final synchronized void b(fu fuVar) {
        try {
            CopyOnWriteArraySet copyOnWriteArraySet = this.f37812a;
            boolean zIsEmpty = copyOnWriteArraySet.isEmpty();
            copyOnWriteArraySet.add(fuVar);
            if (zIsEmpty) {
                a aVar = this.f37816f;
                if (aVar != null) {
                    aVar.c();
                }
                if (!this.f37814d) {
                    com.google.android.libraries.navigation.internal.ir.e eVar = this.f37813c;
                    c cVar = this.f37815e;
                    fv fvVar = new fv();
                    ap apVar = ap.UI_THREAD;
                    fvVar.b(p.class, new e(0, p.class, cVar, apVar));
                    fvVar.b(com.google.android.libraries.navigation.internal.p002do.a.class, new e(1, com.google.android.libraries.navigation.internal.p002do.a.class, cVar, apVar));
                    fvVar.b(com.google.android.libraries.navigation.internal.dd.d.class, new e(2, com.google.android.libraries.navigation.internal.dd.d.class, cVar, apVar));
                    eVar.c(cVar, fvVar.a());
                    this.f37814d = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(fu fuVar) {
        a aVar;
        if (this.f37812a.remove(fuVar) && this.f37812a.isEmpty() && (aVar = this.f37816f) != null) {
            aVar.d();
        }
    }
}
