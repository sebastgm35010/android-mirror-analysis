package com.google.android.libraries.navigation.internal.cj;

import android.view.View;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cs;

/* JADX INFO: loaded from: classes4.dex */
final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Object f21586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ck f21587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f21588c;

    public b(c cVar, Object obj, ck ckVar) {
        this.f21586a = obj;
        this.f21587b = ckVar;
        this.f21588c = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.google.android.libraries.navigation.internal.jp.e eVarH = com.google.android.libraries.navigation.internal.jn.d.h(this.f21588c.f21590b, view);
        com.google.android.libraries.navigation.internal.jo.a aVar = com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK;
        com.google.android.libraries.navigation.internal.jn.d.f(aVar, view, eVarH);
        Object obj = this.f21586a;
        boolean z6 = true;
        if (obj instanceof View.OnClickListener) {
            if (this.f21587b.f28824j != null) {
                ((View.OnClickListener) obj).onClick(view);
            }
        } else if (obj instanceof cs.b) {
            cs csVar = this.f21587b.f28824j;
            if (csVar != null) {
                ((cs.b) obj).b(csVar, view);
            }
        } else {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.jn.d.f(aVar, view, null);
        if (!z6) {
            throw new RuntimeException("Can't apply method to an unsupported type. Unexpected type: ".concat(this.f21586a.toString()));
        }
    }
}
