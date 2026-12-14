package net.easyconn.carman.fragment;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import androidx.core.content.PermissionChecker;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.dialog.StandardDialog;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BleFragment extends BaseFragment {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String[] f55246h0 = {"android.permission.ACCESS_FINE_LOCATION"};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final BroadcastReceiver f55247f0 = new c();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private n1.a f55248g0 = new d();

    class a extends StandardDialog.d {
        a() {
        }

        @Override // net.easyconn.carman.common.dialog.StandardDialog.d
        public void d() {
            if (((BaseFragment) BleFragment.this).mActivity != null) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts(WiseOpenHianalyticsData.UNION_PACKAGE, ((BaseFragment) BleFragment.this).mActivity.getPackageName(), null));
                BleFragment.this.startActivity(intent);
            }
        }
    }

    class b extends StandardDialog.d {
        b() {
        }

        @Override // net.easyconn.carman.common.dialog.StandardDialog.d
        public void d() {
            BleFragment.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        }
    }

    class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BleFragment.this.a0();
        }
    }

    class d implements n1.a {
        d() {
        }

        @Override // n1.a
        public void a(boolean z6) {
            if (z6) {
                BleFragment.this.a0();
            } else {
                BleFragment.this.X();
            }
        }
    }

    private static boolean P() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        return defaultAdapter != null && defaultAdapter.isEnabled();
    }

    private static boolean Q(Context context) {
        if (!U()) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
            if (locationManager != null) {
                return locationManager.isLocationEnabled();
            }
            return true;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode") != 0;
        } catch (Settings.SettingNotFoundException unused) {
        }
    }

    private static boolean R(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        return (activity == null || S(activity) || !SpUtil.getBoolean(activity, SPConstant.PREFS_PERMISSION_REQUESTED, false) || fragment.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION")) ? false : true;
    }

    private static boolean S(Context context) {
        return !U() || PermissionChecker.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    private static boolean T(Context context) {
        return SpUtil.getBoolean(context, SPConstant.PREFS_LOCATION_NOT_REQUIRED, U());
    }

    private static boolean U() {
        return true;
    }

    private static void V(Context context) {
        SpUtil.put(context, SPConstant.PREFS_LOCATION_NOT_REQUIRED, Boolean.FALSE);
    }

    private static void W(Context context) {
        SpUtil.put(context, SPConstant.PREFS_PERMISSION_REQUESTED, Boolean.TRUE);
    }

    private void Z() {
        if (this.mActivity == null || !U()) {
            return;
        }
        this.mActivity.registerReceiver(this.f55247f0, new IntentFilter("android.location.MODE_CHANGED"));
    }

    private void b0() {
        StandardDialog standardDialog = (StandardDialog) net.easyconn.carman.common.dialog.c.a(StandardDialog.class);
        if (standardDialog != null) {
            standardDialog.setTitle(R.string.notice);
            standardDialog.setContent(R.string.ble_need_location_permission_hint);
            standardDialog.setActionListener(new b());
            standardDialog.show();
        }
    }

    private void c0() {
        StandardDialog standardDialog = (StandardDialog) net.easyconn.carman.common.dialog.c.a(StandardDialog.class);
        if (standardDialog != null) {
            standardDialog.setTitle(R.string.notice);
            standardDialog.setContent(R.string.ble_need_location_permission_hint);
            standardDialog.setActionListener(new a());
            standardDialog.show();
        }
    }

    private void d0() {
        if (this.mActivity == null || !U()) {
            return;
        }
        this.mActivity.unregisterReceiver(this.f55247f0);
    }

    String O(int i7) {
        if (i7 == -1) {
            return getString(R.string.conn_failure_please_retry);
        }
        if (i7 == 0) {
            return "";
        }
        if (i7 == 1) {
            return getString(R.string.conn_disconnect);
        }
        if (i7 == 2) {
            return getString(R.string.conn_disconnect);
        }
        if (i7 == 3) {
            return getString(R.string.conn_disconnect);
        }
        if (i7 != 4) {
            return i7 != 10 ? getString(R.string.conn_disconnect) : getString(R.string.conn_timeout);
        }
        return getString(R.string.device_not_support);
    }

    protected abstract void X();

    protected void Y() {
        Activity activity = this.mActivity;
        if (activity == null || !T(activity) || Q(this.mActivity)) {
            return;
        }
        V(this.mActivity);
    }

    protected void a0() {
        Activity activity = this.mActivity;
        if (activity != null) {
            if (S(activity)) {
                if (!P()) {
                    startActivity(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
                    return;
                }
                k1.b.c0().z0();
                if (!T(this.mActivity) || Q(this.mActivity)) {
                    return;
                }
                b0();
                return;
            }
            if (R(this)) {
                c0();
            } else if (!shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION")) {
                c0();
            } else {
                W(this.mActivity);
                requestPermissions(f55246h0, AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Z();
        k1.b.c0().w0(this.f55248g0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        d0();
        k1.b.c0().w0(null);
        k1.b.c0().D0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i7, strArr, iArr);
        if (i7 == 1022) {
            if (S(this.mActivity)) {
                a0();
            } else {
                c0();
            }
        }
    }
}
