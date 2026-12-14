package com.google.android.libraries.navigation.internal.aal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final az f7776a = new az(0, 0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7780e;

    public az(int i7, int i8, int i9, int i10) {
        this.f7777b = i7;
        this.f7778c = i8;
        this.f7779d = i9;
        this.f7780e = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof az)) {
            return false;
        }
        az azVar = (az) obj;
        return this.f7777b == azVar.f7777b && this.f7778c == azVar.f7778c && this.f7779d == azVar.f7779d && this.f7780e == azVar.f7780e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7777b), Integer.valueOf(this.f7778c), Integer.valueOf(this.f7779d), Integer.valueOf(this.f7780e)});
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.aad.aj.f(this).c("left", this.f7777b).c("top", this.f7778c).c("right", this.f7779d).c("bottom", this.f7780e).toString();
    }
}
