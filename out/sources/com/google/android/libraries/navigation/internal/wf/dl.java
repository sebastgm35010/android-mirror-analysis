package com.google.android.libraries.navigation.internal.wf;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.libraries.navigation.NavigationView;
import com.google.android.libraries.navigation.OnNavigationUiChangedListener;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalStateException;

/* JADX INFO: loaded from: classes4.dex */
public final class dl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nd.b f38375a = new com.google.android.libraries.navigation.internal.nd.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f38378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f38379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dk f38380f;

    public dl(dk dkVar) {
        this.f38380f = dkVar;
    }

    public final void a(boolean z6) {
        if (!this.f38376b || (z6 && !this.f38377c)) {
            this.f38378d = Boolean.valueOf(z6);
        } else {
            this.f38378d = null;
            b(z6, false);
        }
    }

    public final void b(final boolean z6, boolean z7) {
        com.google.android.libraries.navigation.internal.mk.cq cqVar;
        com.google.android.libraries.navigation.internal.mk.cq cqVar2;
        if (z6 != this.f38379e || z7) {
            this.f38379e = z6;
            NavigationView navigationView = (NavigationView) ((com.google.android.libraries.navigation.ar) this.f38380f).f5735a.get();
            if (navigationView != null) {
                if (z6) {
                    v vVar = navigationView.f5613b;
                    if (vVar != null) {
                        if (com.google.android.libraries.navigation.internal.aeq.d.c()) {
                            if (vVar.f38640c.getParent() == vVar.f38638a) {
                                vVar.f38640c.setVisibility(8);
                            }
                            if (vVar.f38639b.getParent() == vVar.f38638a) {
                                vVar.f38639b.setVisibility(8);
                            }
                        } else {
                            vVar.f38638a.removeView(vVar.f38640c);
                            vVar.f38638a.removeView(vVar.f38639b);
                        }
                    }
                    bp bpVar = navigationView.f5612a;
                    if (bpVar != null && (cqVar2 = bpVar.f38338o) != null) {
                        View viewA = cqVar2.a();
                        if (viewA.getParent() == null) {
                            dq dqVar = bpVar.f38335l;
                            if (dqVar != null) {
                                bpVar.f(dqVar);
                            }
                            bpVar.f38326c.addView(viewA);
                        }
                        viewA.setVisibility(0);
                    }
                } else {
                    bp bpVar2 = navigationView.f5612a;
                    if (bpVar2 != null && (cqVar = bpVar2.f38338o) != null && cqVar.a().getParent() != null) {
                        View viewA2 = bpVar2.f38338o.a();
                        viewA2.setVisibility(8);
                        if (!com.google.android.libraries.navigation.internal.aeq.d.f18293a.a().b()) {
                            bpVar2.f38338o.e();
                            bpVar2.f38326c.removeView(viewA2);
                        }
                    }
                    v vVar2 = navigationView.f5613b;
                    if (vVar2 != null) {
                        if (vVar2.f38640c.getParent() != vVar2.f38638a) {
                            if (vVar2.f38640c.getParent() != null) {
                                ((ViewGroup) vVar2.f38640c.getParent()).removeView(vVar2.f38640c);
                            }
                            vVar2.f38638a.addView(vVar2.f38640c);
                        } else if (com.google.android.libraries.navigation.internal.aeq.d.c()) {
                            vVar2.f38640c.setVisibility(0);
                        }
                        if (vVar2.f38639b.getParent() != vVar2.f38638a) {
                            if (vVar2.f38639b.getParent() != null) {
                                ((ViewGroup) vVar2.f38639b.getParent()).removeView(vVar2.f38639b);
                            }
                            vVar2.f38638a.addView(vVar2.f38639b);
                        }
                        if (com.google.android.libraries.navigation.internal.aeq.d.c()) {
                            vVar2.f38639b.setVisibility(0);
                        }
                    }
                }
                if (navigationView.f5621j != null) {
                    com.google.android.libraries.navigation.internal.el.c cVarAl = navigationView.f5614c.al();
                    cVarAl.f23991h = z6;
                    cVarAl.b();
                }
                com.google.android.libraries.navigation.internal.rk.j jVar = navigationView.f5617f;
                if (jVar != null) {
                    jVar.f34086b.b().q(z6);
                }
                ak akVar = navigationView.f5619h;
                if (akVar != null && akVar.f6377c.h()) {
                    if (z6) {
                        com.google.android.libraries.navigation.internal.aaf.fh fhVar = akVar.f6378d;
                        if (!fhVar.j()) {
                            throw new ApiIllegalStateException("Custom location source is not allowed during follow mode. Please call setLocationSource(null) to unset it.");
                        }
                        fhVar.e(true);
                        com.google.android.libraries.navigation.internal.aef.db dbVar = akVar.f38261a;
                        if (dbVar != null) {
                            akVar.f6377c.f(dbVar, akVar.f38262b);
                            akVar.f38261a = null;
                            akVar.f38262b = null;
                        } else {
                            akVar.f6377c.e();
                        }
                    } else {
                        akVar.f6378d.e(false);
                        akVar.f6377c.a();
                    }
                }
                w wVar = navigationView.f5616e;
                if (wVar != null) {
                    wVar.a(z6);
                }
            }
            this.f38375a.d(new com.google.android.libraries.navigation.internal.ya.ax() { // from class: com.google.android.libraries.navigation.internal.wf.dj
                @Override // com.google.android.libraries.navigation.internal.ya.ax
                public final void a(Object obj) {
                    ((OnNavigationUiChangedListener) obj).onNavigationUiChanged(z6);
                }
            });
        }
    }
}
