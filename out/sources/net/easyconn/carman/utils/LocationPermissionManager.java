package net.easyconn.carman.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/easyconn/carman/utils/LocationPermissionManager;", "", "()V", "PERMISSION_ACCESS_BACKGROUND", "", "PERMISSION_ACCESS_COARSE", "PERMISSION_ACCESS_FINE", "hasBackgroundPermission", "", "context", "Landroid/content/Context;", "hasLocationPermission", "hasPermission", "permission", "hasStandardPermission", "requestLocationPermissionByMapCard", "", EasyDriveProp.ACTIVITY, "Landroid/app/Activity;", "callback", "Lnet/easyconn/carman/utils/LocationPermissionCallback;", "requestLocationPermissionBySplash", "Landroidx/fragment/app/FragmentActivity;", "module_common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LocationPermissionManager {

    @NotNull
    public static final LocationPermissionManager INSTANCE = new LocationPermissionManager();

    @NotNull
    private static final String PERMISSION_ACCESS_BACKGROUND = "android.permission.ACCESS_BACKGROUND_LOCATION";

    @NotNull
    private static final String PERMISSION_ACCESS_COARSE = "android.permission.ACCESS_COARSE_LOCATION";

    @NotNull
    private static final String PERMISSION_ACCESS_FINE = "android.permission.ACCESS_FINE_LOCATION";

    private LocationPermissionManager() {
    }

    private final boolean hasPermission(Context context, String permission) {
        return ContextCompat.checkSelfPermission(context, permission) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLocationPermissionByMapCard$lambda$5(Activity activity, final LocationPermissionCallback callback, boolean z6) {
        Intrinsics.j(activity, "$activity");
        Intrinsics.j(callback, "$callback");
        if (!z6 || Build.VERSION.SDK_INT < 29) {
            callback.onRequestPermissionResult(false, INSTANCE.hasBackgroundPermission(activity));
            return;
        }
        if (INSTANCE.hasBackgroundPermission(activity)) {
            callback.onRequestPermissionResult(true, true);
            return;
        }
        CharSequence applicationLabel = activity.getPackageManager().getApplicationLabel(activity.getApplicationInfo());
        Intrinsics.i(applicationLabel, "getApplicationLabel(...)");
        String string = activity.getString(net.easyconn.carman.common.R.string.dialog_background_location_content, applicationLabel, applicationLabel);
        Intrinsics.i(string, "getString(...)");
        PermissionCheck.startCheckPermissionRunnable(activity, new PermissionCheck.PermissionsCache(string, 8, new String[]{PERMISSION_ACCESS_BACKGROUND}, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.utils.g0
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z7) {
                LocationPermissionManager.requestLocationPermissionByMapCard$lambda$5$lambda$4(callback, z7);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLocationPermissionByMapCard$lambda$5$lambda$4(LocationPermissionCallback callback, boolean z6) {
        Intrinsics.j(callback, "$callback");
        callback.onRequestPermissionResult(true, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLocationPermissionBySplash$lambda$3(FragmentActivity activity, final LocationPermissionCallback callback, boolean z6) {
        Intrinsics.j(activity, "$activity");
        Intrinsics.j(callback, "$callback");
        if (!z6 || Build.VERSION.SDK_INT < 29) {
            callback.onRequestPermissionResult(false, INSTANCE.hasBackgroundPermission(activity));
            return;
        }
        CharSequence applicationLabel = activity.getPackageManager().getApplicationLabel(activity.getApplicationInfo());
        Intrinsics.i(applicationLabel, "getApplicationLabel(...)");
        new net.easyconn.carman.common.base.d2.a(activity).k(net.easyconn.carman.common.R.string.pemission_tips).j(activity.getString(net.easyconn.carman.common.R.string.dialog_background_location_content, applicationLabel, applicationLabel)).h(net.easyconn.carman.common.R.string.tosetting, new View.OnClickListener() { // from class: net.easyconn.carman.utils.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocationPermissionManager.requestLocationPermissionBySplash$lambda$3$lambda$1(callback, view);
            }
        }).f(net.easyconn.carman.common.R.string.ec_usb_cancel, new View.OnClickListener() { // from class: net.easyconn.carman.utils.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocationPermissionManager.requestLocationPermissionBySplash$lambda$3$lambda$2(callback, view);
            }
        }).e().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLocationPermissionBySplash$lambda$3$lambda$1(final LocationPermissionCallback callback, View view) {
        Intrinsics.j(callback, "$callback");
        PermissionCheck.startCheckPermission(8, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.utils.j0
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                LocationPermissionManager.requestLocationPermissionBySplash$lambda$3$lambda$1$lambda$0(callback, z6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLocationPermissionBySplash$lambda$3$lambda$1$lambda$0(LocationPermissionCallback callback, boolean z6) {
        Intrinsics.j(callback, "$callback");
        callback.onRequestPermissionResult(true, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLocationPermissionBySplash$lambda$3$lambda$2(LocationPermissionCallback callback, View view) {
        Intrinsics.j(callback, "$callback");
        callback.onRequestPermissionResult(true, false);
    }

    public final boolean hasBackgroundPermission(@NotNull Context context) {
        Intrinsics.j(context, "context");
        if (Build.VERSION.SDK_INT >= 29) {
            return hasPermission(context, PERMISSION_ACCESS_BACKGROUND);
        }
        return true;
    }

    public final boolean hasLocationPermission(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return hasBackgroundPermission(context) & hasStandardPermission(context);
    }

    public final boolean hasStandardPermission(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return hasPermission(context, PERMISSION_ACCESS_FINE) & hasPermission(context, PERMISSION_ACCESS_COARSE);
    }

    public final void requestLocationPermissionByMapCard(@NotNull final Activity activity, @NotNull final LocationPermissionCallback callback) {
        Intrinsics.j(activity, "activity");
        Intrinsics.j(callback, "callback");
        PermissionCheck.startCheckPermission(13, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.utils.f0
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                LocationPermissionManager.requestLocationPermissionByMapCard$lambda$5(activity, callback, z6);
            }
        });
    }

    public final void requestLocationPermissionBySplash(@NotNull final FragmentActivity activity, @NotNull final LocationPermissionCallback callback) {
        Intrinsics.j(activity, "activity");
        Intrinsics.j(callback, "callback");
        PermissionCheck.startCheckPermission(13, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.utils.e0
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                LocationPermissionManager.requestLocationPermissionBySplash$lambda$3(activity, callback, z6);
            }
        });
    }
}
