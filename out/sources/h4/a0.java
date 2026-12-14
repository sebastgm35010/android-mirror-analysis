package h4;

import com.google.android.exoplayer2.audio.AacUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import net.easyconn.carman.a2;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class a0 extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f47820i = "ECP_C2P_MICRECORD_DATA";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f47821j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static a2 f47822k = new a2(524288);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f47823h;

    public a0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
        this.f47823h = AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
    }

    public static void h(byte[] bArr, int i7, String str) {
        if (bArr == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(FileStorageManager.getRecordDir(), str + ".raw"), true);
            try {
                fileOutputStream.write(bArr, 0, i7);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e7) {
            L.e(f47820i, e7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 65632;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    protected int g() {
        byte[] bArrC = this.f57079c.c();
        if (bArrC != null) {
            if (f2.b.e().I()) {
                h(bArrC, this.f57079c.d(), "car_mic_record");
            }
            ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().M();
            if (ecp_c2p_client_infoM != null) {
                ecp_c2p_client_infoM.G();
            }
            byte[] bArr = new byte[this.f57079c.d()];
            System.arraycopy(bArrC, 0, bArr, 0, this.f57079c.d());
            net.easyconn.carman.sdk.f.j().q(bArr);
        }
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return f47820i + "-> length:" + this.f57079c.d();
    }

    public void i() {
    }
}
