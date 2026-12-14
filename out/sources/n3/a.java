package n3;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f53577c = "a";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f53578d = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f53579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53580b;

    private void c() {
        this.f53579a = new byte[255];
        this.f53580b = 0;
    }

    public static void h(boolean z6) {
        f53578d = z6;
    }

    protected void a() {
        b(false);
    }

    protected void b(boolean z6) {
        int i7;
        int i8 = 1;
        this.f53579a[2] = (byte) (this.f53580b + 1);
        byte b7 = 36;
        while (true) {
            i7 = this.f53580b;
            if (i8 >= i7) {
                break;
            }
            b7 = (byte) (b7 ^ this.f53579a[i8]);
            i8++;
        }
        byte[] bArr = this.f53579a;
        bArr[i7] = b7;
        this.f53580b = i7 + 2;
        bArr[i7 + 1] = 10;
        if (z6) {
            return;
        }
        g();
    }

    void d(byte b7) {
        c();
        byte[] bArr = this.f53579a;
        int i7 = this.f53580b;
        bArr[i7] = 36;
        bArr[i7 + 1] = b7;
        this.f53580b = i7 + 3;
        bArr[i7 + 2] = 0;
    }

    void e(byte b7) {
        byte[] bArr = this.f53579a;
        int i7 = this.f53580b;
        this.f53580b = i7 + 1;
        bArr[i7] = b7;
    }

    void f(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        int i7 = this.f53580b;
        if (i7 + length > 250) {
            throw new IllegalArgumentException(String.format("%s::packString(%s): 包大小超出限制", f53577c, str));
        }
        byte[] bArr = this.f53579a;
        int i8 = i7 + 1;
        this.f53580b = i8;
        bArr[i7] = (byte) length;
        System.arraycopy(bytes, 0, bArr, i8, length);
        this.f53580b += length;
    }

    public void g() {
        k1.b bVarC0 = k1.b.c0();
        int i7 = 0;
        while (true) {
            int i8 = this.f53580b;
            if (i7 >= i8) {
                return;
            }
            int iMin = Math.min(i8 - i7, 20);
            byte[] bArr = new byte[iMin];
            System.arraycopy(this.f53579a, i7, bArr, 0, iMin);
            bVarC0.u0(bArr);
            i7 += iMin;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("size=%02X, command=%02X, packet=", Integer.valueOf(this.f53580b), Byte.valueOf(this.f53579a[1])));
        for (int i7 = 0; i7 < this.f53580b; i7++) {
            if (i7 > 0) {
                sb.append(",");
            }
            sb.append(String.format("%02X", Byte.valueOf(this.f53579a[i7])));
        }
        return sb.toString();
    }
}
