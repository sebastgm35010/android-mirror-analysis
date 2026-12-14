package com.huawei.hms.scankit.p;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0657yc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zc[] f44620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f44621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44623d;

    C0657yc(int i7, int i8) {
        zc[] zcVarArr = new zc[i7];
        this.f44620a = zcVarArr;
        int length = zcVarArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            this.f44620a[i9] = new zc(((i8 + 4) * 17) + 1);
        }
        this.f44623d = i8 * 17;
        this.f44622c = i7;
        this.f44621b = -1;
    }

    zc a() {
        int i7 = this.f44621b;
        if (i7 >= 0) {
            zc[] zcVarArr = this.f44620a;
            if (i7 < zcVarArr.length) {
                return zcVarArr[i7];
            }
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    void b() {
        this.f44621b++;
    }

    public byte[][] a(int i7, int i8) {
        int i9 = this.f44622c * i8;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i9, this.f44623d * i7);
        for (int i10 = 0; i10 < i9; i10++) {
            bArr[(i9 - i10) - 1] = this.f44620a[i10 / i8].a(i7);
        }
        return bArr;
    }
}
