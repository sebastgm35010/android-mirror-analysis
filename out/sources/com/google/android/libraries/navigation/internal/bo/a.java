package com.google.android.libraries.navigation.internal.bo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.mu.ah;

/* JADX INFO: loaded from: classes4.dex */
public class a extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d.a f20562a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Object[] objArr, d.a aVar) {
        super(objArr);
        this.f20562a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        return d.a(this.f20562a);
    }
}
