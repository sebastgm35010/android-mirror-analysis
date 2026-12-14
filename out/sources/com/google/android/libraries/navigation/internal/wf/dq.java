package com.google.android.libraries.navigation.internal.wf;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.google.android.libraries.navigation.NavigationView;
import com.google.android.libraries.navigation.Navigator;
import com.google.android.libraries.navigation.SpeedAlertOptions;
import com.google.android.libraries.navigation.SpeedAlertSeverity;
import com.google.android.libraries.navigation.SpeedometerUiOptions;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class dq implements dm {
    private boolean A;
    private boolean B;
    private boolean C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private NavigationView.OnRecenterButtonClickedListener I;
    private SpeedAlertOptions J;

    @NonNull
    private com.google.android.libraries.navigation.internal.uj.b K;

    @NonNull
    private SpeedometerUiOptions L;

    @NonNull
    private com.google.android.libraries.navigation.internal.wk.d M;
    private final gt N;
    private com.google.android.libraries.navigation.internal.wl.a O;
    private final com.google.android.libraries.navigation.internal.nh.t P;
    private final com.google.android.libraries.navigation.internal.nh.t Q;
    private final Runnable R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.mk.at f38384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.tf.h f38385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.us.c f38386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ue.d f38387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Navigator f38388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ai f38389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.nh.m f38390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ui.l f38391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ui.d f38392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ui.g f38393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ui.k f38394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.so.e f38395l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.em.b f38396m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.p003if.h f38397n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f38398o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f38399p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f38400q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f38401r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f38402s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f38403u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f38404v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f38405w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f38406x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f38407y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f38408z;

    public dq() {
        this(false);
    }

    public static /* synthetic */ void C(dq dqVar, com.google.android.libraries.navigation.internal.nh.m mVar) {
        com.google.android.libraries.navigation.internal.yc.er erVarO;
        com.google.android.libraries.navigation.internal.mk.ck ckVar;
        View rootView;
        Boolean bool = (Boolean) mVar.c();
        com.google.android.libraries.navigation.internal.ya.ar.q(bool);
        dqVar.A = bool.booleanValue();
        Iterator it = com.google.android.libraries.navigation.internal.mk.cy.f28840a.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.mk.cv cvVarN = ((com.google.android.libraries.navigation.internal.mk.ax) it.next()).n();
            HashSet hashSet = new HashSet();
            com.google.android.libraries.navigation.internal.mq.l lVar = cvVarN.f28839a;
            synchronized (lVar.f29006b) {
                erVarO = com.google.android.libraries.navigation.internal.yc.er.o(lVar.f29006b.values());
            }
            int size = erVarO.size();
            for (int i7 = 0; i7 < size; i7++) {
                List<WeakReference> list = (List) erVarO.get(i7);
                if (list != null) {
                    for (WeakReference weakReference : list) {
                        if (weakReference != null && (ckVar = (com.google.android.libraries.navigation.internal.mk.ck) weakReference.get()) != null && (rootView = ckVar.f28817c.getRootView()) != null) {
                            hashSet.add(rootView);
                        }
                    }
                }
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                com.google.android.libraries.navigation.internal.mk.cy.d((View) it2.next());
            }
        }
        dqVar.ae();
    }

    private final void ab() {
        if (this.f38398o) {
            this.f38387d.j(this.f38407y);
            this.f38384a.a(this);
        }
    }

    private final void ac() {
        if (this.f38398o) {
            this.f38387d.k(this.f38408z);
            this.f38384a.a(this);
        }
    }

    private final void ad() {
        if (this.f38398o) {
            com.google.android.libraries.navigation.internal.ue.d dVar = this.f38387d;
            SpeedometerUiOptions speedometerUiOptions = this.L;
            SpeedAlertSeverity speedAlertSeverity = SpeedAlertSeverity.MINOR;
            dVar.f(speedometerUiOptions.getBackgroundColorDayMode(speedAlertSeverity));
            this.f38387d.g(this.L.getBackgroundColorNightMode(speedAlertSeverity));
            this.f38387d.h(this.L.getTextColorDayMode(speedAlertSeverity));
            this.f38387d.i(this.L.getTextColorNightMode(speedAlertSeverity));
            com.google.android.libraries.navigation.internal.ue.d dVar2 = this.f38387d;
            SpeedometerUiOptions speedometerUiOptions2 = this.L;
            SpeedAlertSeverity speedAlertSeverity2 = SpeedAlertSeverity.MAJOR;
            dVar2.b(speedometerUiOptions2.getBackgroundColorDayMode(speedAlertSeverity2));
            this.f38387d.c(this.L.getBackgroundColorNightMode(speedAlertSeverity2));
            this.f38387d.d(this.L.getTextColorDayMode(speedAlertSeverity2));
            this.f38387d.e(this.L.getTextColorNightMode(speedAlertSeverity2));
        }
    }

    private final void ae() {
        Typeface typefaceCreateFromFile;
        Typeface typefaceCreateFromFile2;
        Typeface typefaceCreateFromFile3;
        if (this.f38398o) {
            com.google.android.libraries.navigation.internal.wk.b bVar = new com.google.android.libraries.navigation.internal.wk.b();
            Integer num = this.K.f37523a;
            if (num != null) {
                bVar.a(com.google.android.libraries.navigation.internal.wk.a.PRIMARY, com.google.android.libraries.navigation.internal.wk.c.DAY, num.intValue());
            }
            Integer num2 = this.K.f37524b;
            if (num2 != null) {
                bVar.a(com.google.android.libraries.navigation.internal.wk.a.SECONDARY, com.google.android.libraries.navigation.internal.wk.c.DAY, num2.intValue());
            }
            Integer num3 = this.K.f37525c;
            if (num3 != null) {
                bVar.a(com.google.android.libraries.navigation.internal.wk.a.PRIMARY, com.google.android.libraries.navigation.internal.wk.c.NIGHT, num3.intValue());
            }
            Integer num4 = this.K.f37526d;
            if (num4 != null) {
                bVar.a(com.google.android.libraries.navigation.internal.wk.a.SECONDARY, com.google.android.libraries.navigation.internal.wk.c.NIGHT, num4.intValue());
            }
            this.M = new com.google.android.libraries.navigation.internal.wk.d(bVar);
            com.google.android.libraries.navigation.internal.ui.d dVar = this.f38392i;
            com.google.android.libraries.navigation.internal.uj.b bVar2 = this.K;
            com.google.android.libraries.navigation.internal.ui.b bVar3 = new com.google.android.libraries.navigation.internal.ui.b();
            bVar3.c();
            Integer num5 = bVar2.f37523a;
            if (num5 != null) {
                bVar3.a(true, false, false, num5.intValue());
                bVar3.a(true, true, false, num5.intValue());
            }
            Integer num6 = bVar2.f37524b;
            if (num6 != null) {
                bVar3.a(false, false, false, num6.intValue());
                bVar3.a(false, true, false, num6.intValue());
            }
            Integer num7 = bVar2.f37525c;
            if (num7 != null) {
                bVar3.a(true, false, true, num7.intValue());
                bVar3.a(true, true, true, num7.intValue());
            }
            Integer num8 = bVar2.f37526d;
            if (num8 != null) {
                bVar3.a(false, false, true, num8.intValue());
                bVar3.a(false, true, true, num8.intValue());
            }
            dVar.f37482a = new com.google.android.libraries.navigation.internal.ui.c(bVar3);
            com.google.android.libraries.navigation.internal.ui.g gVar = this.f38393j;
            com.google.android.libraries.navigation.internal.uj.b bVar4 = this.K;
            com.google.android.libraries.navigation.internal.ui.e eVar = new com.google.android.libraries.navigation.internal.ui.e();
            eVar.a();
            Integer num9 = bVar4.f37527e;
            if (num9 != null) {
                eVar.f37483a = new com.google.android.libraries.navigation.internal.mu.ae(num9.intValue());
            }
            Integer num10 = bVar4.f37528f;
            if (num10 != null) {
                eVar.f37484b = new com.google.android.libraries.navigation.internal.mu.ae(num10.intValue());
            }
            gVar.f37488a = new com.google.android.libraries.navigation.internal.ui.f(eVar);
            com.google.android.libraries.navigation.internal.ui.k kVar = this.f38394k;
            com.google.android.libraries.navigation.internal.uj.b bVar5 = this.K;
            com.google.android.libraries.navigation.internal.ui.i iVar = new com.google.android.libraries.navigation.internal.ui.i();
            String str = bVar5.f37529g;
            if (str != null) {
                try {
                    typefaceCreateFromFile = Typeface.createFromFile(str);
                } catch (Exception unused) {
                    typefaceCreateFromFile = null;
                }
            } else {
                typefaceCreateFromFile = null;
            }
            iVar.f37494a = typefaceCreateFromFile != null ? new com.google.android.libraries.navigation.internal.mu.bg(typefaceCreateFromFile) : null;
            Integer num11 = bVar5.f37530h;
            iVar.f37495b = num11 != null ? new com.google.android.libraries.navigation.internal.mu.ae(num11.intValue()) : null;
            Float f7 = bVar5.f37531i;
            iVar.f37496c = f7 != null ? com.google.android.libraries.navigation.internal.mu.a.h(f7.floatValue()) : null;
            Float f8 = bVar5.f37532j;
            iVar.f37497d = f8 != null ? com.google.android.libraries.navigation.internal.mu.a.h(f8.floatValue()) : null;
            String str2 = bVar5.f37533k;
            if (str2 != null) {
                try {
                    typefaceCreateFromFile2 = Typeface.createFromFile(str2);
                } catch (Exception unused2) {
                    typefaceCreateFromFile2 = null;
                }
            } else {
                typefaceCreateFromFile2 = null;
            }
            iVar.f37498e = typefaceCreateFromFile2 != null ? new com.google.android.libraries.navigation.internal.mu.bg(typefaceCreateFromFile2) : null;
            Integer num12 = bVar5.f37534l;
            iVar.f37499f = num12 != null ? new com.google.android.libraries.navigation.internal.mu.ae(num12.intValue()) : null;
            Float f9 = bVar5.f37535m;
            iVar.f37500g = f9 != null ? com.google.android.libraries.navigation.internal.mu.a.h(f9.floatValue()) : null;
            String str3 = bVar5.f37536n;
            if (str3 != null) {
                try {
                    typefaceCreateFromFile3 = Typeface.createFromFile(str3);
                } catch (Exception unused3) {
                    typefaceCreateFromFile3 = null;
                }
            } else {
                typefaceCreateFromFile3 = null;
            }
            iVar.f37501h = typefaceCreateFromFile3 != null ? new com.google.android.libraries.navigation.internal.mu.bg(typefaceCreateFromFile3) : null;
            Integer num13 = bVar5.f37537o;
            iVar.f37502i = num13 != null ? new com.google.android.libraries.navigation.internal.mu.ae(num13.intValue()) : null;
            Float f10 = bVar5.f37538p;
            iVar.f37503j = f10 != null ? com.google.android.libraries.navigation.internal.mu.a.h(f10.floatValue()) : null;
            Integer num14 = bVar5.f37539q;
            iVar.f37504k = num14 != null ? new com.google.android.libraries.navigation.internal.mu.ae(num14.intValue()) : null;
            Float f11 = bVar5.f37540r;
            iVar.f37505l = f11 != null ? com.google.android.libraries.navigation.internal.mu.a.h(f11.floatValue()) : null;
            kVar.f37518a = new com.google.android.libraries.navigation.internal.ui.j(iVar);
            com.google.android.libraries.navigation.internal.ui.l lVar = this.f38391h;
            com.google.android.libraries.navigation.internal.uj.b bVar6 = this.K;
            Resources resources = lVar.f37520b.getResources();
            int i7 = com.google.android.libraries.navigation.internal.f.b.H;
            int color = resources.getColor(i7);
            Integer num15 = bVar6.f37541s;
            if (num15 != null) {
                color = num15.intValue();
            }
            int i8 = color;
            int color2 = resources.getColor(com.google.android.libraries.navigation.internal.f.b.f24211m);
            Integer num16 = bVar6.f37524b;
            if (num16 != null) {
                color2 = ColorUtils.compositeColors(com.google.android.libraries.navigation.internal.ui.l.f37519a.intValue(), num16.intValue());
            }
            int i9 = color2;
            int color3 = resources.getColor(com.google.android.libraries.navigation.internal.f.b.f24224z);
            Integer num17 = bVar6.f37526d;
            lVar.f37521c = com.google.android.libraries.navigation.internal.ts.a.b(lVar.f37520b, i8, i9, resources.getColor(i7), i8, num17 != null ? ColorUtils.compositeColors(com.google.android.libraries.navigation.internal.ui.l.f37519a.intValue(), num17.intValue()) : color3, resources.getColor(i7));
            if (o().booleanValue()) {
                this.f38386c.p();
                com.google.android.libraries.navigation.internal.mk.cy.a(this);
            }
            Integer num18 = this.A ? this.K.f37525c : this.K.f37523a;
            if (num18 != null) {
                this.f38395l.f35965b = num18.intValue();
            } else {
                com.google.android.libraries.navigation.internal.so.e eVar2 = this.f38395l;
                eVar2.f35965b = eVar2.f35964a;
            }
        }
    }

    public Boolean A() {
        boolean z6 = false;
        if (this.f38399p && ((com.google.android.libraries.navigation.internal.aef.dr) this.f38397n.b()).f16710h) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    public Boolean B() {
        return Boolean.valueOf(this.f38400q);
    }

    public void D(Boolean bool) {
        this.B = bool.booleanValue();
        f().n(bool.booleanValue());
        com.google.android.libraries.navigation.internal.mk.cy.a(this);
    }

    public void E(Bundle bundle) {
        this.B = bundle.getBoolean("NavigationUiViewModelImpl.hasCustomSecondaryHeader", this.B);
        this.f38401r = bundle.getBoolean("NavigationUiViewModelImpl.headerEnabled", this.f38401r);
        this.f38402s = bundle.getBoolean("NavigationUiViewModelImpl.etaCardEnabled", this.f38402s);
        this.f38403u = bundle.getBoolean("NavigationUiViewModelImpl.compassEnabled", this.f38403u);
        this.f38404v = bundle.getBoolean("NavigationUiViewModelImpl.recenterButtonEnabled", this.f38404v);
        this.f38405w = bundle.getBoolean("NavigationUiViewModelImpl.trafficPromptsEnabled", this.f38405w);
        this.f38406x = bundle.getBoolean("NavigationUiViewModelImpl.tripProgressBarEnabled", this.f38406x);
        this.E = bundle.getInt("NavigationUiViewModelImpl.paddingStart", this.E);
        this.G = bundle.getInt("NavigationUiViewModelImpl.paddingTop", this.G);
        this.F = bundle.getInt("NavigationUiViewModelImpl.paddingEnd", this.F);
        this.H = bundle.getInt("NavigationUiViewModelImpl.paddingBottom", this.H);
        this.f38407y = bundle.getBoolean("NavigationUiViewModelImpl.speedLimitIcon");
        this.f38408z = bundle.getBoolean("NavigationUiViewModelImpl.speedometer");
        SpeedometerUiOptions speedometerUiOptions = (SpeedometerUiOptions) bundle.getParcelable("NavigationUiViewModelImpl.speedometerUiOptions");
        this.L = speedometerUiOptions;
        if (speedometerUiOptions == null) {
            this.L = new SpeedometerUiOptions.Builder().build();
        }
        this.J = (SpeedAlertOptions) bundle.getParcelable("NavigationUiViewModelImpl.speedAlertOptions");
        com.google.android.libraries.navigation.internal.uj.b bVar = (com.google.android.libraries.navigation.internal.uj.b) bundle.getParcelable("NavigationUiViewModelImpl.stylingOptions");
        this.K = bVar;
        if (bVar == null) {
            this.K = new com.google.android.libraries.navigation.internal.uj.b();
        }
        ae();
        this.C = bundle.getBoolean("NavigationUiViewModelImpl.androidAutoStylingEnabled", this.C);
        this.N.c(bundle);
    }

    public void F() {
        if (this.f38398o) {
            this.f38390g.h(this.P);
            this.f38396m.a().h(this.Q);
            this.f38385b.f36500a.q(this.R);
        }
    }

    public void G(com.google.android.libraries.navigation.internal.nh.m<Boolean> mVar) {
        com.google.android.libraries.navigation.internal.mk.cy.a(this);
    }

    public void H(Navigator navigator, com.google.android.libraries.navigation.internal.mk.at atVar, ai aiVar, com.google.android.libraries.navigation.internal.nh.m<Boolean> mVar, com.google.android.libraries.navigation.internal.ui.l lVar, com.google.android.libraries.navigation.internal.ui.d dVar, com.google.android.libraries.navigation.internal.ui.g gVar, com.google.android.libraries.navigation.internal.ui.k kVar, com.google.android.libraries.navigation.internal.so.e eVar, com.google.android.libraries.navigation.internal.em.b bVar, Executor executor, com.google.android.libraries.navigation.internal.tf.h hVar, com.google.android.libraries.navigation.internal.ub.q qVar, com.google.android.libraries.navigation.internal.p003if.h<com.google.android.libraries.navigation.internal.aef.dr> hVar2) {
        this.f38388e = navigator;
        this.f38384a = atVar;
        this.f38390g = mVar;
        this.f38389f = aiVar;
        this.f38391h = lVar;
        this.f38392i = dVar;
        this.f38393j = gVar;
        this.f38394k = kVar;
        this.f38395l = eVar;
        this.f38396m = bVar;
        this.f38385b = hVar;
        this.f38386c = hVar.f36500a;
        this.f38387d = qVar.f37342x;
        this.N.d(atVar);
        this.f38397n = hVar2;
        this.f38398o = true;
        this.f38390g.g(this.P, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
        this.f38396m.a().e(this.Q, executor);
        this.f38385b.f36500a.m(this.R);
        ae();
        if (this.f38398o) {
            this.f38388e.setSpeedAlertOptions(this.J);
        }
        ad();
        ab();
        ac();
    }

    public void I(Bundle bundle) {
        bundle.putBoolean("NavigationUiViewModelImpl.headerEnabled", this.f38401r);
        bundle.putBoolean("NavigationUiViewModelImpl.etaCardEnabled", this.f38402s);
        bundle.putBoolean("NavigationUiViewModelImpl.compassEnabled", this.f38403u);
        bundle.putBoolean("NavigationUiViewModelImpl.recenterButtonEnabled", this.f38404v);
        bundle.putBoolean("NavigationUiViewModelImpl.trafficPromptsEnabled", this.f38405w);
        bundle.putBoolean("NavigationUiViewModelImpl.tripProgressBarEnabled", this.f38406x);
        bundle.putInt("NavigationUiViewModelImpl.paddingStart", this.E);
        bundle.putInt("NavigationUiViewModelImpl.paddingTop", this.G);
        bundle.putInt("NavigationUiViewModelImpl.paddingEnd", this.F);
        bundle.putInt("NavigationUiViewModelImpl.paddingBottom", this.H);
        bundle.putParcelable("NavigationUiViewModelImpl.stylingOptions", this.K);
        bundle.putBoolean("NavigationUiViewModelImpl.hasCustomSecondaryHeader", this.B);
        bundle.putBoolean("NavigationUiViewModelImpl.speedLimitIcon", this.f38407y);
        bundle.putBoolean("NavigationUiViewModelImpl.speedometer", this.f38408z);
        bundle.putParcelable("NavigationUiViewModelImpl.speedometerUiOptions", this.L);
        bundle.putParcelable("NavigationUiViewModelImpl.speedAlertOptions", this.J);
        this.N.e(bundle);
        bundle.putBoolean("NavigationUiViewModelImpl.androidAutoStylingEnabled", this.C);
    }

    public void J(boolean z6) {
        this.f38403u = z6;
        com.google.android.libraries.navigation.internal.mk.cy.a(this);
    }

    public void K(int i7) {
        this.D = i7;
        com.google.android.libraries.navigation.internal.mk.cy.a(this);
    }

    public void L(boolean z6) {
        this.f38402s = z6;
        com.google.android.libraries.navigation.internal.mk.cy.a(this);
    }

    public void M(boolean z6) {
        this.f38401r = z6;
        com.google.android.libraries.navigation.internal.mk.cy.a(this);
    }

    public void N(NavigationView.OnRecenterButtonClickedListener onRecenterButtonClickedListener) {
        this.I = onRecenterButtonClickedListener;
    }

    public void O(int i7, int i8, int i9, int i10) {
        this.E = i7;
        this.F = i9;
        this.G = i8;
        this.H = i10;
        com.google.android.libraries.navigation.internal.mk.cy.a(this);
        ai aiVar = this.f38389f;
        if (aiVar == null || !aiVar.c()) {
            return;
        }
        this.f38389f.b(true);
    }

    public void P(boolean z6) {
        this.f38404v = z6;
        com.google.android.libraries.navigation.internal.mk.cy.a(this);
    }

    public void Q(com.google.android.libraries.navigation.internal.wl.a aVar) {
        this.O = aVar;
    }

    public void R(boolean z6) {
        this.f38407y = z6;
        ab();
    }

    public void S(boolean z6) {
        this.f38408z = z6;
        ac();
        if (!z6 || this.f38407y) {
            return;
        }
        R(true);
    }

    public void T(SpeedometerUiOptions speedometerUiOptions) {
        if (speedometerUiOptions == null) {
            this.L = new SpeedometerUiOptions.Builder().build();
        } else {
            this.L = speedometerUiOptions;
        }
        ad();
    }

    public void U(com.google.android.libraries.navigation.internal.uj.b bVar) {
        this.K = new com.google.android.libraries.navigation.internal.uj.b(bVar);
        ae();
    }

    public void V(boolean z6) {
        this.f38400q = z6;
        com.google.android.libraries.navigation.internal.mk.cy.a(this);
    }

    public void W(boolean z6) {
        this.f38405w = z6;
    }

    public void X(boolean z6) {
        this.f38406x = z6;
        if (this.f38398o) {
            this.f38384a.a(this);
        }
    }

    public void Y() {
        this.f38399p = true;
    }

    public void Z() {
        this.f38399p = false;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public int a() {
        return this.D;
    }

    public boolean aa() {
        return this.f38405w;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public com.google.android.libraries.navigation.internal.mk.cs.a b() {
        ah ahVar = this.f38389f.f38258a;
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        ahVar.k(false);
        NavigationView.OnRecenterButtonClickedListener onRecenterButtonClickedListener = this.I;
        if (onRecenterButtonClickedListener == null) {
            return null;
        }
        onRecenterButtonClickedListener.onRecenterButtonClick();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public com.google.android.libraries.navigation.internal.tr.a.InterfaceC0117a c() {
        com.google.android.libraries.navigation.internal.ui.d dVar = this.f38392i;
        if (dVar != null) {
            return dVar.f37482a;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public com.google.android.libraries.navigation.internal.tr.a.b d() {
        com.google.android.libraries.navigation.internal.ui.g gVar = this.f38393j;
        if (gVar != null) {
            return gVar.f37488a;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public com.google.android.libraries.navigation.internal.tr.a.d e() {
        com.google.android.libraries.navigation.internal.ui.k kVar = this.f38394k;
        if (kVar != null) {
            return kVar.f37518a;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public com.google.android.libraries.navigation.internal.tr.b f() {
        com.google.android.libraries.navigation.internal.us.c cVar = this.f38386c;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public com.google.android.libraries.navigation.internal.ue.d g() {
        return this.f38387d;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public com.google.android.libraries.navigation.internal.ur.b h() {
        return this.f38386c;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public gt i() {
        return this.N;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public com.google.android.libraries.navigation.internal.wk.d j() {
        return this.M;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public com.google.android.libraries.navigation.internal.wl.a k() {
        return this.O;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Boolean l() {
        return Boolean.valueOf(this.B);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Boolean m() {
        boolean z6 = false;
        if (this.f38403u) {
            if (o().booleanValue()) {
                com.google.android.libraries.navigation.internal.tr.a aVarC = f() != null ? f().c() : null;
                if (aVarC == null || (!aVarC.t().booleanValue() && (aVarC.k() == null || !aVarC.k().t().booleanValue()))) {
                    z6 = true;
                }
            } else {
                z6 = true;
            }
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Boolean n() {
        boolean z6 = false;
        if (this.f38399p && this.f38402s) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Boolean o() {
        boolean z6 = false;
        if (this.f38399p && this.f38401r && !this.f38400q) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Boolean p(com.google.android.libraries.navigation.internal.aef.dr.a aVar, boolean z6) {
        if (this.C) {
            return Boolean.FALSE;
        }
        if (!A().booleanValue()) {
            return Boolean.FALSE;
        }
        if (z6) {
            return Boolean.valueOf(aVar == com.google.android.libraries.navigation.internal.aef.dr.a.LOWER_RIGHT && !((com.google.android.libraries.navigation.internal.aef.dr) this.f38397n.b()).f16711i);
        }
        com.google.android.libraries.navigation.internal.aef.dr.a aVarB = com.google.android.libraries.navigation.internal.aef.dr.a.b(((com.google.android.libraries.navigation.internal.aef.dr) this.f38397n.b()).f16709g);
        if (aVarB == null) {
            aVarB = com.google.android.libraries.navigation.internal.aef.dr.a.LOWER_RIGHT;
        }
        return Boolean.valueOf(aVar == aVarB);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Boolean q() {
        ai aiVar;
        com.google.android.libraries.navigation.internal.sn.s sVar;
        boolean z6 = false;
        if (this.f38404v && (aiVar = this.f38389f) != null) {
            boolean z7 = this.f38405w;
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            ah ahVar = aiVar.f38258a;
            if (ahVar.f36563v) {
                if (ahVar.q()) {
                    if (ahVar.f36543b == null) {
                        com.google.android.libraries.navigation.internal.tp.a aVar = ahVar.f36561t;
                        if (aVar != null) {
                            com.google.android.libraries.navigation.internal.to.t tVar = ahVar.f36551j;
                            com.google.android.libraries.navigation.internal.ya.ar.q(tVar);
                            com.google.android.libraries.navigation.internal.tl.d dVar = ((com.google.android.libraries.navigation.internal.to.aa) tVar).f36665k;
                            if (z7) {
                                com.google.android.libraries.navigation.internal.sn.s sVar2 = aVar.f23975b;
                                if (sVar2 != null) {
                                    com.google.android.libraries.navigation.internal.ya.ar.q(sVar2);
                                    if (sVar2.i() != com.google.android.libraries.navigation.internal.sn.r.ENROUTE_SEARCH_RESULT_LIST) {
                                        sVar = aVar.f23975b;
                                        if (sVar != null) {
                                            com.google.android.libraries.navigation.internal.ya.ar.q(sVar);
                                            if (sVar.d()) {
                                                if (!com.google.android.libraries.navigation.internal.tw.c.a(aVar, dVar, false)) {
                                                    z6 = true;
                                                }
                                            }
                                        } else if (!com.google.android.libraries.navigation.internal.tw.c.a(aVar, dVar, false)) {
                                            z6 = true;
                                        }
                                    } else if (!com.google.android.libraries.navigation.internal.tw.c.a(aVar, dVar, false)) {
                                        z6 = true;
                                    }
                                } else {
                                    sVar = aVar.f23975b;
                                    if (sVar != null) {
                                        com.google.android.libraries.navigation.internal.ya.ar.q(sVar);
                                        if (sVar.d()) {
                                            if (!com.google.android.libraries.navigation.internal.tw.c.a(aVar, dVar, false)) {
                                                z6 = true;
                                            }
                                        }
                                    } else if (!com.google.android.libraries.navigation.internal.tw.c.a(aVar, dVar, false)) {
                                        z6 = true;
                                    }
                                }
                            } else if (!com.google.android.libraries.navigation.internal.tw.c.a(aVar, dVar, false)) {
                                z6 = true;
                            }
                        }
                    } else if (ahVar.f36561t.f23976c.f36630a != com.google.android.libraries.navigation.internal.ti.g.FOLLOWING) {
                        z6 = true;
                    }
                } else if (!ahVar.f36557p) {
                    z6 = true;
                }
            }
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Boolean r() {
        boolean z6 = false;
        if ((this.f38407y || this.f38408z) && !q().booleanValue()) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Boolean s() {
        com.google.android.libraries.navigation.internal.us.c cVar = this.f38386c;
        boolean z6 = false;
        if (cVar != null && cVar.k().booleanValue()) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Boolean t() {
        boolean z6 = false;
        if (this.f38399p && this.f38406x && !this.N.b().booleanValue()) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Boolean u() {
        return Boolean.valueOf(this.A);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Integer v() {
        return Integer.valueOf(this.f38402s ? 0 : this.H);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Integer w() {
        return Integer.valueOf(this.F);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Integer x() {
        return Integer.valueOf(this.E);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public Integer y() {
        return Integer.valueOf(this.f38401r ? 0 : this.G);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.dm
    public boolean z() {
        return this.C;
    }

    public dq(boolean z6) {
        this.f38398o = false;
        this.f38401r = true;
        this.f38402s = true;
        this.f38403u = true;
        this.f38404v = true;
        this.f38405w = true;
        this.f38406x = false;
        this.f38407y = false;
        this.f38408z = false;
        this.C = false;
        this.D = 0;
        this.K = new com.google.android.libraries.navigation.internal.uj.b();
        this.L = new SpeedometerUiOptions.Builder().build();
        this.M = new com.google.android.libraries.navigation.internal.wk.d(new com.google.android.libraries.navigation.internal.wk.b());
        this.P = new com.google.android.libraries.navigation.internal.nh.t() { // from class: com.google.android.libraries.navigation.internal.wf.dn
            @Override // com.google.android.libraries.navigation.internal.nh.t
            public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
                this.f38381a.G(mVar);
            }
        };
        this.Q = new com.google.android.libraries.navigation.internal.nh.t() { // from class: com.google.android.libraries.navigation.internal.wf.do
            @Override // com.google.android.libraries.navigation.internal.nh.t
            public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
                dq.C(this.f38382a, mVar);
            }
        };
        this.R = new Runnable() { // from class: com.google.android.libraries.navigation.internal.wf.dp
            @Override // java.lang.Runnable
            public final void run() {
                dq dqVar = this.f38383a;
                dqVar.f38384a.a(dqVar);
                dqVar.f38385b.f36501b.r();
            }
        };
        this.N = new gu();
        this.C = z6;
    }
}
