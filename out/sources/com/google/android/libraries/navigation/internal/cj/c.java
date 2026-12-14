package com.google.android.libraries.navigation.internal.cj;

import android.view.View;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.mk.bq;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cn;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final bq f21589a = new bq();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f21590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f21591c;

    public c(n nVar, com.google.android.libraries.navigation.internal.hi.d dVar) {
        this.f21590b = nVar;
        this.f21591c = dVar;
    }

    public final void a(Object obj, View view, ck ckVar) {
        cn.a(view).b(f21589a, obj == null ? null : new b(this, obj, ckVar));
    }
}
