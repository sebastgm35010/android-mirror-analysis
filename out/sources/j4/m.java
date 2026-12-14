package j4;

import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import net.easyconn.carman.sdk_communication.x0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class m extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f48509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f48510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f48511e;

    public m(Context context) {
        super(context);
    }

    public void a(int i7) {
        this.f48508b = i7;
    }

    public void b(String str) {
        this.f48509c = str;
    }

    public void c(String str) {
        this.f48510d = str;
    }

    public void d(String str) {
        this.f48511e = str;
    }

    public void e(boolean z6) {
        this.f48507a = z6;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131456;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isOk", this.f48507a);
            jSONObject.put("errCode", this.f48508b);
            jSONObject.put(FileDownloadModel.ERR_MSG, this.f48509c);
            jSONObject.put("id", this.f48510d);
            jSONObject.put("client_set", this.f48511e);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
