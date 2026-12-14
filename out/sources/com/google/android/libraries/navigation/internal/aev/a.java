package com.google.android.libraries.navigation.internal.aev;

import com.google.android.libraries.navigation.internal.aer.ao;
import com.google.android.libraries.navigation.internal.aer.ar;
import com.google.android.libraries.navigation.internal.aer.aw;
import com.google.android.libraries.navigation.internal.aer.ax;
import com.google.android.libraries.navigation.internal.aer.cp;
import com.google.android.libraries.navigation.internal.aer.r;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends ar {
    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public final aw b(ao aoVar) {
        return g().b(aoVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public final cp c() {
        return g().c();
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public final ScheduledExecutorService d() {
        return g().d();
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public final void e() {
        g().e();
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public void f(r rVar, ax axVar) {
        throw null;
    }

    protected abstract ar g();

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("delegate", g());
        return akVarB.toString();
    }
}
