package net.easyconn.carman;

import android.app.Activity;
import android.content.Context;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorLoadingDialog;
import net.easyconn.carman.fragment.HWQrFragment;
import net.easyconn.carman.utils.BleConnectPresenter;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f58415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MirrorLoadingDialog f58416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MirrorLoadingDialog f58417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private net.easyconn.carman.common.base.g2 f58418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f58419e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final net.easyconn.carman.common.base.g2 f58420f = new b();

    class a implements Runnable {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i7) {
            L.d("WifiDirectPresenter", "onDismiss() dismissType:" + i7);
            if (i7 == 2) {
                net.easyconn.carman.common.base.u2.x(w2.this.f58415a).D();
                net.easyconn.carman.common.base.u2.x(w2.this.f58415a).F();
                net.easyconn.carman.common.base.a3.b(w2.this.f58415a, null);
                net.easyconn.carman.common.base.u2.x(w2.this.f58415a).m(true);
                net.easyconn.carman.common.base.u2.x(w2.this.f58415a).H(true);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w2.this.f58416b != null && w2.this.f58416b.isShowing()) {
                L.d("WifiDirectPresenter", "connect dialog is showing");
                return;
            }
            w2 w2Var = w2.this;
            w2Var.f58416b = (MirrorLoadingDialog) net.easyconn.carman.common.base.mirror.d.c(w2Var.f58415a, MirrorLoadingDialog.class);
            if (w2.this.f58416b != null) {
                w2.this.f58416b.setCanceledOnTouchOutside(false);
                w2.this.f58416b.setOnDismissListener(new MirrorDialog.b() { // from class: net.easyconn.carman.v2
                    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
                    public final void a(int i7) {
                        this.f57809a.b(i7);
                    }
                });
                w2.this.f58416b.show();
            }
        }
    }

    class b extends u2 {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(String str) {
            if (w2.this.f58416b != null) {
                net.easyconn.carman.common.base.mirror.v.j(String.format("%s %s", w2.this.i(net.easyconn.carman.common.R.string.wifi_direct_cannot_connect), str));
                w2.this.f58416b.dismiss();
                w2.this.f58416b = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o() {
            if (w2.this.f58416b != null) {
                w2.this.f58416b.dismiss();
                w2.this.f58416b = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p() {
            if (w2.this.f58417c != null) {
                w2.this.f58417c.dismiss();
                w2.this.f58417c = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q() {
            boolean zN = net.easyconn.carman.sdk_communication.h0.k(w2.this.f58415a).m().n();
            L.d("WifiDirectPresenter", "mMirrorTimeoutRunnableRun isConnecting = " + zN);
            if (zN) {
                return;
            }
            if (w2.this.f58417c == null || !w2.this.f58417c.isShowing()) {
                L.d("WifiDirectPresenter", "mirroring dialog is already dismiss");
            } else {
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.wait_mirroring_failed);
            }
        }

        @Override // net.easyconn.carman.u2, net.easyconn.carman.common.base.g2
        public void a() {
            j.p(new Runnable() { // from class: net.easyconn.carman.z2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58454b.p();
                }
            });
        }

        @Override // net.easyconn.carman.u2, net.easyconn.carman.common.base.g2
        public void b() {
            f();
        }

        @Override // net.easyconn.carman.u2, net.easyconn.carman.common.base.g2
        public void c(String str) {
            if (ClientVerify.isInRefuseWlanList(str)) {
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.wait_mirroring_failed);
                return;
            }
            if (w2.this.f58415a == null || net.easyconn.carman.sdk_communication.h0.k(w2.this.f58415a).m().n()) {
                return;
            }
            Activity activityO = net.easyconn.carman.b.n().o();
            if ((activityO instanceof BaseActivity) && (((BaseActivity) activityO).g0() instanceof HWQrFragment)) {
                L.d("WifiDirectPresenter", "top fragment is HWQrFragment");
                return;
            }
            if (BleConnectPresenter.getInstance().isScanDialogShowing()) {
                L.d("WifiDirectPresenter", "ble dialog is showing");
                return;
            }
            if (w2.this.f58417c != null && w2.this.f58417c.isShowing()) {
                L.i("WifiDirectPresenter", "mirroring dialog is showing");
                return;
            }
            if (w2.this.f58417c == null) {
                w2.this.f58417c = (MirrorLoadingDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorLoadingDialog.class);
            }
            if (w2.this.f58417c != null) {
                L.d("WifiDirectPresenter", "showMirrorLoadingDialog");
                w2.this.f58417c.setCancelable(false);
                w2.this.f58417c.setCanceledOnTouchOutside(false);
                w2.this.f58417c.setContent(w2.this.i(net.easyconn.carman.common.R.string.wait_for_mirroring));
                w2.this.f58417c.show();
            }
            BleConnectPresenter.getInstance().reset();
        }

        @Override // net.easyconn.carman.u2, net.easyconn.carman.common.base.g2
        public void d() {
            EventBus.getDefault().post("wifi_direct_device_change");
        }

        @Override // net.easyconn.carman.u2, net.easyconn.carman.common.base.g2
        public void e(int i7) {
            if ((i7 == 6 || i7 == 2) && w2.this.f58416b != null) {
                net.easyconn.carman.common.base.mirror.v.j(String.format("%s %s", w2.this.i(net.easyconn.carman.common.R.string.wifi_direct_cannot_connect), net.easyconn.carman.common.base.a3.f54190d));
                w2.this.f58416b.dismiss();
                w2.this.f58416b = null;
            }
        }

        @Override // net.easyconn.carman.u2, net.easyconn.carman.common.base.g2
        public void f() {
            j.q(new Runnable() { // from class: net.easyconn.carman.a3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53797b.o();
                }
            }, 200L);
        }

        @Override // net.easyconn.carman.u2, net.easyconn.carman.common.base.g2
        public void g() {
            j.p(new Runnable() { // from class: net.easyconn.carman.y2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58445b.q();
                }
            });
        }

        @Override // net.easyconn.carman.u2, net.easyconn.carman.common.base.g2
        public void h(final String str) {
            j.q(new Runnable() { // from class: net.easyconn.carman.x2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58440b.n(str);
                }
            }, 200L);
        }

        @Override // net.easyconn.carman.common.base.g2
        public void i(boolean z6) {
            if (z6) {
                q2.h0.F().N0();
                L.d("WifiDirectPresenter", "start pxc when wifiDirect connect");
            }
            if (w2.this.f58418d != null) {
                w2.this.f58418d.i(z6);
            }
        }

        @Override // net.easyconn.carman.u2, net.easyconn.carman.common.base.g2
        public void showConnectingDialog() {
            j.o(w2.this.f58419e);
            j.q(w2.this.f58419e, 200L);
        }
    }

    public w2(Context context) {
        this.f58415a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String i(int i7) {
        return this.f58415a.getString(i7);
    }

    public void j() {
        net.easyconn.carman.common.base.u2.x(this.f58415a).G(this.f58420f);
    }

    public void k() {
        net.easyconn.carman.common.base.u2.x(this.f58415a).G(null);
    }

    public void l(net.easyconn.carman.common.base.g2 g2Var) {
        this.f58418d = g2Var;
    }
}
