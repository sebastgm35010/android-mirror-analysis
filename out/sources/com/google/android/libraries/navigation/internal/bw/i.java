package com.google.android.libraries.navigation.internal.bw;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21400d;

    public i(int i7, int i8, int i9, int i10) {
        this.f21397a = i7;
        this.f21398b = i8;
        this.f21399c = i9;
        this.f21400d = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f21397a == iVar.f21397a && this.f21398b == iVar.f21398b && this.f21399c == iVar.f21399c && this.f21400d == iVar.f21400d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21397a), Integer.valueOf(this.f21398b), Integer.valueOf(this.f21399c), Integer.valueOf(this.f21400d)});
    }

    public final String toString() {
        return "(l = " + this.f21397a + ", r = " + this.f21398b + ", t = " + this.f21399c + ", b = " + this.f21400d + ")";
    }
}
