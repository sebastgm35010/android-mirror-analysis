package x3;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.base.mirror.f;
import net.easyconn.carman.common.base.mirror.h;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.BaseJsonHttpResponseListener;
import net.easyconn.carman.common.httpapi.api.DrivingAppListHttp;
import net.easyconn.carman.common.httpapi.request.BaseRequest;
import net.easyconn.carman.common.httpapi.request.DrivingRequest;
import net.easyconn.carman.common.httpapi.response.DrivingAppListResponse;
import net.easyconn.carman.common.httpapi.response.WhiteAppListResponse;
import net.easyconn.carman.mirror.PalaceGridItemTwinSpaceApp;
import net.easyconn.carman.mirror.vm.o0;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v3.t0;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f60802b;

    /* JADX INFO: renamed from: x3.a$a, reason: collision with other inner class name */
    class C0378a extends BaseJsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f60803a;

        C0378a(boolean z6) {
            this.f60803a = z6;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(DrivingAppListResponse drivingAppListResponse, String str) {
            if (this.f60803a) {
                a.this.f60801a = ChannelUtil.getCachedLinkChannel();
            }
            String strD = a.this.d(drivingAppListResponse);
            SpUtil.put(x.a(), "sp_key_driving_white_list", strD);
            a.this.f60802b = o0.j(strD);
        }

        @Override // net.easyconn.carman.common.httpapi.BaseJsonHttpResponseListener, net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            super.onFailure(th, str);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f60805a = new a(null);
    }

    /* synthetic */ a(C0378a c0378a) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(DrivingAppListResponse drivingAppListResponse) {
        List<WhiteAppListResponse.AppListBean> appList;
        if (drivingAppListResponse == null || (appList = drivingAppListResponse.getAppList()) == null || appList.size() <= 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (WhiteAppListResponse.AppListBean appListBean : appList) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("app_name", appListBean.getAppName());
                jSONObject.put("package_name", appListBean.getPackageName());
                jSONObject.put("category", appListBean.getCategory());
                jSONObject.put("official_web", appListBean.getOfficialWeb());
                jSONObject.put("icon_path", appListBean.getIconPath());
                jSONObject.put("app_download_path", appListBean.getAppDownloadPath());
                jSONObject.put("software_category", appListBean.getSoftwareCategory());
                jSONObject.put("sort_index", appListBean.getSortIndex());
                jSONObject.put("import_from", appListBean.getImportFrom());
                jSONArray.put(jSONObject);
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    private void h(String str, boolean z6) {
        L.d("DrivingHelper", "getDrivingWhiteAppList() withEcChannel:" + z6 + ", channel: " + str + ", mCacheChannel: " + this.f60801a);
        if (!z6) {
            l(false);
        } else {
            if (TextUtils.equals(str, this.f60801a)) {
                return;
            }
            l(true);
        }
    }

    public static a i() {
        return b.f60805a;
    }

    private void l(boolean z6) {
        L.d("DrivingHelper", "requestDrivingWhiteAppList");
        DrivingAppListHttp drivingAppListHttp = new DrivingAppListHttp();
        DrivingRequest drivingRequest = new DrivingRequest();
        drivingRequest.setActionName("driving_apps");
        drivingAppListHttp.setBody((BaseRequest) drivingRequest);
        drivingAppListHttp.setOnJsonHttpResponseListener(new C0378a(z6));
        drivingAppListHttp.post();
    }

    public List e() {
        return this.f60802b;
    }

    public void f() {
        h(ChannelUtil.getLinkChannel(x.a()), false);
    }

    public void g(String str) {
        h(str, true);
    }

    public boolean j(String str) {
        L.d("DrivingHelper", "isShowTwinSpaceDriving packageName :" + str);
        if (TextUtils.isEmpty(str)) {
            if (Config.isSdk()) {
                f fVarE = h.f().e("VirtualMachineLayer");
                if (fVarE == null) {
                    L.e("DrivingHelper", "isShowTwinSpaceDriving This virtualMachineLayer does not add LayerManager");
                    return false;
                }
                str = ((t0) fVarE).K();
                if (TextUtils.isEmpty(str)) {
                    L.e("DrivingHelper", "isShowTwinSpaceDriving This virtualMachineLayer AppPackageName is null");
                    return false;
                }
            } else {
                f fVarE2 = h.f().e("VM2AppImageLayer");
                if (fVarE2 == null) {
                    L.e("DrivingHelper", "isShowTwinSpaceDriving This virtualMachineLayer does not add LayerManager");
                    return false;
                }
                str = ((v3.x) fVarE2).w0();
                if (TextUtils.isEmpty(str)) {
                    L.e("DrivingHelper", "isShowTwinSpaceDriving This virtualMachineLayer AppPackageName is null");
                    return false;
                }
            }
        }
        if (str.equals(PalaceGridItemTwinSpaceApp.PHONE_WHITE_PACKAGE) && Config.isSdk()) {
            L.d("DrivingHelper", "isShowTwinSpaceDriving :" + str + " not show driving");
            return false;
        }
        List listE = i().e();
        if (listE == null || listE.isEmpty()) {
            L.e("DrivingHelper", "isShowTwinSpaceDriving getCacheDrivingWhiteAppList is null,All apps are unavailable");
            return true;
        }
        L.d("DrivingHelper", "isShowTwinSpaceDriving drivingAppList: size=" + listE.size() + "\n" + listE);
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            if (((VMBridge.InstallAppInfo) it.next()).packageName.equals(str)) {
                L.d("DrivingHelper", "isShowTwinSpaceDriving appInfoList AppPackageName:" + str);
                return false;
            }
        }
        L.d("DrivingHelper", "isShowTwinSpaceDriving AppPackageName:" + str);
        return true;
    }

    public void k(String str) {
        L.d("DrivingHelper", "onReceiveChannel: " + str);
        g(str);
    }

    private a() {
        this.f60802b = null;
        this.f60801a = ChannelUtil.getCachedLinkChannel();
        String string = SpUtil.getString(x.a(), "sp_key_driving_white_list", null);
        L.d("DrivingHelper", "init() mCacheChannel: " + this.f60801a + ", cacheJson: " + string);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f60802b = o0.j(string);
    }
}
