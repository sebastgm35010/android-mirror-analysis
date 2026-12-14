package z2;

import android.text.TextUtils;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.dialog.VipBindAccountDialog;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.AuthorizationDeviceHttp;
import net.easyconn.carman.common.httpapi.model.AuthorizationDeviceEntity;
import net.easyconn.carman.common.httpapi.request.AuthorizationDeviceRequest;
import net.easyconn.carman.common.httpapi.response.AuthorizationDeviceResponse;
import net.easyconn.carman.common.httpapi.response.BaseResponse;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f60846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile b f60847c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VipBindAccountDialog f60848a;

    class a implements HttpApiBase.JsonHttpResponseListener {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(List list) {
            b.this.k(list);
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(AuthorizationDeviceResponse authorizationDeviceResponse, String str) {
            if (authorizationDeviceResponse != null) {
                final List<AuthorizationDeviceResponse.RightInfo> rightInfo = authorizationDeviceResponse.getRightInfo();
                if (rightInfo == null || rightInfo.size() <= 0) {
                    L.d("AuthorizationDevicePresenter", "rightInfo list is empty");
                } else {
                    net.easyconn.carman.j.p(new Runnable() { // from class: z2.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f60844b.b(rightInfo);
                        }
                    });
                }
            }
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            L.w("AuthorizationDevicePresenter", "checkAuthorizationDevice failed");
        }
    }

    /* JADX INFO: renamed from: z2.b$b, reason: collision with other inner class name */
    class C0382b implements VipBindAccountDialog.a {
        C0382b() {
        }

        @Override // net.easyconn.carman.common.dialog.VipBindAccountDialog.a
        public void a() {
            b.this.e();
        }
    }

    class c implements HttpApiBase.JsonHttpResponseListener {
        c() {
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(BaseResponse baseResponse, String str) {
            t.n();
            t.B(R.string.bind_vip_succ);
            y3.b.j();
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            t.n();
            t.B(R.string.bind_vip_fail);
        }
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        t.x();
        AuthorizationDeviceHttp authorizationDeviceHttp = new AuthorizationDeviceHttp();
        AuthorizationDeviceRequest authorizationDeviceRequest = new AuthorizationDeviceRequest();
        authorizationDeviceRequest.setAction_name("binding_device_right");
        AuthorizationDeviceEntity authorizationDeviceEntity = new AuthorizationDeviceEntity();
        authorizationDeviceEntity.setDevice_id(t.o());
        authorizationDeviceRequest.setData(authorizationDeviceEntity);
        authorizationDeviceHttp.setBody(authorizationDeviceRequest);
        authorizationDeviceHttp.setOnJsonHttpResponseListener(new c());
        authorizationDeviceHttp.post();
    }

    public static b f() {
        if (f60847c == null) {
            synchronized (b.class) {
                try {
                    if (f60847c == null) {
                        f60847c = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f60847c;
    }

    public static String g() {
        return SpUtil.getString(x.a(), "sp_hud_mac_address", null);
    }

    public static String h() {
        return SpUtil.getString(x.a(), "sp_hud_uuid", null);
    }

    public static boolean i() {
        String strH = h();
        String strG = g();
        L.d("AuthorizationDevicePresenter", "uuid:" + strH + ", macAddress:" + strG);
        return (TextUtils.isEmpty(strH) || TextUtils.isEmpty(strG)) ? false : true;
    }

    public static boolean j() {
        return SpUtil.getInt(x.a(), "sp_authorization_device_type", 1) == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(List list) {
        if (f60846b) {
            return;
        }
        VipBindAccountDialog vipBindAccountDialog = this.f60848a;
        if (vipBindAccountDialog != null) {
            vipBindAccountDialog.dismiss();
        }
        VipBindAccountDialog vipBindAccountDialog2 = (VipBindAccountDialog) net.easyconn.carman.common.base.mirror.d.a(VipBindAccountDialog.class);
        this.f60848a = vipBindAccountDialog2;
        if (vipBindAccountDialog2 != null) {
            vipBindAccountDialog2.setAuthorizationDeviceResponse(list);
            this.f60848a.setBindListener(new C0382b());
            this.f60848a.show();
            f60846b = true;
        }
    }

    public void c() {
        if (b0.f0()) {
            AuthorizationDeviceHttp authorizationDeviceHttp = new AuthorizationDeviceHttp();
            AuthorizationDeviceRequest authorizationDeviceRequest = new AuthorizationDeviceRequest();
            authorizationDeviceRequest.setAction_name("check_device_id");
            AuthorizationDeviceEntity authorizationDeviceEntity = new AuthorizationDeviceEntity();
            if (j()) {
                authorizationDeviceEntity.setBluetooth_uuid(h());
                authorizationDeviceEntity.setBluetooth_mac(g());
            } else {
                authorizationDeviceEntity.setHardware_id(net.easyconn.carman.sdk_communication.h.p());
            }
            authorizationDeviceEntity.setDevice_id(t.o());
            authorizationDeviceRequest.setData(authorizationDeviceEntity);
            authorizationDeviceHttp.setBody(authorizationDeviceRequest);
            authorizationDeviceHttp.setOnJsonHttpResponseListener(new a());
            authorizationDeviceHttp.post();
        }
    }

    public void d() {
        f60846b = false;
        VipBindAccountDialog vipBindAccountDialog = this.f60848a;
        if (vipBindAccountDialog != null) {
            vipBindAccountDialog.dismiss();
        }
    }
}
