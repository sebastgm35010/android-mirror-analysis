package j4;

import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class e0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f48487e;

    public e0(Context context) {
        super(context);
    }

    public void a(int i7) {
        this.f48485c = i7;
    }

    public void b(int i7) {
        this.f48484b = i7;
    }

    public void c(int i7) {
        this.f48486d = i7;
    }

    public void d(String str) {
        this.f48487e = str;
    }

    public void e(boolean z6) {
        this.f48483a = z6;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131712;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isOk", this.f48483a);
            jSONObject.put("dataPort", this.f48484b);
            jSONObject.put("ctrlPort", this.f48485c);
            jSONObject.put("errCode", this.f48486d);
            jSONObject.put(FileDownloadModel.ERR_MSG, this.f48487e);
        } catch (JSONException e7) {
            L.e(x0.TAG, e7);
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
