package com.google.android.libraries.navigation.internal.cs;

import com.google.android.libraries.navigation.internal.aco.cf;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class m extends bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nu.an f22085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nx.d f22086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cf f22087c;

    @Override // com.google.android.libraries.navigation.internal.cs.bd
    public final be a() {
        cf cfVar = this.f22087c;
        if (cfVar != null) {
            return new n(cfVar, this.f22085a, this.f22086b);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.cs.bd
    public final void b(cf cfVar) {
        Objects.requireNonNull(cfVar);
        this.f22087c = cfVar;
    }
}
