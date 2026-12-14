package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
final class Sb extends Xb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f44215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f44216d;

    Sb(Xb xb, int i7, int i8) {
        super(xb);
        this.f44215c = (short) i7;
        this.f44216d = (short) i8;
    }

    @Override // com.huawei.hms.scankit.p.Xb
    public void a(C0650x c0650x, byte[] bArr) {
        int i7 = 0;
        while (true) {
            short s6 = this.f44216d;
            if (i7 >= s6) {
                return;
            }
            if (i7 == 0 || (i7 == 31 && s6 <= 62)) {
                c0650x.a(31, 5);
                short s7 = this.f44216d;
                if (s7 > 62) {
                    c0650x.a(s7 - 31, 16);
                } else if (i7 == 0) {
                    c0650x.a(Math.min((int) s7, 31), 5);
                } else {
                    c0650x.a(s7 - 31, 5);
                }
            }
            c0650x.a(bArr[this.f44215c + i7], 8);
            i7++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append((int) this.f44215c);
        sb.append("::");
        sb.append((this.f44215c + this.f44216d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
