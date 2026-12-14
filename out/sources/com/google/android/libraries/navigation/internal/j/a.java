package com.google.android.libraries.navigation.internal.j;

import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Interpolator f26773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Interpolator f26774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Interpolator f26775c;

    static {
        PathInterpolatorCompat.create(0.25f, 0.0f, 0.0f, 1.0f);
        f26773a = PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f);
        f26774b = PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f);
        f26775c = PathInterpolatorCompat.create(0.4f, 0.0f, 1.0f, 1.0f);
    }
}
