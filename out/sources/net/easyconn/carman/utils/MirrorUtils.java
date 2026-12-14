package net.easyconn.carman.utils;

import android.app.AppOpsManager;
import android.app.Application;
import android.content.Intent;
import android.media.projection.MediaProjectionConfig;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Process;

/* JADX INFO: loaded from: classes8.dex */
public class MirrorUtils {
    public static Intent createCaptureIntent(MediaProjectionManager mediaProjectionManager, boolean z6) {
        if (mediaProjectionManager == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 34) {
            return mediaProjectionManager.createScreenCaptureIntent();
        }
        try {
            return mediaProjectionManager.createScreenCaptureIntent(z6 ? MediaProjectionConfig.createConfigForUserChoice() : MediaProjectionConfig.createConfigForDefaultDisplay());
        } catch (Exception e7) {
            L.e("MirrorUtils", "captureIntentForUserChoice " + e7);
            return mediaProjectionManager.createScreenCaptureIntent();
        }
    }

    public static boolean denyProjectionPermission() {
        if (net.easyconn.carman.common.base.o0.z().k() || net.easyconn.carman.common.base.c0.q() != null) {
            return false;
        }
        return !hasProjectionPermission();
    }

    public static boolean hasProjectionPermission() {
        try {
            Application applicationA = net.easyconn.carman.common.base.x.a();
            int iMyUid = Process.myUid();
            String packageName = applicationA.getPackageName();
            AppOpsManager appOpsManager = (AppOpsManager) applicationA.getSystemService("appops");
            boolean z6 = applicationA.getPackageManager().checkPermission("android.Manifest.permission.CAPTURE_VIDEO_OUTPUT", packageName) == 0;
            boolean z7 = appOpsManager.noteOpNoThrow("android:project_media", iMyUid, packageName) == 0;
            L.e("MirrorUtils", "hasProjectionPermission() hasCaptureVideoOutput:" + z6 + ", hasProjectMedia:" + z7);
            return z6 || z7;
        } catch (Throwable th) {
            L.e("MirrorUtils", th);
            return false;
        }
    }

    public static boolean isMirroring() {
        if (net.easyconn.carman.common.base.o0.z().T() && net.easyconn.carman.common.base.o0.I()) {
            L.d("MirrorUtils", "Mirror is already open");
            return true;
        }
        if (!net.easyconn.carman.common.base.z1.A().b()) {
            return false;
        }
        L.d("MirrorUtils", "Split Mirror is already open");
        return true;
    }
}
