package h4;

import android.content.Context;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes8.dex */
public class o extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f47848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f47849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.z f47850j;

    public o(net.easyconn.carman.sdk_communication.z zVar, net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
        this.f47850j = zVar;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public final int a() {
        return 67072;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public void e(Context context, net.easyconn.carman.sdk_communication.i iVar, OutputStream outputStream) {
        super.e(context, iVar, outputStream);
        net.easyconn.carman.sdk_communication.j jVar = new net.easyconn.carman.sdk_communication.j(this.f57079c.c());
        this.f47848h = jVar.c();
        this.f47849i = jVar.a();
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public final int g() {
        this.f47850j.i().g(this);
        return 0;
    }

    public o h() {
        o oVar = new o(this.f47850j, this.f57083g);
        if (this.f57079c != null) {
            net.easyconn.carman.sdk_communication.i iVar = new net.easyconn.carman.sdk_communication.i();
            oVar.f57079c = iVar;
            this.f57079c.b(iVar);
            net.easyconn.carman.sdk_communication.j jVar = new net.easyconn.carman.sdk_communication.j(oVar.f57079c.c());
            oVar.f47848h = jVar.c();
            oVar.f47849i = jVar.a();
        }
        if (this.f57080d != null) {
            net.easyconn.carman.sdk_communication.i iVar2 = new net.easyconn.carman.sdk_communication.i();
            oVar.f57080d = iVar2;
            this.f57080d.b(iVar2);
        }
        return oVar;
    }

    public byte[] i() {
        byte[] bArr;
        byte[] bArrC;
        net.easyconn.carman.sdk_communication.i iVar = this.f57079c;
        if (iVar == null || (bArrC = iVar.c()) == null || bArrC.length <= 16) {
            bArr = null;
        } else {
            int length = bArrC.length - 16;
            bArr = new byte[length];
            System.arraycopy(bArrC, 16, bArr, 0, length);
        }
        return bArr == null ? new byte[0] : bArr;
    }

    public String j() {
        net.easyconn.carman.sdk_communication.i iVar = this.f57079c;
        return (iVar == null || iVar.d() <= 16) ? "" : new String(this.f57079c.c(), 16, this.f57079c.d() - 16, Charset.defaultCharset());
    }

    public int k() {
        return this.f47849i;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return super.toString() + " subCmd :0x" + Integer.toHexString(this.f47849i) + ",requestReq:" + this.f47848h;
    }
}
