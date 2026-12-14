package com.google.android.libraries.navigation.internal.mk;

import android.content.Context;
import android.view.View;
import androidx.annotation.LayoutRes;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends bv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final bx f28732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final by f28733b;

    public an(View view, ax axVar, bx bxVar, by byVar, bx bxVar2, cc ccVar, bt btVar, @LayoutRes int i7, boolean z6) {
        super(view, axVar, bxVar2, ccVar, btVar, i7, z6);
        this.f28732a = bxVar;
        this.f28733b = byVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ck
    public final bx a() {
        return this.f28732a;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ck
    public final cs b(cs csVar, Context context) {
        if (csVar == null) {
            return null;
        }
        return (cs) this.f28733b.a(csVar, context);
    }
}
