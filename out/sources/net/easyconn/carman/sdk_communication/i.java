package net.easyconn.carman.sdk_communication;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f56988g = "CmdBaseHead";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f56989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f56990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteBuffer f56992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected InputStream f56993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected OutputStream f56994f;

    public i() {
        byte[] bArr = new byte[16];
        this.f56989a = bArr;
        this.f56992d = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static boolean i(InputStream inputStream, int i7, byte[] bArr) throws IOException {
        int i8 = 0;
        while (i8 < i7) {
            int i9 = i7 - i8;
            if (i9 > 8192) {
                i9 = 8192;
            }
            int i10 = inputStream.read(bArr, i8, i9);
            if (i10 <= 0) {
                throw new IOException(inputStream + " readed " + i10);
            }
            i8 += i10;
        }
        return true;
    }

    public void a() {
        this.f56990b = null;
        this.f56991c = 0;
    }

    public void b(i iVar) {
        byte[] bArr;
        System.arraycopy(this.f56989a, 0, iVar.f56989a, 0, 16);
        if (d() <= 0 || (bArr = this.f56990b) == null) {
            return;
        }
        iVar.j(Arrays.copyOf(bArr, d()));
    }

    public byte[] c() {
        return this.f56990b;
    }

    public int d() {
        return this.f56991c;
    }

    public int e() {
        return this.f56992d.getInt(0);
    }

    int f() {
        return this.f56992d.getInt(4);
    }

    int g() {
        return this.f56992d.getInt(8);
    }

    public a1 h() {
        try {
            if (!i(this.f56993e, 16, this.f56989a)) {
                return a1.ReadHeadError;
            }
            if ((f() ^ e()) != g()) {
                return a1.MagicError;
            }
            int iF = f() - 16;
            this.f56991c = iF;
            if (iF < 0) {
                return a1.LengthError;
            }
            byte[] bArr = this.f56990b;
            if (bArr == null || bArr.length < iF) {
                this.f56990b = new byte[iF];
            }
            try {
                return !i(this.f56993e, iF, this.f56990b) ? a1.ReadDataError : a1.OK;
            } catch (IOException e7) {
                L.e(f56988g, e7);
                return a1.ReadDataError;
            }
        } catch (SocketTimeoutException unused) {
            return a1.TimeOut;
        } catch (IOException e8) {
            L.e(f56988g, e8);
            return a1.ReadHeadError;
        }
    }

    public void j(byte[] bArr) {
        this.f56990b = bArr;
        if (bArr != null) {
            this.f56991c = bArr.length;
        } else {
            this.f56991c = 0;
        }
    }

    public void k(int i7) {
        this.f56992d.putInt(0, i7);
    }

    public void l(InputStream inputStream) {
        this.f56993e = inputStream;
    }

    void m(int i7) {
        this.f56992d.putInt(4, i7);
    }

    public void n(OutputStream outputStream) {
        this.f56994f = new BufferedOutputStream(outputStream);
    }

    public void o() throws IOException {
        int i7;
        if (this.f56990b == null || (i7 = this.f56991c) <= 0) {
            m(16);
        } else {
            m(i7 + 16);
        }
        this.f56992d.putInt(8, f() ^ e());
        this.f56994f.write(this.f56989a);
        byte[] bArr = this.f56990b;
        if (bArr != null && bArr.length > 0) {
            this.f56994f.write(bArr, 0, this.f56991c);
        }
        this.f56994f.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + ":0x" + Integer.toHexString(e());
    }
}
