package com.google.android.libraries.navigation.internal.su;

import android.app.Application;
import com.google.android.libraries.navigation.internal.ael.g;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f36181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f36182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f36183c;

    public f(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3) {
        this.f36181a = aVar;
        this.f36182b = aVar2;
        this.f36183c = aVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final e a() {
        return new e((Application) ((g) this.f36181a).f18183a, ((com.google.android.libraries.navigation.internal.mz.b) this.f36182b).a(), (com.google.android.libraries.navigation.internal.mb.b) this.f36183c.a());
    }
}
