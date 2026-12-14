package com.mapbox.maps.plugin.attribution.generated;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import com.google.android.material.badge.BadgeDrawable;
import com.mapbox.maps.plugin.attribution.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/plugin/attribution/generated/AttributionAttributeParser;", "", "()V", "parseAttributionSettings", "Lcom/mapbox/maps/plugin/attribution/generated/AttributionSettings;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "pixelRatio", "", "plugin-attribution_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AttributionAttributeParser {

    @NotNull
    public static final AttributionAttributeParser INSTANCE = new AttributionAttributeParser();

    private AttributionAttributeParser() {
    }

    public static /* synthetic */ AttributionSettings parseAttributionSettings$default(AttributionAttributeParser attributionAttributeParser, Context context, AttributeSet attributeSet, float f7, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            f7 = 1.0f;
        }
        return attributionAttributeParser.parseAttributionSettings(context, attributeSet, f7);
    }

    @NotNull
    public final AttributionSettings parseAttributionSettings(@NotNull Context context, @Nullable AttributeSet attrs, float pixelRatio) {
        Intrinsics.j(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.mapbox_MapView, 0, 0);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        try {
            boolean z6 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_attributionEnabled, true);
            int color = typedArrayObtainStyledAttributes.getColor(R.styleable.mapbox_MapView_mapbox_attributionIconColor, Color.parseColor("#FF1E8CAB"));
            int i7 = typedArrayObtainStyledAttributes.getInt(R.styleable.mapbox_MapView_mapbox_attributionGravity, BadgeDrawable.BOTTOM_START);
            float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_attributionMarginLeft, 92.0f * pixelRatio);
            float f7 = pixelRatio * 4.0f;
            return new AttributionSettings(z6, color, i7, dimension, typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_attributionMarginTop, f7), typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_attributionMarginRight, f7), typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_attributionMarginBottom, f7), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_attributionClickable, true));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
