package com.google.android.libraries.navigation.internal.aeu;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
final class aq implements en {
    @Override // com.google.android.libraries.navigation.internal.aeu.en
    public final /* bridge */ /* synthetic */ Object a() {
        return Executors.newCachedThreadPool(av.c("grpc-default-executor-%d"));
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.en
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    public final String toString() {
        return "grpc-default-executor";
    }
}
