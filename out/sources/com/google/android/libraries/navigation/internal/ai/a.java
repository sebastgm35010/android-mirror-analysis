package com.google.android.libraries.navigation.internal.ai;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.hm.o;
import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.mu.ah;

/* JADX INFO: loaded from: classes4.dex */
class a extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f20240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ x f20241b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Object[] objArr, int i7, x xVar) {
        super(objArr);
        this.f20240a = i7;
        this.f20241b = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        return o.c().a(context.getResources(), this.f20240a, this.f20241b);
    }
}
