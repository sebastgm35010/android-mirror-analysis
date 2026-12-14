package com.google.android.libraries.navigation.internal.ak;

import android.content.Context;
import androidx.core.view.GravityCompat;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.mu.j;
import com.google.android.libraries.navigation.internal.mu.x;
import com.google.android.libraries.navigation.internal.r.ab;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements com.google.android.libraries.navigation.internal.am.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mk.c f20256b = ab.a(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mk.c f20257c = ab.a(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.am.b.a f20258a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ah f20259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ah f20260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f20261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ju.ab f20262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20263h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f20264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f20265j;

    /* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.ak.a$a, reason: collision with other inner class name */
    public enum EnumC0109a {
        FIXED,
        SLIDER_TOP,
        SLIDER_DYNAMIC
    }

    public enum b {
        FULL,
        MEDIUM,
        MOD_FULL,
        MINI,
        MOD_MINI,
        SUPER_MINI
    }

    public a(Context context, EnumC0109a enumC0109a, com.google.android.libraries.navigation.internal.am.b.a aVar, ah ahVar, String str, com.google.android.libraries.navigation.internal.ju.ab abVar, boolean z6, int i7, b bVar) {
        this.f20258a = aVar;
        this.f20259d = ahVar;
        this.f20261f = str;
        this.f20262g = abVar;
        this.f20264i = i7;
        this.f20265j = bVar;
        w();
    }

    private final void w() {
        x xVar = this.f20258a.f20306r;
        this.f20260e = xVar != null ? j.j(this.f20259d, xVar) : this.f20259d;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public /* synthetic */ float a() {
        return 1.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public float b() {
        return 0.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public int c() {
        return GravityCompat.END;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public int d() {
        return this.f20264i;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public com.google.android.libraries.navigation.internal.ju.ab e() {
        return this.f20262g;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public com.google.android.libraries.navigation.internal.mk.c f() {
        return u() ? f20256b : f20257c;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public cs.a g() {
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public ah h() {
        return this.f20258a.f20305q;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public ah i() {
        return this.f20260e;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public ah j() {
        int iOrdinal = this.f20265j.ordinal();
        return (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) ? j.g(com.google.android.libraries.navigation.internal.f.d.f24242l) : j.g(com.google.android.libraries.navigation.internal.f.d.f24241k);
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public ap k() {
        int i7;
        int iOrdinal = this.f20265j.ordinal();
        if (iOrdinal == 1) {
            i7 = 56;
        } else if (iOrdinal == 3) {
            i7 = 48;
        } else if (iOrdinal != 4) {
            i7 = iOrdinal != 5 ? 64 : 40;
        } else {
            i7 = 46;
        }
        return com.google.android.libraries.navigation.internal.mu.a.g(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public ap l() {
        return k();
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public String m() {
        return this.f20261f;
    }

    public void n(boolean z6) {
        if (z6 != this.f20263h) {
            this.f20263h = z6;
            cy.a(this);
        }
    }

    public void o(com.google.android.libraries.navigation.internal.am.b.a aVar) {
        if (aVar != this.f20258a) {
            this.f20258a = aVar;
            w();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public boolean p() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public boolean q() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public boolean r() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public boolean s() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public boolean t() {
        return false;
    }

    public boolean u() {
        return this.f20263h;
    }
}
