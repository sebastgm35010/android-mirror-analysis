package net.easyconn.carman.sdk_communication;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.api.directions.v5.models.BannerComponents;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f57126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f57127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f57128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f57129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f57130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f57131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f57132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f57133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f57134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f57135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f57136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f57137l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f57138m;

    public JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sid", this.f57126a);
            jSONObject.put("vc", this.f57127b);
            jSONObject.put("vcDesc", this.f57128c);
            jSONObject.put("vcTitle", this.f57129d);
            jSONObject.put("vcDetail", this.f57130e);
            jSONObject.put("isFullDist", this.f57131f);
            jSONObject.put("name", this.f57132g);
            jSONObject.put("size", this.f57133h);
            jSONObject.put(WiseOpenHianalyticsData.UNION_PACKAGE, this.f57134i);
            jSONObject.put(BannerComponents.ICON, this.f57135j);
            jSONObject.put("md5", this.f57136k);
            jSONObject.put("createTime", this.f57137l);
            jSONObject.put("modifyTime", this.f57138m);
            return jSONObject;
        } catch (JSONException e7) {
            L.e("OtaUpdateData", e7);
            return null;
        }
    }

    public void b(String str) {
        this.f57137l = str;
    }

    public void c(String str) {
        this.f57135j = str;
    }

    public void d(int i7) {
        this.f57131f = i7;
    }

    public void e(String str) {
        this.f57136k = str;
    }

    public void f(String str) {
        this.f57138m = str;
    }

    public void g(String str) {
        this.f57132g = str;
    }

    public void h(String str) {
        this.f57134i = str;
    }

    public void i(String str) {
        this.f57126a = str;
    }

    public void j(long j7) {
        this.f57133h = j7;
    }

    public void k(int i7) {
        this.f57127b = i7;
    }

    public void l(String str) {
        this.f57128c = str;
    }

    public void m(String str) {
        this.f57130e = str;
    }

    public void n(String str) {
        this.f57129d = str;
    }
}
