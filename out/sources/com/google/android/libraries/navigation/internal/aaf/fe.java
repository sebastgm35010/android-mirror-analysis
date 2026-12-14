package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
final class fe implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ImageView f6683a;

    public fe(ImageView imageView) {
        this.f6683a = imageView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f6683a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        View view = (View) this.f6683a.getParent();
        Rect rect = new Rect();
        this.f6683a.getHitRect(rect);
        rect.top -= 3;
        rect.left -= 3;
        rect.bottom += 3;
        rect.right += 3;
        view.setTouchDelegate(new TouchDelegate(rect, this.f6683a));
    }
}
