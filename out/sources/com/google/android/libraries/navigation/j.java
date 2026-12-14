package com.google.android.libraries.navigation;

import com.google.android.libraries.navigation.internal.wf.bd;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class j implements com.google.android.libraries.navigation.internal.wi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ NavigationTransactionRecorder f42825a;

    public j(NavigationTransactionRecorder navigationTransactionRecorder) {
        this.f42825a = navigationTransactionRecorder;
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void a(com.google.android.libraries.navigation.internal.wi.b bVar) {
        NavigationTransactionRecorder navigationTransactionRecorder = this.f42825a;
        navigationTransactionRecorder.f5604b = bVar;
        if (!((com.google.android.libraries.navigation.internal.wi.a) bVar).f38681a) {
            navigationTransactionRecorder.f5605c.clear();
        } else {
            navigationTransactionRecorder.f5605c.stream().forEach(new Consumer() { // from class: com.google.android.libraries.navigation.i
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    try {
                        ((bd) obj).a();
                    } catch (NavigationTransactionRecorder.TransactionException unused) {
                    }
                }
            });
            this.f42825a.f5605c.clear();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void b() {
    }
}
