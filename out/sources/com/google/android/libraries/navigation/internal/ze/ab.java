package com.google.android.libraries.navigation.internal.ze;

import com.google.android.libraries.navigation.internal.yc.eg;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private aa f42281b;

    public ab(eg egVar, boolean z6, Executor executor, s sVar) {
        super(egVar, z6, false);
        this.f42281b = new y(this, sVar, executor);
        q();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.n
    public final void g(int i7, Object obj) {
    }

    @Override // com.google.android.libraries.navigation.internal.ze.n
    public final void i() {
        aa aaVar = this.f42281b;
        if (aaVar != null) {
            aaVar.f();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final void n() {
        aa aaVar = this.f42281b;
        if (aaVar != null) {
            aaVar.h();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.n
    public final void s(m mVar) {
        super.s(mVar);
        if (mVar == m.OUTPUT_FUTURE_DONE) {
            this.f42281b = null;
        }
    }

    public ab(eg egVar, boolean z6, Executor executor, Callable callable) {
        super(egVar, z6, false);
        this.f42281b = new z(this, callable, executor);
        q();
    }
}
