package com.google.android.libraries.navigation.internal.fe;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.g;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24377d;

    public c(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f24374a = aVar;
        this.f24375b = aVar2;
        this.f24376c = aVar3;
        this.f24377d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b a() {
        Context context = (Context) ((g) this.f24374a).f18183a;
        ((com.google.android.libraries.navigation.internal.mz.b) this.f24377d).a();
        return new b(context);
    }
}
