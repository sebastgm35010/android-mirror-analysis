package com.google.android.libraries.navigation.internal.an;

import android.animation.TimeInterpolator;
import com.google.android.libraries.navigation.internal.mk.bq;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mp.ac;
import com.google.android.libraries.navigation.internal.mp.w;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.ya.am;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f20321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bq f20322b;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final cx f20323q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ap f20324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ap f20325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ap f20326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ap f20327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f20328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f20329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f20330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f20331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f20332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f20333l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TimeInterpolator f20334m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f20335n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f20336o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f20337p;

    static {
        c cVar = new c(new b());
        f20321a = cVar;
        f20322b = new bq();
        f20323q = new d(cVar);
    }

    public c(b bVar) {
        this.f20324c = bVar.f20310a;
        this.f20325d = bVar.f20311b;
        this.f20326e = bVar.f20312c;
        this.f20327f = bVar.f20313d;
        this.f20328g = 1.0f;
        this.f20329h = 1.0f;
        this.f20330i = 1.0f;
        this.f20331j = 1.0f;
        this.f20332k = 0.0f;
        this.f20333l = 0.0f;
        this.f20334m = bVar.f20318i;
        this.f20335n = bVar.f20319j;
        this.f20336o = bVar.f20320k;
        this.f20337p = false;
    }

    public static w a(dd ddVar) {
        return new ac(com.google.android.libraries.navigation.internal.ah.c.ANIMATION, ddVar, f20323q);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f20324c.equals(cVar.f20324c) && this.f20325d.equals(cVar.f20325d) && this.f20326e.equals(cVar.f20326e) && this.f20327f.equals(cVar.f20327f) && am.a(this.f20334m, cVar.f20334m) && this.f20335n == cVar.f20335n && this.f20336o == cVar.f20336o;
    }

    public final int hashCode() {
        ap apVar = this.f20324c;
        ap apVar2 = this.f20325d;
        ap apVar3 = this.f20326e;
        ap apVar4 = this.f20327f;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        return Arrays.hashCode(new Object[]{apVar, apVar2, apVar3, apVar4, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf2, fValueOf2, this.f20334m, Integer.valueOf(this.f20335n), Integer.valueOf(this.f20336o), Boolean.FALSE});
    }

    public c() {
        this(new b());
    }
}
