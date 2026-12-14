package net.easyconn.carman.view.home;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.C;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorLoadingDialog;
import net.easyconn.carman.common.base.mirror.h;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.u2;
import net.easyconn.carman.common.base.y2;
import net.easyconn.carman.j;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.sdk_communication.s;
import net.easyconn.carman.utils.BleConnectPresenter;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WeakReferenceHandler;
import net.easyconn.carman.view.u;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f58308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f58309b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HandlerC0307c f58311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MirrorLoadingDialog f58312e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58310c = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f58313f = new b();

    class a implements MirrorDialog.b {
        a() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
        public void a(int i7) {
            c.this.f58312e = null;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f58312e != null) {
                if (c.this.f58312e.isShowing()) {
                    c.this.f58312e.dismiss();
                }
                c.this.f58312e = null;
            }
        }
    }

    /* JADX INFO: renamed from: net.easyconn.carman.view.home.c$c, reason: collision with other inner class name */
    private static class HandlerC0307c extends WeakReferenceHandler {
        public HandlerC0307c(c cVar, Looper looper) {
            super(cVar, looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            c cVar;
            super.handleMessage(message);
            if (message.what != 2 || (cVar = (c) this.mWeakReferenceInstance.get()) == null) {
                return;
            }
            cVar.f58313f.run();
            v.e(R.string.conn_timeout);
        }
    }

    public c(Context context, u uVar) {
        this.f58308a = context;
        this.f58309b = uVar;
    }

    private void g() {
        L.d("ConnectCardPresenter", "set auto connect flag false from CoverLockLayout.disconnectEc");
        a3.f54192f = false;
        j.i().f(new Runnable() { // from class: net.easyconn.carman.view.home.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f58306b.j();
            }
        });
    }

    private boolean h(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (wifiManager != null) {
            return wifiManager.isWifiEnabled();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        if (this.f58308a == null) {
            L.w("ConnectCardPresenter", "mContext null");
            return;
        }
        if (this.f58309b == null) {
            L.w("ConnectCardPresenter", "vUI null");
            return;
        }
        boolean zF = s.D().F();
        int iV = b0.V();
        L.d("ConnectCardPresenter", "hasRefuseDevice: " + zF);
        b0 b0VarM = h0.k(this.f58308a).m();
        boolean zN = b0VarM.n();
        boolean zO = o0.z().O();
        if (zF && !zN) {
            this.f58309b.setActionText(this.f58308a.getString(R.string.again_connect));
            this.f58310c = 8;
            this.f58309b.onStatusChanged(8);
            return;
        }
        L.d("ConnectCardPresenter", "isPxcConnected:" + zN + " isProjectionConnected:" + zO + ", isTrueMirror:" + o0.z().T());
        if (zO) {
            if (b0VarM.k0()) {
                if (iV == 2 || iV == 6) {
                    this.f58310c = 10;
                    this.f58309b.setActionText(this.f58308a.getString(R.string.disconnect));
                } else {
                    this.f58310c = 7;
                    this.f58309b.setActionText(this.f58308a.getString(R.string.phone_mirror_projection));
                }
            } else if (o0.z().T()) {
                this.f58310c = 7;
            } else {
                this.f58310c = 9;
            }
            this.f58309b.onStatusChanged(this.f58310c);
            return;
        }
        if (zN) {
            if (b0VarM.k0()) {
                if (iV == 2 || iV == 6) {
                    this.f58310c = 10;
                    this.f58309b.setActionText(this.f58308a.getString(R.string.disconnect));
                } else {
                    this.f58310c = 7;
                    this.f58309b.setActionText(this.f58308a.getString(net.easyconn.carman.ec.R.string.connected));
                }
            } else if (b0VarM.g0()) {
                this.f58310c = 7;
            } else {
                this.f58310c = 6;
            }
            this.f58309b.onStatusChanged(this.f58310c);
            return;
        }
        int iU = b0.U();
        boolean zZ0 = b0.Z0(iU);
        boolean zB1 = b0.b1(iU);
        boolean zC1 = b0.c1(iU);
        boolean zW0 = b0.W0();
        int i7 = zB1 ? (zZ0 ? 1 : 0) + 1 : zZ0 ? 1 : 0;
        if (zC1) {
            i7++;
        }
        if (zW0) {
            i7++;
        }
        L.d("ConnectCardPresenter", String.format("supportConnect:%s,supportUsb:%s,supportWifi:%s,supportWifiDirect:%s,supportQRConnect:%s,supportCount:%s", Integer.valueOf(iU), Boolean.valueOf(zZ0), Boolean.valueOf(zB1), Boolean.valueOf(zC1), Boolean.valueOf(zW0), Integer.valueOf(i7)));
        if (iU == -1 || i7 > 1) {
            this.f58310c = 1;
        } else if (zW0) {
            this.f58310c = 5;
        } else if (zC1) {
            this.f58310c = 4;
        } else if (zB1) {
            this.f58310c = 3;
        } else if (zZ0) {
            this.f58310c = 2;
        }
        this.f58309b.onStatusChanged(this.f58310c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        b0 b0VarM = h0.k(this.f58308a).m();
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = b0VarM.M();
        if (ecp_c2p_client_infoM != null) {
            ClientVerify.addRefuseList(ecp_c2p_client_infoM.w());
            s.D().s(b0VarM.l());
        }
        L.d("ConnectCardPresenter", "close pxc connections");
        b0VarM.x();
    }

    private void n() {
        MirrorLoadingDialog mirrorLoadingDialog = this.f58312e;
        if (mirrorLoadingDialog == null || !mirrorLoadingDialog.isShowing()) {
            MirrorLoadingDialog mirrorLoadingDialog2 = (MirrorLoadingDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorLoadingDialog.class);
            this.f58312e = mirrorLoadingDialog2;
            if (mirrorLoadingDialog2 != null) {
                mirrorLoadingDialog2.setCanceledOnTouchOutside(false);
                this.f58312e.setCancelable(true);
                this.f58312e.setOnDismissListener(new a());
                this.f58312e.show();
            }
        }
    }

    public void f(String str) {
        L.d("ConnectCardPresenter", "checkedConnectState() from: " + str);
        j.p(new Runnable() { // from class: net.easyconn.carman.view.home.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f58307b.i();
            }
        });
    }

    public void k() {
        L.d("ConnectCardPresenter", "onClick() mStatus: " + this.f58310c);
        s.D().v();
        s.D().u();
        ClientVerify.clearRefuseList();
        Context context = this.f58308a;
        if (context != null) {
            int i7 = this.f58310c;
            if (i7 == 7) {
                if (context instanceof FragmentActivity) {
                    q2.h0.F().B0((FragmentActivity) this.f58308a);
                    return;
                }
                L.w("ConnectCardPresenter", "failed requestMirrorProjection() mContext: " + this.f58308a);
                return;
            }
            if (i7 != 8) {
                if (i7 != 10) {
                    h.f().a(new net.easyconn.carman.mirror.d());
                    return;
                } else {
                    g();
                    f("disconnect ec");
                    return;
                }
            }
            if (BleConnectPresenter.getInstance().isSupport()) {
                if (!BluetoothUtil.isBlueToothOpen()) {
                    Activity activityO = net.easyconn.carman.b.n().o();
                    if (activityO instanceof BaseActivity) {
                        activityO.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), BleConnectPresenter.REQUSET_BLUETOOTH);
                        return;
                    }
                    return;
                }
                BleConnectPresenter.getInstance().disconnectDevice();
                BleConnectPresenter.getInstance().startUIScan();
            }
            if (b0.V() == 2) {
                if (this.f58311d == null) {
                    this.f58311d = new HandlerC0307c(this, Looper.getMainLooper());
                }
                if (this.f58311d.hasMessages(2)) {
                    return;
                }
                f("AGAIN_CONNECT");
                this.f58311d.sendEmptyMessageDelayed(2, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
                n();
                L.d("ConnectCardPresenter", "last connect type is wifi ap");
                return;
            }
            if (!h(this.f58308a)) {
                v.e(R.string.cannot_open_wifi);
                return;
            }
            L.d("ConnectCardPresenter", "set auto connect flag true from ConnectCardPresenter.onClick");
            a3.f54192f = true;
            ClientVerify.clearRefuseList();
            f("AGAIN_CONNECT");
            u2.x(this.f58308a).z(this.f58308a);
            y2.q(this.f58308a).B(false);
        }
    }

    public void l(String str) {
        HandlerC0307c handlerC0307c = this.f58311d;
        if (handlerC0307c != null) {
            handlerC0307c.removeCallbacksAndMessages(null);
        }
        this.f58313f.run();
        f(str);
    }

    public void m(String str) {
        HandlerC0307c handlerC0307c = this.f58311d;
        if (handlerC0307c != null) {
            handlerC0307c.removeCallbacksAndMessages(null);
        }
        this.f58313f.run();
        f(str);
    }
}
