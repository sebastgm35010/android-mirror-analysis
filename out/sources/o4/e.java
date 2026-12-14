package o4;

import android.content.Context;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.sdk_communication.x0;

/* JADX INFO: loaded from: classes8.dex */
public class e extends x0 {
    public e(Context context) {
        super(context);
    }

    public String a() {
        return this.mCmdResp.d() > 0 ? new String(this.mCmdResp.c(), 0, this.mCmdResp.d(), StandardCharsets.UTF_8) : "";
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 524320;
    }
}
