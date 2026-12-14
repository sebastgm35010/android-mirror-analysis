package com.ta.utdid2.a.a;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    public static byte[] getBytes(int i7) {
        return new byte[]{(byte) ((i7 >> 24) % 256), (byte) ((i7 >> 16) % 256), (byte) ((i7 >> 8) % 256), (byte) (i7 % 256)};
    }
}
