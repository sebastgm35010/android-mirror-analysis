package com.google.android.libraries.navigation.internal.uv;

import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.d;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends d implements Future {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f37795a;

    public b(Executor executor) {
        this.f37795a = executor;
    }

    public static b a() {
        return new b(c.f37796a);
    }

    public final void c(com.google.android.libraries.navigation.internal.uu.a aVar) {
        ax.m(this, new a(aVar), this.f37795a);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    public final boolean d(Object obj) {
        return super.d(obj);
    }
}
