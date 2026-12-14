package com.google.android.libraries.navigation.internal.io;

import android.os.Handler;
import android.os.Looper;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Looper f26559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f26560g;

    /* JADX WARN: Illegal instructions before constructor call */
    public aa(Looper looper, ap apVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        String str = apVar.M;
        apVar.b();
        super(str, apVar.a(), bVar, null);
        this.f26559f = looper;
        this.f26560g = new Handler(looper);
    }

    @Override // com.google.android.libraries.navigation.internal.io.b
    protected final void h(b.a aVar) {
        this.f26560g.postDelayed(aVar, aVar.getDelay(TimeUnit.MILLISECONDS));
    }

    @Override // com.google.android.libraries.navigation.internal.io.b
    public final void j() {
        ar.k(this.f26559f != Looper.getMainLooper());
        this.f26560g.post(com.google.android.libraries.navigation.internal.xw.f.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.io.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f26657a.i();
            }
        }));
        this.f26559f.quitSafely();
    }
}
