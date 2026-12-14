package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class l extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ap f29082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Float f29083b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Object[] objArr, ap apVar, Float f7) {
        super(objArr);
        this.f29082a = apVar;
        this.f29083b = f7;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final float a(Context context) {
        ap apVar = this.f29082a;
        if (apVar != null) {
            return apVar.a(context) * this.f29083b.floatValue();
        }
        return 0.0f;
    }
}
