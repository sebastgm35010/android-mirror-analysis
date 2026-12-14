package com.google.android.libraries.navigation.environment;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class bx implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5829a;

    public bx(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f5829a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Runnable a() {
        final com.google.android.libraries.navigation.internal.ik.a aVar = (com.google.android.libraries.navigation.internal.ik.a) this.f5829a.a();
        Objects.requireNonNull(aVar);
        return new Runnable() { // from class: com.google.android.libraries.navigation.environment.az
            @Override // java.lang.Runnable
            public final void run() {
                aVar.a();
            }
        };
    }
}
