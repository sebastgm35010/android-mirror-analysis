package com.google.android.libraries.navigation.internal.mp;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StyleRes;
import com.google.android.libraries.navigation.internal.mk.bk;
import com.google.android.libraries.navigation.internal.mk.cc;
import com.google.android.libraries.navigation.internal.mk.co;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f28967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final j f28968b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f28969f;

    public h(g gVar, boolean z6, j jVar, m[] mVarArr) {
        super(mVarArr);
        this.f28967a = gVar;
        this.f28969f = z6;
        this.f28968b = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.g
    public final View a(co coVar, @StyleRes int i7, @StyleRes Integer num, ViewGroup viewGroup, boolean z6) {
        bk bkVar = new bk(coVar.a(num, viewGroup), null);
        coVar.c(viewGroup, bkVar, z6);
        bkVar.f28779a = this.f28967a;
        bkVar.f28780b = this.f28969f;
        bkVar.f28781c = this.f28968b;
        return bkVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.g
    protected final cc c() {
        return this.f28967a.d();
    }
}
