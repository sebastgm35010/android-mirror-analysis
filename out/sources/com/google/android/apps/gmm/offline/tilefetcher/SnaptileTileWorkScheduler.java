package com.google.android.apps.gmm.offline.tilefetcher;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.apps.gmm.offline.routing.NativeCapableSnaptileProvider;
import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.internal.io.n;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class SnaptileTileWorkScheduler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2741a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bl f2742b;

    static {
        NativeHelper.c();
        nativeInitClass();
    }

    public SnaptileTileWorkScheduler(bl blVar) {
        this.f2742b = blVar;
    }

    public static native void nativeEndRoadGraphTileWork(long j7);

    private static native boolean nativeInitClass();

    @UsedByNative
    public void scheduleEndRoadGraphTileWork(final Object obj, long j7) {
        n.a(this.f2742b.schedule(new Runnable() { // from class: com.google.android.apps.gmm.offline.tilefetcher.h
            @Override // java.lang.Runnable
            public final void run() {
                int i7 = SnaptileTileWorkScheduler.f2741a;
                SnaptileTileWorkScheduler.nativeEndRoadGraphTileWork(((NativeCapableSnaptileProvider) obj).a());
            }
        }, j7, TimeUnit.MILLISECONDS), this.f2742b);
    }
}
