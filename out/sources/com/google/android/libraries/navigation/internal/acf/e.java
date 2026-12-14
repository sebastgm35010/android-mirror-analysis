package com.google.android.libraries.navigation.internal.acf;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f12521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12523c;

    final void a() {
        this.f12521a = k.f12530s;
    }

    public final void b(byte[] bArr, int i7, int i8) {
        this.f12521a = bArr;
        this.f12522b = i7;
        this.f12523c = i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i7 = this.f12522b; i7 < this.f12522b + this.f12523c; i7++) {
            int i8 = this.f12521a[i7] & 255;
            if (i8 < 8) {
                sb.append("\\00".concat(String.valueOf(Integer.toOctalString(i8))));
            } else if (i8 == 9) {
                sb.append("\\t");
            } else if (i8 == 10) {
                sb.append("\\n");
            } else if (i8 == 13) {
                sb.append("\\r");
            } else if (i8 < 32) {
                sb.append("\\0".concat(String.valueOf(Integer.toOctalString(i8))));
            } else if (i8 > 126) {
                sb.append("\\".concat(String.valueOf(Integer.toOctalString(i8))));
            } else if (i8 == 34) {
                sb.append("\\\"");
            } else if (i8 == 39) {
                sb.append("\\'");
            } else if (i8 == 92) {
                sb.append("\\\\");
            } else {
                sb.append((char) i8);
            }
        }
        return sb.toString();
    }
}
