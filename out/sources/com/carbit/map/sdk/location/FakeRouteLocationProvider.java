package com.carbit.map.sdk.location;

import android.animation.ValueAnimator;
import android.location.Location;
import android.os.Handler;
import com.blankj.utilcode.constant.CacheConstants;
import com.blankj.utilcode.util.SPUtils;
import com.carbit.map.sdk.business.RoutePresenter;
import com.carbit.map.sdk.utils.DistanceCalculator;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationConsumer;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0002J\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/carbit/map/sdk/location/FakeRouteLocationProvider;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "()V", "area", "", "coordinates", "", "Lcom/mapbox/geojson/Point;", "handler", "Landroid/os/Handler;", "lineString", "Lcom/mapbox/geojson/LineString;", "locationConsumers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationConsumer;", "getLocationConsumers", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setLocationConsumers", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "mRouteOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "position", "runnable", "Ljava/lang/Runnable;", "updateDelay", "", "getRoutes", "", "origin", "registerLocationConsumer", "locationConsumer", "requestLocationUpdates", "unRegisterLocationConsumer", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FakeRouteLocationProvider implements LocationProvider {

    @NotNull
    private static final String GEOJSON = "{\"type\":\"Feature\",\"geometry\":{\"type\":\"LineString\",\"coordinates\":[[-114.0202332,39.1846348],[-114.0133667,39.1918195],[-114.0082169,39.1976732],[-114.0054703,39.2045906],[-114.0006638,39.221349],[-114.004097,39.2463462],[-114.0092468,39.265487],[-114.0102768,39.270803],[-114.0089035,39.3048155],[-113.9931107,39.3319075],[-113.992424,39.338546],[-113.9917374,39.3597853],[-113.9962006,39.3820795],[-113.9982605,39.4128551],[-113.9972305,39.4542215],[-113.9910507,39.4637641],[-113.9869308,39.4751605],[-113.9793777,39.4884098],[-113.9694214,39.5096034],[-113.9670181,39.5159602],[-113.9481354,39.5434997],]},\"properties\":{\"id\":\"10116667\",\"max\":\"u\",\"forbidden\":\"false\",\"country\":\"US\",\"tag\":\"[\\\"a\\\",\\\"u\\\"]\",\"name\":\"Gandy Road\",\"distance\":\"41.63\"}}\n";
    private static final long MIN_UPDATE_DELAY = 5000;

    @NotNull
    public static final String ROUTE_AREA = "ROUTE_AREA";

    @NotNull
    public static final String ROUTE_LINE_STRING = "ROUTE_LINE_STRING";

    @NotNull
    public static final String ROUTE_POSITION = "ROUTE_POSITION";

    @NotNull
    private static final String TAG = "FakeRouteLocationProvider";
    private int area;

    @Nullable
    private List<Point> coordinates;
    private LineString lineString;

    @Nullable
    private RouteOptions mRouteOptions;
    private int position;

    @NotNull
    private static final List<List<Point>> points = f.n(f.n(Point.fromLngLat(114.3348d, 30.7164d), Point.fromLngLat(114.2178d, 30.5263d), Point.fromLngLat(114.4354d, 30.4334d), Point.fromLngLat(114.5001d, 30.5529d)), f.n(Point.fromLngLat(-112.47011d, 34.54239d), Point.fromLngLat(-112.48687d, 34.56216d), Point.fromLngLat(-112.43209d, 34.57694d), Point.fromLngLat(-112.47719d, 34.51264d)), f.n(Point.fromLngLat(172.66624d, -43.52906d), Point.fromLngLat(172.66914d, -43.4737d), Point.fromLngLat(172.56837d, -43.48108d), Point.fromLngLat(172.5015d, -43.59099d)), f.n(Point.fromLngLat(9.08023d, 45.52235d), Point.fromLngLat(9.0623d, 45.5176d), Point.fromLngLat(9.0773d, 45.5022d), Point.fromLngLat(9.122d, 45.5035d)));

    @NotNull
    private CopyOnWriteArrayList<LocationConsumer> locationConsumers = new CopyOnWriteArrayList<>();

    @NotNull
    private Handler handler = new Handler();

    @NotNull
    private Runnable runnable = new Runnable() { // from class: com.carbit.map.sdk.location.c
        @Override // java.lang.Runnable
        public final void run() {
            FakeRouteLocationProvider.m1379runnable$lambda0(this.f1936b);
        }
    };
    private long updateDelay = 2000;

    private final void getRoutes(Point origin) {
        Point point;
        do {
            Point point2 = points.get(this.area).get(kotlin.ranges.d.r(new IntRange(0, 3), Random.INSTANCE));
            Intrinsics.i(point2, "points[area][(0..3).random()]");
            point = point2;
        } while (Intrinsics.e(origin, point));
        RoutePresenter.requestRoutes$default(RoutePresenter.INSTANCE, origin, point, 0, null, new Function1<List<? extends DirectionsRoute>, Unit>() { // from class: com.carbit.map.sdk.location.FakeRouteLocationProvider.getRoutes.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends DirectionsRoute>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull List<? extends DirectionsRoute> it) {
                Intrinsics.j(it, "it");
                FakeRouteLocationProvider fakeRouteLocationProvider = FakeRouteLocationProvider.this;
                String strGeometry = ((DirectionsRoute) CollectionsKt___CollectionsKt.g0(it)).geometry();
                Intrinsics.g(strGeometry);
                LineString lineStringFromPolyline = LineString.fromPolyline(strGeometry, 6);
                Intrinsics.i(lineStringFromPolyline, "fromPolyline(\n          …PRECISION_6\n            )");
                fakeRouteLocationProvider.lineString = lineStringFromPolyline;
                SPUtils sPUtils = SPUtils.getInstance();
                LineString lineString = FakeRouteLocationProvider.this.lineString;
                LineString lineString2 = null;
                if (lineString == null) {
                    Intrinsics.B("lineString");
                    lineString = null;
                }
                sPUtils.put(FakeRouteLocationProvider.ROUTE_LINE_STRING, lineString.toJson());
                FakeRouteLocationProvider fakeRouteLocationProvider2 = FakeRouteLocationProvider.this;
                LineString lineString3 = fakeRouteLocationProvider2.lineString;
                if (lineString3 == null) {
                    Intrinsics.B("lineString");
                } else {
                    lineString2 = lineString3;
                }
                fakeRouteLocationProvider2.coordinates = lineString2.coordinates();
                FakeRouteLocationProvider.this.requestLocationUpdates();
            }
        }, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestLocationUpdates() {
        int i7 = this.position;
        List<Point> list = this.coordinates;
        Intrinsics.g(list);
        if (i7 >= list.size()) {
            SPUtils.getInstance().remove(ROUTE_LINE_STRING);
            SPUtils.getInstance().remove(ROUTE_POSITION);
            List<Point> list2 = this.coordinates;
            Intrinsics.g(list2);
            getRoutes((Point) CollectionsKt___CollectionsKt.r0(list2));
            this.position = 0;
            return;
        }
        for (LocationConsumer it : this.locationConsumers) {
            List<Point> list3 = this.coordinates;
            Intrinsics.g(list3);
            Point point = list3.get(this.position);
            Location location = new Location("gps");
            location.setLatitude(point.latitude());
            location.setLongitude(point.longitude());
            List<Point> list4 = this.coordinates;
            Intrinsics.g(list4);
            if (!Intrinsics.e(point, CollectionsKt___CollectionsKt.g0(list4))) {
                List<Point> list5 = this.coordinates;
                Intrinsics.g(list5);
                Point point2 = list5.get(this.position - 1);
                DistanceCalculator distanceCalculator = DistanceCalculator.INSTANCE;
                double dAngleFrom = distanceCalculator.angleFrom(point2, point);
                Intrinsics.i(it, "it");
                LocationConsumer.DefaultImpls.onBearingUpdated$default(it, new double[]{dAngleFrom}, null, 2, null);
                location.setBearing((float) dAngleFrom);
                this.updateDelay = (long) ((distanceCalculator.distanceFrom(point2, point) / 80.0d) * ((double) CacheConstants.HOUR) * ((double) 1000));
                location.setSpeed(80.0f);
            }
            it.onPuckLocationAnimatorDefaultOptionsUpdated(new Function1<ValueAnimator, Unit>() { // from class: com.carbit.map.sdk.location.FakeRouteLocationProvider$requestLocationUpdates$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator onPuckLocationAnimatorDefaultOptionsUpdated) {
                    Intrinsics.j(onPuckLocationAnimatorDefaultOptionsUpdated, "$this$onPuckLocationAnimatorDefaultOptionsUpdated");
                    onPuckLocationAnimatorDefaultOptionsUpdated.setDuration(this.this$0.updateDelay);
                }
            });
            StringBuilder sb = new StringBuilder();
            sb.append(point.longitude());
            sb.append(' ');
            sb.append(point.latitude());
            L.e(TAG, sb.toString());
            Intrinsics.i(it, "it");
            LocationConsumer.DefaultImpls.onLocationUpdated$default(it, new Point[]{point}, null, 2, null);
        }
        this.position++;
        SPUtils.getInstance().put(ROUTE_POSITION, this.position);
        this.handler.postDelayed(this.runnable, this.updateDelay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: runnable$lambda-0, reason: not valid java name */
    public static final void m1379runnable$lambda0(FakeRouteLocationProvider this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.requestLocationUpdates();
    }

    @NotNull
    public final CopyOnWriteArrayList<LocationConsumer> getLocationConsumers() {
        return this.locationConsumers;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationProvider
    public void registerLocationConsumer(@NotNull LocationConsumer locationConsumer) {
        Intrinsics.j(locationConsumer, "locationConsumer");
        int i7 = SPUtils.getInstance().getInt(ROUTE_AREA, 0);
        this.area = i7;
        if (i7 < 0 || i7 > 3) {
            this.area = 0;
        }
        if (this.locationConsumers.isEmpty()) {
            LineString lineString = null;
            String string = SPUtils.getInstance().getString(ROUTE_LINE_STRING, null);
            if (string == null || string.length() == 0) {
                Point point = points.get(this.area).get(kotlin.ranges.d.r(new IntRange(0, 3), Random.INSTANCE));
                Intrinsics.i(point, "points[area][(0..3).random()]");
                getRoutes(point);
            } else {
                LineString lineStringFromJson = LineString.fromJson(string);
                Intrinsics.i(lineStringFromJson, "fromJson(json)");
                this.lineString = lineStringFromJson;
                if (lineStringFromJson == null) {
                    Intrinsics.B("lineString");
                } else {
                    lineString = lineStringFromJson;
                }
                this.coordinates = lineString.coordinates();
                this.position = SPUtils.getInstance().getInt(ROUTE_POSITION, 0);
                requestLocationUpdates();
            }
        }
        locationConsumer.onPuckLocationAnimatorDefaultOptionsUpdated(new Function1<ValueAnimator, Unit>() { // from class: com.carbit.map.sdk.location.FakeRouteLocationProvider.registerLocationConsumer.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator onPuckLocationAnimatorDefaultOptionsUpdated) {
                Intrinsics.j(onPuckLocationAnimatorDefaultOptionsUpdated, "$this$onPuckLocationAnimatorDefaultOptionsUpdated");
                onPuckLocationAnimatorDefaultOptionsUpdated.setDuration(FakeRouteLocationProvider.this.updateDelay);
            }
        });
        this.locationConsumers.add(locationConsumer);
    }

    public final void setLocationConsumers(@NotNull CopyOnWriteArrayList<LocationConsumer> copyOnWriteArrayList) {
        Intrinsics.j(copyOnWriteArrayList, "<set-?>");
        this.locationConsumers = copyOnWriteArrayList;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationProvider
    public void unRegisterLocationConsumer(@NotNull LocationConsumer locationConsumer) {
        Intrinsics.j(locationConsumer, "locationConsumer");
        locationConsumer.onPuckLocationAnimatorDefaultOptionsUpdated(new Function1<ValueAnimator, Unit>() { // from class: com.carbit.map.sdk.location.FakeRouteLocationProvider.unRegisterLocationConsumer.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator onPuckLocationAnimatorDefaultOptionsUpdated) {
                Intrinsics.j(onPuckLocationAnimatorDefaultOptionsUpdated, "$this$onPuckLocationAnimatorDefaultOptionsUpdated");
                onPuckLocationAnimatorDefaultOptionsUpdated.setDuration(1000L);
            }
        });
        this.locationConsumers.remove(locationConsumer);
        if (this.locationConsumers.isEmpty()) {
            this.handler.removeCallbacks(this.runnable);
        }
    }
}
