package com.google.android.libraries.navigation.internal.wt;

import java.io.Closeable;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Inflater f38911a = new Inflater(true);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f38911a.end();
    }
}
