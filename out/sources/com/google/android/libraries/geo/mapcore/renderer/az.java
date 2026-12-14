package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4580b;

    public az(boolean z6) {
        this.f4579a = true != z6 ? -1L : -2L;
        this.f4580b = true != z6 ? -2L : -1L;
    }

    public final float a(long j7) {
        long j8 = this.f4579a;
        return Math.max(Math.min(1.0f, (j7 - j8) / (this.f4580b - j8)), 0.0f);
    }

    public final void b(long j7, long j8) {
        long j9 = this.f4579a;
        if (j9 >= 0) {
            long j10 = this.f4580b;
            if (j10 >= 0 && j10 >= j9) {
                return;
            }
        }
        long jMax = j7 - Math.max(j9 - j7, 0L);
        this.f4579a = jMax;
        this.f4580b = jMax + j8;
    }

    public final boolean c(long j7) {
        return j7 >= this.f4579a && j7 >= this.f4580b;
    }
}
