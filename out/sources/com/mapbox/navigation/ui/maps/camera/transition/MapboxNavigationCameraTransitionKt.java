package com.mapbox.navigation.ui.maps.camera.transition;

import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0006\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"LINEAR_ANIMATION_DURATION", "", "LINEAR_INTERPOLATOR", "Landroid/view/animation/Interpolator;", "kotlin.jvm.PlatformType", "MAXIMUM_LOW_TO_HIGH_DURATION", "SLOW_OUT_SLOW_IN_INTERPOLATOR", "libnavui-maps_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationCameraTransitionKt {
    private static final long LINEAR_ANIMATION_DURATION = 1000;
    private static final long MAXIMUM_LOW_TO_HIGH_DURATION = 3000;
    private static final Interpolator LINEAR_INTERPOLATOR = PathInterpolatorCompat.create(0.0f, 0.0f, 1.0f, 1.0f);
    private static final Interpolator SLOW_OUT_SLOW_IN_INTERPOLATOR = PathInterpolatorCompat.create(0.4f, 0.0f, 0.4f, 1.0f);
}
