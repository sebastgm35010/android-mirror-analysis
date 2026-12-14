package com.google.android.libraries.navigation.internal.mp;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StyleRes;
import com.google.android.libraries.navigation.internal.mk.co;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f28964a;

    @SafeVarargs
    public e(Class cls, m... mVarArr) {
        super(mVarArr);
        this.f28964a = cls;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.g
    public final View a(co coVar, @StyleRes int i7, @StyleRes Integer num, ViewGroup viewGroup, boolean z6) {
        return coVar.d(this.f28964a, i7, num, viewGroup, z6);
    }
}
