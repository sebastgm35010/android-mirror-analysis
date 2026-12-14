package com.google.android.libraries.navigation.internal.ij;

import android.content.Context;
import com.google.android.libraries.navigation.internal.hi.z;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26482d;

    public y(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f26479a = aVar;
        this.f26480b = aVar2;
        this.f26481c = aVar3;
        this.f26482d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f26479a.a();
        return new x(context, context.getResources().getDisplayMetrics(), com.google.android.libraries.navigation.internal.ael.e.c(this.f26480b), com.google.android.libraries.navigation.internal.ael.e.c(this.f26481c), com.google.android.libraries.navigation.internal.ael.e.c(this.f26482d), new z(new com.google.android.libraries.navigation.internal.hi.a(context)));
    }
}
