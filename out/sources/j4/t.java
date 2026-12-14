package j4;

import android.content.Context;
import java.nio.charset.Charset;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class t extends x0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f48528g = "ECP_P2C_INPUT_START";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f48529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f48531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f48533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f48534f;

    public t(Context context) {
        super(context);
        this.f48531c = "";
        this.f48532d = 1;
        this.f48533e = 3;
        this.f48534f = 1024;
    }

    public String a() {
        return this.f48531c;
    }

    public void b(int i7) {
        this.f48530b = i7;
    }

    public void c(int i7) {
        this.f48529a = i7;
    }

    public void d(int i7) {
        if (i7 == 0) {
            this.f48534f = 1024;
        } else {
            this.f48534f = i7;
        }
    }

    public void e(String str) {
        this.f48531c = str;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131776;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inputType", this.f48529a);
            jSONObject.put("imeOptions", this.f48530b);
            jSONObject.put("rawText", this.f48531c);
            jSONObject.put("minLines", this.f48532d);
            jSONObject.put("maxLines", this.f48533e);
            jSONObject.put("maxLength", this.f48534f);
        } catch (JSONException e7) {
            L.e(f48528g, e7);
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return super.toString() + new String(this.mCmdBaseReq.c(), 0, this.mCmdBaseReq.d(), Charset.defaultCharset());
    }
}
