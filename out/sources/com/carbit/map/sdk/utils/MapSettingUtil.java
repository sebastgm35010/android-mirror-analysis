package com.carbit.map.sdk.utils;

import com.blankj.utilcode.util.SPUtils;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.enums.DistanceUnitType;
import com.carbit.map.sdk.enums.MapStyle;
import com.carbit.map.sdk.enums.SkinType;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.scalebar.LocaleUnitResolver;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0015J\u0006\u0010\u001e\u001a\u00020\u0015J\b\u0010\u001f\u001a\u0004\u0018\u00010\u0018J\u0006\u0010 \u001a\u00020\u0015J\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\u0015J\u0006\u0010$\u001a\u00020\u0015J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\u0015J\u0006\u0010(\u001a\u00020\u0015J\u0006\u0010)\u001a\u00020\u0015J\u0010\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0018J\u000e\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0015J\u000e\u0010/\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0015J\u000e\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020\u001aJ\u000e\u00102\u001a\u00020+2\u0006\u00103\u001a\u00020\u001cJ\u000e\u00104\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0015J\u000e\u00105\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0015J\u000e\u00106\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0018J\u000e\u00107\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0015J\u000e\u00108\u001a\u00020+2\u0006\u00109\u001a\u00020\"J\u000e\u0010:\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0015J\u000e\u0010;\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0015J\u000e\u0010<\u001a\u00020+2\u0006\u00103\u001a\u00020&J\u000e\u0010=\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0015J\u000e\u0010>\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/carbit/map/sdk/utils/MapSettingUtil;", "", "()V", "KEY_3D_SWITCH", "", "KEY_AUTO_TRACK_SWITCH", "KEY_DESTINATION_LATITUDE", "KEY_DESTINATION_LONGITUDE", "KEY_EXPLORE_FILTER_TYPE", "KEY_EXPLORE_POINT_SWITCH", "KEY_EXPLORE_TRACK_SWITCH", "KEY_LOCATION", "KEY_LOG_SWITCH", "KEY_MAP_STYLE", "KEY_SAVED_LOGS_SWITCH", "KEY_SAVED_PLANS_SWITCH", "KEY_SKIN_TYPE", "KEY_TRAFFIC_SWITCH", "KEY_UNIT_DISTANCE", "KEY_VOICE_SWITCH", "get3DSwitch", "", "getAutoTrackSwitch", "getDestinationPoint", "Lcom/mapbox/geojson/Point;", "getDistanceUnit", "Lcom/carbit/map/sdk/enums/DistanceUnitType;", "getExploreFilterType", "", "getExplorePointSwitch", "getExploreTrackSwitch", "getLocation", "getLogSwitch", "getMapStyle", "Lcom/carbit/map/sdk/enums/MapStyle;", "getSavedLogsSwitch", "getSavedPlansSwitch", "getSkinType", "Lcom/carbit/map/sdk/enums/SkinType;", "getTrafficSwitch", "getVoiceSwitch", "isMetricUnits", "saveDestinationPoint", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "set3DSwitch", "on", "setAutoTrackSwitch", "setDistanceUnit", EasyDriveProp.VALUE, "setExploreFilterType", "type", "setExplorePointSwitch", "setExploreTrackSwitch", "setLocation", "setLogSwitch", "setMapStyle", "mapStyle", "setSavedLogsSwitch", "setSavedPlansSwitch", "setSkinType", "setTrafficSwitch", "setVoiceSwitch", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapSettingUtil {

    @NotNull
    public static final MapSettingUtil INSTANCE = new MapSettingUtil();

    @NotNull
    private static final String KEY_3D_SWITCH = "3D_SWITCH";

    @NotNull
    private static final String KEY_AUTO_TRACK_SWITCH = "AUTO_TRACK_SWITCH";

    @NotNull
    private static final String KEY_DESTINATION_LATITUDE = "DESTINATION_LATITUDE";

    @NotNull
    private static final String KEY_DESTINATION_LONGITUDE = "DESTINATION_LONGITUDE";

    @NotNull
    private static final String KEY_EXPLORE_FILTER_TYPE = "EXPLORE_FILTER_TYPE";

    @NotNull
    private static final String KEY_EXPLORE_POINT_SWITCH = "EXPLORE_POINT_SWITCH";

    @NotNull
    private static final String KEY_EXPLORE_TRACK_SWITCH = "EXPLORE_TRACK_SWITCH";

    @NotNull
    private static final String KEY_LOCATION = "LOCATION";

    @NotNull
    private static final String KEY_LOG_SWITCH = "LOG_SWITCH";

    @NotNull
    private static final String KEY_MAP_STYLE = "MAP_STYLE";

    @NotNull
    private static final String KEY_SAVED_LOGS_SWITCH = "SAVED_LOGS_SWITCH";

    @NotNull
    private static final String KEY_SAVED_PLANS_SWITCH = "SAVED_PLANS_SWITCH";

    @NotNull
    private static final String KEY_SKIN_TYPE = "SKIN_TYPE";

    @NotNull
    private static final String KEY_TRAFFIC_SWITCH = "TRAFFIC_SWITCH";

    @NotNull
    private static final String KEY_UNIT_DISTANCE = "UNIT_DISTANCE";

    @NotNull
    private static final String KEY_VOICE_SWITCH = "VOICE_SWITCH";

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DistanceUnitType.values().length];
            iArr[DistanceUnitType.METRIC.ordinal()] = 1;
            iArr[DistanceUnitType.IMPERIAL.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MapSettingUtil() {
    }

    public final boolean get3DSwitch() {
        return SPUtils.getInstance().getBoolean(KEY_3D_SWITCH);
    }

    public final boolean getAutoTrackSwitch() {
        return SPUtils.getInstance().getBoolean(KEY_AUTO_TRACK_SWITCH, true);
    }

    @Nullable
    public final Point getDestinationPoint() {
        float f7 = SPUtils.getInstance().getFloat(KEY_DESTINATION_LATITUDE, 0.0f);
        float f8 = SPUtils.getInstance().getFloat(KEY_DESTINATION_LONGITUDE, 0.0f);
        if (f7 == 0.0f || f8 == 0.0f) {
            return null;
        }
        return Point.fromLngLat(f8, f7);
    }

    @NotNull
    public final DistanceUnitType getDistanceUnit() {
        String type = SPUtils.getInstance().getString(KEY_UNIT_DISTANCE, DistanceUnitType.AUTOMATIC.name());
        Intrinsics.i(type, "type");
        return DistanceUnitType.valueOf(type);
    }

    public final int getExploreFilterType() {
        return SPUtils.getInstance().getInt(KEY_EXPLORE_FILTER_TYPE, 0);
    }

    public final boolean getExplorePointSwitch() {
        return SPUtils.getInstance().getBoolean(KEY_EXPLORE_POINT_SWITCH, true);
    }

    public final boolean getExploreTrackSwitch() {
        return SPUtils.getInstance().getBoolean(KEY_EXPLORE_TRACK_SWITCH, true);
    }

    @Nullable
    public final Point getLocation() {
        String string = SPUtils.getInstance().getString("LOCATION");
        if (string == null) {
            return null;
        }
        return Point.fromJson(string);
    }

    public final boolean getLogSwitch() {
        return SPUtils.getInstance().getBoolean(KEY_LOG_SWITCH, true);
    }

    @NotNull
    public final MapStyle getMapStyle() {
        String style = SPUtils.getInstance().getString(KEY_MAP_STYLE, CarbitMapSDK.INSTANCE.getDefaultMapStyle().name());
        Intrinsics.i(style, "style");
        return MapStyle.valueOf(style);
    }

    public final boolean getSavedLogsSwitch() {
        return SPUtils.getInstance().getBoolean(KEY_SAVED_LOGS_SWITCH, true);
    }

    public final boolean getSavedPlansSwitch() {
        return SPUtils.getInstance().getBoolean(KEY_SAVED_PLANS_SWITCH, true);
    }

    @NotNull
    public final SkinType getSkinType() {
        String string = SPUtils.getInstance().getString(KEY_SKIN_TYPE, SkinType.AUTOMATIC.name());
        Intrinsics.i(string, "getInstance().getString(… SkinType.AUTOMATIC.name)");
        return SkinType.valueOf(string);
    }

    public final boolean getTrafficSwitch() {
        return SPUtils.getInstance().getBoolean(KEY_TRAFFIC_SWITCH, true);
    }

    public final boolean getVoiceSwitch() {
        return SPUtils.getInstance().getBoolean(KEY_VOICE_SWITCH, true);
    }

    public final boolean isMetricUnits() {
        int i7 = WhenMappings.$EnumSwitchMapping$0[getDistanceUnit().ordinal()];
        if (i7 == 1) {
            return true;
        }
        if (i7 != 2) {
            String country = Locale.getDefault().getCountry();
            L.d("MapSettingUtil", Intrinsics.s("current country is: ", country));
            if (!kotlin.collections.f.g(LocaleUnitResolver.ImperialCountryCode.US, "LY", LocaleUnitResolver.ImperialCountryCode.MYANMAR).contains(country)) {
                return true;
            }
        }
        return false;
    }

    public final void saveDestinationPoint(@Nullable Point point) {
        if (point == null) {
            SPUtils.getInstance().remove(KEY_DESTINATION_LATITUDE);
            SPUtils.getInstance().remove(KEY_DESTINATION_LONGITUDE);
        } else {
            SPUtils.getInstance().put(KEY_DESTINATION_LATITUDE, (float) point.latitude());
            SPUtils.getInstance().put(KEY_DESTINATION_LONGITUDE, (float) point.longitude());
        }
    }

    public final void set3DSwitch(boolean on) {
        SPUtils.getInstance().put(KEY_3D_SWITCH, on);
    }

    public final void setAutoTrackSwitch(boolean on) {
        SPUtils.getInstance().put(KEY_AUTO_TRACK_SWITCH, on);
    }

    public final void setDistanceUnit(@NotNull DistanceUnitType value) {
        Intrinsics.j(value, "value");
        SPUtils.getInstance().put(KEY_UNIT_DISTANCE, value.name());
    }

    public final void setExploreFilterType(int type) {
        SPUtils.getInstance().put(KEY_EXPLORE_FILTER_TYPE, type);
    }

    public final void setExplorePointSwitch(boolean on) {
        SPUtils.getInstance().put(KEY_EXPLORE_POINT_SWITCH, on);
    }

    public final void setExploreTrackSwitch(boolean on) {
        SPUtils.getInstance().put(KEY_EXPLORE_TRACK_SWITCH, on);
    }

    public final void setLocation(@NotNull Point point) {
        Intrinsics.j(point, "point");
        SPUtils.getInstance().put("LOCATION", point.toJson());
    }

    public final void setLogSwitch(boolean on) {
        SPUtils.getInstance().put(KEY_LOG_SWITCH, on);
    }

    public final void setMapStyle(@NotNull MapStyle mapStyle) {
        Intrinsics.j(mapStyle, "mapStyle");
        SPUtils.getInstance().put(KEY_MAP_STYLE, mapStyle.name());
    }

    public final void setSavedLogsSwitch(boolean on) {
        SPUtils.getInstance().put(KEY_SAVED_LOGS_SWITCH, on);
    }

    public final void setSavedPlansSwitch(boolean on) {
        SPUtils.getInstance().put(KEY_SAVED_PLANS_SWITCH, on);
    }

    public final void setSkinType(@NotNull SkinType type) {
        Intrinsics.j(type, "type");
        SPUtils.getInstance().put(KEY_SKIN_TYPE, type.name());
    }

    public final void setTrafficSwitch(boolean on) {
        SPUtils.getInstance().put(KEY_TRAFFIC_SWITCH, on);
    }

    public final void setVoiceSwitch(boolean on) {
        SPUtils.getInstance().put(KEY_VOICE_SWITCH, on);
    }
}
