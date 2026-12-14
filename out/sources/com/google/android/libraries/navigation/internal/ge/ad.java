package com.google.android.libraries.navigation.internal.ge;

import com.google.android.libraries.navigation.internal.ya.br;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kd.z f24803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f24804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f24805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f24806d;

    public ad(com.google.android.libraries.navigation.internal.mb.b bVar, Executor executor, d dVar, com.google.android.libraries.navigation.internal.kd.z zVar) {
        this.f24804b = bVar;
        this.f24805c = executor;
        this.f24806d = dVar;
        this.f24803a = zVar;
    }

    public final Object a(br brVar) {
        long jC = this.f24804b.c();
        try {
            return brVar.a();
        } finally {
            final long jC2 = this.f24804b.c() - jC;
            this.f24806d.a(new Consumer() { // from class: com.google.android.libraries.navigation.internal.ge.ab
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.a) obj).a(this.f24800a.f24803a)).a(jC2);
                }
            }, this.f24805c);
        }
    }

    public final void b(final Runnable runnable) {
        a(new br() { // from class: com.google.android.libraries.navigation.internal.ge.ac
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                runnable.run();
                return null;
            }
        });
    }
}
