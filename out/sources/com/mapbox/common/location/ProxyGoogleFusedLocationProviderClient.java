package com.mapbox.common.location;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import com.mapbox.common.Logger;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007J\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mapbox/common/location/ProxyGoogleFusedLocationProviderClient;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "googleFusedLocationProviderClient", "getLastLocation", "Lcom/google/android/gms/tasks/Task;", "Landroid/location/Location;", "removeLocationUpdates", "Ljava/lang/Void;", BaseGmsClient.KEY_PENDING_INTENT, "Landroid/app/PendingIntent;", "callback", "Lcom/google/android/gms/location/LocationCallback;", "requestLocationUpdates", "request", "Lcom/google/android/gms/location/LocationRequest;", "looper", "Landroid/os/Looper;", "Companion", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ProxyGoogleFusedLocationProviderClient {

    @NotNull
    private static final String GOOGLE_FUSED_LOCATION_PROVIDER_CLIENT = "com.google.android.gms.location.FusedLocationProviderClient";
    private static Method getLastLocation;
    private static Method removeLocationUpdatesCallback;
    private static Method removeLocationUpdatesPendingIntent;
    private static Method requestLocationUpdatesCallback;
    private static Method requestLocationUpdatesPendingIntent;

    @NotNull
    private final Object googleFusedLocationProviderClient;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<Boolean> available$delegate = LazyKt__LazyJVMKt.b(new Function0<Boolean>() { // from class: com.mapbox.common.location.ProxyGoogleFusedLocationProviderClient$Companion$available$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(GoogleLiveTrackingClientKt.getGooglePlayServicesHelper().isGooglePlayServicesLocationAvailable());
        }
    });

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/common/location/ProxyGoogleFusedLocationProviderClient$Companion;", "", "()V", "GOOGLE_FUSED_LOCATION_PROVIDER_CLIENT", "", "available", "", "getAvailable$common_release", "()Z", "available$delegate", "Lkotlin/Lazy;", "getLastLocation", "Ljava/lang/reflect/Method;", "removeLocationUpdatesCallback", "removeLocationUpdatesPendingIntent", "requestLocationUpdatesCallback", "requestLocationUpdatesPendingIntent", "verifyAndCacheMethods", "verifyAndCacheMethods$common_release", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getAvailable$common_release() {
            return ((Boolean) ProxyGoogleFusedLocationProviderClient.available$delegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).booleanValue();
        }

        public final boolean verifyAndCacheMethods$common_release() throws IncompatibleGooglePlayServicesLocationVersion {
            try {
                Companion companion = ProxyGoogleFusedLocationProviderClient.INSTANCE;
                Method method = FusedLocationProviderClient.class.getMethod("requestLocationUpdates", LocationRequest.class, LocationCallback.class, Looper.class);
                Intrinsics.i(method, "getMethod(\n             …ss.java\n                )");
                ProxyGoogleFusedLocationProviderClient.requestLocationUpdatesCallback = method;
                Method method2 = FusedLocationProviderClient.class.getMethod("requestLocationUpdates", LocationRequest.class, PendingIntent.class);
                Intrinsics.i(method2, "getMethod(\n             …s.java,\n                )");
                ProxyGoogleFusedLocationProviderClient.requestLocationUpdatesPendingIntent = method2;
                Method method3 = FusedLocationProviderClient.class.getMethod("removeLocationUpdates", LocationCallback.class);
                Intrinsics.i(method3, "getMethod(\n             …s.java,\n                )");
                ProxyGoogleFusedLocationProviderClient.removeLocationUpdatesCallback = method3;
                Method method4 = FusedLocationProviderClient.class.getMethod("removeLocationUpdates", PendingIntent.class);
                Intrinsics.i(method4, "getMethod(\n             …ss.java\n                )");
                ProxyGoogleFusedLocationProviderClient.removeLocationUpdatesPendingIntent = method4;
                Method method5 = FusedLocationProviderClient.class.getMethod("getLastLocation", new Class[0]);
                Intrinsics.i(method5, "getMethod(\"getLastLocation\")");
                ProxyGoogleFusedLocationProviderClient.getLastLocation = method5;
                return true;
            } catch (ClassNotFoundException e7) {
                Logger.w(BaseLiveTrackingClient.TAG, Intrinsics.s("Required class not found: ", e7.getMessage()));
                return false;
            } catch (NoSuchMethodException e8) {
                Logger.w(BaseLiveTrackingClient.TAG, Intrinsics.s("Required method not found: ", e8.getMessage()));
                throw new IncompatibleGooglePlayServicesLocationVersion();
            } catch (SecurityException e9) {
                Logger.w(BaseLiveTrackingClient.TAG, Intrinsics.s("Required method not accessible: ", e9.getMessage()));
                throw new IncompatibleGooglePlayServicesLocationVersion();
            }
        }

        private Companion() {
        }
    }

    public ProxyGoogleFusedLocationProviderClient(@NotNull Context context) {
        Intrinsics.j(context, "context");
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context);
        Intrinsics.i(fusedLocationProviderClient, "getFusedLocationProviderClient(context)");
        this.googleFusedLocationProviderClient = fusedLocationProviderClient;
    }

    @Nullable
    public final Task<android.location.Location> getLastLocation() {
        try {
            Method method = getLastLocation;
            if (method == null) {
                Intrinsics.B("getLastLocation");
                method = null;
            }
            return (Task) method.invoke(this.googleFusedLocationProviderClient, new Object[0]);
        } catch (Exception e7) {
            return new FailedTask(e7);
        }
    }

    @Nullable
    public final Task<Void> removeLocationUpdates(@NotNull LocationCallback callback) {
        Intrinsics.j(callback, "callback");
        try {
            Method method = removeLocationUpdatesCallback;
            if (method == null) {
                Intrinsics.B("removeLocationUpdatesCallback");
                method = null;
            }
            return (Task) method.invoke(this.googleFusedLocationProviderClient, callback);
        } catch (Exception e7) {
            return new FailedTask(e7);
        }
    }

    @Nullable
    public final Task<Void> requestLocationUpdates(@NotNull LocationRequest request, @NotNull LocationCallback callback, @Nullable Looper looper) throws IllegalStateException {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        try {
            Method method = requestLocationUpdatesCallback;
            if (method == null) {
                Intrinsics.B("requestLocationUpdatesCallback");
                method = null;
            }
            return (Task) method.invoke(this.googleFusedLocationProviderClient, request, callback, looper);
        } catch (Exception e7) {
            return new FailedTask(e7);
        }
    }

    @Nullable
    public final Task<Void> removeLocationUpdates(@NotNull PendingIntent pendingIntent) {
        Intrinsics.j(pendingIntent, "pendingIntent");
        try {
            Method method = removeLocationUpdatesPendingIntent;
            if (method == null) {
                Intrinsics.B("removeLocationUpdatesPendingIntent");
                method = null;
            }
            return (Task) method.invoke(this.googleFusedLocationProviderClient, pendingIntent);
        } catch (Exception e7) {
            return new FailedTask(e7);
        }
    }

    @Nullable
    public final Task<Void> requestLocationUpdates(@NotNull LocationRequest request, @NotNull PendingIntent pendingIntent) {
        Intrinsics.j(request, "request");
        Intrinsics.j(pendingIntent, "pendingIntent");
        try {
            Method method = requestLocationUpdatesPendingIntent;
            if (method == null) {
                Intrinsics.B("requestLocationUpdatesPendingIntent");
                method = null;
            }
            return (Task) method.invoke(this.googleFusedLocationProviderClient, request, pendingIntent);
        } catch (Exception e7) {
            return new FailedTask(e7);
        }
    }
}
