package net.easyconn.carman.mirror.vm;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.httpapi.BaseJsonHttpResponseListener;
import net.easyconn.carman.common.httpapi.WhiteAppListHttp;
import net.easyconn.carman.common.httpapi.response.WhiteAppListResponse;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile o0 f56203f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f56205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f56206c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f56208e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CopyOnWriteArrayList f56207d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p0 f56204a = p();

    class a extends BaseJsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f56209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f56210b;

        a(boolean z6, c cVar) {
            this.f56209a = z6;
            this.f56210b = cVar;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(WhiteAppListResponse whiteAppListResponse, String str) {
            o0.this.z(whiteAppListResponse);
            if (this.f56209a) {
                o0.this.f56208e = ChannelUtil.getCachedLinkChannel();
            }
            String strM = o0.m(whiteAppListResponse);
            SpUtil.put(net.easyconn.carman.common.base.x.a(), "sp_key_white_list_1", strM);
            o0.this.f56205b = o0.j(strM);
            String strK = o0.k(whiteAppListResponse);
            SpUtil.put(net.easyconn.carman.common.base.x.a(), "sp_key_white_list_config", strK);
            o0.this.f56206c = o0.l(strK);
            c cVar = this.f56210b;
            if (cVar != null) {
                cVar.a(o0.this.f56205b, o0.this.f56206c);
            }
        }

        @Override // net.easyconn.carman.common.httpapi.BaseJsonHttpResponseListener, net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            super.onFailure(th, str);
            c cVar = this.f56210b;
            if (cVar != null) {
                cVar.a(o0.this.f56205b, false);
            }
        }
    }

    class b extends BaseJsonHttpResponseListener {
        b() {
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(WhiteAppListResponse whiteAppListResponse, String str) {
            o0.this.z(whiteAppListResponse);
            SpUtil.put(net.easyconn.carman.common.base.x.a(), "sp_key_white_list_1", o0.m(whiteAppListResponse));
            SpUtil.put(net.easyconn.carman.common.base.x.a(), "sp_key_white_list_config", o0.k(whiteAppListResponse));
        }

        @Override // net.easyconn.carman.common.httpapi.BaseJsonHttpResponseListener, net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            super.onFailure(th, str);
        }
    }

    public interface c {
        void a(List list, boolean z6);
    }

    private o0() {
    }

    public static List j(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            try {
                if (str.length() > 0) {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("package_name");
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    String strOptString2 = jSONObjectOptJSONObject.optString("app_name");
                                    String strOptString3 = jSONObjectOptJSONObject.optString("category");
                                    String strOptString4 = jSONObjectOptJSONObject.optString("official_web");
                                    String strOptString5 = jSONObjectOptJSONObject.optString("icon_path");
                                    String strOptString6 = jSONObjectOptJSONObject.optString("app_download_path");
                                    String strOptString7 = jSONObjectOptJSONObject.optString("software_category");
                                    String strOptString8 = jSONObjectOptJSONObject.optString("import_from");
                                    arrayList.add(new VMBridge.InstallAppInfo(strOptString2, strOptString, 0, "", 5, strOptString5, strOptString6, strOptString4, n(strOptString3, strOptString7, strOptString8), 0L, jSONObjectOptJSONObject.optInt("sort_index")));
                                    L.d("VmWhiteAppListHelper", "convert->" + strOptString + ", category: " + strOptString3 + ", import_from: " + strOptString8);
                                    break;
                                }
                                if (TextUtils.equals(((VMBridge.InstallAppInfo) it.next()).packageName, strOptString)) {
                                    L.e("VmWhiteAppListHelper", "convert: alreadyIn, continue: package_name=" + strOptString);
                                    break;
                                }
                            }
                        }
                    }
                }
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k(WhiteAppListResponse whiteAppListResponse) {
        if (whiteAppListResponse == null) {
            return null;
        }
        String app_config_open = whiteAppListResponse.getApp_config_open();
        if (TextUtils.isEmpty(app_config_open)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_config_open", app_config_open);
        } catch (Exception e7) {
            L.e("VmWhiteAppListHelper", e7.toString());
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(String str) {
        if (str == null) {
            return false;
        }
        try {
            if (str.length() <= 0) {
                return false;
            }
            String strOptString = new JSONObject(str).optString("app_config_open");
            if (TextUtils.isEmpty(strOptString)) {
                return false;
            }
            return strOptString.equals("1");
        } catch (Exception e7) {
            L.e("VmWhiteAppListHelper", e7.toString());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m(WhiteAppListResponse whiteAppListResponse) {
        List<WhiteAppListResponse.AppListBean> appList;
        if (whiteAppListResponse == null || (appList = whiteAppListResponse.getAppList()) == null || appList.size() <= 0) {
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

    public static int n(String str, String str2, String str3) {
        int i7;
        if ("tools".equals(str2)) {
            i7 = 16516;
        } else if ("map".equals(str2)) {
            i7 = 16520;
        } else if (EasyDriveProp.MUSIC.equals(str2)) {
            i7 = 16513;
        } else if ("news".equals(str2)) {
            i7 = 16528;
        } else if ("video".equals(str2)) {
            i7 = 16514;
        } else {
            i7 = "game".equals(str2) ? 16544 : 16512;
        }
        return i7 | 1024;
    }

    private p0 p() {
        net.easyconn.carman.mirror.vm.b bVar = new net.easyconn.carman.mirror.vm.b();
        L.d("VmWhiteAppListHelper", "getDefaultVmWhiteListConfig: " + bVar.b());
        return bVar;
    }

    public static o0 q() {
        if (f56203f == null) {
            synchronized (o0.class) {
                try {
                    if (f56203f == null) {
                        f56203f = new o0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f56203f;
    }

    private void u(String str, boolean z6, c cVar) {
        L.d("VmWhiteAppListHelper", "getWhiteAppList() withEcChannel:" + z6 + ", channel: " + str + ", mCacheChannel: " + this.f56208e);
        if (z6) {
            if (TextUtils.equals(str, this.f56208e)) {
                return;
            }
            x(cVar, true);
            return;
        }
        List list = this.f56205b;
        if (list == null) {
            x(cVar, false);
            return;
        }
        if (cVar != null) {
            cVar.a(list, this.f56206c);
        }
        y();
    }

    private void x(c cVar, boolean z6) {
        WhiteAppListHttp whiteAppListHttp = new WhiteAppListHttp();
        whiteAppListHttp.setOnJsonHttpResponseListener(new a(z6, cVar));
        whiteAppListHttp.post();
    }

    private void y() {
        L.d("VmWhiteAppListHelper", "updateCache()");
        WhiteAppListHttp whiteAppListHttp = new WhiteAppListHttp();
        whiteAppListHttp.setOnJsonHttpResponseListener(new b());
        whiteAppListHttp.post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(WhiteAppListResponse whiteAppListResponse) {
        List<WhiteAppListResponse.AppListBean> appList = whiteAppListResponse.getAppList();
        if (appList != null) {
            ArrayList arrayList = new ArrayList();
            for (WhiteAppListResponse.AppListBean appListBean : appList) {
                arrayList.add(new VMBridge.VmAppLimitInfo(appListBean.getAppName(), appListBean.getPackageName()));
            }
            if (arrayList.size() == 0) {
                VMBridge.getImpl().setVmLimitWhiteList(null);
                return;
            }
            L.d("VmWhiteAppListHelper", "writeVmWhiteApp2TwinSpace setVmLimitWhiteList size:" + arrayList.size() + " ,isSetVmLimitResponse:" + VMBridge.getImpl().setVmLimitWhiteList(arrayList));
        }
    }

    public List o() {
        List list = this.f56205b;
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (VMBridge.InstallAppInfo installAppInfo : this.f56205b) {
            arrayList.add(new VMBridge.VmAppLimitInfo(installAppInfo.appName, installAppInfo.packageName));
        }
        L.d("VmWhiteAppListHelper", "getCacheWhiteAppList size:" + arrayList.size());
        return arrayList;
    }

    public List r() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f56207d;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            this.f56207d = new CopyOnWriteArrayList();
            if (SpUtil.contains(net.easyconn.carman.common.base.x.a(), "sp_key_pre_install_list1")) {
                String string = SpUtil.getString(net.easyconn.carman.common.base.x.a(), "sp_key_pre_install_list1", null);
                try {
                    if (string.length() > 0) {
                        JSONArray jSONArray = new JSONArray(string);
                        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                            String strOptString = jSONArray.optString(i7);
                            if (strOptString != null) {
                                this.f56207d.add(strOptString);
                            }
                        }
                    }
                } catch (JSONException e7) {
                    e7.printStackTrace();
                }
            } else {
                Iterator it = j(this.f56204a.a()).iterator();
                while (it.hasNext()) {
                    this.f56207d.add(((VMBridge.InstallAppInfo) it.next()).packageName);
                }
            }
        }
        return this.f56207d;
    }

    public List s() {
        ArrayList arrayList = new ArrayList();
        for (VMBridge.VmAppLimitInfo vmAppLimitInfo : VMBridge.getImpl().getVmLimitWhiteList()) {
            arrayList.add(new VMBridge.VmAppLimitInfo(vmAppLimitInfo.appName, vmAppLimitInfo.packageName));
        }
        return arrayList;
    }

    public void t(String str, c cVar) {
        u(str, true, cVar);
    }

    public void v(c cVar) {
        u(ChannelUtil.getLinkChannel(net.easyconn.carman.common.base.x.a()), false, cVar);
    }

    void w(Context context) {
        this.f56208e = ChannelUtil.getCachedLinkChannel();
        String string = SpUtil.getString(context, "sp_key_white_list_1", null);
        String string2 = SpUtil.getString(context, "sp_key_white_list_config", null);
        L.d("VmWhiteAppListHelper", "init() mCacheChannel: " + this.f56208e + ", cacheJson: " + string + " , cacheConfig:" + string2);
        if (string.length() > 0) {
            this.f56205b = j(string);
        }
        if (string2.length() > 0) {
            this.f56206c = l(string2);
        }
    }
}
