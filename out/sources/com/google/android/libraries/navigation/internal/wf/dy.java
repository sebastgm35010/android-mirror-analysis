package com.google.android.libraries.navigation.internal.wf;

import android.app.Activity;
import com.google.android.libraries.navigation.NavigationApi;

/* JADX INFO: loaded from: classes4.dex */
public final class dy implements dt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f38426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.environment.ak f38427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gi f38428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wg.b f38429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.we.a f38430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.fl.a f38431f;

    public dy(Activity activity, com.google.android.libraries.navigation.environment.ak akVar, gi giVar, com.google.android.libraries.navigation.internal.wg.b bVar, com.google.android.libraries.navigation.internal.fl.a aVar, com.google.android.libraries.navigation.internal.we.a aVar2) {
        this.f38426a = activity;
        com.google.android.libraries.navigation.internal.ya.ar.q(akVar);
        this.f38427b = akVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(giVar);
        this.f38428c = giVar;
        this.f38429d = bVar;
        this.f38431f = aVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(aVar2);
        this.f38430e = aVar2;
    }

    public static dt a(com.google.android.libraries.navigation.environment.ak akVar, gi giVar) {
        return new dy(null, akVar, giVar, new com.google.android.libraries.navigation.internal.wg.b(akVar.y(), akVar.F()), akVar.aV(), akVar.bk());
    }

    private static com.google.android.libraries.navigation.internal.gi.i d(com.google.android.libraries.navigation.environment.ak akVar) {
        com.google.android.libraries.navigation.internal.ya.an anVarAI = akVar.aI();
        boolean z6 = false;
        if (anVarAI.g() && (anVarAI.c() instanceof com.google.android.libraries.navigation.internal.gi.i)) {
            z6 = true;
        }
        com.google.android.libraries.navigation.internal.ya.ar.k(z6);
        return (com.google.android.libraries.navigation.internal.gi.i) anVarAI.c();
    }

    public final void b(ed edVar) {
        if (!this.f38431f.a("android.permission.ACCESS_FINE_LOCATION")) {
            edVar.a(4);
            return;
        }
        com.google.android.libraries.navigation.internal.gi.i iVarD = d(this.f38427b);
        iVarD.h(new dw(this, edVar));
        if (iVarD.c() != 0) {
            c(edVar, 1);
        } else {
            iVarD.b(new dx(this, edVar));
        }
    }

    public final void c(ed edVar, @NavigationApi.ErrorCode int i7) {
        d(this.f38427b).h(null);
        edVar.a(i7);
    }
}
