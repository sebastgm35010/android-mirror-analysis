package j4;

import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import net.easyconn.carman.sdk_communication.x0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class n extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f48514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f48515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f48516e;

    public n(Context context) {
        super(context);
    }

    public void a(int i7) {
        this.f48513b = i7;
    }

    public void b(String str) {
        this.f48514c = str;
    }

    public void c(String str) {
        this.f48516e = str;
    }

    public void d(boolean z6) {
        this.f48512a = z6;
    }

    public void e(String str) {
        this.f48515d = str;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131520;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isOk", this.f48512a);
            jSONObject.put("errCode", this.f48513b);
            jSONObject.put(FileDownloadModel.ERR_MSG, this.f48514c);
            jSONObject.put("id", this.f48515d);
            jSONObject.put("client_set", this.f48516e);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
