package com.google.android.apps.gmm.base.views.core;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ExpandableTextView f2309a;

    public a(ExpandableTextView expandableTextView) {
        this.f2309a = expandableTextView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ExpandableTextView expandableTextView = this.f2309a;
        expandableTextView.setExpanded$ar$ds(!expandableTextView.f2306b);
    }
}
