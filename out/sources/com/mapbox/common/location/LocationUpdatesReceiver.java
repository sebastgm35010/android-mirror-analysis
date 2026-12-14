package com.mapbox.common.location;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/common/location/LocationUpdatesReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "service", "Lcom/mapbox/common/location/LocationServiceImpl;", "getService", "()Lcom/mapbox/common/location/LocationServiceImpl;", "service$delegate", "Lkotlin/Lazy;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationUpdatesReceiver extends BroadcastReceiver {

    @NotNull
    public static final String ACTION_PROCESS_LOCATION_UPDATES = "com.mapbox.common.location.action.PROCESS_LOCATION_UPDATES";

    @NotNull
    public static final String TAG = "LUReceiver";

    /* JADX INFO: renamed from: service$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy service = LazyKt__LazyJVMKt.b(new Function0<LocationServiceImpl>() { // from class: com.mapbox.common.location.LocationUpdatesReceiver$service$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LocationServiceImpl invoke() {
            return (LocationServiceImpl) LocationServiceImpl.INSTANCE.createPlatformLocationService();
        }
    });

    private final LocationServiceImpl getService() {
        return (LocationServiceImpl) this.service.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @Nullable Intent intent) {
        Intrinsics.j(context, "context");
        if (intent != null && Intrinsics.e(intent.getAction(), ACTION_PROCESS_LOCATION_UPDATES)) {
            Iterator<T> it = getService().getBackgroundLiveTrackingClients$common_release().iterator();
            while (it.hasNext()) {
                BaseLiveTrackingClient baseLiveTrackingClient = (BaseLiveTrackingClient) ((WeakReference) it.next()).get();
                if (baseLiveTrackingClient != null && baseLiveTrackingClient.getState() == LiveTrackingState.STARTED) {
                    List<Location> listExtractResult = baseLiveTrackingClient.extractResult(intent);
                    if (!listExtractResult.isEmpty()) {
                        baseLiveTrackingClient.notifyLocationUpdate$common_release(listExtractResult);
                    }
                }
            }
        }
    }
}
