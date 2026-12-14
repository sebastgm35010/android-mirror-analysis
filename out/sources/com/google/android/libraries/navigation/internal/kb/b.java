package com.google.android.libraries.navigation.internal.kb;

import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.libraries.navigation.internal.kc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final by f27304a = new by();

    @Override // com.google.android.libraries.navigation.internal.kc.d
    public final an a() {
        if (!this.f27304a.isDone()) {
            return com.google.android.libraries.navigation.internal.ya.a.f39427a;
        }
        try {
            return (an) ax.l(this.f27304a);
        } catch (ExecutionException e7) {
            throw new RuntimeException(e7);
        }
    }
}
