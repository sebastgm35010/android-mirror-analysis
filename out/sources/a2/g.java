package a2;

import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.zi.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f1364a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f1365b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1367d;

    /* JADX INFO: Access modifiers changed from: private */
    interface a {
        void a(Object obj);
    }

    private void e(b2.a aVar) {
        final b2.d dVarB;
        if (aVar == null) {
            L.e("PhoneControlCarManager", "onInvokeAction() return because action null");
            return;
        }
        if (aVar.a() != 8192) {
            L.e("PhoneControlCarManager", "onInvokeAction() aiid must == 0x2000");
            return;
        }
        final List listC = aVar.c();
        final a2.a aVar2 = (a2.a) this.f1364a.get(aVar.b());
        if (aVar2 == null || (dVarB = aVar2.b(aVar.d(), listC)) == null) {
            return;
        }
        g(this.f1365b, new a() { // from class: a2.e
            @Override // a2.g.a
            public final void a(Object obj) {
                a aVar3 = aVar2;
                b2.d dVar = dVarB;
                List list = listC;
                q.a(obj);
                g.h(aVar3, dVar, list, null);
            }
        });
    }

    private void f(b2.f fVar) {
        final b2.d dVarA;
        if (fVar == null) {
            L.e("PhoneControlCarManager", "onInvokeResult() return because result null");
            return;
        }
        if (fVar.a() != 4097) {
            L.e("PhoneControlCarManager", "onInvokeResult() aiid must == 0x1001" + GsonUtils.toJson(fVar));
            return;
        }
        final int iE = fVar.e();
        final String strB = fVar.b();
        final a2.a aVar = (a2.a) this.f1364a.get(fVar.c());
        if (aVar == null || (dVarA = aVar.a(fVar.d())) == null) {
            return;
        }
        g(this.f1365b, new a() { // from class: a2.c
            @Override // a2.g.a
            public final void a(Object obj) {
                a aVar2 = aVar;
                b2.d dVar = dVarA;
                int i7 = iE;
                String str = strB;
                q.a(obj);
                g.i(aVar2, dVar, i7, str, null);
            }
        });
    }

    private static void g(final List list, final a aVar) {
        j.p(new Runnable() { // from class: a2.f
            @Override // java.lang.Runnable
            public final void run() {
                g.j(list, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(a2.a aVar, b2.d dVar, List list, b bVar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(a2.a aVar, b2.d dVar, int i7, String str, b bVar) {
        new b2.e(i7, str);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(List list, a aVar) {
        if (list.size() > 0) {
            Iterator it = new ArrayList(list).iterator();
            while (it.hasNext()) {
                aVar.a(it.next());
            }
        }
    }

    private void l(JSONArray jSONArray) {
        b2.d dVarB;
        this.f1364a.clear();
        if (jSONArray == null || jSONArray.length() <= 0) {
            L.e("PhoneControlCarManager", "onGetDevicesResp() deviceArray null");
            return;
        }
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("did");
                String strOptString2 = jSONObjectOptJSONObject.optString("name");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("properties");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i8 = 0; i8 < jSONArrayOptJSONArray.length(); i8++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i8);
                        if (jSONObjectOptJSONObject2 != null && (dVarB = b2.d.b(jSONObjectOptJSONObject2)) != null) {
                            arrayList.add(dVarB);
                        }
                    }
                }
                this.f1364a.put(strOptString, new a2.a(strOptString, strOptString2, arrayList, this));
            }
        }
        j.p(new Runnable() { // from class: a2.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f1358b.k();
            }
        });
    }

    private void m(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("action");
        if (jSONObjectOptJSONObject != null) {
            f(b2.f.f(jSONObjectOptJSONObject));
            return;
        }
        if (jSONObjectOptJSONObject2 != null) {
            e(b2.a.e(jSONObjectOptJSONObject2));
            return;
        }
        L.e("PhoneControlCarManager", "onInvokeAction() error json:" + jSONObject);
    }

    private void n(String str, boolean z6) {
        L.d("PhoneControlCarManager", "onReceiveChannel() channel:" + str + ", supportPhoneControlCar:" + z6);
        this.f1366c = str;
        this.f1367d = z6;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    private void o(String str) {
        if (p()) {
            if (str != null) {
                try {
                    if (str.length() > 0) {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("requestId");
                        byte b7 = 0;
                        if (!TextUtils.equals(this.f1366c, strOptString)) {
                            L.e("PhoneControlCarManager", String.format("onResp() requestId:%s receiveRequestId:%s different", this.f1366c, strOptString));
                            return;
                        }
                        String strOptString2 = jSONObject.optString("intent");
                        int iHashCode = strOptString2.hashCode();
                        if (iHashCode != -1687278293) {
                            if (iHashCode != 395143526 || !strOptString2.equals("get-devices")) {
                                b7 = -1;
                            }
                        } else if (strOptString2.equals("invoke-action")) {
                            b7 = 1;
                        } else {
                            b7 = -1;
                        }
                        if (b7 == 0) {
                            l(jSONObject.optJSONArray("devices"));
                            return;
                        } else {
                            if (b7 != 1) {
                                return;
                            }
                            m(jSONObject);
                            return;
                        }
                    }
                } catch (JSONException e7) {
                    L.e("PhoneControlCarManager", e7);
                    return;
                }
            }
            L.e("PhoneControlCarManager", "onReceiveResp() resp: " + str);
        }
    }

    private boolean p() {
        String str;
        return this.f1367d && (str = this.f1366c) != null && str.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
    }
}
