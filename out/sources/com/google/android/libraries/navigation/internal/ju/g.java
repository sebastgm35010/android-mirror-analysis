package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.ys.ce;
import com.google.android.libraries.navigation.internal.yu.bs;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bs f26971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ce f26972b;

    @Override // com.google.android.libraries.navigation.internal.ju.v
    public final w a() {
        ce ceVar = this.f26972b;
        if (ceVar != null) {
            return new h(ceVar, this.f26971a);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.ju.v
    public final void b(ce ceVar) {
        Objects.requireNonNull(ceVar);
        this.f26972b = ceVar;
    }
}
