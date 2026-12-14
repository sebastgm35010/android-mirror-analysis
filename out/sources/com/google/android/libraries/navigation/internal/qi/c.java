package com.google.android.libraries.navigation.internal.qi;

import android.graphics.Bitmap;
import com.google.android.libraries.navigation.internal.ya.aa;

/* JADX INFO: loaded from: classes4.dex */
abstract class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f33722a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar) {
        super(kVar);
        this.f33722a = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qi.f
    protected final /* synthetic */ aa a(Object obj) {
        final Bitmap bitmap = (Bitmap) obj;
        return new aa() { // from class: com.google.android.libraries.navigation.internal.qi.a
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj2) {
                return new b(new Object[]{this.f33719a.f33722a.f33740g}, bitmap);
            }
        };
    }
}
