package com.google.android.libraries.navigation.internal.mp;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.StyleRes;
import com.google.android.libraries.navigation.internal.mk.co;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28965a;

    @SafeVarargs
    public f(@LayoutRes int i7, m... mVarArr) {
        super(mVarArr);
        this.f28965a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.g
    public final View a(co coVar, @StyleRes int i7, @StyleRes Integer num, ViewGroup viewGroup, boolean z6) {
        return coVar.b(this.f28965a, num, viewGroup, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.mp.g
    @LayoutRes
    public final int b() {
        return this.f28965a;
    }
}
