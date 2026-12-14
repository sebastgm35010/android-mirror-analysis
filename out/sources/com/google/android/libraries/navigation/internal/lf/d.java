package com.google.android.libraries.navigation.internal.lf;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f28278a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private c f28279b = null;

    public static c b(Context context) {
        return f28278a.a(context);
    }

    @VisibleForTesting
    public final synchronized c a(Context context) {
        try {
            if (this.f28279b == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f28279b = new c(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f28279b;
    }
}
