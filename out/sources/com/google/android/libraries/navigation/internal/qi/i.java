package com.google.android.libraries.navigation.internal.qi;

import android.content.Context;
import android.graphics.Picture;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.hm.o;
import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.mu.ah;

/* JADX INFO: loaded from: classes4.dex */
class i extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Picture f33730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ x f33731b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Object[] objArr, Picture picture, x xVar) {
        super(objArr);
        this.f33730a = picture;
        this.f33731b = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        return o.c().b(context.getResources(), this.f33730a, this.f33731b);
    }
}
