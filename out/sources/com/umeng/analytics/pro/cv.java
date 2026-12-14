package com.umeng.analytics.pro;

import java.util.BitSet;

/* JADX INFO: loaded from: classes7.dex */
public final class cv extends cj {

    public static class a implements cr {
        @Override // com.umeng.analytics.pro.cr
        public cp a(dd ddVar) {
            return new cv(ddVar);
        }
    }

    public cv(dd ddVar) {
        super(ddVar);
    }

    @Override // com.umeng.analytics.pro.cp
    public Class<? extends cx> D() {
        return da.class;
    }

    public void a(BitSet bitSet, int i7) throws bw {
        for (byte b7 : b(bitSet, i7)) {
            a(b7);
        }
    }

    public BitSet b(int i7) throws bw {
        int iCeil = (int) Math.ceil(((double) i7) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i8 = 0; i8 < iCeil; i8++) {
            bArr[i8] = u();
        }
        return a(bArr);
    }

    public static BitSet a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i7 = 0; i7 < bArr.length * 8; i7++) {
            if ((bArr[(bArr.length - (i7 / 8)) - 1] & (1 << (i7 % 8))) > 0) {
                bitSet.set(i7);
            }
        }
        return bitSet;
    }

    public static byte[] b(BitSet bitSet, int i7) {
        int iCeil = (int) Math.ceil(((double) i7) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i8 = 0; i8 < bitSet.length(); i8++) {
            if (bitSet.get(i8)) {
                int i9 = (iCeil - (i8 / 8)) - 1;
                bArr[i9] = (byte) ((1 << (i8 % 8)) | bArr[i9]);
            }
        }
        return bArr;
    }
}
