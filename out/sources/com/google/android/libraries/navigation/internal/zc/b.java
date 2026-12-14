package com.google.android.libraries.navigation.internal.zc;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.libraries.navigation.internal.yy.g;
import j$.time.Instant;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f42275a = 0;

    static {
        Instant.ofEpochMilli(Long.MAX_VALUE);
        Instant.ofEpochMilli(Long.MIN_VALUE);
        a(Long.MAX_VALUE);
        a(Long.MIN_VALUE);
        b(Long.MAX_VALUE);
        b(Long.MIN_VALUE);
        Instant.MIN.getEpochSecond();
        Instant.MAX.getEpochSecond();
    }

    public static void a(long j7) {
        Instant.ofEpochSecond(g.d(j7, 1000000L, RoundingMode.FLOOR), g.a(j7, PlaybackException.CUSTOM_ERROR_CODE_BASE) * 1000);
    }

    public static void b(long j7) {
        Instant.ofEpochSecond(g.d(j7, C.NANOS_PER_SECOND, RoundingMode.FLOOR), g.a(j7, 1000000000));
    }
}
