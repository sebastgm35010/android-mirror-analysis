package com.google.android.libraries.navigation.internal.cr;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21863b;

    public t(int i7, int i8) {
        this.f21862a = i7;
        this.f21863b = i8;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f21862a == tVar.f21862a && this.f21863b == tVar.f21863b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21862a), Integer.valueOf(this.f21863b)});
    }
}
