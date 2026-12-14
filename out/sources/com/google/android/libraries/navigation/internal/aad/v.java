package com.google.android.libraries.navigation.internal.aad;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6122b;

    public v(int i7, int i8) {
        this.f6121a = i7;
        this.f6122b = i8;
    }

    public final synchronized boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return r.a(Integer.valueOf(this.f6121a), Integer.valueOf(vVar.f6121a)) && r.a(Integer.valueOf(this.f6122b), Integer.valueOf(vVar.f6122b));
    }

    @Override // com.google.android.libraries.navigation.internal.aad.ak
    public final int getHeight() {
        return this.f6122b;
    }

    @Override // com.google.android.libraries.navigation.internal.aad.ak
    public final int getWidth() {
        return this.f6121a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6121a), Integer.valueOf(this.f6122b)});
    }

    public final synchronized String toString() {
        return aj.f(this).c("width", this.f6121a).c("height", this.f6122b).toString();
    }
}
