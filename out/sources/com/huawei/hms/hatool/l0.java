package com.huawei.hms.hatool;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class l0 implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f43435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f43437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<q> f43438d;

    public l0(List<q> list, String str, String str2, String str3) {
        this.f43435a = str;
        this.f43436b = str2;
        this.f43437c = str3;
        this.f43438d = list;
    }

    public final void a() {
        g0.a(b.i(), "backup_event", u0.a(this.f43435a, this.f43437c, this.f43436b));
    }

    @Override // java.lang.Runnable
    public void run() {
        List<q> list = this.f43438d;
        if (list == null || list.size() == 0) {
            y.d("hmsSdk", "failed events is empty");
            return;
        }
        if (q0.a(b.i(), "cached_v2_1", b.k() * 1048576)) {
            y.e("hmsSdk", "The cacheFile is full,Can not writing data! reqID:" + this.f43436b);
            return;
        }
        String strA = u0.a(this.f43435a, this.f43437c);
        List<q> list2 = w.b(b.i(), "cached_v2_1", strA).get(strA);
        if (list2 != null && list2.size() != 0) {
            this.f43438d.addAll(list2);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<q> it = this.f43438d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().d());
            } catch (JSONException unused) {
                y.e("hmsSdk", "event to json error");
            }
        }
        String string = jSONArray.toString();
        if (string.length() > b.h() * 1048576) {
            y.e("hmsSdk", "this failed data is too long,can not writing it");
            this.f43438d = null;
            return;
        }
        y.d("hmsSdk", "data send failed, write to cache file...reqID:" + this.f43436b);
        g0.b(b.i(), "cached_v2_1", strA, string);
        a();
    }
}
