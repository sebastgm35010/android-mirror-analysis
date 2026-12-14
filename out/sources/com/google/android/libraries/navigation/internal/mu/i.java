package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;

/* JADX INFO: loaded from: classes4.dex */
class i extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f29073a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Object[] objArr, j jVar) {
        super(objArr);
        this.f29073a = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        return AppCompatResources.getDrawable(context, this.f29073a.f29080g);
    }
}
