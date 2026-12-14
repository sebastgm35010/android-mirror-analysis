package net.easyconn.carman.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.entity.GPSLocation;
import com.carbit.map.sdk.entity.NavigationInfo;
import com.mapbox.api.directions.v5.models.ManeuverModifier;
import com.mapbox.api.directions.v5.models.StepManeuver;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.easyconn.carman.bridge.MapBoxNaviBridge;
import net.easyconn.carman.common.stats.field.NewMotion;

/* JADX INFO: loaded from: classes8.dex */
public class MapboxDataHelper implements Function1<NavigationInfo, Unit> {
    private static final int ICON_INDEX_UNDEFINED = 0;
    private static final int ICON_MAX_BLE = 53;
    private static final int ICON_MAX_PXC = 19;
    private static final String TAG = "MapboxDataHelper";
    private static MapboxDataHelper instance = null;
    public static boolean mDebugProtocolNew = true;

    @Nullable
    private HudDebugListener mHudDebugListener;
    private long starNavigationTime;
    public final List<NaviStateChangeListener> mStateChangeListener = new CopyOnWriteArrayList();
    private final Map<String, Integer> hudIconTypes = new HashMap<String, Integer>() { // from class: net.easyconn.carman.utils.MapboxDataHelper.1
        {
            put("turn_left", 2);
            put("turn_right", 3);
            put("turn_slight left", 4);
            put("turn_slight right", 5);
            put("turn_sharp left", 6);
            put("turn_sharp right", 7);
            put("turn_uturn", 8);
            put("turn_straight", 9);
            put("roundabout turn_", 11);
            put("exit roundabout_", 12);
            put("fork_left", 2);
            put("fork_right", 3);
            put("fork_slight left", 2);
            put("fork_slight right", 3);
            put("fork_sharp left", 2);
            put("fork_sharp right", 3);
            put("merge_left", 51);
            put("merge_right", 52);
            put("merge_slight left", 51);
            put("merge_slight right", 52);
            put("merge_sharp left", 51);
            put("merge_sharp right", 52);
            put("off ramp_left", 4);
            put("off ramp_right", 5);
            put("off ramp_slight left", 4);
            put("off ramp_slight right", 5);
            put("off ramp_sharp left", 4);
            put("off ramp_sharp right", 5);
            put("roundabout_left", 2);
            put("roundabout_right", 3);
            put("roundabout_straight", 11);
            put("roundabout_slight left", 2);
            put("roundabout_slight right", 3);
            put("roundabout_sharp left", 2);
            put("roundabout_sharp right", 3);
            put(StepManeuver.ARRIVE, 15);
            put("arrive_left", 15);
            put("arrive_right", 15);
            put("arrive_straight", 15);
        }
    };
    private final Map<String, Integer> hudIconTypesNew = new HashMap<String, Integer>() { // from class: net.easyconn.carman.utils.MapboxDataHelper.2
        {
            put(StepManeuver.ARRIVE, 15);
            put("arrive_left", 15);
            put("arrive_right", 15);
            put("arrive_straight", 15);
            put("depart_", 9);
            put("depart_left", 2);
            put("depart_right", 3);
            put("depart_straight", 9);
            put("end of road_left", 2);
            put("end of road_right", 3);
            put("fork_", 52);
            put("fork_left", 51);
            put("fork_right", 52);
            put("fork_slight left", 51);
            put("fork_slight right", 52);
            put("fork_sharp left", 51);
            put("fork_sharp right", 52);
            put("fork_straight", 52);
            put("merge_left", 4);
            put("merge_right", 5);
            put("merge_slight left", 4);
            put("merge_slight right", 5);
            put("merge_sharp left", 4);
            put("merge_sharp right", 5);
            put("off ramp_", 52);
            put("off ramp_left", 51);
            put("off ramp_right", 52);
            put("off ramp_slight left", 51);
            put("off ramp_slight right", 52);
            put("off ramp_sharp left", 51);
            put("off ramp_sharp right", 52);
            put("ramp_", 9);
            put("rotary_", 11);
            put("rotary_left", 54);
            put("rotary_right", 55);
            put("rotary_straight", 56);
            put("rotary_slight left", 79);
            put("rotary_slight right", 80);
            put("rotary_sharp left", 77);
            put("rotary_sharp right", 78);
            put("roundabout_", 11);
            put("roundabout_left", 54);
            put("roundabout_right", 55);
            put("roundabout_straight", 56);
            put("roundabout_slight left", 79);
            put("roundabout_slight right", 80);
            put("roundabout_sharp left", 77);
            put("roundabout_sharp right", 78);
            put("turn_left", 2);
            put("turn_right", 3);
            put("turn_sharp left", 6);
            put("turn_sharp right", 7);
            put("turn_slight left", 4);
            put("turn_slight right", 5);
            put("turn_straight", 9);
            put("turn_uturn", 8);
            put("_uturn", 8);
            put("roundabout turn_", 11);
            put("exit roundabout_", 12);
        }
    };
    private final int CHANNEL_TYPE_BLE = 1;
    private final int CHANNEL_TYPE_PXC = 2;
    private int maxNaviIconBle = 53;
    private long mLastHUDInfoSendTime = System.currentTimeMillis();
    private boolean canStartSendBleHudInfo = false;
    private final float ROTATION_ANGLE_0 = 0.0f;
    private final float ROTATION_ANGLE_45 = 45.0f;
    private final float ROTATION_ANGLE_90 = 90.0f;
    private final float ROTATION_ANGLE_135 = 135.0f;
    private final float ROTATION_ANGLE_180 = 180.0f;
    private final float ROTATION_ANGLE_225 = 225.0f;
    private final float ROTATION_ANGLE_270 = 270.0f;
    private final float ROTATION_ANGLE_315 = 315.0f;
    private final float ROTATION_ANGLE_360 = 360.0f;

    public interface HudDebugListener {
        void onHudInfoChange(String str, int i7);
    }

    public interface NaviStateChangeListener {
        void onChange(boolean z6);
    }

    private MapboxDataHelper() {
    }

    private q3.k createNaviInfo(NavigationInfo navigationInfo) {
        q3.k kVar = new q3.k();
        kVar.i(getNaviIconType(navigationInfo.getType(), navigationInfo.getModifier(), (float) navigationInfo.getDegrees(), 1));
        kVar.j((int) navigationInfo.getNextDistanceRemaining());
        kVar.n(navigationInfo.getNextIntention());
        kVar.l((int) navigationInfo.getDistanceRemaining());
        kVar.m((int) navigationInfo.getTotalTimeRemaining());
        L.d(TAG, "sendNaviInfo :   naviInfo = " + GsonUtils.toJson(kVar));
        return kVar;
    }

    private int getHudIconByKey(String str, boolean z6) {
        Integer num = z6 ? this.hudIconTypesNew.get(str) : this.hudIconTypes.get(str);
        if (num != null) {
            return num.intValue();
        }
        L.d(TAG, "not find target index");
        return 0;
    }

    public static MapboxDataHelper getInstance() {
        if (instance == null) {
            synchronized (MapboxDataHelper.class) {
                try {
                    if (instance == null) {
                        instance = new MapboxDataHelper();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    private int getModifierDefault(String str) {
        str.hashCode();
        switch (str) {
            case "slight right":
                return 5;
            case "sharp left":
                return 6;
            case "slight left":
                return 4;
            case "sharp right":
                return 7;
            case "left":
                return 2;
            case "right":
                return 3;
            case "uturn":
                return 0;
            default:
                return 9;
        }
    }

    private int getNaviIconType(String str, String str2, float f7, int i7) {
        if (TextUtils.isEmpty(str)) {
            L.w(TAG, "type is null");
            str = "";
        }
        if (TextUtils.isEmpty(str2)) {
            L.w(TAG, "modifier is null");
            str2 = "";
        }
        String str3 = isManeuverRoundabout(str) ? String.format("%s_%s", str, roundaboutModifier(f7)) : String.format("%s_%s", str, str2);
        if (i7 == 1) {
            int hudIconByKey = getHudIconByKey(str3, this.maxNaviIconBle > 53);
            L.d(TAG, "getNaviIconType by ble, max is: " + this.maxNaviIconBle + ", key is: " + str3 + ", value is: " + hudIconByKey);
            if (hudIconByKey <= this.maxNaviIconBle) {
                return hudIconByKey;
            }
            L.d(TAG, "get ble icon index error");
            return 0;
        }
        int iR = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().R();
        int hudIconByKey2 = getHudIconByKey(str3, iR > 19);
        L.d(TAG, "getNaviIconType by pxc, max is: " + iR + ", key is: " + str3 + ", value is: " + hudIconByKey2);
        if (hudIconByKey2 <= iR) {
            return hudIconByKey2;
        }
        L.d(TAG, "get pxc icon index error");
        return 0;
    }

    private boolean isManeuverRoundabout(String str) {
        return TextUtils.equals(str, StepManeuver.ROUNDABOUT) || TextUtils.equals(str, StepManeuver.ROUNDABOUT_TURN) || TextUtils.equals(str, StepManeuver.EXIT_ROUNDABOUT) || TextUtils.equals(str, StepManeuver.ROTARY) || TextUtils.equals(str, StepManeuver.EXIT_ROTARY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$registerStateCallBack$0(Boolean bool) {
        StringBuilder sb = new StringBuilder();
        sb.append("navigation: ");
        sb.append(bool.booleanValue() ? "starNavi" : "endNavi");
        L.d(TAG, sb.toString());
        uAction(bool.booleanValue());
        Iterator<NaviStateChangeListener> it = this.mStateChangeListener.iterator();
        while (it.hasNext()) {
            it.next().onChange(bool.booleanValue());
        }
        if (!bool.booleanValue()) {
            if (this.canStartSendBleHudInfo) {
                net.easyconn.carman.h.c().s();
            }
            sendHudByPxc(null);
        }
        sendNavigationStatus2Car(bool.booleanValue());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$sendGPS$1(GPSLocation gPSLocation) {
        L.d(TAG, "sendGPS() location: " + gPSLocation);
        net.easyconn.carman.h.c().p(gPSLocation.getAltitude(), gPSLocation.getLongitude(), gPSLocation.getLatitude(), gPSLocation.getLocationName());
        return null;
    }

    private void registerDataCallBack() {
        CarbitMapSDK.INSTANCE.setNavigationInfoCallback(this);
    }

    private void registerStateCallBack() {
        CarbitMapSDK.INSTANCE.setNavigationStateCallback(new Function1() { // from class: net.easyconn.carman.utils.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f57754b.lambda$registerStateCallBack$0((Boolean) obj);
            }
        });
    }

    private void removeDataCallBack() {
        CarbitMapSDK.INSTANCE.setNavigationInfoCallback(null);
    }

    private String roundaboutModifier(float f7) {
        float fRound = Math.round(f7 / 45.0f) * 45.0f;
        if (fRound == 0.0f || fRound == 45.0f) {
            return ManeuverModifier.SHARP_RIGHT;
        }
        if (fRound == 90.0f) {
            return "right";
        }
        if (fRound == 135.0f) {
            return ManeuverModifier.SLIGHT_RIGHT;
        }
        if (fRound == 180.0f) {
            return ManeuverModifier.STRAIGHT;
        }
        if (fRound == 225.0f) {
            return ManeuverModifier.SLIGHT_LEFT;
        }
        if (fRound == 270.0f) {
            return "left";
        }
        if (fRound == 315.0f || fRound == 360.0f) {
            return ManeuverModifier.SHARP_LEFT;
        }
        return null;
    }

    private void sendHudByPxc(NavigationInfo navigationInfo) {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (b0VarM.n()) {
            L.d(TAG, "sendHudByPxc: navigationInfo = " + navigationInfo);
            j4.a0 a0Var = new j4.a0(net.easyconn.carman.common.base.x.a());
            j4.a0.a aVar = new j4.a0.a();
            if (navigationInfo == null) {
                aVar.u(1);
                a0Var.b(aVar);
                b0VarM.e(a0Var);
                return;
            }
            aVar.u(0);
            aVar.r(getNaviIconType(navigationInfo.getType(), navigationInfo.getModifier(), (float) navigationInfo.getDegrees(), 2));
            aVar.s(navigationInfo.getNextIntention());
            aVar.t((int) navigationInfo.getNextDistanceRemaining());
            aVar.p((int) navigationInfo.getDistanceRemaining());
            aVar.q((int) navigationInfo.getTotalTimeRemaining());
            a0Var.b(aVar);
            if (a0Var.a()) {
                b0VarM.e(a0Var);
            }
        }
    }

    private void sendNavigationStatus2Car(boolean z6) {
        L.d(TAG, "sendNavigationStatus2Car() isNavigation =" + z6);
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        j4.v vVar = new j4.v(net.easyconn.carman.common.base.x.a());
        vVar.a(z6);
        b0VarM.e(vVar);
    }

    private void uAction(boolean z6) {
        if (z6) {
            this.starNavigationTime = System.currentTimeMillis();
        } else {
            if (this.starNavigationTime == 0) {
                return;
            }
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.starNavigationTime) / 1000;
            new HashMap().put("time", Long.valueOf(jCurrentTimeMillis));
            net.easyconn.carman.i1.onAction(NewMotion.NAVIGATION_TIME.value, String.valueOf(jCurrentTimeMillis));
            this.starNavigationTime = 0L;
        }
    }

    public void init(NaviStateChangeListener naviStateChangeListener) {
        if (!q2.h0.K()) {
            L.d(TAG, "IS NOT SUPPORT MAPBOX");
            return;
        }
        registerDataCallBack();
        registerStateCallBack();
        registerChangeListener(naviStateChangeListener);
    }

    public boolean isNavigation() {
        if (MapBoxNaviBridge.getInstance().enableMapBox()) {
            return CarbitMapSDK.INSTANCE.isNavigation();
        }
        return false;
    }

    public void registerChangeListener(NaviStateChangeListener naviStateChangeListener) {
        if (this.mStateChangeListener.contains(naviStateChangeListener) || naviStateChangeListener == null) {
            return;
        }
        this.mStateChangeListener.add(naviStateChangeListener);
    }

    public void resetBleMaxIcon() {
        this.maxNaviIconBle = 53;
    }

    public void sendGPS() {
        CarbitMapSDK.INSTANCE.startLocationOnce(net.easyconn.carman.common.base.x.a().getApplicationContext(), new Function1() { // from class: net.easyconn.carman.utils.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MapboxDataHelper.lambda$sendGPS$1((GPSLocation) obj);
            }
        });
    }

    public void setCanStartSendBleHudInfo(boolean z6) {
        this.canStartSendBleHudInfo = z6;
    }

    public void setHudDebugListener(HudDebugListener hudDebugListener) {
        this.mHudDebugListener = hudDebugListener;
    }

    public void setMaxNaviIconBle(int i7) {
        this.maxNaviIconBle = i7;
    }

    public void unRegisterChangeListener(NaviStateChangeListener naviStateChangeListener) {
        this.mStateChangeListener.remove(naviStateChangeListener);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public Unit invoke(NavigationInfo navigationInfo) {
        L.d(TAG, "invoke()  navigationInfo = " + GsonUtils.toJson(navigationInfo) + ", canStartSendBleHudInfo: " + this.canStartSendBleHudInfo);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastHUDInfoSendTime < 1000) {
            L.e(TAG, "invoke: < 1000 ");
            return null;
        }
        this.mLastHUDInfoSendTime = jCurrentTimeMillis;
        if (k1.b.c0().j0() && this.canStartSendBleHudInfo) {
            net.easyconn.carman.h.c().t(createNaviInfo(navigationInfo));
        }
        sendHudByPxc(navigationInfo);
        if (this.mHudDebugListener != null) {
            String str = isManeuverRoundabout(navigationInfo.getType()) ? String.format("%s_%s", navigationInfo.getType(), roundaboutModifier((float) navigationInfo.getDegrees())) : String.format("%s_%s", navigationInfo.getType(), navigationInfo.getModifier());
            this.mHudDebugListener.onHudInfoChange(str, getHudIconByKey(str, mDebugProtocolNew));
        }
        return null;
    }
}
