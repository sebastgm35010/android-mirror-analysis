package k4;

import android.R;
import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class a extends x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f48700b = "ECP_P2V_USER_INFO";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f48701a;

    public a(Context context) {
        super(context);
    }

    public void a(String str) {
        this.f48701a = str;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return R.string.fingerprint_icon_content_description;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        String str = this.f48701a;
        if (str == null) {
            str = "";
        }
        this.mCmdBaseReq.j(str.getBytes());
        L.d(f48700b, str);
        return 0;
    }
}
