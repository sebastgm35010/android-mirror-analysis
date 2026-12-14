package com.google.android.libraries.navigation.internal.aaf;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes4.dex */
final class dd implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ de f6498a;

    public dd(de deVar) {
        this.f6498a = deVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
        this.f6498a.f6499a.c(i7);
    }
}
