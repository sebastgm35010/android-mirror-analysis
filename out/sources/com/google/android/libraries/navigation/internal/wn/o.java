package com.google.android.libraries.navigation.internal.wn;

import com.google.android.libraries.navigation.internal.adh.ao;

/* JADX INFO: loaded from: classes4.dex */
final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ s f38757a;

    public o(s sVar) {
        this.f38757a = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f38757a.f38762a.d(ao.f15065a);
        } catch (Exception e7) {
            int i7 = t.f38764b;
            this.f38757a.f38762a.an(e7);
        }
    }
}
