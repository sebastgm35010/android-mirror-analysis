package t3;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f60210a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f60211b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f60212c = "";

    public static int a(Context context) {
        if (f60211b <= 0) {
            try {
                f60211b = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e7) {
                e7.printStackTrace();
            }
        }
        return f60211b;
    }

    public static String b(Context context) {
        String str = f60210a;
        if (str == null || str.length() <= 0) {
            try {
                f60210a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException e7) {
                e7.printStackTrace();
            }
        }
        String str2 = f60210a;
        return str2 == null ? "" : str2;
    }

    public static String c() {
        String name = BluetoothAdapter.getDefaultAdapter().getName();
        return name == null ? "" : name;
    }

    public static String d(Context context) {
        String str = f60212c;
        if (str == null || str.length() <= 0) {
            f60212c = context.getPackageName();
        }
        String str2 = f60212c;
        return str2 == null ? "" : str2;
    }
}
