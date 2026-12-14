package com.mapbox.maps.plugin.annotation.generated;

import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Point;
import com.mapbox.maps.StyleManager;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayer;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayerDsl;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayerKt;
import com.mapbox.maps.extension.style.layers.properties.generated.IconPitchAlignment;
import com.mapbox.maps.extension.style.layers.properties.generated.IconRotationAlignment;
import com.mapbox.maps.extension.style.layers.properties.generated.IconTextFit;
import com.mapbox.maps.extension.style.layers.properties.generated.IconTranslateAnchor;
import com.mapbox.maps.extension.style.layers.properties.generated.SymbolPlacement;
import com.mapbox.maps.extension.style.layers.properties.generated.SymbolZOrder;
import com.mapbox.maps.extension.style.layers.properties.generated.TextPitchAlignment;
import com.mapbox.maps.extension.style.layers.properties.generated.TextRotationAlignment;
import com.mapbox.maps.extension.style.layers.properties.generated.TextTranslateAnchor;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import com.mapbox.maps.plugin.annotation.AnnotationConfig;
import com.mapbox.maps.plugin.annotation.AnnotationManagerImpl;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u000022\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001B\u0019\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030=2\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001J\u0016\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030=2\u0007\u0010 \u0001\u001a\u00020\u0010J\t\u0010¡\u0001\u001a\u00020\tH\u0014J\t\u0010¢\u0001\u001a\u00020\tH\u0014J\t\u0010£\u0001\u001a\u00020\u0010H\u0016J\n\u0010¤\u0001\u001a\u00030¥\u0001H\u0014J\u0013\u0010¦\u0001\u001a\u00030¥\u00012\u0007\u0010§\u0001\u001a\u00020\u0010H\u0014R\u0014\u0010\u000f\u001a\u00020\u0010X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0010X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R(\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR(\u0010\u001f\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR(\u0010\"\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR(\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010,\u001a\u0004\u0018\u00010+2\b\u0010\u0015\u001a\u0004\u0018\u00010+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u00102\u001a\u0004\u0018\u0001012\b\u0010\u0015\u001a\u0004\u0018\u0001018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u00108\u001a\u0004\u0018\u0001072\b\u0010\u0015\u001a\u0004\u0018\u0001078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R4\u0010>\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR4\u0010C\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR(\u0010G\u001a\u0004\u0018\u00010F2\b\u0010\u0015\u001a\u0004\u0018\u00010F8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR(\u0010M\u001a\u0004\u0018\u00010L2\b\u0010\u0015\u001a\u0004\u0018\u00010L8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0014\u0010R\u001a\u00020\u0010X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0012R\u0014\u0010T\u001a\u00020\u0010X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0012R(\u0010V\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bW\u0010\u0019\"\u0004\bX\u0010\u001bR(\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010\u0015\u001a\u0004\u0018\u00010Y8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R(\u0010_\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010(\"\u0004\ba\u0010*R(\u0010c\u001a\u0004\u0018\u00010b2\b\u0010\u0015\u001a\u0004\u0018\u00010b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR(\u0010h\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bi\u0010\u0019\"\u0004\bj\u0010\u001bR4\u0010k\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010=2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010=8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010@\"\u0004\bm\u0010BR(\u0010n\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010\u0019\"\u0004\bp\u0010\u001bR(\u0010q\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010\u0019\"\u0004\bs\u0010\u001bR.\u0010t\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010%8F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\bu\u0010v\u001a\u0004\bw\u0010(\"\u0004\bx\u0010*R(\u0010y\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010(\"\u0004\b{\u0010*R(\u0010|\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b}\u0010\u0019\"\u0004\b~\u0010\u001bR*\u0010\u007f\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010%8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0001\u0010(\"\u0005\b\u0081\u0001\u0010*R/\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\u0010\u0015\u001a\u0005\u0018\u00010\u0082\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R/\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00012\t\u0010\u0015\u001a\u0005\u0018\u00010\u0088\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R7\u0010\u008e\u0001\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008f\u0001\u0010@\"\u0005\b\u0090\u0001\u0010BR/\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00012\t\u0010\u0015\u001a\u0005\u0018\u00010\u0091\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R7\u0010\u0097\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010=2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010=8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0098\u0001\u0010@\"\u0005\b\u0099\u0001\u0010BR7\u0010\u009a\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010=2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010=8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009b\u0001\u0010@\"\u0005\b\u009c\u0001\u0010B¨\u0006¨\u0001"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotationManager;", "Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl;", "Lcom/mapbox/geojson/Point;", "Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotation;", "Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotationOptions;", "Lcom/mapbox/maps/plugin/annotation/generated/OnPointAnnotationDragListener;", "Lcom/mapbox/maps/plugin/annotation/generated/OnPointAnnotationClickListener;", "Lcom/mapbox/maps/plugin/annotation/generated/OnPointAnnotationLongClickListener;", "Lcom/mapbox/maps/plugin/annotation/generated/OnPointAnnotationInteractionListener;", "Lcom/mapbox/maps/extension/style/layers/generated/SymbolLayer;", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "annotationConfig", "Lcom/mapbox/maps/plugin/annotation/AnnotationConfig;", "(Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;Lcom/mapbox/maps/plugin/annotation/AnnotationConfig;)V", "dragLayerId", "", "getDragLayerId", "()Ljava/lang/String;", "dragSourceId", "getDragSourceId", EasyDriveProp.VALUE, "", "iconAllowOverlap", "getIconAllowOverlap", "()Ljava/lang/Boolean;", "setIconAllowOverlap", "(Ljava/lang/Boolean;)V", "iconIgnorePlacement", "getIconIgnorePlacement", "setIconIgnorePlacement", "iconKeepUpright", "getIconKeepUpright", "setIconKeepUpright", "iconOptional", "getIconOptional", "setIconOptional", "", "iconPadding", "getIconPadding", "()Ljava/lang/Double;", "setIconPadding", "(Ljava/lang/Double;)V", "Lcom/mapbox/maps/extension/style/layers/properties/generated/IconPitchAlignment;", "iconPitchAlignment", "getIconPitchAlignment", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/IconPitchAlignment;", "setIconPitchAlignment", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/IconPitchAlignment;)V", "Lcom/mapbox/maps/extension/style/layers/properties/generated/IconRotationAlignment;", "iconRotationAlignment", "getIconRotationAlignment", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/IconRotationAlignment;", "setIconRotationAlignment", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/IconRotationAlignment;)V", "Lcom/mapbox/maps/extension/style/layers/properties/generated/IconTextFit;", "iconTextFit", "getIconTextFit", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/IconTextFit;", "setIconTextFit", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/IconTextFit;)V", "", "iconTextFitPadding", "getIconTextFitPadding", "()Ljava/util/List;", "setIconTextFitPadding", "(Ljava/util/List;)V", "iconTranslate", "getIconTranslate", "setIconTranslate", "Lcom/mapbox/maps/extension/style/layers/properties/generated/IconTranslateAnchor;", "iconTranslateAnchor", "getIconTranslateAnchor", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/IconTranslateAnchor;", "setIconTranslateAnchor", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/IconTranslateAnchor;)V", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "layerFilter", "getLayerFilter", "()Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "setLayerFilter", "(Lcom/mapbox/maps/extension/style/expressions/generated/Expression;)V", "layerId", "getLayerId", "sourceId", "getSourceId", "symbolAvoidEdges", "getSymbolAvoidEdges", "setSymbolAvoidEdges", "Lcom/mapbox/maps/extension/style/layers/properties/generated/SymbolPlacement;", "symbolPlacement", "getSymbolPlacement", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/SymbolPlacement;", "setSymbolPlacement", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/SymbolPlacement;)V", "symbolSpacing", "getSymbolSpacing", "setSymbolSpacing", "Lcom/mapbox/maps/extension/style/layers/properties/generated/SymbolZOrder;", "symbolZOrder", "getSymbolZOrder", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/SymbolZOrder;", "setSymbolZOrder", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/SymbolZOrder;)V", "textAllowOverlap", "getTextAllowOverlap", "setTextAllowOverlap", "textFont", "getTextFont", "setTextFont", "textIgnorePlacement", "getTextIgnorePlacement", "setTextIgnorePlacement", "textKeepUpright", "getTextKeepUpright", "setTextKeepUpright", "textLineHeight", "getTextLineHeight$annotations", "()V", "getTextLineHeight", "setTextLineHeight", "textMaxAngle", "getTextMaxAngle", "setTextMaxAngle", "textOptional", "getTextOptional", "setTextOptional", "textPadding", "getTextPadding", "setTextPadding", "Lcom/mapbox/maps/extension/style/layers/properties/generated/TextPitchAlignment;", "textPitchAlignment", "getTextPitchAlignment", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/TextPitchAlignment;", "setTextPitchAlignment", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/TextPitchAlignment;)V", "Lcom/mapbox/maps/extension/style/layers/properties/generated/TextRotationAlignment;", "textRotationAlignment", "getTextRotationAlignment", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/TextRotationAlignment;", "setTextRotationAlignment", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/TextRotationAlignment;)V", "textTranslate", "getTextTranslate", "setTextTranslate", "Lcom/mapbox/maps/extension/style/layers/properties/generated/TextTranslateAnchor;", "textTranslateAnchor", "getTextTranslateAnchor", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/TextTranslateAnchor;", "setTextTranslateAnchor", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/TextTranslateAnchor;)V", "textVariableAnchor", "getTextVariableAnchor", "setTextVariableAnchor", "textWritingMode", "getTextWritingMode", "setTextWritingMode", "create", "featureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "json", "createDragLayer", "createLayer", "getAnnotationIdKey", "initializeDataDrivenPropertyMap", "", "setDataDrivenPropertyIsUsed", "property", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PointAnnotationManager extends AnnotationManagerImpl<Point, PointAnnotation, PointAnnotationOptions, OnPointAnnotationDragListener, OnPointAnnotationClickListener, OnPointAnnotationLongClickListener, OnPointAnnotationInteractionListener, SymbolLayer> {

    @NotNull
    private final String dragLayerId;

    @NotNull
    private final String dragSourceId;

    @NotNull
    private final String layerId;

    @NotNull
    private final String sourceId;

    public /* synthetic */ PointAnnotationManager(MapDelegateProvider mapDelegateProvider, AnnotationConfig annotationConfig, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapDelegateProvider, (i7 & 2) != 0 ? null : annotationConfig);
    }

    @Deprecated(message = "text-line-height property is now data driven, use `PointAnnotation.textLineHeight` instead.", replaceWith = @ReplaceWith(expression = "PointAnnotation.textLineHeight", imports = {}))
    public static /* synthetic */ void getTextLineHeight$annotations() {
    }

    @NotNull
    public final List<PointAnnotation> create(@NotNull String json) {
        Intrinsics.j(json, "json");
        FeatureCollection featureCollectionFromJson = FeatureCollection.fromJson(json);
        Intrinsics.i(featureCollectionFromJson, "fromJson(json)");
        return create(featureCollectionFromJson);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @NotNull
    public String getAnnotationIdKey() {
        return PointAnnotation.ID_KEY;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @NotNull
    protected String getDragLayerId() {
        return this.dragLayerId;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @NotNull
    protected String getDragSourceId() {
        return this.dragSourceId;
    }

    @Nullable
    public final Boolean getIconAllowOverlap() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconAllowOverlap();
    }

    @Nullable
    public final Boolean getIconIgnorePlacement() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconIgnorePlacement();
    }

    @Nullable
    public final Boolean getIconKeepUpright() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconKeepUpright();
    }

    @Nullable
    public final Boolean getIconOptional() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconOptional();
    }

    @Nullable
    public final Double getIconPadding() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconPadding();
    }

    @Nullable
    public final IconPitchAlignment getIconPitchAlignment() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconPitchAlignment();
    }

    @Nullable
    public final IconRotationAlignment getIconRotationAlignment() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconRotationAlignment();
    }

    @Nullable
    public final IconTextFit getIconTextFit() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconTextFit();
    }

    @Nullable
    public final List<Double> getIconTextFitPadding() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconTextFitPadding();
    }

    @Nullable
    public final List<Double> getIconTranslate() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconTranslate();
    }

    @Nullable
    public final IconTranslateAnchor getIconTranslateAnchor() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getIconTranslateAnchor();
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @Nullable
    public Expression getLayerFilter() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getFilter();
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @NotNull
    protected String getLayerId() {
        return this.layerId;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @NotNull
    protected String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final Boolean getSymbolAvoidEdges() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getSymbolAvoidEdges();
    }

    @Nullable
    public final SymbolPlacement getSymbolPlacement() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getSymbolPlacement();
    }

    @Nullable
    public final Double getSymbolSpacing() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getSymbolSpacing();
    }

    @Nullable
    public final SymbolZOrder getSymbolZOrder() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getSymbolZOrder();
    }

    @Nullable
    public final Boolean getTextAllowOverlap() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextAllowOverlap();
    }

    @Nullable
    public final List<String> getTextFont() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextFont();
    }

    @Nullable
    public final Boolean getTextIgnorePlacement() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextIgnorePlacement();
    }

    @Nullable
    public final Boolean getTextKeepUpright() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextKeepUpright();
    }

    @Nullable
    public final Double getTextLineHeight() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextLineHeight();
    }

    @Nullable
    public final Double getTextMaxAngle() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextMaxAngle();
    }

    @Nullable
    public final Boolean getTextOptional() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextOptional();
    }

    @Nullable
    public final Double getTextPadding() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextPadding();
    }

    @Nullable
    public final TextPitchAlignment getTextPitchAlignment() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextPitchAlignment();
    }

    @Nullable
    public final TextRotationAlignment getTextRotationAlignment() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextRotationAlignment();
    }

    @Nullable
    public final List<Double> getTextTranslate() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextTranslate();
    }

    @Nullable
    public final TextTranslateAnchor getTextTranslateAnchor() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextTranslateAnchor();
    }

    @Nullable
    public final List<String> getTextVariableAnchor() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextVariableAnchor();
    }

    @Nullable
    public final List<String> getTextWritingMode() {
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getTextWritingMode();
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    protected void initializeDataDrivenPropertyMap() {
        Map<String, Boolean> dataDrivenPropertyUsageMap = getDataDrivenPropertyUsageMap();
        Boolean bool = Boolean.FALSE;
        dataDrivenPropertyUsageMap.put(PointAnnotationOptions.PROPERTY_ICON_ANCHOR, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_ICON_IMAGE, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_ICON_OFFSET, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_ICON_ROTATE, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_ICON_SIZE, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_SYMBOL_SORT_KEY, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_ANCHOR, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_FIELD, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_JUSTIFY, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_LETTER_SPACING, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_LINE_HEIGHT, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_MAX_WIDTH, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_OFFSET, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_RADIAL_OFFSET, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_ROTATE, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_SIZE, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_TRANSFORM, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_ICON_COLOR, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_ICON_HALO_BLUR, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_ICON_HALO_COLOR, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_ICON_HALO_WIDTH, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_ICON_OPACITY, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_COLOR, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_HALO_BLUR, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_HALO_COLOR, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_HALO_WIDTH, bool);
        getDataDrivenPropertyUsageMap().put(PointAnnotationOptions.PROPERTY_TEXT_OPACITY, bool);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    protected void setDataDrivenPropertyIsUsed(@NotNull String property) {
        Intrinsics.j(property, "property");
        switch (property.hashCode()) {
            case -2146810373:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_ROTATE)) {
                    SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease != null) {
                        layer$plugin_annotation_publicRelease.textRotate(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_ROTATE));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease != null) {
                        dragLayer$plugin_annotation_publicRelease.textRotate(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_ROTATE));
                        break;
                    }
                }
                break;
            case -2041493401:
                if (property.equals(PointAnnotationOptions.PROPERTY_ICON_OFFSET)) {
                    SymbolLayer layer$plugin_annotation_publicRelease2 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease2 != null) {
                        layer$plugin_annotation_publicRelease2.iconOffset(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_OFFSET));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease2 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease2 != null) {
                        dragLayer$plugin_annotation_publicRelease2.iconOffset(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_OFFSET));
                        break;
                    }
                }
                break;
            case -1946894033:
                if (property.equals(PointAnnotationOptions.PROPERTY_ICON_ROTATE)) {
                    SymbolLayer layer$plugin_annotation_publicRelease3 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease3 != null) {
                        layer$plugin_annotation_publicRelease3.iconRotate(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_ROTATE));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease3 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease3 != null) {
                        dragLayer$plugin_annotation_publicRelease3.iconRotate(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_ROTATE));
                        break;
                    }
                }
                break;
            case -1717422239:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_RADIAL_OFFSET)) {
                    SymbolLayer layer$plugin_annotation_publicRelease4 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease4 != null) {
                        layer$plugin_annotation_publicRelease4.textRadialOffset(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_RADIAL_OFFSET));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease4 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease4 != null) {
                        dragLayer$plugin_annotation_publicRelease4.textRadialOffset(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_RADIAL_OFFSET));
                        break;
                    }
                }
                break;
            case -1708933018:
                if (property.equals(PointAnnotationOptions.PROPERTY_ICON_HALO_COLOR)) {
                    SymbolLayer layer$plugin_annotation_publicRelease5 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease5 != null) {
                        layer$plugin_annotation_publicRelease5.iconHaloColor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_HALO_COLOR));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease5 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease5 != null) {
                        dragLayer$plugin_annotation_publicRelease5.iconHaloColor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_HALO_COLOR));
                        break;
                    }
                }
                break;
            case -1690648887:
                if (property.equals(PointAnnotationOptions.PROPERTY_ICON_HALO_WIDTH)) {
                    SymbolLayer layer$plugin_annotation_publicRelease6 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease6 != null) {
                        layer$plugin_annotation_publicRelease6.iconHaloWidth(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_HALO_WIDTH));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease6 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease6 != null) {
                        dragLayer$plugin_annotation_publicRelease6.iconHaloWidth(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_HALO_WIDTH));
                        break;
                    }
                }
                break;
            case -1600683761:
                if (property.equals(PointAnnotationOptions.PROPERTY_ICON_COLOR)) {
                    SymbolLayer layer$plugin_annotation_publicRelease7 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease7 != null) {
                        layer$plugin_annotation_publicRelease7.iconColor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_COLOR));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease7 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease7 != null) {
                        dragLayer$plugin_annotation_publicRelease7.iconColor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_COLOR));
                        break;
                    }
                }
                break;
            case -1595213049:
                if (property.equals(PointAnnotationOptions.PROPERTY_ICON_IMAGE)) {
                    SymbolLayer layer$plugin_annotation_publicRelease8 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease8 != null) {
                        layer$plugin_annotation_publicRelease8.iconImage(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_IMAGE));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease8 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease8 != null) {
                        dragLayer$plugin_annotation_publicRelease8.iconImage(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_IMAGE));
                        break;
                    }
                }
                break;
            case -1436636971:
                if (property.equals(PointAnnotationOptions.PROPERTY_ICON_SIZE)) {
                    SymbolLayer layer$plugin_annotation_publicRelease9 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease9 != null) {
                        layer$plugin_annotation_publicRelease9.iconSize(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_SIZE));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease9 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease9 != null) {
                        dragLayer$plugin_annotation_publicRelease9.iconSize(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_SIZE));
                        break;
                    }
                }
                break;
            case -1362940800:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_LINE_HEIGHT)) {
                    SymbolLayer layer$plugin_annotation_publicRelease10 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease10 != null) {
                        layer$plugin_annotation_publicRelease10.textLineHeight(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_LINE_HEIGHT));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease10 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease10 != null) {
                        dragLayer$plugin_annotation_publicRelease10.textLineHeight(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_LINE_HEIGHT));
                        break;
                    }
                }
                break;
            case -1336352187:
                if (property.equals(PointAnnotationOptions.PROPERTY_SYMBOL_SORT_KEY)) {
                    SymbolLayer layer$plugin_annotation_publicRelease11 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease11 != null) {
                        layer$plugin_annotation_publicRelease11.symbolSortKey(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_SYMBOL_SORT_KEY));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease11 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease11 != null) {
                        dragLayer$plugin_annotation_publicRelease11.symbolSortKey(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_SYMBOL_SORT_KEY));
                        break;
                    }
                }
                break;
            case -1262567732:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_TRANSFORM)) {
                    SymbolLayer layer$plugin_annotation_publicRelease12 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease12 != null) {
                        layer$plugin_annotation_publicRelease12.textTransform(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_TRANSFORM));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease12 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease12 != null) {
                        dragLayer$plugin_annotation_publicRelease12.textTransform(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_TRANSFORM));
                        break;
                    }
                }
                break;
            case -1083772767:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_SIZE)) {
                    SymbolLayer layer$plugin_annotation_publicRelease13 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease13 != null) {
                        layer$plugin_annotation_publicRelease13.textSize(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_SIZE));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease13 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease13 != null) {
                        dragLayer$plugin_annotation_publicRelease13.textSize(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_SIZE));
                        break;
                    }
                }
                break;
            case -888013006:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_HALO_COLOR)) {
                    SymbolLayer layer$plugin_annotation_publicRelease14 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease14 != null) {
                        layer$plugin_annotation_publicRelease14.textHaloColor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_HALO_COLOR));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease14 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease14 != null) {
                        dragLayer$plugin_annotation_publicRelease14.textHaloColor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_HALO_COLOR));
                        break;
                    }
                }
                break;
            case -886443260:
                if (property.equals(PointAnnotationOptions.PROPERTY_ICON_HALO_BLUR)) {
                    SymbolLayer layer$plugin_annotation_publicRelease15 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease15 != null) {
                        layer$plugin_annotation_publicRelease15.iconHaloBlur(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_HALO_BLUR));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease15 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease15 != null) {
                        dragLayer$plugin_annotation_publicRelease15.iconHaloBlur(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_HALO_BLUR));
                        break;
                    }
                }
                break;
            case -869728875:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_HALO_WIDTH)) {
                    SymbolLayer layer$plugin_annotation_publicRelease16 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease16 != null) {
                        layer$plugin_annotation_publicRelease16.textHaloWidth(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_HALO_WIDTH));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease16 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease16 != null) {
                        dragLayer$plugin_annotation_publicRelease16.textHaloWidth(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_HALO_WIDTH));
                        break;
                    }
                }
                break;
            case -483024021:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_OPACITY)) {
                    SymbolLayer layer$plugin_annotation_publicRelease17 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease17 != null) {
                        layer$plugin_annotation_publicRelease17.textOpacity(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_OPACITY));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease17 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease17 != null) {
                        dragLayer$plugin_annotation_publicRelease17.textOpacity(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_OPACITY));
                        break;
                    }
                }
                break;
            case -465299984:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_JUSTIFY)) {
                    SymbolLayer layer$plugin_annotation_publicRelease18 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease18 != null) {
                        layer$plugin_annotation_publicRelease18.textJustify(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_JUSTIFY));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease18 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease18 != null) {
                        dragLayer$plugin_annotation_publicRelease18.textJustify(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_JUSTIFY));
                        break;
                    }
                }
                break;
            case 317300605:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_MAX_WIDTH)) {
                    SymbolLayer layer$plugin_annotation_publicRelease19 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease19 != null) {
                        layer$plugin_annotation_publicRelease19.textMaxWidth(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_MAX_WIDTH));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease19 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease19 != null) {
                        dragLayer$plugin_annotation_publicRelease19.textMaxWidth(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_MAX_WIDTH));
                        break;
                    }
                }
                break;
            case 428355132:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_LETTER_SPACING)) {
                    SymbolLayer layer$plugin_annotation_publicRelease20 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease20 != null) {
                        layer$plugin_annotation_publicRelease20.textLetterSpacing(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_LETTER_SPACING));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease20 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease20 != null) {
                        dragLayer$plugin_annotation_publicRelease20.textLetterSpacing(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_LETTER_SPACING));
                        break;
                    }
                }
                break;
            case 525511352:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_HALO_BLUR)) {
                    SymbolLayer layer$plugin_annotation_publicRelease21 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease21 != null) {
                        layer$plugin_annotation_publicRelease21.textHaloBlur(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_HALO_BLUR));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease21 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease21 != null) {
                        dragLayer$plugin_annotation_publicRelease21.textHaloBlur(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_HALO_BLUR));
                        break;
                    }
                }
                break;
            case 748171971:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_COLOR)) {
                    SymbolLayer layer$plugin_annotation_publicRelease22 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease22 != null) {
                        layer$plugin_annotation_publicRelease22.textColor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_COLOR));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease22 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease22 != null) {
                        dragLayer$plugin_annotation_publicRelease22.textColor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_COLOR));
                        break;
                    }
                }
                break;
            case 750756954:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_FIELD)) {
                    SymbolLayer layer$plugin_annotation_publicRelease23 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease23 != null) {
                        layer$plugin_annotation_publicRelease23.textField(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_FIELD));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease23 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease23 != null) {
                        dragLayer$plugin_annotation_publicRelease23.textField(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_FIELD));
                        break;
                    }
                }
                break;
            case 1419415223:
                if (property.equals(PointAnnotationOptions.PROPERTY_ICON_OPACITY)) {
                    SymbolLayer layer$plugin_annotation_publicRelease24 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease24 != null) {
                        layer$plugin_annotation_publicRelease24.iconOpacity(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_OPACITY));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease24 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease24 != null) {
                        dragLayer$plugin_annotation_publicRelease24.iconOpacity(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_OPACITY));
                        break;
                    }
                }
                break;
            case 1660037973:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_ANCHOR)) {
                    SymbolLayer layer$plugin_annotation_publicRelease25 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease25 != null) {
                        layer$plugin_annotation_publicRelease25.textAnchor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_ANCHOR));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease25 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease25 != null) {
                        dragLayer$plugin_annotation_publicRelease25.textAnchor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_ANCHOR));
                        break;
                    }
                }
                break;
            case 1859954313:
                if (property.equals(PointAnnotationOptions.PROPERTY_ICON_ANCHOR)) {
                    SymbolLayer layer$plugin_annotation_publicRelease26 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease26 != null) {
                        layer$plugin_annotation_publicRelease26.iconAnchor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_ANCHOR));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease26 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease26 != null) {
                        dragLayer$plugin_annotation_publicRelease26.iconAnchor(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_ICON_ANCHOR));
                        break;
                    }
                }
                break;
            case 2053557555:
                if (property.equals(PointAnnotationOptions.PROPERTY_TEXT_OFFSET)) {
                    SymbolLayer layer$plugin_annotation_publicRelease27 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease27 != null) {
                        layer$plugin_annotation_publicRelease27.textOffset(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_OFFSET));
                    }
                    SymbolLayer dragLayer$plugin_annotation_publicRelease27 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease27 != null) {
                        dragLayer$plugin_annotation_publicRelease27.textOffset(Expression.INSTANCE.get(PointAnnotationOptions.PROPERTY_TEXT_OFFSET));
                        break;
                    }
                }
                break;
        }
    }

    public final void setIconAllowOverlap(@Nullable Boolean bool) {
        Object objUnwrapToAny;
        if (bool == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-allow-overlap");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…l\", \"icon-allow-overlap\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$1$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            bool = (Boolean) objUnwrapToAny;
        }
        if (bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconAllowOverlap(zBooleanValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconAllowOverlap(zBooleanValue);
    }

    public final void setIconIgnorePlacement(@Nullable Boolean bool) {
        Object objUnwrapToAny;
        if (bool == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-ignore-placement");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef… \"icon-ignore-placement\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$2$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            bool = (Boolean) objUnwrapToAny;
        }
        if (bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconIgnorePlacement(zBooleanValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconIgnorePlacement(zBooleanValue);
    }

    public final void setIconKeepUpright(@Nullable Boolean bool) {
        Object objUnwrapToAny;
        if (bool == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-keep-upright");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ol\", \"icon-keep-upright\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$3$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            bool = (Boolean) objUnwrapToAny;
        }
        if (bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconKeepUpright(zBooleanValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconKeepUpright(zBooleanValue);
    }

    public final void setIconOptional(@Nullable Boolean bool) {
        Object objUnwrapToAny;
        if (bool == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-optional");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…symbol\", \"icon-optional\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$4$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            bool = (Boolean) objUnwrapToAny;
        }
        if (bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconOptional(zBooleanValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconOptional(zBooleanValue);
    }

    public final void setIconPadding(@Nullable Double d7) {
        Object objUnwrapToAny;
        if (d7 == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-padding");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…\"symbol\", \"icon-padding\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$5$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            d7 = (Double) objUnwrapToAny;
        }
        if (d7 == null) {
            return;
        }
        double dDoubleValue = d7.doubleValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconPadding(dDoubleValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconPadding(dDoubleValue);
    }

    public final void setIconPitchAlignment(@Nullable IconPitchAlignment iconPitchAlignment) {
        Object objUnwrapToAny;
        if (iconPitchAlignment == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-pitch-alignment");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…, \"icon-pitch-alignment\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$6$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            Intrinsics.g(objUnwrapToAny);
            String str = (String) objUnwrapToAny;
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            iconPitchAlignment = IconPitchAlignment.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }
        if (iconPitchAlignment == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconPitchAlignment(iconPitchAlignment);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconPitchAlignment(iconPitchAlignment);
    }

    public final void setIconRotationAlignment(@Nullable IconRotationAlignment iconRotationAlignment) {
        Object objUnwrapToAny;
        if (iconRotationAlignment == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-rotation-alignment");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…icon-rotation-alignment\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$7$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            Intrinsics.g(objUnwrapToAny);
            String str = (String) objUnwrapToAny;
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            iconRotationAlignment = IconRotationAlignment.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }
        if (iconRotationAlignment == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconRotationAlignment(iconRotationAlignment);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconRotationAlignment(iconRotationAlignment);
    }

    public final void setIconTextFit(@Nullable IconTextFit iconTextFit) {
        Object objUnwrapToAny;
        if (iconTextFit == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-text-fit");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…symbol\", \"icon-text-fit\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$8$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            Intrinsics.g(objUnwrapToAny);
            String str = (String) objUnwrapToAny;
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            iconTextFit = IconTextFit.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }
        if (iconTextFit == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconTextFit(iconTextFit);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconTextFit(iconTextFit);
    }

    public final void setIconTextFitPadding(@Nullable List<Double> list) {
        Object objUnwrapToAny;
        if (list == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-text-fit-padding");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef… \"icon-text-fit-padding\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$9$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            list = (List) objUnwrapToAny;
        }
        if (list == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconTextFitPadding(list);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconTextFitPadding(list);
    }

    public final void setIconTranslate(@Nullable List<Double> list) {
        Object objUnwrapToAny;
        if (list == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-translate");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ymbol\", \"icon-translate\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$25$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            list = (List) objUnwrapToAny;
        }
        if (list == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconTranslate(list);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconTranslate(list);
    }

    public final void setIconTranslateAnchor(@Nullable IconTranslateAnchor iconTranslateAnchor) {
        Object objUnwrapToAny;
        if (iconTranslateAnchor == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "icon-translate-anchor");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef… \"icon-translate-anchor\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$26$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            Intrinsics.g(objUnwrapToAny);
            String str = (String) objUnwrapToAny;
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            iconTranslateAnchor = IconTranslateAnchor.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }
        if (iconTranslateAnchor == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.iconTranslateAnchor(iconTranslateAnchor);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.iconTranslateAnchor(iconTranslateAnchor);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    public void setLayerFilter(@Nullable Expression expression) {
        if (expression == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.filter(expression);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.filter(expression);
    }

    public final void setSymbolAvoidEdges(@Nullable Boolean bool) {
        Object objUnwrapToAny;
        if (bool == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "symbol-avoid-edges");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…l\", \"symbol-avoid-edges\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$10$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            bool = (Boolean) objUnwrapToAny;
        }
        if (bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.symbolAvoidEdges(zBooleanValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.symbolAvoidEdges(zBooleanValue);
    }

    public final void setSymbolPlacement(@Nullable SymbolPlacement symbolPlacement) {
        Object objUnwrapToAny;
        if (symbolPlacement == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "symbol-placement");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…bol\", \"symbol-placement\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$11$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            Intrinsics.g(objUnwrapToAny);
            String str = (String) objUnwrapToAny;
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            symbolPlacement = SymbolPlacement.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }
        if (symbolPlacement == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.symbolPlacement(symbolPlacement);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.symbolPlacement(symbolPlacement);
    }

    public final void setSymbolSpacing(@Nullable Double d7) {
        Object objUnwrapToAny;
        if (d7 == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "symbol-spacing");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ymbol\", \"symbol-spacing\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$12$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            d7 = (Double) objUnwrapToAny;
        }
        if (d7 == null) {
            return;
        }
        double dDoubleValue = d7.doubleValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.symbolSpacing(dDoubleValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.symbolSpacing(dDoubleValue);
    }

    public final void setSymbolZOrder(@Nullable SymbolZOrder symbolZOrder) {
        Object objUnwrapToAny;
        if (symbolZOrder == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "symbol-z-order");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ymbol\", \"symbol-z-order\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$13$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            Intrinsics.g(objUnwrapToAny);
            String str = (String) objUnwrapToAny;
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            symbolZOrder = SymbolZOrder.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }
        if (symbolZOrder == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.symbolZOrder(symbolZOrder);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.symbolZOrder(symbolZOrder);
    }

    public final void setTextAllowOverlap(@Nullable Boolean bool) {
        Object objUnwrapToAny;
        if (bool == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-allow-overlap");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…l\", \"text-allow-overlap\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$14$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            bool = (Boolean) objUnwrapToAny;
        }
        if (bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textAllowOverlap(zBooleanValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textAllowOverlap(zBooleanValue);
    }

    public final void setTextFont(@Nullable List<String> list) {
        Object objUnwrapToAny;
        if (list == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-font");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ue(\"symbol\", \"text-font\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$15$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            list = (List) objUnwrapToAny;
        }
        if (list == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textFont(list);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textFont(list);
    }

    public final void setTextIgnorePlacement(@Nullable Boolean bool) {
        Object objUnwrapToAny;
        if (bool == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-ignore-placement");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef… \"text-ignore-placement\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$16$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            bool = (Boolean) objUnwrapToAny;
        }
        if (bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textIgnorePlacement(zBooleanValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textIgnorePlacement(zBooleanValue);
    }

    public final void setTextKeepUpright(@Nullable Boolean bool) {
        Object objUnwrapToAny;
        if (bool == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-keep-upright");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ol\", \"text-keep-upright\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$17$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            bool = (Boolean) objUnwrapToAny;
        }
        if (bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textKeepUpright(zBooleanValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textKeepUpright(zBooleanValue);
    }

    public final void setTextLineHeight(@Nullable Double d7) {
        Object objUnwrapToAny;
        if (d7 == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", PointAnnotationOptions.PROPERTY_TEXT_LINE_HEIGHT);
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…bol\", \"text-line-height\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$29$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            d7 = (Double) objUnwrapToAny;
        }
        if (d7 == null) {
            return;
        }
        double dDoubleValue = d7.doubleValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textLineHeight(dDoubleValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textLineHeight(dDoubleValue);
    }

    public final void setTextMaxAngle(@Nullable Double d7) {
        Object objUnwrapToAny;
        if (d7 == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-max-angle");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ymbol\", \"text-max-angle\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$18$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            d7 = (Double) objUnwrapToAny;
        }
        if (d7 == null) {
            return;
        }
        double dDoubleValue = d7.doubleValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textMaxAngle(dDoubleValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textMaxAngle(dDoubleValue);
    }

    public final void setTextOptional(@Nullable Boolean bool) {
        Object objUnwrapToAny;
        if (bool == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-optional");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…symbol\", \"text-optional\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$19$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            bool = (Boolean) objUnwrapToAny;
        }
        if (bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textOptional(zBooleanValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textOptional(zBooleanValue);
    }

    public final void setTextPadding(@Nullable Double d7) {
        Object objUnwrapToAny;
        if (d7 == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-padding");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…\"symbol\", \"text-padding\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$20$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            d7 = (Double) objUnwrapToAny;
        }
        if (d7 == null) {
            return;
        }
        double dDoubleValue = d7.doubleValue();
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textPadding(dDoubleValue);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textPadding(dDoubleValue);
    }

    public final void setTextPitchAlignment(@Nullable TextPitchAlignment textPitchAlignment) {
        Object objUnwrapToAny;
        if (textPitchAlignment == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-pitch-alignment");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…, \"text-pitch-alignment\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$21$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            Intrinsics.g(objUnwrapToAny);
            String str = (String) objUnwrapToAny;
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            textPitchAlignment = TextPitchAlignment.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }
        if (textPitchAlignment == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textPitchAlignment(textPitchAlignment);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textPitchAlignment(textPitchAlignment);
    }

    public final void setTextRotationAlignment(@Nullable TextRotationAlignment textRotationAlignment) {
        Object objUnwrapToAny;
        if (textRotationAlignment == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-rotation-alignment");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…text-rotation-alignment\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$22$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            Intrinsics.g(objUnwrapToAny);
            String str = (String) objUnwrapToAny;
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            textRotationAlignment = TextRotationAlignment.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }
        if (textRotationAlignment == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textRotationAlignment(textRotationAlignment);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textRotationAlignment(textRotationAlignment);
    }

    public final void setTextTranslate(@Nullable List<Double> list) {
        Object objUnwrapToAny;
        if (list == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-translate");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ymbol\", \"text-translate\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$27$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            list = (List) objUnwrapToAny;
        }
        if (list == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textTranslate(list);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textTranslate(list);
    }

    public final void setTextTranslateAnchor(@Nullable TextTranslateAnchor textTranslateAnchor) {
        Object objUnwrapToAny;
        if (textTranslateAnchor == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-translate-anchor");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef… \"text-translate-anchor\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$28$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            Intrinsics.g(objUnwrapToAny);
            String str = (String) objUnwrapToAny;
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            textTranslateAnchor = TextTranslateAnchor.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }
        if (textTranslateAnchor == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textTranslateAnchor(textTranslateAnchor);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textTranslateAnchor(textTranslateAnchor);
    }

    public final void setTextVariableAnchor(@Nullable List<String> list) {
        Object objUnwrapToAny;
        if (list == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-variable-anchor");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…, \"text-variable-anchor\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$23$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            list = (List) objUnwrapToAny;
        }
        if (list == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textVariableAnchor(list);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textVariableAnchor(list);
    }

    public final void setTextWritingMode(@Nullable List<String> list) {
        Object objUnwrapToAny;
        if (list == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("symbol", "text-writing-mode");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…ol\", \"text-writing-mode\")");
            try {
                int i7 = PointAnnotationManager$special$$inlined$silentUnwrap$24$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerPropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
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
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            list = (List) objUnwrapToAny;
        }
        if (list == null) {
            return;
        }
        SymbolLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.textWritingMode(list);
        }
        SymbolLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.textWritingMode(list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PointAnnotationManager(@NotNull MapDelegateProvider delegateProvider, @Nullable AnnotationConfig annotationConfig) {
        super(delegateProvider, annotationConfig);
        Intrinsics.j(delegateProvider, "delegateProvider");
        String layerId = annotationConfig == null ? null : annotationConfig.getLayerId();
        this.layerId = layerId == null ? Intrinsics.s("mapbox-android-pointAnnotation-layer-", Long.valueOf(getId())) : layerId;
        String sourceId = annotationConfig != null ? annotationConfig.getSourceId() : null;
        this.sourceId = sourceId == null ? Intrinsics.s("mapbox-android-pointAnnotation-source-", Long.valueOf(getId())) : sourceId;
        this.dragLayerId = Intrinsics.s("mapbox-android-pointAnnotation-draglayer-", Long.valueOf(getId()));
        this.dragSourceId = Intrinsics.s("mapbox-android-pointAnnotation-dragsource-", Long.valueOf(getId()));
        delegateProvider.getStyle(new Function1<StyleInterface, Unit>() { // from class: com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StyleInterface) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull StyleInterface it) {
                Intrinsics.j(it, "it");
                PointAnnotationManager.this.initLayerAndSource(it);
                PointAnnotationManager pointAnnotationManager = PointAnnotationManager.this;
                Boolean bool = Boolean.TRUE;
                pointAnnotationManager.setIconAllowOverlap(bool);
                PointAnnotationManager.this.setTextAllowOverlap(bool);
                PointAnnotationManager.this.setIconIgnorePlacement(bool);
                PointAnnotationManager.this.setTextIgnorePlacement(bool);
            }
        });
    }

    @NotNull
    public final List<PointAnnotation> create(@NotNull FeatureCollection featureCollection) {
        Intrinsics.j(featureCollection, "featureCollection");
        List<Feature> listFeatures = featureCollection.features();
        if (listFeatures == null) {
            return f.k();
        }
        ArrayList arrayList = new ArrayList();
        for (Feature it : listFeatures) {
            PointAnnotationOptions.Companion companion = PointAnnotationOptions.INSTANCE;
            Intrinsics.i(it, "it");
            PointAnnotationOptions pointAnnotationOptionsFromFeature = companion.fromFeature(it);
            if (pointAnnotationOptionsFromFeature != null) {
                arrayList.add(pointAnnotationOptionsFromFeature);
            }
        }
        return create(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @NotNull
    public SymbolLayer createDragLayer() {
        return SymbolLayerKt.symbolLayer(getDragLayerId(), getDragSourceId(), new Function1<SymbolLayerDsl, Unit>() { // from class: com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager.createDragLayer.1
            public final void invoke(@NotNull SymbolLayerDsl symbolLayer) {
                Intrinsics.j(symbolLayer, "$this$symbolLayer");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SymbolLayerDsl) obj);
                return Unit.f48771a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @NotNull
    public SymbolLayer createLayer() {
        return SymbolLayerKt.symbolLayer(getLayerId(), getSourceId(), new Function1<SymbolLayerDsl, Unit>() { // from class: com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager.createLayer.1
            public final void invoke(@NotNull SymbolLayerDsl symbolLayer) {
                Intrinsics.j(symbolLayer, "$this$symbolLayer");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SymbolLayerDsl) obj);
                return Unit.f48771a;
            }
        });
    }
}
