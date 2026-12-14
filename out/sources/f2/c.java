package f2;

import net.easyconn.carman.utils.Base64Encoder;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f47470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f47472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f47473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f47474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f47475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f47476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f47477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f47478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f47479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f47480k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f47481l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f47482m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f47483n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f47484o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f47485p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f47486q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f47487r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f47488s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f47489t;

    public c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f47470a = jSONObject.optInt("type");
            this.f47471b = jSONObject.optString("url");
            this.f47472c = jSONObject.optString("url_kymco");
            this.f47473d = jSONObject.optString("url_kymco_tsp");
            this.f47474e = jSONObject.optString("url_talkie_api");
            this.f47475f = jSONObject.optString("url_talkie");
            this.f47476g = jSONObject.optString("url_hitalkie");
            this.f47477h = jSONObject.optString("url_h5_talkie");
            this.f47478i = jSONObject.optString("url_h5");
            this.f47479j = jSONObject.optString("url_cms");
            this.f47480k = jSONObject.optString("url_ota");
            this.f47481l = jSONObject.optString("url_page");
            this.f47482m = jSONObject.optString("url_pay");
            this.f47483n = jSONObject.optString("url_xmly_redirect");
            this.f47484o = jSONObject.optString("url_help");
            this.f47485p = jSONObject.optString("url_japi");
            this.f47486q = jSONObject.optString("url_jpsn");
            this.f47487r = jSONObject.optString("url_mapbox");
            this.f47488s = jSONObject.optString("url_activate");
            this.f47489t = jSONObject.optString("url_free_activate");
        } catch (JSONException e7) {
            throw new RuntimeException(e7);
        }
    }

    public d a() {
        return d.a(this.f47470a);
    }

    public String b() {
        Base64Encoder.aesEncode = true;
        return this.f47471b;
    }

    public String c() {
        return this.f47488s;
    }

    public String d() {
        return this.f47489t;
    }

    public String e() {
        return this.f47478i;
    }

    public String f() {
        return this.f47484o;
    }

    public String g() {
        Base64Encoder.aesEncode = true;
        return this.f47472c;
    }

    public String h() {
        Base64Encoder.aesEncode = true;
        return this.f47480k;
    }

    public String i() {
        Base64Encoder.aesEncode = true;
        return this.f47481l;
    }

    public String j() {
        Base64Encoder.aesEncode = true;
        return this.f47483n;
    }

    public String k() {
        return this.f47485p;
    }

    public String l() {
        return this.f47486q;
    }

    public String toString() {
        return a().toString();
    }
}
