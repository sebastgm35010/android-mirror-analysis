package y3;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import net.easyconn.carman.common.httpapi.api.ProductHttp;
import net.easyconn.carman.common.httpapi.request.BaseRequest;
import net.easyconn.carman.common.httpapi.request.OverseaCustomMadeRequest;
import net.easyconn.carman.common.httpapi.request.VipRequest;
import net.easyconn.carman.common.httpapi.response.ProductResponse;
import net.easyconn.carman.common.httpapi.response.VipBean;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.j;
import net.easyconn.carman.mirror.PalaceGridItemSpotify;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    class a implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0381b f60838a;

        a(InterfaceC0381b interfaceC0381b) {
            this.f60838a = interfaceC0381b;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(ProductResponse productResponse, String str) {
            SharedPreferences.Editor editorEdit = b.e(x.a()).edit();
            final List<VipBean> vip_list = productResponse.getVip_list();
            if (vip_list == null || vip_list.isEmpty()) {
                b.c();
            } else {
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                for (VipBean vipBean : vip_list) {
                    String strD = b.d(vipBean.getExpired_date());
                    if (TextUtils.equals(vipBean.getProduct(), "mapbox")) {
                        editorEdit.putBoolean("mapbox_valid", vipBean.isValid());
                        editorEdit.putString("mapbox_date", strD);
                        z6 = true;
                    } else if (TextUtils.equals(vipBean.getProduct(), PalaceGridItemSpotify.KEY_SPOTIFY)) {
                        editorEdit.putBoolean("spotify_valid", vipBean.isValid());
                        editorEdit.putString("spotify_date", strD);
                        z7 = true;
                    } else if (TextUtils.equals(vipBean.getProduct(), "twinspace")) {
                        editorEdit.putBoolean("twin_space_valid", vipBean.isValid());
                        editorEdit.putString("twin_space_date", strD);
                        z8 = true;
                    }
                }
                if (!z6) {
                    editorEdit.remove("mapbox_valid");
                    editorEdit.remove("mapbox_date");
                }
                if (!z7) {
                    editorEdit.remove("spotify_valid");
                    editorEdit.remove("spotify_date");
                }
                if (!z8) {
                    editorEdit.remove("twin_space_valid");
                    editorEdit.remove("twin_space_date");
                }
            }
            editorEdit.apply();
            L.cd("VipStatus", "queryVipInfo: " + vip_list);
            EventBus.getDefault().post("event_vip_status");
            final InterfaceC0381b interfaceC0381b = this.f60838a;
            if (interfaceC0381b != null) {
                j.p(new Runnable() { // from class: y3.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC0381b.b(vip_list);
                    }
                });
            }
            b.l();
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            L.e("VipStatus", "get vip status error");
            InterfaceC0381b interfaceC0381b = this.f60838a;
            if (interfaceC0381b != null) {
                interfaceC0381b.a();
            }
        }
    }

    /* JADX INFO: renamed from: y3.b$b, reason: collision with other inner class name */
    public interface InterfaceC0381b {
        void a();

        void b(List list);
    }

    public static void c() {
        SharedPreferences.Editor editorEdit = e(x.a()).edit();
        editorEdit.remove("mapbox_valid");
        editorEdit.remove("mapbox_date");
        editorEdit.remove("spotify_valid");
        editorEdit.remove("spotify_date");
        editorEdit.remove("twin_space_valid");
        editorEdit.remove("twin_space_date");
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Date date = new SimpleDateFormat(EasyDriveProp.DATEFORMATE, Locale.getDefault()).parse(str);
            if (date != null) {
                return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date);
            }
        } catch (Exception e7) {
            L.e("VipStatus", e7);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SharedPreferences e(Context context) {
        return context.getSharedPreferences("vip_status", 0);
    }

    public static boolean f() {
        boolean z6 = e(x.a()).getBoolean("mapbox_valid", false);
        if (!b0.f0() && h()) {
            return true;
        }
        return z6;
    }

    public static boolean g() {
        if (b0.f0() || f()) {
            return true;
        }
        return e(x.a()).getBoolean("spotify_valid", false);
    }

    public static boolean h() {
        if (b0.f0()) {
            return true;
        }
        return e(x.a()).getBoolean("twin_space_valid", false);
    }

    public static boolean i() {
        return true;
    }

    public static void j() {
        k(null);
    }

    public static void k(InterfaceC0381b interfaceC0381b) {
        if (Accounts.isLogin(x.a())) {
            VipRequest vipRequest = new VipRequest();
            VipRequest.DataParmas dataParmas = new VipRequest.DataParmas();
            dataParmas.category = b0.f0() ? OverseaCustomMadeRequest.CATEGORY_QZ : OverseaCustomMadeRequest.CATEGORY_HZ;
            vipRequest.setAction_name("get_user_subscription_info");
            vipRequest.setData(dataParmas);
            ProductHttp productHttp = new ProductHttp();
            productHttp.setBody((BaseRequest) vipRequest);
            productHttp.setOnJsonHttpResponseListener(new a(interfaceC0381b));
            productHttp.post();
        }
    }

    public static void l() {
        Application applicationA = x.a();
        k4.a aVar = new k4.a(applicationA);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isLogin", Accounts.isLogin(applicationA));
            jSONObject.put(SDKConfigParams.KEY_IS_VALID, h());
            aVar.a(jSONObject.toString());
            h0.k(applicationA).p().e(aVar);
        } catch (Exception e7) {
            L.e("VipStatus", e7);
        }
    }
}
