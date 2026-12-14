package com.huawei.hms.scankit.p;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class Ic {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[][] f44037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44039c;

    public Ic(int i7, int i8) {
        this.f44037a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i8, i7);
        this.f44038b = i7;
        this.f44039c = i8;
    }

    public byte a(int i7, int i8) {
        if (com.huawei.hms.scankit.util.b.a(this.f44037a, i8) && com.huawei.hms.scankit.util.b.a(this.f44037a[i8], i7)) {
            return this.f44037a[i8][i7];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int b() {
        return this.f44039c;
    }

    public int c() {
        return this.f44038b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f44038b * 2 * this.f44039c) + 2);
        for (int i7 = 0; i7 < this.f44039c; i7++) {
            byte[] bArr = this.f44037a[i7];
            for (int i8 = 0; i8 < this.f44038b; i8++) {
                byte b7 = bArr[i8];
                if (b7 == 0) {
                    sb.append(" 0");
                } else if (b7 != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public byte[][] a() {
        return this.f44037a;
    }

    public void a(int i7, int i8, int i9) {
        if (com.huawei.hms.scankit.util.b.a(this.f44037a, i8) && com.huawei.hms.scankit.util.b.a(this.f44037a[i8], i7)) {
            this.f44037a[i8][i7] = (byte) i9;
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void a(int i7, int i8, boolean z6) {
        if (com.huawei.hms.scankit.util.b.a(this.f44037a, i8) && com.huawei.hms.scankit.util.b.a(this.f44037a[i8], i7)) {
            this.f44037a[i8][i7] = z6 ? (byte) 1 : (byte) 0;
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void a(byte b7) {
        for (byte[] bArr : this.f44037a) {
            Arrays.fill(bArr, b7);
        }
    }
}
