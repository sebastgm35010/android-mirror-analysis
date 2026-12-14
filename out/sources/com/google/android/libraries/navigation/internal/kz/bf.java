package com.google.android.libraries.navigation.internal.kz;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class bf {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static bf f28156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final bg f28157c = new bg(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public bg f28158a;

    private bf() {
    }

    public static synchronized bf a() {
        try {
            if (f28156b == null) {
                f28156b = new bf();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f28156b;
    }

    @VisibleForTesting
    public final synchronized void b(@Nullable bg bgVar) {
        try {
            if (bgVar == null) {
                this.f28158a = f28157c;
                return;
            }
            bg bgVar2 = this.f28158a;
            if (bgVar2 != null) {
                if (bgVar2.f28159a >= bgVar.f28159a) {
                    return;
                }
            }
            this.f28158a = bgVar;
        } catch (Throwable th) {
            throw th;
        }
    }
}
