package z2;

import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.MapValidHttp;
import net.easyconn.carman.common.httpapi.request.MapValidRequest;
import net.easyconn.carman.common.httpapi.response.MapValidResponse;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.SpUtil;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public abstract class m {

    class a implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f60875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f60876b;

        a(boolean z6, Runnable runnable) {
            this.f60875a = z6;
            this.f60876b = runnable;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(MapValidResponse mapValidResponse, String str) {
            if (this.f60875a) {
                t.n();
            }
            if (mapValidResponse.getIs_valid() == 1) {
                net.easyconn.carman.j.p(this.f60876b);
            } else if (this.f60875a) {
                t.B(R.string.pay_dialog_content_1);
            }
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            if (this.f60875a) {
                t.n();
                t.B(R.string.load_failure_please_check_network);
            }
        }
    }

    public static void a(boolean z6, Runnable runnable) {
        if (z6) {
            t.x();
        }
        MapValidHttp mapValidHttp = new MapValidHttp();
        MapValidRequest mapValidRequest = new MapValidRequest();
        mapValidRequest.setAction_name("demo");
        mapValidRequest.setDemo_id(1);
        mapValidRequest.setData(new MapValidRequest.Data(2));
        mapValidHttp.setBody(mapValidRequest);
        mapValidHttp.setOnJsonHttpResponseListener(new a(z6, runnable));
        mapValidHttp.post();
    }

    public static boolean c() {
        int i7 = SpUtil.getInt(x.a(), "sp_mapbox_mode", 0);
        L.d("MapboxPresenter", "isMapboxOpen, mode: " + i7);
        return i7 == 1;
    }

    public static boolean d() {
        return true;
    }

    public static boolean e() {
        return false;
    }

    public static void f(int i7) {
        L.d("MapboxPresenter", "saveMapboxMode, mode: " + i7);
        SpUtil.put(x.a(), "sp_mapbox_mode", Integer.valueOf(i7));
        if (i7 == 1) {
            SpUtil.remove(x.a(), "which_map");
        }
        EventBus.getDefault().post(MapHelper.EVENT_NAV_APP_CHANGE);
    }

    public static void b() {
    }
}
