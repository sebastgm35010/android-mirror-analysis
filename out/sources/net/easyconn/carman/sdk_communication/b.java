package net.easyconn.carman.sdk_communication;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Protocol.ReqBase f56890a = new Protocol.ReqBase();

    public static boolean m(String str) {
        return Protocol.DEFAULT_HOST.equals(str);
    }

    public String a() {
        return "ISocket";
    }

    public abstract void b();

    public abstract String c();

    public abstract InetAddress d();

    public abstract InputStream e();

    public abstract InetAddress f();

    public abstract OutputStream g();

    public abstract int h();

    public abstract m5.f i();

    public abstract Object j();

    public abstract boolean k();

    public abstract boolean l(b bVar);

    public int n(byte[] bArr, int i7, int i8) {
        int i9 = 0;
        try {
            try {
                InputStream inputStreamE = e();
                int i10 = 0;
                while (i8 > 0) {
                    try {
                        i10 = inputStreamE.read(bArr, i7, i8);
                        if (i10 <= 0) {
                            break;
                        }
                        i8 -= i10;
                        i7 += i10;
                    } catch (SocketTimeoutException e7) {
                        e = e7;
                        i9 = i10;
                        L.e(a(), this + " read SocketTimeoutException: " + e.getMessage() + " remainLen: " + i8 + " count: " + i9);
                        return -2;
                    }
                }
                if (i10 == -1) {
                    L.e(a(), this + " read count -1");
                    return -3;
                }
                if (i8 == 0) {
                    return 0;
                }
                L.e(a(), this + " read remainLen: " + i8 + " error");
                return -5;
            } catch (SocketTimeoutException e8) {
                e = e8;
            }
        } catch (Exception e9) {
            L.e(a(), e9);
            return -3;
        }
    }

    public int o(byte[] bArr, byte[] bArr2) {
        try {
            OutputStream outputStreamG = g();
            outputStreamG.write(bArr);
            if (bArr2 != null) {
                outputStreamG.write(bArr2);
            }
            outputStreamG.flush();
            return 0;
        } catch (IOException e7) {
            L.e(a(), e7);
            return -3;
        }
    }

    public boolean p(String str, short s6, byte[] bArr) {
        short length = bArr != null ? (short) bArr.length : (short) 0;
        Protocol.ReqBase reqBase = this.f56890a;
        reqBase.setCmdType(s6);
        reqBase.setCmdLength(length);
        reqBase.setCmdToken(0);
        byte[] byteArray = reqBase.toByteArray();
        L.v(str, "send    >>>>>>>>>>>>   cmd " + String.format("0x%04X", Short.valueOf(s6)) + " body length:0x" + Integer.toHexString(length));
        return o(byteArray, bArr) == 0;
    }

    public abstract void q(boolean z6);

    public abstract void r(int i7);

    public abstract void s(boolean z6);
}
