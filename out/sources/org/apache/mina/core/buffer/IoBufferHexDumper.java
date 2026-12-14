package org.apache.mina.core.buffer;

/* JADX INFO: loaded from: classes8.dex */
class IoBufferHexDumper {
    private static final byte[] highDigits;
    private static final byte[] lowDigits;

    static {
        byte[] bArr = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
        byte[] bArr2 = new byte[256];
        byte[] bArr3 = new byte[256];
        for (int i7 = 0; i7 < 256; i7++) {
            bArr2[i7] = bArr[i7 >>> 4];
            bArr3[i7] = bArr[i7 & 15];
        }
        highDigits = bArr2;
        lowDigits = bArr3;
    }

    IoBufferHexDumper() {
    }

    public static String getHexdump(IoBuffer ioBuffer, int i7) {
        if (i7 == 0) {
            throw new IllegalArgumentException("lengthLimit: " + i7 + " (expected: 1+)");
        }
        boolean z6 = ioBuffer.remaining() > i7;
        if (!z6) {
            i7 = ioBuffer.remaining();
        }
        if (i7 == 0) {
            return "empty";
        }
        StringBuilder sb = new StringBuilder((i7 * 3) + 3);
        int iPosition = ioBuffer.position();
        int i8 = ioBuffer.get() & 255;
        sb.append((char) highDigits[i8]);
        sb.append((char) lowDigits[i8]);
        while (true) {
            i7--;
            if (i7 <= 0) {
                break;
            }
            sb.append(' ');
            int i9 = ioBuffer.get() & 255;
            sb.append((char) highDigits[i9]);
            sb.append((char) lowDigits[i9]);
        }
        ioBuffer.position(iPosition);
        if (z6) {
            sb.append("...");
        }
        return sb.toString();
    }
}
