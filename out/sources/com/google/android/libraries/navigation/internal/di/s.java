package com.google.android.libraries.navigation.internal.di;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f22727a = new s(false, -1, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22730d;

    public s(boolean z6, int i7, boolean z7) {
        this.f22728b = z6;
        this.f22729c = i7;
        this.f22730d = z7;
    }

    public final boolean a() {
        return this.f22729c >= 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f22728b == sVar.f22728b && this.f22729c == sVar.f22729c && this.f22730d == sVar.f22730d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f22728b), Integer.valueOf(this.f22729c), Boolean.valueOf(this.f22730d)});
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.ya.al.b(this).e("isGpsAccurate", this.f22728b).c("numSatInFix", this.f22729c).e("mightBeDeadReckoned", this.f22730d).toString();
    }

    public s() {
        this(false, -1, false);
    }
}
