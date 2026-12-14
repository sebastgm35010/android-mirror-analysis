package com.google.android.libraries.navigation.internal.hm;

import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.ya.am;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f25981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f25983c = null;

    public g(Resources resources, int i7) {
        this.f25981a = resources;
        this.f25982b = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f25982b == gVar.f25982b && am.a(this.f25981a, gVar.f25981a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f25981a, Integer.valueOf(this.f25982b), Integer.valueOf(System.identityHashCode(null))});
    }
}
