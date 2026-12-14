package com.mapbox.maps.plugin.locationcomponent;

import android.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J1\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00020\u0005\"\u00020\u00062\u001b\b\u0002\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0002\b\nH&J!\u0010\u000b\u001a\u00020\u00032\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0002\b\nH&¨\u0006\f"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/LocationConsumer2;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationConsumer;", "onAccuracyRadiusUpdated", "", "radius", "", "", "options", "Lkotlin/Function1;", "Landroid/animation/ValueAnimator;", "Lkotlin/ExtensionFunctionType;", "onPuckAccuracyRadiusAnimatorDefaultOptionsUpdated", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LocationConsumer2 extends LocationConsumer {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void onAccuracyRadiusUpdated$default(LocationConsumer2 locationConsumer2, double[] dArr, Function1 function1, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAccuracyRadiusUpdated");
            }
            if ((i7 & 2) != 0) {
                function1 = null;
            }
            locationConsumer2.onAccuracyRadiusUpdated(dArr, function1);
        }
    }

    void onAccuracyRadiusUpdated(@NotNull double[] radius, @Nullable Function1<? super ValueAnimator, Unit> options);

    void onPuckAccuracyRadiusAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options);
}
