package com.google.android.libraries.navigation.internal.ag;

import android.view.View;
import com.google.android.libraries.navigation.internal.mk.ck;

/* JADX INFO: loaded from: classes4.dex */
final class b implements View.OnLayoutChangeListener {
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        Number number = (Number) ck.j(view).l(f.f20206a);
        view.setTranslationY(view.getMeasuredHeight() * (number == null ? 0.0f : number.floatValue()));
    }
}
