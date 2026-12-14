package q2;

import android.app.Activity;
import net.easyconn.carman.common.base.u2;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ECP_C2P_CLIENT_INFO f59868b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    net.easyconn.carman.sdk_communication.h f59869f0;

    public void a() {
        try {
            net.easyconn.carman.sdk_communication.h hVar = this.f59869f0;
            if (hVar == null || !hVar.isShowing()) {
                return;
            }
            this.f59869f0.dismiss();
        } catch (Exception e7) {
            L.e("ConnectDialogRunnable", e7);
        }
    }

    void b(ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
        this.f59868b = ecp_c2p_client_info;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iH = this.f59868b.H();
        String strW = this.f59868b.w();
        int iCheckHUID = ClientVerify.checkHUID(net.easyconn.carman.common.base.x.a(), strW, this.f59868b.I(), this.f59868b.x());
        if (iCheckHUID == 1) {
            L.i("ConnectDialogRunnable", "already authorized");
            return;
        }
        if (iCheckHUID == -1) {
            L.i("ConnectDialogRunnable", "refuse");
            return;
        }
        L.i("ConnectDialogRunnable", "show connect confirm dialog");
        u2.x(net.easyconn.carman.common.base.x.a()).u();
        net.easyconn.carman.sdk_communication.h hVar = this.f59869f0;
        if (hVar != null && hVar.isShowing()) {
            L.e("ConnectDialogRunnable", "return because wifiConnectConfirmDialog: " + this.f59869f0 + " isShowing");
            return;
        }
        Activity activityI = l2.g.i() != null ? l2.g.i() : net.easyconn.carman.b.n().o();
        if (activityI == null) {
            L.e("ConnectDialogRunnable", "return because topActivity null");
            return;
        }
        net.easyconn.carman.sdk_communication.h hVar2 = this.f59869f0;
        if (hVar2 == null) {
            net.easyconn.carman.sdk_communication.h hVar3 = new net.easyconn.carman.sdk_communication.h(activityI);
            this.f59869f0 = hVar3;
            hVar3.setOwnerActivity(activityI);
        } else if (hVar2.getOwnerActivity() != activityI) {
            if (this.f59869f0.isShowing()) {
                this.f59869f0.dismiss();
            }
            net.easyconn.carman.sdk_communication.h hVar4 = new net.easyconn.carman.sdk_communication.h(activityI);
            this.f59869f0 = hVar4;
            hVar4.setOwnerActivity(activityI);
        }
        this.f59869f0.s(iH);
        if (this.f59869f0.isShowing()) {
            return;
        }
        this.f59869f0.u(this.f59868b.x());
        this.f59869f0.t(strW);
        this.f59869f0.v(this.f59868b.m());
        this.f59869f0.show();
        L.w("ConnectDialogRunnable", "wifiConnectConfirmDialog: " + this.f59869f0 + " show()");
    }
}
