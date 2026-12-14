package com.mapbox.maps.plugin;

import android.content.Context;
import android.net.Uri;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.attribution.AttributionParser;
import com.mapbox.maps.module.MapTelemetry;
import com.mapbox.maps.plugin.attribution.Attribution;
import com.mapbox.maps.plugin.attribution.AttributionParserConfig;
import com.mapbox.maps.plugin.delegates.MapAttributionDelegate;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/maps/plugin/MapAttributionDelegateImpl;", "Lcom/mapbox/maps/plugin/delegates/MapAttributionDelegate;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "mapTelemetry", "Lcom/mapbox/maps/module/MapTelemetry;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/maps/module/MapTelemetry;)V", "buildMapBoxFeedbackUrl", "", "context", "Landroid/content/Context;", "parseAttributions", "", "Lcom/mapbox/maps/plugin/attribution/Attribution;", "config", "Lcom/mapbox/maps/plugin/attribution/AttributionParserConfig;", "telemetry", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapAttributionDelegateImpl implements MapAttributionDelegate {

    @NotNull
    private static final String MAP_FEEDBACK_STYLE_URI_REGEX = "^(.*://[^:^/]*)/(.*)/(.*)";

    @NotNull
    private static final String MAP_FEEDBACK_URL = "https://apps.mapbox.com/feedback";

    @NotNull
    private static final String NULL_STRING = "null";

    @NotNull
    private final MapTelemetry mapTelemetry;

    @NotNull
    private final MapboxMap mapboxMap;

    public MapAttributionDelegateImpl(@NotNull MapboxMap mapboxMap, @NotNull MapTelemetry mapTelemetry) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(mapTelemetry, "mapTelemetry");
        this.mapboxMap = mapboxMap;
        this.mapTelemetry = mapTelemetry;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapAttributionDelegate
    @NotNull
    public String buildMapBoxFeedbackUrl(@NotNull Context context) {
        Intrinsics.j(context, "context");
        Uri.Builder builderBuildUpon = Uri.parse(MAP_FEEDBACK_URL).buildUpon();
        CameraState cameraState = this.mapboxMap.getCameraState();
        Point center = cameraState.getCenter();
        if (center != null) {
            StringBuilder sb = new StringBuilder();
            sb.append('/');
            sb.append(center.longitude());
            sb.append('/');
            sb.append(center.latitude());
            sb.append('/');
            sb.append(cameraState.getZoom());
            sb.append('/');
            sb.append(cameraState.getBearing());
            sb.append('/');
            sb.append(cameraState.getPitch());
            builderBuildUpon.encodedFragment(sb.toString());
        }
        String packageName = context.getApplicationContext().getPackageName();
        if (packageName != null) {
            builderBuildUpon.appendQueryParameter("referrer", packageName);
        }
        builderBuildUpon.appendQueryParameter(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM, this.mapboxMap.getResourceOptions().getAccessToken());
        Style style = this.mapboxMap.getStyle();
        if (style != null) {
            Pattern patternCompile = Pattern.compile(MAP_FEEDBACK_STYLE_URI_REGEX);
            Intrinsics.i(patternCompile, "compile(MAP_FEEDBACK_STYLE_URI_REGEX)");
            Matcher matcher = patternCompile.matcher(style.getStyleURI());
            Intrinsics.i(matcher, "pattern.matcher(it.styleURI)");
            if (matcher.find()) {
                String strGroup = matcher.group(2);
                Intrinsics.i(strGroup, "matcher.group(2)");
                String strGroup2 = matcher.group(3);
                Intrinsics.i(strGroup2, "matcher.group(3)");
                builderBuildUpon.appendQueryParameter("owner", strGroup).appendQueryParameter("id", strGroup2);
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.i(string, "builder.build().toString()");
        return string;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapAttributionDelegate
    @NotNull
    public List<Attribution> parseAttributions(@NotNull Context context, @NotNull AttributionParserConfig config) {
        Intrinsics.j(context, "context");
        Intrinsics.j(config, "config");
        Style style = this.mapboxMap.getStyle();
        if (style == null) {
            return f.k();
        }
        List<String> styleSourcesAttribution = style.getStyleSourcesAttribution();
        ArrayList arrayList = new ArrayList();
        for (Object obj : styleSourcesAttribution) {
            String str = (String) obj;
            if (str.length() > 0 && !Intrinsics.e(str, "null")) {
                arrayList.add(obj);
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        return CollectionsKt___CollectionsKt.S0(new AttributionParser.Options(context).withCopyrightSign(config.getWithCopyrightSign()).withImproveMap(config.getWithImproveMap()).withTelemetryAttribution(config.getWithTelemetryAttribution()).withMapboxAttribution(config.getWithMapboxAttribution()).withMapboxPrivacyPolicy(config.getWithMapboxPrivacyPolicy()).withAttributionData((String[]) Arrays.copyOf(strArr, strArr.length)).build().getAttributions());
    }

    @Override // com.mapbox.maps.plugin.delegates.MapAttributionDelegate
    @NotNull
    /* JADX INFO: renamed from: telemetry, reason: from getter */
    public MapTelemetry getMapTelemetry() {
        return this.mapTelemetry;
    }
}
