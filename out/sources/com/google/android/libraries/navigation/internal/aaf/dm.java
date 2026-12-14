package com.google.android.libraries.navigation.internal.aaf;

import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class dm extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    int f6510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aak.ac f6511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.aak.af f6512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private dk f6513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final be f6514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.z f6515f;

    public dm(be beVar) {
        super(beVar.f6308a, null);
        this.f6510a = -1;
        this.f6514e = beVar;
        this.f6515f = com.google.android.libraries.navigation.internal.aad.z.f6127a;
    }

    public static boolean f(com.google.android.libraries.navigation.internal.aak.ac acVar, com.google.android.libraries.navigation.internal.aak.ac acVar2) {
        if (acVar == acVar2) {
            return true;
        }
        if (acVar == null || acVar2 == null) {
            return false;
        }
        return acVar.c().equals(acVar2.c());
    }

    public final void a() {
        post(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.dg
            @Override // java.lang.Runnable
            public final void run() {
                dm dmVar = this.f6503a;
                com.google.android.libraries.navigation.internal.aak.af afVar = dmVar.f6512c;
                if (afVar != null) {
                    com.google.android.libraries.navigation.internal.aak.ac acVarC = afVar.c();
                    int iB = acVarC != null ? afVar.b(acVarC) : -1;
                    com.google.android.libraries.navigation.internal.aad.p.f("INDOOR", 3);
                    dmVar.e(acVarC, iB);
                }
            }
        });
    }

    public final void b() {
        int i7 = this.f6510a;
        if (i7 != -1) {
            smoothScrollToPosition(i7);
        }
    }

    public final void c(int i7) {
        if (i7 == this.f6510a) {
            return;
        }
        this.f6510a = i7;
        this.f6513d.notifyDataSetChanged();
        if (i7 == -1 || this.f6512c == null) {
            return;
        }
        dl dlVar = (dl) getItemAtPosition(i7);
        if (dlVar == null) {
            com.google.android.libraries.navigation.internal.aad.p.f("INDOOR", 3);
            return;
        }
        com.google.android.libraries.navigation.internal.aak.ad adVar = dlVar.f6509a;
        if (adVar != null) {
            this.f6512c.a(adVar.a());
            return;
        }
        com.google.android.libraries.navigation.internal.aak.ac acVar = this.f6511b;
        if (acVar != null) {
            com.google.android.libraries.navigation.internal.aak.af afVar = this.f6512c;
            Object objC = acVar.c();
            com.google.android.libraries.navigation.internal.aad.s.b(true, "buildingId type: %s", objC.getClass().getName());
            afVar.f7256a.e((com.google.android.libraries.geo.mapcore.api.model.i) objC);
        }
    }

    public final void d(@Nullable com.google.android.libraries.navigation.internal.aak.af afVar) {
        if (afVar != null) {
            a();
        }
        this.f6512c = afVar;
    }

    public final void e(com.google.android.libraries.navigation.internal.aak.ac acVar, int i7) {
        this.f6515f.a();
        if (!f(acVar, this.f6511b)) {
            clearAnimation();
            this.f6511b = null;
            this.f6510a = -1;
            if (acVar != null) {
                if (acVar.b().size() >= (true != acVar.d() ? 2 : 1)) {
                    this.f6511b = acVar;
                    setVisibility(0);
                    Animation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setFillAfter(true);
                    alphaAnimation.setDuration(500L);
                    alphaAnimation.setAnimationListener(new di(this));
                    startAnimation(alphaAnimation);
                    dk dkVar = new dk(this, this.f6514e, this.f6511b);
                    this.f6513d = dkVar;
                    setAdapter((ListAdapter) dkVar);
                }
            }
            if (this.f6511b == null && getVisibility() == 0) {
                Animation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation2.setDuration(500L);
                alphaAnimation2.setAnimationListener(new dj(this));
                startAnimation(alphaAnimation2);
            }
        }
        if (this.f6511b != null) {
            if (i7 == -1 || i7 < 0) {
                i7 = -1;
            }
            c(i7);
            b();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected final void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        post(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.dh
            @Override // java.lang.Runnable
            public final void run() {
                this.f6504a.b();
            }
        });
    }
}
