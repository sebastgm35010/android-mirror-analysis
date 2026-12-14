package com.google.android.libraries.geo.navcore.ui.header.views;

import android.graphics.Typeface;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.mu.x;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ap f5496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ap f5497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ap f5498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ap f5499d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final x f5502g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Typeface f5506k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ap f5508m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final float f5500e = 1.5f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f5501f = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f5503h = 0.6f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final float f5504i = 0.6f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final float f5505j = 0.75f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f5507l = 5;

    public m(ap apVar, ap apVar2, ap apVar3, ap apVar4, x xVar, Typeface typeface, ap apVar5) {
        this.f5496a = apVar;
        this.f5497b = apVar2;
        this.f5498c = apVar3;
        this.f5499d = apVar4;
        this.f5502g = xVar;
        this.f5506k = typeface;
        this.f5508m = apVar5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f5496a == mVar.f5496a && this.f5497b == mVar.f5497b && this.f5498c == mVar.f5498c && this.f5499d == mVar.f5499d && this.f5502g.equals(mVar.f5502g) && this.f5506k.equals(mVar.f5506k) && this.f5508m == mVar.f5508m) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        ap apVar = this.f5496a;
        ap apVar2 = this.f5497b;
        ap apVar3 = this.f5498c;
        ap apVar4 = this.f5499d;
        Float fValueOf = Float.valueOf(1.5f);
        Boolean bool = Boolean.TRUE;
        x xVar = this.f5502g;
        Float fValueOf2 = Float.valueOf(0.6f);
        return Arrays.hashCode(new Object[]{apVar, apVar2, apVar3, apVar4, fValueOf, bool, xVar, fValueOf2, fValueOf2, Float.valueOf(0.75f), this.f5506k, 5, this.f5508m});
    }
}
