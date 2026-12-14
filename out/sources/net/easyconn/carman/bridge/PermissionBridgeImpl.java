package net.easyconn.carman.bridge;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import net.easyconn.carman.TrueMirrorService;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.z0;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.DialogTips;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.PermissionRequestManager;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.PermissionActivityView;
import q2.r;

/* JADX INFO: loaded from: classes7.dex */
public class PermissionBridgeImpl implements PermissionBridgeInterface, PermissionBridgeInterface.EasyConnPermission {
    private static final String TAG = "PermissionBridgeImpl";

    private boolean isShowPermissionOnCar() {
        b0 b0VarM = h0.k(net.easyconn.carman.common.base.x.a()).m();
        return o0.I() && b0VarM.n() && b0VarM.a0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestMirrorProjectionPermission$0(Activity activity, MediaProjection mediaProjection, int i7) {
        if (mediaProjection == null) {
            refuseMirrorProjection();
            return;
        }
        o0.z().C0(true);
        sendTrueMirrorOpen();
        if (o0.z().O()) {
            return;
        }
        h0.k(activity.getApplicationContext()).m().f1(" requestMirrorProjection() onResult");
    }

    private void sendTrueMirrorOpen() {
        j4.z zVar = new j4.z(net.easyconn.carman.common.base.x.a());
        zVar.b(101, 1, 2048);
        h0.k(net.easyconn.carman.common.base.x.a()).m().e(zVar);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void breakPermissionRequest() {
        net.easyconn.carman.common.bluetoothpair.p.N().B();
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public View createPermissionView(Context context) {
        return new PermissionActivityView(context);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getCastScreenPermission(Context context) {
        return net.easyconn.carman.permission.f.b(context);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getCheckingPermissionFromCache(Context context, PermissionCheck.PermissionsCache permissionsCache) {
        return net.easyconn.carman.permission.f.c(context, permissionsCache);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getCommonPermission(Context context, int i7) {
        return net.easyconn.carman.permission.f.e(context, i7);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public List<net.easyconn.carman.permission.e> getEasyConnCheckingPermission(Context context, DialogTips dialogTips, boolean z6) {
        return net.easyconn.carman.permission.f.f(context, dialogTips, z6);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getFloatCheckingPermission(Context context) {
        return net.easyconn.carman.permission.f.g(context);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getNotificationBarPermission(Context context) {
        return net.easyconn.carman.permission.f.i(context);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public net.easyconn.carman.permission.e getNotificationPermission(Context context) {
        return net.easyconn.carman.permission.f.i(context);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public String getRequestContent(int i7, boolean z6) {
        int i8;
        Application applicationA = net.easyconn.carman.common.base.x.a();
        switch (i7) {
            case 1:
            case 7:
                if (z6) {
                    i8 = Build.VERSION.SDK_INT >= 33 ? net.easyconn.carman.common.R.string.please_open_rw_storage_permission_13 : net.easyconn.carman.common.R.string.please_open_rw_storage_permission;
                } else {
                    i8 = Build.VERSION.SDK_INT >= 33 ? net.easyconn.carman.common.R.string.please_open_rw_storage_permission_on_phone_13 : net.easyconn.carman.common.R.string.please_open_rw_storage_permission_on_phone;
                }
                return applicationA.getString(i8);
            case 2:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_record_permission : net.easyconn.carman.common.R.string.please_open_record_permission_on_phone);
            case 3:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_read_calllog_permission : net.easyconn.carman.common.R.string.please_open_read_calllog_permission_on_phone);
            case 4:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_read_contacts_permission : net.easyconn.carman.common.R.string.please_open_read_contacts_permission_on_phone);
            case 5:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_call_phone_permission : net.easyconn.carman.common.R.string.please_open_call_phone_permission_on_phone);
            case 6:
            case 13:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_location_permission : net.easyconn.carman.common.R.string.please_open_location_permission_on_phone);
            case 8:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_background_location_permission : net.easyconn.carman.common.R.string.please_open_background_location_permission_on_phone);
            case 9:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_camera_permission : net.easyconn.carman.common.R.string.please_open_camera_on_phone);
            case 10:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_permission : net.easyconn.carman.common.R.string.please_open_permission_on_phone);
            case 11:
            case 12:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_bluetooth_connect_permission : net.easyconn.carman.common.R.string.please_open_bluetooth_connect_permission_on_phone);
            case 14:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_read_phone_state : net.easyconn.carman.common.R.string.please_open_read_phone_state_on_phone);
            case 15:
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_nearby_devices : net.easyconn.carman.common.R.string.please_open_nearby_devices_on_phone);
            default:
                L.e(TAG, "getRequestContent permissionType = " + i7);
                return applicationA.getString(z6 ? net.easyconn.carman.common.R.string.please_open_permission : net.easyconn.carman.common.R.string.please_open_permission_on_phone);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public String[] getRequestPermissions(int i7) {
        return new String[0];
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void initDisplayContent(View view, net.easyconn.carman.permission.e eVar) {
        if (view instanceof PermissionActivityView) {
            ((PermissionActivityView) view).p(eVar);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean isAgainRequest() {
        net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
        return (fVarK instanceof net.easyconn.carman.permission.s) && ((net.easyconn.carman.permission.s) fVarK).D();
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean isAgainRequestPermission() {
        net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
        if (!(fVarK instanceof net.easyconn.carman.permission.s) || !((net.easyconn.carman.permission.s) fVarK).D()) {
            return false;
        }
        L.d(TAG, "isAgainRequest for FloatingMirror");
        return true;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean isPhone() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        b0 b0VarM = h0.k(applicationA).m();
        if (b0VarM.w0() || b0VarM.k0() || b0VarM.g0()) {
            return true;
        }
        r rVarA = q2.h0.F().A();
        MirrorBasePresentation mirrorBasePresentationA = rVarA != null ? rVarA.A() : null;
        if (!b0VarM.n() || !b0VarM.a0()) {
            return (mirrorBasePresentationA == null || !mirrorBasePresentationA.isShowing()) && !h0.k(applicationA).m().n();
        }
        if (b0VarM.h0()) {
            return mirrorBasePresentationA == null || !mirrorBasePresentationA.isShowing();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean isRequestMirrorProjection() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean isVoiceAlive() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void lightScreenAndDarkLater() {
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof BaseActivity) {
            ((BaseActivity) activityO).B();
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onFinish() {
        net.easyconn.carman.permission.x.f56466a.e();
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onHandleMediaProjectionPermission(boolean z6) {
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onPermissionResult(int i7, boolean z6) {
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onReadyRequestPermission() {
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onResetLayer(List<net.easyconn.carman.permission.e> list) {
        net.easyconn.carman.common.base.mirror.f fVarE = net.easyconn.carman.common.base.mirror.h.f().e("MirrorPermissionLayer");
        net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
        L.d(TAG, "onResetLayer: removeLayer=" + fVarE + ", topLayer = " + fVarK);
        b0 b0VarM = h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (fVarE instanceof net.easyconn.carman.permission.s) {
            if (OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.U0() && !list.isEmpty()) {
                L.e(TAG, "againRequest permission");
                ((net.easyconn.carman.permission.s) fVarE).y(list);
                return;
            }
            ((net.easyconn.carman.permission.s) fVarE).J();
            if (fVarK instanceof net.easyconn.carman.permission.s) {
                net.easyconn.carman.common.base.mirror.h.f().p();
            } else {
                net.easyconn.carman.common.base.mirror.h.f().y(fVarE);
            }
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void onlySupportMirrorShowDialog(String str) {
        L.d(TAG, "onlySupportMirrorShowDialog: from=" + str);
        b0 b0VarM = h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (Config.isOnlySupportMirror() || (b0VarM.d0() && !b0VarM.g0())) {
            Application applicationA = net.easyconn.carman.common.base.x.a();
            DialogTips dialogTips = new DialogTips();
            dialogTips.setShowLandScape(false);
            dialogTips.setShowSafeDrive(false);
            dialogTips.setShowToMirror(true);
            dialogTips.setShowOperateOnPhone(12);
            dialogTips.setSwitchFront(false);
            boolean zIsAllPermissionOk = PermissionCheck.isAllPermissionOk(net.easyconn.carman.permission.f.f(applicationA, dialogTips, true));
            L.d(TAG, "onlySupportMirrorShowDialog: isOnlySupportMirror, isAllPermissionOk = " + zIsAllPermissionOk);
            if (zIsAllPermissionOk) {
                L.w(TAG, "onlySupportMirrorShowDialog: isOnlySupportMirror, return!");
                return;
            }
            if (OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.U0()) {
                L.w(TAG, "onlySupportMirrorShowDialog: support float mirror, return!");
                return;
            }
            if (!b0VarM.n()) {
                L.w(TAG, "onlySupportMirrorShowDialog: not connect, return!");
                return;
            }
            net.easyconn.carman.common.base.mirror.q qVarH = net.easyconn.carman.common.base.mirror.h.f().h();
            L.w(TAG, "onlySupportMirrorShowDialog: isOnlySupportMirror, show toTrueMirror Dialog");
            if (qVarH != null) {
                qVarH.N(new v3.m());
            } else {
                L.d(TAG, "onlySupportMirrorShowDialog: carImpl is null");
            }
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void refreshScreenAlwaysLight() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        ScreenBrightnessUtils.refreshScreenAlwaysLight(c2.a.c(applicationA).i(applicationA));
    }

    public void refuseMirrorProjection() {
        j4.z zVar = new j4.z(net.easyconn.carman.common.base.x.a());
        zVar.a(101, 16384);
        h0.k(net.easyconn.carman.common.base.x.a()).m().e(zVar);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void requestMirrorProjectionPermission() {
        final Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof FragmentActivity) {
            L.d(TAG, "requestMirrorProjection() activity:" + activityO);
            if (!o0.z().l()) {
                net.easyconn.carman.f.i();
                TrueMirrorService.o((FragmentActivity) activityO, new z0() { // from class: net.easyconn.carman.bridge.v
                    @Override // net.easyconn.carman.common.base.z0
                    public final void a(MediaProjection mediaProjection, int i7) {
                        this.f54046a.lambda$requestMirrorProjectionPermission$0(activityO, mediaProjection, i7);
                    }
                });
                return;
            }
            o0.z().C0(true);
            sendTrueMirrorOpen();
            if (o0.z().O()) {
                return;
            }
            h0.k(net.easyconn.carman.common.base.x.a()).m().f1(" requestMirrorProjection() canUseTrueMirror");
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean shouldWaitSelfRetry(final Runnable runnable) {
        if (!net.easyconn.carman.common.bluetoothpair.p.N().T() || runnable == null) {
            return false;
        }
        L.d(TAG, "wait requestPermission when show bluetooth");
        net.easyconn.carman.common.bluetoothpair.p.N().B0(new net.easyconn.carman.common.bluetoothpair.p.e() { // from class: net.easyconn.carman.bridge.u
            @Override // net.easyconn.carman.common.bluetoothpair.p.e
            public final void a() {
                runnable.run();
            }
        });
        net.easyconn.carman.common.base.mirror.v.l(net.easyconn.carman.common.R.string.please_operate_on_mirror);
        return true;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void showFront() {
        net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
        if (isShowPermissionOnCar() && (fVarK instanceof net.easyconn.carman.permission.s)) {
            ((net.easyconn.carman.permission.s) fVarK).showFront();
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void showFrontDialog(Context context, net.easyconn.carman.permission.e eVar, u3.h hVar) {
        net.easyconn.carman.permission.x.f56466a.h(context, eVar, hVar);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void showGuide(View view, net.easyconn.carman.permission.e eVar) {
        if (eVar != null && view != null) {
            boolean z6 = SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), eVar.q(), false);
            if (eVar.t() || z6) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
        if (PermissionRequestManager.getManager().showPermissionOnCar()) {
            net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
            if (fVarK instanceof net.easyconn.carman.permission.s) {
                ((net.easyconn.carman.permission.s) fVarK).H();
                return;
            }
            net.easyconn.carman.permission.s sVar = new net.easyconn.carman.permission.s();
            sVar.A(PermissionRequestManager.getManager().getCheckingPermissionList());
            net.easyconn.carman.common.base.mirror.h.f().a(sVar);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public boolean showPermissionActivityWhenFullScreen() {
        return l2.g.b() != null;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void showPermissionOnCar() {
        b0 b0VarM = h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (o0.I() && b0VarM.n() && b0VarM.a0()) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.please_finish_permission_on_phone);
        }
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public PermissionRequestManager.OnShowFrontListener showRequestPermissionLayer(List<net.easyconn.carman.permission.e> list) {
        if (!isShowPermissionOnCar() || (net.easyconn.carman.common.base.mirror.h.f().k() instanceof net.easyconn.carman.permission.s)) {
            return null;
        }
        net.easyconn.carman.permission.s sVar = new net.easyconn.carman.permission.s();
        sVar.A(list);
        net.easyconn.carman.common.base.mirror.h.f().a(sVar);
        return sVar;
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void showToSettingDialog(Context context, net.easyconn.carman.permission.e eVar, u3.h hVar) {
        net.easyconn.carman.permission.x.f56466a.k(context, eVar, hVar);
    }

    @Override // net.easyconn.carman.bridge.PermissionBridgeInterface
    public void startMirrorProjectionPermission(ActivityResult activityResult) {
        TrueMirrorService.s(activityResult);
    }
}
