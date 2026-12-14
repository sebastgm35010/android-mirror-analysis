package com.google.android.libraries.navigation.internal.dx;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes4.dex */
final class f implements TimeInterpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f7) {
        return f7 < 0.25f ? 1.0f - (f7 / 0.25f) : k.f23250d.getInterpolation((f7 - 0.25f) / 0.75f);
    }
}
