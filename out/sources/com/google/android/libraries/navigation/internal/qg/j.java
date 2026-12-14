package com.google.android.libraries.navigation.internal.qg;

import com.bumptech.glide.Glide;

/* JADX INFO: loaded from: classes4.dex */
final class j implements com.google.android.libraries.navigation.internal.gb.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w f33632a;

    public j(w wVar) {
        this.f33632a = wVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final String a() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final void h(float f7) {
        final w wVar = this.f33632a;
        synchronized (wVar.f33675i) {
            ((com.google.android.libraries.navigation.internal.gb.k) wVar.f33675i.a()).k();
        }
        synchronized (wVar.f33674h) {
            ((com.google.android.libraries.navigation.internal.gb.k) wVar.f33674h.a()).k();
        }
        wVar.f33672f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qg.h
            @Override // java.lang.Runnable
            public final void run() {
                Glide.get(wVar.f33668b).clearMemory();
            }
        });
    }
}
