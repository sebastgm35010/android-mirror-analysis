package com.google.android.libraries.navigation.internal.r;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class aa implements com.google.android.libraries.navigation.internal.mk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f33928a = false;

    public aa(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.mk.c
    public final void a(View view, boolean z6) {
        view.animate().alpha(1.0f).setInterpolator(com.google.android.libraries.navigation.internal.j.a.f26773a).setDuration(250L).setStartDelay(0L).setListener(new z(view, 1.0f)).start();
    }
}
