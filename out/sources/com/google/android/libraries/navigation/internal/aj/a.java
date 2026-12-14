package com.google.android.libraries.navigation.internal.aj;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.mu.x;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public class a extends x implements c<x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f20252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f20253b;

    public a(x xVar, x xVar2) {
        super(new Object[]{xVar, xVar2}, null);
        ar.q(xVar);
        this.f20252a = xVar;
        ar.q(xVar2);
        this.f20253b = xVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.x, com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        return ((x) e.c(this, context)).a(context);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.x
    public final int b(Context context) {
        return ((x) e.c(this, context)).b(context);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.x
    public final ColorStateList c(Context context) {
        return ((x) e.c(this, context)).c(context);
    }

    @Override // com.google.android.libraries.navigation.internal.aj.c
    public final /* synthetic */ Object d() {
        return this.f20252a;
    }

    @Override // com.google.android.libraries.navigation.internal.aj.c
    public final /* synthetic */ Object e() {
        return this.f20253b;
    }
}
