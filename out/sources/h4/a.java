package h4;

import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class a extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f47819h;

    public a(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66688;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        net.easyconn.carman.sdk_communication.l lVarA;
        this.f47819h = "";
        if (this.f57079c.c() != null && this.f57079c.d() > 0) {
            this.f47819h = new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        }
        if (!this.f47819h.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(this.f47819h);
                if (jSONObject.has("type") && (lVarA = net.easyconn.carman.sdk_communication.l.a(jSONObject.getInt("type"))) != null) {
                    this.f57083g.K(lVarA);
                }
            } catch (JSONException e7) {
                L.e(this.f57077a, e7);
            }
        }
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return "receive " + super.toString() + "\n" + this.f47819h;
    }
}
