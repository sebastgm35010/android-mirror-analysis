package com.google.android.libraries.navigation.internal.ady;

import com.google.android.libraries.navigation.internal.ys.cf;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Serializable, cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15794a;

    public a(int i7) {
        this.f15794a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ys.cg
    public final int a() {
        return this.f15794a;
    }

    public final String b() {
        return "veType: " + this.f15794a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cf) && this.f15794a == ((cf) obj).a();
    }

    public final int hashCode() {
        return this.f15794a * 31;
    }

    public final String toString() {
        return b();
    }
}
