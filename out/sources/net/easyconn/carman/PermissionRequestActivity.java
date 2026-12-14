package net.easyconn.carman;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.easyconn.carman.bridge.PermissionBridge;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.utils.EasyConnPermissionUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.PermissionRequestManager;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u001f\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 b2\u00020\u0001:\u0001cB\u0007¢\u0006\u0004\ba\u0010\fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u001f\u0010\u0019\u001a\u00020\u000e2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000e2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\fJ\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\fJ\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\fJ\u0019\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u000eH\u0016¢\u0006\u0004\b,\u0010\u0011J\r\u0010-\u001a\u00020\u000e¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\u00042\b\u00100\u001a\u0004\u0018\u00010/H\u0014¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0004H\u0014¢\u0006\u0004\b3\u0010\fJ\u000f\u00104\u001a\u00020\u0004H\u0014¢\u0006\u0004\b4\u0010\fJ\u000f\u00105\u001a\u00020\u0004H\u0014¢\u0006\u0004\b5\u0010\fR$\u00109\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001e\u0010:\u001a\n\u0012\u0004\u0012\u00020/\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00108R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001eR\u0016\u0010<\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0016\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010&R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\"\u0010G\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010\u001e\u001a\u0004\bE\u0010.\"\u0004\bF\u0010\u0011R\"\u0010N\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010-\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR8\u0010T\u001a&\u0012\f\u0012\n P*\u0004\u0018\u00010\u00070\u0007 P*\u0012\u0012\f\u0012\n P*\u0004\u0018\u00010\u00070\u0007\u0018\u00010Q0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010\u001eR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\u001eR\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010^¨\u0006d"}, d2 = {"Lnet/easyconn/carman/PermissionRequestActivity;", "Landroidx/fragment/app/FragmentActivity;", "Landroid/app/Activity;", EasyDriveProp.ACTIVITY, "", "C", "(Landroid/app/Activity;)V", "Ljava/lang/Runnable;", "runnable", "a0", "(Ljava/lang/Runnable;)V", ExifInterface.LATITUDE_SOUTH, "()V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "ret", "M", "(Z)V", "f0", "F", "result", "O", "", "", "permissions", ExifInterface.LONGITUDE_EAST, "([Ljava/lang/String;)Z", "e0", "h0", "Q", "Z", "D", "Lnet/easyconn/carman/permission/e;", "checkingPermission", "X", "(Lnet/easyconn/carman/permission/e;)V", "H", "g0", "J", "Landroid/os/Bundle;", "savedInstanceState", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE, "(Landroid/os/Bundle;)V", "hasFocus", "onWindowFocusChanged", "I", "()Z", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onPause", "onDestroy", "Landroidx/activity/result/ActivityResultLauncher;", "b", "Landroidx/activity/result/ActivityResultLauncher;", "permissionLauncher", "intentLauncher", "permissionResult", "deniedForever", "", "i0", "permissionStartTime", "Ljava/util/concurrent/atomic/AtomicBoolean;", "j0", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isShowing", "k0", "G", "d0", "settingResume", "", "l0", "getResumeTimes", "()I", "c0", "(I)V", "resumeTimes", "", "kotlin.jvm.PlatformType", "", "m0", "Ljava/util/Collection;", "onResumeFinished", "n0", "firstRequest", "Landroid/view/View;", "o0", "Landroid/view/View;", "permissionGuideView", "p0", "isShowCar", "q0", "Ljava/lang/Runnable;", "requestNoResponse", "r0", "<init>", "s0", bc.aB, "module_permission_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPermissionRequestActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionRequestActivity.kt\nnet/easyconn/carman/PermissionRequestActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,472:1\n1855#2,2:473\n*S KotlinDebug\n*F\n+ 1 PermissionRequestActivity.kt\nnet/easyconn/carman/PermissionRequestActivity\n*L\n265#1:473,2\n*E\n"})
public final class PermissionRequestActivity extends FragmentActivity {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityResultLauncher permissionLauncher;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private ActivityResultLauncher intentLauncher;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private boolean permissionResult;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private boolean deniedForever;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private long permissionStartTime;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private boolean settingResume;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private int resumeTimes;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private View permissionGuideView;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private AtomicBoolean isShowing = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private final Collection onResumeFinished = Collections.synchronizedCollection(new ArrayList());

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private boolean firstRequest = true;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private boolean isShowCar = true;

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    private Runnable requestNoResponse = new Runnable() { // from class: net.easyconn.carman.s1
        @Override // java.lang.Runnable
        public final void run() {
            PermissionRequestActivity.Y(this.f56815b);
        }
    };

    /* JADX INFO: renamed from: r0, reason: collision with root package name and from kotlin metadata */
    private final Runnable runnable = new Runnable() { // from class: net.easyconn.carman.t1
        @Override // java.lang.Runnable
        public final void run() {
            PermissionRequestActivity.b0(this.f57491b);
        }
    };

    public static final class b extends u3.h {
        b() {
        }

        @Override // u3.h
        public void a() {
            L.d("PermissionRequestActivity", "showBringToFont onCancelClick");
            PermissionRequestActivity.this.O(false);
        }

        @Override // u3.h
        public void b() {
            L.d("PermissionRequestActivity", "showBringToFont onEnterClick");
            PermissionRequestManager.getManager().preRequestPermission();
            PermissionRequestActivity.this.Q();
        }
    }

    public static final class c extends u3.h {
        c() {
        }

        @Override // u3.h
        public void a() {
            L.d("PermissionRequestActivity", "showToSetting onCancelClick");
            PermissionRequestActivity.this.O(false);
        }

        @Override // u3.h
        public void b() {
            EasyConnPermissionUtils.skipSetting(PermissionRequestActivity.this);
            PermissionRequestManager.getManager().requestedState();
            PermissionRequestActivity.this.d0(true);
        }
    }

    private final void C(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.i(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(TextUtils.equals(activity.getPackageName(), "com.navinfo.gw") ? 4096 : 4098);
    }

    private final void D() {
        net.easyconn.carman.permission.e checkingPermission = PermissionRequestManager.getManager().getCheckingPermission();
        if (checkingPermission != null) {
            String[] strArr = new String[0];
            String[] strArrP = checkingPermission.p();
            if (strArrP != null) {
                Intrinsics.g(strArrP);
                strArr = strArrP;
            }
            PermissionCheck.RequestResultListener listener = PermissionRequestManager.getManager().getListener();
            if (listener != null) {
                listener.onReadyRequest(strArr);
            }
        }
    }

    private final boolean E(String[] permissions) {
        if (permissions == null || permissions.length == 0) {
            return false;
        }
        return PermissionCheck.checkPermissionGrant(permissions);
    }

    private final void F() {
        if (PermissionRequestManager.getManager().getCheckingPermissionList().size() - 1 <= 0) {
            O(true);
        } else {
            PermissionCheck.RequestResultListener listener = PermissionRequestManager.getManager().getListener();
            if (listener != null) {
                listener.requestedPermissionResult(PermissionRequestManager.getManager().getCheckingPermission(), this.permissionResult);
            }
            PermissionRequestManager.getManager().moveToNextPermission();
            PermissionRequestManager.getManager().preRequestPermission();
            Q();
        }
        L.d("PermissionRequestActivity", "checkPermissionLooperAfterSuccess checkingPermission = " + PermissionRequestManager.getManager().getCheckingPermission() + " ,checkingPermissions .size() = " + PermissionRequestManager.getManager().getCheckingPermissionList().size());
    }

    private final void H() {
        View decorView = getWindow().getDecorView();
        Intrinsics.i(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(4098);
    }

    private final void J() {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (attributes.screenBrightness == -1.0f) {
            return;
        }
        attributes.screenBrightness = -1.0f;
        getWindow().setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(PermissionRequestActivity this$0) {
        Intrinsics.j(this$0, "this$0");
        if (this$0.firstRequest) {
            if (this$0.getIntent().getBooleanExtra("PermissionRequestActivity", true)) {
                PermissionRequestManager.getManager().preRequestPermission();
                this$0.Q();
            } else {
                this$0.f0();
            }
            this$0.firstRequest = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(PermissionCheck.RequestResultListener requestResultListener, PermissionRequestActivity this$0) {
        Intrinsics.j(this$0, "this$0");
        if (requestResultListener != null) {
            requestResultListener.onResult(this$0.permissionResult);
        }
        PermissionRequestManager.getManager().endRequestPermission();
    }

    private final void M(boolean ret) {
        if (ret) {
            F();
        } else {
            O(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(Intent intent, PermissionRequestActivity this$0) {
        Intrinsics.j(this$0, "this$0");
        if (intent != null) {
            boolean booleanExtra = intent.getBooleanExtra("PermissionRequestActivity", true);
            if (this$0.firstRequest) {
                if (booleanExtra) {
                    PermissionRequestManager.getManager().preRequestPermission();
                    this$0.Q();
                } else {
                    this$0.f0();
                }
                this$0.firstRequest = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(boolean result) {
        j.o(this.runnable);
        this.permissionResult = result;
        net.easyconn.carman.permission.e checkingPermission = PermissionRequestManager.getManager().getCheckingPermission();
        if (checkingPermission != null) {
            PermissionBridge.getImpl().onPermissionResult(checkingPermission.u(), this.permissionResult);
        }
        L.ps("PermissionRequestActivity", "onPermissionResult = " + result);
        finish();
        overridePendingTransition(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(PermissionRequestActivity this$0) {
        Intrinsics.j(this$0, "this$0");
        if (PermissionRequestManager.getManager().getListener() == null || PermissionRequestManager.getManager().getCheckingPermission() == null) {
            this$0.O(false);
            return;
        }
        net.easyconn.carman.permission.e checkingPermission = PermissionRequestManager.getManager().getCheckingPermission();
        if (checkingPermission != null) {
            if (checkingPermission.f() == net.easyconn.carman.permission.e.a.STATE_GRANT || this$0.E(checkingPermission.p())) {
                this$0.F();
            } else {
                this$0.O(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q() {
        if (PermissionRequestManager.getManager().getCheckingPermissionList().size() <= 0) {
            L.ps("PermissionRequestActivity", "error when requestPermissionsForEasyConn  checkingPermission = " + PermissionRequestManager.getManager().getCheckingPermission() + " checkingPermissions = " + PermissionRequestManager.getManager().getCheckingPermissionList());
            finish();
            return;
        }
        PermissionRequestManager.getManager().preRequestPermission();
        net.easyconn.carman.permission.e checkingPermission = PermissionRequestManager.getManager().getCheckingPermission();
        if (checkingPermission == null || checkingPermission.f() != net.easyconn.carman.permission.e.a.STATE_GRANT) {
            L.e("PermissionRequestActivity", "preRequestPermissions checkingPermission = " + PermissionRequestManager.getManager().getCheckingPermission());
            a0(new Runnable() { // from class: net.easyconn.carman.y1
                @Override // java.lang.Runnable
                public final void run() {
                    PermissionRequestActivity.R(this.f58444b);
                }
            });
            return;
        }
        L.e("PermissionRequestActivity", "permissionGrant checkingPermission = " + PermissionRequestManager.getManager().getCheckingPermission());
        F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(PermissionRequestActivity this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.g0();
        PermissionBridge.getImpl().initDisplayContent(this$0.permissionGuideView, PermissionRequestManager.getManager().getCheckingPermission());
        this$0.D();
        this$0.Z();
    }

    private final void S() {
        this.intentLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: net.easyconn.carman.x1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PermissionRequestActivity.T(this.f58439a, (ActivityResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(final PermissionRequestActivity this$0, ActivityResult activityResult) {
        Intrinsics.j(this$0, "this$0");
        net.easyconn.carman.permission.e checkingPermission = PermissionRequestManager.getManager().getCheckingPermission();
        if (checkingPermission != null) {
            j.o(this$0.runnable);
            boolean z6 = true;
            if (checkingPermission instanceof net.easyconn.carman.permission.c) {
                net.easyconn.carman.permission.c cVar = (net.easyconn.carman.permission.c) checkingPermission;
                cVar.L(activityResult);
                L.d("PermissionRequestActivity", "registerIntentLauncher CheckingCastScreenPermission: resultCode=" + activityResult.getResultCode());
                if (activityResult.getResultCode() == -1) {
                    if ((!net.easyconn.carman.common.base.z1.A().p() || !net.easyconn.carman.common.base.o0.I()) && net.easyconn.carman.common.base.z1.A().p()) {
                        z6 = false;
                    }
                    if (cVar.J() && z6) {
                        PermissionBridge.getImpl().startMirrorProjectionPermission(activityResult);
                    }
                    j.q(new Runnable() { // from class: net.easyconn.carman.z1
                        @Override // java.lang.Runnable
                        public final void run() {
                            PermissionRequestActivity.U(this.f58453b);
                        }
                    }, 500L);
                } else {
                    this$0.M(false);
                    PermissionBridge.getImpl().onHandleMediaProjectionPermission(false);
                }
            } else {
                this$0.M(activityResult.getResultCode() == -1);
            }
        }
        L.d("PermissionRequestActivity", "registerIntentLauncher result = " + activityResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(PermissionRequestActivity this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.M(true);
        PermissionBridge.getImpl().onHandleMediaProjectionPermission(true);
    }

    private final void V() {
        this.permissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: net.easyconn.carman.w1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PermissionRequestActivity.W(this.f58414a, (Map) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(PermissionRequestActivity this$0, Map map) {
        Intrinsics.j(this$0, "this$0");
        j.o(this$0.runnable);
        boolean zBooleanValue = true;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                zBooleanValue &= ((Boolean) it.next()).booleanValue();
            }
        }
        net.easyconn.carman.permission.e checkingPermission = PermissionRequestManager.getManager().getCheckingPermission();
        if (checkingPermission != null) {
            boolean zE0 = this$0.e0(checkingPermission.p());
            if (!zE0) {
                SpUtil.put(this$0, checkingPermission.q(), Boolean.TRUE);
            }
            L.d("PermissionRequestActivity", "registerForActivityResult ret = " + zBooleanValue + " ,rationale = " + zE0 + " ,permissionEndTime = " + (System.currentTimeMillis() - this$0.permissionStartTime));
            this$0.M(zBooleanValue);
        }
    }

    private final void X(net.easyconn.carman.permission.e checkingPermission) {
        checkingPermission.v(this, this.permissionLauncher, this.intentLauncher);
        if (checkingPermission instanceof net.easyconn.carman.permission.c) {
            j.q(this.requestNoResponse, 2000L);
        } else {
            this.settingResume = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(PermissionRequestActivity this$0) {
        Intrinsics.j(this$0, "this$0");
        net.easyconn.carman.permission.e checkingPermission = PermissionRequestManager.getManager().getCheckingPermission();
        if (checkingPermission != null) {
            L.e("PermissionRequestActivity", "request permission no response");
            this$0.O(checkingPermission.f() == net.easyconn.carman.permission.e.a.STATE_GRANT);
        }
    }

    private final void Z() {
        net.easyconn.carman.permission.e checkingPermission = PermissionRequestManager.getManager().getCheckingPermission();
        if (checkingPermission != null) {
            if (checkingPermission.s()) {
                this.permissionStartTime = System.currentTimeMillis();
                X(checkingPermission);
                PermissionRequestManager.getManager().requestedState();
                return;
            }
            this.deniedForever = SpUtil.getBoolean(this, checkingPermission.q(), false);
            L.d("PermissionRequestActivity", "deniedForever:" + this.deniedForever + " ,permissionType = " + checkingPermission.u() + " ,permissions = " + Arrays.toString(checkingPermission.p()));
            String[] strArrP = checkingPermission.p();
            Intrinsics.g(strArrP);
            if (PermissionCheck.checkPermissionGrant(strArrP)) {
                O(true);
                return;
            }
            if (!this.deniedForever) {
                this.permissionStartTime = System.currentTimeMillis();
                j.q(this.requestNoResponse, 2000L);
                checkingPermission.v(this, this.permissionLauncher, this.intentLauncher);
                PermissionRequestManager.getManager().requestedState();
                return;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                String[] strArrP2 = checkingPermission.p();
                Intrinsics.g(strArrP2);
                if (!(strArrP2.length == 0)) {
                    String[] strArrP3 = checkingPermission.p();
                    Intrinsics.g(strArrP3);
                    if (strArrP3[0].equals("android.permission.READ_MEDIA_IMAGES")) {
                        this.permissionStartTime = System.currentTimeMillis();
                        checkingPermission.v(this, this.permissionLauncher, this.intentLauncher);
                        PermissionRequestManager.getManager().requestedState();
                        return;
                    }
                }
            }
            this.permissionStartTime = System.currentTimeMillis();
            h0();
        }
    }

    private final void a0(Runnable runnable) {
        if (runnable != null) {
            if (I()) {
                runnable.run();
                return;
            }
            try {
                Collection onResumeFinished = this.onResumeFinished;
                Intrinsics.i(onResumeFinished, "onResumeFinished");
                synchronized (onResumeFinished) {
                    try {
                        if (!this.onResumeFinished.contains(runnable)) {
                            this.onResumeFinished.add(runnable);
                        }
                        Unit unit = Unit.f48771a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e7) {
                L.e("PermissionRequestActivity", "runOnceOnResumeFinished e = " + e7);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(PermissionRequestActivity this$0) {
        Intrinsics.j(this$0, "this$0");
        PermissionBridge.getImpl().showGuide(this$0.permissionGuideView, PermissionRequestManager.getManager().getCheckingPermission());
    }

    private final boolean e0(String[] permissions) {
        if (permissions != null) {
            for (String str : permissions) {
                if (shouldShowRequestPermissionRationale(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void f0() {
        PermissionRequestManager.getManager().preRequestPermission();
        net.easyconn.carman.permission.e checkingPermission = PermissionRequestManager.getManager().getCheckingPermission();
        if (checkingPermission != null) {
            PermissionBridge.getImpl().initDisplayContent(this.permissionGuideView, checkingPermission);
            PermissionBridge.getImpl().showFrontDialog(this, checkingPermission, new b());
        }
    }

    private final void g0() {
        if (this.isShowCar) {
            j.o(this.runnable);
            j.q(this.runnable, 300L);
        }
    }

    private final void h0() {
        runOnUiThread(new Runnable() { // from class: net.easyconn.carman.q1
            @Override // java.lang.Runnable
            public final void run() {
                PermissionRequestActivity.i0(this.f56786b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(PermissionRequestActivity this$0) {
        Intrinsics.j(this$0, "this$0");
        if (!net.easyconn.carman.common.base.o0.z().Q()) {
            PermissionBridge.getImpl().showToSettingDialog(this$0, PermissionRequestManager.getManager().getCheckingPermission(), this$0.new c());
            return;
        }
        if (PermissionRequestManager.getManager().getCheckingPermission() instanceof net.easyconn.carman.permission.g) {
            net.easyconn.carman.permission.e checkingPermission = PermissionRequestManager.getManager().getCheckingPermission();
            if (checkingPermission != null) {
                checkingPermission.v(this$0, this$0.permissionLauncher, this$0.intentLauncher);
            }
        } else {
            EasyConnPermissionUtils.skipSetting(this$0);
        }
        this$0.settingResume = true;
        PermissionRequestManager.getManager().requestedState();
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final boolean getSettingResume() {
        return this.settingResume;
    }

    public final boolean I() {
        return this.isShowing.get();
    }

    public final void c0(int i7) {
        this.resumeTimes = i7;
    }

    public final void d0(boolean z6) {
        this.settingResume = z6;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        WindowInsetsController windowInsetsController;
        super.onCreate(savedInstanceState);
        L.d("PermissionRequestActivity", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE);
        J();
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        H();
        if (Build.VERSION.SDK_INT >= 30 && (windowInsetsController = getWindow().getDecorView().getWindowInsetsController()) != null) {
            windowInsetsController.hide(WindowInsets.Type.navigationBars());
        }
        View viewCreatePermissionView = PermissionBridge.getImpl().createPermissionView(this);
        this.permissionGuideView = viewCreatePermissionView;
        setContentView(viewCreatePermissionView);
        this.isShowCar = getIntent().getBooleanExtra("PERMISSION_SHOW_CAR", true);
        V();
        S();
        a0(new Runnable() { // from class: net.easyconn.carman.r1
            @Override // java.lang.Runnable
            public final void run() {
                PermissionRequestActivity.K(this.f56793b);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        PermissionBridge.getImpl().onFinish();
        final PermissionCheck.RequestResultListener listener = PermissionRequestManager.getManager().getListener();
        PermissionRequestManager.getManager().reset();
        j.q(new Runnable() { // from class: net.easyconn.carman.v1
            @Override // java.lang.Runnable
            public final void run() {
                PermissionRequestActivity.L(listener, this);
            }
        }, 100L);
        this.onResumeFinished.clear();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(final Intent intent) {
        super.onNewIntent(intent);
        L.d("PermissionRequestActivity", "onNewIntent");
        this.resumeTimes = 0;
        a0(new Runnable() { // from class: net.easyconn.carman.u1
            @Override // java.lang.Runnable
            public final void run() {
                PermissionRequestActivity.N(intent, this);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.isShowing.set(false);
        j.o(this.requestNoResponse);
        L.d("PermissionRequestActivity", "set isPaused = true");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.isShowing.set(true);
        L.d("PermissionRequestActivity", "settingResume = " + this.settingResume);
        if (PermissionRequestManager.getManager().isEmptyPermission()) {
            L.d("PermissionRequestActivity", "onResume() isEmptyPermission = true");
            finish();
            return;
        }
        if (this.settingResume) {
            this.settingResume = false;
            j.q(new Runnable() { // from class: net.easyconn.carman.p1
                @Override // java.lang.Runnable
                public final void run() {
                    PermissionRequestActivity.P(this.f56396b);
                }
            }, 500L);
        }
        PermissionBridge.getImpl().refreshScreenAlwaysLight();
        this.resumeTimes++;
        L.d("PermissionRequestActivity", "resumeTimes = " + this.resumeTimes);
        Collection onResumeFinished = this.onResumeFinished;
        Intrinsics.i(onResumeFinished, "onResumeFinished");
        synchronized (onResumeFinished) {
            try {
                Collection<Runnable> onResumeFinished2 = this.onResumeFinished;
                Intrinsics.i(onResumeFinished2, "onResumeFinished");
                for (Runnable runnable : onResumeFinished2) {
                    L.d("PermissionRequestActivity", "onResume() waitExecuteRunnable: " + runnable);
                    runnable.run();
                }
                this.onResumeFinished.clear();
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus && PermissionBridge.getImpl().showPermissionActivityWhenFullScreen()) {
            C(this);
        }
    }
}
