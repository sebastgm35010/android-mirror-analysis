package net.easyconn.carman.permission;

import android.app.AppOpsManager;
import android.app.Application;
import android.content.Context;
import android.media.projection.MediaProjectionManager;
import android.os.Process;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import net.easyconn.carman.common.base.c0;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.utils.EasyConnPermissionUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MirrorUtils;

/* JADX INFO: loaded from: classes7.dex */
public class c extends e {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private ActivityResult f56427s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f56428t0 = true;

    public ActivityResult H() {
        return this.f56427s0;
    }

    public boolean I() {
        try {
            Application applicationA = net.easyconn.carman.common.base.x.a();
            int iMyUid = Process.myUid();
            String packageName = applicationA.getPackageName();
            AppOpsManager appOpsManager = (AppOpsManager) applicationA.getSystemService("appops");
            boolean z6 = applicationA.getPackageManager().checkPermission("android.Manifest.permission.CAPTURE_VIDEO_OUTPUT", packageName) == 0;
            boolean z7 = appOpsManager.noteOpNoThrow("android:project_media", iMyUid, packageName) == 0;
            L.e("CheckingCastScreenPermission", "hasProjectionPermission() hasCaptureVideoOutput:" + z6 + ", hasProjectMedia:" + z7);
            return z6 || z7;
        } catch (Throwable th) {
            L.e("CheckingCastScreenPermission", th);
            return false;
        }
    }

    public boolean J() {
        return this.f56428t0;
    }

    public void K(boolean z6) {
        this.f56428t0 = z6;
    }

    public void L(ActivityResult activityResult) {
        this.f56427s0 = activityResult;
    }

    @Override // net.easyconn.carman.permission.e
    public e.a f() {
        boolean zI = I();
        if (o0.z().k() || c0.q() != null) {
            return e.a.STATE_GRANT;
        }
        if (EasyConnPermissionUtils.supportWechat() || EasyConnPermissionUtils.supportThirdApp() || EasyConnPermissionUtils.supportMirrorProjection()) {
            return zI ? e.a.STATE_GRANT_AND_REQUEST : e.a.STATE_DENY;
        }
        return e.a.STATE_GRANT;
    }

    @Override // net.easyconn.carman.permission.e
    public boolean s() {
        return true;
    }

    @Override // net.easyconn.carman.permission.e
    public boolean t() {
        return false;
    }

    @Override // net.easyconn.carman.permission.e
    public int u() {
        return 20;
    }

    @Override // net.easyconn.carman.permission.e
    public void v(Context context, ActivityResultLauncher activityResultLauncher, ActivityResultLauncher activityResultLauncher2) {
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) context.getSystemService("media_projection");
        if (mediaProjectionManager == null || activityResultLauncher2 == null) {
            L.e("CheckingCastScreenPermission", "requestPermission = null");
            return;
        }
        try {
            activityResultLauncher2.launch(MirrorUtils.createCaptureIntent(mediaProjectionManager, false));
        } catch (Exception e7) {
            L.e("CheckingCastScreenPermission", "requestPermission = " + e7);
        }
    }
}
