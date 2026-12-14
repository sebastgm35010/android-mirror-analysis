package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class fi implements com.google.android.libraries.navigation.internal.aaf.fn {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final WeakReference f38516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final WeakReference f38517c;

    public fi(bp bpVar, com.google.android.libraries.navigation.internal.we.a aVar) {
        this.f38516b = new WeakReference(bpVar);
        this.f38517c = new WeakReference(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fn
    public final void a(int i7, int i8, int i9, int i10) {
        if (this.f38516b.get() == null || this.f38517c.get() == null) {
            return;
        }
        ((bp) this.f38516b.get()).f38335l.O(i7, i8, i9, i10);
        ((com.google.android.libraries.navigation.internal.we.a) this.f38517c.get()).a(com.google.android.libraries.navigation.internal.ys.p.Cm);
    }
}
