package com.google.android.libraries.navigation.internal.adh;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
abstract class eo {
    static final String d(ByteBuffer byteBuffer, int i7, int i8) throws cc {
        int i9;
        if ((((byteBuffer.limit() - i7) - i8) | i7 | i8) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i7), Integer.valueOf(i8)));
        }
        int i10 = i7 + i8;
        char[] cArr = new char[i8];
        int i11 = 0;
        while (i7 < i10) {
            byte b7 = byteBuffer.get(i7);
            if (!en.e(b7)) {
                break;
            }
            i7++;
            en.b(b7, cArr, i11);
            i11++;
        }
        int i12 = i11;
        while (i7 < i10) {
            int i13 = i7 + 1;
            byte b8 = byteBuffer.get(i7);
            if (en.e(b8)) {
                en.b(b8, cArr, i12);
                i12++;
                i7 = i13;
                while (i7 < i10) {
                    byte b9 = byteBuffer.get(i7);
                    if (!en.e(b9)) {
                        break;
                    }
                    i7++;
                    en.b(b9, cArr, i12);
                    i12++;
                }
            } else {
                if (en.g(b8)) {
                    if (i13 >= i10) {
                        throw new cc("Protocol message had invalid UTF-8.");
                    }
                    i9 = i12 + 1;
                    i7 += 2;
                    en.d(b8, byteBuffer.get(i13), cArr, i12);
                } else if (en.f(b8)) {
                    if (i13 >= i10 - 1) {
                        throw new cc("Protocol message had invalid UTF-8.");
                    }
                    i9 = i12 + 1;
                    int i14 = i7 + 2;
                    i7 += 3;
                    en.c(b8, byteBuffer.get(i13), byteBuffer.get(i14), cArr, i12);
                } else {
                    if (i13 >= i10 - 2) {
                        throw new cc("Protocol message had invalid UTF-8.");
                    }
                    byte b10 = byteBuffer.get(i13);
                    int i15 = i7 + 3;
                    byte b11 = byteBuffer.get(i7 + 2);
                    i7 += 4;
                    en.a(b8, b10, b11, byteBuffer.get(i15), cArr, i12);
                    i12 += 2;
                }
                i12 = i9;
            }
        }
        return new String(cArr, 0, i12);
    }

    public abstract int a(String str, byte[] bArr, int i7, int i8);

    public abstract String b(byte[] bArr, int i7, int i8) throws cc;

    public abstract String c(ByteBuffer byteBuffer, int i7, int i8) throws cc;

    public abstract int e(byte[] bArr, int i7, int i8);
}
