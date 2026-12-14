package com.google.android.libraries.navigation.internal.ge;

import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bk;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24809a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ge.d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final br f24810b;

    public d(final com.google.android.libraries.navigation.internal.aei.a aVar, final bk bkVar) {
        this.f24810b = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.ge.a
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                final com.google.android.libraries.navigation.internal.aei.a aVar2 = aVar;
                Objects.requireNonNull(aVar2);
                return bkVar.submit(new Callable() { // from class: com.google.android.libraries.navigation.internal.ge.b
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return (com.google.android.libraries.navigation.internal.kc.a) aVar2.a();
                    }
                });
            }
        });
    }

    public final void a(Consumer consumer, Executor executor) {
        com.google.android.libraries.navigation.internal.xw.c.c((bh) this.f24810b.a(), new c(consumer), executor);
    }
}
