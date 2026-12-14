package f1;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f47436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f47437b;

    static {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
                Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
                Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
                f47437b = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
                f47436a = method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                Log.w("BootstrapClass", "reflect bootstrap failed:", th);
            }
        }
    }

    public static boolean a(String... strArr) {
        Method method;
        Object obj = f47436a;
        if (obj != null && (method = f47437b) != null) {
            try {
                method.invoke(obj, strArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean b() {
        return a("L");
    }
}
