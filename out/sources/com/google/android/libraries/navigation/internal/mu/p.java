package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p implements ap, ao {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Object[] f29091c;

    protected p(Object[] objArr) {
        this.f29091c = objArr;
    }

    public static ap b(ap apVar, Float f7) {
        return new l(new Object[]{apVar, f7}, apVar, f7);
    }

    public static ap c(ap apVar, ap apVar2) {
        return new m(new Object[]{apVar, apVar2}, apVar, apVar2);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final int d(Context context) {
        return (int) a(context);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final int e(Context context) {
        float fA = a(context);
        int i7 = (int) (0.5f + fA);
        if (i7 != 0) {
            return i7;
        }
        return fA == 0.0f ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        return Arrays.equals(this.f29091c, ((p) obj).f29091c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f29091c);
    }
}
