package com.google.android.libraries.navigation.internal.mm;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
final class b implements Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f28938a;

    public b(c cVar) {
        this.f28938a = cVar;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.f28938a.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j7) {
        this.f28938a.scheduleSelf(runnable, j7);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.f28938a.unscheduleSelf(runnable);
    }
}
