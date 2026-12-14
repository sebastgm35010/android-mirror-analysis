package net.easyconn.carman.fragment;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.TimeUnit;
import l2.e;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.dialog.StandardDialog;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.fragment.HUDMainFragment;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.view.HudDeviceConnectedView;
import net.easyconn.carman.view.HudDeviceScanView;
import net.easyconn.carman.view.HudScanHintView;
import rx.Observable;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.functions.Action1;
import rx.functions.Func1;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: classes7.dex */
public class HUDMainFragment extends BleFragment implements n1.b {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f55255i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private HudDeviceScanView f55256j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private HudScanHintView f55257k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f55258l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private HudDeviceConnectedView f55259m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private ConstraintLayout f55260n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private String f55261o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Subscription f55262p0;

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (((BaseFragment) HUDMainFragment.this).mActivity != null) {
                ((BaseFragment) HUDMainFragment.this).mActivity.onBackPressed();
            }
        }
    }

    class b extends f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            HUDMainFragment.this.a0();
        }
    }

    class c implements HudDeviceScanView.b {
        c() {
        }

        @Override // net.easyconn.carman.view.HudDeviceScanView.b
        public void a() {
            HUDMainFragment.this.f55257k0.hide();
            HUDMainFragment.this.f55256j0.setVisibility(0);
        }

        @Override // net.easyconn.carman.view.HudDeviceScanView.b
        public void b(IDevice iDevice) {
            k1.b.c0().Z(iDevice);
        }
    }

    class d extends StandardDialog.d {
        d() {
        }

        @Override // net.easyconn.carman.common.dialog.StandardDialog.d
        public void d() {
            k1.b.c0().b0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0() {
        StandardDialog standardDialog = (StandardDialog) net.easyconn.carman.common.dialog.c.a(StandardDialog.class);
        if (standardDialog != null) {
            standardDialog.setTitle(R.string.disconnect_ble_device);
            standardDialog.setContent(R.string.phone_and_huddevice_disconnect);
            standardDialog.setActionListener(new d());
            standardDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long m0(Throwable th) {
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(Long l6) {
        int iLongValue = (int) ((l6.longValue() + 1) % 4);
        if (iLongValue == 0) {
            this.f55258l0.setText(this.f55261o0);
            return;
        }
        if (iLongValue == 1) {
            this.f55258l0.setText(String.format("%s%s", this.f55261o0, FileUtils.FILE_EXTENSION_SEPARATOR));
        } else if (iLongValue == 2) {
            this.f55258l0.setText(String.format("%s%s", this.f55261o0, ".."));
        } else {
            if (iLongValue != 3) {
                return;
            }
            this.f55258l0.setText(String.format("%s%s", this.f55261o0, "..."));
        }
    }

    private void o0() {
        if (this.f55262p0 == null) {
            this.f55262p0 = Observable.interval(0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).onErrorReturn(new Func1() { // from class: y2.c
                @Override // rx.functions.Func1
                public final Object call(Object obj) {
                    return HUDMainFragment.m0((Throwable) obj);
                }
            }).subscribe(new Action1() { // from class: y2.d
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    this.f60830b.n0((Long) obj);
                }
            });
        }
    }

    private void p0() {
        Subscription subscription = this.f55262p0;
        if (subscription != null) {
            if (!subscription.isUnsubscribed()) {
                this.f55262p0.unsubscribe();
            }
            this.f55262p0 = null;
        }
    }

    @Override // net.easyconn.carman.fragment.BleFragment
    protected void X() {
        k1.b.c0().D0();
        onStopScan();
        this.f55259m0.hide();
        this.f55256j0.m();
        this.f55256j0.k();
        this.f55256j0.setVisibility(8);
        this.f55257k0.show();
        p0();
        this.f55258l0.setText(R.string.search_hud);
        this.f55258l0.setEnabled(true);
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "HUDMainFragment";
    }

    @Override // net.easyconn.carman.fragment.BleFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        IDevice iDeviceE0 = k1.b.c0().e0();
        if (iDeviceE0 == null) {
            this.f55257k0.show();
            a0();
            return;
        }
        this.f55257k0.hide();
        this.f55256j0.setVisibility(8);
        this.f55259m0.show();
        this.f55259m0.setDevice(iDeviceE0);
        this.f55259m0.setVersion(iDeviceE0);
        this.f55255i0.setText(R.string.my_hud);
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(net.easyconn.carman.ec.R.layout.fragment_hud_main, viewGroup, false);
    }

    @Override // n1.b
    public void onDeviceConnected(IDevice iDevice) {
        k1.b.c0().D0();
        onStopScan();
        this.f55256j0.m();
        this.f55256j0.k();
        this.f55256j0.setVisibility(8);
        this.f55257k0.hide();
        p0();
        this.f55258l0.setText(R.string.search_hud);
        this.f55258l0.setEnabled(true);
        this.f55259m0.setDevice(iDevice);
        this.f55259m0.show();
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.sendBroadcast(new Intent("easyconn_version_update_last_change"));
        }
    }

    @Override // n1.b
    public void onDeviceDisconnected(IDevice iDevice, int i7) {
        L.d(getSelfTag(), "onDeviceDisconnected() code: " + i7);
        this.f55259m0.hide();
        this.f55256j0.m();
        if (this.f55256j0.l()) {
            this.f55257k0.show();
        }
        a0();
        String strO = O(i7);
        if (strO.length() > 0) {
            e.c(x.a(), strO);
        }
        this.f55255i0.setText(R.string.nearby_hud);
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.sendBroadcast(new Intent("easyconn_version_update_last_change"));
        }
    }

    @Override // n1.b
    public void onError(IErrorEvent iErrorEvent) {
        if (iErrorEvent.f53962b == v1.a.ERROR_CONNECTING.code) {
            e.b(x.a(), R.string.ble_connecting);
        } else {
            e.b(x.a(), R.string.conn_failure_please_retry);
        }
        this.f55256j0.m();
    }

    @Override // n1.b
    public void onReadDeviceInfo(IDevice iDevice) {
        this.f55259m0.setVersion(iDevice);
    }

    @Override // n1.b
    public void onScanDevice(IDevice iDevice, boolean z6) {
        this.f55256j0.n(iDevice, z6);
        super.Y();
    }

    @Override // n1.b
    public void onScanError(String str) {
        e.c(x.a(), str);
    }

    @Override // n1.b
    public void onStartScan() {
        L.d(getSelfTag(), "onStartScan()");
        this.f55261o0 = getResources().getString(R.string.searching_hud);
        this.f55258l0.setEnabled(false);
        p0();
        o0();
    }

    @Override // n1.b
    public void onStopScan() {
        L.d(getSelfTag(), "onStopScan()");
        p0();
        this.f55258l0.setText(R.string.again_search);
        this.f55258l0.setEnabled(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f55260n0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.cl_root);
        this.f55255i0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_title);
        this.f55256j0 = (HudDeviceScanView) view.findViewById(net.easyconn.carman.ec.R.id.device_scan);
        this.f55257k0 = (HudScanHintView) view.findViewById(net.easyconn.carman.ec.R.id.scan_hint);
        this.f55258l0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_start_scan);
        this.f55259m0 = (HudDeviceConnectedView) view.findViewById(net.easyconn.carman.ec.R.id.device_connected);
        view.findViewById(net.easyconn.carman.ec.R.id.iv_back).setOnClickListener(new a());
        this.f55258l0.setOnClickListener(new b());
        this.f55256j0.setActionListener(new c());
        this.f55259m0.setActionListener(new HudDeviceConnectedView.b() { // from class: y2.b
            @Override // net.easyconn.carman.view.HudDeviceConnectedView.b
            public final void a() {
                this.f60829a.l0();
            }
        });
    }
}
