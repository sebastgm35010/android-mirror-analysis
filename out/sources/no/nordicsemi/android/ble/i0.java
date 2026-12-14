package no.nordicsemi.android.ble;

/* JADX INFO: loaded from: classes8.dex */
abstract class i0 {
    static byte[] a(byte[] bArr, int i7, int i8) {
        if (bArr == null || i7 > bArr.length) {
            return null;
        }
        int iMin = Math.min(bArr.length - i7, i8);
        byte[] bArr2 = new byte[iMin];
        System.arraycopy(bArr, i7, bArr2, 0, iMin);
        return bArr2;
    }
}
