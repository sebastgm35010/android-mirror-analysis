package k1;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48676a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f48677b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f48678c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48679d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f48680e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f48681f = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("BleParser", "Runnable sendBuildNetResponse()");
            u.this.f48680e.postDelayed(this, 1000L);
            new o1.b();
        }
    }
}
