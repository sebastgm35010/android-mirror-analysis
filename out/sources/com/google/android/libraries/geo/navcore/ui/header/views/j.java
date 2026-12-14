package com.google.android.libraries.geo.navcore.ui.header.views;

/* JADX INFO: loaded from: classes4.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ StepCueView f5489a;

    public j(StepCueView stepCueView) {
        this.f5489a = stepCueView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5489a.b();
    }
}
