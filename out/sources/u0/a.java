package u0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f60310a = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: u0.a$a, reason: collision with other inner class name */
    public static class C0365a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f60311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[][] f60312b;
    }

    private static Object a(Object obj, List list) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("_placeholder", true);
                jSONObject.put("num", list.size());
                list.add((byte[]) obj);
                return jSONObject;
            } catch (JSONException e7) {
                f60310a.log(Level.WARNING, "An error occured while putting data to JSONObject", (Throwable) e7);
                return null;
            }
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = (JSONArray) obj;
            int length = jSONArray2.length();
            for (int i7 = 0; i7 < length; i7++) {
                try {
                    jSONArray.put(i7, a(jSONArray2.get(i7), list));
                } catch (JSONException e8) {
                    f60310a.log(Level.WARNING, "An error occured while putting packet data to JSONObject", (Throwable) e8);
                    return null;
                }
            }
            return jSONArray;
        }
        if (!(obj instanceof JSONObject)) {
            return obj;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject3.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject2.put(next, a(jSONObject3.get(next), list));
            } catch (JSONException e9) {
                f60310a.log(Level.WARNING, "An error occured while putting data to JSONObject", (Throwable) e9);
                return null;
            }
        }
        return jSONObject2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.json.JSONObject] */
    private static Object b(Object obj, byte[][] bArr) {
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i7 = 0; i7 < length; i7++) {
                try {
                    jSONArray.put(i7, b(jSONArray.get(i7), bArr));
                } catch (JSONException e7) {
                    f60310a.log(Level.WARNING, "An error occured while putting packet data to JSONObject", (Throwable) e7);
                    return null;
                }
            }
            return jSONArray;
        }
        if (obj instanceof JSONObject) {
            obj = (JSONObject) obj;
            if (obj.optBoolean("_placeholder")) {
                int iOptInt = obj.optInt("num", -1);
                if (iOptInt < 0 || iOptInt >= bArr.length) {
                    return null;
                }
                return bArr[iOptInt];
            }
            Iterator<String> itKeys = obj.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    obj.put(next, b(obj.get(next), bArr));
                } catch (JSONException e8) {
                    f60310a.log(Level.WARNING, "An error occured while putting data to JSONObject", (Throwable) e8);
                    return null;
                }
            }
        }
        return obj;
    }

    public static C0365a c(d dVar) {
        ArrayList arrayList = new ArrayList();
        dVar.f60321d = a(dVar.f60321d, arrayList);
        dVar.f60322e = arrayList.size();
        C0365a c0365a = new C0365a();
        c0365a.f60311a = dVar;
        c0365a.f60312b = (byte[][]) arrayList.toArray(new byte[arrayList.size()][]);
        return c0365a;
    }

    public static d d(d dVar, byte[][] bArr) {
        dVar.f60321d = b(dVar.f60321d, bArr);
        dVar.f60322e = -1;
        return dVar;
    }
}
