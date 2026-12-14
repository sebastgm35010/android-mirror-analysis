package k1;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static a f48594i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48595a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f48596b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48597c = -3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f48598d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f48599e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f48600f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f48601g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f48602h = new RunnableC0228a();

    /* JADX INFO: renamed from: k1.a$a, reason: collision with other inner class name */
    class RunnableC0228a implements Runnable {
        RunnableC0228a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f48600f >= 3) {
                a.this.l();
                a.this.f48600f = 0;
            } else {
                a.d(a.this);
                a.c(a.this);
                a.this.f48601g.postDelayed(this, 1000L);
            }
        }
    }

    interface b {
    }

    private a() {
    }

    static /* synthetic */ int c(a aVar) {
        int i7 = aVar.f48600f;
        aVar.f48600f = i7 + 1;
        return i7;
    }

    static /* synthetic */ b d(a aVar) {
        aVar.getClass();
        return null;
    }

    private boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            L.d("BleDeviceInfoManager", "checkUuidMustNewProtocol uuid is null");
            return false;
        }
        L.d("BleDeviceInfoManager", "startWith : " + str.startsWith("00006967"));
        return str.startsWith("00006967");
    }

    public static a h() {
        if (f48594i == null) {
            synchronized (a.class) {
                try {
                    if (f48594i == null) {
                        f48594i = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f48594i;
    }

    public void g() {
        L.d("BleDeviceInfoManager", "clearDeviceCache");
        this.f48596b = "";
        this.f48597c = -3;
        this.f48595a = false;
        this.f48600f = 0;
    }

    public boolean i() {
        return this.f48595a;
    }

    public void j(String str) {
        this.f48596b = str;
    }

    public void k(boolean z6) {
        L.d("BleDeviceInfoManager", "setUseNewProtocol  useNewProtocol : " + z6);
        if (f(this.f48596b)) {
            this.f48595a = true;
        } else {
            this.f48595a = z6;
        }
    }

    public void l() {
        L.d("BleDeviceInfoManager", "stopTimer  current_time = " + this.f48600f);
        this.f48601g.removeCallbacks(this.f48602h);
        boolean z6 = this.f48600f >= 3;
        k(!z6);
        if (z6) {
            k1.b.c0().H0(k1.b.c0().e0());
        }
    }
}
