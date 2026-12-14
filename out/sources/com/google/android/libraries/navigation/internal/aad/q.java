package com.google.android.libraries.navigation.internal.aad;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f6118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Object f6119b;

    public q(@Nullable Object obj, @Nullable Object obj2) {
        this.f6118a = obj;
        this.f6119b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return r.a(this.f6118a, qVar.f6118a) && r.a(this.f6119b, qVar.f6119b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6118a, this.f6119b});
    }

    public final String toString() {
        Object obj = this.f6119b;
        return "NullSafePair(" + String.valueOf(this.f6118a) + "," + String.valueOf(obj) + ")";
    }
}
