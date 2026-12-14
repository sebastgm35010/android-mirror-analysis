package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;

/* JADX INFO: loaded from: classes8.dex */
public class j0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f48505a;

    public j0(Context context) {
        super(context);
        this.f48505a = 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return -2147483632;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public x0.a getResponseProcessType() {
        return x0.a.None;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public void onError(Throwable th) {
        super.onError(th);
        this.f48505a++;
    }
}
