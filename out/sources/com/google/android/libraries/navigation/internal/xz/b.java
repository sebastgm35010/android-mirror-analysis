package com.google.android.libraries.navigation.internal.xz;

import android.os.SystemClock;
import com.google.android.libraries.navigation.internal.ya.bz;

/* JADX INFO: loaded from: classes4.dex */
final class b extends bz {
    @Override // com.google.android.libraries.navigation.internal.ya.bz
    public final long a() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
