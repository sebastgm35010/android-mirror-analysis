package u2;

import android.app.Application;
import android.content.Context;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import net.easyconn.carman.common.httpapi.api.ProjectConfigHttp;
import net.easyconn.carman.common.httpapi.request.ProjectConfigRequest;
import net.easyconn.carman.common.httpapi.response.ProjectConfigResponse;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static volatile boolean f60337h0 = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v2.a f60338b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final boolean f60339f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final String f60340g0;

    class a implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f60341a;

        a(Context context) {
            this.f60341a = context;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(ProjectConfigResponse projectConfigResponse, String str) {
            int isExpired = projectConfigResponse != null ? projectConfigResponse.getIsExpired() : 0;
            L.d("InitConfigRunnable", "onSuccess isExpired = " + isExpired);
            SpUtil.put(this.f60341a, b.this.f60340g0, ProjectConfigResponse.convert2Json(projectConfigResponse, isExpired != 0, true));
            b.this.d(true, 0, "");
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            boolean z6 = true;
            boolean unused = b.f60337h0 = true;
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("code");
                String strOptString = jSONObject.optString(CrashHianalyticsData.MESSAGE);
                Object objOpt = jSONObject.opt("context");
                if ((objOpt instanceof JSONObject) && (iOptInt == -1 || iOptInt == -2)) {
                    JSONObject jSONObject2 = (JSONObject) objOpt;
                    int iOptInt2 = jSONObject2.has(SDKConfigParams.KEY_IS_EXPIRED) ? jSONObject2.optInt(SDKConfigParams.KEY_IS_EXPIRED) : 0;
                    Context context = this.f60341a;
                    String str2 = b.this.f60340g0;
                    if (iOptInt2 == 0) {
                        z6 = false;
                    }
                    SpUtil.put(context, str2, ProjectConfigResponse.convert2Json(null, z6, false));
                }
                L.d("InitConfigRunnable", "onFailure code = " + iOptInt + ", message = " + strOptString);
                b.this.d(false, iOptInt, strOptString);
            } catch (JSONException e7) {
                L.d("InitConfigRunnable", "onFailure error " + e7);
                b.this.d(false, -100, th.getMessage());
            }
        }
    }

    public b(String str, v2.a aVar, boolean z6) {
        this.f60338b = aVar;
        this.f60339f0 = z6;
        this.f60340g0 = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(boolean z6, int i7, String str) {
        L.d("InitConfigRunnable", "success = " + z6 + ", code = " + i7 + ",message = " + str);
        if (z6) {
            v2.a aVar = this.f60338b;
            if (aVar == null) {
                L.e("InitConfigRunnable", "callback == null");
                return;
            } else {
                aVar.onSuccess();
                this.f60338b = null;
                return;
            }
        }
        v2.a aVar2 = this.f60338b;
        if (aVar2 == null) {
            L.e("InitConfigRunnable", "callback == null");
        } else {
            aVar2.onError(i7, str);
            this.f60338b = null;
        }
    }

    public static boolean e() {
        return f60337h0;
    }

    @Override // java.lang.Runnable
    public void run() {
        Application applicationA = x.a();
        v2.a aVar = this.f60338b;
        if (aVar != null) {
            if (this.f60339f0) {
                aVar.onSuccess();
                this.f60338b = null;
            } else {
                f60337h0 = true;
            }
        }
        if (!NetUtils.isOpenNetWorkByTry(applicationA)) {
            d(false, -100, "no network");
            return;
        }
        if (f60337h0) {
            f60337h0 = false;
            ProjectConfigHttp projectConfigHttp = new ProjectConfigHttp();
            ProjectConfigRequest projectConfigRequest = new ProjectConfigRequest();
            projectConfigRequest.setKey(this.f60340g0);
            projectConfigHttp.setBody(projectConfigRequest);
            projectConfigHttp.setOnJsonHttpResponseListener(new a(applicationA));
            projectConfigHttp.post();
        }
    }
}
