package com.carbit.map.sdk.location;

import android.animation.ValueAnimator;
import android.location.Location;
import android.os.Handler;
import com.blankj.utilcode.constant.CacheConstants;
import com.carbit.map.sdk.utils.DistanceCalculator;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationConsumer;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/carbit/map/sdk/location/FakeLocationProvider;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "()V", "handler", "Landroid/os/Handler;", "locationConsumers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationConsumer;", "getLocationConsumers", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setLocationConsumers", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "position", "", "runnable", "Ljava/lang/Runnable;", "updateDelay", "", "registerLocationConsumer", "", "locationConsumer", "requestLocationUpdates", "unRegisterLocationConsumer", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FakeLocationProvider implements LocationProvider {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String TAG = "FakeLocationProvider";
    private int position;

    @NotNull
    private CopyOnWriteArrayList<LocationConsumer> locationConsumers = new CopyOnWriteArrayList<>();

    @NotNull
    private Handler handler = new Handler();

    @NotNull
    private Runnable runnable = new Runnable() { // from class: com.carbit.map.sdk.location.a
        @Override // java.lang.Runnable
        public final void run() {
            FakeLocationProvider.m1377runnable$lambda0(this.f1934b);
        }
    };
    private long updateDelay = 2000;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/carbit/map/sdk/location/FakeLocationProvider$Companion;", "", "()V", "TAG", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void requestLocationUpdates() {
        char c7 = 0;
        int i7 = 1;
        List<Feature> geojsonFeatures = MapExtensionsKt.getGeojsonFeatures();
        Feature feature = geojsonFeatures == null ? null : (Feature) CollectionsKt___CollectionsKt.g0(geojsonFeatures);
        Intrinsics.g(feature);
        Geometry geometry = feature.geometry();
        if (geometry == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.LineString");
        }
        List<Point> listCoordinates = ((LineString) geometry).coordinates();
        Intrinsics.i(listCoordinates, "feature.geometry() as LineString).coordinates()");
        Iterator it = this.locationConsumers.iterator();
        while (it.hasNext()) {
            LocationConsumer it2 = (LocationConsumer) it.next();
            Point point = listCoordinates.get(this.position);
            Location location = new Location("gps");
            location.setLatitude(point.latitude());
            location.setLongitude(point.longitude());
            int i8 = this.position;
            if (i8 > 0) {
                Point last = listCoordinates.get(i8 - i7);
                DistanceCalculator distanceCalculator = DistanceCalculator.INSTANCE;
                Intrinsics.i(last, "last");
                Intrinsics.i(point, "point");
                double dAngleFrom = distanceCalculator.angleFrom(last, point);
                Intrinsics.i(it2, "it");
                double[] dArr = new double[i7];
                dArr[c7] = dAngleFrom;
                LocationConsumer.DefaultImpls.onBearingUpdated$default(it2, dArr, null, 2, null);
                location.setBearing((float) dAngleFrom);
                this.updateDelay = (long) ((distanceCalculator.distanceFrom(last, point) / 80.0d) * ((double) CacheConstants.HOUR) * ((double) 1000));
                location.setSpeed(80.0f);
            }
            it2.onPuckLocationAnimatorDefaultOptionsUpdated(new Function1<ValueAnimator, Unit>() { // from class: com.carbit.map.sdk.location.FakeLocationProvider$requestLocationUpdates$1$1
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
                    onPuckLocationAnimatorDefaultOptionsUpdated.setDuration(this.this$0.updateDelay / ((long) 50));
                }
            });
            StringBuilder sb = new StringBuilder();
            sb.append(point.longitude());
            sb.append(' ');
            sb.append(point.latitude());
            L.e(TAG, sb.toString());
            Intrinsics.i(it2, "it");
            Intrinsics.i(point, "point");
            LocationConsumer.DefaultImpls.onLocationUpdated$default(it2, new Point[]{point}, null, 2, null);
            it = it;
            c7 = 0;
            i7 = 1;
        }
        int i9 = this.position + 1;
        this.position = i9;
        if (i9 >= listCoordinates.size()) {
            this.position = 0;
        }
        this.handler.postDelayed(this.runnable, this.updateDelay / ((long) 50));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: runnable$lambda-0, reason: not valid java name */
    public static final void m1377runnable$lambda0(FakeLocationProvider this$0) {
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
        if (this.locationConsumers.isEmpty()) {
            requestLocationUpdates();
        }
        locationConsumer.onPuckLocationAnimatorDefaultOptionsUpdated(new Function1<ValueAnimator, Unit>() { // from class: com.carbit.map.sdk.location.FakeLocationProvider.registerLocationConsumer.1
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
                onPuckLocationAnimatorDefaultOptionsUpdated.setDuration(FakeLocationProvider.this.updateDelay);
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
        locationConsumer.onPuckLocationAnimatorDefaultOptionsUpdated(new Function1<ValueAnimator, Unit>() { // from class: com.carbit.map.sdk.location.FakeLocationProvider.unRegisterLocationConsumer.1
            public final void invoke(@NotNull ValueAnimator onPuckLocationAnimatorDefaultOptionsUpdated) {
                Intrinsics.j(onPuckLocationAnimatorDefaultOptionsUpdated, "$this$onPuckLocationAnimatorDefaultOptionsUpdated");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }
        });
        this.locationConsumers.remove(locationConsumer);
        if (this.locationConsumers.isEmpty()) {
            this.handler.removeCallbacks(this.runnable);
        }
    }
}
