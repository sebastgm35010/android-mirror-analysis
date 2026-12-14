package q2;

import android.content.Context;
import dalvik.system.DexFile;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import net.easyconn.carman.utils.L;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f59951a = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f59952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f59953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f59954c;

        a(String str, String str2, String str3) {
            this.f59952a = str;
            this.f59953b = str2;
            this.f59954c = str3;
        }

        public String toString() {
            return String.format(Locale.getDefault(), "%-56s,%-24s,%-12s", this.f59952a, this.f59953b, this.f59954c);
        }
    }

    static String b() {
        Map map = f59951a;
        if (map.size() <= 0) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            jSONArray.put(((a) it.next()).toString());
        }
        try {
            return jSONArray.toString(2);
        } catch (JSONException e7) {
            L.e("EcVersionUtil", e7);
            return "";
        }
    }

    static void c(final Context context) {
        net.easyconn.carman.j.s(new Runnable() { // from class: q2.j0
            @Override // java.lang.Runnable
            public final void run() {
                k0.d(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Context context) {
        f59951a.clear();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Enumeration<String> enumerationEntries = new DexFile(context.getPackageCodePath()).entries();
            while (enumerationEntries.hasMoreElements()) {
                String strNextElement = enumerationEntries.nextElement();
                if (strNextElement.startsWith("net.easyconn") || strNextElement.startsWith("com.carbit.map")) {
                    if (strNextElement.endsWith("BuildConfig")) {
                        try {
                            Class<?> cls = Class.forName(strNextElement);
                            String str = (String) cls.getField("LIBRARY_PACKAGE_NAME").get(null);
                            f59951a.put(str, new a(str, (String) cls.getField("VERSION_NAME").get(null), (String) cls.getField("GIT_HASH").get(null)));
                        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
                            L.v("EcVersionUtil", String.format("%-56s not found LIBRARY_PACKAGE_NAME or VERSION_NAME or GIT_HASH field", strNextElement));
                        }
                    }
                }
            }
            L.e("EcVersionUtil", "initVersion " + b() + " cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        } catch (IOException e7) {
            L.e("EcVersionUtil", e7);
        }
    }
}
