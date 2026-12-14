package j4;

import android.content.Context;
import android.media.AudioManager;
import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.google.android.exoplayer2.util.MimeTypes;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class g extends x0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f48489d = "ECP_P2C_AUDIO_SET_VOLUME";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AudioManager f48490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.l f48491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48492c;

    public g(Context context) {
        super(context);
        this.f48490a = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
    }

    public void a(net.easyconn.carman.sdk_communication.l lVar) {
        this.f48491b = lVar;
    }

    public void b(float f7) {
        this.f48492c = (int) (f7 * 100.0f);
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 131232;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        JSONObject jSONObject = new JSONObject();
        try {
            int i7 = this.f48492c;
            AudioManager audioManager = this.f48490a;
            if (audioManager != null && this.f48491b == net.easyconn.carman.sdk_communication.l.ECP_AUDIO_TYPE_MUSIC) {
                int streamVolume = audioManager.getStreamVolume(3);
                int streamMaxVolume = this.f48490a.getStreamMaxVolume(3);
                if (streamMaxVolume != 0) {
                    i7 = (int) ((((double) i7) * ((double) streamVolume)) / ((double) streamMaxVolume));
                }
            }
            jSONObject.put("type", this.f48491b.f());
            jSONObject.put(MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, i7);
        } catch (JSONException e7) {
            L.e(f48489d, e7);
        }
        this.mCmdBaseReq.j(jSONObject.toString().getBytes());
        return 0;
    }
}
