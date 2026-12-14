package com.google.android.libraries.navigation.internal.qg;

import com.google.android.libraries.navigation.internal.aeg.ai;
import com.google.android.libraries.navigation.internal.aeg.aj;
import com.google.android.libraries.navigation.internal.ya.am;

/* JADX INFO: loaded from: classes4.dex */
final class v implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.qi.k f33661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile ai f33662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ w f33663c;

    public v(w wVar, com.google.android.libraries.navigation.internal.qi.k kVar) {
        this.f33663c = wVar;
        this.f33661a = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        if (am.a(oVar, com.google.android.libraries.navigation.internal.gs.o.f25214b)) {
            this.f33661a.n(2);
        } else {
            this.f33661a.n(1);
        }
        this.f33661a.i(false);
        this.f33661a.h();
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        aj ajVar = (aj) obj;
        if (ajVar.f17715b.size() == 0) {
            this.f33661a.n(1);
            this.f33661a.i(false);
            this.f33661a.h();
            return;
        }
        this.f33662b = (ai) ajVar.f17715b.get(0);
        synchronized (this.f33661a) {
            try {
                if (this.f33662b != null) {
                    boolean zQ = this.f33661a.q(this.f33662b);
                    if (this.f33663c.f33679m != null && zQ && this.f33661a.f33736c) {
                        this.f33663c.f33673g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qg.u
                            @Override // java.lang.Runnable
                            public final void run() {
                                v vVar = this.f33660a;
                                if (vVar.f33663c.f33679m != null) {
                                    vVar.f33663c.f33679m.a(vVar.f33662b);
                                }
                            }
                        });
                    }
                }
                this.f33661a.i(false);
                this.f33661a.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
