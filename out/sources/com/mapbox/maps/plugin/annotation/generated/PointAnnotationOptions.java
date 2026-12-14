package com.mapbox.maps.plugin.annotation.generated;

import android.graphics.Bitmap;
import androidx.annotation.ColorInt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxAnnotationException;
import com.mapbox.maps.extension.style.layers.properties.generated.IconAnchor;
import com.mapbox.maps.extension.style.layers.properties.generated.TextAnchor;
import com.mapbox.maps.extension.style.layers.properties.generated.TextJustify;
import com.mapbox.maps.extension.style.layers.properties.generated.TextTransform;
import com.mapbox.maps.extension.style.utils.ColorUtils;
import com.mapbox.maps.plugin.annotation.Annotation;
import com.mapbox.maps.plugin.annotation.AnnotationManager;
import com.mapbox.maps.plugin.annotation.AnnotationOptions;
import com.mapbox.maps.plugin.annotation.ConvertUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u001d\u0018\u0000 \u009f\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u009f\u0001B\u0005¢\u0006\u0002\u0010\u0004J8\u0010s\u001a\u00020\u00032\u0006\u0010t\u001a\u00020u2&\u0010v\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030wH\u0016J\b\u0010x\u001a\u0004\u0018\u00010\u0006J\u0006\u0010y\u001a\u000206J\b\u0010z\u001a\u0004\u0018\u00010\u0002J\b\u0010{\u001a\u0004\u0018\u00010\u0002J\u000e\u0010|\u001a\u00020\u00002\u0006\u0010}\u001a\u00020\u0006J\u000e\u0010~\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u000206J\u000f\u0010\u0080\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002J\u000f\u0010\u0081\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\u0082\u0001\u001a\u00020\u00002\t\b\u0001\u0010\u000e\u001a\u00030\u0083\u0001J\u000f\u0010\u0082\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u000f\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u0012\u0010\u0085\u0001\u001a\u00020\u00002\t\b\u0001\u0010\u001b\u001a\u00030\u0083\u0001J\u000f\u0010\u0085\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u000fJ\u000f\u0010\u0086\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0015J\u000f\u0010\u0087\u0001\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%J\u000f\u0010\u0087\u0001\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u000fJ\u0015\u0010\u0088\u0001\u001a\u00020\u00002\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00150'J\u000f\u0010\u0089\u0001\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0015J\u000f\u0010\u008a\u0001\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u0015J\u000f\u0010\u008b\u0001\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0015J\u0010\u0010\u008c\u0001\u001a\u00020\u00002\u0007\u0010\u008d\u0001\u001a\u00020\u0002J\u000f\u0010\u008e\u0001\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u0015J\u000f\u0010\u008f\u0001\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;J\u0012\u0010\u0090\u0001\u001a\u00020\u00002\t\b\u0001\u0010@\u001a\u00030\u0083\u0001J\u000f\u0010\u0090\u0001\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u000fJ\u000f\u0010\u0091\u0001\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u000fJ\u000f\u0010\u0092\u0001\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0015J\u0012\u0010\u0093\u0001\u001a\u00020\u00002\t\b\u0001\u0010I\u001a\u00030\u0083\u0001J\u000f\u0010\u0093\u0001\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u000fJ\u000f\u0010\u0094\u0001\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u0015J\u000f\u0010\u0095\u0001\u001a\u00020\u00002\u0006\u0010O\u001a\u00020PJ\u000f\u0010\u0096\u0001\u001a\u00020\u00002\u0006\u0010U\u001a\u00020\u0015J\u000f\u0010\u0097\u0001\u001a\u00020\u00002\u0006\u0010X\u001a\u00020\u0015J\u000f\u0010\u0098\u0001\u001a\u00020\u00002\u0006\u0010[\u001a\u00020\u0015J\u0015\u0010\u0099\u0001\u001a\u00020\u00002\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00150'J\u000f\u0010\u009a\u0001\u001a\u00020\u00002\u0006\u0010a\u001a\u00020\u0015J\u000f\u0010\u009b\u0001\u001a\u00020\u00002\u0006\u0010d\u001a\u00020\u0015J\u000f\u0010\u009c\u0001\u001a\u00020\u00002\u0006\u0010g\u001a\u00020\u0015J\u000f\u0010\u009d\u0001\u001a\u00020\u00002\u0006\u0010j\u001a\u00020\u0015J\u000f\u0010\u009e\u0001\u001a\u00020\u00002\u0006\u0010m\u001a\u00020nR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010\u0019R\u001c\u0010!\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b-\u0010\u0017\"\u0004\b.\u0010\u0019R\u001e\u0010/\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R\u001e\u00102\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0019R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00107\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b8\u0010\u0017\"\u0004\b9\u0010\u0019R\u001c\u0010:\u001a\u0004\u0018\u00010;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0011\"\u0004\bB\u0010\u0013R\u001c\u0010C\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0011\"\u0004\bE\u0010\u0013R\u001e\u0010F\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\bG\u0010\u0017\"\u0004\bH\u0010\u0019R\u001c\u0010I\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0011\"\u0004\bK\u0010\u0013R\u001e\u0010L\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\bM\u0010\u0017\"\u0004\bN\u0010\u0019R\u001c\u0010O\u001a\u0004\u0018\u00010PX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001e\u0010U\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\bV\u0010\u0017\"\u0004\bW\u0010\u0019R\u001e\u0010X\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\bY\u0010\u0017\"\u0004\bZ\u0010\u0019R\u001e\u0010[\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\\\u0010\u0017\"\u0004\b]\u0010\u0019R\"\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010)\"\u0004\b`\u0010+R\u001e\u0010a\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\bb\u0010\u0017\"\u0004\bc\u0010\u0019R\u001e\u0010d\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\be\u0010\u0017\"\u0004\bf\u0010\u0019R\u001e\u0010g\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\bh\u0010\u0017\"\u0004\bi\u0010\u0019R\u001e\u0010j\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\bk\u0010\u0017\"\u0004\bl\u0010\u0019R\u001c\u0010m\u001a\u0004\u0018\u00010nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010p\"\u0004\bq\u0010r¨\u0006 \u0001"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotationOptions;", "Lcom/mapbox/maps/plugin/annotation/AnnotationOptions;", "Lcom/mapbox/geojson/Point;", "Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotation;", "()V", "data", "Lcom/google/gson/JsonElement;", "geometry", "iconAnchor", "Lcom/mapbox/maps/extension/style/layers/properties/generated/IconAnchor;", "getIconAnchor", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/IconAnchor;", "setIconAnchor", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/IconAnchor;)V", "iconColor", "", "getIconColor", "()Ljava/lang/String;", "setIconColor", "(Ljava/lang/String;)V", "iconHaloBlur", "", "getIconHaloBlur", "()Ljava/lang/Double;", "setIconHaloBlur", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "iconHaloColor", "getIconHaloColor", "setIconHaloColor", "iconHaloWidth", "getIconHaloWidth", "setIconHaloWidth", "iconImage", "getIconImage", "setIconImage", "iconImageBitmap", "Landroid/graphics/Bitmap;", "iconOffset", "", "getIconOffset", "()Ljava/util/List;", "setIconOffset", "(Ljava/util/List;)V", "iconOpacity", "getIconOpacity", "setIconOpacity", "iconRotate", "getIconRotate", "setIconRotate", "iconSize", "getIconSize", "setIconSize", "isDraggable", "", "symbolSortKey", "getSymbolSortKey", "setSymbolSortKey", "textAnchor", "Lcom/mapbox/maps/extension/style/layers/properties/generated/TextAnchor;", "getTextAnchor", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/TextAnchor;", "setTextAnchor", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/TextAnchor;)V", "textColor", "getTextColor", "setTextColor", "textField", "getTextField", "setTextField", "textHaloBlur", "getTextHaloBlur", "setTextHaloBlur", "textHaloColor", "getTextHaloColor", "setTextHaloColor", "textHaloWidth", "getTextHaloWidth", "setTextHaloWidth", "textJustify", "Lcom/mapbox/maps/extension/style/layers/properties/generated/TextJustify;", "getTextJustify", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/TextJustify;", "setTextJustify", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/TextJustify;)V", "textLetterSpacing", "getTextLetterSpacing", "setTextLetterSpacing", "textLineHeight", "getTextLineHeight", "setTextLineHeight", "textMaxWidth", "getTextMaxWidth", "setTextMaxWidth", "textOffset", "getTextOffset", "setTextOffset", "textOpacity", "getTextOpacity", "setTextOpacity", "textRadialOffset", "getTextRadialOffset", "setTextRadialOffset", "textRotate", "getTextRotate", "setTextRotate", "textSize", "getTextSize", "setTextSize", "textTransform", "Lcom/mapbox/maps/extension/style/layers/properties/generated/TextTransform;", "getTextTransform", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/TextTransform;", "setTextTransform", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/TextTransform;)V", "build", "id", "", "annotationManager", "Lcom/mapbox/maps/plugin/annotation/AnnotationManager;", "getData", "getDraggable", "getGeometry", "getPoint", "withData", "jsonElement", "withDraggable", "draggable", "withGeometry", "withIconAnchor", "withIconColor", "", "withIconHaloBlur", "withIconHaloColor", "withIconHaloWidth", "withIconImage", "withIconOffset", "withIconOpacity", "withIconRotate", "withIconSize", "withPoint", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "withSymbolSortKey", "withTextAnchor", "withTextColor", "withTextField", "withTextHaloBlur", "withTextHaloColor", "withTextHaloWidth", "withTextJustify", "withTextLetterSpacing", "withTextLineHeight", "withTextMaxWidth", "withTextOffset", "withTextOpacity", "withTextRadialOffset", "withTextRotate", "withTextSize", "withTextTransform", "Companion", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PointAnnotationOptions implements AnnotationOptions<Point, PointAnnotation> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String PROPERTY_ICON_ANCHOR = "icon-anchor";

    @NotNull
    public static final String PROPERTY_ICON_COLOR = "icon-color";

    @NotNull
    public static final String PROPERTY_ICON_HALO_BLUR = "icon-halo-blur";

    @NotNull
    public static final String PROPERTY_ICON_HALO_COLOR = "icon-halo-color";

    @NotNull
    public static final String PROPERTY_ICON_HALO_WIDTH = "icon-halo-width";

    @NotNull
    public static final String PROPERTY_ICON_IMAGE = "icon-image";

    @NotNull
    public static final String PROPERTY_ICON_OFFSET = "icon-offset";

    @NotNull
    public static final String PROPERTY_ICON_OPACITY = "icon-opacity";

    @NotNull
    public static final String PROPERTY_ICON_ROTATE = "icon-rotate";

    @NotNull
    public static final String PROPERTY_ICON_SIZE = "icon-size";

    @NotNull
    private static final String PROPERTY_IS_DRAGGABLE = "is-draggable";

    @NotNull
    public static final String PROPERTY_SYMBOL_SORT_KEY = "symbol-sort-key";

    @NotNull
    public static final String PROPERTY_TEXT_ANCHOR = "text-anchor";

    @NotNull
    public static final String PROPERTY_TEXT_COLOR = "text-color";

    @NotNull
    public static final String PROPERTY_TEXT_FIELD = "text-field";

    @NotNull
    public static final String PROPERTY_TEXT_HALO_BLUR = "text-halo-blur";

    @NotNull
    public static final String PROPERTY_TEXT_HALO_COLOR = "text-halo-color";

    @NotNull
    public static final String PROPERTY_TEXT_HALO_WIDTH = "text-halo-width";

    @NotNull
    public static final String PROPERTY_TEXT_JUSTIFY = "text-justify";

    @NotNull
    public static final String PROPERTY_TEXT_LETTER_SPACING = "text-letter-spacing";

    @NotNull
    public static final String PROPERTY_TEXT_LINE_HEIGHT = "text-line-height";

    @NotNull
    public static final String PROPERTY_TEXT_MAX_WIDTH = "text-max-width";

    @NotNull
    public static final String PROPERTY_TEXT_OFFSET = "text-offset";

    @NotNull
    public static final String PROPERTY_TEXT_OPACITY = "text-opacity";

    @NotNull
    public static final String PROPERTY_TEXT_RADIAL_OFFSET = "text-radial-offset";

    @NotNull
    public static final String PROPERTY_TEXT_ROTATE = "text-rotate";

    @NotNull
    public static final String PROPERTY_TEXT_SIZE = "text-size";

    @NotNull
    public static final String PROPERTY_TEXT_TRANSFORM = "text-transform";

    @Nullable
    private JsonElement data;

    @Nullable
    private Point geometry;

    @Nullable
    private IconAnchor iconAnchor;

    @Nullable
    private String iconColor;

    @Nullable
    private Double iconHaloBlur;

    @Nullable
    private String iconHaloColor;

    @Nullable
    private Double iconHaloWidth;

    @Nullable
    private String iconImage;

    @Nullable
    private Bitmap iconImageBitmap;

    @Nullable
    private List<Double> iconOffset;

    @Nullable
    private Double iconOpacity;

    @Nullable
    private Double iconRotate;

    @Nullable
    private Double iconSize;
    private boolean isDraggable;

    @Nullable
    private Double symbolSortKey;

    @Nullable
    private TextAnchor textAnchor;

    @Nullable
    private String textColor;

    @Nullable
    private String textField;

    @Nullable
    private Double textHaloBlur;

    @Nullable
    private String textHaloColor;

    @Nullable
    private Double textHaloWidth;

    @Nullable
    private TextJustify textJustify;

    @Nullable
    private Double textLetterSpacing;

    @Nullable
    private Double textLineHeight;

    @Nullable
    private Double textMaxWidth;

    @Nullable
    private List<Double> textOffset;

    @Nullable
    private Double textOpacity;

    @Nullable
    private Double textRadialOffset;

    @Nullable
    private Double textRotate;

    @Nullable
    private Double textSize;

    @Nullable
    private TextTransform textTransform;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotationOptions$Companion;", "", "()V", "PROPERTY_ICON_ANCHOR", "", "PROPERTY_ICON_COLOR", "PROPERTY_ICON_HALO_BLUR", "PROPERTY_ICON_HALO_COLOR", "PROPERTY_ICON_HALO_WIDTH", "PROPERTY_ICON_IMAGE", "PROPERTY_ICON_OFFSET", "PROPERTY_ICON_OPACITY", "PROPERTY_ICON_ROTATE", "PROPERTY_ICON_SIZE", "PROPERTY_IS_DRAGGABLE", "PROPERTY_SYMBOL_SORT_KEY", "PROPERTY_TEXT_ANCHOR", "PROPERTY_TEXT_COLOR", "PROPERTY_TEXT_FIELD", "PROPERTY_TEXT_HALO_BLUR", "PROPERTY_TEXT_HALO_COLOR", "PROPERTY_TEXT_HALO_WIDTH", "PROPERTY_TEXT_JUSTIFY", "PROPERTY_TEXT_LETTER_SPACING", "PROPERTY_TEXT_LINE_HEIGHT", "PROPERTY_TEXT_MAX_WIDTH", "PROPERTY_TEXT_OFFSET", "PROPERTY_TEXT_OPACITY", "PROPERTY_TEXT_RADIAL_OFFSET", "PROPERTY_TEXT_ROTATE", "PROPERTY_TEXT_SIZE", "PROPERTY_TEXT_TRANSFORM", "fromFeature", "Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotationOptions;", "feature", "Lcom/mapbox/geojson/Feature;", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final PointAnnotationOptions fromFeature(@NotNull Feature feature) {
            Intrinsics.j(feature, "feature");
            if (feature.geometry() == null) {
                throw new MapboxAnnotationException("geometry field is required");
            }
            if (!(feature.geometry() instanceof Point)) {
                return null;
            }
            PointAnnotationOptions pointAnnotationOptions = new PointAnnotationOptions();
            Geometry geometry = feature.geometry();
            if (geometry == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.Point");
            }
            pointAnnotationOptions.geometry = (Point) geometry;
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_ICON_ANCHOR)) {
                String asString = feature.getProperty(PointAnnotationOptions.PROPERTY_ICON_ANCHOR).getAsString();
                Intrinsics.i(asString, "feature.getProperty(PROPERTY_ICON_ANCHOR).asString");
                pointAnnotationOptions.setIconAnchor(IconAnchor.valueOf(asString));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_ICON_IMAGE)) {
                pointAnnotationOptions.setIconImage(feature.getProperty(PointAnnotationOptions.PROPERTY_ICON_IMAGE).getAsString());
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_ICON_OFFSET)) {
                pointAnnotationOptions.setIconOffset(ConvertUtils.INSTANCE.toDoubleArray(feature.getProperty(PointAnnotationOptions.PROPERTY_ICON_OFFSET).getAsJsonArray()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_ICON_ROTATE)) {
                pointAnnotationOptions.setIconRotate(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_ICON_ROTATE).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_ICON_SIZE)) {
                pointAnnotationOptions.setIconSize(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_ICON_SIZE).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_SYMBOL_SORT_KEY)) {
                pointAnnotationOptions.setSymbolSortKey(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_SYMBOL_SORT_KEY).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_ANCHOR)) {
                String asString2 = feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_ANCHOR).getAsString();
                Intrinsics.i(asString2, "feature.getProperty(PROPERTY_TEXT_ANCHOR).asString");
                pointAnnotationOptions.setTextAnchor(TextAnchor.valueOf(asString2));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_FIELD)) {
                pointAnnotationOptions.setTextField(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_FIELD).getAsString());
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_JUSTIFY)) {
                String asString3 = feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_JUSTIFY).getAsString();
                Intrinsics.i(asString3, "feature.getProperty(PROP…TY_TEXT_JUSTIFY).asString");
                pointAnnotationOptions.setTextJustify(TextJustify.valueOf(asString3));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_LETTER_SPACING)) {
                pointAnnotationOptions.setTextLetterSpacing(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_LETTER_SPACING).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_LINE_HEIGHT)) {
                pointAnnotationOptions.setTextLineHeight(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_LINE_HEIGHT).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_MAX_WIDTH)) {
                pointAnnotationOptions.setTextMaxWidth(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_MAX_WIDTH).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_OFFSET)) {
                pointAnnotationOptions.setTextOffset(ConvertUtils.INSTANCE.toDoubleArray(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_OFFSET).getAsJsonArray()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_RADIAL_OFFSET)) {
                pointAnnotationOptions.setTextRadialOffset(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_RADIAL_OFFSET).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_ROTATE)) {
                pointAnnotationOptions.setTextRotate(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_ROTATE).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_SIZE)) {
                pointAnnotationOptions.setTextSize(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_SIZE).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_TRANSFORM)) {
                String asString4 = feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_TRANSFORM).getAsString();
                Intrinsics.i(asString4, "feature.getProperty(PROP…_TEXT_TRANSFORM).asString");
                pointAnnotationOptions.setTextTransform(TextTransform.valueOf(asString4));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_ICON_COLOR)) {
                pointAnnotationOptions.setIconColor(feature.getProperty(PointAnnotationOptions.PROPERTY_ICON_COLOR).getAsString());
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_ICON_HALO_BLUR)) {
                pointAnnotationOptions.setIconHaloBlur(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_ICON_HALO_BLUR).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_ICON_HALO_COLOR)) {
                pointAnnotationOptions.setIconHaloColor(feature.getProperty(PointAnnotationOptions.PROPERTY_ICON_HALO_COLOR).getAsString());
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_ICON_HALO_WIDTH)) {
                pointAnnotationOptions.setIconHaloWidth(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_ICON_HALO_WIDTH).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_ICON_OPACITY)) {
                pointAnnotationOptions.setIconOpacity(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_ICON_OPACITY).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_COLOR)) {
                pointAnnotationOptions.setTextColor(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_COLOR).getAsString());
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_HALO_BLUR)) {
                pointAnnotationOptions.setTextHaloBlur(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_HALO_BLUR).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_HALO_COLOR)) {
                pointAnnotationOptions.setTextHaloColor(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_HALO_COLOR).getAsString());
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_HALO_WIDTH)) {
                pointAnnotationOptions.setTextHaloWidth(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_HALO_WIDTH).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_TEXT_OPACITY)) {
                pointAnnotationOptions.setTextOpacity(Double.valueOf(feature.getProperty(PointAnnotationOptions.PROPERTY_TEXT_OPACITY).getAsDouble()));
            }
            if (feature.hasProperty(PointAnnotationOptions.PROPERTY_IS_DRAGGABLE)) {
                pointAnnotationOptions.isDraggable = feature.getProperty(PointAnnotationOptions.PROPERTY_IS_DRAGGABLE).getAsBoolean();
            }
            return pointAnnotationOptions;
        }

        private Companion() {
        }
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationOptions
    public /* bridge */ /* synthetic */ Annotation build(long j7, AnnotationManager annotationManager) {
        return build(j7, (AnnotationManager<Point, PointAnnotation, ?, ?, ?, ?, ?>) annotationManager);
    }

    @Nullable
    public final JsonElement getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: getDraggable, reason: from getter */
    public final boolean getIsDraggable() {
        return this.isDraggable;
    }

    @Nullable
    public final Point getGeometry() {
        return this.geometry;
    }

    @Nullable
    public final IconAnchor getIconAnchor() {
        return this.iconAnchor;
    }

    @Nullable
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    public final Double getIconHaloBlur() {
        return this.iconHaloBlur;
    }

    @Nullable
    public final String getIconHaloColor() {
        return this.iconHaloColor;
    }

    @Nullable
    public final Double getIconHaloWidth() {
        return this.iconHaloWidth;
    }

    @Nullable
    public final String getIconImage() {
        return this.iconImage;
    }

    @Nullable
    public final List<Double> getIconOffset() {
        return this.iconOffset;
    }

    @Nullable
    public final Double getIconOpacity() {
        return this.iconOpacity;
    }

    @Nullable
    public final Double getIconRotate() {
        return this.iconRotate;
    }

    @Nullable
    public final Double getIconSize() {
        return this.iconSize;
    }

    @Nullable
    public final Point getPoint() {
        return this.geometry;
    }

    @Nullable
    public final Double getSymbolSortKey() {
        return this.symbolSortKey;
    }

    @Nullable
    public final TextAnchor getTextAnchor() {
        return this.textAnchor;
    }

    @Nullable
    public final String getTextColor() {
        return this.textColor;
    }

    @Nullable
    public final String getTextField() {
        return this.textField;
    }

    @Nullable
    public final Double getTextHaloBlur() {
        return this.textHaloBlur;
    }

    @Nullable
    public final String getTextHaloColor() {
        return this.textHaloColor;
    }

    @Nullable
    public final Double getTextHaloWidth() {
        return this.textHaloWidth;
    }

    @Nullable
    public final TextJustify getTextJustify() {
        return this.textJustify;
    }

    @Nullable
    public final Double getTextLetterSpacing() {
        return this.textLetterSpacing;
    }

    @Nullable
    public final Double getTextLineHeight() {
        return this.textLineHeight;
    }

    @Nullable
    public final Double getTextMaxWidth() {
        return this.textMaxWidth;
    }

    @Nullable
    public final List<Double> getTextOffset() {
        return this.textOffset;
    }

    @Nullable
    public final Double getTextOpacity() {
        return this.textOpacity;
    }

    @Nullable
    public final Double getTextRadialOffset() {
        return this.textRadialOffset;
    }

    @Nullable
    public final Double getTextRotate() {
        return this.textRotate;
    }

    @Nullable
    public final Double getTextSize() {
        return this.textSize;
    }

    @Nullable
    public final TextTransform getTextTransform() {
        return this.textTransform;
    }

    public final void setIconAnchor(@Nullable IconAnchor iconAnchor) {
        this.iconAnchor = iconAnchor;
    }

    public final void setIconColor(@Nullable String str) {
        this.iconColor = str;
    }

    public final void setIconHaloBlur(@Nullable Double d7) {
        this.iconHaloBlur = d7;
    }

    public final void setIconHaloColor(@Nullable String str) {
        this.iconHaloColor = str;
    }

    public final void setIconHaloWidth(@Nullable Double d7) {
        this.iconHaloWidth = d7;
    }

    public final void setIconImage(@Nullable String str) {
        this.iconImage = str;
    }

    public final void setIconOffset(@Nullable List<Double> list) {
        this.iconOffset = list;
    }

    public final void setIconOpacity(@Nullable Double d7) {
        this.iconOpacity = d7;
    }

    public final void setIconRotate(@Nullable Double d7) {
        this.iconRotate = d7;
    }

    public final void setIconSize(@Nullable Double d7) {
        this.iconSize = d7;
    }

    public final void setSymbolSortKey(@Nullable Double d7) {
        this.symbolSortKey = d7;
    }

    public final void setTextAnchor(@Nullable TextAnchor textAnchor) {
        this.textAnchor = textAnchor;
    }

    public final void setTextColor(@Nullable String str) {
        this.textColor = str;
    }

    public final void setTextField(@Nullable String str) {
        this.textField = str;
    }

    public final void setTextHaloBlur(@Nullable Double d7) {
        this.textHaloBlur = d7;
    }

    public final void setTextHaloColor(@Nullable String str) {
        this.textHaloColor = str;
    }

    public final void setTextHaloWidth(@Nullable Double d7) {
        this.textHaloWidth = d7;
    }

    public final void setTextJustify(@Nullable TextJustify textJustify) {
        this.textJustify = textJustify;
    }

    public final void setTextLetterSpacing(@Nullable Double d7) {
        this.textLetterSpacing = d7;
    }

    public final void setTextLineHeight(@Nullable Double d7) {
        this.textLineHeight = d7;
    }

    public final void setTextMaxWidth(@Nullable Double d7) {
        this.textMaxWidth = d7;
    }

    public final void setTextOffset(@Nullable List<Double> list) {
        this.textOffset = list;
    }

    public final void setTextOpacity(@Nullable Double d7) {
        this.textOpacity = d7;
    }

    public final void setTextRadialOffset(@Nullable Double d7) {
        this.textRadialOffset = d7;
    }

    public final void setTextRotate(@Nullable Double d7) {
        this.textRotate = d7;
    }

    public final void setTextSize(@Nullable Double d7) {
        this.textSize = d7;
    }

    public final void setTextTransform(@Nullable TextTransform textTransform) {
        this.textTransform = textTransform;
    }

    @NotNull
    public final PointAnnotationOptions withData(@NotNull JsonElement jsonElement) {
        Intrinsics.j(jsonElement, "jsonElement");
        this.data = jsonElement;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withDraggable(boolean draggable) {
        this.isDraggable = draggable;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withGeometry(@NotNull Point geometry) {
        Intrinsics.j(geometry, "geometry");
        this.geometry = geometry;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconAnchor(@NotNull IconAnchor iconAnchor) {
        Intrinsics.j(iconAnchor, "iconAnchor");
        this.iconAnchor = iconAnchor;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconColor(@NotNull String iconColor) {
        Intrinsics.j(iconColor, "iconColor");
        this.iconColor = iconColor;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconHaloBlur(double iconHaloBlur) {
        this.iconHaloBlur = Double.valueOf(iconHaloBlur);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconHaloColor(@NotNull String iconHaloColor) {
        Intrinsics.j(iconHaloColor, "iconHaloColor");
        this.iconHaloColor = iconHaloColor;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconHaloWidth(double iconHaloWidth) {
        this.iconHaloWidth = Double.valueOf(iconHaloWidth);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconImage(@NotNull Bitmap iconImageBitmap) {
        Intrinsics.j(iconImageBitmap, "iconImageBitmap");
        this.iconImageBitmap = iconImageBitmap;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconOffset(@NotNull List<Double> iconOffset) {
        Intrinsics.j(iconOffset, "iconOffset");
        this.iconOffset = iconOffset;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconOpacity(double iconOpacity) {
        this.iconOpacity = Double.valueOf(iconOpacity);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconRotate(double iconRotate) {
        this.iconRotate = Double.valueOf(iconRotate);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconSize(double iconSize) {
        this.iconSize = Double.valueOf(iconSize);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withPoint(@NotNull Point point) {
        Intrinsics.j(point, "point");
        this.geometry = point;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withSymbolSortKey(double symbolSortKey) {
        this.symbolSortKey = Double.valueOf(symbolSortKey);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextAnchor(@NotNull TextAnchor textAnchor) {
        Intrinsics.j(textAnchor, "textAnchor");
        this.textAnchor = textAnchor;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextColor(@NotNull String textColor) {
        Intrinsics.j(textColor, "textColor");
        this.textColor = textColor;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextField(@NotNull String textField) {
        Intrinsics.j(textField, "textField");
        this.textField = textField;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextHaloBlur(double textHaloBlur) {
        this.textHaloBlur = Double.valueOf(textHaloBlur);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextHaloColor(@NotNull String textHaloColor) {
        Intrinsics.j(textHaloColor, "textHaloColor");
        this.textHaloColor = textHaloColor;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextHaloWidth(double textHaloWidth) {
        this.textHaloWidth = Double.valueOf(textHaloWidth);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextJustify(@NotNull TextJustify textJustify) {
        Intrinsics.j(textJustify, "textJustify");
        this.textJustify = textJustify;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextLetterSpacing(double textLetterSpacing) {
        this.textLetterSpacing = Double.valueOf(textLetterSpacing);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextLineHeight(double textLineHeight) {
        this.textLineHeight = Double.valueOf(textLineHeight);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextMaxWidth(double textMaxWidth) {
        this.textMaxWidth = Double.valueOf(textMaxWidth);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextOffset(@NotNull List<Double> textOffset) {
        Intrinsics.j(textOffset, "textOffset");
        this.textOffset = textOffset;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextOpacity(double textOpacity) {
        this.textOpacity = Double.valueOf(textOpacity);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextRadialOffset(double textRadialOffset) {
        this.textRadialOffset = Double.valueOf(textRadialOffset);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextRotate(double textRotate) {
        this.textRotate = Double.valueOf(textRotate);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextSize(double textSize) {
        this.textSize = Double.valueOf(textSize);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextTransform(@NotNull TextTransform textTransform) {
        Intrinsics.j(textTransform, "textTransform");
        this.textTransform = textTransform;
        return this;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationOptions
    @NotNull
    public PointAnnotation build(long id, @NotNull AnnotationManager<Point, PointAnnotation, ?, ?, ?, ?, ?> annotationManager) {
        Intrinsics.j(annotationManager, "annotationManager");
        if (this.geometry == null) {
            throw new MapboxAnnotationException("geometry field is required");
        }
        JsonObject jsonObject = new JsonObject();
        IconAnchor iconAnchor = this.iconAnchor;
        if (iconAnchor != null) {
            jsonObject.addProperty(PROPERTY_ICON_ANCHOR, iconAnchor.getValue());
        }
        String str = this.iconImage;
        if (str != null) {
            jsonObject.addProperty(PROPERTY_ICON_IMAGE, str);
        }
        List<Double> list = this.iconOffset;
        if (list != null) {
            jsonObject.add(PROPERTY_ICON_OFFSET, ConvertUtils.INSTANCE.convertDoubleArray(list));
        }
        Double d7 = this.iconRotate;
        if (d7 != null) {
            jsonObject.addProperty(PROPERTY_ICON_ROTATE, Double.valueOf(d7.doubleValue()));
        }
        Double d8 = this.iconSize;
        if (d8 != null) {
            jsonObject.addProperty(PROPERTY_ICON_SIZE, Double.valueOf(d8.doubleValue()));
        }
        Double d9 = this.symbolSortKey;
        if (d9 != null) {
            jsonObject.addProperty(PROPERTY_SYMBOL_SORT_KEY, Double.valueOf(d9.doubleValue()));
        }
        TextAnchor textAnchor = this.textAnchor;
        if (textAnchor != null) {
            jsonObject.addProperty(PROPERTY_TEXT_ANCHOR, textAnchor.getValue());
        }
        String str2 = this.textField;
        if (str2 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_FIELD, str2);
        }
        TextJustify textJustify = this.textJustify;
        if (textJustify != null) {
            jsonObject.addProperty(PROPERTY_TEXT_JUSTIFY, textJustify.getValue());
        }
        Double d10 = this.textLetterSpacing;
        if (d10 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_LETTER_SPACING, Double.valueOf(d10.doubleValue()));
        }
        Double d11 = this.textLineHeight;
        if (d11 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_LINE_HEIGHT, Double.valueOf(d11.doubleValue()));
        }
        Double d12 = this.textMaxWidth;
        if (d12 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_MAX_WIDTH, Double.valueOf(d12.doubleValue()));
        }
        List<Double> list2 = this.textOffset;
        if (list2 != null) {
            jsonObject.add(PROPERTY_TEXT_OFFSET, ConvertUtils.INSTANCE.convertDoubleArray(list2));
        }
        Double d13 = this.textRadialOffset;
        if (d13 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_RADIAL_OFFSET, Double.valueOf(d13.doubleValue()));
        }
        Double d14 = this.textRotate;
        if (d14 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_ROTATE, Double.valueOf(d14.doubleValue()));
        }
        Double d15 = this.textSize;
        if (d15 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_SIZE, Double.valueOf(d15.doubleValue()));
        }
        TextTransform textTransform = this.textTransform;
        if (textTransform != null) {
            jsonObject.addProperty(PROPERTY_TEXT_TRANSFORM, textTransform.getValue());
        }
        String str3 = this.iconColor;
        if (str3 != null) {
            jsonObject.addProperty(PROPERTY_ICON_COLOR, str3);
        }
        Double d16 = this.iconHaloBlur;
        if (d16 != null) {
            jsonObject.addProperty(PROPERTY_ICON_HALO_BLUR, Double.valueOf(d16.doubleValue()));
        }
        String str4 = this.iconHaloColor;
        if (str4 != null) {
            jsonObject.addProperty(PROPERTY_ICON_HALO_COLOR, str4);
        }
        Double d17 = this.iconHaloWidth;
        if (d17 != null) {
            jsonObject.addProperty(PROPERTY_ICON_HALO_WIDTH, Double.valueOf(d17.doubleValue()));
        }
        Double d18 = this.iconOpacity;
        if (d18 != null) {
            jsonObject.addProperty(PROPERTY_ICON_OPACITY, Double.valueOf(d18.doubleValue()));
        }
        String str5 = this.textColor;
        if (str5 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_COLOR, str5);
        }
        Double d19 = this.textHaloBlur;
        if (d19 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_HALO_BLUR, Double.valueOf(d19.doubleValue()));
        }
        String str6 = this.textHaloColor;
        if (str6 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_HALO_COLOR, str6);
        }
        Double d20 = this.textHaloWidth;
        if (d20 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_HALO_WIDTH, Double.valueOf(d20.doubleValue()));
        }
        Double d21 = this.textOpacity;
        if (d21 != null) {
            jsonObject.addProperty(PROPERTY_TEXT_OPACITY, Double.valueOf(d21.doubleValue()));
        }
        Point point = this.geometry;
        Intrinsics.g(point);
        PointAnnotation pointAnnotation = new PointAnnotation(id, annotationManager, jsonObject, point);
        Bitmap bitmap = this.iconImageBitmap;
        if (bitmap != null) {
            pointAnnotation.setIconImageBitmap(bitmap);
        }
        pointAnnotation.setDraggable(this.isDraggable);
        pointAnnotation.setData(this.data);
        return pointAnnotation;
    }

    @NotNull
    public final PointAnnotationOptions withIconColor(@ColorInt int iconColor) {
        this.iconColor = ColorUtils.INSTANCE.colorToRgbaString(iconColor);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconHaloColor(@ColorInt int iconHaloColor) {
        this.iconHaloColor = ColorUtils.INSTANCE.colorToRgbaString(iconHaloColor);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withIconImage(@NotNull String iconImage) {
        Intrinsics.j(iconImage, "iconImage");
        this.iconImage = iconImage;
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextColor(@ColorInt int textColor) {
        this.textColor = ColorUtils.INSTANCE.colorToRgbaString(textColor);
        return this;
    }

    @NotNull
    public final PointAnnotationOptions withTextHaloColor(@ColorInt int textHaloColor) {
        this.textHaloColor = ColorUtils.INSTANCE.colorToRgbaString(textHaloColor);
        return this;
    }
}
