package com.mapbox.maps.plugin.compass.generated;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.badge.BadgeDrawable;
import com.mapbox.maps.plugin.compass.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/plugin/compass/generated/CompassAttributeParser;", "", "()V", "parseCompassSettings", "Lcom/mapbox/maps/plugin/compass/generated/CompassSettings;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "pixelRatio", "", "plugin-compass_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CompassAttributeParser {

    @NotNull
    public static final CompassAttributeParser INSTANCE = new CompassAttributeParser();

    private CompassAttributeParser() {
    }

    public static /* synthetic */ CompassSettings parseCompassSettings$default(CompassAttributeParser compassAttributeParser, Context context, AttributeSet attributeSet, float f7, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            f7 = 1.0f;
        }
        return compassAttributeParser.parseCompassSettings(context, attributeSet, f7);
    }

    @NotNull
    public final CompassSettings parseCompassSettings(@NotNull Context context, @Nullable AttributeSet attrs, float pixelRatio) {
        Intrinsics.j(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.mapbox_MapView, 0, 0);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        try {
            float f7 = 4.0f * pixelRatio;
            return new CompassSettings(typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_compassEnabled, true), typedArrayObtainStyledAttributes.getInt(R.styleable.mapbox_MapView_mapbox_compassGravity, BadgeDrawable.TOP_END), typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_compassMarginLeft, f7), typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_compassMarginTop, f7), typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_compassMarginRight, f7), typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_compassMarginBottom, f7), typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_compassOpacity, 1.0f), typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_compassRotation, 0.0f), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_compassVisibility, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_compassFadeWhenFacingNorth, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_compassClickable, true), typedArrayObtainStyledAttributes.getDrawable(R.styleable.mapbox_MapView_mapbox_compassImage));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
