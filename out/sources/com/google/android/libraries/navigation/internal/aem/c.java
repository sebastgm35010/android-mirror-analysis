package com.google.android.libraries.navigation.internal.aem;

import com.google.android.libraries.navigation.internal.ael.e;
import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.io.ai;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f18200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f18201b;

    public c(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f18200a = aVar;
        this.f18201b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a a() {
        return new a(e.c(this.f18200a), (ai) this.f18201b.a());
    }
}
