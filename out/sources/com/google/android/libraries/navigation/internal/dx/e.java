package com.google.android.libraries.navigation.internal.dx;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes4.dex */
final class e implements TimeInterpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f7) {
        return f7 < 0.25f ? 0.0f : 1.0f;
    }
}
