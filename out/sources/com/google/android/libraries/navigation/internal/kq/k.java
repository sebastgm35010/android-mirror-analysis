package com.google.android.libraries.navigation.internal.kq;

import android.content.Context;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.google.android.libraries.navigation.internal.ya.br;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final List f27783o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List f27784p;

    public k(Context context, String str, ar arVar, l lVar, br brVar, n nVar) {
        super(context, str, arVar, lVar, brVar, nVar);
        this.f27784p = new CopyOnWriteArrayList();
    }

    public static void g(i iVar) {
        f27783o.add(0, iVar);
    }

    @Deprecated
    public final j e(cy cyVar) {
        ba.j(cyVar);
        return new j(this, cyVar);
    }

    public final void f(i iVar) {
        this.f27784p.add(0, iVar);
    }
}
