package l3;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import okhttp3.FormBody;
import okhttp3.Request;
import okio.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f53337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f53338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f53339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f53340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static d.b f53341e;

    static {
        String property = System.getProperty("line.separator");
        f53337a = property;
        f53338b = property + property;
        f53339c = new String[]{property, "Omitted response body"};
        f53340d = new String[]{property, "Omitted request body"};
    }

    private static String a(Request request) {
        try {
            Request requestBuild = request.newBuilder().build();
            f fVar = new f();
            if (requestBuild.body() == null) {
                return "";
            }
            requestBuild.body().writeTo(fVar);
            return c(fVar.G());
        } catch (IOException e7) {
            return "{\"err\": \"" + e7.getMessage() + "\"}";
        }
    }

    private static String b(String str) {
        String str2;
        String[] strArrSplit = str.split(f53337a);
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        if (strArrSplit.length > 1) {
            while (i7 < strArrSplit.length) {
                if (i7 == 0) {
                    str2 = "┌ ";
                } else {
                    str2 = i7 == strArrSplit.length - 1 ? "└ " : "├ ";
                }
                sb.append(str2);
                sb.append(strArrSplit[i7]);
                sb.append("\n");
                i7++;
            }
        } else {
            int length = strArrSplit.length;
            while (i7 < length) {
                String str3 = strArrSplit[i7];
                sb.append("─ ");
                sb.append(str3);
                sb.append("\n");
                i7++;
            }
        }
        return sb.toString();
    }

    static String c(String str) {
        try {
            if (str.startsWith("{")) {
                str = new JSONObject(str).toString(3);
            } else if (str.startsWith("[")) {
                str = new JSONArray(str).toString(3);
            }
        } catch (JSONException unused) {
        }
        return str;
    }

    private static String[] d(Request request, b bVar) {
        String string = request.headers().toString();
        boolean z6 = bVar == b.HEADERS || bVar == b.BASIC;
        StringBuilder sb = new StringBuilder();
        sb.append("Method: @");
        sb.append(request.method());
        sb.append(f53338b);
        String str = "";
        if (!f(string) && z6) {
            str = "Headers:" + f53337a + b(string);
        }
        sb.append(str);
        return sb.toString().split(f53337a);
    }

    private static String[] e(String str, long j7, int i7, boolean z6, b bVar, List list) {
        String str2;
        boolean z7 = bVar == b.HEADERS || bVar == b.BASIC;
        String strM = m(list);
        StringBuilder sb = new StringBuilder();
        String str3 = "";
        if (TextUtils.isEmpty(strM)) {
            str2 = "";
        } else {
            str2 = strM + " - ";
        }
        sb.append(str2);
        sb.append("is success : ");
        sb.append(z6);
        sb.append(" - ");
        sb.append("Received in: ");
        sb.append(j7);
        sb.append("ms");
        String str4 = f53338b;
        sb.append(str4);
        sb.append("Status Code: ");
        sb.append(i7);
        sb.append(str4);
        if (!f(str) && z7) {
            str3 = "Headers:" + f53337a + b(str);
        }
        sb.append(str3);
        return sb.toString().split(f53337a);
    }

    private static boolean f(String str) {
        return TextUtils.isEmpty(str) || "\n".equals(str) || "\t".equals(str) || TextUtils.isEmpty(str.trim());
    }

    private static void g(int i7, String str, String[] strArr, c cVar, boolean z6) {
        for (String str2 : strArr) {
            int length = str2.length();
            int i8 = z6 ? 110 : length;
            int i9 = 0;
            while (i9 <= length / i8) {
                int i10 = i9 * i8;
                i9++;
                int length2 = i9 * i8;
                if (length2 > str2.length()) {
                    length2 = str2.length();
                }
                if (cVar == null) {
                    a.a(i7, str, "│ " + str2.substring(i10, length2));
                } else {
                    cVar.log(i7, str, str2.substring(i10, length2));
                }
            }
        }
    }

    public static void h(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Body:");
        String str2 = f53337a;
        sb.append(str2);
        sb.append(c(str));
        String string = sb.toString();
        String strF = f53341e.f(true);
        a.a(f53341e.g(), strF, "┌────── Request ────────────────────────────────────────────────────────────────────────");
        int iG = f53341e.g();
        String[] strArrSplit = string.split(str2);
        f53341e.e();
        g(iG, strF, strArrSplit, null, true);
        a.b(f53341e.g(), strF, "└───────────────────────────────────────────────────────────────────────────────────────", Boolean.TRUE);
    }

    static void i(d.b bVar, Request request) {
        String strF = bVar.f(true);
        bVar.e();
        a.a(bVar.g(), strF, "┌────── Request ────────────────────────────────────────────────────────────────────────");
        int iG = bVar.g();
        String[] strArr = {"URL: " + request.url()};
        bVar.e();
        g(iG, strF, strArr, null, false);
        int iG2 = bVar.g();
        String[] strArrD = d(request, bVar.d());
        bVar.e();
        g(iG2, strF, strArrD, null, true);
        if (request.body() instanceof FormBody) {
            StringBuilder sb = new StringBuilder();
            FormBody formBody = (FormBody) request.body();
            if (formBody != null && formBody.size() != 0) {
                for (int i7 = 0; i7 < formBody.size(); i7++) {
                    sb.append(formBody.encodedName(i7) + ContainerUtils.KEY_VALUE_DELIMITER + formBody.encodedValue(i7) + ContainerUtils.FIELD_DELIMITER);
                }
                sb.delete(sb.length() - 1, sb.length());
                int iG3 = bVar.g();
                String[] strArr2 = {sb.toString()};
                bVar.e();
                g(iG3, strF, strArr2, null, true);
            }
        }
        if (bVar.d() == b.BASIC || bVar.d() == b.BODY) {
            int iG4 = bVar.g();
            String[] strArr3 = f53340d;
            bVar.e();
            g(iG4, strF, strArr3, null, true);
        }
        bVar.e();
        a.b(bVar.g(), strF, "└───────────────────────────────────────────────────────────────────────────────────────", Boolean.TRUE);
    }

    static void j(d.b bVar, long j7, boolean z6, int i7, String str, List list) {
        String strF = bVar.f(false);
        bVar.e();
        a.a(bVar.g(), strF, "┌────── Response ───────────────────────────────────────────────────────────────────────");
        int iG = bVar.g();
        String[] strArrE = e(str, j7, i7, z6, bVar.d(), list);
        bVar.e();
        g(iG, strF, strArrE, null, true);
        int iG2 = bVar.g();
        String[] strArr = f53339c;
        bVar.e();
        g(iG2, strF, strArr, null, true);
        bVar.e();
        a.b(bVar.g(), strF, "└───────────────────────────────────────────────────────────────────────────────────────", Boolean.TRUE);
    }

    static void k(d.b bVar, Request request) {
        StringBuilder sb = new StringBuilder();
        String str = f53337a;
        sb.append(str);
        sb.append("Body:");
        sb.append(str);
        sb.append(a(request));
        String string = sb.toString();
        String strF = bVar.f(true);
        bVar.e();
        a.a(bVar.g(), strF, "┌────── Request ────────────────────────────────────────────────────────────────────────");
        int iG = bVar.g();
        String[] strArr = {"URL: " + request.url()};
        bVar.e();
        g(iG, strF, strArr, null, false);
        int iG2 = bVar.g();
        String[] strArrD = d(request, bVar.d());
        bVar.e();
        g(iG2, strF, strArrD, null, true);
        if (request.body() instanceof FormBody) {
            StringBuilder sb2 = new StringBuilder();
            FormBody formBody = (FormBody) request.body();
            if (formBody != null && formBody.size() != 0) {
                for (int i7 = 0; i7 < formBody.size(); i7++) {
                    sb2.append(formBody.encodedName(i7) + ContainerUtils.KEY_VALUE_DELIMITER + formBody.encodedValue(i7) + ContainerUtils.FIELD_DELIMITER);
                }
                sb2.delete(sb2.length() - 1, sb2.length());
                int iG3 = bVar.g();
                String[] strArr2 = {sb2.toString()};
                bVar.e();
                g(iG3, strF, strArr2, null, true);
            }
        }
        if (bVar.d() == b.BASIC || bVar.d() == b.BODY) {
            int iG4 = bVar.g();
            String[] strArrSplit = string.split(f53337a);
            bVar.e();
            g(iG4, strF, strArrSplit, null, true);
        }
        bVar.e();
        a.b(bVar.g(), strF, "└───────────────────────────────────────────────────────────────────────────────────────", Boolean.TRUE);
    }

    static void l(d.b bVar, long j7, boolean z6, int i7, String str, String str2, List list) {
        StringBuilder sb = new StringBuilder();
        String str3 = f53337a;
        sb.append(str3);
        sb.append("Body:");
        sb.append(str3);
        sb.append(c(str2));
        String string = sb.toString();
        String strF = bVar.f(false);
        bVar.e();
        a.a(bVar.g(), strF, "┌────── Response ───────────────────────────────────────────────────────────────────────");
        int iG = bVar.g();
        String[] strArrE = e(str, j7, i7, z6, bVar.d(), list);
        bVar.e();
        g(iG, strF, strArrE, null, true);
        if (bVar.d() == b.BASIC || bVar.d() == b.BODY) {
            int iG2 = bVar.g();
            String[] strArrSplit = string.split(str3);
            bVar.e();
            g(iG2, strF, strArrSplit, null, true);
        }
        bVar.e();
        a.b(bVar.g(), strF, "└───────────────────────────────────────────────────────────────────────────────────────", Boolean.TRUE);
    }

    private static String m(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            sb.append("/");
            sb.append(str);
        }
        return sb.toString();
    }
}
