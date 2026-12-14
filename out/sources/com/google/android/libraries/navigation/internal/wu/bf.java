package com.google.android.libraries.navigation.internal.wu;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f39031a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f39032b = new AtomicBoolean(false);

    public static void a(final int... iArr) {
        if (f39032b.compareAndSet(false, true)) {
            com.google.android.libraries.navigation.internal.kq.k.g(new com.google.android.libraries.navigation.internal.kq.i() { // from class: com.google.android.libraries.navigation.internal.wu.be
                @Override // com.google.android.libraries.navigation.internal.kq.i
                public final com.google.android.libraries.navigation.internal.kq.j a(com.google.android.libraries.navigation.internal.kq.j jVar) {
                    int i7 = bf.f39031a;
                    try {
                        jVar.a(iArr);
                    } catch (IllegalArgumentException unused) {
                    }
                    return jVar;
                }
            });
        }
    }
}
