package com.google.android.libraries.navigation.internal.ak;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.google.android.libraries.navigation.internal.io.n;
import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.mz.i;
import com.google.android.libraries.navigation.internal.xt.ak;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class e implements com.google.android.libraries.navigation.internal.al.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.al.a.InterfaceC0110a f20280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueAnimator f20282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final bl f20284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Executor f20285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.io.e f20286g;

    public e(com.google.android.libraries.navigation.internal.al.a.InterfaceC0110a interfaceC0110a, bl blVar, Executor executor) {
        this.f20280a = interfaceC0110a;
        this.f20284e = blVar;
        this.f20285f = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.al.a
    public Integer a() {
        return 1000;
    }

    @Override // com.google.android.libraries.navigation.internal.al.a
    public Integer b() {
        return Integer.valueOf(this.f20281b);
    }

    @Override // com.google.android.libraries.navigation.internal.al.a
    public void c() {
        i.b();
        ValueAnimator valueAnimator = this.f20282c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        com.google.android.libraries.navigation.internal.io.e eVar = this.f20286g;
        if (eVar != null) {
            eVar.a();
        }
    }

    public void d() {
        c();
        this.f20281b = 0;
        this.f20283d = false;
    }

    public void e() {
        d();
        cy.a(this);
    }

    public void f(long j7) {
        g(j7, null);
    }

    public void g(long j7, Float f7) {
        i.b();
        c();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1000);
        this.f20282c = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(j7);
        this.f20282c.setInterpolator(new LinearInterpolator());
        this.f20282c.addUpdateListener(new c(this));
        this.f20282c.addListener(ak.a(new d(this)));
        this.f20282c.start();
        com.google.android.libraries.navigation.internal.io.e eVar = new com.google.android.libraries.navigation.internal.io.e(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ak.b
            @Override // java.lang.Runnable
            public final void run() {
                e eVar2 = this.f20277a;
                eVar2.f20283d = true;
                eVar2.f20280a.a();
                cy.a(eVar2);
            }
        });
        this.f20286g = eVar;
        this.f20283d = false;
        n.a(this.f20284e.e(eVar, j7, TimeUnit.MILLISECONDS), this.f20285f);
    }

    public boolean h() {
        return this.f20283d;
    }

    public boolean i() {
        ValueAnimator valueAnimator = this.f20282c;
        return valueAnimator != null && valueAnimator.isStarted();
    }
}
