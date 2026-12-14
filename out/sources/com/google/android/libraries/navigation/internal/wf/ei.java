package com.google.android.libraries.navigation.internal.wf;

import android.app.Activity;
import com.google.android.libraries.navigation.NavigationApi;
import com.google.android.libraries.navigation.Navigator;
import com.google.android.libraries.navigation.TermsAndConditionsCheckOption;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public final class ei {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.iv.a f38448c = com.google.android.libraries.navigation.internal.iv.a.b(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.wf.dz
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            return new ei(fg.f38490b, ft.f38527f, com.google.android.libraries.navigation.internal.uv.c.f37796a, Executors.newSingleThreadExecutor());
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f38449a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final eg f38452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Navigator f38453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.environment.ak f38454g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Executor f38457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final fo f38458k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f38451d = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList f38455h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ArrayList f38456i = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f38450b = false;

    public ei(eg egVar, fo foVar, Executor executor, Executor executor2) {
        this.f38452e = egVar;
        this.f38458k = foVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(executor);
        this.f38457j = executor;
        com.google.android.libraries.navigation.internal.ya.ar.q(executor2);
        this.f38449a = executor2;
    }

    public static ei a() {
        return (ei) f38448c.a();
    }

    public final void b(com.google.android.libraries.navigation.environment.ak akVar, dt dtVar, NavigationApi.NavigatorListener navigatorListener, TermsAndConditionsCheckOption termsAndConditionsCheckOption) {
        synchronized (this.f38451d) {
            try {
                this.f38450b = true;
                Navigator navigator = this.f38453f;
                if (navigator != null) {
                    this.f38457j.execute(new eb(navigatorListener, navigator));
                    return;
                }
                this.f38455h.add(navigatorListener);
                if (this.f38455h.size() == 1) {
                    ed edVar = new ed(this, akVar);
                    if (((dy) dtVar).f38427b.v().d()) {
                        ((dy) dtVar).b(edVar);
                    } else {
                        Activity activity = ((dy) dtVar).f38426a;
                        if (activity == null) {
                            edVar.a(2);
                        } else {
                            ((dy) dtVar).f38428c.a(activity, ((dy) dtVar).f38427b.bk(), ((dy) dtVar).f38427b.v(), ((dy) dtVar).f38427b.bn(), null, null, null, new dv((dy) dtVar, edVar), termsAndConditionsCheckOption);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(com.google.android.libraries.navigation.environment.ak akVar, @NavigationApi.ErrorCode int i7) {
        Navigator navigatorA;
        if (i7 == 0) {
            fj fjVarA = this.f38458k.a(akVar.bs(), this.f38449a, Executors.newSingleThreadScheduledExecutor(), akVar.aP(), akVar.bo());
            com.google.android.libraries.navigation.internal.aeg.b bVar = (com.google.android.libraries.navigation.internal.aeg.b) com.google.android.libraries.navigation.internal.aeg.e.f18027a.q();
            com.google.android.libraries.navigation.internal.aeg.d dVar = com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_INIT;
            if (!bVar.f15117b.G()) {
                bVar.x();
            }
            com.google.android.libraries.navigation.internal.aeg.e eVar = (com.google.android.libraries.navigation.internal.aeg.e) bVar.f15117b;
            eVar.f18030c = dVar.f17977j;
            eVar.f18029b |= 1;
            ((ft) fjVarA).g(bVar, 0);
            navigatorA = this.f38452e.a(akVar, fjVarA);
        } else {
            navigatorA = null;
        }
        synchronized (this.f38451d) {
            try {
                this.f38453f = navigatorA;
                this.f38454g = akVar;
                if (navigatorA != null) {
                    ArrayList arrayList = new ArrayList(this.f38456i);
                    this.f38456i.clear();
                    this.f38457j.execute(new ee(arrayList, navigatorA, akVar));
                }
                ArrayList arrayList2 = new ArrayList(this.f38455h);
                this.f38455h.clear();
                this.f38457j.execute(new ef(arrayList2, navigatorA, i7));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(eh ehVar) {
        synchronized (this.f38451d) {
            try {
                Navigator navigator = this.f38453f;
                com.google.android.libraries.navigation.environment.ak akVar = this.f38454g;
                if (navigator == null) {
                    this.f38456i.add(ehVar);
                } else {
                    this.f38457j.execute(new ea(ehVar, navigator, akVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(eh ehVar) {
        synchronized (this.f38451d) {
            this.f38456i.remove(ehVar);
        }
    }

    public final boolean f() {
        boolean z6;
        synchronized (this.f38451d) {
            z6 = this.f38450b;
        }
        return z6;
    }

    public final boolean g() {
        boolean z6;
        synchronized (this.f38451d) {
            z6 = this.f38453f != null;
        }
        return z6;
    }
}
