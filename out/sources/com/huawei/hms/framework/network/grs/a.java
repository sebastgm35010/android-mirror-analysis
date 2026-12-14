package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.g.h;
import com.huawei.hms.framework.network.grs.local.model.CountryCodeBean;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f43184e = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GrsBaseInfo f43185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.a f43186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f43187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.c f43188d;

    /* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.a$a, reason: collision with other inner class name */
    private static class C0151a implements com.huawei.hms.framework.network.grs.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f43189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<String, String> f43190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        IQueryUrlsCallBack f43191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Context f43192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        GrsBaseInfo f43193e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.huawei.hms.framework.network.grs.e.a f43194f;

        C0151a(String str, Map<String, String> map, IQueryUrlsCallBack iQueryUrlsCallBack, Context context, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar) {
            this.f43189a = str;
            this.f43190b = map;
            this.f43191c = iQueryUrlsCallBack;
            this.f43192d = context;
            this.f43193e = grsBaseInfo;
            this.f43194f = aVar;
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a() {
            Map<String, String> map = this.f43190b;
            if (map != null && !map.isEmpty()) {
                Logger.i(a.f43184e, "get expired cache localUrls");
                this.f43191c.onCallBackSuccess(this.f43190b);
            } else {
                if (this.f43190b != null) {
                    this.f43191c.onCallBackFail(-3);
                    return;
                }
                Logger.i(a.f43184e, "access local config for return a domain.");
                this.f43191c.onCallBackSuccess(com.huawei.hms.framework.network.grs.f.b.a(this.f43192d.getPackageName(), this.f43193e).a(this.f43192d, this.f43194f, this.f43193e, this.f43189a, true));
            }
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a(com.huawei.hms.framework.network.grs.g.d dVar) {
            Map<String, String> mapA = a.a(dVar.j(), this.f43189a);
            if (mapA.isEmpty()) {
                Map<String, String> map = this.f43190b;
                if (map != null && !map.isEmpty()) {
                    Logger.i(a.f43184e, "get expired cache localUrls");
                    this.f43191c.onCallBackSuccess(this.f43190b);
                    return;
                } else if (this.f43190b != null) {
                    this.f43191c.onCallBackFail(-5);
                    return;
                } else {
                    Logger.i(a.f43184e, "access local config for return a domain.");
                    mapA = com.huawei.hms.framework.network.grs.f.b.a(this.f43192d.getPackageName(), this.f43193e).a(this.f43192d, this.f43194f, this.f43193e, this.f43189a, true);
                }
            } else {
                Logger.i(a.f43184e, "get url is from remote server");
            }
            this.f43191c.onCallBackSuccess(mapA);
        }
    }

    private static class b implements com.huawei.hms.framework.network.grs.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f43195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f43196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        IQueryUrlCallBack f43197c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f43198d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Context f43199e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        GrsBaseInfo f43200f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.huawei.hms.framework.network.grs.e.a f43201g;

        b(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, String str3, Context context, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar) {
            this.f43195a = str;
            this.f43196b = str2;
            this.f43197c = iQueryUrlCallBack;
            this.f43198d = str3;
            this.f43199e = context;
            this.f43200f = grsBaseInfo;
            this.f43201g = aVar;
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a() {
            if (!TextUtils.isEmpty(this.f43198d)) {
                Logger.i(a.f43184e, "get expired cache localUrl");
                this.f43197c.onCallBackSuccess(this.f43198d);
            } else {
                if (!TextUtils.isEmpty(this.f43198d)) {
                    this.f43197c.onCallBackFail(-3);
                    return;
                }
                Logger.i(a.f43184e, "access local config for return a domain.");
                this.f43197c.onCallBackSuccess(com.huawei.hms.framework.network.grs.f.b.a(this.f43199e.getPackageName(), this.f43200f).a(this.f43199e, this.f43201g, this.f43200f, this.f43195a, this.f43196b, true));
            }
        }

        @Override // com.huawei.hms.framework.network.grs.b
        public void a(com.huawei.hms.framework.network.grs.g.d dVar) {
            String strA;
            IQueryUrlCallBack iQueryUrlCallBack;
            Map<String, String> mapA = a.a(dVar.j(), this.f43195a);
            if (mapA.containsKey(this.f43196b)) {
                Logger.i(a.f43184e, "get url is from remote server");
                iQueryUrlCallBack = this.f43197c;
                strA = mapA.get(this.f43196b);
            } else if (!TextUtils.isEmpty(this.f43198d)) {
                Logger.i(a.f43184e, "get expired cache localUrl");
                this.f43197c.onCallBackSuccess(this.f43198d);
                return;
            } else if (!TextUtils.isEmpty(this.f43198d)) {
                this.f43197c.onCallBackFail(-5);
                return;
            } else {
                Logger.i(a.f43184e, "access local config for return a domain.");
                strA = com.huawei.hms.framework.network.grs.f.b.a(this.f43199e.getPackageName(), this.f43200f).a(this.f43199e, this.f43201g, this.f43200f, this.f43195a, this.f43196b, true);
                iQueryUrlCallBack = this.f43197c;
            }
            iQueryUrlCallBack.onCallBackSuccess(strA);
        }
    }

    public a(GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.a aVar, h hVar, com.huawei.hms.framework.network.grs.e.c cVar) {
        this.f43185a = grsBaseInfo;
        this.f43186b = aVar;
        this.f43187c = hVar;
        this.f43188d = cVar;
    }

    public static CountryCodeBean a(Context context, boolean z6) {
        return new CountryCodeBean(context, z6);
    }

    public String a(Context context, String str) {
        com.huawei.hms.framework.network.grs.g.d dVarA = this.f43187c.a(new com.huawei.hms.framework.network.grs.g.k.c(this.f43185a, context), str, this.f43188d);
        if (dVarA == null) {
            return "";
        }
        return dVarA.m() ? this.f43186b.a().a(this.f43185a.getGrsParasKey(true, true, context), "") : dVarA.j();
    }

    public String a(String str, String str2, Context context) {
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        String strA = a(str, bVar, context).get(str2);
        if (bVar.a() && !TextUtils.isEmpty(strA)) {
            Logger.i(f43184e, "get unexpired cache localUrl: %s", StringUtils.anonymizeMessage(strA));
            com.huawei.hms.framework.network.grs.f.b.a(context, this.f43185a);
            return strA;
        }
        String str3 = a(a(context, str), str).get(str2);
        if (!TextUtils.isEmpty(str3)) {
            Logger.i(f43184e, "get url is from remote server");
            com.huawei.hms.framework.network.grs.f.b.a(context, this.f43185a);
            return str3;
        }
        if (TextUtils.isEmpty(strA)) {
            Logger.i(f43184e, "access local config for return a domain.");
            strA = com.huawei.hms.framework.network.grs.f.b.a(context.getPackageName(), this.f43185a).a(context, this.f43186b, this.f43185a, str, str2, true);
        } else {
            Logger.i(f43184e, "get expired cache localUrl");
        }
        Logger.i(f43184e, "synGetGrsUrl: %s", StringUtils.anonymizeMessage(strA));
        return strA;
    }

    public static Map<String, Map<String, String>> a(String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        if (TextUtils.isEmpty(str)) {
            Logger.v(f43184e, "isSpExpire jsonValue is null.");
            return concurrentHashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                if (!TextUtils.isEmpty(next)) {
                    concurrentHashMap.put(next, a(jSONObject2));
                }
            }
            return concurrentHashMap;
        } catch (JSONException e7) {
            Logger.w(f43184e, "getServicesUrlsMap occur a JSONException: %s", StringUtils.anonymizeMessage(e7.getMessage()));
            return concurrentHashMap;
        }
    }

    public Map<String, String> a(String str, Context context) {
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        Map<String, String> mapA = a(str, bVar, context);
        if (bVar.a() && !mapA.isEmpty()) {
            Logger.i(f43184e, "get unexpired cache localUrls: %s", StringUtils.anonymizeMessage(new JSONObject(mapA).toString()));
            com.huawei.hms.framework.network.grs.f.b.a(context, this.f43185a);
            return mapA;
        }
        Map<String, String> mapA2 = a(a(context, str), str);
        if (!mapA2.isEmpty()) {
            Logger.i(f43184e, "get url is from remote server");
            com.huawei.hms.framework.network.grs.f.b.a(context, this.f43185a);
            return mapA2;
        }
        if (mapA.isEmpty()) {
            Logger.i(f43184e, "access local config for return a domain.");
            mapA = com.huawei.hms.framework.network.grs.f.b.a(context.getPackageName(), this.f43185a).a(context, this.f43186b, this.f43185a, str, true);
        } else {
            Logger.i(f43184e, "get expired cache localUrls");
        }
        String str2 = f43184e;
        Object[] objArr = new Object[1];
        objArr[0] = StringUtils.anonymizeMessage(mapA != null ? new JSONObject(mapA).toString() : "");
        Logger.i(str2, "synGetGrsUrls: %s", objArr);
        return mapA;
    }

    private Map<String, String> a(String str, com.huawei.hms.framework.network.grs.e.b bVar, Context context) {
        Map<String, String> mapA = this.f43186b.a(this.f43185a, str, bVar, context);
        if (mapA == null || mapA.isEmpty()) {
            Map<String, String> mapA2 = com.huawei.hms.framework.network.grs.f.b.a(context.getPackageName(), this.f43185a).a(context, this.f43186b, this.f43185a, str, false);
            return mapA2 != null ? mapA2 : new HashMap();
        }
        com.huawei.hms.framework.network.grs.f.b.a(context, this.f43185a);
        return mapA;
    }

    public static Map<String, String> a(String str, String str2) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            Logger.w(f43184e, "isSpExpire jsonValue from server is null.");
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has(str2) ? jSONObject.getJSONObject(str2) : null;
            if (jSONObject2 == null) {
                Logger.w(f43184e, "getServiceNameUrls: paser null from server json data by {%s}.", str2);
                return map;
            }
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject2.get(next).toString());
            }
            return map;
        } catch (JSONException e7) {
            Logger.w(f43184e, "Method{getServiceNameUrls} query url from SP occur an JSONException: %s", StringUtils.anonymizeMessage(e7.getMessage()));
            return map;
        }
    }

    public static Map<String, String> a(JSONObject jSONObject) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.get(next).toString();
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                    concurrentHashMap.put(next, string);
                }
            }
            return concurrentHashMap;
        } catch (JSONException e7) {
            Logger.w(f43184e, "getServiceUrls occur a JSONException: %s", StringUtils.anonymizeMessage(e7.getMessage()));
            return concurrentHashMap;
        }
    }

    public void a(String str, IQueryUrlsCallBack iQueryUrlsCallBack, Context context) {
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        Map<String, String> mapA = a(str, bVar, context);
        if (!bVar.a()) {
            this.f43187c.a(new com.huawei.hms.framework.network.grs.g.k.c(this.f43185a, context), new C0151a(str, mapA, iQueryUrlsCallBack, context, this.f43185a, this.f43186b), str, this.f43188d);
            return;
        }
        String str2 = f43184e;
        Logger.i(str2, "get unexpired cache localUrls");
        if (mapA.isEmpty()) {
            iQueryUrlsCallBack.onCallBackFail(-5);
            return;
        }
        com.huawei.hms.framework.network.grs.f.b.a(context, this.f43185a);
        Logger.i(str2, "ayncGetGrsUrls: %s", StringUtils.anonymizeMessage(new JSONObject(mapA).toString()));
        iQueryUrlsCallBack.onCallBackSuccess(mapA);
    }

    public void a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, Context context) {
        com.huawei.hms.framework.network.grs.e.b bVar = new com.huawei.hms.framework.network.grs.e.b();
        String str3 = a(str, bVar, context).get(str2);
        if (!bVar.a()) {
            this.f43187c.a(new com.huawei.hms.framework.network.grs.g.k.c(this.f43185a, context), new b(str, str2, iQueryUrlCallBack, str3, context, this.f43185a, this.f43186b), str, this.f43188d);
            return;
        }
        String str4 = f43184e;
        Logger.i(str4, "get unexpired cache localUrl");
        if (TextUtils.isEmpty(str3)) {
            iQueryUrlCallBack.onCallBackFail(-5);
            return;
        }
        com.huawei.hms.framework.network.grs.f.b.a(context, this.f43185a);
        Logger.i(str4, "ayncGetGrsUrl: %s", StringUtils.anonymizeMessage(str3));
        iQueryUrlCallBack.onCallBackSuccess(str3);
    }
}
