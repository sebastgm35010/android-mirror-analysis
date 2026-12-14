package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;

/* JADX INFO: loaded from: classes8.dex */
public class f0 extends x0 {
    public static final int CMD = 131408;
    public static final String TAG = "ECP_P2C_STOP_SERVICE";

    public f0(Context context) {
        super(context);
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return CMD;
    }
}
