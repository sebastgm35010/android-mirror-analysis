package com.google.android.libraries.navigation.internal.b;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20405b;

    public k(String str, String str2) {
        this.f20404a = str;
        this.f20405b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (TextUtils.equals(this.f20404a, kVar.f20404a) && TextUtils.equals(this.f20405b, kVar.f20405b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f20404a.hashCode() * 31) + this.f20405b.hashCode();
    }

    public final String toString() {
        return "Header[name=" + this.f20404a + ",value=" + this.f20405b + "]";
    }
}
