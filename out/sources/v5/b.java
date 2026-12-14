package v5;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements a {
    @Override // v5.a
    public byte[] a(byte[] bArr, int i7, int i8) {
        int i9 = i7 * i8;
        int iMin = Math.min(i8, bArr.length - i9);
        if (iMin <= 0) {
            return null;
        }
        byte[] bArr2 = new byte[iMin];
        System.arraycopy(bArr, i9, bArr2, 0, iMin);
        return bArr2;
    }
}
