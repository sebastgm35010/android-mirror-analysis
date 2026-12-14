package l4;

import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class c extends x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f53342b = "ECP_PXC_CMD_ERR";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53343a;

    public c(Context context) {
        super(context);
        this.f53343a = 0;
    }

    public void a(int i7, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errCode", i7);
            if (th != null) {
                jSONObject.put(FileDownloadModel.ERR_MSG, th.getMessage());
            }
            L.e(f53342b, "error:" + jSONObject.toString());
            this.mCmdResp.j(jSONObject.toString().getBytes());
        } catch (JSONException e7) {
            L.e(f53342b, e7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return -2147483616;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public x0.a getResponseProcessType() {
        return x0.a.None;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public void onError(Throwable th) {
        super.onError(th);
        this.f53343a++;
    }
}
