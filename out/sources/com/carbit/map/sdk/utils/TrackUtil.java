package com.carbit.map.sdk.utils;

import android.animation.ValueAnimator;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.business.TrackObserver;
import com.carbit.map.sdk.db.controller.TrackController;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.reflect.TypeToken;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationConsumer;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s1;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004*\u00012\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010:\u001a\u00020;H\u0002J\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010,J\u0006\u0010=\u001a\u00020;J\u0006\u0010>\u001a\u00020;J\u0006\u0010?\u001a\u00020;J\u0010\u0010@\u001a\u00020;2\b\b\u0002\u0010A\u001a\u00020\u0015J\u0006\u0010B\u001a\u00020;J\u0014\u0010C\u001a\u00020;2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020;0EJ\u0010\u0010F\u001a\u00020;2\b\b\u0002\u0010A\u001a\u00020\u0015J\u000e\u0010G\u001a\u00020;2\u0006\u0010H\u001a\u00020\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R$\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010\u0013R \u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0010\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103R\u001a\u00104\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0011\"\u0004\b6\u0010\u0013R \u00107\u001a\b\u0012\u0004\u0012\u00020\u001f0,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010.\"\u0004\b9\u00100¨\u0006I"}, d2 = {"Lcom/carbit/map/sdk/utils/TrackUtil;", "", "()V", "TAG", "", TrackUtil.TRACKING_DISTANCE, TrackUtil.TRACKING_DURATION, TrackUtil.TRACKING_ROUTE, "distance", "", "getDistance", "()D", "setDistance", "(D)V", "duration", "", "getDuration", "()J", "setDuration", "(J)V", EasyDriveProp.VALUE, "", "isPause", "()Z", "setPause", "(Z)V", "isStopped", "setStopped", "isTracking", "setTracking", "lastTempPoint", "Lcom/mapbox/geojson/Point;", "getLastTempPoint", "()Lcom/mapbox/geojson/Point;", "setLastTempPoint", "(Lcom/mapbox/geojson/Point;)V", "mTimer", "Ljava/util/Timer;", "mTimerTask", "Ljava/util/TimerTask;", "saveTime", "getSaveTime", "setSaveTime", "temp", "", "getTemp", "()Ljava/util/List;", "setTemp", "(Ljava/util/List;)V", "trackLocationConsumer", "com/carbit/map/sdk/utils/TrackUtil$trackLocationConsumer$1", "Lcom/carbit/map/sdk/utils/TrackUtil$trackLocationConsumer$1;", "trackPointTime", "getTrackPointTime", "setTrackPointTime", "trackingRoute", "getTrackingRoute", "setTrackingRoute", "calcDistance", "", "getLastTrack", "removeLastTrack", "saveLastTrack", "saveLastTrackToDB", "saveTrack", TtmlNode.TEXT_EMPHASIS_AUTO, "startOrPauseTracking", "startTracking", "callback", "Lkotlin/Function0;", "stopTracking", "trackingPoint", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TrackUtil {

    @NotNull
    private static final String TAG = "TrackUtil";

    @NotNull
    private static final String TRACKING_DISTANCE = "TRACKING_DISTANCE";

    @NotNull
    private static final String TRACKING_DURATION = "TRACKING_DURATION";

    @NotNull
    private static final String TRACKING_ROUTE = "TRACKING_ROUTE";
    private static double distance;
    private static long duration;
    private static boolean isPause;
    private static boolean isStopped;
    private static boolean isTracking;

    @Nullable
    private static Point lastTempPoint;

    @Nullable
    private static Timer mTimer;

    @Nullable
    private static TimerTask mTimerTask;
    private static long saveTime;
    private static long trackPointTime;

    @NotNull
    public static final TrackUtil INSTANCE = new TrackUtil();

    @NotNull
    private static List<Point> trackingRoute = new ArrayList();

    @NotNull
    private static List<Point> temp = new ArrayList();

    @NotNull
    private static final TrackUtil$trackLocationConsumer$1 trackLocationConsumer = new LocationConsumer() { // from class: com.carbit.map.sdk.utils.TrackUtil$trackLocationConsumer$1
        @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
        public void onBearingUpdated(@NotNull double[] bearing, @Nullable Function1<? super ValueAnimator, Unit> options) {
            Intrinsics.j(bearing, "bearing");
        }

        @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
        public void onLocationUpdated(@NotNull Point[] location, @Nullable Function1<? super ValueAnimator, Unit> options) {
            Intrinsics.j(location, "location");
            CarbitMapSDK.INSTANCE.setLocationPoint((Point) ArraysKt___ArraysKt.c0(location));
            TrackUtil.INSTANCE.trackingPoint((Point) ArraysKt___ArraysKt.c0(location));
        }

        @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
        public void onPuckBearingAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
            Intrinsics.j(options, "options");
        }

        @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
        public void onPuckLocationAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
            Intrinsics.j(options, "options");
        }
    };

    private TrackUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calcDistance() {
        if (temp.isEmpty()) {
            return;
        }
        int size = temp.size();
        if (size > 0) {
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 == 0) {
                    Point point = lastTempPoint;
                    if (point != null) {
                        TrackUtil trackUtil = INSTANCE;
                        trackUtil.setDistance(trackUtil.getDistance() + DistanceCalculator.INSTANCE.distanceFrom(trackUtil.getTemp().get(0), point));
                    }
                } else {
                    distance += DistanceCalculator.INSTANCE.distanceFrom(temp.get(i7), temp.get(i7 - 1));
                }
                if (i8 >= size) {
                    break;
                } else {
                    i7 = i8;
                }
            }
        }
        lastTempPoint = (Point) CollectionsKt___CollectionsKt.r0(temp);
        trackingRoute.addAll(temp);
        temp.clear();
    }

    public static /* synthetic */ void saveTrack$default(TrackUtil trackUtil, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        trackUtil.saveTrack(z6);
    }

    public static /* synthetic */ void stopTracking$default(TrackUtil trackUtil, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        trackUtil.stopTracking(z6);
    }

    public final double getDistance() {
        return distance;
    }

    public final long getDuration() {
        return duration;
    }

    @Nullable
    public final Point getLastTempPoint() {
        return lastTempPoint;
    }

    @Nullable
    public final List<Point> getLastTrack() {
        String json = SPUtils.getInstance().getString(TRACKING_ROUTE);
        Intrinsics.i(json, "json");
        if (json.length() <= 0) {
            return null;
        }
        Object objFromJson = GsonUtils.fromJson(json, new TypeToken<List<? extends String>>() { // from class: com.carbit.map.sdk.utils.TrackUtil$getLastTrack$data$1
        }.getType());
        if (objFromJson == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        }
        List list = (List) objFromJson;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List listD0 = StringsKt__StringsKt.D0((String) it.next(), new String[]{","}, false, 0, 6, null);
            arrayList.add(Point.fromLngLat(Double.parseDouble((String) listD0.get(0)), Double.parseDouble((String) listD0.get(1))));
        }
        return CollectionsKt___CollectionsKt.U0(arrayList);
    }

    public final long getSaveTime() {
        return saveTime;
    }

    @NotNull
    public final List<Point> getTemp() {
        return temp;
    }

    public final long getTrackPointTime() {
        return trackPointTime;
    }

    @NotNull
    public final List<Point> getTrackingRoute() {
        return trackingRoute;
    }

    public final boolean isPause() {
        return isPause;
    }

    public final boolean isStopped() {
        return isStopped;
    }

    public final boolean isTracking() {
        return isTracking;
    }

    public final void removeLastTrack() {
        SPUtils.getInstance().remove(TRACKING_ROUTE);
        SPUtils.getInstance().remove(TRACKING_DURATION);
        SPUtils.getInstance().remove(TRACKING_DISTANCE);
    }

    public final void saveLastTrack() {
        List<Point> list = trackingRoute;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        for (Point point : list) {
            StringBuilder sb = new StringBuilder();
            sb.append(point.longitude());
            sb.append(',');
            sb.append(point.latitude());
            arrayList.add(sb.toString());
        }
        SPUtils.getInstance().put(TRACKING_ROUTE, GsonUtils.toJson(CollectionsKt___CollectionsKt.U0(arrayList)));
        SPUtils.getInstance().put(TRACKING_DURATION, duration);
        SPUtils.getInstance().put(TRACKING_DISTANCE, (float) distance);
    }

    public final void saveLastTrackToDB() {
        List<Point> lastTrack = getLastTrack();
        if (lastTrack == null) {
            return;
        }
        TrackUtil trackUtil = INSTANCE;
        trackUtil.setTrackingRoute(lastTrack);
        trackUtil.setDuration(SPUtils.getInstance().getLong(TRACKING_DURATION));
        trackUtil.setDistance(SPUtils.getInstance().getFloat(TRACKING_DISTANCE));
        saveTrack$default(trackUtil, false, 1, null);
        trackUtil.removeLastTrack();
    }

    public final void saveTrack(boolean auto) {
        if (System.currentTimeMillis() - saveTime < 1000) {
            return;
        }
        if (distance < 0.2d || duration < 10 || trackingRoute.size() < 10) {
            XPopupUtil.INSTANCE.showToast(R.string.track_error);
            EventBus.getDefault().post(new MessageEvent(MessageType.STOP_TRACKING));
            return;
        }
        String id = IDGenerator.INSTANCE.getId();
        int i7 = SPUtils.getInstance().getInt(TrackController.TRACK_INDEX, 1);
        String strS = Intrinsics.s("track", Integer.valueOf(i7));
        if (auto) {
            XPopupUtil.INSTANCE.showToast(R.string.track_auto_saved);
        } else {
            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
            String string = Utils.getApp().getResources().getString(R.string.track_saved_success, strS);
            Intrinsics.i(string, "getApp().resources.getSt…ame\n                    )");
            XPopupUtil.showToast$default(xPopupUtil, string, 0L, 2, null);
        }
        TrackController.INSTANCE.add(id, strS, distance, duration, trackingRoute);
        saveTime = System.currentTimeMillis();
        SPUtils.getInstance().put(TrackController.TRACK_INDEX, i7 + 1);
        EventBus.getDefault().post(new MessageEvent(MessageType.STOP_TRACKING).put(id));
        trackingRoute.clear();
    }

    public final void setDistance(double d7) {
        distance = d7;
    }

    public final void setDuration(long j7) {
        duration = j7;
    }

    public final void setLastTempPoint(@Nullable Point point) {
        lastTempPoint = point;
    }

    public final void setPause(boolean z6) {
        Iterator<T> it = CarbitMapSDK.INSTANCE.getTrackObservers().iterator();
        while (it.hasNext()) {
            ((TrackObserver) it.next()).onTrackingStateChanged(INSTANCE.isTracking(), z6);
        }
        isPause = z6;
    }

    public final void setSaveTime(long j7) {
        saveTime = j7;
    }

    public final void setStopped(boolean z6) {
        isStopped = z6;
    }

    public final void setTemp(@NotNull List<Point> list) {
        Intrinsics.j(list, "<set-?>");
        temp = list;
    }

    public final void setTrackPointTime(long j7) {
        trackPointTime = j7;
    }

    public final void setTracking(boolean z6) {
        Iterator<T> it = CarbitMapSDK.INSTANCE.getTrackObservers().iterator();
        while (it.hasNext()) {
            ((TrackObserver) it.next()).onTrackingStateChanged(z6, INSTANCE.isPause());
        }
        isTracking = z6;
    }

    public final void setTrackingRoute(@NotNull List<Point> list) {
        Intrinsics.j(list, "<set-?>");
        trackingRoute = list;
    }

    public final void startOrPauseTracking() {
        setPause(!isPause);
    }

    public final void startTracking(@NotNull final Function0<Unit> callback) {
        Intrinsics.j(callback, "callback");
        LocationProvider locationProvider = CarbitMapSDK.INSTANCE.getLocationProvider();
        if (locationProvider != null) {
            locationProvider.registerLocationConsumer(trackLocationConsumer);
        }
        setTracking(true);
        setPause(false);
        trackingRoute.clear();
        duration = 0L;
        distance = 0.0d;
        temp.clear();
        List<Point> lastTrack = getLastTrack();
        if (lastTrack != null) {
            TrackUtil trackUtil = INSTANCE;
            trackUtil.setTrackingRoute(lastTrack);
            if (true ^ trackUtil.getTrackingRoute().isEmpty()) {
                trackUtil.setLastTempPoint((Point) CollectionsKt___CollectionsKt.r0(trackUtil.getTrackingRoute()));
            }
            trackUtil.setDuration(SPUtils.getInstance().getLong(TRACKING_DURATION));
            trackUtil.setDistance(SPUtils.getInstance().getFloat(TRACKING_DISTANCE));
        }
        if (mTimer == null) {
            mTimer = new Timer();
        }
        if (mTimerTask == null) {
            mTimerTask = new TimerTask() { // from class: com.carbit.map.sdk.utils.TrackUtil$startTracking$$inlined$timerTask$1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    TrackUtil trackUtil2 = TrackUtil.INSTANCE;
                    if (trackUtil2.isPause()) {
                        return;
                    }
                    trackUtil2.calcDistance();
                    trackUtil2.saveLastTrack();
                    l.d(s1.f53158b, d1.c(), null, new TrackUtil$startTracking$2$1(callback, null), 2, null);
                }
            };
        }
        Timer timer = mTimer;
        Intrinsics.g(timer);
        timer.schedule(mTimerTask, 0L, 1000L);
    }

    public final void stopTracking(boolean auto) {
        isStopped = true;
        LocationProvider locationProvider = CarbitMapSDK.INSTANCE.getLocationProvider();
        if (locationProvider != null) {
            locationProvider.unRegisterLocationConsumer(trackLocationConsumer);
        }
        setTracking(false);
        Timer timer = mTimer;
        if (timer != null) {
            Intrinsics.g(timer);
            timer.cancel();
            mTimer = null;
        }
        TimerTask timerTask = mTimerTask;
        if (timerTask != null) {
            Intrinsics.g(timerTask);
            timerTask.cancel();
            mTimerTask = null;
        }
        removeLastTrack();
        calcDistance();
        lastTempPoint = null;
        saveTrack(auto);
    }

    public final void trackingPoint(@NotNull Point point) {
        Intrinsics.j(point, "point");
        if (new Date().getTime() - trackPointTime >= 1000 && isTracking && !isPause) {
            temp.add(point);
            trackPointTime = new Date().getTime();
            L.e(TAG, "记录了" + duration + "秒," + (trackingRoute.size() + temp.size()) + "个点");
        }
    }
}
