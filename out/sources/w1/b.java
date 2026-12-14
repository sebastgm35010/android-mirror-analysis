package w1;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import net.easyconn.carman.bluetooth.callback.ILogCallback;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ILogCallback f60764a;

    public static void a(String str, String str2) {
        e(3, "BLE-" + str, str2);
    }

    public static void b(String str, String str2) {
        e(6, "BLE-" + str, str2);
    }

    public static void c(String str, Throwable th) {
        if (th == null) {
            return;
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        e(6, str, stringWriter.toString());
    }

    public static void d(String str, String str2) {
        e(4, "BLE-" + str, str2);
    }

    private static synchronized void e(int i7, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        long jMyPid = Process.myPid();
        long id = Thread.currentThread().getId();
        ILogCallback iLogCallback = f60764a;
        if (iLogCallback == null) {
            Log.println(i7, str, str2);
        } else {
            try {
                iLogCallback.print(System.currentTimeMillis(), jMyPid, id, i7, str, str2);
            } catch (RemoteException e7) {
                e7.printStackTrace();
            }
        }
    }

    public static void f(ILogCallback iLogCallback) {
        f60764a = iLogCallback;
    }

    public static void g(String str, String str2) {
        e(2, "BLE-" + str, str2);
    }

    public static void h(String str, String str2) {
        e(5, "BLE-" + str, str2);
    }
}
