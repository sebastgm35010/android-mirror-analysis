package com.google.android.libraries.navigation.internal.aeu;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18857a = "unknown-authority";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.c f18858b = com.google.android.libraries.navigation.internal.aer.c.f18396a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.ac f18860d;

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f18857a.equals(rVar.f18857a) && this.f18858b.equals(rVar.f18858b) && com.google.android.libraries.navigation.internal.ya.am.a(null, null) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18860d, rVar.f18860d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18857a, this.f18858b, null, this.f18860d});
    }
}
