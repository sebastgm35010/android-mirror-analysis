package com.google.android.libraries.navigation.internal.ra;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ag.f;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.mk.bg;
import com.google.android.libraries.navigation.internal.ya.br;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.mr.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f33962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f33963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.af.a f33964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final br f33965e;

    public a(Context context, bg bgVar, n nVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.af.a aVar, br brVar) {
        super(context, bgVar);
        this.f33962b = nVar;
        this.f33963c = dVar;
        this.f33964d = aVar;
        this.f33965e = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mr.a, com.google.android.libraries.navigation.internal.mk.bm
    protected final void q(List list) {
        list.add(new b(new com.google.android.libraries.navigation.internal.ml.a()));
        list.add(new f(this.f33962b, this.f33963c, this.f33964d));
        br brVar = this.f33965e;
        if (brVar != null && ((Boolean) brVar.a()).booleanValue()) {
            list.add(new com.google.android.libraries.navigation.internal.cj.a(new com.google.android.libraries.navigation.internal.cj.c(this.f33962b, this.f33963c)));
        }
        super.q(list);
    }
}
