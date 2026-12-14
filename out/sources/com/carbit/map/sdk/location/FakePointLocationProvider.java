package com.carbit.map.sdk.location;

import android.animation.ValueAnimator;
import android.location.Location;
import android.os.Handler;
import com.blankj.utilcode.util.SPUtils;
import com.carbit.map.sdk.broadcast.ConfigBroadcastReceiver;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationConsumer;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/carbit/map/sdk/location/FakePointLocationProvider;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "()V", "handler", "Landroid/os/Handler;", "locationConsumers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationConsumer;", "getLocationConsumers", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setLocationConsumers", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "position", "", "runnable", "Ljava/lang/Runnable;", "updateDelay", "", "registerLocationConsumer", "", "locationConsumer", "requestLocationUpdates", "unRegisterLocationConsumer", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FakePointLocationProvider implements LocationProvider {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String TAG = "FakePointLocationProvider";
    private int position;

    @NotNull
    private CopyOnWriteArrayList<LocationConsumer> locationConsumers = new CopyOnWriteArrayList<>();

    @NotNull
    private Handler handler = new Handler();

    @NotNull
    private Runnable runnable = new Runnable() { // from class: com.carbit.map.sdk.location.b
        @Override // java.lang.Runnable
        public final void run() {
            FakePointLocationProvider.m1378runnable$lambda0(this.f1935b);
        }
    };
    private long updateDelay = 2000;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/carbit/map/sdk/location/FakePointLocationProvider$Companion;", "", "()V", "TAG", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void requestLocationUpdates() {
        Point pointFromLngLat;
        String string = SPUtils.getInstance().getString(ConfigBroadcastReceiver.KEY_CONFIG_FAKE_LOCATION_GPS);
        Intrinsics.i(string, "getInstance().getString(…CONFIG_FAKE_LOCATION_GPS)");
        List listD0 = StringsKt__StringsKt.D0(string, new String[]{","}, false, 0, 6, null);
        try {
            pointFromLngLat = Point.fromLngLat(Double.parseDouble((String) listD0.get(0)), Double.parseDouble((String) listD0.get(1)));
        } catch (Exception e7) {
            e7.printStackTrace();
            pointFromLngLat = null;
        }
        if (pointFromLngLat != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(pointFromLngLat.longitude());
            sb.append(' ');
            sb.append(pointFromLngLat.latitude());
            L.d(TAG, sb.toString());
            for (LocationConsumer it : getLocationConsumers()) {
                Location location = new Location("gps");
                location.setLatitude(pointFromLngLat.latitude());
                location.setLongitude(pointFromLngLat.longitude());
                int i7 = (this.position * 30) % 360;
                Intrinsics.i(it, "it");
                LocationConsumer.DefaultImpls.onBearingUpdated$default(it, new double[]{i7}, null, 2, null);
                location.setBearing(i7);
                it.onPuckLocationAnimatorDefaultOptionsUpdated(new Function1<ValueAnimator, Unit>() { // from class: com.carbit.map.sdk.location.FakePointLocationProvider$requestLocationUpdates$1$1$1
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
                LocationConsumer.DefaultImpls.onLocationUpdated$default(it, new Point[]{pointFromLngLat}, null, 2, null);
            }
        }
        this.position++;
        this.handler.postDelayed(this.runnable, this.updateDelay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: runnable$lambda-0, reason: not valid java name */
    public static final void m1378runnable$lambda0(FakePointLocationProvider this$0) {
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
        locationConsumer.onPuckLocationAnimatorDefaultOptionsUpdated(new Function1<ValueAnimator, Unit>() { // from class: com.carbit.map.sdk.location.FakePointLocationProvider.registerLocationConsumer.1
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
                onPuckLocationAnimatorDefaultOptionsUpdated.setDuration(FakePointLocationProvider.this.updateDelay);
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
        locationConsumer.onPuckLocationAnimatorDefaultOptionsUpdated(new Function1<ValueAnimator, Unit>() { // from class: com.carbit.map.sdk.location.FakePointLocationProvider.unRegisterLocationConsumer.1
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
