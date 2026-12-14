package com.mapbox.navigation.ui.speedlimit;

import android.content.Context;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.formatter.DistanceFormatterOptions;
import com.mapbox.navigation.ui.speedlimit.model.MapboxSpeedInfoOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/SpeedInfoConfig;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "distanceFormatterOptions", "Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "getDistanceFormatterOptions", "()Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "setDistanceFormatterOptions", "(Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;)V", "speedInfoOptions", "Lcom/mapbox/navigation/ui/speedlimit/model/MapboxSpeedInfoOptions;", "getSpeedInfoOptions", "()Lcom/mapbox/navigation/ui/speedlimit/model/MapboxSpeedInfoOptions;", "setSpeedInfoOptions", "(Lcom/mapbox/navigation/ui/speedlimit/model/MapboxSpeedInfoOptions;)V", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class SpeedInfoConfig {

    @NotNull
    private DistanceFormatterOptions distanceFormatterOptions;

    @NotNull
    private MapboxSpeedInfoOptions speedInfoOptions;

    public SpeedInfoConfig(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.speedInfoOptions = new MapboxSpeedInfoOptions.Builder().build();
        this.distanceFormatterOptions = new DistanceFormatterOptions.Builder(context).build();
    }

    @NotNull
    public final DistanceFormatterOptions getDistanceFormatterOptions() {
        return this.distanceFormatterOptions;
    }

    @NotNull
    public final MapboxSpeedInfoOptions getSpeedInfoOptions() {
        return this.speedInfoOptions;
    }

    public final void setDistanceFormatterOptions(@NotNull DistanceFormatterOptions distanceFormatterOptions) {
        Intrinsics.j(distanceFormatterOptions, "<set-?>");
        this.distanceFormatterOptions = distanceFormatterOptions;
    }

    public final void setSpeedInfoOptions(@NotNull MapboxSpeedInfoOptions mapboxSpeedInfoOptions) {
        Intrinsics.j(mapboxSpeedInfoOptions, "<set-?>");
        this.speedInfoOptions = mapboxSpeedInfoOptions;
    }
}
