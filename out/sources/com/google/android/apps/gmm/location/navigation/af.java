package com.google.android.apps.gmm.location.navigation;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class af extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f2456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ak f2457b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(ak akVar, Handler handler, Context context) {
        super(handler);
        this.f2456a = context;
        this.f2457b = akVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z6) {
        onChange(z6, null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z6, Uri uri) {
        this.f2457b.C = l.a(this.f2456a);
    }
}
