package com.google.android.libraries.navigation.internal.ly;

import com.google.android.libraries.navigation.internal.kv.ac;
import com.google.android.libraries.navigation.internal.kv.y;
import com.google.android.libraries.navigation.internal.lx.x;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f28639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ac f28640b;

    public g(ac acVar, x xVar) {
        this.f28640b = acVar;
        this.f28639a = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kv.y
    public final ac a() {
        throw null;
    }

    public final String toString() {
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(this.f28639a.f28633a == 1);
        return String.format("OptInOptionsResultImpl[%s]", objArr);
    }
}
