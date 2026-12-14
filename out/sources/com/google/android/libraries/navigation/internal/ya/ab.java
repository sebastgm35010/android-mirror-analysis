package com.google.android.libraries.navigation.internal.ya;

import com.google.maps.android.BuildConfig;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class ab implements Serializable, aa {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f39428a = null;

    @Override // com.google.android.libraries.navigation.internal.ya.aa
    public final Object a(Object obj) {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.aa
    public final boolean equals(Object obj) {
        if (!(obj instanceof ab)) {
            return false;
        }
        Object obj2 = ((ab) obj).f39428a;
        return am.a(null, null);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "Functions.constant(" + BuildConfig.TRAVIS + ")";
    }
}
