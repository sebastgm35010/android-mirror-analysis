package com.google.android.libraries.navigation.internal.lg;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f28292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f28293b;

    public e(Context context, Intent intent) {
        this.f28292a = context;
        this.f28293b = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f28292a.startActivity(this.f28293b);
        } catch (ActivityNotFoundException unused) {
        }
    }
}
