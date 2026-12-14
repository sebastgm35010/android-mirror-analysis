package com.google.android.libraries.navigation.internal.kq;

import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes4.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final cy f27698a;

    public ad() {
        this.f27698a = null;
    }

    public static ad a(cy cyVar) {
        return (cyVar == null || cyVar == com.google.android.libraries.navigation.internal.adh.ao.f15065a) ? al.f27706b : new ad(cyVar);
    }

    public final boolean equals(Object obj) {
        cy cyVar;
        if (this == obj) {
            return true;
        }
        return (obj instanceof ad) && (cyVar = this.f27698a) != null && cyVar.equals(((ad) obj).f27698a);
    }

    public final int hashCode() {
        ba.f(!al.f27707c.equals(this));
        if (al.f27706b.equals(this)) {
            return 0;
        }
        cy cyVar = this.f27698a;
        ba.j(cyVar);
        return cyVar.hashCode();
    }

    public final String toString() {
        if (al.f27707c.equals(this)) {
            return "$use_sticky_dims$";
        }
        if (al.f27706b.equals(this)) {
            return "$no_dims$";
        }
        cy cyVar = this.f27698a;
        ba.j(cyVar);
        return cyVar.toString();
    }

    private ad(cy cyVar) {
        this.f27698a = cyVar;
    }
}
