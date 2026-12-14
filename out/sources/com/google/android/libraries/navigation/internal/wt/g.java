package com.google.android.libraries.navigation.internal.wt;

import com.google.android.libraries.navigation.internal.yc.gh;
import com.google.android.libraries.navigation.internal.yc.ly;
import com.google.android.libraries.navigation.internal.yc.ml;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f38917a = new g(ly.f40166c);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gh f38918b;

    public g(gh ghVar) {
        this.f38918b = ghVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f38918b.equals(((g) obj).f38918b);
        }
        return false;
    }

    public final int hashCode() {
        return ml.a(this.f38918b);
    }
}
