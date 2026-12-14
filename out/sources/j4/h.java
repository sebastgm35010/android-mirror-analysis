package j4;

import android.content.Context;
import com.google.android.exoplayer2.audio.AacUtil;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class h extends x0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f48493g = "ECP_P2C_AUDIO_START";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static h f48494h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f48495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f48499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.l f48500f;

    public h(Context context) {
        super(context);
        this.f48495a = AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
        this.f48496b = 4;
        this.f48497c = 2;
        this.f48499e = 500;
    }

    public static int a(int i7) throws Exception {
        if (i7 == 4) {
            return 1;
        }
        if (i7 == 12) {
            return 2;
        }
        throw new Exception("unsupport channel config:" + i7);
    }

    private h b() {
        h hVar = new h(this.mContext);
        hVar.f48500f = this.f48500f;
        hVar.f48497c = this.f48497c;
        hVar.f48498d = this.f48498d;
        hVar.f48499e = this.f48499e;
        hVar.f48496b = this.f48496b;
        hVar.f48495a = this.f48495a;
        if (this.mCmdBaseReq != null) {
            net.easyconn.carman.sdk_communication.i iVar = new net.easyconn.carman.sdk_communication.i();
            hVar.mCmdBaseReq = iVar;
            this.mCmdBaseReq.b(iVar);
        }
        if (this.mCmdResp != null) {
            net.easyconn.carman.sdk_communication.i iVar2 = new net.easyconn.carman.sdk_communication.i();
            hVar.mCmdResp = iVar2;
            this.mCmdResp.b(iVar2);
        }
        return hVar;
    }

    public void c(int i7) {
        this.f48497c = i7;
    }

    public void d(net.easyconn.carman.sdk_communication.l lVar) {
        this.f48500f = lVar;
    }

    public void e(int i7) {
        this.f48498d = i7;
    }

    public void f(int i7) {
        this.f48499e = i7;
    }

    public void g(int i7) {
        this.f48496b = i7;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131216;
    }

    public void h(int i7) {
        this.f48495a = i7;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f48500f.f());
        jSONObject.put("sampleRate", this.f48495a);
        jSONObject.put("channel", a(this.f48496b));
        jSONObject.put("format", net.easyconn.carman.sdk_communication.k.a(this.f48497c).val);
        jSONObject.put("maxDataSize", this.f48498d);
        jSONObject.put("cacheTime", this.f48499e);
        L.d(f48493g, "send:" + jSONObject);
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        if (this.f48500f != net.easyconn.carman.sdk_communication.l.ECP_AUDIO_TYPE_MUSIC) {
            return 0;
        }
        f48494h = b();
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return super.toString() + "send " + this.f48500f;
    }
}
