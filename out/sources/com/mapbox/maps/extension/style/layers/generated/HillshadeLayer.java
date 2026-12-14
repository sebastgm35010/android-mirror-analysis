package com.mapbox.maps.extension.style.layers.generated;

import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.UiThread;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.StyleManager;
import com.mapbox.maps.StyleManagerInterface;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.Layer;
import com.mapbox.maps.extension.style.layers.properties.PropertyValue;
import com.mapbox.maps.extension.style.layers.properties.generated.HillshadeIlluminationAnchor;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.types.StyleTransition;
import com.mapbox.maps.extension.style.utils.ColorUtils;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0001LB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\r\u0010D\u001a\u00020\u0004H\u0010¢\u0006\u0002\bEJ\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000fH\u0016J\u0012\u0010\u0007\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u000bH\u0016J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\u0012\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0013H\u0016J!\u0010\u0012\u001a\u00020\u00002\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0H¢\u0006\u0002\bKH\u0016J\u0010\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\u0010\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001c\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0013H\u0016J!\u0010\u001c\u001a\u00020\u00002\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0H¢\u0006\u0002\bKH\u0016J\u0010\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u000fH\u0016J\u0012\u0010\u001e\u001a\u00020\u00002\b\b\u0001\u0010\u001e\u001a\u00020\u000bH\u0016J\u0010\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0004H\u0016J\u0010\u0010$\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0013H\u0016J!\u0010$\u001a\u00020\u00002\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0H¢\u0006\u0002\bKH\u0016J\u0010\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u000fH\u0016J\u0010\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010,\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u000fH\u0016J\u0010\u0010,\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0017H\u0016J\u0010\u00100\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u000fH\u0016J\u0012\u00100\u001a\u00020\u00002\b\b\u0001\u00100\u001a\u00020\u000bH\u0016J\u0010\u00100\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0004H\u0016J\u0010\u00106\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0013H\u0016J!\u00106\u001a\u00020\u00002\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0H¢\u0006\u0002\bKH\u0016J\u0010\u00109\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u0017H\u0016J\u0010\u0010;\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u0017H\u0016J\u0010\u0010>\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0004H\u0016J\u0010\u0010@\u001a\u00020\u00002\u0006\u0010@\u001a\u00020AH\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\tR\u0013\u0010 \u001a\u0004\u0018\u00010\u000b8G¢\u0006\u0006\u001a\u0004\b!\u0010\rR\u0013\u0010\"\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b#\u0010\u0011R\u0013\u0010$\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b%\u0010\u0015R\u0013\u0010&\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0013\u0010*\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b+\u0010\u0011R\u0013\u0010,\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b-\u0010\u0019R\u0013\u0010.\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b/\u0010\u0011R\u0013\u00100\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b1\u0010\tR\u0013\u00102\u001a\u0004\u0018\u00010\u000b8G¢\u0006\u0006\u001a\u0004\b3\u0010\rR\u0013\u00104\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b5\u0010\u0011R\u0013\u00106\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b7\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\tR\u0016\u00109\u001a\u0004\u0018\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0019R\u0016\u0010;\u001a\u0004\u0018\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\tR\u0013\u0010>\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b?\u0010\tR\u0016\u0010@\u001a\u0004\u0018\u00010A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006M"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/HillshadeLayer;", "Lcom/mapbox/maps/extension/style/layers/generated/HillshadeLayerDsl;", "Lcom/mapbox/maps/extension/style/layers/Layer;", "layerId", "", "sourceId", "(Ljava/lang/String;Ljava/lang/String;)V", "hillshadeAccentColor", "getHillshadeAccentColor", "()Ljava/lang/String;", "hillshadeAccentColorAsColorInt", "", "getHillshadeAccentColorAsColorInt", "()Ljava/lang/Integer;", "hillshadeAccentColorAsExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "getHillshadeAccentColorAsExpression", "()Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "hillshadeAccentColorTransition", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", "getHillshadeAccentColorTransition", "()Lcom/mapbox/maps/extension/style/types/StyleTransition;", "hillshadeExaggeration", "", "getHillshadeExaggeration", "()Ljava/lang/Double;", "hillshadeExaggerationAsExpression", "getHillshadeExaggerationAsExpression", "hillshadeExaggerationTransition", "getHillshadeExaggerationTransition", "hillshadeHighlightColor", "getHillshadeHighlightColor", "hillshadeHighlightColorAsColorInt", "getHillshadeHighlightColorAsColorInt", "hillshadeHighlightColorAsExpression", "getHillshadeHighlightColorAsExpression", "hillshadeHighlightColorTransition", "getHillshadeHighlightColorTransition", "hillshadeIlluminationAnchor", "Lcom/mapbox/maps/extension/style/layers/properties/generated/HillshadeIlluminationAnchor;", "getHillshadeIlluminationAnchor", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/HillshadeIlluminationAnchor;", "hillshadeIlluminationAnchorAsExpression", "getHillshadeIlluminationAnchorAsExpression", "hillshadeIlluminationDirection", "getHillshadeIlluminationDirection", "hillshadeIlluminationDirectionAsExpression", "getHillshadeIlluminationDirectionAsExpression", "hillshadeShadowColor", "getHillshadeShadowColor", "hillshadeShadowColorAsColorInt", "getHillshadeShadowColorAsColorInt", "hillshadeShadowColorAsExpression", "getHillshadeShadowColorAsExpression", "hillshadeShadowColorTransition", "getHillshadeShadowColorTransition", "getLayerId", "maxZoom", "getMaxZoom", "minZoom", "getMinZoom", "getSourceId", "sourceLayer", "getSourceLayer", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "getVisibility", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "getType", "getType$extension_style_publicRelease", "options", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "Companion", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class HillshadeLayer extends Layer implements HillshadeLayerDsl {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String layerId;

    @NotNull
    private final String sourceId;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000eR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0006R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\b8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\nR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b \u0010\u000eR\u0013\u0010!\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0012R\u0013\u0010#\u001a\u0004\u0018\u00010$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0013\u0010'\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b(\u0010\u000eR\u0013\u0010)\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b*\u0010\u0016R\u0013\u0010+\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b,\u0010\u000eR\u0013\u0010-\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b.\u0010\u0006R\u0013\u0010/\u001a\u0004\u0018\u00010\b8G¢\u0006\u0006\u001a\u0004\b0\u0010\nR\u0013\u00101\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b2\u0010\u000eR\u0013\u00103\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b4\u0010\u0012R\u0013\u00105\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b6\u0010\u0016R\u0013\u00107\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b8\u0010\u0016R\u0013\u00109\u001a\u0004\u0018\u00010:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/HillshadeLayer$Companion;", "", "()V", "defaultHillshadeAccentColor", "", "getDefaultHillshadeAccentColor", "()Ljava/lang/String;", "defaultHillshadeAccentColorAsColorInt", "", "getDefaultHillshadeAccentColorAsColorInt", "()Ljava/lang/Integer;", "defaultHillshadeAccentColorAsExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "getDefaultHillshadeAccentColorAsExpression", "()Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "defaultHillshadeAccentColorTransition", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", "getDefaultHillshadeAccentColorTransition", "()Lcom/mapbox/maps/extension/style/types/StyleTransition;", "defaultHillshadeExaggeration", "", "getDefaultHillshadeExaggeration", "()Ljava/lang/Double;", "defaultHillshadeExaggerationAsExpression", "getDefaultHillshadeExaggerationAsExpression", "defaultHillshadeExaggerationTransition", "getDefaultHillshadeExaggerationTransition", "defaultHillshadeHighlightColor", "getDefaultHillshadeHighlightColor", "defaultHillshadeHighlightColorAsColorInt", "getDefaultHillshadeHighlightColorAsColorInt", "defaultHillshadeHighlightColorAsExpression", "getDefaultHillshadeHighlightColorAsExpression", "defaultHillshadeHighlightColorTransition", "getDefaultHillshadeHighlightColorTransition", "defaultHillshadeIlluminationAnchor", "Lcom/mapbox/maps/extension/style/layers/properties/generated/HillshadeIlluminationAnchor;", "getDefaultHillshadeIlluminationAnchor", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/HillshadeIlluminationAnchor;", "defaultHillshadeIlluminationAnchorAsExpression", "getDefaultHillshadeIlluminationAnchorAsExpression", "defaultHillshadeIlluminationDirection", "getDefaultHillshadeIlluminationDirection", "defaultHillshadeIlluminationDirectionAsExpression", "getDefaultHillshadeIlluminationDirectionAsExpression", "defaultHillshadeShadowColor", "getDefaultHillshadeShadowColor", "defaultHillshadeShadowColorAsColorInt", "getDefaultHillshadeShadowColorAsColorInt", "defaultHillshadeShadowColorAsExpression", "getDefaultHillshadeShadowColorAsExpression", "defaultHillshadeShadowColorTransition", "getDefaultHillshadeShadowColorTransition", "defaultMaxZoom", "getDefaultMaxZoom", "defaultMinZoom", "getDefaultMinZoom", "defaultVisibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "getDefaultVisibility", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final String getDefaultHillshadeAccentColor() {
            Expression defaultHillshadeAccentColorAsExpression = getDefaultHillshadeAccentColorAsExpression();
            if (defaultHillshadeAccentColorAsExpression == null) {
                return null;
            }
            return ColorUtils.INSTANCE.rgbaExpressionToColorString(defaultHillshadeAccentColorAsExpression);
        }

        @ColorInt
        @Nullable
        public final Integer getDefaultHillshadeAccentColorAsColorInt() {
            Expression defaultHillshadeAccentColorAsExpression = getDefaultHillshadeAccentColorAsExpression();
            if (defaultHillshadeAccentColorAsExpression == null) {
                return null;
            }
            return ColorUtils.INSTANCE.rgbaExpressionToColorInt(defaultHillshadeAccentColorAsExpression);
        }

        @Nullable
        public final Expression getDefaultHillshadeAccentColorAsExpression() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-accent-color");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…\"hillshade-accent-color\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            Expression expression = (Expression) objUnwrapToAny;
            if (expression == null) {
                return null;
            }
            return expression;
        }

        @Nullable
        public final StyleTransition getDefaultHillshadeAccentColorTransition() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-accent-color-transition");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…accent-color-transition\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (StyleTransition) objUnwrapToAny;
        }

        @Nullable
        public final Double getDefaultHillshadeExaggeration() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-exaggeration");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…\"hillshade-exaggeration\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Double) objUnwrapToAny;
        }

        @Nullable
        public final Expression getDefaultHillshadeExaggerationAsExpression() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-exaggeration");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…\"hillshade-exaggeration\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            Expression expression = (Expression) objUnwrapToAny;
            if (expression != null) {
                return expression;
            }
            Double defaultHillshadeExaggeration = getDefaultHillshadeExaggeration();
            if (defaultHillshadeExaggeration == null) {
                return null;
            }
            return Expression.INSTANCE.literal(defaultHillshadeExaggeration.doubleValue());
        }

        @Nullable
        public final StyleTransition getDefaultHillshadeExaggerationTransition() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-exaggeration-transition");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…exaggeration-transition\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (StyleTransition) objUnwrapToAny;
        }

        @Nullable
        public final String getDefaultHillshadeHighlightColor() {
            Expression defaultHillshadeHighlightColorAsExpression = getDefaultHillshadeHighlightColorAsExpression();
            if (defaultHillshadeHighlightColorAsExpression == null) {
                return null;
            }
            return ColorUtils.INSTANCE.rgbaExpressionToColorString(defaultHillshadeHighlightColorAsExpression);
        }

        @ColorInt
        @Nullable
        public final Integer getDefaultHillshadeHighlightColorAsColorInt() {
            Expression defaultHillshadeHighlightColorAsExpression = getDefaultHillshadeHighlightColorAsExpression();
            if (defaultHillshadeHighlightColorAsExpression == null) {
                return null;
            }
            return ColorUtils.INSTANCE.rgbaExpressionToColorInt(defaultHillshadeHighlightColorAsExpression);
        }

        @Nullable
        public final Expression getDefaultHillshadeHighlightColorAsExpression() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-highlight-color");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…llshade-highlight-color\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            Expression expression = (Expression) objUnwrapToAny;
            if (expression == null) {
                return null;
            }
            return expression;
        }

        @Nullable
        public final StyleTransition getDefaultHillshadeHighlightColorTransition() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-highlight-color-transition");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…hlight-color-transition\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (StyleTransition) objUnwrapToAny;
        }

        @Nullable
        public final HillshadeIlluminationAnchor getDefaultHillshadeIlluminationAnchor() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-illumination-anchor");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ade-illumination-anchor\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            String str = (String) objUnwrapToAny;
            if (str == null) {
                return null;
            }
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            return HillshadeIlluminationAnchor.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }

        @Nullable
        public final Expression getDefaultHillshadeIlluminationAnchorAsExpression() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-illumination-anchor");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ade-illumination-anchor\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            Expression expression = (Expression) objUnwrapToAny;
            if (expression != null) {
                return expression;
            }
            HillshadeIlluminationAnchor defaultHillshadeIlluminationAnchor = getDefaultHillshadeIlluminationAnchor();
            if (defaultHillshadeIlluminationAnchor == null) {
                return null;
            }
            return Expression.INSTANCE.literal(defaultHillshadeIlluminationAnchor.getValue());
        }

        @Nullable
        public final Double getDefaultHillshadeIlluminationDirection() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-illumination-direction");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…-illumination-direction\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Double) objUnwrapToAny;
        }

        @Nullable
        public final Expression getDefaultHillshadeIlluminationDirectionAsExpression() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-illumination-direction");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…-illumination-direction\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            Expression expression = (Expression) objUnwrapToAny;
            if (expression != null) {
                return expression;
            }
            Double defaultHillshadeIlluminationDirection = getDefaultHillshadeIlluminationDirection();
            if (defaultHillshadeIlluminationDirection == null) {
                return null;
            }
            return Expression.INSTANCE.literal(defaultHillshadeIlluminationDirection.doubleValue());
        }

        @Nullable
        public final String getDefaultHillshadeShadowColor() {
            Expression defaultHillshadeShadowColorAsExpression = getDefaultHillshadeShadowColorAsExpression();
            if (defaultHillshadeShadowColorAsExpression == null) {
                return null;
            }
            return ColorUtils.INSTANCE.rgbaExpressionToColorString(defaultHillshadeShadowColorAsExpression);
        }

        @ColorInt
        @Nullable
        public final Integer getDefaultHillshadeShadowColorAsColorInt() {
            Expression defaultHillshadeShadowColorAsExpression = getDefaultHillshadeShadowColorAsExpression();
            if (defaultHillshadeShadowColorAsExpression == null) {
                return null;
            }
            return ColorUtils.INSTANCE.rgbaExpressionToColorInt(defaultHillshadeShadowColorAsExpression);
        }

        @Nullable
        public final Expression getDefaultHillshadeShadowColorAsExpression() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-shadow-color");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…\"hillshade-shadow-color\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            Expression expression = (Expression) objUnwrapToAny;
            if (expression == null) {
                return null;
            }
            return expression;
        }

        @Nullable
        public final StyleTransition getDefaultHillshadeShadowColorTransition() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "hillshade-shadow-color-transition");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…shadow-color-transition\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (StyleTransition) objUnwrapToAny;
        }

        @Nullable
        public final Double getDefaultMaxZoom() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "maxzoom");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…e(\"hillshade\", \"maxzoom\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Double) objUnwrapToAny;
        }

        @Nullable
        public final Double getDefaultMinZoom() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "minzoom");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…e(\"hillshade\", \"minzoom\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Double) objUnwrapToAny;
        }

        @Nullable
        public final Visibility getDefaultVisibility() {
            Object objUnwrapToAny;
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("hillshade", "visibility");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…hillshade\", \"visibility\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerPropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            String str = (String) objUnwrapToAny;
            if (str == null) {
                return null;
            }
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            return Visibility.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }

        private Companion() {
        }
    }

    public HillshadeLayer(@NotNull String layerId, @NotNull String sourceId) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(sourceId, "sourceId");
        this.layerId = layerId;
        this.sourceId = sourceId;
        setInternalSourceId$extension_style_publicRelease(sourceId);
    }

    @Nullable
    public final String getHillshadeAccentColor() {
        Expression hillshadeAccentColorAsExpression = getHillshadeAccentColorAsExpression();
        if (hillshadeAccentColorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorString(hillshadeAccentColorAsExpression);
    }

    @ColorInt
    @Nullable
    public final Integer getHillshadeAccentColorAsColorInt() {
        Expression hillshadeAccentColorAsExpression = getHillshadeAccentColorAsExpression();
        if (hillshadeAccentColorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorInt(hillshadeAccentColorAsExpression);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0127 A[RETURN] */
    @Nullable
    public final Expression getHillshadeAccentColorAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-accent-color: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-accent-color");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleLayerProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleLayerProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return null;
                }
                return expression;
            }
            Value value3 = styleLayerProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-accent-color for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-accent-color"));
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return null;
        }
        return expression;
    }

    @Nullable
    public final StyleTransition getHillshadeAccentColorTransition() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-accent-color-transition: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-accent-color-transition");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-accent-color-transition for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-accent-color-transition"));
            objUnwrapToAny = null;
        }
        return (StyleTransition) objUnwrapToAny;
    }

    @Nullable
    public final Double getHillshadeExaggeration() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-exaggeration: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-exaggeration");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-exaggeration for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-exaggeration"));
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0126  */
    /* JADX WARN: Code duplicated, block: B:41:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x012d  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Nullable
    public final Expression getHillshadeExaggerationAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Double hillshadeExaggeration;
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-exaggeration: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-exaggeration");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleLayerProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleLayerProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return expression;
                }
                hillshadeExaggeration = getHillshadeExaggeration();
                if (hillshadeExaggeration == null) {
                    return null;
                }
                return Expression.INSTANCE.literal(hillshadeExaggeration.doubleValue());
            }
            Value value3 = styleLayerProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-exaggeration for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-exaggeration"));
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return expression;
        }
        hillshadeExaggeration = getHillshadeExaggeration();
        if (hillshadeExaggeration == null) {
            return null;
        }
        return Expression.INSTANCE.literal(hillshadeExaggeration.doubleValue());
    }

    @Nullable
    public final StyleTransition getHillshadeExaggerationTransition() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-exaggeration-transition: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-exaggeration-transition");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-exaggeration-transition for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-exaggeration-transition"));
            objUnwrapToAny = null;
        }
        return (StyleTransition) objUnwrapToAny;
    }

    @Nullable
    public final String getHillshadeHighlightColor() {
        Expression hillshadeHighlightColorAsExpression = getHillshadeHighlightColorAsExpression();
        if (hillshadeHighlightColorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorString(hillshadeHighlightColorAsExpression);
    }

    @ColorInt
    @Nullable
    public final Integer getHillshadeHighlightColorAsColorInt() {
        Expression hillshadeHighlightColorAsExpression = getHillshadeHighlightColorAsExpression();
        if (hillshadeHighlightColorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorInt(hillshadeHighlightColorAsExpression);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0127 A[RETURN] */
    @Nullable
    public final Expression getHillshadeHighlightColorAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-highlight-color: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-highlight-color");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleLayerProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleLayerProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return null;
                }
                return expression;
            }
            Value value3 = styleLayerProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-highlight-color for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-highlight-color"));
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return null;
        }
        return expression;
    }

    @Nullable
    public final StyleTransition getHillshadeHighlightColorTransition() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-highlight-color-transition: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-highlight-color-transition");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-highlight-color-transition for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-highlight-color-transition"));
            objUnwrapToAny = null;
        }
        return (StyleTransition) objUnwrapToAny;
    }

    @Nullable
    public final HillshadeIlluminationAnchor getHillshadeIlluminationAnchor() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-illumination-anchor: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-illumination-anchor");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-illumination-anchor for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-illumination-anchor"));
            objUnwrapToAny = null;
        }
        String str = (String) objUnwrapToAny;
        if (str == null) {
            return null;
        }
        Locale US = Locale.US;
        Intrinsics.i(US, "US");
        String upperCase = str.toUpperCase(US);
        Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        return HillshadeIlluminationAnchor.valueOf(m.D(upperCase, '-', '_', false, 4, null));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0126  */
    /* JADX WARN: Code duplicated, block: B:41:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x012d  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Nullable
    public final Expression getHillshadeIlluminationAnchorAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        HillshadeIlluminationAnchor hillshadeIlluminationAnchor;
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-illumination-anchor: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-illumination-anchor");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleLayerProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleLayerProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return expression;
                }
                hillshadeIlluminationAnchor = getHillshadeIlluminationAnchor();
                if (hillshadeIlluminationAnchor == null) {
                    return null;
                }
                return Expression.INSTANCE.literal(hillshadeIlluminationAnchor.getValue());
            }
            Value value3 = styleLayerProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-illumination-anchor for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-illumination-anchor"));
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return expression;
        }
        hillshadeIlluminationAnchor = getHillshadeIlluminationAnchor();
        if (hillshadeIlluminationAnchor == null) {
            return null;
        }
        return Expression.INSTANCE.literal(hillshadeIlluminationAnchor.getValue());
    }

    @Nullable
    public final Double getHillshadeIlluminationDirection() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-illumination-direction: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-illumination-direction");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-illumination-direction for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-illumination-direction"));
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0126  */
    /* JADX WARN: Code duplicated, block: B:41:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x012d  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Nullable
    public final Expression getHillshadeIlluminationDirectionAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Double hillshadeIlluminationDirection;
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-illumination-direction: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-illumination-direction");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleLayerProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleLayerProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return expression;
                }
                hillshadeIlluminationDirection = getHillshadeIlluminationDirection();
                if (hillshadeIlluminationDirection == null) {
                    return null;
                }
                return Expression.INSTANCE.literal(hillshadeIlluminationDirection.doubleValue());
            }
            Value value3 = styleLayerProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-illumination-direction for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-illumination-direction"));
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return expression;
        }
        hillshadeIlluminationDirection = getHillshadeIlluminationDirection();
        if (hillshadeIlluminationDirection == null) {
            return null;
        }
        return Expression.INSTANCE.literal(hillshadeIlluminationDirection.doubleValue());
    }

    @Nullable
    public final String getHillshadeShadowColor() {
        Expression hillshadeShadowColorAsExpression = getHillshadeShadowColorAsExpression();
        if (hillshadeShadowColorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorString(hillshadeShadowColorAsExpression);
    }

    @ColorInt
    @Nullable
    public final Integer getHillshadeShadowColorAsColorInt() {
        Expression hillshadeShadowColorAsExpression = getHillshadeShadowColorAsExpression();
        if (hillshadeShadowColorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorInt(hillshadeShadowColorAsExpression);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0127 A[RETURN] */
    @Nullable
    public final Expression getHillshadeShadowColorAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-shadow-color: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-shadow-color");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleLayerProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleLayerProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return null;
                }
                return expression;
            }
            Value value3 = styleLayerProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-shadow-color for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-shadow-color"));
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return null;
        }
        return expression;
    }

    @Nullable
    public final StyleTransition getHillshadeShadowColorTransition() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get hillshade-shadow-color-transition: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "hillshade-shadow-color-transition");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof StyleTransition)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) StyleTransition.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=hillshade-shadow-color-transition for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "hillshade-shadow-color-transition"));
            objUnwrapToAny = null;
        }
        return (StyleTransition) objUnwrapToAny;
    }

    @Override // com.mapbox.maps.extension.style.layers.Layer
    @NotNull
    public String getLayerId() {
        return this.layerId;
    }

    @Override // com.mapbox.maps.extension.style.layers.Layer
    @Nullable
    public Double getMaxZoom() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get maxzoom: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "maxzoom");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=maxzoom for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "maxzoom"));
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    @Override // com.mapbox.maps.extension.style.layers.Layer
    @Nullable
    public Double getMinZoom() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get minzoom: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "minzoom");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=minzoom for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "minzoom"));
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    @NotNull
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final String getSourceLayer() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get source-layer: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "source-layer");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=source-layer for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "source-layer"));
            objUnwrapToAny = null;
        }
        return (String) objUnwrapToAny;
    }

    @Override // com.mapbox.maps.extension.style.layers.Layer
    @NotNull
    public String getType$extension_style_publicRelease() {
        return "hillshade";
    }

    @Override // com.mapbox.maps.extension.style.layers.Layer
    @Nullable
    public Visibility getVisibility() {
        Object objUnwrapToAny;
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get visibility: layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), "visibility");
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Layer", "Get layer property=visibility for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), "visibility"));
            objUnwrapToAny = null;
        }
        String str = (String) objUnwrapToAny;
        if (str == null) {
            return null;
        }
        Locale US = Locale.US;
        Intrinsics.i(US, "US");
        String upperCase = str.toUpperCase(US);
        Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        return Visibility.valueOf(m.D(upperCase, '-', '_', false, 4, null));
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeAccentColor(@NotNull String hillshadeAccentColor) {
        Intrinsics.j(hillshadeAccentColor, "hillshadeAccentColor");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-accent-color", hillshadeAccentColor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeAccentColorTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-accent-color-transition", options));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeExaggeration(double hillshadeExaggeration) {
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-exaggeration", Double.valueOf(hillshadeExaggeration)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeExaggerationTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-exaggeration-transition", options));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeHighlightColor(@NotNull String hillshadeHighlightColor) {
        Intrinsics.j(hillshadeHighlightColor, "hillshadeHighlightColor");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-highlight-color", hillshadeHighlightColor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeHighlightColorTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-highlight-color-transition", options));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeIlluminationAnchor(@NotNull HillshadeIlluminationAnchor hillshadeIlluminationAnchor) {
        Intrinsics.j(hillshadeIlluminationAnchor, "hillshadeIlluminationAnchor");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-illumination-anchor", hillshadeIlluminationAnchor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeIlluminationDirection(double hillshadeIlluminationDirection) {
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-illumination-direction", Double.valueOf(hillshadeIlluminationDirection)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeShadowColor(@NotNull String hillshadeShadowColor) {
        Intrinsics.j(hillshadeShadowColor, "hillshadeShadowColor");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-shadow-color", hillshadeShadowColor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeShadowColorTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-shadow-color-transition", options));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer sourceLayer(@NotNull String sourceLayer) {
        Intrinsics.j(sourceLayer, "sourceLayer");
        setProperty$extension_style_publicRelease(new PropertyValue<>("source-layer", sourceLayer));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.Layer
    @NotNull
    public HillshadeLayer maxZoom(double maxZoom) {
        setProperty$extension_style_publicRelease(new PropertyValue<>("maxzoom", Double.valueOf(maxZoom)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.Layer
    @NotNull
    public HillshadeLayer minZoom(double minZoom) {
        setProperty$extension_style_publicRelease(new PropertyValue<>("minzoom", Double.valueOf(minZoom)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.Layer
    @NotNull
    public HillshadeLayer visibility(@NotNull Visibility visibility) {
        Intrinsics.j(visibility, "visibility");
        setProperty$extension_style_publicRelease(new PropertyValue<>("visibility", visibility));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeAccentColor(@NotNull Expression hillshadeAccentColor) {
        Intrinsics.j(hillshadeAccentColor, "hillshadeAccentColor");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-accent-color", hillshadeAccentColor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeAccentColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        hillshadeAccentColorTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeExaggeration(@NotNull Expression hillshadeExaggeration) {
        Intrinsics.j(hillshadeExaggeration, "hillshadeExaggeration");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-exaggeration", hillshadeExaggeration));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeExaggerationTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        hillshadeExaggerationTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeHighlightColor(@NotNull Expression hillshadeHighlightColor) {
        Intrinsics.j(hillshadeHighlightColor, "hillshadeHighlightColor");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-highlight-color", hillshadeHighlightColor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeHighlightColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        hillshadeHighlightColorTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeIlluminationAnchor(@NotNull Expression hillshadeIlluminationAnchor) {
        Intrinsics.j(hillshadeIlluminationAnchor, "hillshadeIlluminationAnchor");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-illumination-anchor", hillshadeIlluminationAnchor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeIlluminationDirection(@NotNull Expression hillshadeIlluminationDirection) {
        Intrinsics.j(hillshadeIlluminationDirection, "hillshadeIlluminationDirection");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-illumination-direction", hillshadeIlluminationDirection));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeShadowColor(@NotNull Expression hillshadeShadowColor) {
        Intrinsics.j(hillshadeShadowColor, "hillshadeShadowColor");
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-shadow-color", hillshadeShadowColor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeShadowColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        hillshadeShadowColorTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeAccentColor(@ColorInt int hillshadeAccentColor) {
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-accent-color", ColorUtils.INSTANCE.colorIntToRgbaExpression(hillshadeAccentColor)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeHighlightColor(@ColorInt int hillshadeHighlightColor) {
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-highlight-color", ColorUtils.INSTANCE.colorIntToRgbaExpression(hillshadeHighlightColor)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.layers.generated.HillshadeLayerDsl
    @NotNull
    public HillshadeLayer hillshadeShadowColor(@ColorInt int hillshadeShadowColor) {
        setProperty$extension_style_publicRelease(new PropertyValue<>("hillshade-shadow-color", ColorUtils.INSTANCE.colorIntToRgbaExpression(hillshadeShadowColor)));
        return this;
    }
}
