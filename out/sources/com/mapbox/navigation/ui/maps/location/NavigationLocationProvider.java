package com.mapbox.navigation.ui.maps.location;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.location.Location;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationConsumer;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import com.mapbox.navigation.ui.maps.internal.location.PuckAnimationEvaluator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JX\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u001b\b\u0002\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014¢\u0006\u0002\b\u00162\u001b\b\u0002\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014¢\u0006\u0002\b\u0016JG\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u0014¢\u0006\u0002\b\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0019\u0010\u001b\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014¢\u0006\u0002\b\u0016H\u0002¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u000eH\u0017J\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u000eH\u0016J\\\u0010 \u001a\u00020\u0010*\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u001b\b\u0002\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014¢\u0006\u0002\b\u00162\u001b\b\u0002\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014¢\u0006\u0002\b\u0016H\u0002R*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/ui/maps/location/NavigationLocationProvider;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "()V", "<set-?>", "", "Landroid/location/Location;", "lastKeyPoints", "getLastKeyPoints", "()Ljava/util/List;", "lastLocation", "getLastLocation", "()Landroid/location/Location;", "locationConsumers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationConsumer;", "changePosition", "", EasyDriveProp.LOC, "keyPoints", "latLngTransitionOptions", "Lkotlin/Function1;", "Landroid/animation/ValueAnimator;", "Lkotlin/ExtensionFunctionType;", "bearingTransitionOptions", "locationAnimatorOptions", "", "Lcom/mapbox/geojson/Point;", "clientOptions", "([Lcom/mapbox/geojson/Point;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "registerLocationConsumer", "locationConsumer", "unRegisterLocationConsumer", "notifyLocationUpdates", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationLocationProvider implements LocationProvider {

    @Nullable
    private Location lastLocation;

    @NotNull
    private final CopyOnWriteArraySet<LocationConsumer> locationConsumers = new CopyOnWriteArraySet<>();

    @NotNull
    private List<? extends Location> lastKeyPoints = f.k();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void changePosition$default(NavigationLocationProvider navigationLocationProvider, Location location, List list, Function1 function1, Function1 function2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            list = f.k();
        }
        if ((i7 & 4) != 0) {
            function1 = null;
        }
        if ((i7 & 8) != 0) {
            function2 = null;
        }
        navigationLocationProvider.changePosition(location, list, function1, function2);
    }

    private final Function1<ValueAnimator, Unit> locationAnimatorOptions(Point[] keyPoints, final Function1<? super ValueAnimator, Unit> clientOptions) {
        final PuckAnimationEvaluator puckAnimationEvaluator = new PuckAnimationEvaluator(keyPoints);
        return new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.location.NavigationLocationProvider.locationAnimatorOptions.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator valueAnimator) {
                Intrinsics.j(valueAnimator, "$this$null");
                valueAnimator.setDuration(1000L);
                puckAnimationEvaluator.installIn(valueAnimator);
                Function1<ValueAnimator, Unit> function1 = clientOptions;
                if (function1 == null) {
                    return;
                }
                function1.invoke(valueAnimator);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyLocationUpdates(LocationConsumer locationConsumer, Location location, List<? extends Location> list, Function1<? super ValueAnimator, Unit> function1, Function1<? super ValueAnimator, Unit> function2) {
        Point[] pointArr;
        double[] dArrP0;
        List<? extends Location> list2 = list;
        if (!list2.isEmpty()) {
            List<? extends Location> list3 = list;
            ArrayList arrayList = new ArrayList(g.v(list3, 10));
            for (Location location2 : list3) {
                arrayList.add(Point.fromLngLat(location2.getLongitude(), location2.getLatitude()));
            }
            Object[] array = arrayList.toArray(new Point[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            pointArr = (Point[]) array;
        } else {
            pointArr = new Point[]{Point.fromLngLat(location.getLongitude(), location.getLatitude())};
        }
        if (!list2.isEmpty()) {
            List<? extends Location> list4 = list;
            ArrayList arrayList2 = new ArrayList(g.v(list4, 10));
            Iterator<T> it = list4.iterator();
            while (it.hasNext()) {
                arrayList2.add(Double.valueOf(((Location) it.next()).getBearing()));
            }
            dArrP0 = CollectionsKt___CollectionsKt.P0(arrayList2);
        } else {
            dArrP0 = new double[]{location.getBearing()};
        }
        locationConsumer.onLocationUpdated((Point[]) Arrays.copyOf(pointArr, pointArr.length), locationAnimatorOptions(pointArr, function1));
        locationConsumer.onBearingUpdated(Arrays.copyOf(dArrP0, dArrP0.length), function2);
    }

    public final void changePosition(@NotNull Location location, @NotNull List<? extends Location> keyPoints, @Nullable Function1<? super ValueAnimator, Unit> latLngTransitionOptions, @Nullable Function1<? super ValueAnimator, Unit> bearingTransitionOptions) {
        Intrinsics.j(location, "location");
        Intrinsics.j(keyPoints, "keyPoints");
        for (LocationConsumer it : this.locationConsumers) {
            Intrinsics.i(it, "it");
            notifyLocationUpdates(it, location, keyPoints, latLngTransitionOptions, bearingTransitionOptions);
        }
        this.lastLocation = location;
        this.lastKeyPoints = keyPoints;
    }

    @NotNull
    public final List<Location> getLastKeyPoints() {
        return this.lastKeyPoints;
    }

    @Nullable
    public final Location getLastLocation() {
        return this.lastLocation;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationProvider
    @SuppressLint({"MissingPermission"})
    public void registerLocationConsumer(@NotNull LocationConsumer locationConsumer) {
        Intrinsics.j(locationConsumer, "locationConsumer");
        if (this.locationConsumers.add(locationConsumer)) {
            Location location = this.lastLocation;
            List<? extends Location> list = this.lastKeyPoints;
            if (location == null || list == null) {
                return;
            }
            notifyLocationUpdates(locationConsumer, location, list, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.location.NavigationLocationProvider$registerLocationConsumer$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator notifyLocationUpdates) {
                    Intrinsics.j(notifyLocationUpdates, "$this$notifyLocationUpdates");
                    notifyLocationUpdates.setDuration(0L);
                }
            }, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.location.NavigationLocationProvider$registerLocationConsumer$1$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator notifyLocationUpdates) {
                    Intrinsics.j(notifyLocationUpdates, "$this$notifyLocationUpdates");
                    notifyLocationUpdates.setDuration(0L);
                }
            });
        }
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationProvider
    public void unRegisterLocationConsumer(@NotNull LocationConsumer locationConsumer) {
        Intrinsics.j(locationConsumer, "locationConsumer");
        this.locationConsumers.remove(locationConsumer);
    }
}
