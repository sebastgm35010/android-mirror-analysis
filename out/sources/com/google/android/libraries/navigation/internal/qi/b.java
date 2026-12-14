package com.google.android.libraries.navigation.internal.qi;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.mu.ah;

/* JADX INFO: loaded from: classes4.dex */
class b extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bitmap f33721a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object[] objArr, Bitmap bitmap) {
        super(objArr);
        this.f33721a = bitmap;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        return new BitmapDrawable(context.getResources(), this.f33721a);
    }
}
