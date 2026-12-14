package com.google.android.libraries.navigation.internal.ya;

import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class ao implements Serializable {
    private static final long serialVersionUID = 747826592375603043L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f39444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f39445b;

    public ao(Object obj, Object obj2) {
        this.f39444a = obj;
        this.f39445b = obj2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ao) {
            ao aoVar = (ao) obj;
            if (am.a(this.f39444a, aoVar.f39444a) && am.a(this.f39445b, aoVar.f39445b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f39444a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f39445b;
        return (iHashCode * 31) + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        Object obj = this.f39445b;
        return "(" + String.valueOf(this.f39444a) + SearchAddress.SEPARATOR + String.valueOf(obj) + ")";
    }
}
