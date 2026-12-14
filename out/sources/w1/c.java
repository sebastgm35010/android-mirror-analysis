package w1;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f60765a = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Handler f60766b = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f60767b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ String f60768f0;

        a(Context context, String str) {
            this.f60767b = context;
            this.f60768f0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.e(this.f60767b, this.f60768f0);
            } catch (Throwable th) {
                b.c(c.f60765a, th);
            }
        }
    }

    public static void a(Context context, Intent intent, boolean z6) {
        if (z6) {
            b.a(f60765a, "isHostRunning!");
            return;
        }
        try {
            String strB = b(context);
            String str = f60765a;
            b.a(str, "onReceive()->>read auto launch address:" + strB);
            Object obj = intent.getExtras() == null ? null : intent.getExtras().get("android.bluetooth.device.extra.DEVICE");
            if (obj instanceof BluetoothDevice) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", 0);
                b.a(str, "onReceive()->>device name:" + bluetoothDevice.getName() + " state:" + intExtra);
                if (2 != intExtra || strB == null) {
                    return;
                }
                if (strB.equals(bluetoothDevice.getAddress())) {
                    b.a(str, "onReceive()->>readyLaunchHomeActivity:" + strB);
                    f60766b.postDelayed(new a(context, strB), 500L);
                    return;
                }
                b.a(str, strB + " !=" + bluetoothDevice.getAddress());
            }
        } catch (Throwable th) {
            b.c(f60765a, th);
        }
    }

    public static String b(Context context) {
        return d(context, "auto_address", "");
    }

    public static boolean c(Context context) {
        String strD = d(context, "toggle", "close");
        return strD != null && strD.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
    }

    private static String d(Context context, String str, String str2) {
        return context.getSharedPreferences("ble_device_status", 4).getString(str, str2);
    }

    public static void e(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        StringBuilder sb = new StringBuilder();
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb.append(launchIntentForPackage != null ? launchIntentForPackage.toString() : null);
        b.a(EasyDriveProp.APP_LAUNCH, sb.toString());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setFlags(launchIntentForPackage.getFlags() | 2097152);
            context.startActivity(launchIntentForPackage);
        }
    }

    public static void f(Context context, String str, int i7) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setFlags(launchIntentForPackage.getFlags() | 2097152);
            try {
                context.getApplicationContext().startActivity(launchIntentForPackage);
                b.a(f60765a, "start activity:" + launchIntentForPackage);
            } catch (Exception e7) {
                b.c(f60765a, e7);
            }
        }
    }
}
