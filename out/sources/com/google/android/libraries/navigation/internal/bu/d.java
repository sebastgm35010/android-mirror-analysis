package com.google.android.libraries.navigation.internal.bu;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21243b;

    public d(String str, String str2) {
        this.f21242a = str;
        this.f21243b = str2;
    }

    @Override // com.google.android.libraries.navigation.internal.bu.k
    public final String a() {
        return this.f21242a;
    }

    @Override // com.google.android.libraries.navigation.internal.bu.k
    public final String b() {
        return this.f21243b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            String str = this.f21242a;
            if (str != null ? str.equals(kVar.a()) : kVar.a() == null) {
                String str2 = this.f21243b;
                if (str2 != null ? str2.equals(kVar.b()) : kVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f21242a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f21243b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "{" + this.f21242a + SearchAddress.SEPARATOR + this.f21243b + "}";
    }
}
