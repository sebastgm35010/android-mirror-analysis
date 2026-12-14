package net.easyconn.carman.bridge;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class BMapBridge implements BMapBridgeInterface {
    public static final String PREFERENCE_AVOID_REVERSAL = "规避逆行";
    public static final String PREFERENCE_AVOID_TRAFFIC_JAM = "躲避拥堵";
    public static final String PREFERENCE_DEFAULT = "智能推荐";
    public static final String PREFERENCE_DISTANCE_FIRST = "最短距离";
    public static final String PREFERENCE_ECONOMIC_ROUTE = "省钱路线";
    public static final String PREFERENCE_NOHIGHWAY = "不走高速";
    public static final String PREFERENCE_NOTOLL = "少收费";
    public static final String PREFERENCE_ROAD_FIRST = "高速优先";
    public static final String PREFERENCE_TIME_FIRST = "时间优先";
    private static final String TAG = "BMapBridge";
    private BMapBridgeInterface mImpl;

    public enum Action {
        SHOW(0),
        UPDATE(1),
        HIDE(2);

        public final int value;

        Action(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    private static class BMapBridgeHolder {
        private static final BMapBridge INSTANCE = new BMapBridge();

        private BMapBridgeHolder() {
        }
    }

    public static class BNavLineInfo {
        public Drawable drawable;
        public String resName;

        public Drawable getDrawable() {
            return this.drawable;
        }

        public String getResName() {
            return this.resName;
        }

        public void setDrawable(Drawable drawable) {
            this.drawable = drawable;
        }

        public void setResName(String str) {
            this.resName = str;
        }
    }

    public static class BNaviGuideInfo {
        private String roadName = null;
        private int distance = 0;
        private boolean isExitRoad = false;

        @Nullable
        private Bitmap turnIcon = null;
        private String turnIconName = null;

        public int getDistance() {
            return this.distance;
        }

        public String getRoadName() {
            return this.roadName;
        }

        @Nullable
        public Bitmap getTurnIcon() {
            return this.turnIcon;
        }

        public String getTurnIconName() {
            return this.turnIconName;
        }

        public boolean isExitRoad() {
            return this.isExitRoad;
        }

        public void setDistance(int i7) {
            this.distance = i7;
        }

        public void setExitRoad(boolean z6) {
            this.isExitRoad = z6;
        }

        public void setRoadName(String str) {
            this.roadName = str;
        }

        public void setTurnIcon(@Nullable Bitmap bitmap) {
            this.turnIcon = bitmap;
        }

        public void setTurnIconName(String str) {
            this.turnIconName = str;
        }

        public String toString() {
            return "到下个路口进入——" + this.roadName + " 还有 " + this.distance + "m  iconName " + this.turnIconName;
        }
    }

    public static class BNaviLocation {
        public double accuracy;
        public double altitude;
        public float direction;
        public double latitude;
        public double longitude;
        public double satellitesNum;
        public float speed;
        public long time;

        public double getAccuracy() {
            return this.accuracy;
        }

        public double getAltitude() {
            return this.altitude;
        }

        public float getDirection() {
            return this.direction;
        }

        public double getLatitude() {
            return this.latitude;
        }

        public double getLongitude() {
            return this.longitude;
        }

        public double getSatellitesNum() {
            return this.satellitesNum;
        }

        public float getSpeed() {
            return this.speed;
        }

        public long getTime() {
            return this.time;
        }

        public void setAccuracy(double d7) {
            this.accuracy = d7;
        }

        public void setAltitude(double d7) {
            this.altitude = d7;
        }

        public void setDirection(float f7) {
            this.direction = f7;
        }

        public void setLatitude(double d7) {
            this.latitude = d7;
        }

        public void setLongitude(double d7) {
            this.longitude = d7;
        }

        public void setSatellitesNum(double d7) {
            this.satellitesNum = d7;
        }

        public void setSpeed(float f7) {
            this.speed = f7;
        }

        public void setTime(long j7) {
            this.time = j7;
        }

        public String toString() {
            return "BNaviLocation{longitude=" + this.longitude + ", latitude=" + this.latitude + ", speed=" + this.speed + ", time=" + this.time + ", direction=" + this.direction + ", altitude=" + this.altitude + ", accuracy=" + this.accuracy + ", satellitesNum=" + this.satellitesNum + '}';
        }
    }

    public interface BikeDataInterface {
        default void onArriveDest() {
        }

        default void onGetRouteDetailInfo(IBikeRouteDetailInfo iBikeRouteDetailInfo) {
        }

        default void onGpsStatusChange(CharSequence charSequence, Drawable drawable) {
        }

        default void onNaviExit() {
        }

        default void onNaviLocationUpdate() {
        }

        default void onReRouteComplete() {
        }

        default void onRemainDistanceUpdate(int i7) {
        }

        default void onRemainTimeUpdate(int i7) {
        }

        default void onRoadGuideTextUpdate(CharSequence charSequence, CharSequence charSequence2) {
        }

        default void onRouteFarAway(CharSequence charSequence, Drawable drawable) {
        }

        default void onRouteGuideIconInfoUpdate(IBikeRouteIconInfo iBikeRouteIconInfo) {
        }

        default void onRouteGuideIconUpdate(Drawable drawable) {
        }

        default void onRouteGuideKind(int i7) {
        }

        default void onRoutePlanYawing(CharSequence charSequence, Drawable drawable) {
        }

        default void onSimpleMapInfoUpdate(IBikeSimpleMapInfo iBikeSimpleMapInfo) {
        }

        default void onVibrate() {
        }

        default void onRemainDistanceUpdate(CharSequence charSequence) {
        }

        default void onRemainTimeUpdate(CharSequence charSequence) {
        }
    }

    public static class BikeNaviInfo {
        public IBikeRouteDetailInfo bikeRouteDetailInfo;
        public IBikeSimpleMapInfo bikeSimpleMapInfo;
        public String guideOne;
        public String guideTwo;
        public int remainDistance;
        public String remainDistanceStr;
        public int remainTime;
        public String remainTimeStr;
        public IBikeRouteIconInfo routeIconInfo;

        public IBikeRouteDetailInfo getBikeRouteDetailInfo() {
            return this.bikeRouteDetailInfo;
        }

        public IBikeSimpleMapInfo getBikeSimpleMapInfo() {
            return this.bikeSimpleMapInfo;
        }

        public String getGuideOne() {
            return this.guideOne;
        }

        public String getGuideTwo() {
            return this.guideTwo;
        }

        public int getRemainDistance() {
            return this.remainDistance;
        }

        public String getRemainDistanceStr() {
            return this.remainDistanceStr;
        }

        public int getRemainTime() {
            return this.remainTime;
        }

        public String getRemainTimeStr() {
            return this.remainTimeStr;
        }

        public IBikeRouteIconInfo getRouteIconInfo() {
            return this.routeIconInfo;
        }

        public void setBikeRouteDetailInfo(IBikeRouteDetailInfo iBikeRouteDetailInfo) {
            this.bikeRouteDetailInfo = iBikeRouteDetailInfo;
        }

        public void setBikeSimpleMapInfo(IBikeSimpleMapInfo iBikeSimpleMapInfo) {
            this.bikeSimpleMapInfo = iBikeSimpleMapInfo;
        }

        public void setGuideOne(String str) {
            this.guideOne = str;
        }

        public void setGuideTwo(String str) {
            this.guideTwo = str;
        }

        public void setRemainDistance(int i7) {
            this.remainDistance = i7;
        }

        public void setRemainDistanceStr(String str) {
            this.remainDistanceStr = str;
        }

        public void setRemainTime(int i7) {
            this.remainTime = i7;
        }

        public void setRemainTimeStr(String str) {
            this.remainTimeStr = str;
        }

        public void setRouteIconInfo(IBikeRouteIconInfo iBikeRouteIconInfo) {
            this.routeIconInfo = iBikeRouteIconInfo;
        }
    }

    public enum BikePreference implements Preference {
        DEFAULT(0, BMapBridge.PREFERENCE_DEFAULT),
        AVOID_REVERSAL(3, BMapBridge.PREFERENCE_AVOID_REVERSAL);

        public final String name;
        public final int value;

        BikePreference(int i7, String str) {
            this.value = i7;
            this.name = str;
        }

        @Override // net.easyconn.carman.bridge.BMapBridge.Preference
        public String getName() {
            return this.name;
        }

        @Override // net.easyconn.carman.bridge.BMapBridge.Preference
        public int getValue() {
            return this.value;
        }
    }

    public static class EnlargeMapInfo {
        public Action enlargeAction;
        public View enlargeMap;
        public int progress;
        public String remainDistance;
        public String remainUnit;
        public String roadName;
        public SpannableStringBuilder spannableStringBuilder;
        public Drawable turnIcon;

        public Action getEnlargeAction() {
            return this.enlargeAction;
        }

        public View getEnlargeMap() {
            return this.enlargeMap;
        }

        public int getProgress() {
            return this.progress;
        }

        public String getRemainDistance() {
            return this.remainDistance;
        }

        public String getRemainUnit() {
            return this.remainUnit;
        }

        public String getRoadName() {
            return this.roadName;
        }

        public SpannableStringBuilder getSpannableStringBuilder() {
            return this.spannableStringBuilder;
        }

        public Drawable getTurnIcon() {
            return this.turnIcon;
        }

        public void setEnlargeAction(Action action) {
            this.enlargeAction = action;
        }

        public void setEnlargeMap(View view) {
            this.enlargeMap = view;
        }

        public void setProgress(int i7) {
            this.progress = i7;
        }

        public void setRemainDistance(String str) {
            this.remainDistance = str;
        }

        public void setRemainUnit(String str) {
            this.remainUnit = str;
        }

        public void setRoadName(String str) {
            this.roadName = str;
        }

        public void setSpannableStringBuilder(SpannableStringBuilder spannableStringBuilder) {
            this.spannableStringBuilder = spannableStringBuilder;
        }

        public void setTurnIcon(Drawable drawable) {
            this.turnIcon = drawable;
        }
    }

    public static class HighwayPanelInfo {
        public static final int AREA_TYPE_CHARGE_SERVICE = 7;
        public static final int AREA_TYPE_CHARGE_STATION = 6;
        public static final int AREA_TYPE_ENTRY = 2;
        public static final int AREA_TYPE_EXIT = 3;
        public static final int AREA_TYPE_FASTWAY_EXIT = 5;
        public static final int AREA_TYPE_NORMAL_SERVICE = 4;
        public static final int AREA_TYPE_TOLL_STATION = 1;
        private List<Integer> iconArray;
        private String name;
        private String remainDistStr;
        private String remainDistUnitKm;
        private List<Integer> serviceAreaType;
        private int type;

        public List<Integer> getIconArray() {
            return this.iconArray;
        }

        public String getName() {
            return this.name;
        }

        public String getRemainDistStr() {
            return this.remainDistStr;
        }

        public String getRemainDistUnitKm() {
            return this.remainDistUnitKm;
        }

        public List<Integer> getServiceAreaType() {
            return this.serviceAreaType;
        }

        public int getType() {
            return this.type;
        }

        public void setIconArray(List<Integer> list) {
            this.iconArray = list;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setRemainDistStr(String str) {
            this.remainDistStr = str;
        }

        public void setRemainDistUnitKm(String str) {
            this.remainDistUnitKm = str;
        }

        public void setServiceAreaType(List<Integer> list) {
            this.serviceAreaType = list;
        }

        public void setType(int i7) {
            this.type = i7;
        }

        public String toString() {
            return "HighwayPanelInfo{name='" + this.name + "', type=" + this.type + ", serviceAreaType=" + this.serviceAreaType + ", remainDistStr='" + this.remainDistStr + "', remainDistUnitKm='" + this.remainDistUnitKm + "', iconArray=" + this.iconArray + '}';
        }
    }

    public static class HighwayPanelModel {
        private HighwayPanelInfo bottomPanel;
        private HighwayPanelInfo topPanel;

        public HighwayPanelModel(HighwayPanelInfo highwayPanelInfo, HighwayPanelInfo highwayPanelInfo2) {
            this.topPanel = highwayPanelInfo;
            this.bottomPanel = highwayPanelInfo2;
        }

        public HighwayPanelInfo getBottomPanel() {
            return this.bottomPanel;
        }

        public HighwayPanelInfo getTopPanel() {
            return this.topPanel;
        }

        public void setBottomPanel(HighwayPanelInfo highwayPanelInfo) {
            this.bottomPanel = highwayPanelInfo;
        }

        public void setTopPanel(HighwayPanelInfo highwayPanelInfo) {
            this.topPanel = highwayPanelInfo;
        }
    }

    public static class IBikeRouteDetailInfo {
        public float altitude;
        public double avSpeed;
        public float diffAltitude;
        public double maxSpeed;
        public double speed;

        public float getAltitude() {
            return this.altitude;
        }

        public double getAvSpeed() {
            return this.avSpeed;
        }

        public float getDiffAltitude() {
            return this.diffAltitude;
        }

        public double getMaxSpeed() {
            return this.maxSpeed;
        }

        public double getSpeed() {
            return this.speed;
        }

        public void setAltitude(float f7) {
            this.altitude = f7;
        }

        public void setAvSpeed(double d7) {
            this.avSpeed = d7;
        }

        public void setDiffAltitude(float f7) {
            this.diffAltitude = f7;
        }

        public void setMaxSpeed(double d7) {
            this.maxSpeed = d7;
        }

        public void setSpeed(double d7) {
            this.speed = d7;
        }
    }

    public static class IBikeRouteIconInfo {
        public Drawable iconDrawable;
        public String iconName;

        public Drawable getIconDrawable() {
            return this.iconDrawable;
        }

        public String getIconName() {
            return this.iconName;
        }

        public void setIconDrawable(Drawable drawable) {
            this.iconDrawable = drawable;
        }

        public void setIconName(String str) {
            this.iconName = str;
        }
    }

    public static class IBikeSimpleMapInfo {
        public int distToNextGP;
        public String nextRouteName;
        public boolean nextStepTurnMsg;
        public int paragraphLength;

        public int getDistToNextGP() {
            return this.distToNextGP;
        }

        public String getNextRouteName() {
            return this.nextRouteName;
        }

        public int getParagraphLength() {
            return this.paragraphLength;
        }

        public boolean isNextStepTurnMsg() {
            return this.nextStepTurnMsg;
        }

        public void setDistToNextGP(int i7) {
            this.distToNextGP = i7;
        }

        public void setNextRouteName(String str) {
            this.nextRouteName = str;
        }

        public void setNextStepTurnMsg(boolean z6) {
            this.nextStepTurnMsg = z6;
        }

        public void setParagraphLength(int i7) {
            this.paragraphLength = i7;
        }
    }

    public interface LicenseListener {
        void onError(int i7, String str);

        void onSuccess(boolean z6);
    }

    public interface MainSideParams {
        public static final int ALL_DISMISS = 0;
        public static final int MAIN_ROAD = 1;
        public static final int ON_BRIDGE = 4;
        public static final int ON_BRIDGE_MAIN_ROAD = 5;
        public static final int ON_BRIDGE_SIDE_ROAD = 6;
        public static final int SIDE_ROAD = 2;
        public static final int UNDER_BRIDGE = 8;
        public static final int UNDER_BRIDGE_SIDE_ROAD = 10;
    }

    public enum MapType {
        PHONE(1),
        MOTO(2),
        CAR(4),
        SPLIT(8),
        GROUP(16),
        MOTO_FIND_CAR(32),
        MOTO_ROUTE(64),
        MOTO_ADVANCED(128);

        private final int type;

        MapType(int i7) {
            this.type = i7;
        }

        public int getType() {
            return this.type;
        }
    }

    public interface NaviDataInterface {
        default void onArriveDestination() {
        }

        default void onArrivedWayPoint(int i7) {
        }

        default void onAutoScaleChanged(boolean z6) {
        }

        default void onCarLogoToEndRedLineChanged(boolean z6) {
        }

        default void onDayNightChanged(int i7) {
        }

        default void onDiyVoiceModeChanged(int i7) {
        }

        default void onEnlargeMapUpdate(EnlargeMapInfo enlargeMapInfo) {
        }

        default void onFastExitWayInfoUpdate(int i7, String str, int i8, String str2) {
        }

        default void onFullViewModeChanged(int i7) {
        }

        default void onGuideInfoUpdate(@NonNull BNaviGuideInfo bNaviGuideInfo) {
        }

        default void onGuideModeChanged(int i7) {
        }

        default void onGuideViewModeChanged(int i7) {
        }

        default void onHeavyTraffic() {
        }

        @Deprecated
        default void onHighWayInfoUpdate(int i7, String str) {
        }

        default void onLaneInfoUpdate(int i7, List<BNavLineInfo> list) {
        }

        default void onLocationChange(NaviLocation naviLocation) {
        }

        default void onMainRouteChange(int i7) {
        }

        default void onMainSideBridgeUpdate(int i7) {
        }

        default void onMapStateChange(int i7) {
        }

        default void onNaviGuideEnd() {
        }

        default void onNotificationShow(String str) {
        }

        default void onOverSpeed(int i7, int i8) {
        }

        default void onPreferChanged(int i7) {
        }

        default void onRemainInfoUpdate(int i7, int i8) {
        }

        default void onRoadConditionInfoUpdate(double d7, String str) {
        }

        default void onRoadEnlargeViewChanged(boolean z6) {
        }

        default void onRoadNameUpdate(String str) {
        }

        default void onSpeedUpdate(int i7, int i8) {
        }

        default void onStartYawing(String str) {
        }

        default void onViaListRemainInfoUpdate(int[] iArr, int[] iArr2) {
        }

        default void onVoiceModeChanged(int i7) {
        }

        default void onYawingArriveViaPoint(int i7) {
        }

        default void onYawingSuccess() {
        }

        default void onHighWayInfoUpdate(int i7, HighwayPanelModel highwayPanelModel) {
        }
    }

    public static class NaviLocation {
        public double accuracy;
        public double altitude;
        public float direction;
        public double latitude;
        public double longitude;
        public int satellitesNum;
        public float speed;
        public long time;

        public double getAccuracy() {
            return this.accuracy;
        }

        public double getAltitude() {
            return this.altitude;
        }

        public float getDirection() {
            return this.direction;
        }

        public double getLatitude() {
            return this.latitude;
        }

        public double getLongitude() {
            return this.longitude;
        }

        public int getSatellitesNum() {
            return this.satellitesNum;
        }

        public float getSpeed() {
            return this.speed;
        }

        public long getTime() {
            return this.time;
        }

        public void setAccuracy(double d7) {
            this.accuracy = d7;
        }

        public void setAltitude(double d7) {
            this.altitude = d7;
        }

        public void setDirection(float f7) {
            this.direction = f7;
        }

        public void setLatitude(double d7) {
            this.latitude = d7;
        }

        public void setLongitude(double d7) {
            this.longitude = d7;
        }

        public void setSatellitesNum(int i7) {
            this.satellitesNum = i7;
        }

        public void setSpeed(float f7) {
            this.speed = f7;
        }

        public void setTime(long j7) {
            this.time = j7;
        }
    }

    public enum NaviPreference implements Preference {
        DEFAULT(1, BMapBridge.PREFERENCE_DEFAULT),
        NOHIGHWAY(4, BMapBridge.PREFERENCE_NOHIGHWAY),
        NOTOLL(8, BMapBridge.PREFERENCE_NOTOLL),
        AVOID_TRAFFIC_JAM(16, BMapBridge.PREFERENCE_AVOID_TRAFFIC_JAM),
        DISTANCE_FIRST(128, BMapBridge.PREFERENCE_DISTANCE_FIRST),
        TIME_FIRST(256, BMapBridge.PREFERENCE_TIME_FIRST),
        ROAD_FIRST(512, BMapBridge.PREFERENCE_ROAD_FIRST),
        ECONOMIC_ROUTE(1024, BMapBridge.PREFERENCE_ECONOMIC_ROUTE);

        public final String name;
        public final int value;

        NaviPreference(int i7, String str) {
            this.value = i7;
            this.name = str;
        }

        @Override // net.easyconn.carman.bridge.BMapBridge.Preference
        public String getName() {
            return this.name;
        }

        @Override // net.easyconn.carman.bridge.BMapBridge.Preference
        public int getValue() {
            return this.value;
        }
    }

    public interface NaviViewInterface {
        default void onBottomBarClick(int i7) {
        }

        default void onFloatViewClicked() {
        }

        default void onFullViewButtonClick(boolean z6) {
        }

        default void onFullViewWindowClick(boolean z6) {
        }

        default void onMainInfoPanCLick() {
        }

        default void onMapClicked(double d7, double d8) {
        }

        default void onMapMoved() {
        }

        default void onNaviBackClick() {
        }

        default void onNaviSettingClick() {
        }

        default void onNaviTurnClick() {
        }

        default void onRefreshBtnClick() {
        }

        default void onZoomLevelChange(int i7) {
        }
    }

    public static class NavigationInfo {
        public String currentRoad;
        public EnlargeMapInfo enlargeMapInfo;
        public Action highwayAction;
        public HighwayPanelModel highwayPanelModel;
        public NaviLocation location;
        public Action navLineAction;
        public List<BNavLineInfo> navLineItems;
        public BNaviGuideInfo naviGuideInfo;
        public int remainDistance;
        public int remainTime;
        public int speed = -1;
        public int speedLimit;

        public String getCurrentRoad() {
            return this.currentRoad;
        }

        public EnlargeMapInfo getEnlargeMapInfo() {
            return this.enlargeMapInfo;
        }

        public Action getHighwayAction() {
            return this.highwayAction;
        }

        public HighwayPanelModel getHighwayPanelModel() {
            return this.highwayPanelModel;
        }

        public NaviLocation getLocation() {
            return this.location;
        }

        public Action getNavLineAction() {
            return this.navLineAction;
        }

        public List<BNavLineInfo> getNavLineItems() {
            return this.navLineItems;
        }

        public BNaviGuideInfo getNaviGuideInfo() {
            return this.naviGuideInfo;
        }

        public int getRemainDistance() {
            return this.remainDistance;
        }

        public int getRemainTime() {
            return this.remainTime;
        }

        public int getSpeed() {
            return this.speed;
        }

        public int getSpeedLimit() {
            return this.speedLimit;
        }

        public void setCurrentRoad(String str) {
            this.currentRoad = str;
        }

        public void setEnlargeMapInfo(EnlargeMapInfo enlargeMapInfo) {
            this.enlargeMapInfo = enlargeMapInfo;
        }

        public void setHighwayAction(Action action) {
            this.highwayAction = action;
        }

        public void setHighwayPanelModel(HighwayPanelModel highwayPanelModel) {
            this.highwayPanelModel = highwayPanelModel;
        }

        public void setLocation(NaviLocation naviLocation) {
            this.location = naviLocation;
        }

        public void setNavLineAction(Action action) {
            this.navLineAction = action;
        }

        public void setNavLineItems(List<BNavLineInfo> list) {
            this.navLineItems = list;
        }

        public void setNaviGuideInfo(BNaviGuideInfo bNaviGuideInfo) {
            this.naviGuideInfo = bNaviGuideInfo;
        }

        public void setRemainDistance(int i7) {
            this.remainDistance = i7;
        }

        public void setRemainTime(int i7) {
            this.remainTime = i7;
        }

        public void setSpeed(int i7) {
            this.speed = i7;
        }

        public void setSpeedLimit(int i7) {
            this.speedLimit = i7;
        }
    }

    public interface OnMapStatusCallback {
        default void onMapLoaded(int i7, long j7) {
        }

        default void onMapResume(int i7) {
        }
    }

    public interface OnNaviStatusCallback {
        default void onExitRoutePlan() {
        }

        default void onHomeClick(int i7) {
        }

        default void onNaviExit(StopType stopType) {
        }

        default void onNaviStart(StartType startType) {
        }

        default void onRefuseProtocol() {
        }
    }

    public interface OnSearchResultCallback {
        void onGetPoiDetailResult(@NonNull String str, @NonNull List<SuggestionInfo> list);
    }

    public interface Preference {
        String getName();

        int getValue();
    }

    public interface RouteClickedListener {
        void routeClicked(int i7);
    }

    public interface RoutePlanListener {
        default void onParseRouteSuccess() {
        }

        default void onRoutePlanFailed(int i7, String str) {
        }

        default void onRoutePlanStart() {
        }

        default void onRoutePlanSuccess() {
        }
    }

    public static class RoutePlanNode implements Cloneable {
        public String description;
        public double latitude;
        public double longitude;
        public String name;
        public String uid;

        public RoutePlanNode() {
        }

        public String toString() {
            return "RoutePlanNode{latitude=" + this.latitude + ", longitude=" + this.longitude + ", name='" + this.name + "', description='" + this.description + "', uid='" + this.uid + "'}";
        }

        public RoutePlanNode(double d7, double d8) {
            this.latitude = d7;
            this.longitude = d8;
        }

        @NonNull
        public RoutePlanNode clone() throws CloneNotSupportedException {
            return (RoutePlanNode) super.clone();
        }

        public RoutePlanNode(double d7, double d8, String str, String str2, String str3) {
            this.latitude = d7;
            this.longitude = d8;
            this.name = str;
            this.description = str2;
            this.uid = str3;
        }
    }

    public enum RoutePlanType {
        DEFAULT,
        AUTO,
        SPEECH
    }

    public interface RoutePreferenceChangeListener {
        void onRoutePreferenceChange();
    }

    public enum StartType {
        DEFAULT,
        CLICK,
        SPEECH
    }

    public enum StopType {
        DEFAULT,
        CLICK,
        SPEECH,
        AUTH
    }

    public static class SuggestionInfo {
        public String address;
        public String city;
        public String distance;
        public String district;
        public boolean isSearchForResult;
        public String key;
        public double latitude;
        public double longitude;
        public String tag;
        public String uid;

        public String getAddress() {
            return this.address;
        }

        public String getCity() {
            return this.city;
        }

        public String getDistance() {
            return this.distance;
        }

        public String getDistrict() {
            return this.district;
        }

        public String getKey() {
            return this.key;
        }

        public double getLatitude() {
            return this.latitude;
        }

        public double getLongitude() {
            return this.longitude;
        }

        public String getTag() {
            return this.tag;
        }

        public String getUid() {
            return this.uid;
        }

        public boolean isSearchForResult() {
            return this.isSearchForResult;
        }

        public void setAddress(String str) {
            this.address = str;
        }

        public void setCity(String str) {
            this.city = str;
        }

        public void setDistance(String str) {
            this.distance = str;
        }

        public void setDistrict(String str) {
            this.district = str;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setLatitude(double d7) {
            this.latitude = d7;
        }

        public void setLongitude(double d7) {
            this.longitude = d7;
        }

        public void setSearchForResult(boolean z6) {
            this.isSearchForResult = z6;
        }

        public void setTag(String str) {
            this.tag = str;
        }

        public void setUid(String str) {
            this.uid = str;
        }

        public String toString() {
            return "SuggestionInfo{key='" + this.key + "', city='" + this.city + "', district='" + this.district + "', latitude=" + this.latitude + ", longitude=" + this.longitude + ", uid='" + this.uid + "', tag='" + this.tag + "', address='" + this.address + "', distance='" + this.distance + "', isSearchForResult=" + this.isSearchForResult + '}';
        }
    }

    public enum Vehicle {
        CAR(1),
        MOTOR(2),
        BIKE(3);

        public final int value;

        Vehicle(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static BMapBridge get() {
        return BMapBridgeHolder.INSTANCE;
    }

    public boolean enableBMap() {
        return this.mImpl != null;
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public boolean getAuthKeyResult() {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            return bMapBridgeInterface.getAuthKeyResult();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public boolean getAuthMiniResult() {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            return bMapBridgeInterface.getAuthMiniResult();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    @Nullable
    public BikeNaviInfo getBikeNaviInfo() {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            return bMapBridgeInterface.getBikeNaviInfo();
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    @Nullable
    public NavigationInfo getNavigationInfo() {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            return bMapBridgeInterface.getNavigationInfo();
        }
        return null;
    }

    @NonNull
    public List<String> getRoutePlanAllPreference() {
        return getVehicleType() == Vehicle.BIKE ? Arrays.asList(PREFERENCE_DEFAULT, PREFERENCE_AVOID_REVERSAL) : Arrays.asList(PREFERENCE_DEFAULT, PREFERENCE_NOHIGHWAY, PREFERENCE_NOTOLL, PREFERENCE_AVOID_TRAFFIC_JAM, PREFERENCE_DISTANCE_FIRST, PREFERENCE_TIME_FIRST, PREFERENCE_ROAD_FIRST, PREFERENCE_ECONOMIC_ROUTE);
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    @Nullable
    public RoutePlanInfo getRoutePlanInfo() {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            return bMapBridgeInterface.getRoutePlanInfo();
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    @NonNull
    public Vehicle getVehicleType() {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        return bMapBridgeInterface != null ? bMapBridgeInterface.getVehicleType() : Vehicle.MOTOR;
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void initialize(@NonNull Application application, boolean z6, boolean z7, @Nullable LicenseListener licenseListener) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.initialize(application, z6, z7, licenseListener);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public boolean isNavigation() {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            return bMapBridgeInterface.isNavigation();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void loadMiniAuth(@NonNull String str, @NonNull String str2, @Nullable LicenseListener licenseListener) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.loadMiniAuth(str, str2, licenseListener);
        }
    }

    public BikePreference nameBikePreferenceOf(String str) {
        if (PREFERENCE_DEFAULT.equals(str)) {
            return BikePreference.DEFAULT;
        }
        return PREFERENCE_AVOID_REVERSAL.equals(str) ? BikePreference.AVOID_REVERSAL : BikePreference.DEFAULT;
    }

    public NaviPreference nameNaviPreferenceOf(String str) {
        if (PREFERENCE_DEFAULT.equals(str)) {
            return NaviPreference.DEFAULT;
        }
        if (PREFERENCE_NOHIGHWAY.equals(str)) {
            return NaviPreference.NOHIGHWAY;
        }
        if (PREFERENCE_NOTOLL.equals(str)) {
            return NaviPreference.NOTOLL;
        }
        if (PREFERENCE_AVOID_TRAFFIC_JAM.equals(str)) {
            return NaviPreference.AVOID_TRAFFIC_JAM;
        }
        if (PREFERENCE_DISTANCE_FIRST.equals(str)) {
            return NaviPreference.DISTANCE_FIRST;
        }
        if (PREFERENCE_TIME_FIRST.equals(str)) {
            return NaviPreference.TIME_FIRST;
        }
        if (PREFERENCE_ROAD_FIRST.equals(str)) {
            return NaviPreference.ROAD_FIRST;
        }
        return PREFERENCE_ECONOMIC_ROUTE.equals(str) ? NaviPreference.ECONOMIC_ROUTE : NaviPreference.DEFAULT;
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void onExitRoutePlan() {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.onExitRoutePlan();
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void planRoute(RoutePlanInfo routePlanInfo) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.planRoute(routePlanInfo);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void registerBikeDataCallBack(BikeDataInterface bikeDataInterface) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.registerBikeDataCallBack(bikeDataInterface);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void registerMapStatusCallback(OnMapStatusCallback onMapStatusCallback) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.registerMapStatusCallback(onMapStatusCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void registerNaviDataCallBack(NaviDataInterface naviDataInterface) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.registerNaviDataCallBack(naviDataInterface);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void registerNaviStatusCallback(OnNaviStatusCallback onNaviStatusCallback) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.registerNaviStatusCallback(onNaviStatusCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void registerNaviViewCallBack(NaviViewInterface naviViewInterface) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.registerNaviViewCallBack(naviViewInterface);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void registerPreferenceCallback(RoutePreferenceChangeListener routePreferenceChangeListener) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.registerPreferenceCallback(routePreferenceChangeListener);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void registerRoutePlanListener(RoutePlanListener routePlanListener) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.registerRoutePlanListener(routePlanListener);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void registerSearchResultListener(OnSearchResultCallback onSearchResultCallback) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.registerSearchResultListener(onSearchResultCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void release() {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.release();
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void searchSuggestion(@NonNull String str, @NonNull String str2) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.searchSuggestion(str, str2);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void setPreference(Preference preference) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.setPreference(preference);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void setVehicleType(Vehicle vehicle) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.setVehicleType(vehicle);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void startNavigation(@Nullable StartType startType) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.startNavigation(startType);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void stopNavigation(@Nullable StopType stopType) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.stopNavigation(stopType);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void unregisterBikeDataCallBack(BikeDataInterface bikeDataInterface) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.unregisterBikeDataCallBack(bikeDataInterface);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void unregisterMapStatusCallback(OnMapStatusCallback onMapStatusCallback) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.unregisterMapStatusCallback(onMapStatusCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void unregisterNaviDataCallBack(NaviDataInterface naviDataInterface) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.unregisterNaviDataCallBack(naviDataInterface);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void unregisterNaviStatusCallback(OnNaviStatusCallback onNaviStatusCallback) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.unregisterNaviStatusCallback(onNaviStatusCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void unregisterNaviViewCallBack(NaviViewInterface naviViewInterface) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.unregisterNaviViewCallBack(naviViewInterface);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void unregisterPreferenceCallback(RoutePreferenceChangeListener routePreferenceChangeListener) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.unregisterPreferenceCallback(routePreferenceChangeListener);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void unregisterRoutePlanListener(RoutePlanListener routePlanListener) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.unregisterRoutePlanListener(routePlanListener);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void unregisterSearchResultListener(OnSearchResultCallback onSearchResultCallback) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.unregisterSearchResultListener(onSearchResultCallback);
        }
    }

    public Action valueActionOf(int i7) {
        if (i7 != 0) {
            return i7 != 1 ? Action.HIDE : Action.UPDATE;
        }
        return Action.SHOW;
    }

    public BikePreference valueBikePreferenceOf(int i7) {
        return i7 != 3 ? BikePreference.DEFAULT : BikePreference.AVOID_REVERSAL;
    }

    public MapType valueMapOf(int i7) {
        if (i7 == 2) {
            return MapType.MOTO;
        }
        if (i7 == 4) {
            return MapType.CAR;
        }
        if (i7 == 8) {
            return MapType.SPLIT;
        }
        if (i7 == 16) {
            return MapType.GROUP;
        }
        if (i7 == 32) {
            return MapType.MOTO_FIND_CAR;
        }
        if (i7 != 64) {
            return i7 != 128 ? MapType.PHONE : MapType.MOTO_ADVANCED;
        }
        return MapType.MOTO_ROUTE;
    }

    public NaviPreference valueNaviPreferenceOf(int i7) {
        if (i7 == 1) {
            return NaviPreference.DEFAULT;
        }
        if (i7 == 4) {
            return NaviPreference.NOHIGHWAY;
        }
        if (i7 == 8) {
            return NaviPreference.NOTOLL;
        }
        if (i7 == 16) {
            return NaviPreference.AVOID_TRAFFIC_JAM;
        }
        if (i7 == 128) {
            return NaviPreference.DISTANCE_FIRST;
        }
        if (i7 == 256) {
            return NaviPreference.TIME_FIRST;
        }
        if (i7 != 512) {
            return i7 != 1024 ? NaviPreference.DEFAULT : NaviPreference.ECONOMIC_ROUTE;
        }
        return NaviPreference.ROAD_FIRST;
    }

    public Vehicle valueVehicleOf(int i7) {
        if (i7 == 1) {
            return Vehicle.CAR;
        }
        if (i7 != 2) {
            return i7 != 3 ? Vehicle.MOTOR : Vehicle.BIKE;
        }
        return Vehicle.MOTOR;
    }

    public static class RoutePlanInfo {
        public RoutePlanNode endNode;
        public Preference preference;
        public RoutePlanType routePlanType = RoutePlanType.DEFAULT;
        public RoutePlanNode startNode;

        public RoutePlanInfo() {
        }

        public RoutePlanNode getEndNode() {
            return this.endNode;
        }

        public Preference getPreference() {
            return this.preference;
        }

        public RoutePlanType getRoutePlanType() {
            return this.routePlanType;
        }

        public RoutePlanNode getStartNode() {
            return this.startNode;
        }

        @NonNull
        public String toString() {
            return "RoutePlanInfo{startNode=" + this.startNode + ", endNode=" + this.endNode + ", routePlanType=" + this.routePlanType + ", preference=" + this.preference + '}';
        }

        public RoutePlanInfo(RoutePlanNode routePlanNode, RoutePlanNode routePlanNode2) {
            this.startNode = routePlanNode;
            this.endNode = routePlanNode2;
        }
    }

    private BMapBridge() {
        String str = String.format("%sImpl", "net.carman.baidumap.bridge.BMapBridge");
        try {
            this.mImpl = (BMapBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void planRoute(Context context, RoutePlanInfo routePlanInfo) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.planRoute(context, routePlanInfo);
        }
    }

    @Override // net.easyconn.carman.bridge.BMapBridgeInterface
    public void setPreference(String str) {
        BMapBridgeInterface bMapBridgeInterface = this.mImpl;
        if (bMapBridgeInterface != null) {
            bMapBridgeInterface.setPreference(str);
        }
    }
}
