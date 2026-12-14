package j4;

import android.content.Context;
import android.text.TextUtils;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import net.easyconn.carman.sdk_communication.x0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class p extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f48521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f48522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f48523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f48524f;

    public p(Context context) {
        super(context);
    }

    public void a(int i7) {
        this.f48520b = i7;
    }

    public void b(String str) {
        this.f48521c = str;
    }

    public void c(String str) {
        this.f48523e = str;
    }

    public void d(String str) {
        this.f48524f = str;
    }

    public void e(String str) {
        this.f48522d = str;
    }

    public void f(boolean z6) {
        this.f48519a = z6;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131472;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isOk", this.f48519a);
            jSONObject.put("errCode", this.f48520b);
            jSONObject.put("id", this.f48523e);
            if (!TextUtils.isEmpty(this.f48521c)) {
                jSONObject.put(FileDownloadModel.ERR_MSG, this.f48521c);
            }
            if (!TextUtils.isEmpty(this.f48522d)) {
                jSONObject.put("license", this.f48522d);
            }
            if (!TextUtils.isEmpty(this.f48524f)) {
                jSONObject.put("client_set", this.f48524f);
            }
            this.mCmdBaseReq.j(jSONObject.toString().getBytes());
            return 0;
        } catch (JSONException e7) {
            e7.printStackTrace();
            return 0;
        }
    }
}
