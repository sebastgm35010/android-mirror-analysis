package com.umeng.analytics.pro;

import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class ar implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f45956a = "https://ucc.umeng.com/v2/inn/fetch";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f45957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f45959d;

    public ar(String str, JSONObject jSONObject, String str2) {
        this.f45957b = str;
        this.f45958c = jSONObject.toString();
        this.f45959d = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = null;
        try {
            byte[] bArrA = ap.a(this.f45957b, this.f45958c);
            if (bArrA != null) {
                JSONObject jSONObject2 = new JSONObject(new String(bArrA));
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("sourceIucc", this.f45959d);
                    jSONObject3.put("config", jSONObject2);
                } catch (Throwable unused) {
                }
                jSONObject = jSONObject3;
            }
        } catch (Throwable unused2) {
        }
        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 102, com.umeng.ccg.d.a(), jSONObject);
    }
}
