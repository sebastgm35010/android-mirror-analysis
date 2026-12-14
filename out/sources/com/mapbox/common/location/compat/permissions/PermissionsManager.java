package com.mapbox.common.location.compat.permissions;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PermissionsManager {
    private static final String BACKGROUND_LOCATION_PERMISSION = "android.permission.ACCESS_BACKGROUND_LOCATION";
    private static final String COARSE_LOCATION_PERMISSION = "android.permission.ACCESS_COARSE_LOCATION";
    private static final String FINE_LOCATION_PERMISSION = "android.permission.ACCESS_FINE_LOCATION";
    private static final String LOG_TAG = "PermissionsManager";
    private final int REQUEST_PERMISSIONS_CODE = 0;
    private PermissionsListener listener;

    public enum AccuracyAuthorization {
        NONE,
        PRECISE,
        APPROXIMATE
    }

    public PermissionsManager(PermissionsListener permissionsListener) {
        this.listener = permissionsListener;
    }

    public static AccuracyAuthorization accuracyAuthorization(Context context) {
        if (isFineLocationPermissionGranted(context)) {
            return AccuracyAuthorization.PRECISE;
        }
        return isCoarseLocationPermissionGranted(context) ? AccuracyAuthorization.APPROXIMATE : AccuracyAuthorization.NONE;
    }

    public static boolean areLocationPermissionsGranted(Context context) {
        return isCoarseLocationPermissionGranted(context) || isFineLocationPermissionGranted(context);
    }

    public static boolean areRuntimePermissionsRequired() {
        return true;
    }

    public static boolean isBackgroundLocationPermissionGranted(Context context) {
        return Build.VERSION.SDK_INT >= 29 ? isPermissionGranted(context, BACKGROUND_LOCATION_PERMISSION) : areLocationPermissionsGranted(context);
    }

    private static boolean isCoarseLocationPermissionGranted(Context context) {
        return isPermissionGranted(context, COARSE_LOCATION_PERMISSION);
    }

    private static boolean isFineLocationPermissionGranted(Context context) {
        return isPermissionGranted(context, FINE_LOCATION_PERMISSION);
    }

    private static boolean isPermissionGranted(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }

    private void requestPermissions(Activity activity, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                arrayList.add(str);
            }
        }
        if (this.listener != null && arrayList.size() > 0) {
            this.listener.onExplanationNeeded(arrayList);
        }
        ActivityCompat.requestPermissions(activity, strArr, 0);
    }

    public PermissionsListener getListener() {
        return this.listener;
    }

    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        PermissionsListener permissionsListener;
        if (i7 == 0 && (permissionsListener = this.listener) != null) {
            boolean z6 = false;
            if (iArr.length > 0 && iArr[0] == 0) {
                z6 = true;
            }
            permissionsListener.onPermissionResult(z6);
        }
    }

    public void requestLocationPermissions(Activity activity) {
        try {
            String[] strArr = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                List listAsList = Arrays.asList(strArr);
                boolean zContains = listAsList.contains(FINE_LOCATION_PERMISSION);
                boolean zContains2 = listAsList.contains(COARSE_LOCATION_PERMISSION);
                boolean zContains3 = listAsList.contains(BACKGROUND_LOCATION_PERMISSION);
                if (zContains) {
                    requestLocationPermissions(activity, true, zContains3);
                } else if (zContains2) {
                    requestLocationPermissions(activity, false, zContains3);
                } else {
                    Log.w(LOG_TAG, "Location permissions are missing");
                }
            }
        } catch (Exception e7) {
            Log.w(LOG_TAG, e7.getMessage());
        }
    }

    public void setListener(PermissionsListener permissionsListener) {
        this.listener = permissionsListener;
    }

    private void requestLocationPermissions(Activity activity, boolean z6, boolean z7) {
        ArrayList arrayList = new ArrayList();
        if (z6) {
            arrayList.add(FINE_LOCATION_PERMISSION);
        } else {
            arrayList.add(COARSE_LOCATION_PERMISSION);
        }
        if (Build.VERSION.SDK_INT >= 29 && z7) {
            arrayList.add(BACKGROUND_LOCATION_PERMISSION);
        }
        requestPermissions(activity, (String[]) arrayList.toArray(new String[arrayList.size()]));
    }
}
