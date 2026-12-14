package com.google.android.libraries.navigation.internal.aaf;

import android.view.View;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class ih implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f6987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f6988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public cd f6989d;

    @VisibleForTesting
    public ih(View view, View view2, View view3) {
        this.f6988c = view;
        this.f6986a = view2;
        this.f6987b = view3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        cd cdVar = this.f6989d;
        if (cdVar == null) {
            return;
        }
        if (view == this.f6986a) {
            cdVar.f6393a.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.ZOOM_IN_BUTTON_CLICK);
            cdVar.f6393a.f6411a.x(1.0f);
        } else if (view == this.f6987b) {
            cdVar.f6393a.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.ZOOM_OUT_BUTTON_CLICK);
            cdVar.f6393a.f6411a.x(-1.0f);
        }
    }
}
