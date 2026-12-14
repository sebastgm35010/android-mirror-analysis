package j4;

import android.content.Context;
import net.easyconn.carman.sdk_communication.x0;

/* JADX INFO: loaded from: classes8.dex */
public class o extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.j f48517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.p f48518b;

    public o(Context context, byte[] bArr) {
        super(context);
        byte[] bArr2 = new byte[bArr != null ? bArr.length + 16 : 16];
        this.mCmdBaseReq.j(bArr2);
        if (bArr != null) {
            System.arraycopy(bArr, 0, bArr2, 16, bArr.length);
        }
        this.f48517a = new net.easyconn.carman.sdk_communication.j(bArr2);
    }

    public int a() {
        return this.f48517a.c();
    }

    public int b() {
        return this.f48517a.a();
    }

    public void c(net.easyconn.carman.sdk_communication.p pVar) {
        this.f48518b = pVar;
    }

    public void d(int i7) {
        this.f48517a.e(i7);
    }

    public void e(int i7) {
        this.f48517a.d(i7);
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public final int getCMD() {
        return 131824;
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public void onError(Throwable th) {
        super.onError(th);
        net.easyconn.carman.sdk_communication.p pVar = this.f48518b;
        if (pVar != null) {
            pVar.onError(th);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public void onRemove() {
        super.onRemove();
        net.easyconn.carman.sdk_communication.p pVar = this.f48518b;
        if (pVar != null) {
            pVar.onRemove();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public String toString() {
        return super.toString() + " subCmd :0x" + Integer.toHexString(this.f48517a.a()) + ",requestReq:" + this.f48517a.c();
    }

    @Override // net.easyconn.carman.sdk_communication.x0
    public void unsupported() {
        super.unsupported();
        net.easyconn.carman.sdk_communication.p pVar = this.f48518b;
        if (pVar != null) {
            pVar.b();
        }
    }
}
