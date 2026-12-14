package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class ln extends lo implements Serializable, com.google.android.libraries.navigation.internal.ya.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ln f40139a = new ln(cp.f39803a, cn.f39802a);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final cr f40140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final cr f40141c;

    public ln(cr crVar, cr crVar2) {
        com.google.android.libraries.navigation.internal.ya.ar.q(crVar);
        this.f40140b = crVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(crVar2);
        this.f40141c = crVar2;
        if (crVar.compareTo(crVar2) > 0 || crVar == cn.f39802a || crVar2 == cp.f39803a) {
            throw new IllegalArgumentException("Invalid range: ".concat(String.valueOf(j(crVar, crVar2))));
        }
    }

    static int b(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    public static ln c(Comparable comparable, Comparable comparable2) {
        return new ln(new cq(comparable), new cq(comparable2));
    }

    private static String j(cr crVar, cr crVar2) {
        StringBuilder sb = new StringBuilder(16);
        crVar.c(sb);
        sb.append("..");
        crVar2.d(sb);
        return sb.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    @Deprecated
    public final /* synthetic */ boolean a(Object obj) {
        Comparable comparable = (Comparable) obj;
        com.google.android.libraries.navigation.internal.ya.ar.q(comparable);
        return this.f40140b.e(comparable) && !this.f40141c.e(comparable);
    }

    public final ln d(ln lnVar) {
        int iCompareTo = this.f40140b.compareTo(lnVar.f40140b);
        int iCompareTo2 = this.f40141c.compareTo(lnVar.f40141c);
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return this;
        }
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return lnVar;
        }
        cr crVar = iCompareTo <= 0 ? this.f40140b : lnVar.f40140b;
        if (iCompareTo2 >= 0) {
            lnVar = this;
        }
        return new ln(crVar, lnVar.f40141c);
    }

    public final Comparable e() {
        return this.f40140b.b();
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    public final boolean equals(Object obj) {
        if (obj instanceof ln) {
            ln lnVar = (ln) obj;
            if (this.f40140b.equals(lnVar.f40140b) && this.f40141c.equals(lnVar.f40141c)) {
                return true;
            }
        }
        return false;
    }

    public final Comparable f() {
        return this.f40141c.b();
    }

    public final boolean g() {
        return this.f40141c != cn.f39802a;
    }

    public final boolean h(ln lnVar) {
        return this.f40140b.compareTo(lnVar.f40141c) <= 0 && lnVar.f40140b.compareTo(this.f40141c) <= 0;
    }

    public final int hashCode() {
        return (this.f40140b.hashCode() * 31) + this.f40141c.hashCode();
    }

    public final boolean i() {
        return this.f40140b.equals(this.f40141c);
    }

    Object readResolve() {
        ln lnVar = f40139a;
        return equals(lnVar) ? lnVar : this;
    }

    public final String toString() {
        return j(this.f40140b, this.f40141c);
    }
}
