package com.mapbox.maps.extension.localization;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.StyleObjectInfo;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.StylePropertyValueKind;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a\"\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a0\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0002\u001a(\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"EXPRESSION_ABBR_REGEX", "Lkotlin/text/Regex;", "EXPRESSION_REGEX", "SOURCE", "", "STREET_V7", "STREET_V8", "SYMBOL", "TAG", "TEXT_FIELD", "TYPE", "URL", "VECTOR", "adaptLocaleToV8orV7IfNeeded", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/extension/style/StyleInterface;", "sourceId", "locale", "Ljava/util/Locale;", "localizeTextFieldExpression", "", "layerId", "convertedLocale", "filterSymbolLayers", "", "setMapLanguage", "layerIds", "", "extension-localization_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LocalizationKt {

    @NotNull
    private static final String SOURCE = "source";

    @NotNull
    private static final String STREET_V7 = "mapbox.mapbox-streets-v7";

    @NotNull
    private static final String STREET_V8 = "mapbox.mapbox-streets-v8";

    @NotNull
    private static final String SYMBOL = "symbol";

    @NotNull
    private static final String TAG = "LocalizationPluginImpl";

    @NotNull
    private static final String TEXT_FIELD = "text-field";

    @NotNull
    private static final String TYPE = "type";

    @NotNull
    private static final String URL = "url";

    @NotNull
    private static final String VECTOR = "vector";

    @NotNull
    private static final Regex EXPRESSION_REGEX = new Regex("\\[\"get\",\\s*\"(name_.{2,7})\"\\]");

    @NotNull
    private static final Regex EXPRESSION_ABBR_REGEX = new Regex("\\[\"get\",\\s*\"abbr\"\\]");

    private static final String adaptLocaleToV8orV7IfNeeded(StyleInterface styleInterface, String str, Locale locale) {
        Object contents = styleInterface.getStyleSourceProperty(str, "type").getValue().getContents();
        if (!Intrinsics.e(contents instanceof String ? (String) contents : null, VECTOR)) {
            return null;
        }
        Object contents2 = styleInterface.getStyleSourceProperty(str, "url").getValue().getContents();
        String str2 = contents2 instanceof String ? (String) contents2 : null;
        if (str2 == null) {
            return null;
        }
        if (StringsKt__StringsKt.N(str2, STREET_V8, false, 2, null)) {
            return SupportedLanguagesKt.getLanguageNameV8(locale);
        }
        if (StringsKt__StringsKt.N(str2, STREET_V7, false, 2, null)) {
            return SupportedLanguagesKt.getLanguageNameV7(locale);
        }
        return null;
    }

    private static final void localizeTextFieldExpression(StyleInterface styleInterface, String str, Locale locale, String str2, boolean z6) {
        if (z6) {
            Object contents = styleInterface.getStyleLayerProperty(str, "type").getValue().getContents();
            if (!Intrinsics.e(contents instanceof String ? (String) contents : null, SYMBOL)) {
                return;
            }
        }
        StylePropertyValue styleLayerProperty = styleInterface.getStyleLayerProperty(str, "text-field");
        Intrinsics.i(styleLayerProperty, "style.getStyleLayerProperty(layerId, TEXT_FIELD)");
        if (styleLayerProperty.getKind() != StylePropertyValueKind.EXPRESSION) {
            return;
        }
        String json = styleLayerProperty.getValue().toJson();
        Intrinsics.i(json, "textFieldProperty.value.toJson()");
        Object contents2 = styleInterface.getStyleLayerProperty(str, SOURCE).getValue().getContents();
        String str3 = contents2 instanceof String ? (String) contents2 : null;
        if (str3 == null) {
            str3 = "";
        }
        String strAdaptLocaleToV8orV7IfNeeded = adaptLocaleToV8orV7IfNeeded(styleInterface, str3, locale);
        if (strAdaptLocaleToV8orV7IfNeeded != null) {
            str2 = strAdaptLocaleToV8orV7IfNeeded;
        }
        String json2 = ExpressionDslKt.get(str2).toJson();
        Intrinsics.i(json2, "get(adaptedLocale).toJson()");
        String strE = EXPRESSION_ABBR_REGEX.e(EXPRESSION_REGEX.e(json, json2), json2);
        Expected<String, Value> expectedFromJson = Value.fromJson(strE);
        Intrinsics.i(expectedFromJson, "fromJson(localizedTextFieldExpressionAsJson)");
        Value value = expectedFromJson.getValue();
        if ((value != null ? styleInterface.setStyleLayerProperty(str, "text-field", value) : null) == null) {
            MapboxLogger.logE(TAG, "An error " + ((Object) expectedFromJson.getError()) + " occurred when converting " + strE + " to a Value!");
        }
    }

    public static final void setMapLanguage(@NotNull Locale locale, @NotNull StyleInterface style, @Nullable List<String> list) {
        Unit unit;
        Intrinsics.j(locale, "locale");
        Intrinsics.j(style, "style");
        String strS = Intrinsics.s("name_", locale.getLanguage());
        if (!SupportedLanguagesKt.isSupportedLanguage(strS)) {
            MapboxLogger.logE(TAG, "Locale: " + locale + " is not supported.");
            return;
        }
        if (list == null) {
            unit = null;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                localizeTextFieldExpression(style, (String) it.next(), locale, strS, true);
            }
            unit = Unit.f48771a;
        }
        if (unit == null) {
            List<StyleObjectInfo> styleLayers = style.getStyleLayers();
            Intrinsics.i(styleLayers, "style.styleLayers");
            for (StyleObjectInfo styleObjectInfo : styleLayers) {
                if (Intrinsics.e(styleObjectInfo.getType(), SYMBOL)) {
                    String id = styleObjectInfo.getId();
                    Intrinsics.i(id, "layer.id");
                    localizeTextFieldExpression(style, id, locale, strS, false);
                }
            }
        }
    }
}
