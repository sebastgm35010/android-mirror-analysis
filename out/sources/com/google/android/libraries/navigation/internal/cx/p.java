package com.google.android.libraries.navigation.internal.cx;

import android.content.Context;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f22258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.eg.h f22259c;

    public p(Context context, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.eg.h hVar) {
        this.f22257a = context;
        this.f22258b = aVar;
        this.f22259c = hVar;
    }

    public final an a(com.google.android.libraries.navigation.internal.cv.n nVar) {
        al alVar = al.DRIVE;
        if (((com.google.android.libraries.navigation.internal.cv.b) nVar).f22141a.ordinal() != 0) {
            return com.google.android.libraries.navigation.internal.ya.a.f39427a;
        }
        Context context = this.f22257a;
        com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        return an.i(new o(context, nVar, aVar, this.f22258b, aVar, this.f22259c));
    }
}
