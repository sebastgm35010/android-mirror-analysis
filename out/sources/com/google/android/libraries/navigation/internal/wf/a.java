package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.aaf.fl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final WeakReference f38234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final WeakReference f38235c;

    public a(dq dqVar, com.google.android.libraries.navigation.internal.we.a aVar) {
        this.f38234b = new WeakReference(dqVar);
        this.f38235c = new WeakReference(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fl
    public final void a(boolean z6) {
        dq dqVar = (dq) this.f38234b.get();
        com.google.android.libraries.navigation.internal.we.a aVar = (com.google.android.libraries.navigation.internal.we.a) this.f38235c.get();
        if (dqVar == null || aVar == null) {
            return;
        }
        dqVar.J(z6);
        aVar.a(com.google.android.libraries.navigation.internal.ys.p.S);
    }
}
