package com.mapbox.maps.plugin.locationcomponent.generated;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.core.content.res.ResourcesCompat;
import com.mapbox.maps.plugin.LocationPuck;
import com.mapbox.maps.plugin.LocationPuck2D;
import com.mapbox.maps.plugin.LocationPuck3D;
import com.mapbox.maps.plugin.locationcomponent.R;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentAttributeParser;", "", "()V", "parseLocationComponentSettings", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "pixelRatio", "", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationComponentAttributeParser {

    @NotNull
    public static final LocationComponentAttributeParser INSTANCE = new LocationComponentAttributeParser();

    private LocationComponentAttributeParser() {
    }

    public static /* synthetic */ LocationComponentSettings parseLocationComponentSettings$default(LocationComponentAttributeParser locationComponentAttributeParser, Context context, AttributeSet attributeSet, float f7, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            f7 = 1.0f;
        }
        return locationComponentAttributeParser.parseLocationComponentSettings(context, attributeSet, f7);
    }

    @NotNull
    public final LocationComponentSettings parseLocationComponentSettings(@NotNull Context context, @Nullable AttributeSet attrs, float pixelRatio) {
        LocationPuck locationPuck2D;
        LocationPuck locationPuck2D2;
        Intrinsics.j(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.mapbox_MapView, 0, 0);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        try {
            boolean z6 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_locationComponentEnabled, false);
            boolean z7 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_locationComponentPulsingEnabled, false);
            int color = typedArrayObtainStyledAttributes.getColor(R.styleable.mapbox_MapView_mapbox_locationComponentPulsingColor, Color.parseColor("#4A90E2"));
            float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_locationComponentPulsingMaxRadius, 10.0f * pixelRatio);
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.mapbox_MapView_mapbox_locationComponentLayerAbove);
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.mapbox_MapView_mapbox_locationComponentLayerBelow);
            int i7 = typedArrayObtainStyledAttributes.getInt(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuck, -1);
            if (i7 != 0) {
                if (i7 != 1) {
                    locationPuck2D2 = new LocationPuck2D(ResourcesCompat.getDrawable(context.getResources(), R.drawable.mapbox_user_icon, null), ResourcesCompat.getDrawable(context.getResources(), R.drawable.mapbox_user_stroke_icon, null), ResourcesCompat.getDrawable(context.getResources(), R.drawable.mapbox_user_icon_shadow, null), null, 0.0f, 24, null);
                } else {
                    String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelUri);
                    if (string3 == null) {
                        throw new IllegalArgumentException("model-uri must be specified in order to use 3d location puck.");
                    }
                    locationPuck2D = new LocationPuck3D(string3, f.n(Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DPosition_lon, 0.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DPosition_lat, 0.0f))), typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelOpacity, 1.0f), f.n(Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelScale_x, 1.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelScale_y, 1.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelScale_z, 1.0f))), typedArrayObtainStyledAttributes.getString(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelScaleExpression), f.n(Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelTranslation_lon, 0.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelTranslation_lat, 0.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelTranslation_z, 0.0f))), f.n(Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelRotation_x, 0.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelRotation_y, 0.0f)), Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck3DModelRotation_z, 90.0f))));
                }
                LocationComponentSettings locationComponentSettings = new LocationComponentSettings(z6, z7, color, dimension, string, string2, locationPuck2D2);
                typedArrayObtainStyledAttributes.recycle();
                return locationComponentSettings;
            }
            locationPuck2D = new LocationPuck2D(typedArrayObtainStyledAttributes.getDrawable(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck2DTopImage), typedArrayObtainStyledAttributes.getDrawable(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck2DBearingImage), typedArrayObtainStyledAttributes.getDrawable(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck2DShadowImage), typedArrayObtainStyledAttributes.getString(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck2DScaleExpression), typedArrayObtainStyledAttributes.getFloat(R.styleable.mapbox_MapView_mapbox_locationComponentLocationPuckLocationPuck2DOpacity, 1.0f));
            locationPuck2D2 = locationPuck2D;
            LocationComponentSettings locationComponentSettings2 = new LocationComponentSettings(z6, z7, color, dimension, string, string2, locationPuck2D2);
            typedArrayObtainStyledAttributes.recycle();
            return locationComponentSettings2;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
