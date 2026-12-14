package q4;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f60065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteBuffer f60066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f60067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f60068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OutputStream f60069e;

    public a() {
        byte[] bArr = new byte[21];
        this.f60065a = bArr;
        this.f60066b = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
    }

    private int a() {
        return this.f60066b.getInt(0);
    }

    private void d(int i7) {
        this.f60066b.putInt(1, i7);
    }

    public void b(byte[] bArr) {
        this.f60067c = bArr;
        if (bArr != null) {
            this.f60068d = bArr.length;
        } else {
            this.f60068d = 0;
        }
    }

    public void c(byte b7) {
        this.f60066b.put(0, b7);
    }

    public void e(OutputStream outputStream) {
        this.f60069e = outputStream;
    }

    public void f() throws IOException {
        int i7;
        if (this.f60067c == null || (i7 = this.f60068d) <= 0) {
            d(21);
        } else {
            d(i7 + 21);
        }
        this.f60069e.write(this.f60065a);
        byte[] bArr = this.f60067c;
        if (bArr != null && bArr.length > 0) {
            this.f60069e.write(bArr, 0, this.f60068d);
        }
        this.f60069e.flush();
    }

    public String toString() {
        return "MirrorCmdBase:0x" + Integer.toHexString(a());
    }
}
