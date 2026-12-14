package com.google.android.libraries.navigation.internal.mk;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bm extends ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f28782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bg f28783b;

    public bm(Context context, bg bgVar) {
        super(context.getResources().getConfiguration());
        this.f28782a = context;
        this.f28783b = bgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ax
    protected final bb a() {
        return new bb(this, this.f28783b, p(), j());
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ax
    protected final be c() {
        return new be();
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ax
    protected final bg e() {
        return this.f28783b;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ax
    protected bl g() {
        return new bl();
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ax
    protected final co i() {
        return new bo(this.f28782a, new com.google.android.libraries.navigation.internal.mq.a());
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ax
    protected final cr k() {
        return new cr(this.f28782a, j(), b(), f());
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ax
    protected final cv m() {
        return new cv();
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ax
    protected final cx o() {
        ArrayList arrayList = new ArrayList();
        q(arrayList);
        return new am(arrayList);
    }

    protected void q(List list) {
        list.add(new bj());
        list.add(new f(new m(this), new com.google.android.libraries.navigation.internal.ml.a()));
    }
}
