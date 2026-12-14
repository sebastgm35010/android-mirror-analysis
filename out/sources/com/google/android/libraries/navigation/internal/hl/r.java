package com.google.android.libraries.navigation.internal.hl;

import com.google.android.libraries.navigation.internal.ze.by;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile by f25930a = new by();

    public r() {
        this.f25930a.d(Boolean.TRUE);
    }

    public final synchronized void a() {
        if (this.f25930a.isDone()) {
            return;
        }
        this.f25930a.d(Boolean.TRUE);
    }
}
