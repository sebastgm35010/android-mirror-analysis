package l4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends x0 {
    public a(Context context) {
        super(context);
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return -2147483600;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public x0.a getResponseProcessType() {
        return x0.a.None;
    }
}
