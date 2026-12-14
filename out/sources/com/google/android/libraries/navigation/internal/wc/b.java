package com.google.android.libraries.navigation.internal.wc;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.libraries.navigation.internal.wb.b {
    public b() {
        super((ThreadFactory) null, 750);
    }

    @Override // com.google.android.libraries.navigation.internal.wb.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final synchronized com.google.android.libraries.navigation.internal.wa.b a() {
        return com.google.android.libraries.navigation.internal.wa.b.c();
    }

    public b(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService, 750);
    }
}
