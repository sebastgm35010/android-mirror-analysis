package io.grpc.internal;

import com.google.common.base.Charsets;
import com.google.common.io.BaseEncoding;
import io.grpc.InternalMetadata;
import io.grpc.Metadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Logger;
import javax.annotation.CheckReturnValue;

/* JADX INFO: loaded from: classes7.dex */
public final class TransportFrameUtil {
    private static final Logger logger = Logger.getLogger(TransportFrameUtil.class.getName());
    private static final byte[] binaryHeaderSuffixBytes = Metadata.BINARY_HEADER_SUFFIX.getBytes(Charsets.US_ASCII);

    private TransportFrameUtil() {
    }

    private static boolean endsWith(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i7 = length; i7 < bArr.length; i7++) {
            if (bArr[i7] != bArr2[i7 - length]) {
                return false;
            }
        }
        return true;
    }

    private static boolean isSpecCompliantAscii(byte[] bArr) {
        for (byte b7 : bArr) {
            if (b7 < 32 || b7 > 126) {
                return false;
            }
        }
        return true;
    }

    private static byte[][] serializeHeadersWithCommasInBin(byte[][] bArr, int i7) {
        ArrayList arrayList = new ArrayList(bArr.length + 10);
        for (int i8 = 0; i8 < i7; i8++) {
            arrayList.add(bArr[i8]);
        }
        while (i7 < bArr.length) {
            byte[] bArr2 = bArr[i7];
            byte[] bArr3 = bArr[i7 + 1];
            if (endsWith(bArr2, binaryHeaderSuffixBytes)) {
                int i9 = 0;
                for (int i10 = 0; i10 <= bArr3.length; i10++) {
                    if (i10 == bArr3.length || bArr3[i10] == 44) {
                        byte[] bArrDecode = BaseEncoding.base64().decode(new String(bArr3, i9, i10 - i9, Charsets.US_ASCII));
                        arrayList.add(bArr2);
                        arrayList.add(bArrDecode);
                        i9 = i10 + 1;
                    }
                }
            } else {
                arrayList.add(bArr2);
                arrayList.add(bArr3);
            }
            i7 += 2;
        }
        return (byte[][]) arrayList.toArray(new byte[0][]);
    }

    public static byte[][] toHttp2Headers(Metadata metadata) {
        byte[][] bArrSerialize = InternalMetadata.serialize(metadata);
        if (bArrSerialize == null) {
            return new byte[0][];
        }
        int i7 = 0;
        for (int i8 = 0; i8 < bArrSerialize.length; i8 += 2) {
            byte[] bArr = bArrSerialize[i8];
            byte[] bArr2 = bArrSerialize[i8 + 1];
            if (endsWith(bArr, binaryHeaderSuffixBytes)) {
                bArrSerialize[i7] = bArr;
                bArrSerialize[i7 + 1] = InternalMetadata.BASE64_ENCODING_OMIT_PADDING.encode(bArr2).getBytes(Charsets.US_ASCII);
            } else {
                if (isSpecCompliantAscii(bArr2)) {
                    bArrSerialize[i7] = bArr;
                    bArrSerialize[i7 + 1] = bArr2;
                } else {
                    String str = new String(bArr, Charsets.US_ASCII);
                    logger.warning("Metadata key=" + str + ", value=" + Arrays.toString(bArr2) + " contains invalid ASCII characters");
                }
            }
            i7 += 2;
        }
        return i7 == bArrSerialize.length ? bArrSerialize : (byte[][]) Arrays.copyOfRange(bArrSerialize, 0, i7);
    }

    @CheckReturnValue
    public static byte[][] toRawSerializedHeaders(byte[][] bArr) {
        for (int i7 = 0; i7 < bArr.length; i7 += 2) {
            byte[] bArr2 = bArr[i7];
            int i8 = i7 + 1;
            byte[] bArr3 = bArr[i8];
            if (endsWith(bArr2, binaryHeaderSuffixBytes)) {
                for (byte b7 : bArr3) {
                    if (b7 == 44) {
                        return serializeHeadersWithCommasInBin(bArr, i7);
                    }
                }
                bArr[i8] = BaseEncoding.base64().decode(new String(bArr3, Charsets.US_ASCII));
            }
        }
        return bArr;
    }
}
