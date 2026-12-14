package com.google.android.libraries.navigation.internal.aj;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public class b extends ah implements c<ah> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ah f20254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ah f20255b;

    public b(ah ahVar, ah ahVar2) {
        super(new Object[]{ahVar, ahVar2}, null);
        ar.q(ahVar);
        this.f20254a = ahVar;
        ar.q(ahVar2);
        this.f20255b = ahVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        return ((ah) e.c(this, context)).a(context);
    }

    @Override // com.google.android.libraries.navigation.internal.aj.c
    public final /* synthetic */ Object d() {
        return this.f20254a;
    }

    @Override // com.google.android.libraries.navigation.internal.aj.c
    public final /* synthetic */ Object e() {
        return this.f20255b;
    }
}
