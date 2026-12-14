package i4;

import android.R;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class d extends t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f47958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f47959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f47960j;

    public d(q qVar) {
        super(qVar);
        this.f47960j = a.UNKNOWN;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.color.tertiary_text_dark;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        if (this.f57079c.c() != null && this.f57079c.d() > 0) {
            this.f47958h = new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        }
        String str = this.f47958h;
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(this.f47958h);
                try {
                    this.f47960j = a.a(jSONObject.optInt("project_type"));
                    this.f47959i = jSONObject.optInt("protocol_ver");
                    this.f57083g.R(this);
                } catch (IllegalArgumentException e7) {
                    L.e(this.f57077a, e7);
                    this.f57082f = e7;
                    return C.RATE_UNSET_INT;
                }
            } catch (JSONException e8) {
                L.e(this.f57077a, e8);
                this.f57082f = e8;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return super.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f47958h;
    }
}
