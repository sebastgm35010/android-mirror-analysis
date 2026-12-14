package com.carbit.map.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.enums.MapStyle;
import com.carbit.map.sdk.enums.OsmLanguage;
import com.carbit.map.sdk.enums.OsmMapStyle;
import com.carbit.map.sdk.enums.SkinType;
import com.carbit.map.server.MapResourceUtil;
import com.carbit.map.server.MapResourceUtilKt;
import com.carbit.map.server.MbtilesInfo;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.badge.BadgeDrawable;
import com.mapbox.maps.CameraBoundsOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.StyleObjectInfo;
import com.mapbox.maps.extension.localization.SupportedLanguagesKt;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.Layer;
import com.mapbox.maps.extension.style.layers.LayerUtils;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayer;
import com.mapbox.maps.plugin.attribution.AttributionPluginImplKt;
import com.mapbox.maps.plugin.compass.CompassViewPluginKt;
import com.mapbox.maps.plugin.gestures.GesturesUtils;
import com.mapbox.maps.plugin.logo.LogoUtils;
import com.mapbox.maps.plugin.scalebar.ScaleBarUtils;
import com.mapbox.search.result.SearchAddress;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.m;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001a\u0014\u0010\u0006\u001a\u00020\u0004*\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a\n\u0010\t\u001a\u00020\u0004*\u00020\u0005\u001aQ\u0010\n\u001a\u00020\u0004*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014\u001aE\u0010\u0018\u001a\u00020\u0004*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00192%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014\u001a\u0012\u0010\u001a\u001a\u00020\u0004*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0001\u001a\n\u0010\u001d\u001a\u00020\u0001*\u00020\u001e¨\u0006\u001f"}, d2 = {"getOsmLanguage", "", "Ljava/util/Locale;", "initPreviewSettings", "", "Lcom/mapbox/maps/MapView;", "initSettings", "inoperable", "", "initViewSettings", "loadMyStyle", "Lcom/mapbox/maps/MapboxMap;", "context", "Landroid/content/Context;", TtmlNode.TAG_STYLE, "Lcom/carbit/map/sdk/enums/MapStyle;", "is3d", "skinType", "Lcom/carbit/map/sdk/enums/SkinType;", "onStyleLoaded", "Lkotlin/Function1;", "Lcom/mapbox/maps/Style;", "Lkotlin/ParameterName;", "name", "loadOfflineStyle", "Lcom/carbit/map/sdk/enums/OsmMapStyle;", "localizeOsmLanguage", "Lcom/mapbox/maps/extension/style/StyleInterface;", "lang", "readToString", "Ljava/io/InputStream;", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapSettingUtilKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MapStyle.values().length];
            iArr[MapStyle.DEFAULT.ordinal()] = 1;
            iArr[MapStyle.BRIGHT.ordinal()] = 2;
            iArr[MapStyle.BLUE.ordinal()] = 3;
            iArr[MapStyle.GOLDEN.ordinal()] = 4;
            iArr[MapStyle.PINK.ordinal()] = 5;
            iArr[MapStyle.SATELLITE.ordinal()] = 6;
            iArr[MapStyle.OUTDOORS.ordinal()] = 7;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final String getOsmLanguage(@NotNull Locale locale) {
        Intrinsics.j(locale, "<this>");
        String language = locale.getLanguage();
        Intrinsics.i(language, "this.language");
        if (m.I(language, "zh", false, 2, null)) {
            return (Intrinsics.e(locale, Locale.TAIWAN) || Intrinsics.e(locale.getScript(), "Hant")) ? OsmLanguage.Chinese_T.getValue() : OsmLanguage.Chinese.getValue();
        }
        String language2 = locale.getLanguage();
        Intrinsics.i(language2, "this.language");
        return language2;
    }

    public static final void initPreviewSettings(@NotNull MapView mapView) {
        Intrinsics.j(mapView, "<this>");
        LogoUtils.getLogo(mapView).setEnabled(false);
        AttributionPluginImplKt.getAttribution(mapView).setEnabled(false);
        CompassViewPluginKt.getCompass(mapView).setEnabled(false);
        GesturesUtils.getGestures(mapView).setRotateEnabled(false);
        GesturesUtils.getGestures(mapView).setPitchEnabled(false);
        GesturesUtils.getGestures(mapView).setDoubleTapToZoomInEnabled(true);
        GesturesUtils.getGestures(mapView).setDoubleTouchToZoomOutEnabled(false);
        GesturesUtils.getGestures(mapView).setScrollEnabled(true);
        CompassViewPluginKt.getCompass(mapView).setEnabled(false);
        ScaleBarUtils.getScaleBar(mapView).setEnabled(false);
    }

    public static final void initSettings(@NotNull MapView mapView, boolean z6) {
        Intrinsics.j(mapView, "<this>");
        LogoUtils.getLogo(mapView).setPosition(BadgeDrawable.BOTTOM_END);
        LogoUtils.getLogo(mapView).setMarginRight(mapView.getContext().getResources().getDimension(R.dimen.dp_3));
        LogoUtils.getLogo(mapView).setMarginBottom(mapView.getContext().getResources().getDimension(R.dimen.dp_3));
        AttributionPluginImplKt.getAttribution(mapView).setEnabled(false);
        CompassViewPluginKt.getCompass(mapView).setEnabled(false);
        CompassViewPluginKt.getCompass(mapView).setFadeWhenFacingNorth(false);
        GesturesUtils.getGestures(mapView).setRotateEnabled(!z6);
        GesturesUtils.getGestures(mapView).setPitchEnabled(!z6);
        GesturesUtils.getGestures(mapView).setDoubleTapToZoomInEnabled(!z6);
        GesturesUtils.getGestures(mapView).setDoubleTouchToZoomOutEnabled(false);
        GesturesUtils.getGestures(mapView).setScrollEnabled(!z6);
        CompassViewPluginKt.getCompass(mapView).setEnabled(false);
        ScaleBarUtils.getScaleBar(mapView).setEnabled(false);
        MapboxMap mapboxMap = mapView.getMapboxMap();
        CameraBoundsOptions cameraBoundsOptionsBuild = new CameraBoundsOptions.Builder().minZoom(Double.valueOf(2.0d)).build();
        Intrinsics.i(cameraBoundsOptionsBuild, "Builder().minZoom(2.0).build()");
        mapboxMap.setBounds(cameraBoundsOptionsBuild);
    }

    public static /* synthetic */ void initSettings$default(MapView mapView, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        initSettings(mapView, z6);
    }

    public static final void initViewSettings(@NotNull MapView mapView) {
        Intrinsics.j(mapView, "<this>");
        LogoUtils.getLogo(mapView).setEnabled(false);
        AttributionPluginImplKt.getAttribution(mapView).setEnabled(false);
        CompassViewPluginKt.getCompass(mapView).setEnabled(false);
        GesturesUtils.getGestures(mapView).setRotateEnabled(false);
        GesturesUtils.getGestures(mapView).setPitchEnabled(false);
        GesturesUtils.getGestures(mapView).setDoubleTapToZoomInEnabled(false);
        GesturesUtils.getGestures(mapView).setDoubleTouchToZoomOutEnabled(false);
        GesturesUtils.getGestures(mapView).setScrollEnabled(false);
        CompassViewPluginKt.getCompass(mapView).setEnabled(false);
        ScaleBarUtils.getScaleBar(mapView).setEnabled(false);
        MapboxMap mapboxMap = mapView.getMapboxMap();
        CameraBoundsOptions cameraBoundsOptionsBuild = new CameraBoundsOptions.Builder().minZoom(Double.valueOf(2.0d)).build();
        Intrinsics.i(cameraBoundsOptionsBuild, "Builder().minZoom(2.0).build()");
        mapboxMap.setBounds(cameraBoundsOptionsBuild);
    }

    public static final void loadMyStyle(@NotNull MapboxMap mapboxMap, @NotNull Context context, @NotNull MapStyle style, boolean z6, @NotNull SkinType skinType, @Nullable Function1<? super Style, Unit> function1) {
        String str;
        Intrinsics.j(mapboxMap, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(style, "style");
        Intrinsics.j(skinType, "skinType");
        switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
                str = !CarbitMapSDK.INSTANCE.isDarkMode() ? "mapbox://styles/carbit/ckqurpt2p0xma17pn8kpwb7ja" : "mapbox://styles/carbit/ckphmfaac2t5y17qnbt11jkn7";
                break;
            case 2:
                str = "mapbox://styles/carbit/ckphoft2p0fh517qubq7urayj";
                break;
            case 3:
                str = "mapbox://styles/carbit/ckpgr10oi0hmw17ofp1mcd0ns";
                break;
            case 4:
                str = "mapbox://styles/carbit/ckporgx2t07z617mtx95rra9v";
                break;
            case 5:
                str = "mapbox://styles/carbit/ckpg9o8in0a5717s7tksdvlqc";
                break;
            case 6:
                str = "mapbox://styles/carbit/ckqurs00e04q517prrzr0v6td";
                break;
            case 7:
                str = "mapbox://styles/carbit/ckpf7a7g20yay17mwmx88486t";
                break;
            default:
                str = "";
                break;
        }
        Style style2 = mapboxMap.getStyle();
        if (TextUtils.equals(style2 == null ? null : style2.getStyleURI(), str)) {
            L.d(MapExtensionsKt.TAG, "style is same");
        } else {
            MapExtensionsKt.loadMyStyleUri(mapboxMap, context, str, z6, function1);
        }
    }

    public static /* synthetic */ void loadMyStyle$default(MapboxMap mapboxMap, Context context, MapStyle mapStyle, boolean z6, SkinType skinType, Function1 function1, int i7, Object obj) {
        if ((i7 & 16) != 0) {
            function1 = null;
        }
        loadMyStyle(mapboxMap, context, mapStyle, z6, skinType, function1);
    }

    public static final void loadOfflineStyle(@NotNull MapboxMap mapboxMap, @NotNull final Context context, @Nullable OsmMapStyle osmMapStyle, @Nullable final Function1<? super Style, Unit> function1) throws Throwable {
        Intrinsics.j(mapboxMap, "<this>");
        Intrinsics.j(context, "context");
        if (osmMapStyle == null) {
            MbtilesInfo info = MapResourceUtilKt.getInfo(MapResourceUtil.INSTANCE.getOsmFile());
            osmMapStyle = Intrinsics.e(info == null ? null : info.getCopyright(), "Carbit") ? OsmMapStyle.CARBIT : OsmMapStyle.DEFAULT;
        }
        InputStream inputStreamOpen = Utils.getApp().getAssets().open(osmMapStyle.getValue());
        Intrinsics.i(inputStreamOpen, "getApp().assets.open(offlineStyle.value)");
        mapboxMap.loadStyleJson(readToString(inputStreamOpen), new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.utils.g
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                MapSettingUtilKt.m1760loadOfflineStyle$lambda0(context, function1, style);
            }
        });
    }

    public static /* synthetic */ void loadOfflineStyle$default(MapboxMap mapboxMap, Context context, OsmMapStyle osmMapStyle, Function1 function1, int i7, Object obj) throws Throwable {
        if ((i7 & 2) != 0) {
            osmMapStyle = null;
        }
        if ((i7 & 4) != 0) {
            function1 = null;
        }
        loadOfflineStyle(mapboxMap, context, osmMapStyle, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadOfflineStyle$lambda-0, reason: not valid java name */
    public static final void m1760loadOfflineStyle$lambda0(Context context, Function1 function1, Style it) {
        Intrinsics.j(context, "$context");
        Intrinsics.j(it, "it");
        Locale locale = context.getResources().getConfiguration().locale;
        Intrinsics.i(locale, "locale");
        localizeOsmLanguage(it, getOsmLanguage(locale));
        MapExtensionsKt.removeBuilding(it);
        MapExtensionsKt.removeDefaultTrackRoute(it);
        MapExtensionsKt.loadPointImages(it, context);
        MapExtensionsKt.loadTrackDefaultImages(it, context);
        if (function1 == null) {
            return;
        }
        function1.invoke(it);
    }

    public static final void localizeOsmLanguage(@NotNull StyleInterface styleInterface, @NotNull String lang) {
        String json;
        Expression textFieldAsExpression;
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(lang, "lang");
        OsmLanguage[] osmLanguageArrValues = OsmLanguage.values();
        ArrayList arrayList = new ArrayList(osmLanguageArrValues.length);
        int length = osmLanguageArrValues.length;
        int i7 = 0;
        while (i7 < length) {
            OsmLanguage osmLanguage = osmLanguageArrValues[i7];
            i7++;
            arrayList.add(osmLanguage.getValue());
        }
        if (arrayList.contains(lang)) {
            String strS = Intrinsics.s("name_", lang);
            if (m.I(lang, "zh", false, 2, null)) {
                json = ExpressionDslKt.get(strS).toJson() + SearchAddress.SEPARATOR + ExpressionDslKt.get(SupportedLanguagesKt.NAME_ZH).toJson();
            } else {
                json = ExpressionDslKt.get(strS).toJson();
                Intrinsics.i(json, "{\n        get(convertedLocale).toJson()\n    }");
            }
            List<StyleObjectInfo> styleSources = styleInterface.getStyleSources();
            Intrinsics.i(styleSources, "this.styleSources");
            for (StyleObjectInfo styleObjectInfo : styleSources) {
                List<StyleObjectInfo> styleLayers = styleInterface.getStyleLayers();
                Intrinsics.i(styleLayers, "this.styleLayers");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : styleLayers) {
                    if (Intrinsics.e(((StyleObjectInfo) obj).getType(), "symbol")) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String id = ((StyleObjectInfo) it.next()).getId();
                    Intrinsics.i(id, "layer.id");
                    Layer layer = LayerUtils.getLayer(styleInterface, id);
                    if (!(layer instanceof SymbolLayer)) {
                        layer = null;
                    }
                    SymbolLayer symbolLayer = (SymbolLayer) layer;
                    if (symbolLayer == null) {
                        MapboxLogger.logE(LayerUtils.TAG, "Given layerId = " + id + " is not requested type in Layer");
                        symbolLayer = null;
                    }
                    if (symbolLayer != null && (textFieldAsExpression = symbolLayer.getTextFieldAsExpression()) != null) {
                        String json2 = textFieldAsExpression.toJson();
                        Intrinsics.i(json2, "textFieldExpression.toJson()");
                        symbolLayer.textField(Expression.INSTANCE.fromRaw(new Regex("\\[\"get\",\\s*\"abbr\"\\]").e(new Regex("\\[\"get\",\\s*\"(name_.{2,7})\"\\]").e(new Regex(",\\s*\\[\"get\",\\s*\"name_zh\"\\]").e(json2, ""), json), json)));
                    }
                }
            }
        }
    }

    @NotNull
    public static final String readToString(@NotNull InputStream inputStream) throws IOException {
        Intrinsics.j(inputStream, "<this>");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder("");
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                String string = sb.toString();
                Intrinsics.i(string, "total.toString()");
                return string;
            }
            sb.append(line);
            sb.append('\n');
        }
    }
}
