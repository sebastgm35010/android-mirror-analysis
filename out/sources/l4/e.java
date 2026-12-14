package l4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;

/* JADX INFO: loaded from: classes8.dex */
public class e extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53344a;

    public e(Context context) {
        super(context);
        this.f53344a = 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 1879048192;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public void onError(Throwable th) {
        super.onError(th);
        this.f53344a++;
    }
}
