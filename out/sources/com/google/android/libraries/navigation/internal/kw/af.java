package com.google.android.libraries.navigation.internal.kw;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f27957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ku.d f27958b;

    public af(i iVar, com.google.android.libraries.navigation.internal.ku.d dVar) {
        this.f27957a = iVar;
        this.f27958b = dVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj != null && (obj instanceof af)) {
            af afVar = (af) obj;
            if (com.google.android.libraries.navigation.internal.kz.az.a(this.f27957a, afVar.f27957a) && com.google.android.libraries.navigation.internal.kz.az.a(this.f27958b, afVar.f27958b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f27957a, this.f27958b});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.kz.ay ayVar = new com.google.android.libraries.navigation.internal.kz.ay(this);
        ayVar.a("key", this.f27957a);
        ayVar.a("feature", this.f27958b);
        return ayVar.toString();
    }
}
