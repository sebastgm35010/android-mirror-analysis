package com.google.android.libraries.navigation.internal.ts;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.f.b;
import com.google.android.libraries.navigation.internal.hm.o;
import com.google.android.libraries.navigation.internal.hm.z;
import com.google.android.libraries.navigation.internal.tt.c;
import com.google.android.libraries.navigation.internal.tt.d;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static d.a a(Context context) {
        Resources resources = context.getResources();
        int i7 = b.H;
        return b(context, resources.getColor(i7), resources.getColor(b.f24211m), resources.getColor(i7), resources.getColor(i7), resources.getColor(b.f24224z), resources.getColor(i7));
    }

    public static d.a b(Context context, int i7, int i8, int i9, int i10, int i11, int i12) {
        Resources resources = context.getResources();
        int iE = com.google.android.libraries.navigation.internal.mu.a.g(32).e(context);
        int iE2 = com.google.android.libraries.navigation.internal.mu.a.g(6).e(context);
        c cVar = new c(i7, i8, i9, iE, iE2);
        c cVar2 = new c(i10, i11, i12, iE, iE2);
        int i13 = b.H;
        c cVar3 = new c(resources.getColor(i13), resources.getColor(b.B), resources.getColor(i13), iE, iE2);
        return new d.a(cVar, cVar2, cVar3, cVar3);
    }

    public static d c(Context context, z zVar, o oVar) {
        return new d(zVar, oVar, com.google.android.libraries.navigation.internal.mu.a.f(168.0500030517578d).e(context), com.google.android.libraries.navigation.internal.mu.a.f(1.3333333730697632d).e(context), com.google.android.libraries.navigation.internal.mu.a.f(6.0d).e(context));
    }
}
