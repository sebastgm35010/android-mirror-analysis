package com.google.android.libraries.geo.mapcore.internal.store.diskcache;

import androidx.core.internal.view.SupportMenu;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4217a;

    public d() {
        super("Failed to create sqlite disk cache directory");
        this.f4217a = 0;
    }

    public d(Throwable th) {
        int i7;
        super(th);
        int i8 = 0;
        if ((th instanceof com.google.android.apps.gmm.jni.util.c) && (i7 = ((com.google.android.apps.gmm.jni.util.c) th).f2424b) >= 65536 && i7 < 81920) {
            i8 = i7 + SupportMenu.CATEGORY_MASK;
        }
        this.f4217a = i8;
    }
}
