package com.google.android.libraries.navigation.internal.en;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f24019a;

    public b(er erVar) {
        this.f24019a = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.en.m
    public final er a() {
        return this.f24019a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return ht.i(this.f24019a, ((m) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f24019a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "{" + String.valueOf(this.f24019a) + "}";
    }
}
