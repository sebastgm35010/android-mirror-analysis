package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;

/* JADX INFO: loaded from: classes8.dex */
public class g0 extends x0 {
    public g0(Context context) {
        super(context);
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131952;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        return 0;
    }
}
