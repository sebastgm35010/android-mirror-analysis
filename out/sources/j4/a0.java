package j4;

import android.content.Context;
import android.text.TextUtils;
import java.util.Calendar;
import java.util.TimeZone;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class a0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f48442a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f48443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f48444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f48445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f48446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f48447e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f48448f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f48449g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f48450h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f48451i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f48452j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f48453k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f48454l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f48455m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f48456n;

        public int a() {
            return this.f48448f;
        }

        public int b() {
            return this.f48447e;
        }

        public int c() {
            return this.f48446d;
        }

        public int d() {
            return this.f48445c;
        }

        public String e() {
            return this.f48444b;
        }

        public int f() {
            return this.f48453k;
        }

        public int g() {
            return this.f48454l;
        }

        public String h() {
            return this.f48456n;
        }

        public int i() {
            return this.f48449g;
        }

        public String j() {
            return this.f48450h;
        }

        public int k() {
            return this.f48451i;
        }

        public int l() {
            return this.f48452j;
        }

        public int m() {
            return this.f48455m ? 1 : 2;
        }

        public int n() {
            return this.f48443a;
        }

        public boolean o() {
            return (TextUtils.isEmpty(this.f48444b) && this.f48445c == 0 && this.f48446d == 0 && this.f48447e == 0 && this.f48448f == 0 && this.f48449g == 0 && TextUtils.isEmpty(this.f48450h) && this.f48451i == 0 && this.f48452j == 0 && this.f48453k == 0 && this.f48454l == 0) ? false : true;
        }

        public void p(int i7) {
            this.f48453k = i7;
        }

        public void q(int i7) {
            this.f48454l = i7;
        }

        public void r(int i7) {
            this.f48449g = i7;
        }

        public void s(String str) {
            this.f48450h = str;
        }

        public void t(int i7) {
            this.f48451i = i7;
        }

        public void u(int i7) {
            this.f48443a = i7;
        }
    }

    public a0(Context context) {
        super(context);
    }

    public boolean a() {
        a aVar = this.f48442a;
        return aVar != null && aVar.o();
    }

    public void b(a aVar) {
        this.f48442a = aVar;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131344;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", this.f48442a.n());
            jSONObject.put("currentRoad", this.f48442a.e());
            jSONObject.put("carDirection", this.f48442a.d());
            jSONObject.put("cameraType", this.f48442a.c());
            jSONObject.put("cameraSpeed", this.f48442a.b());
            jSONObject.put("cameraDistance", this.f48442a.a());
            jSONObject.put("naviIcon", this.f48442a.i());
            jSONObject.put("nextRoad", this.f48442a.j());
            jSONObject.put("roadRemainingDistance", this.f48442a.k());
            jSONObject.put("roadRemainingTime", this.f48442a.l());
            jSONObject.put("destinationRemainingDistance", this.f48442a.f());
            jSONObject.put("destinationRemainingTime", this.f48442a.g());
            TimeZone timeZone = TimeZone.getDefault();
            jSONObject.put("arriveTimeZone", timeZone.getID());
            Calendar calendar = Calendar.getInstance(timeZone);
            int iG = this.f48442a.g();
            if (iG > 0) {
                calendar.add(13, iG);
            }
            jSONObject.put("arriveTime", calendar.getTimeInMillis());
            jSONObject.put("signalIntensity", this.f48442a.m());
            jSONObject.put("naviDestination", this.f48442a.h());
        } catch (JSONException e7) {
            L.e("ECP_P2C_PHONE_HUDINFO", e7);
        }
        L.d("ECP_P2C_PHONE_HUDINFO", jSONObject.toString());
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
