package com.google.android.libraries.navigation.internal.ip;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26689a;

    public w(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f26689a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ScheduledExecutorService a() {
        bl blVar = (bl) ((com.google.android.libraries.navigation.internal.io.ai) this.f26689a.a()).a(ap.MEMORY_MONITOR);
        com.google.android.libraries.navigation.internal.ael.j.d(blVar);
        return blVar;
    }
}
