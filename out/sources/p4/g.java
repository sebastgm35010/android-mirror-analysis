package p4;

import android.R;
import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class g extends t0 {
    public g(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.dimen.action_bar_default_height_material;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d(this.f57077a, "receive:" + str);
        if (str.length() > 0) {
            try {
                this.f57083g.o0(new JSONObject(str).optInt("page"));
            } catch (JSONException e7) {
                e7.printStackTrace();
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
