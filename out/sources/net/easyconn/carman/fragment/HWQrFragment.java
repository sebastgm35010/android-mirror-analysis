package net.easyconn.carman.fragment;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.net.wifi.p2p.WifiP2pDevice;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.hmsscankit.OnErrorCallback;
import com.huawei.hms.hmsscankit.OnResultCallback;
import com.huawei.hms.hmsscankit.RemoteView;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanBase;
import i2.f;
import j$.net.URLDecoder;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import l2.e;
import l2.g;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.common.base.l2;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorLoadingDialog;
import net.easyconn.carman.common.base.mirror.d;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.n2;
import net.easyconn.carman.common.base.u2;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.base.y2;
import net.easyconn.carman.fragment.HWQrFragment;
import net.easyconn.carman.j;
import net.easyconn.carman.qr.QrScanLine;
import net.easyconn.carman.utils.BleConnectPresenter;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocationUtils;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.WifiUtls;
import net.easyconn.carman.view.QrScanHintView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes7.dex */
public class HWQrFragment extends BaseFragment implements n1.b {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final String[] f55267y0 = {"android.permission.CAMERA"};

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final Pattern f55268z0 = Pattern.compile("[0-9]*");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ViewGroup f55269f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private QrScanHintView f55270g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private QrScanLine f55271h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private RemoteView f55272i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f55273j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ViewGroup f55274k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private MirrorLoadingDialog f55275l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private String f55276m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private String f55277n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private String f55278o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private String f55279p0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private Rect f55281r0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private f f55285v0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final Map f55280q0 = new HashMap();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final int f55282s0 = 128;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f55283t0 = false;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f55284u0 = false;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final Runnable f55286w0 = new c(null);

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final Runnable f55287x0 = new b();

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            HWQrFragment.this.finish();
        }
    }

    class b implements Runnable {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(int i7) {
            L.d("HWQrFragment", "onDismiss() dismissType:" + i7);
            BleConnectPresenter.getInstance().setScanDialogShowing(false);
        }

        @Override // java.lang.Runnable
        public void run() {
            HWQrFragment.this.f55275l0 = (MirrorLoadingDialog) d.d(MirrorLoadingDialog.class);
            if (HWQrFragment.this.f55275l0 != null) {
                HWQrFragment.this.f55275l0.setCanceledOnTouchOutside(false);
                HWQrFragment.this.f55275l0.setOnDismissListener(new MirrorDialog.b() { // from class: net.easyconn.carman.fragment.a
                    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
                    public final void a(int i7) {
                        HWQrFragment.b.b(i7);
                    }
                });
                HWQrFragment.this.f55275l0.show();
                BleConnectPresenter.getInstance().setScanDialogShowing(true);
                j.i().g(HWQrFragment.this.f55286w0, HWQrFragment.this.f55283t0 ? 15000 : AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c implements Runnable {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b() {
            Activity activityB = g.b();
            if (activityB instanceof BaseActivity) {
                Fragment fragmentG0 = ((BaseActivity) activityB).g0();
                if (fragmentG0 instanceof HWQrFragment) {
                    L.d("HWQrFragment", "wait time out runnable run");
                    HWQrFragment hWQrFragment = (HWQrFragment) fragmentG0;
                    hWQrFragment.d0();
                    hWQrFragment.s0();
                    hWQrFragment.i0(null);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            j.p(new Runnable() { // from class: net.easyconn.carman.fragment.b
                @Override // java.lang.Runnable
                public final void run() {
                    HWQrFragment.c.b();
                }
            });
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    public HWQrFragment() {
    }

    private void A0() {
        try {
            Vibrator vibrator = (Vibrator) this.mActivity.getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
        } catch (Exception e7) {
            L.e("HWQrFragment", e7);
        }
    }

    private int[] Y(String str) {
        String[] strArrSplit = str.split("\\|");
        int[] iArr = new int[strArrSplit.length];
        for (int i7 = 0; i7 < strArrSplit.length; i7++) {
            if (!TextUtils.isEmpty(strArrSplit[i7])) {
                try {
                    iArr[i7] = Integer.parseInt(strArrSplit[i7]);
                } catch (Exception unused) {
                    return iArr;
                }
            }
        }
        return iArr;
    }

    private boolean Z(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int i7 : Y(str)) {
            if (i7 > 0 && x0(i7)) {
                return true;
            }
        }
        return false;
    }

    private void a0() {
        String[] strArr = f55267y0;
        if (!b0(strArr)) {
            requestPermissions(strArr, 1);
            return;
        }
        String[] strArr2 = LocationUtils.LOCATION_PERMISSION;
        if (b0(strArr2)) {
            w0();
            v0();
        } else {
            L.w("HWQrFragment", "location permission not granted");
            requestPermissions(strArr2, 2);
        }
    }

    private boolean b0(String[] strArr) {
        if (k0()) {
            return PermissionCheck.checkPermissionGrant(x.a(), strArr);
        }
        return true;
    }

    private void c0(WifiP2pDevice wifiP2pDevice) {
        if (this.mActivity == null) {
            L.w("HWQrFragment", "mActivity is null");
            return;
        }
        String str = this.f55278o0;
        if (str != null && str.length() > 0) {
            ClientVerify.setCarUUID(this.f55278o0);
        }
        if (wifiP2pDevice.status == 0) {
            y0(true);
            return;
        }
        if (a3.f54188b) {
            L.e("HWQrFragment", "other device is connected, disconnect it");
            a3.e(this.mActivity);
            finish();
        } else {
            u2 u2VarX = u2.x(this.mActivity);
            if (u2VarX.A()) {
                L.d(getSelfTag(), "current is doing connecting");
                u2VarX.I(this.mActivity);
            } else {
                u2VarX.r(this.mActivity, wifiP2pDevice, true);
            }
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        j.p(new Runnable() { // from class: y2.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f60834b.l0();
            }
        });
    }

    private void e0(boolean z6) {
        if (this.f55284u0) {
            L.d("HWQrFragment", "already handle matched device");
            return;
        }
        for (n2 n2Var : y2.q(x.a()).o()) {
            if (TextUtils.equals(n2Var.b(), this.f55276m0)) {
                L.d("HWQrFragment", "findWifiP2pDeviceObject match device:" + this.f55276m0 + ", showDialog:" + z6);
                this.f55284u0 = true;
                s0();
                j.i().n(this.f55286w0);
                j.o(this.f55287x0);
                d0();
                i0(n2Var.d());
                return;
            }
        }
        if (z6) {
            L.d("HWQrFragment", "show dialog and wait for device available");
            RemoteView remoteView = this.f55272i0;
            if (remoteView != null) {
                remoteView.pauseContinuouslyScan();
            }
            QrScanLine qrScanLine = this.f55271h0;
            if (qrScanLine != null) {
                qrScanLine.a();
            }
            j.o(this.f55287x0);
            j.q(this.f55287x0, 200L);
        }
    }

    private void g0() {
        PermissionCheck.startCheckPermission(12, new PermissionCheck.RequestResultListener() { // from class: y2.i
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                this.f60835b.m0(z6);
            }
        });
    }

    private void h0(String str) {
        L.d("HWQrFragment", "handleBleResult->" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map mapQ0 = q0(str);
        String str2 = (String) mapQ0.get("modelid");
        String str3 = (String) mapQ0.get("carbrand");
        String str4 = (String) mapQ0.get("carmode");
        if (!TextUtils.isEmpty(str2)) {
            w3.c.h().k(null, str2, str3, str4);
        }
        String str5 = (String) mapQ0.get("ble");
        IDevice iDeviceE0 = k1.b.c0().e0();
        if (TextUtils.isEmpty(str5) || iDeviceE0 != null) {
            return;
        }
        this.f55279p0 = str5;
        L.d("HWQrFragment", "mBleDeviceMap is:" + this.f55280q0);
        if (this.f55280q0.containsKey(str5)) {
            IDevice iDevice = (IDevice) this.f55280q0.get(str5);
            k1.b.c0().D0();
            k1.b.c0().Z(iDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(WifiP2pDevice wifiP2pDevice) {
        if (this.f55283t0) {
            Activity activity = this.mActivity;
            if (activity instanceof BaseActivity) {
                ((BaseActivity) activity).G0(new ConnectErrorFragment(), false);
                return;
            }
            return;
        }
        if (wifiP2pDevice != null) {
            L.d("HWQrFragment", wifiP2pDevice.deviceName + " in device list, status:" + wifiP2pDevice.status);
            c0(wifiP2pDevice);
            return;
        }
        L.d("HWQrFragment", this.f55276m0 + " not in device list");
        if (TextUtils.isEmpty(this.f55277n0)) {
            L.d("HWQrFragment", "macAddress is null, to error view");
            y0(false);
            return;
        }
        if (!y2.q(x.a()).p()) {
            L.d("HWQrFragment", "discoverPeers failed, to error view");
            y0(false);
            return;
        }
        L.d("HWQrFragment", "new WifiP2pDevice object by mac:" + this.f55277n0);
        WifiP2pDevice wifiP2pDevice2 = new WifiP2pDevice();
        wifiP2pDevice2.deviceName = this.f55276m0;
        wifiP2pDevice2.deviceAddress = this.f55277n0;
        wifiP2pDevice2.status = 3;
        c0(wifiP2pDevice2);
    }

    private void j0() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i7 = getResources().getDisplayMetrics().widthPixels;
        int i8 = getResources().getDisplayMetrics().heightPixels;
        int i9 = (int) (displayMetrics.density * 240.0f);
        Rect rect = new Rect();
        this.f55281r0 = rect;
        int i10 = i7 / 2;
        int i11 = i9 / 2;
        int i12 = i10 - i11;
        rect.left = i12;
        int i13 = i10 + i11;
        rect.right = i13;
        int i14 = (i8 / 2) - i11;
        rect.top = i14 - ((int) TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics()));
        Rect rect2 = this.f55281r0;
        rect2.bottom = rect2.top + rect2.width();
        Rect rect3 = new Rect();
        rect3.left = i12;
        rect3.right = i13;
        int iApplyDimension = i14 - ((int) TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics()));
        rect3.top = iApplyDimension;
        rect3.bottom = iApplyDimension + rect3.width();
        ArrayList arrayList = new ArrayList();
        Rect rect4 = new Rect();
        rect4.left = 0;
        rect4.top = 0;
        rect4.right = i7;
        rect4.bottom = this.f55281r0.top;
        arrayList.add(rect4);
        Rect rect5 = new Rect();
        rect5.left = 0;
        Rect rect6 = this.f55281r0;
        rect5.top = rect6.top;
        rect5.right = rect6.left;
        rect5.bottom = rect6.bottom;
        arrayList.add(rect5);
        Rect rect7 = new Rect();
        Rect rect8 = this.f55281r0;
        rect7.left = rect8.right;
        rect7.top = rect8.top;
        rect7.right = i7;
        rect7.bottom = rect8.bottom;
        arrayList.add(rect7);
        Rect rect9 = new Rect();
        rect9.left = 0;
        rect9.top = this.f55281r0.bottom;
        rect9.right = i7;
        rect9.bottom = i8;
        arrayList.add(rect9);
        L.d("HWQrFragment", "initScanView() mCenterRect: " + this.f55281r0);
        RemoteView remoteViewBuild = new RemoteView.Builder().setContext(getActivity()).setBoundingBox(this.f55281r0).setFormat(HmsScanBase.QRCODE_SCAN_TYPE, new int[0]).build();
        this.f55272i0 = remoteViewBuild;
        remoteViewBuild.setOnResultCallback(new OnResultCallback() { // from class: y2.f
            @Override // com.huawei.hms.hmsscankit.OnResultCallback
            public final void onResult(HmsScan[] hmsScanArr) {
                this.f60833a.n0(hmsScanArr);
            }
        });
        this.f55272i0.setOnErrorCallback(new OnErrorCallback() { // from class: y2.g
            @Override // com.huawei.hms.hmsscankit.OnErrorCallback
            public final void onError(int i15) {
                HWQrFragment.o0(i15);
            }
        });
        this.f55269f0.addView(this.f55272i0, new FrameLayout.LayoutParams(-1, -1));
        this.f55270g0.a(this.f55281r0, arrayList, GeneralUtil.getFormatString(getString(R.string.qr_scan_hint)));
        this.f55272i0.onCreate(null);
        L.d("HWQrFragment", "vScanView.onCreate()");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = this.f55281r0.bottom + DimenUtil.dp2PixelSize(getContext(), 20.0f);
        layoutParams.setMarginStart(DimenUtil.dp2PixelSize(getContext(), 16.0f));
        layoutParams.setMarginEnd(DimenUtil.dp2PixelSize(getContext(), 16.0f));
        layoutParams.gravity = 1;
        TextView textView = new TextView(getContext());
        textView.setTextColor(ContextCompat.getColor(this.f55269f0.getContext(), net.easyconn.carman.theme.dark.R.color.white));
        textView.setTextSize(1, 18.0f);
        textView.setText(GeneralUtil.getFormatString(getString(R.string.qr_scan_hint)));
        textView.setGravity(17);
        this.f55269f0.addView(textView, layoutParams);
    }

    public static boolean k0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0() {
        MirrorLoadingDialog mirrorLoadingDialog = this.f55275l0;
        if (mirrorLoadingDialog == null || !mirrorLoadingDialog.isShowing()) {
            return;
        }
        this.f55275l0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(boolean z6) {
        if (!z6) {
            finish();
        } else if (l2.c.b(getContext())) {
            u0();
        } else {
            startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), BleConnectPresenter.REQUSET_BLUETOOTH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(HmsScan[] hmsScanArr) {
        HmsScan hmsScan;
        String originalValue;
        r0(hmsScanArr);
        if (hmsScanArr == null || hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || (originalValue = hmsScan.getOriginalValue()) == null || originalValue.length() <= 0) {
            return;
        }
        if (f55268z0.matcher(originalValue).matches()) {
            L.d("HWQrFragment", "scan result error, rescan");
            return;
        }
        if (!originalValue.contains("rom.carbit.lo")) {
            h0(originalValue);
            z0(originalValue);
            return;
        }
        finish();
        f fVar = this.f55285v0;
        if (fVar != null) {
            fVar.a(originalValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o0(int i7) {
        L.e("HWQrFragment", "onError() code: " + i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(boolean z6) {
        if (this.mActivity instanceof BaseActivity) {
            finish();
            if (a3.f54188b && z6) {
                v.e(R.string.qr_result_connected_retry);
                return;
            }
            if (WifiUtls.isWifiApOpen(x.a())) {
                v.e(R.string.scan_error_hint_ap);
                return;
            }
            if (y2.q(this.mActivity).p()) {
                v.j(GeneralUtil.getFormatString(getString(R.string.qr_result_restart_retry)));
                return;
            }
            if (!LocationUtils.hasLocationPermission(this.mActivity)) {
                v.j(f0(R.string.qr_result_location));
            } else if (LocationUtils.isLocationEnabled(this.mActivity)) {
                v.j(GeneralUtil.getFormatString(getString(R.string.qr_result_restart_retry)));
            } else {
                v.j(f0(R.string.qr_result_gps));
            }
        }
    }

    private Map q0(String str) {
        HashMap map = new HashMap();
        try {
            for (String str2 : new URL(str).getQuery().split(ContainerUtils.FIELD_DELIMITER)) {
                int iIndexOf = str2.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(0, iIndexOf);
                    String strDecode = URLDecoder.decode(str2.substring(iIndexOf + 1), "UTF-8");
                    if (strDecode != null) {
                        map.put(strSubstring, strDecode);
                    }
                }
            }
            L.d("HWQrFragment", "params parse result:" + map);
        } catch (Exception e7) {
            L.e("HWQrFragment", e7);
        }
        return map;
    }

    private void r0(HmsScan[] hmsScanArr) {
        try {
            if (hmsScanArr == null) {
                L.e("HWQrFragment", "onScanResult is null");
                return;
            }
            for (int i7 = 0; i7 < hmsScanArr.length; i7++) {
                HmsScan hmsScan = hmsScanArr[i7];
                if (hmsScan == null) {
                    L.d("HWQrFragment", "result is null index: " + i7);
                } else {
                    L.d("HWQrFragment", "result: " + hmsScan.getOriginalValue());
                }
            }
        } catch (Exception e7) {
            L.e("HWQrFragment", e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
            L.d("HWQrFragment", "removeEventBus");
        }
    }

    private void t0(int i7) {
        v.e(i7);
        finish();
    }

    private void u0() {
        BleConnectPresenter.getInstance().disconnectDevice();
        BleConnectPresenter.getInstance().startUIScan();
        j.o(this.f55287x0);
        j.q(this.f55287x0, 200L);
    }

    private void v0() {
        this.f55276m0 = null;
        this.f55277n0 = null;
        this.f55278o0 = null;
        if (this.f55272i0 == null) {
            j0();
            onStart();
        }
    }

    private void w0() {
        y2.q(x.a()).B(false);
    }

    private void y0(final boolean z6) {
        j.p(new Runnable() { // from class: y2.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f60831b.p0(z6);
            }
        });
    }

    private void z0(String str) {
        L.d("HWQrFragment", "verifyScanResult");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A0();
        Map mapQ0 = q0(str);
        this.f55276m0 = (String) mapQ0.get("name");
        this.f55277n0 = (String) mapQ0.get("mac");
        this.f55278o0 = (String) mapQ0.get("sn");
        String str2 = (String) mapQ0.get("action");
        if (!str.startsWith("http://www.carbit.com.cn")) {
            t0(R.string.qr_result_not_support);
            return;
        }
        if (Z(str2)) {
            this.f55283t0 = true;
            net.easyconn.carman.ble_net.a.n().I(true);
            this.f55279p0 = (String) mapQ0.get("bm");
            RemoteView remoteView = this.f55272i0;
            if (remoteView != null) {
                remoteView.pauseContinuouslyScan();
            }
            QrScanLine qrScanLine = this.f55271h0;
            if (qrScanLine != null) {
                qrScanLine.a();
            }
            BleConnectPresenter.getInstance().setBleMacAddress(this.f55279p0);
            g0();
            return;
        }
        if (TextUtils.isEmpty(this.f55276m0)) {
            if (mapQ0.containsKey("ssid")) {
                t0(R.string.qr_type_not_match);
                return;
            } else {
                t0(R.string.devices_not_support);
                return;
            }
        }
        L.d("HWQrFragment", "device name is:" + this.f55276m0);
        e0(true);
    }

    public String f0(int i7) {
        return x.a().getString(i7).replaceAll("\\n", "");
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public void finish() {
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "HWQrFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        a0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i7, int i8, Intent intent) {
        L.d("HWQrFragment", "onActivityResult-> " + i7 + ", resultCode: " + i8);
        if (i7 == 100001) {
            if (i8 == -1) {
                u0();
            } else {
                finish();
            }
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        MirrorLoadingDialog mirrorLoadingDialog = this.f55275l0;
        if (mirrorLoadingDialog == null || !mirrorLoadingDialog.isShowing()) {
            return false;
        }
        this.f55275l0.dismiss(2);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(net.easyconn.carman.ec.R.layout.activity_hw_qr, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        RemoteView remoteView = this.f55272i0;
        if (remoteView != null) {
            remoteView.onDestroy();
            L.d("HWQrFragment", "vScanView.onDestroy()");
        }
        k1.b.c0().D0();
        L.d("HWQrFragment", "remove timeoutRunnable when onDestroy");
        j.i().n(this.f55286w0);
        j.o(this.f55287x0);
        l2.j(getContext()).C();
        d0();
        super.onDestroy();
        s0();
    }

    @Override // n1.b
    public void onDeviceConnected(IDevice iDevice) {
        L.d("HWQrFragment", "ble onDeviceConnected");
        d0();
        finish();
        this.f55279p0 = null;
        BleConnectPresenter.getInstance().startConnect();
    }

    @Override // n1.b
    public void onDeviceDisconnected(IDevice iDevice, int i7) {
        L.d("HWQrFragment", "ble onDeviceDisconnected");
    }

    @Override // n1.b
    public void onError(IErrorEvent iErrorEvent) {
        L.d("HWQrFragment", "ble onError");
        this.f55279p0 = null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (!TextUtils.equals(str, "wifi_direct_device_change") || this.f55276m0 == null) {
            return;
        }
        L.d("HWQrFragment", "onEventMainThread:" + str);
        e0(false);
    }

    @Override // n1.b
    public void onReadDeviceInfo(IDevice iDevice) {
        L.d("HWQrFragment", "ble onReadDeviceInfo");
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i7, strArr, iArr);
        if (i7 == 1) {
            if (iArr.length > 0 && iArr[0] == 0) {
                a0();
                return;
            }
            if (!ActivityCompat.shouldShowRequestPermissionRationale(this.mActivity, "android.permission.CAMERA")) {
                e.b(this.mActivity, net.easyconn.carman.ec.R.string.camera_permission_denied);
            }
            finish();
            return;
        }
        if (i7 == 2) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                L.w("HWQrFragment", "location permission is forbidden");
            } else {
                L.d("HWQrFragment", "location permission is granted");
            }
            w0();
            v0();
        }
    }

    @Override // n1.b
    public void onScanDevice(IDevice iDevice, boolean z6) {
        L.d("HWQrFragment", "BLE onScanDevice->" + iDevice + ", autoConnect:" + z6);
        String str = this.f55279p0;
        if (str != null && str.equals(iDevice.f53955j0)) {
            k1.b.c0().Z(iDevice);
        } else {
            if (iDevice == null || this.f55280q0.containsKey(iDevice.f53955j0)) {
                return;
            }
            this.f55280q0.put(iDevice.f53955j0, iDevice);
        }
    }

    @Override // n1.b
    public void onScanError(String str) {
        L.d("HWQrFragment", "ble onScanError");
        this.f55279p0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        RemoteView remoteView = this.f55272i0;
        if (remoteView != null) {
            remoteView.onStart();
            this.f55271h0.setRect(this.f55281r0);
            L.d("HWQrFragment", "vScanView.onStart()");
        }
        super.onStart();
    }

    @Override // n1.b
    public void onStartScan() {
        L.d("HWQrFragment", "ble onStartScan");
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        RemoteView remoteView = this.f55272i0;
        if (remoteView != null) {
            remoteView.onStop();
            L.d("HWQrFragment", "vScanView.onStop()");
        }
        super.onStop();
    }

    @Override // n1.b
    public void onStopScan() {
        L.d("HWQrFragment", "ble onStopScan");
        this.f55279p0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f55269f0 = (ViewGroup) view.findViewById(net.easyconn.carman.ec.R.id.rim);
        this.f55273j0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_title);
        this.f55274k0 = (ViewGroup) view.findViewById(net.easyconn.carman.ec.R.id.rl_title);
        this.f55270g0 = (QrScanHintView) view.findViewById(net.easyconn.carman.ec.R.id.qr_scan_hint);
        this.f55271h0 = (QrScanLine) view.findViewById(net.easyconn.carman.ec.R.id.qr_scan_line);
        view.findViewById(net.easyconn.carman.ec.R.id.v_back).setOnClickListener(new a());
        if (a3.f54188b) {
            L.d("HWQrFragment", "disconnect when connected already");
            a3.e(view.getContext());
        }
    }

    public boolean x0(int i7) {
        return (i7 & 128) == 128;
    }

    public HWQrFragment(f fVar) {
        this.f55285v0 = fVar;
    }
}
