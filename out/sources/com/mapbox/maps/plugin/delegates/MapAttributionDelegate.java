package com.mapbox.maps.plugin.delegates;

import android.content.Context;
import com.mapbox.maps.module.MapTelemetry;
import com.mapbox.maps.plugin.attribution.Attribution;
import com.mapbox.maps.plugin.attribution.AttributionParserConfig;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lcom/mapbox/maps/plugin/delegates/MapAttributionDelegate;", "", "buildMapBoxFeedbackUrl", "", "context", "Landroid/content/Context;", "parseAttributions", "", "Lcom/mapbox/maps/plugin/attribution/Attribution;", "config", "Lcom/mapbox/maps/plugin/attribution/AttributionParserConfig;", "telemetry", "Lcom/mapbox/maps/module/MapTelemetry;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapAttributionDelegate {
    @NotNull
    String buildMapBoxFeedbackUrl(@NotNull Context context);

    @NotNull
    List<Attribution> parseAttributions(@NotNull Context context, @NotNull AttributionParserConfig config);

    @NotNull
    MapTelemetry telemetry();
}
