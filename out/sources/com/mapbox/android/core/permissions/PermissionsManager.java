package com.mapbox.android.core.permissions;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class PermissionsManager {
    private final com.mapbox.common.location.compat.permissions.PermissionsManager commonCompatManager;
    private PermissionsListener listener;

    public enum AccuracyAuthorization {
        NONE,
        PRECISE,
        APPROXIMATE
    }

    public PermissionsManager(PermissionsListener permissionsListener) {
        this.listener = permissionsListener;
        this.commonCompatManager = CommonCompatPermissionsManagerProvider.create(ConversionUtils.convertToCommonCompactPermissionsListener(permissionsListener));
    }

    public static AccuracyAuthorization accuracyAuthorization(Context context) {
        if (context != null) {
            return ConversionUtils.convertToMMEAccuracyAuthorization(com.mapbox.common.location.compat.permissions.PermissionsManager.accuracyAuthorization(context));
        }
        throw new IllegalArgumentException("context is null");
    }

    public static boolean areLocationPermissionsGranted(Context context) {
        if (context != null) {
            return com.mapbox.common.location.compat.permissions.PermissionsManager.areLocationPermissionsGranted(context);
        }
        throw new IllegalArgumentException("context is null");
    }

    public static boolean areRuntimePermissionsRequired() {
        return com.mapbox.common.location.compat.permissions.PermissionsManager.areRuntimePermissionsRequired();
    }

    public static boolean isBackgroundLocationPermissionGranted(Context context) {
        if (context != null) {
            return com.mapbox.common.location.compat.permissions.PermissionsManager.isBackgroundLocationPermissionGranted(context);
        }
        throw new IllegalArgumentException("context is null");
    }

    public PermissionsListener getListener() {
        return this.listener;
    }

    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        this.commonCompatManager.onRequestPermissionsResult(i7, strArr, iArr);
    }

    public void requestLocationPermissions(Activity activity) {
        this.commonCompatManager.requestLocationPermissions(activity);
    }

    public void setListener(PermissionsListener permissionsListener) {
        this.listener = permissionsListener;
        this.commonCompatManager.setListener(ConversionUtils.convertToCommonCompactPermissionsListener(permissionsListener));
    }
}
