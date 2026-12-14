package com.mapbox.maps.plugin.annotation.generated;

import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Polygon;
import com.mapbox.maps.StyleManager;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.generated.FillLayer;
import com.mapbox.maps.extension.style.layers.generated.FillLayerDsl;
import com.mapbox.maps.extension.style.layers.generated.FillLayerKt;
import com.mapbox.maps.extension.style.layers.properties.generated.FillTranslateAnchor;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import com.mapbox.maps.plugin.annotation.AnnotationConfig;
import com.mapbox.maps.plugin.annotation.AnnotationManagerImpl;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u000022\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001B\u0019\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c2\u0006\u00104\u001a\u000205J\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c2\u0006\u00106\u001a\u00020\u0010J\b\u00107\u001a\u00020\tH\u0014J\b\u00108\u001a\u00020\tH\u0014J\b\u00109\u001a\u00020\u0010H\u0016J\b\u0010:\u001a\u00020;H\u0014J\u0010\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u0010H\u0014R\u0014\u0010\u000f\u001a\u00020\u0010X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0010X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R(\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR4\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u0015\u001a\u0004\u0018\u00010#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\u0015\u001a\u0004\u0018\u00010)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u0010X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0012R\u0014\u00101\u001a\u00020\u0010X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0012¨\u0006>"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotationManager;", "Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl;", "Lcom/mapbox/geojson/Polygon;", "Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotation;", "Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotationOptions;", "Lcom/mapbox/maps/plugin/annotation/generated/OnPolygonAnnotationDragListener;", "Lcom/mapbox/maps/plugin/annotation/generated/OnPolygonAnnotationClickListener;", "Lcom/mapbox/maps/plugin/annotation/generated/OnPolygonAnnotationLongClickListener;", "Lcom/mapbox/maps/plugin/annotation/generated/OnPolygonAnnotationInteractionListener;", "Lcom/mapbox/maps/extension/style/layers/generated/FillLayer;", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "annotationConfig", "Lcom/mapbox/maps/plugin/annotation/AnnotationConfig;", "(Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;Lcom/mapbox/maps/plugin/annotation/AnnotationConfig;)V", "dragLayerId", "", "getDragLayerId", "()Ljava/lang/String;", "dragSourceId", "getDragSourceId", EasyDriveProp.VALUE, "", "fillAntialias", "getFillAntialias", "()Ljava/lang/Boolean;", "setFillAntialias", "(Ljava/lang/Boolean;)V", "", "", "fillTranslate", "getFillTranslate", "()Ljava/util/List;", "setFillTranslate", "(Ljava/util/List;)V", "Lcom/mapbox/maps/extension/style/layers/properties/generated/FillTranslateAnchor;", "fillTranslateAnchor", "getFillTranslateAnchor", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/FillTranslateAnchor;", "setFillTranslateAnchor", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/FillTranslateAnchor;)V", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "layerFilter", "getLayerFilter", "()Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "setLayerFilter", "(Lcom/mapbox/maps/extension/style/expressions/generated/Expression;)V", "layerId", "getLayerId", "sourceId", "getSourceId", "create", "featureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "json", "createDragLayer", "createLayer", "getAnnotationIdKey", "initializeDataDrivenPropertyMap", "", "setDataDrivenPropertyIsUsed", "property", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PolygonAnnotationManager extends AnnotationManagerImpl<Polygon, PolygonAnnotation, PolygonAnnotationOptions, OnPolygonAnnotationDragListener, OnPolygonAnnotationClickListener, OnPolygonAnnotationLongClickListener, OnPolygonAnnotationInteractionListener, FillLayer> {

    @NotNull
    private final String dragLayerId;

    @NotNull
    private final String dragSourceId;

    @NotNull
    private final String layerId;

    @NotNull
    private final String sourceId;

    public /* synthetic */ PolygonAnnotationManager(MapDelegateProvider mapDelegateProvider, AnnotationConfig annotationConfig, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapDelegateProvider, (i7 & 2) != 0 ? null : annotationConfig);
    }

    @NotNull
    public final List<PolygonAnnotation> create(@NotNull String json) {
        Intrinsics.j(json, "json");
        FeatureCollection featureCollectionFromJson = FeatureCollection.fromJson(json);
        Intrinsics.i(featureCollectionFromJson, "fromJson(json)");
        return create(featureCollectionFromJson);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @NotNull
    public String getAnnotationIdKey() {
        return PolygonAnnotation.ID_KEY;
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
    public final Boolean getFillAntialias() {
        FillLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getFillAntialias();
    }

    @Nullable
    public final List<Double> getFillTranslate() {
        FillLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getFillTranslate();
    }

    @Nullable
    public final FillTranslateAnchor getFillTranslateAnchor() {
        FillLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease == null) {
            return null;
        }
        return layer$plugin_annotation_publicRelease.getFillTranslateAnchor();
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @Nullable
    public Expression getLayerFilter() {
        FillLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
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

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    protected void initializeDataDrivenPropertyMap() {
        Map<String, Boolean> dataDrivenPropertyUsageMap = getDataDrivenPropertyUsageMap();
        Boolean bool = Boolean.FALSE;
        dataDrivenPropertyUsageMap.put(PolygonAnnotationOptions.PROPERTY_FILL_SORT_KEY, bool);
        getDataDrivenPropertyUsageMap().put(PolygonAnnotationOptions.PROPERTY_FILL_COLOR, bool);
        getDataDrivenPropertyUsageMap().put(PolygonAnnotationOptions.PROPERTY_FILL_OPACITY, bool);
        getDataDrivenPropertyUsageMap().put(PolygonAnnotationOptions.PROPERTY_FILL_OUTLINE_COLOR, bool);
        getDataDrivenPropertyUsageMap().put(PolygonAnnotationOptions.PROPERTY_FILL_PATTERN, bool);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    protected void setDataDrivenPropertyIsUsed(@NotNull String property) {
        Intrinsics.j(property, "property");
        switch (property.hashCode()) {
            case -2104747334:
                if (property.equals(PolygonAnnotationOptions.PROPERTY_FILL_SORT_KEY)) {
                    FillLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease != null) {
                        layer$plugin_annotation_publicRelease.fillSortKey(Expression.INSTANCE.get(PolygonAnnotationOptions.PROPERTY_FILL_SORT_KEY));
                    }
                    FillLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease != null) {
                        dragLayer$plugin_annotation_publicRelease.fillSortKey(Expression.INSTANCE.get(PolygonAnnotationOptions.PROPERTY_FILL_SORT_KEY));
                        break;
                    }
                }
                break;
            case -1679439207:
                if (property.equals(PolygonAnnotationOptions.PROPERTY_FILL_COLOR)) {
                    FillLayer layer$plugin_annotation_publicRelease2 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease2 != null) {
                        layer$plugin_annotation_publicRelease2.fillColor(Expression.INSTANCE.get(PolygonAnnotationOptions.PROPERTY_FILL_COLOR));
                    }
                    FillLayer dragLayer$plugin_annotation_publicRelease2 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease2 != null) {
                        dragLayer$plugin_annotation_publicRelease2.fillColor(Expression.INSTANCE.get(PolygonAnnotationOptions.PROPERTY_FILL_COLOR));
                        break;
                    }
                }
                break;
            case -1250124351:
                if (property.equals(PolygonAnnotationOptions.PROPERTY_FILL_OPACITY)) {
                    FillLayer layer$plugin_annotation_publicRelease3 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease3 != null) {
                        layer$plugin_annotation_publicRelease3.fillOpacity(Expression.INSTANCE.get(PolygonAnnotationOptions.PROPERTY_FILL_OPACITY));
                    }
                    FillLayer dragLayer$plugin_annotation_publicRelease3 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease3 != null) {
                        dragLayer$plugin_annotation_publicRelease3.fillOpacity(Expression.INSTANCE.get(PolygonAnnotationOptions.PROPERTY_FILL_OPACITY));
                        break;
                    }
                }
                break;
            case -774008506:
                if (property.equals(PolygonAnnotationOptions.PROPERTY_FILL_PATTERN)) {
                    FillLayer layer$plugin_annotation_publicRelease4 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease4 != null) {
                        layer$plugin_annotation_publicRelease4.fillPattern(Expression.INSTANCE.get(PolygonAnnotationOptions.PROPERTY_FILL_PATTERN));
                    }
                    FillLayer dragLayer$plugin_annotation_publicRelease4 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease4 != null) {
                        dragLayer$plugin_annotation_publicRelease4.fillPattern(Expression.INSTANCE.get(PolygonAnnotationOptions.PROPERTY_FILL_PATTERN));
                        break;
                    }
                }
                break;
            case 1201248078:
                if (property.equals(PolygonAnnotationOptions.PROPERTY_FILL_OUTLINE_COLOR)) {
                    FillLayer layer$plugin_annotation_publicRelease5 = getLayer$plugin_annotation_publicRelease();
                    if (layer$plugin_annotation_publicRelease5 != null) {
                        layer$plugin_annotation_publicRelease5.fillOutlineColor(Expression.INSTANCE.get(PolygonAnnotationOptions.PROPERTY_FILL_OUTLINE_COLOR));
                    }
                    FillLayer dragLayer$plugin_annotation_publicRelease5 = getDragLayer$plugin_annotation_publicRelease();
                    if (dragLayer$plugin_annotation_publicRelease5 != null) {
                        dragLayer$plugin_annotation_publicRelease5.fillOutlineColor(Expression.INSTANCE.get(PolygonAnnotationOptions.PROPERTY_FILL_OUTLINE_COLOR));
                        break;
                    }
                }
                break;
        }
    }

    public final void setFillAntialias(@Nullable Boolean bool) {
        Object objUnwrapToAny;
        if (bool == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("fill", "fill-antialias");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…\"fill\", \"fill-antialias\")");
            try {
                int i7 = PolygonAnnotationManager$special$$inlined$silentUnwrap$1$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
        FillLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.fillAntialias(zBooleanValue);
        }
        FillLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.fillAntialias(zBooleanValue);
    }

    public final void setFillTranslate(@Nullable List<Double> list) {
        Object objUnwrapToAny;
        if (list == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("fill", "fill-translate");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef…\"fill\", \"fill-translate\")");
            try {
                int i7 = PolygonAnnotationManager$special$$inlined$silentUnwrap$2$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
        FillLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.fillTranslate(list);
        }
        FillLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.fillTranslate(list);
    }

    public final void setFillTranslateAnchor(@Nullable FillTranslateAnchor fillTranslateAnchor) {
        Object objUnwrapToAny;
        if (fillTranslateAnchor == null) {
            StylePropertyValue styleLayerPropertyDefaultValue = StyleManager.getStyleLayerPropertyDefaultValue("fill", "fill-translate-anchor");
            Intrinsics.i(styleLayerPropertyDefaultValue, "getStyleLayerPropertyDef… \"fill-translate-anchor\")");
            try {
                int i7 = PolygonAnnotationManager$special$$inlined$silentUnwrap$3$wm$TypeUtilsKt$WhenMappings.$EnumSwitchMapping$0[styleLayerPropertyDefaultValue.getKind().ordinal()];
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
            fillTranslateAnchor = FillTranslateAnchor.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }
        if (fillTranslateAnchor == null) {
            return;
        }
        FillLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.fillTranslateAnchor(fillTranslateAnchor);
        }
        FillLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.fillTranslateAnchor(fillTranslateAnchor);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    public void setLayerFilter(@Nullable Expression expression) {
        if (expression == null) {
            return;
        }
        FillLayer layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease();
        if (layer$plugin_annotation_publicRelease != null) {
            layer$plugin_annotation_publicRelease.filter(expression);
        }
        FillLayer dragLayer$plugin_annotation_publicRelease = getDragLayer$plugin_annotation_publicRelease();
        if (dragLayer$plugin_annotation_publicRelease == null) {
            return;
        }
        dragLayer$plugin_annotation_publicRelease.filter(expression);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PolygonAnnotationManager(@NotNull MapDelegateProvider delegateProvider, @Nullable AnnotationConfig annotationConfig) {
        super(delegateProvider, annotationConfig);
        Intrinsics.j(delegateProvider, "delegateProvider");
        String layerId = annotationConfig == null ? null : annotationConfig.getLayerId();
        this.layerId = layerId == null ? Intrinsics.s("mapbox-android-polygonAnnotation-layer-", Long.valueOf(getId())) : layerId;
        String sourceId = annotationConfig != null ? annotationConfig.getSourceId() : null;
        this.sourceId = sourceId == null ? Intrinsics.s("mapbox-android-polygonAnnotation-source-", Long.valueOf(getId())) : sourceId;
        this.dragLayerId = Intrinsics.s("mapbox-android-polygonAnnotation-draglayer-", Long.valueOf(getId()));
        this.dragSourceId = Intrinsics.s("mapbox-android-polygonAnnotation-dragsource-", Long.valueOf(getId()));
        delegateProvider.getStyle(new Function1<StyleInterface, Unit>() { // from class: com.mapbox.maps.plugin.annotation.generated.PolygonAnnotationManager.1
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
                PolygonAnnotationManager.this.initLayerAndSource(it);
            }
        });
    }

    @NotNull
    public final List<PolygonAnnotation> create(@NotNull FeatureCollection featureCollection) {
        Intrinsics.j(featureCollection, "featureCollection");
        List<Feature> listFeatures = featureCollection.features();
        if (listFeatures == null) {
            return f.k();
        }
        ArrayList arrayList = new ArrayList();
        for (Feature it : listFeatures) {
            PolygonAnnotationOptions.Companion companion = PolygonAnnotationOptions.INSTANCE;
            Intrinsics.i(it, "it");
            PolygonAnnotationOptions polygonAnnotationOptionsFromFeature = companion.fromFeature(it);
            if (polygonAnnotationOptionsFromFeature != null) {
                arrayList.add(polygonAnnotationOptionsFromFeature);
            }
        }
        return create(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @NotNull
    public FillLayer createDragLayer() {
        return FillLayerKt.fillLayer(getDragLayerId(), getDragSourceId(), new Function1<FillLayerDsl, Unit>() { // from class: com.mapbox.maps.plugin.annotation.generated.PolygonAnnotationManager.createDragLayer.1
            public final void invoke(@NotNull FillLayerDsl fillLayer) {
                Intrinsics.j(fillLayer, "$this$fillLayer");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((FillLayerDsl) obj);
                return Unit.f48771a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl
    @NotNull
    public FillLayer createLayer() {
        return FillLayerKt.fillLayer(getLayerId(), getSourceId(), new Function1<FillLayerDsl, Unit>() { // from class: com.mapbox.maps.plugin.annotation.generated.PolygonAnnotationManager.createLayer.1
            public final void invoke(@NotNull FillLayerDsl fillLayer) {
                Intrinsics.j(fillLayer, "$this$fillLayer");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((FillLayerDsl) obj);
                return Unit.f48771a;
            }
        });
    }
}
