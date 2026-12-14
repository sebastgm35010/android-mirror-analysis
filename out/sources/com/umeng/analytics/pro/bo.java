package com.umeng.analytics.pro;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes7.dex */
public class bo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f46140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f46141b = -1;

    public bo(int i7) {
        this.f46140a = new short[i7];
    }

    private void d() {
        short[] sArr = this.f46140a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f46140a = sArr2;
    }

    public short a() {
        short[] sArr = this.f46140a;
        int i7 = this.f46141b;
        this.f46141b = i7 - 1;
        return sArr[i7];
    }

    public short b() {
        return this.f46140a[this.f46141b];
    }

    public void c() {
        this.f46141b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i7 = 0; i7 < this.f46140a.length; i7++) {
            if (i7 != 0) {
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            if (i7 == this.f46141b) {
                sb.append(">>");
            }
            sb.append((int) this.f46140a[i7]);
            if (i7 == this.f46141b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }

    public void a(short s6) {
        if (this.f46140a.length == this.f46141b + 1) {
            d();
        }
        short[] sArr = this.f46140a;
        int i7 = this.f46141b + 1;
        this.f46141b = i7;
        sArr[i7] = s6;
    }
}
