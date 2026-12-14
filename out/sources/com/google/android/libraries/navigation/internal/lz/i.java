package com.google.android.libraries.navigation.internal.lz;

import android.database.ContentObserver;

/* JADX INFO: loaded from: classes4.dex */
final class i extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f28652a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar) {
        super(null);
        this.f28652a = mVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z6) {
        this.f28652a.f28653a.set(true);
    }
}
