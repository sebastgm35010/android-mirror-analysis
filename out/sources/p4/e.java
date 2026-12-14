package p4;

import android.R;
import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.utils.L;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class e extends t0 {
    public e(q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return R.dimen.action_bar_button_max_width;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        L.d("ECP_C2P_GET_PAGE_ICON", "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("page");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    int[] iArr = new int[jSONArrayOptJSONArray.length()];
                    for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                        iArr[i7] = jSONArrayOptJSONArray.optInt(i7);
                    }
                    this.f57083g.C(iArr);
                }
            } catch (JSONException e7) {
                e7.printStackTrace();
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
