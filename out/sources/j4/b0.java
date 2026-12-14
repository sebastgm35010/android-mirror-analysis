package j4;

import android.content.Context;
import android.text.TextUtils;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import net.easyconn.carman.sdk_communication.x0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f48469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f48470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f48471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f48472f;

    public b0(Context context) {
        super(context);
    }

    public void a(int i7) {
        this.f48468b = i7;
    }

    public void b(String str) {
        this.f48469c = str;
    }

    public void c(String str) {
        this.f48471e = str;
    }

    public void d(String str) {
        this.f48472f = str;
    }

    public void e(String str) {
        this.f48470d = str;
    }

    public void f(boolean z6) {
        this.f48467a = z6;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131488;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isOk", this.f48467a);
            jSONObject.put("errCode", this.f48468b);
            jSONObject.put("id", this.f48471e);
            if (!TextUtils.isEmpty(this.f48469c)) {
                jSONObject.put(FileDownloadModel.ERR_MSG, this.f48469c);
            }
            if (!TextUtils.isEmpty(this.f48470d)) {
                jSONObject.put("license", this.f48470d);
            }
            if (!TextUtils.isEmpty(this.f48472f)) {
                jSONObject.put("client_set", this.f48472f);
            }
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
