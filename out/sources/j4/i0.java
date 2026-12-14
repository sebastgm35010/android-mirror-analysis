package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;

/* JADX INFO: loaded from: classes8.dex */
public class i0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i0 f48503a;

    public i0(Context context) {
        super(context);
    }

    public static synchronized i0 a(Context context) {
        try {
            if (f48503a == null) {
                f48503a = new i0(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f48503a;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131440;
    }
}
