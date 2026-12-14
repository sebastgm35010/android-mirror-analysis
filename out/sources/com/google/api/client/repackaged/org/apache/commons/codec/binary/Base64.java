package com.google.api.client.repackaged.org.apache.commons.codec.binary;

import com.google.common.base.Ascii;
import java.math.BigInteger;
import net.easyconn.carman.ble.model.PacketCommand;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* JADX INFO: loaded from: classes5.dex */
public class Base64 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 6;
    private static final int BYTES_PER_ENCODED_BLOCK = 4;
    private static final int BYTES_PER_UNENCODED_BLOCK = 3;
    private static final int MASK_6BITS = 63;
    private int bitWorkArea;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;
    static final byte[] CHUNK_SEPARATOR = {13, 10};
    private static final byte[] STANDARD_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, PacketCommand.COMMAND_EC_BTP_NOTIFY_AP_INFO, PacketCommand.COMMAND_EC_BTP_NOTIFY_CAR_NET_INFO, 84, 85, 86, 87, 88, 89, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] URL_SAFE_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, PacketCommand.COMMAND_EC_BTP_NOTIFY_AP_INFO, PacketCommand.COMMAND_EC_BTP_NOTIFY_CAR_NET_INFO, 84, 85, 86, 87, 88, 89, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, Ascii.SUB, Ascii.ESC, 28, Ascii.GS, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    public Base64() {
        this(0);
    }

    public static byte[] decodeBase64(String str) {
        return new Base64().decode(str);
    }

    public static BigInteger decodeInteger(byte[] bArr) {
        return new BigInteger(1, decodeBase64(bArr));
    }

    public static byte[] encodeBase64(byte[] bArr) {
        return encodeBase64(bArr, false);
    }

    public static byte[] encodeBase64Chunked(byte[] bArr) {
        return encodeBase64(bArr, true);
    }

    public static String encodeBase64String(byte[] bArr) {
        return StringUtils.newStringUtf8(encodeBase64(bArr, false));
    }

    public static byte[] encodeBase64URLSafe(byte[] bArr) {
        return encodeBase64(bArr, false, true);
    }

    public static String encodeBase64URLSafeString(byte[] bArr) {
        return StringUtils.newStringUtf8(encodeBase64(bArr, false, true));
    }

    public static byte[] encodeInteger(BigInteger bigInteger) {
        if (bigInteger != null) {
            return encodeBase64(toIntegerBytes(bigInteger), false);
        }
        throw new NullPointerException("encodeInteger called with null parameter");
    }

    public static boolean isArrayByteBase64(byte[] bArr) {
        return isBase64(bArr);
    }

    public static boolean isBase64(byte b7) {
        if (b7 != 61) {
            if (b7 >= 0) {
                byte[] bArr = DECODE_TABLE;
                if (b7 >= bArr.length || bArr[b7] == -1) {
                }
            }
            return false;
        }
        return true;
    }

    static byte[] toIntegerBytes(BigInteger bigInteger) {
        int iBitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i7 = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == iBitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i7 = 0;
        }
        int i8 = iBitLength / 8;
        int i9 = i8 - length;
        byte[] bArr = new byte[i8];
        System.arraycopy(byteArray, i7, bArr, i9, length);
        return bArr;
    }

    @Override // com.google.api.client.repackaged.org.apache.commons.codec.binary.BaseNCodec
    void decode(byte[] bArr, int i7, int i8) {
        byte b7;
        if (this.eof) {
            return;
        }
        if (i8 < 0) {
            this.eof = true;
        }
        int i9 = 0;
        while (i9 < i8) {
            ensureBufferSize(this.decodeSize);
            int i10 = i7 + 1;
            byte b8 = bArr[i7];
            if (b8 == 61) {
                this.eof = true;
                break;
            }
            if (b8 >= 0) {
                byte[] bArr2 = DECODE_TABLE;
                if (b8 < bArr2.length && (b7 = bArr2[b8]) >= 0) {
                    int i11 = (this.modulus + 1) % 4;
                    this.modulus = i11;
                    int i12 = (this.bitWorkArea << 6) + b7;
                    this.bitWorkArea = i12;
                    if (i11 == 0) {
                        byte[] bArr3 = this.buffer;
                        int i13 = this.pos;
                        bArr3[i13] = (byte) ((i12 >> 16) & 255);
                        bArr3[i13 + 1] = (byte) ((i12 >> 8) & 255);
                        this.pos = i13 + 3;
                        bArr3[i13 + 2] = (byte) (i12 & 255);
                    }
                }
            }
            i9++;
            i7 = i10;
        }
        if (!this.eof || this.modulus == 0) {
            return;
        }
        ensureBufferSize(this.decodeSize);
        int i14 = this.modulus;
        if (i14 == 2) {
            int i15 = this.bitWorkArea >> 4;
            this.bitWorkArea = i15;
            byte[] bArr4 = this.buffer;
            int i16 = this.pos;
            this.pos = i16 + 1;
            bArr4[i16] = (byte) (i15 & 255);
            return;
        }
        if (i14 != 3) {
            return;
        }
        int i17 = this.bitWorkArea;
        int i18 = i17 >> 2;
        this.bitWorkArea = i18;
        byte[] bArr5 = this.buffer;
        int i19 = this.pos;
        bArr5[i19] = (byte) ((i17 >> 10) & 255);
        this.pos = i19 + 2;
        bArr5[i19 + 1] = (byte) (i18 & 255);
    }

    @Override // com.google.api.client.repackaged.org.apache.commons.codec.binary.BaseNCodec
    void encode(byte[] bArr, int i7, int i8) {
        if (this.eof) {
            return;
        }
        if (i8 >= 0) {
            int i9 = 0;
            while (i9 < i8) {
                ensureBufferSize(this.encodeSize);
                int i10 = (this.modulus + 1) % 3;
                this.modulus = i10;
                int i11 = i7 + 1;
                int i12 = bArr[i7];
                if (i12 < 0) {
                    i12 += 256;
                }
                int i13 = (this.bitWorkArea << 8) + i12;
                this.bitWorkArea = i13;
                if (i10 == 0) {
                    byte[] bArr2 = this.buffer;
                    int i14 = this.pos;
                    byte[] bArr3 = this.encodeTable;
                    bArr2[i14] = bArr3[(i13 >> 18) & 63];
                    bArr2[i14 + 1] = bArr3[(i13 >> 12) & 63];
                    int i15 = i14 + 3;
                    bArr2[i14 + 2] = bArr3[(i13 >> 6) & 63];
                    int i16 = i14 + 4;
                    this.pos = i16;
                    bArr2[i15] = bArr3[i13 & 63];
                    int i17 = this.currentLinePos + 4;
                    this.currentLinePos = i17;
                    int i18 = this.lineLength;
                    if (i18 > 0 && i18 <= i17) {
                        byte[] bArr4 = this.lineSeparator;
                        System.arraycopy(bArr4, 0, bArr2, i16, bArr4.length);
                        this.pos += this.lineSeparator.length;
                        this.currentLinePos = 0;
                    }
                }
                i9++;
                i7 = i11;
            }
            return;
        }
        this.eof = true;
        if (this.modulus == 0 && this.lineLength == 0) {
            return;
        }
        ensureBufferSize(this.encodeSize);
        int i19 = this.pos;
        int i20 = this.modulus;
        if (i20 == 1) {
            byte[] bArr5 = this.buffer;
            byte[] bArr6 = this.encodeTable;
            int i21 = this.bitWorkArea;
            bArr5[i19] = bArr6[(i21 >> 2) & 63];
            int i22 = i19 + 2;
            this.pos = i22;
            bArr5[i19 + 1] = bArr6[(i21 << 4) & 63];
            if (bArr6 == STANDARD_ENCODE_TABLE) {
                bArr5[i22] = 61;
                this.pos = i19 + 4;
                bArr5[i19 + 3] = 61;
            }
        } else if (i20 == 2) {
            byte[] bArr7 = this.buffer;
            byte[] bArr8 = this.encodeTable;
            int i23 = this.bitWorkArea;
            bArr7[i19] = bArr8[(i23 >> 10) & 63];
            bArr7[i19 + 1] = bArr8[(i23 >> 4) & 63];
            int i24 = i19 + 3;
            this.pos = i24;
            bArr7[i19 + 2] = bArr8[(i23 << 2) & 63];
            if (bArr8 == STANDARD_ENCODE_TABLE) {
                this.pos = i19 + 4;
                bArr7[i24] = 61;
            }
        }
        int i25 = this.currentLinePos;
        int i26 = this.pos;
        int i27 = i25 + (i26 - i19);
        this.currentLinePos = i27;
        if (this.lineLength <= 0 || i27 <= 0) {
            return;
        }
        byte[] bArr9 = this.lineSeparator;
        System.arraycopy(bArr9, 0, this.buffer, i26, bArr9.length);
        this.pos += this.lineSeparator.length;
    }

    @Override // com.google.api.client.repackaged.org.apache.commons.codec.binary.BaseNCodec
    protected boolean isInAlphabet(byte b7) {
        if (b7 >= 0) {
            byte[] bArr = this.decodeTable;
            if (b7 < bArr.length && bArr[b7] != -1) {
                return true;
            }
        }
        return false;
    }

    public boolean isUrlSafe() {
        return this.encodeTable == URL_SAFE_ENCODE_TABLE;
    }

    public Base64(boolean z6) {
        this(76, CHUNK_SEPARATOR, z6);
    }

    public static byte[] decodeBase64(byte[] bArr) {
        return new Base64().decode(bArr);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z6) {
        return encodeBase64(bArr, z6, false);
    }

    public static boolean isBase64(String str) {
        return isBase64(StringUtils.getBytesUtf8(str));
    }

    public Base64(int i7) {
        this(i7, CHUNK_SEPARATOR);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z6, boolean z7) {
        return encodeBase64(bArr, z6, z7, Integer.MAX_VALUE);
    }

    public static boolean isBase64(byte[] bArr) {
        for (int i7 = 0; i7 < bArr.length; i7++) {
            if (!isBase64(bArr[i7]) && !BaseNCodec.isWhiteSpace(bArr[i7])) {
                return false;
            }
        }
        return true;
    }

    public Base64(int i7, byte[] bArr) {
        this(i7, bArr, false);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z6, boolean z7, int i7) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Base64 base64 = z6 ? new Base64(z7) : new Base64(0, CHUNK_SEPARATOR, z7);
        long encodedLength = base64.getEncodedLength(bArr);
        if (encodedLength <= i7) {
            return base64.encode(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + encodedLength + ") than the specified maximum size of " + i7);
    }

    public Base64(int i7, byte[] bArr, boolean z6) {
        super(3, 4, i7, bArr == null ? 0 : bArr.length);
        this.decodeTable = DECODE_TABLE;
        if (bArr != null) {
            if (containsAlphabetOrPad(bArr)) {
                throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + StringUtils.newStringUtf8(bArr) + "]");
            }
            if (i7 > 0) {
                this.encodeSize = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.lineSeparator = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.encodeSize = 4;
                this.lineSeparator = null;
            }
        } else {
            this.encodeSize = 4;
            this.lineSeparator = null;
        }
        this.decodeSize = this.encodeSize - 1;
        this.encodeTable = z6 ? URL_SAFE_ENCODE_TABLE : STANDARD_ENCODE_TABLE;
    }
}
