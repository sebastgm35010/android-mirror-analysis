package com.google.android.libraries.navigation.internal.um;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.libraries.navigation.internal.mk.be;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes4.dex */
final class b extends Animatable2Compat.AnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TextView f37617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ View f37618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ View f37619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ c f37620d;

    public b(c cVar, TextView textView, View view, View view2) {
        this.f37617a = textView;
        this.f37618b = view;
        this.f37619c = view2;
        this.f37620d = cVar;
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        if (this.f37620d.f37625e != null) {
            this.f37617a.setAlpha(1.0f);
            this.f37619c.setAlpha(1.0f);
            this.f37620d.f37625e.start();
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        this.f37617a.setAlpha(0.0f);
        this.f37617a.setTranslationX(0.0f);
        this.f37617a.setTextColor(com.google.android.libraries.navigation.internal.y.a.r().b(this.f37620d.f37623c));
        View viewA = be.a((View) this.f37618b.getParent(), j.f37632a);
        if (viewA == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) c.f37621a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1881)).p("ButtonView not found. Cannot perform animation.");
        } else if (viewA.getBackground() instanceof TransitionDrawable) {
            ((TransitionDrawable) viewA.getBackground()).startTransition(FtpReply.REPLY_350_REQUESTED_FILE_ACTION_PENDING_FURTHER_INFORMATION);
        } else {
            ((com.google.android.libraries.navigation.internal.ye.h) c.f37621a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1880)).p("ButtonView does not have TransitionDrawable.");
        }
    }
}
