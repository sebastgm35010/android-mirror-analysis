package com.google.android.libraries.navigation.internal.mp;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.StyleRes;
import com.google.android.libraries.navigation.internal.mk.cc;
import com.google.android.libraries.navigation.internal.mk.co;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private cc f28966a;

    @SafeVarargs
    public g(m... mVarArr) {
        super(mVarArr);
    }

    public abstract View a(co coVar, @StyleRes int i7, @StyleRes Integer num, ViewGroup viewGroup, boolean z6);

    @LayoutRes
    public int b() {
        return 0;
    }

    protected cc c() {
        return new cc();
    }

    public final cc d() {
        cc ccVarG = i.g(this.f28970c, this.f28971d);
        if (ccVarG != null) {
            return ccVarG;
        }
        if (this.f28966a == null) {
            this.f28966a = c();
        }
        return this.f28966a;
    }

    @SafeVarargs
    public final void e(m... mVarArr) {
        super.h(mVarArr);
    }

    public final void f(m mVar) {
        super.i(mVar);
    }
}
