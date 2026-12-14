package com.google.android.libraries.navigation.internal.yj;

import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f40450a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f40451b = new l(new j(Collections.emptyList()));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f40452c;

    public l(j jVar) {
        this.f40452c = jVar;
    }

    public final boolean a() {
        return this.f40452c.isEmpty();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l) && ((l) obj).f40452c.equals(this.f40452c);
    }

    public final int hashCode() {
        return ~this.f40452c.hashCode();
    }

    public final String toString() {
        return this.f40452c.toString();
    }
}
