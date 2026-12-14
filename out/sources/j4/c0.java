package j4;

import android.content.Context;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.sdk_communication.x0;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class c0 extends x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f48473b = "ECP_P2C_SCREEN_EVENT";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f48474a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        short f48475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        short f48476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        short f48477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        short f48478d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        short f48479e;

        public a(short s6, int i7, int i8, int i9, int i10) {
            this.f48475a = s6;
            this.f48476b = (short) i7;
            this.f48477c = (short) i8;
            this.f48478d = (short) i9;
            this.f48479e = (short) i10;
        }

        public String toString() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("eventType", (int) this.f48475a);
                jSONObject.put("pointX", (int) this.f48476b);
                jSONObject.put("pointY", (int) this.f48477c);
                jSONObject.put("slot", (int) this.f48478d);
                jSONObject.put("keyValue", (int) this.f48479e);
            } catch (JSONException e7) {
                L.e(c0.f48473b, e7);
            }
            return jSONObject.toString();
        }
    }

    public c0(Context context) {
        super(context);
        this.f48474a = new ArrayList();
    }

    public void a(a aVar) {
        this.f48474a.add(aVar);
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public int getCMD() {
        return 1610612816;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    protected int preRequest() {
        int size = this.f48474a.size();
        if (size <= 0) {
            return 0;
        }
        byte[] bArr = new byte[size * 10];
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        for (a aVar : this.f48474a) {
            byteBufferOrder.putShort(aVar.f48475a);
            byteBufferOrder.putShort(aVar.f48476b);
            byteBufferOrder.putShort(aVar.f48477c);
            byteBufferOrder.putShort(aVar.f48478d);
            byteBufferOrder.putShort(aVar.f48479e);
        }
        this.mCmdBaseReq.j(bArr);
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return super.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f48474a;
    }
}
