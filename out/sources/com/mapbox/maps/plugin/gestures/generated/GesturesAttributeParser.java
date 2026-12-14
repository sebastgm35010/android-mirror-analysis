package com.mapbox.maps.plugin.gestures.generated;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.plugin.ScrollMode;
import com.mapbox.maps.plugin.gestures.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/generated/GesturesAttributeParser;", "", "()V", "parseGesturesSettings", "Lcom/mapbox/maps/plugin/gestures/generated/GesturesSettings;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "pixelRatio", "", "plugin-gestures_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GesturesAttributeParser {

    @NotNull
    public static final GesturesAttributeParser INSTANCE = new GesturesAttributeParser();

    private GesturesAttributeParser() {
    }

    public static /* synthetic */ GesturesSettings parseGesturesSettings$default(GesturesAttributeParser gesturesAttributeParser, Context context, AttributeSet attributeSet, float f7, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            f7 = 1.0f;
        }
        return gesturesAttributeParser.parseGesturesSettings(context, attributeSet, f7);
    }

    @NotNull
    public final GesturesSettings parseGesturesSettings(@NotNull Context context, @Nullable AttributeSet attrs, float pixelRatio) {
        Intrinsics.j(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.mapbox_MapView, 0, 0);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        try {
            return new GesturesSettings(typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesRotateEnabled, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesPinchToZoomEnabled, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesScrollEnabled, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesSimultaneousRotateAndPinchToZoomEnabled, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesPitchEnabled, true), ScrollMode.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.mapbox_MapView_mapbox_gesturesScrollMode, ScrollMode.HORIZONTAL_AND_VERTICAL.ordinal())], typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesDoubleTapToZoomInEnabled, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesDoubleTouchToZoomOutEnabled, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesQuickZoomEnabled, true), (typedArrayObtainStyledAttributes.hasValue(R.styleable.mapbox_MapView_mapbox_gesturesFocalPointX) && typedArrayObtainStyledAttributes.hasValue(R.styleable.mapbox_MapView_mapbox_gesturesFocalPointY)) ? new ScreenCoordinate(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_gesturesFocalPointX, 0.0f), typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_gesturesFocalPointY, 0.0f)) : null, typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesPinchToZoomDecelerationEnabled, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesRotateDecelerationEnabled, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesScrollDecelerationEnabled, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesIncreaseRotateThresholdWhenPinchingToZoom, true), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesIncreasePinchToZoomThresholdWhenRotating, true), typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_gesturesZoomAnimationAmount, 1.0f), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_gesturesPinchScrollEnabled, true));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
