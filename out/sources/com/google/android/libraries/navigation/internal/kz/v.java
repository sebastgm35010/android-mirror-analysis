package com.google.android.libraries.navigation.internal.kz;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f28232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f28233b;

    public v(Intent intent, Activity activity) {
        this.f28232a = intent;
        this.f28233b = activity;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.w
    public final void a() {
        Intent intent = this.f28232a;
        if (intent != null) {
            this.f28233b.startActivityForResult(intent, 2);
        }
    }
}
