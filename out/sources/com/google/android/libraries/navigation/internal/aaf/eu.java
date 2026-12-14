package com.google.android.libraries.navigation.internal.aaf;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes4.dex */
final class eu implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ew f6627a;

    public eu(ew ewVar) {
        this.f6627a = ewVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        synchronized (this.f6627a) {
            this.f6627a.f6638i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ew ewVar = this.f6627a;
            ewVar.f6632c.c(ewVar.f6637h);
            ew ewVar2 = this.f6627a;
            ewVar2.f6637h = new w(Math.max(1, ewVar2.f6638i.getMeasuredWidth()), Math.max(1, this.f6627a.f6638i.getMeasuredHeight()));
            ew ewVar3 = this.f6627a;
            ewVar3.f6632c.b(ewVar3.f6637h);
        }
        this.f6627a.ac(1);
    }
}
