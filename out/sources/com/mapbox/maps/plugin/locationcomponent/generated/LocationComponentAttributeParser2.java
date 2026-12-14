package com.mapbox.maps.plugin.locationcomponent.generated;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import com.mapbox.maps.plugin.PuckBearingSource;
import com.mapbox.maps.plugin.locationcomponent.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentAttributeParser2;", "", "()V", "parseLocationComponentSettings2", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings2;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "pixelRatio", "", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationComponentAttributeParser2 {

    @NotNull
    public static final LocationComponentAttributeParser2 INSTANCE = new LocationComponentAttributeParser2();

    private LocationComponentAttributeParser2() {
    }

    public static /* synthetic */ LocationComponentSettings2 parseLocationComponentSettings2$default(LocationComponentAttributeParser2 locationComponentAttributeParser2, Context context, AttributeSet attributeSet, float f7, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            f7 = 1.0f;
        }
        return locationComponentAttributeParser2.parseLocationComponentSettings2(context, attributeSet, f7);
    }

    @NotNull
    public final LocationComponentSettings2 parseLocationComponentSettings2(@NotNull Context context, @Nullable AttributeSet attrs, float pixelRatio) {
        Intrinsics.j(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.mapbox_MapView, 0, 0);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        try {
            return new LocationComponentSettings2(typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_locationComponentShowAccuracyRing, false), typedArrayObtainStyledAttributes.getColor(R.styleable.mapbox_MapView_mapbox_locationComponentAccuracyRingColor, Color.parseColor("#4d89cff0")), typedArrayObtainStyledAttributes.getColor(R.styleable.mapbox_MapView_mapbox_locationComponentAccuracyRingBorderColor, Color.parseColor("#4d89cff0")), typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_locationComponentPuckBearingEnabled, true), PuckBearingSource.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.mapbox_MapView_mapbox_locationComponentPuckBearingSource, 0)]);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
