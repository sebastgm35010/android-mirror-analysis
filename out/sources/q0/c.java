package q0;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f59863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f59864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q0.b f59865c;

    static class a extends HashMap {
        a() {
            put(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, 0);
            put("close", 1);
            put("ping", 2);
            put("pong", 3);
            put(CrashHianalyticsData.MESSAGE, 4);
            put("upgrade", 5);
            put("noop", 6);
        }
    }

    static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StringBuilder f59866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f59867b;

        b(StringBuilder sb, boolean z6) {
            this.f59866a = sb;
            this.f59867b = z6;
        }

        @Override // q0.c.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void call(String str) {
            this.f59866a.append(str);
            if (this.f59867b) {
                return;
            }
            this.f59866a.append((char) 30);
        }
    }

    /* JADX INFO: renamed from: q0.c$c, reason: collision with other inner class name */
    public interface InterfaceC0335c {
        boolean a(q0.b bVar, int i7, int i8);
    }

    public interface d {
        void call(Object obj);
    }

    static {
        a aVar = new a();
        f59863a = aVar;
        f59864b = new HashMap();
        Iterator it = aVar.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            f59864b.put(entry.getValue(), entry.getKey());
        }
        f59865c = new q0.b("error", "parser error");
    }

    public static q0.b a(String str) {
        if (str == null) {
            return f59865c;
        }
        return str.charAt(0) == 'b' ? new q0.b(CrashHianalyticsData.MESSAGE, q0.a.a(str.substring(1), 0)) : b(str);
    }

    public static q0.b b(String str) {
        int numericValue;
        if (str == null) {
            return f59865c;
        }
        try {
            numericValue = Character.getNumericValue(str.charAt(0));
        } catch (IndexOutOfBoundsException unused) {
            numericValue = -1;
        }
        if (numericValue >= 0) {
            Map map = f59864b;
            if (numericValue < map.size()) {
                return str.length() > 1 ? new q0.b((String) map.get(Integer.valueOf(numericValue)), str.substring(1)) : new q0.b((String) map.get(Integer.valueOf(numericValue)));
            }
        }
        return f59865c;
    }

    public static q0.b c(byte[] bArr) {
        return new q0.b(CrashHianalyticsData.MESSAGE, bArr);
    }

    public static void d(String str, InterfaceC0335c interfaceC0335c) {
        if (str == null || str.length() == 0) {
            interfaceC0335c.a(f59865c, 0, 1);
            return;
        }
        String[] strArrSplit = str.split(String.valueOf((char) 30));
        int length = strArrSplit.length;
        for (int i7 = 0; i7 < length; i7++) {
            q0.b bVarA = a(strArrSplit[i7]);
            q0.b bVar = f59865c;
            if (bVar.f59861a.equals(bVarA.f59861a) && ((String) bVar.f59862b).equals(bVarA.f59862b)) {
                interfaceC0335c.a(bVar, 0, 1);
                return;
            } else {
                if (!interfaceC0335c.a(bVarA, i7, length)) {
                    return;
                }
            }
        }
    }

    public static void e(q0.b bVar, d dVar) {
        Object obj = bVar.f59862b;
        if (obj instanceof byte[]) {
            dVar.call(obj);
            return;
        }
        String strValueOf = String.valueOf(f59863a.get(bVar.f59861a));
        Object obj2 = bVar.f59862b;
        dVar.call(strValueOf + (obj2 != null ? String.valueOf(obj2) : ""));
    }

    private static void f(q0.b bVar, d dVar) {
        Object obj = bVar.f59862b;
        if (!(obj instanceof byte[])) {
            e(bVar, dVar);
            return;
        }
        dVar.call("b" + q0.a.f((byte[]) obj, 0));
    }

    public static void g(q0.b[] bVarArr, d dVar) {
        if (bVarArr.length == 0) {
            dVar.call("0:");
            return;
        }
        StringBuilder sb = new StringBuilder();
        int length = bVarArr.length;
        int i7 = 0;
        while (i7 < length) {
            f(bVarArr[i7], new b(sb, i7 == length + (-1)));
            i7++;
        }
        dVar.call(sb.toString());
    }
}
