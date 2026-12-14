package com.fasterxml.jackson.core;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class Base64Variant implements Serializable {
    public static final int BASE64_VALUE_INVALID = -1;
    public static final int BASE64_VALUE_PADDING = -2;
    static final char PADDING_CHAR_NONE = 0;
    private static final long serialVersionUID = 1;
    private final transient int[] _asciiToBase64;
    private final transient byte[] _base64ToAsciiB;
    private final transient char[] _base64ToAsciiC;
    protected final transient int _maxLineLength;
    protected final String _name;
    protected final transient char _paddingChar;
    protected final transient boolean _usesPadding;

    public Base64Variant(String str, String str2, boolean z6, char c7, int i7) {
        int[] iArr = new int[128];
        this._asciiToBase64 = iArr;
        char[] cArr = new char[64];
        this._base64ToAsciiC = cArr;
        this._base64ToAsciiB = new byte[64];
        this._name = str;
        this._usesPadding = z6;
        this._paddingChar = c7;
        this._maxLineLength = i7;
        int length = str2.length();
        if (length != 64) {
            throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + length + ")");
        }
        str2.getChars(0, length, cArr, 0);
        Arrays.fill(iArr, -1);
        for (int i8 = 0; i8 < length; i8++) {
            char c8 = this._base64ToAsciiC[i8];
            this._base64ToAsciiB[i8] = (byte) c8;
            this._asciiToBase64[c8] = i8;
        }
        if (z6) {
            this._asciiToBase64[c7] = -2;
        }
    }

    public int decodeBase64Byte(byte b7) {
        if (b7 <= 127) {
            return this._asciiToBase64[b7];
        }
        return -1;
    }

    public int decodeBase64Char(char c7) {
        if (c7 <= 127) {
            return this._asciiToBase64[c7];
        }
        return -1;
    }

    public String encode(byte[] bArr) {
        return encode(bArr, false);
    }

    public byte encodeBase64BitsAsByte(int i7) {
        return this._base64ToAsciiB[i7];
    }

    public char encodeBase64BitsAsChar(int i7) {
        return this._base64ToAsciiC[i7];
    }

    public int encodeBase64Chunk(int i7, char[] cArr, int i8) {
        char[] cArr2 = this._base64ToAsciiC;
        cArr[i8] = cArr2[(i7 >> 18) & 63];
        cArr[i8 + 1] = cArr2[(i7 >> 12) & 63];
        int i9 = i8 + 3;
        cArr[i8 + 2] = cArr2[(i7 >> 6) & 63];
        int i10 = i8 + 4;
        cArr[i9] = cArr2[i7 & 63];
        return i10;
    }

    public int encodeBase64Partial(int i7, int i8, char[] cArr, int i9) {
        char[] cArr2 = this._base64ToAsciiC;
        cArr[i9] = cArr2[(i7 >> 18) & 63];
        int i10 = i9 + 2;
        cArr[i9 + 1] = cArr2[(i7 >> 12) & 63];
        if (this._usesPadding) {
            int i11 = i9 + 3;
            cArr[i10] = i8 == 2 ? cArr2[(i7 >> 6) & 63] : this._paddingChar;
            int i12 = i9 + 4;
            cArr[i11] = this._paddingChar;
            return i12;
        }
        if (i8 != 2) {
            return i10;
        }
        int i13 = i9 + 3;
        cArr[i10] = cArr2[(i7 >> 6) & 63];
        return i13;
    }

    public int getMaxLineLength() {
        return this._maxLineLength;
    }

    public String getName() {
        return this._name;
    }

    public byte getPaddingByte() {
        return (byte) this._paddingChar;
    }

    public char getPaddingChar() {
        return this._paddingChar;
    }

    protected Object readResolve() {
        return Base64Variants.valueOf(this._name);
    }

    public String toString() {
        return this._name;
    }

    public boolean usesPadding() {
        return this._usesPadding;
    }

    public boolean usesPaddingChar(char c7) {
        return c7 == this._paddingChar;
    }

    public int decodeBase64Char(int i7) {
        if (i7 <= 127) {
            return this._asciiToBase64[i7];
        }
        return -1;
    }

    public String encode(byte[] bArr, boolean z6) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder((length >> 2) + length + (length >> 3));
        if (z6) {
            sb.append('\"');
        }
        int maxLineLength = getMaxLineLength() >> 2;
        int i7 = length - 3;
        int i8 = 0;
        while (i8 <= i7) {
            int i9 = i8 + 2;
            int i10 = ((bArr[i8 + 1] & 255) | (bArr[i8] << 8)) << 8;
            i8 += 3;
            encodeBase64Chunk(sb, i10 | (bArr[i9] & 255));
            maxLineLength--;
            if (maxLineLength <= 0) {
                sb.append('\\');
                sb.append('n');
                maxLineLength = getMaxLineLength() >> 2;
            }
        }
        int i11 = length - i8;
        if (i11 > 0) {
            int i12 = i8 + 1;
            int i13 = bArr[i8] << 16;
            if (i11 == 2) {
                i13 |= (bArr[i12] & 255) << 8;
            }
            encodeBase64Partial(sb, i13, i11);
        }
        if (z6) {
            sb.append('\"');
        }
        return sb.toString();
    }

    public boolean usesPaddingChar(int i7) {
        return i7 == this._paddingChar;
    }

    public void encodeBase64Chunk(StringBuilder sb, int i7) {
        sb.append(this._base64ToAsciiC[(i7 >> 18) & 63]);
        sb.append(this._base64ToAsciiC[(i7 >> 12) & 63]);
        sb.append(this._base64ToAsciiC[(i7 >> 6) & 63]);
        sb.append(this._base64ToAsciiC[i7 & 63]);
    }

    public void encodeBase64Partial(StringBuilder sb, int i7, int i8) {
        sb.append(this._base64ToAsciiC[(i7 >> 18) & 63]);
        sb.append(this._base64ToAsciiC[(i7 >> 12) & 63]);
        if (this._usesPadding) {
            sb.append(i8 == 2 ? this._base64ToAsciiC[(i7 >> 6) & 63] : this._paddingChar);
            sb.append(this._paddingChar);
        } else if (i8 == 2) {
            sb.append(this._base64ToAsciiC[(i7 >> 6) & 63]);
        }
    }

    public int encodeBase64Chunk(int i7, byte[] bArr, int i8) {
        byte[] bArr2 = this._base64ToAsciiB;
        bArr[i8] = bArr2[(i7 >> 18) & 63];
        bArr[i8 + 1] = bArr2[(i7 >> 12) & 63];
        int i9 = i8 + 3;
        bArr[i8 + 2] = bArr2[(i7 >> 6) & 63];
        int i10 = i8 + 4;
        bArr[i9] = bArr2[i7 & 63];
        return i10;
    }

    public int encodeBase64Partial(int i7, int i8, byte[] bArr, int i9) {
        byte[] bArr2 = this._base64ToAsciiB;
        bArr[i9] = bArr2[(i7 >> 18) & 63];
        int i10 = i9 + 2;
        bArr[i9 + 1] = bArr2[(i7 >> 12) & 63];
        if (!this._usesPadding) {
            if (i8 != 2) {
                return i10;
            }
            int i11 = i9 + 3;
            bArr[i10] = bArr2[(i7 >> 6) & 63];
            return i11;
        }
        byte b7 = (byte) this._paddingChar;
        int i12 = i9 + 3;
        bArr[i10] = i8 == 2 ? bArr2[(i7 >> 6) & 63] : b7;
        int i13 = i9 + 4;
        bArr[i12] = b7;
        return i13;
    }

    public Base64Variant(Base64Variant base64Variant, String str, int i7) {
        this(base64Variant, str, base64Variant._usesPadding, base64Variant._paddingChar, i7);
    }

    public Base64Variant(Base64Variant base64Variant, String str, boolean z6, char c7, int i7) {
        int[] iArr = new int[128];
        this._asciiToBase64 = iArr;
        char[] cArr = new char[64];
        this._base64ToAsciiC = cArr;
        byte[] bArr = new byte[64];
        this._base64ToAsciiB = bArr;
        this._name = str;
        byte[] bArr2 = base64Variant._base64ToAsciiB;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = base64Variant._base64ToAsciiC;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = base64Variant._asciiToBase64;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this._usesPadding = z6;
        this._paddingChar = c7;
        this._maxLineLength = i7;
    }
}
