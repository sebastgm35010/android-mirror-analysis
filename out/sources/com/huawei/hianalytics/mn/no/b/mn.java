package com.huawei.hianalytics.mn.no.b;

/* JADX INFO: loaded from: classes5.dex */
public class mn {
    private byte[] mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private int f42968no;
    private int op;

    public mn() {
        this.f42968no = 1024;
        this.op = 0;
        this.mn = new byte[1024];
    }

    public int mn() {
        return this.op;
    }

    public byte[] no() {
        int i7 = this.op;
        if (i7 <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i7];
        System.arraycopy(this.mn, 0, bArr, 0, i7);
        return bArr;
    }

    public mn(int i7) {
        this.mn = null;
        this.op = 0;
        this.f42968no = i7;
        this.mn = new byte[i7];
    }

    public void mn(byte[] bArr, int i7) {
        if (i7 <= 0) {
            return;
        }
        byte[] bArr2 = this.mn;
        int length = bArr2.length;
        int i8 = this.op;
        if (length - i8 >= i7) {
            System.arraycopy(bArr, 0, bArr2, i8, i7);
        } else {
            byte[] bArr3 = new byte[(bArr2.length + i7) << 1];
            System.arraycopy(bArr2, 0, bArr3, 0, i8);
            System.arraycopy(bArr, 0, bArr3, this.op, i7);
            this.mn = bArr3;
        }
        this.op += i7;
    }
}
