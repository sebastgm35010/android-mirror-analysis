package androidx.datastore.preferences.protobuf;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class Utf8 {
    private static final long ASCII_MASK_LONG = -9187201950435737472L;
    public static final int COMPLETE = 0;
    public static final int MALFORMED = -1;
    static final int MAX_BYTES_PER_CHAR = 3;
    private static final int UNSAFE_COUNT_ASCII_THRESHOLD = 16;
    private static final Processor processor;

    private static class DecodeUtil {
        private DecodeUtil() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleFourBytes(byte b7, byte b8, byte b9, byte b10, char[] cArr, int i7) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(b8) || (((b7 << 28) + (b8 + 112)) >> 30) != 0 || isNotTrailingByte(b9) || isNotTrailingByte(b10)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            int iTrailingByteValue = ((b7 & 7) << 18) | (trailingByteValue(b8) << 12) | (trailingByteValue(b9) << 6) | trailingByteValue(b10);
            cArr[i7] = highSurrogate(iTrailingByteValue);
            cArr[i7 + 1] = lowSurrogate(iTrailingByteValue);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleOneByte(byte b7, char[] cArr, int i7) {
            cArr[i7] = (char) b7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleThreeBytes(byte b7, byte b8, byte b9, char[] cArr, int i7) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(b8) || ((b7 == -32 && b8 < -96) || ((b7 == -19 && b8 >= -96) || isNotTrailingByte(b9)))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i7] = (char) (((b7 & 15) << 12) | (trailingByteValue(b8) << 6) | trailingByteValue(b9));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleTwoBytes(byte b7, byte b8, char[] cArr, int i7) throws InvalidProtocolBufferException {
            if (b7 < -62 || isNotTrailingByte(b8)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i7] = (char) (((b7 & 31) << 6) | trailingByteValue(b8));
        }

        private static char highSurrogate(int i7) {
            return (char) ((i7 >>> 10) + 55232);
        }

        private static boolean isNotTrailingByte(byte b7) {
            return b7 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isOneByte(byte b7) {
            return b7 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isThreeBytes(byte b7) {
            return b7 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isTwoBytes(byte b7) {
            return b7 < -32;
        }

        private static char lowSurrogate(int i7) {
            return (char) ((i7 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
        }

        private static int trailingByteValue(byte b7) {
            return b7 & 63;
        }
    }

    static abstract class Processor {
        Processor() {
        }

        final String decodeUtf8(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException {
            if (byteBuffer.hasArray()) {
                return decodeUtf8(byteBuffer.array(), byteBuffer.arrayOffset() + i7, i8);
            }
            return byteBuffer.isDirect() ? decodeUtf8Direct(byteBuffer, i7, i8) : decodeUtf8Default(byteBuffer, i7, i8);
        }

        abstract String decodeUtf8(byte[] bArr, int i7, int i8) throws InvalidProtocolBufferException;

        final String decodeUtf8Default(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException {
            if ((i7 | i8 | ((byteBuffer.limit() - i7) - i8)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i7), Integer.valueOf(i8)));
            }
            int i9 = i7 + i8;
            char[] cArr = new char[i8];
            int i10 = 0;
            while (i7 < i9) {
                byte b7 = byteBuffer.get(i7);
                if (!DecodeUtil.isOneByte(b7)) {
                    break;
                }
                i7++;
                DecodeUtil.handleOneByte(b7, cArr, i10);
                i10++;
            }
            int i11 = i10;
            while (i7 < i9) {
                int i12 = i7 + 1;
                byte b8 = byteBuffer.get(i7);
                if (DecodeUtil.isOneByte(b8)) {
                    int i13 = i11 + 1;
                    DecodeUtil.handleOneByte(b8, cArr, i11);
                    while (i12 < i9) {
                        byte b9 = byteBuffer.get(i12);
                        if (!DecodeUtil.isOneByte(b9)) {
                            break;
                        }
                        i12++;
                        DecodeUtil.handleOneByte(b9, cArr, i13);
                        i13++;
                    }
                    i11 = i13;
                    i7 = i12;
                } else if (DecodeUtil.isTwoBytes(b8)) {
                    if (i12 >= i9) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i7 += 2;
                    DecodeUtil.handleTwoBytes(b8, byteBuffer.get(i12), cArr, i11);
                    i11++;
                } else if (DecodeUtil.isThreeBytes(b8)) {
                    if (i12 >= i9 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i14 = i7 + 2;
                    i7 += 3;
                    DecodeUtil.handleThreeBytes(b8, byteBuffer.get(i12), byteBuffer.get(i14), cArr, i11);
                    i11++;
                } else {
                    if (i12 >= i9 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b10 = byteBuffer.get(i12);
                    int i15 = i7 + 3;
                    byte b11 = byteBuffer.get(i7 + 2);
                    i7 += 4;
                    DecodeUtil.handleFourBytes(b8, b10, b11, byteBuffer.get(i15), cArr, i11);
                    i11 += 2;
                }
            }
            return new String(cArr, 0, i11);
        }

        abstract String decodeUtf8Direct(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException;

        abstract int encodeUtf8(CharSequence charSequence, byte[] bArr, int i7, int i8);

        final void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                byteBuffer.position(Utf8.encode(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
            } else if (byteBuffer.isDirect()) {
                encodeUtf8Direct(charSequence, byteBuffer);
            } else {
                encodeUtf8Default(charSequence, byteBuffer);
            }
        }

        final void encodeUtf8Default(CharSequence charSequence, ByteBuffer byteBuffer) {
            int length = charSequence.length();
            int iPosition = byteBuffer.position();
            int i7 = 0;
            while (i7 < length) {
                try {
                    char cCharAt = charSequence.charAt(i7);
                    if (cCharAt >= 128) {
                        break;
                    }
                    byteBuffer.put(iPosition + i7, (byte) cCharAt);
                    i7++;
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            if (i7 == length) {
                byteBuffer.position(iPosition + i7);
                return;
            }
            iPosition += i7;
            while (i7 < length) {
                char cCharAt2 = charSequence.charAt(i7);
                if (cCharAt2 < 128) {
                    byteBuffer.put(iPosition, (byte) cCharAt2);
                } else if (cCharAt2 < 2048) {
                    int i8 = iPosition + 1;
                    try {
                        byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | PsExtractor.AUDIO_STREAM));
                        byteBuffer.put(i8, (byte) ((cCharAt2 & '?') | 128));
                        iPosition = i8;
                    } catch (IndexOutOfBoundsException unused2) {
                        iPosition = i8;
                    }
                } else {
                    if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                        int i9 = i7 + 1;
                        if (i9 != length) {
                            try {
                                char cCharAt3 = charSequence.charAt(i9);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i10 = iPosition + 1;
                                    try {
                                        byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        int i11 = iPosition + 2;
                                        try {
                                            byteBuffer.put(i10, (byte) (((codePoint >>> 12) & 63) | 128));
                                            iPosition += 3;
                                            byteBuffer.put(i11, (byte) (((codePoint >>> 6) & 63) | 128));
                                            byteBuffer.put(iPosition, (byte) ((codePoint & 63) | 128));
                                            i7 = i9;
                                        } catch (IndexOutOfBoundsException unused3) {
                                            i7 = i9;
                                            iPosition = i11;
                                        }
                                    } catch (IndexOutOfBoundsException unused4) {
                                        iPosition = i10;
                                        i7 = i9;
                                    }
                                } else {
                                    i7 = i9;
                                }
                            } catch (IndexOutOfBoundsException unused5) {
                            }
                            i7 = i9;
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i7) + " at index " + (byteBuffer.position() + Math.max(i7, (iPosition - byteBuffer.position()) + 1)));
                        }
                        throw new UnpairedSurrogateException(i7, length);
                    }
                    int i12 = iPosition + 1;
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                    iPosition += 2;
                    byteBuffer.put(i12, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
                }
                i7++;
                iPosition++;
            }
            byteBuffer.position(iPosition);
        }

        abstract void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer);

        final boolean isValidUtf8(byte[] bArr, int i7, int i8) {
            return partialIsValidUtf8(0, bArr, i7, i8) == 0;
        }

        final int partialIsValidUtf8(int i7, ByteBuffer byteBuffer, int i8, int i9) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? partialIsValidUtf8Direct(i7, byteBuffer, i8, i9) : partialIsValidUtf8Default(i7, byteBuffer, i8, i9);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return partialIsValidUtf8(i7, byteBuffer.array(), i8 + iArrayOffset, iArrayOffset + i9);
        }

        abstract int partialIsValidUtf8(int i7, byte[] bArr, int i8, int i9);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final int partialIsValidUtf8Default(int r7, java.nio.ByteBuffer r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L92
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1e
                r7 = -62
                if (r0 < r7) goto L1d
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
                goto L1d
            L1a:
                r9 = r7
                goto L92
            L1d:
                return r2
            L1e:
                r4 = -16
                if (r0 >= r4) goto L4f
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L38
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r7 < r10) goto L35
                int r7 = androidx.datastore.preferences.protobuf.Utf8.access$000(r0, r9)
                return r7
            L35:
                r5 = r9
                r9 = r7
                r7 = r5
            L38:
                if (r7 > r3) goto L4e
                r4 = -96
                if (r0 != r1) goto L40
                if (r7 < r4) goto L4e
            L40:
                r1 = -19
                if (r0 != r1) goto L46
                if (r7 >= r4) goto L4e
            L46:
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
            L4e:
                return r2
            L4f:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L64
                int r7 = r9 + 1
                byte r1 = r8.get(r9)
                if (r7 < r10) goto L62
                int r7 = androidx.datastore.preferences.protobuf.Utf8.access$000(r0, r1)
                return r7
            L62:
                r9 = 0
                goto L6a
            L64:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L6a:
                if (r9 != 0) goto L7c
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r9 < r10) goto L79
                int r7 = androidx.datastore.preferences.protobuf.Utf8.access$100(r0, r1, r7)
                return r7
            L79:
                r5 = r9
                r9 = r7
                r7 = r5
            L7c:
                if (r1 > r3) goto L91
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L91
                if (r9 > r3) goto L91
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r7 <= r3) goto L92
            L91:
                return r2
            L92:
                int r7 = partialIsValidUtf8(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Utf8.Processor.partialIsValidUtf8Default(int, java.nio.ByteBuffer, int, int):int");
        }

        abstract int partialIsValidUtf8Direct(int i7, ByteBuffer byteBuffer, int i8, int i9);

        final boolean isValidUtf8(ByteBuffer byteBuffer, int i7, int i8) {
            return partialIsValidUtf8(0, byteBuffer, i7, i8) == 0;
        }

        private static int partialIsValidUtf8(ByteBuffer byteBuffer, int i7, int i8) {
            int iEstimateConsecutiveAscii = i7 + Utf8.estimateConsecutiveAscii(byteBuffer, i7, i8);
            while (iEstimateConsecutiveAscii < i8) {
                int i9 = iEstimateConsecutiveAscii + 1;
                byte b7 = byteBuffer.get(iEstimateConsecutiveAscii);
                if (b7 >= 0) {
                    iEstimateConsecutiveAscii = i9;
                } else if (b7 < -32) {
                    if (i9 >= i8) {
                        return b7;
                    }
                    if (b7 < -62 || byteBuffer.get(i9) > -65) {
                        return -1;
                    }
                    iEstimateConsecutiveAscii += 2;
                } else {
                    if (b7 >= -16) {
                        if (i9 >= i8 - 2) {
                            return Utf8.incompleteStateFor(byteBuffer, b7, i9, i8 - i9);
                        }
                        int i10 = iEstimateConsecutiveAscii + 2;
                        byte b8 = byteBuffer.get(i9);
                        if (b8 <= -65 && (((b7 << 28) + (b8 + 112)) >> 30) == 0) {
                            int i11 = iEstimateConsecutiveAscii + 3;
                            if (byteBuffer.get(i10) <= -65) {
                                iEstimateConsecutiveAscii += 4;
                                if (byteBuffer.get(i11) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i9 >= i8 - 1) {
                        return Utf8.incompleteStateFor(byteBuffer, b7, i9, i8 - i9);
                    }
                    int i12 = iEstimateConsecutiveAscii + 2;
                    byte b9 = byteBuffer.get(i9);
                    if (b9 > -65 || ((b7 == -32 && b9 < -96) || ((b7 == -19 && b9 >= -96) || byteBuffer.get(i12) > -65))) {
                        return -1;
                    }
                    iEstimateConsecutiveAscii += 3;
                }
            }
            return 0;
        }
    }

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int i7, int i8) {
            super("Unpaired surrogate at index " + i7 + " of " + i8);
        }
    }

    static final class UnsafeProcessor extends Processor {
        UnsafeProcessor() {
        }

        static boolean isAvailable() {
            return UnsafeUtil.hasUnsafeArrayOperations() && UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        private static int unsafeEstimateConsecutiveAscii(byte[] bArr, long j7, int i7) {
            int i8 = 0;
            if (i7 < 16) {
                return 0;
            }
            while (i8 < i7) {
                long j8 = 1 + j7;
                if (UnsafeUtil.getByte(bArr, j7) < 0) {
                    return i8;
                }
                i8++;
                j7 = j8;
            }
            return i7;
        }

        private static int unsafeIncompleteStateFor(byte[] bArr, int i7, long j7, int i8) {
            if (i8 == 0) {
                return Utf8.incompleteStateFor(i7);
            }
            if (i8 == 1) {
                return Utf8.incompleteStateFor(i7, UnsafeUtil.getByte(bArr, j7));
            }
            if (i8 == 2) {
                return Utf8.incompleteStateFor(i7, UnsafeUtil.getByte(bArr, j7), UnsafeUtil.getByte(bArr, j7 + 1));
            }
            throw new AssertionError();
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        String decodeUtf8(byte[] bArr, int i7, int i8) throws InvalidProtocolBufferException {
            if ((i7 | i8 | ((bArr.length - i7) - i8)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i8)));
            }
            int i9 = i7 + i8;
            char[] cArr = new char[i8];
            int i10 = 0;
            while (i7 < i9) {
                byte b7 = UnsafeUtil.getByte(bArr, i7);
                if (!DecodeUtil.isOneByte(b7)) {
                    break;
                }
                i7++;
                DecodeUtil.handleOneByte(b7, cArr, i10);
                i10++;
            }
            int i11 = i10;
            while (i7 < i9) {
                int i12 = i7 + 1;
                byte b8 = UnsafeUtil.getByte(bArr, i7);
                if (DecodeUtil.isOneByte(b8)) {
                    int i13 = i11 + 1;
                    DecodeUtil.handleOneByte(b8, cArr, i11);
                    while (i12 < i9) {
                        byte b9 = UnsafeUtil.getByte(bArr, i12);
                        if (!DecodeUtil.isOneByte(b9)) {
                            break;
                        }
                        i12++;
                        DecodeUtil.handleOneByte(b9, cArr, i13);
                        i13++;
                    }
                    i11 = i13;
                    i7 = i12;
                } else if (DecodeUtil.isTwoBytes(b8)) {
                    if (i12 >= i9) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i7 += 2;
                    DecodeUtil.handleTwoBytes(b8, UnsafeUtil.getByte(bArr, i12), cArr, i11);
                    i11++;
                } else if (DecodeUtil.isThreeBytes(b8)) {
                    if (i12 >= i9 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i14 = i7 + 2;
                    i7 += 3;
                    DecodeUtil.handleThreeBytes(b8, UnsafeUtil.getByte(bArr, i12), UnsafeUtil.getByte(bArr, i14), cArr, i11);
                    i11++;
                } else {
                    if (i12 >= i9 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b10 = UnsafeUtil.getByte(bArr, i12);
                    int i15 = i7 + 3;
                    byte b11 = UnsafeUtil.getByte(bArr, i7 + 2);
                    i7 += 4;
                    DecodeUtil.handleFourBytes(b8, b10, b11, UnsafeUtil.getByte(bArr, i15), cArr, i11);
                    i11 += 2;
                }
            }
            return new String(cArr, 0, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        String decodeUtf8Direct(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException {
            if ((i7 | i8 | ((byteBuffer.limit() - i7) - i8)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i7), Integer.valueOf(i8)));
            }
            long jAddressOffset = UnsafeUtil.addressOffset(byteBuffer) + ((long) i7);
            long j7 = ((long) i8) + jAddressOffset;
            char[] cArr = new char[i8];
            int i9 = 0;
            while (jAddressOffset < j7) {
                byte b7 = UnsafeUtil.getByte(jAddressOffset);
                if (!DecodeUtil.isOneByte(b7)) {
                    break;
                }
                jAddressOffset++;
                DecodeUtil.handleOneByte(b7, cArr, i9);
                i9++;
            }
            int i10 = i9;
            while (jAddressOffset < j7) {
                long j8 = jAddressOffset + 1;
                byte b8 = UnsafeUtil.getByte(jAddressOffset);
                if (DecodeUtil.isOneByte(b8)) {
                    int i11 = i10 + 1;
                    DecodeUtil.handleOneByte(b8, cArr, i10);
                    while (j8 < j7) {
                        byte b9 = UnsafeUtil.getByte(j8);
                        if (!DecodeUtil.isOneByte(b9)) {
                            break;
                        }
                        j8++;
                        DecodeUtil.handleOneByte(b9, cArr, i11);
                        i11++;
                    }
                    i10 = i11;
                    jAddressOffset = j8;
                } else if (DecodeUtil.isTwoBytes(b8)) {
                    if (j8 >= j7) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    jAddressOffset += 2;
                    DecodeUtil.handleTwoBytes(b8, UnsafeUtil.getByte(j8), cArr, i10);
                    i10++;
                } else if (DecodeUtil.isThreeBytes(b8)) {
                    if (j8 >= j7 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    long j9 = 2 + jAddressOffset;
                    jAddressOffset += 3;
                    DecodeUtil.handleThreeBytes(b8, UnsafeUtil.getByte(j8), UnsafeUtil.getByte(j9), cArr, i10);
                    i10++;
                } else {
                    if (j8 >= j7 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b10 = UnsafeUtil.getByte(j8);
                    long j10 = 3 + jAddressOffset;
                    byte b11 = UnsafeUtil.getByte(2 + jAddressOffset);
                    jAddressOffset += 4;
                    DecodeUtil.handleFourBytes(b8, b10, b11, UnsafeUtil.getByte(j10), cArr, i10);
                    i10 += 2;
                }
            }
            return new String(cArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        int encodeUtf8(CharSequence charSequence, byte[] bArr, int i7, int i8) {
            long j7;
            String str;
            String str2;
            int i9;
            long j8;
            char cCharAt;
            long j9 = i7;
            long j10 = ((long) i8) + j9;
            int length = charSequence.length();
            String str3 = " at index ";
            String str4 = "Failed writing ";
            if (length > i8 || bArr.length - i8 < i7) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i7 + i8));
            }
            int i10 = 0;
            while (true) {
                j7 = 1;
                if (i10 >= length || (cCharAt = charSequence.charAt(i10)) >= 128) {
                    break;
                }
                UnsafeUtil.putByte(bArr, j9, (byte) cCharAt);
                i10++;
                j9 = 1 + j9;
            }
            if (i10 == length) {
                return (int) j9;
            }
            while (i10 < length) {
                char cCharAt2 = charSequence.charAt(i10);
                if (cCharAt2 >= 128 || j9 >= j10) {
                    if (cCharAt2 >= 2048 || j9 > j10 - 2) {
                        str = str3;
                        str2 = str4;
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j9 > j10 - 3) {
                            if (j9 > j10 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i9 = i10 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i9)))) {
                                    throw new UnpairedSurrogateException(i10, length);
                                }
                                throw new ArrayIndexOutOfBoundsException(str2 + cCharAt2 + str + j9);
                            }
                            int i11 = i10 + 1;
                            if (i11 != length) {
                                char cCharAt3 = charSequence.charAt(i11);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    j8 = 1;
                                    UnsafeUtil.putByte(bArr, j9, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    UnsafeUtil.putByte(bArr, j9 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j11 = j9 + 3;
                                    UnsafeUtil.putByte(bArr, j9 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j9 += 4;
                                    UnsafeUtil.putByte(bArr, j11, (byte) ((codePoint & 63) | 128));
                                    i10 = i11;
                                } else {
                                    i10 = i11;
                                }
                            }
                            throw new UnpairedSurrogateException(i10 - 1, length);
                        }
                        UnsafeUtil.putByte(bArr, j9, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j12 = j9 + 2;
                        UnsafeUtil.putByte(bArr, j9 + 1, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        j9 += 3;
                        UnsafeUtil.putByte(bArr, j12, (byte) ((cCharAt2 & '?') | 128));
                    } else {
                        str = str3;
                        str2 = str4;
                        long j13 = j9 + j7;
                        UnsafeUtil.putByte(bArr, j9, (byte) ((cCharAt2 >>> 6) | 960));
                        j9 += 2;
                        UnsafeUtil.putByte(bArr, j13, (byte) ((cCharAt2 & '?') | 128));
                    }
                    j8 = 1;
                } else {
                    UnsafeUtil.putByte(bArr, j9, (byte) cCharAt2);
                    str2 = str4;
                    j8 = j7;
                    j9 += j7;
                    str = str3;
                }
                i10++;
                str3 = str;
                str4 = str2;
                j7 = j8;
                j10 = j10;
            }
            return (int) j9;
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer) {
            long j7;
            char c7;
            long j8;
            int i7;
            int i8;
            char c8;
            char cCharAt;
            long jAddressOffset = UnsafeUtil.addressOffset(byteBuffer);
            long jPosition = ((long) byteBuffer.position()) + jAddressOffset;
            long jLimit = ((long) byteBuffer.limit()) + jAddressOffset;
            int length = charSequence.length();
            if (length > jLimit - jPosition) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + byteBuffer.limit());
            }
            int i9 = 0;
            while (true) {
                j7 = 1;
                c7 = 128;
                if (i9 >= length || (cCharAt = charSequence.charAt(i9)) >= 128) {
                    break;
                }
                UnsafeUtil.putByte(jPosition, (byte) cCharAt);
                i9++;
                jPosition = 1 + jPosition;
            }
            if (i9 == length) {
                byteBuffer.position((int) (jPosition - jAddressOffset));
                return;
            }
            while (i9 < length) {
                char cCharAt2 = charSequence.charAt(i9);
                if (cCharAt2 >= c7 || jPosition >= jLimit) {
                    if (cCharAt2 >= 2048 || jPosition > jLimit - 2) {
                        j8 = jAddressOffset;
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || jPosition > jLimit - 3) {
                            if (jPosition > jLimit - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i7 = i9 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i7)))) {
                                    throw new UnpairedSurrogateException(i9, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + jPosition);
                            }
                            i8 = i9 + 1;
                            if (i8 != length) {
                                char cCharAt3 = charSequence.charAt(i8);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    UnsafeUtil.putByte(jPosition, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    c8 = 128;
                                    UnsafeUtil.putByte(jPosition + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j9 = jPosition + 3;
                                    UnsafeUtil.putByte(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    jPosition += 4;
                                    UnsafeUtil.putByte(j9, (byte) ((codePoint & 63) | 128));
                                } else {
                                    i9 = i8;
                                }
                            }
                            throw new UnpairedSurrogateException(i9 - 1, length);
                        }
                        long j10 = jPosition + j7;
                        UnsafeUtil.putByte(jPosition, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j11 = jPosition + 2;
                        UnsafeUtil.putByte(j10, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        jPosition += 3;
                        UnsafeUtil.putByte(j11, (byte) ((cCharAt2 & '?') | 128));
                    } else {
                        j8 = jAddressOffset;
                        long j12 = jPosition + j7;
                        UnsafeUtil.putByte(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                        jPosition += 2;
                        UnsafeUtil.putByte(j12, (byte) ((cCharAt2 & '?') | 128));
                    }
                    i8 = i9;
                    c8 = 128;
                } else {
                    UnsafeUtil.putByte(jPosition, (byte) cCharAt2);
                    j8 = jAddressOffset;
                    i8 = i9;
                    c8 = c7;
                    jPosition += j7;
                }
                c7 = c8;
                jAddressOffset = j8;
                j7 = 1;
                i9 = i8 + 1;
            }
            byteBuffer.position((int) (jPosition - jAddressOffset));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r12, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r12, r0) > (-65)) goto L59;
         */
        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int partialIsValidUtf8(int r11, byte[] r12, int r13, int r14) {
            /*
                r10 = this;
                r0 = r13 | r14
                int r1 = r12.length
                int r1 = r1 - r14
                r0 = r0 | r1
                if (r0 < 0) goto La8
                long r0 = (long) r13
                long r13 = (long) r14
                if (r11 == 0) goto La1
                int r2 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
                if (r2 < 0) goto L10
                return r11
            L10:
                byte r2 = (byte) r11
                r3 = -32
                r4 = -1
                r5 = -65
                r6 = 1
                if (r2 >= r3) goto L2a
                r11 = -62
                if (r2 < r11) goto L29
                long r6 = r6 + r0
                byte r11 = androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r12, r0)
                if (r11 <= r5) goto L26
                goto L29
            L26:
                r0 = r6
                goto La1
            L29:
                return r4
            L2a:
                r8 = -16
                if (r2 >= r8) goto L5e
                int r11 = r11 >> 8
                int r11 = ~r11
                byte r11 = (byte) r11
                if (r11 != 0) goto L44
                long r8 = r0 + r6
                byte r11 = androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r12, r0)
                int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r0 < 0) goto L43
                int r11 = androidx.datastore.preferences.protobuf.Utf8.access$000(r2, r11)
                return r11
            L43:
                r0 = r8
            L44:
                if (r11 > r5) goto L5d
                r8 = -96
                if (r2 != r3) goto L4c
                if (r11 < r8) goto L5d
            L4c:
                r3 = -19
                if (r2 != r3) goto L52
                if (r11 >= r8) goto L5d
            L52:
                long r2 = r0 + r6
                byte r11 = androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r12, r0)
                if (r11 <= r5) goto L5b
                goto L5d
            L5b:
                r0 = r2
                goto La1
            L5d:
                return r4
            L5e:
                int r3 = r11 >> 8
                int r3 = ~r3
                byte r3 = (byte) r3
                if (r3 != 0) goto L76
                long r8 = r0 + r6
                byte r3 = androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r12, r0)
                int r11 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r11 < 0) goto L73
                int r11 = androidx.datastore.preferences.protobuf.Utf8.access$000(r2, r3)
                return r11
            L73:
                r11 = 0
                r0 = r8
                goto L79
            L76:
                int r11 = r11 >> 16
                byte r11 = (byte) r11
            L79:
                if (r11 != 0) goto L8b
                long r8 = r0 + r6
                byte r11 = androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r12, r0)
                int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r0 < 0) goto L8a
                int r11 = androidx.datastore.preferences.protobuf.Utf8.access$100(r2, r3, r11)
                return r11
            L8a:
                r0 = r8
            L8b:
                if (r3 > r5) goto La0
                int r2 = r2 << 28
                int r3 = r3 + 112
                int r2 = r2 + r3
                int r2 = r2 >> 30
                if (r2 != 0) goto La0
                if (r11 > r5) goto La0
                long r2 = r0 + r6
                byte r11 = androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r12, r0)
                if (r11 <= r5) goto L5b
            La0:
                return r4
            La1:
                long r13 = r13 - r0
                int r11 = (int) r13
                int r11 = partialIsValidUtf8(r12, r0, r11)
                return r11
            La8:
                java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException
                int r12 = r12.length
                java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
                java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
                java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
                java.lang.Object[] r12 = new java.lang.Object[]{r12, r13, r14}
                java.lang.String r13 = "Array length=%d, index=%d, limit=%d"
                java.lang.String r12 = java.lang.String.format(r13, r12)
                r11.<init>(r12)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8(int, byte[], int, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        
            if (androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r0) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0061, code lost:
        
            if (androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r0) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
        
            if (androidx.datastore.preferences.protobuf.UnsafeUtil.getByte(r0) > (-65)) goto L57;
         */
        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int partialIsValidUtf8Direct(int r10, java.nio.ByteBuffer r11, int r12, int r13) {
            /*
                Method dump skipped, instruction units count: 205
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8Direct(int, java.nio.ByteBuffer, int, int):int");
        }

        private static int unsafeEstimateConsecutiveAscii(long j7, int i7) {
            if (i7 < 16) {
                return 0;
            }
            int i8 = 8 - (((int) j7) & 7);
            int i9 = i8;
            while (i9 > 0) {
                long j8 = 1 + j7;
                if (UnsafeUtil.getByte(j7) < 0) {
                    return i8 - i9;
                }
                i9--;
                j7 = j8;
            }
            int i10 = i7 - i8;
            while (i10 >= 8 && (UnsafeUtil.getLong(j7) & Utf8.ASCII_MASK_LONG) == 0) {
                j7 += 8;
                i10 -= 8;
            }
            return i7 - i10;
        }

        private static int unsafeIncompleteStateFor(long j7, int i7, int i8) {
            if (i8 == 0) {
                return Utf8.incompleteStateFor(i7);
            }
            if (i8 == 1) {
                return Utf8.incompleteStateFor(i7, UnsafeUtil.getByte(j7));
            }
            if (i8 == 2) {
                return Utf8.incompleteStateFor(i7, UnsafeUtil.getByte(j7), UnsafeUtil.getByte(j7 + 1));
            }
            throw new AssertionError();
        }

        private static int partialIsValidUtf8(byte[] bArr, long j7, int i7) {
            int iUnsafeEstimateConsecutiveAscii = unsafeEstimateConsecutiveAscii(bArr, j7, i7);
            int i8 = i7 - iUnsafeEstimateConsecutiveAscii;
            long j8 = j7 + ((long) iUnsafeEstimateConsecutiveAscii);
            while (true) {
                byte b7 = 0;
                while (i8 > 0) {
                    long j9 = j8 + 1;
                    b7 = UnsafeUtil.getByte(bArr, j8);
                    if (b7 < 0) {
                        j8 = j9;
                        break;
                    }
                    i8--;
                    j8 = j9;
                }
                if (i8 == 0) {
                    return 0;
                }
                int i9 = i8 - 1;
                if (b7 < -32) {
                    if (i9 == 0) {
                        return b7;
                    }
                    i8 -= 2;
                    if (b7 >= -62) {
                        long j10 = 1 + j8;
                        if (UnsafeUtil.getByte(bArr, j8) <= -65) {
                            j8 = j10;
                        }
                    }
                    return -1;
                }
                if (b7 >= -16) {
                    if (i9 < 3) {
                        return unsafeIncompleteStateFor(bArr, b7, j8, i9);
                    }
                    i8 -= 4;
                    long j11 = 1 + j8;
                    byte b8 = UnsafeUtil.getByte(bArr, j8);
                    if (b8 <= -65 && (((b7 << 28) + (b8 + 112)) >> 30) == 0) {
                        long j12 = 2 + j8;
                        if (UnsafeUtil.getByte(bArr, j11) <= -65) {
                            j8 += 3;
                            if (UnsafeUtil.getByte(bArr, j12) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i9 < 2) {
                    return unsafeIncompleteStateFor(bArr, b7, j8, i9);
                }
                i8 -= 3;
                long j13 = 1 + j8;
                byte b9 = UnsafeUtil.getByte(bArr, j8);
                if (b9 <= -65 && ((b7 != -32 || b9 >= -96) && (b7 != -19 || b9 < -96))) {
                    j8 += 2;
                    if (UnsafeUtil.getByte(bArr, j13) > -65) {
                    }
                }
                return -1;
            }
        }

        private static int partialIsValidUtf8(long j7, int i7) {
            int iUnsafeEstimateConsecutiveAscii = unsafeEstimateConsecutiveAscii(j7, i7);
            long j8 = j7 + ((long) iUnsafeEstimateConsecutiveAscii);
            int i8 = i7 - iUnsafeEstimateConsecutiveAscii;
            while (true) {
                byte b7 = 0;
                while (i8 > 0) {
                    long j9 = j8 + 1;
                    b7 = UnsafeUtil.getByte(j8);
                    if (b7 < 0) {
                        j8 = j9;
                        break;
                    }
                    i8--;
                    j8 = j9;
                }
                if (i8 == 0) {
                    return 0;
                }
                int i9 = i8 - 1;
                if (b7 < -32) {
                    if (i9 == 0) {
                        return b7;
                    }
                    i8 -= 2;
                    if (b7 >= -62) {
                        long j10 = 1 + j8;
                        if (UnsafeUtil.getByte(j8) <= -65) {
                            j8 = j10;
                        }
                    }
                    return -1;
                }
                if (b7 >= -16) {
                    if (i9 < 3) {
                        return unsafeIncompleteStateFor(j8, b7, i9);
                    }
                    i8 -= 4;
                    long j11 = 1 + j8;
                    byte b8 = UnsafeUtil.getByte(j8);
                    if (b8 <= -65 && (((b7 << 28) + (b8 + 112)) >> 30) == 0) {
                        long j12 = 2 + j8;
                        if (UnsafeUtil.getByte(j11) <= -65) {
                            j8 += 3;
                            if (UnsafeUtil.getByte(j12) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i9 < 2) {
                    return unsafeIncompleteStateFor(j8, b7, i9);
                }
                i8 -= 3;
                long j13 = 1 + j8;
                byte b9 = UnsafeUtil.getByte(j8);
                if (b9 <= -65 && ((b7 != -32 || b9 >= -96) && (b7 != -19 || b9 < -96))) {
                    j8 += 2;
                    if (UnsafeUtil.getByte(j13) > -65) {
                    }
                }
                return -1;
            }
        }
    }

    static {
        processor = (!UnsafeProcessor.isAvailable() || Android.isOnAndroidDevice()) ? new SafeProcessor() : new UnsafeProcessor();
    }

    private Utf8() {
    }

    static String decodeUtf8(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(byteBuffer, i7, i8);
    }

    static int encode(CharSequence charSequence, byte[] bArr, int i7, int i8) {
        return processor.encodeUtf8(charSequence, bArr, i7, i8);
    }

    static void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
        processor.encodeUtf8(charSequence, byteBuffer);
    }

    static int encodedLength(CharSequence charSequence) {
        int length = charSequence.length();
        int i7 = 0;
        while (i7 < length && charSequence.charAt(i7) < 128) {
            i7++;
        }
        int iEncodedLengthGeneral = length;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt >= 2048) {
                iEncodedLengthGeneral += encodedLengthGeneral(charSequence, i7);
                break;
            }
            iEncodedLengthGeneral += (127 - cCharAt) >>> 31;
            i7++;
        }
        if (iEncodedLengthGeneral >= length) {
            return iEncodedLengthGeneral;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iEncodedLengthGeneral) + 4294967296L));
    }

    private static int encodedLengthGeneral(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        int i8 = 0;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt < 2048) {
                i8 += (127 - cCharAt) >>> 31;
            } else {
                i8 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i7) < 65536) {
                        throw new UnpairedSurrogateException(i7, length);
                    }
                    i7++;
                }
            }
            i7++;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int estimateConsecutiveAscii(ByteBuffer byteBuffer, int i7, int i8) {
        int i9 = i8 - 7;
        int i10 = i7;
        while (i10 < i9 && (byteBuffer.getLong(i10) & ASCII_MASK_LONG) == 0) {
            i10 += 8;
        }
        return i10 - i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i7) {
        if (i7 > -12) {
            return -1;
        }
        return i7;
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return processor.isValidUtf8(bArr, 0, bArr.length);
    }

    public static int partialIsValidUtf8(int i7, byte[] bArr, int i8, int i9) {
        return processor.partialIsValidUtf8(i7, bArr, i8, i9);
    }

    static String decodeUtf8(byte[] bArr, int i7, int i8) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(bArr, i7, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i7, int i8) {
        if (i7 > -12 || i8 > -65) {
            return -1;
        }
        return i7 ^ (i8 << 8);
    }

    public static boolean isValidUtf8(byte[] bArr, int i7, int i8) {
        return processor.isValidUtf8(bArr, i7, i8);
    }

    static int partialIsValidUtf8(int i7, ByteBuffer byteBuffer, int i8, int i9) {
        return processor.partialIsValidUtf8(i7, byteBuffer, i8, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i7, int i8, int i9) {
        if (i7 > -12 || i8 > -65 || i9 > -65) {
            return -1;
        }
        return (i7 ^ (i8 << 8)) ^ (i9 << 16);
    }

    static boolean isValidUtf8(ByteBuffer byteBuffer) {
        return processor.isValidUtf8(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(byte[] bArr, int i7, int i8) {
        byte b7 = bArr[i7 - 1];
        int i9 = i8 - i7;
        if (i9 == 0) {
            return incompleteStateFor(b7);
        }
        if (i9 == 1) {
            return incompleteStateFor(b7, bArr[i7]);
        }
        if (i9 == 2) {
            return incompleteStateFor(b7, bArr[i7], bArr[i7 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(ByteBuffer byteBuffer, int i7, int i8, int i9) {
        if (i9 == 0) {
            return incompleteStateFor(i7);
        }
        if (i9 == 1) {
            return incompleteStateFor(i7, byteBuffer.get(i8));
        }
        if (i9 == 2) {
            return incompleteStateFor(i7, byteBuffer.get(i8), byteBuffer.get(i8 + 1));
        }
        throw new AssertionError();
    }

    static final class SafeProcessor extends Processor {
        SafeProcessor() {
        }

        private static int partialIsValidUtf8NonAscii(byte[] bArr, int i7, int i8) {
            while (i7 < i8) {
                int i9 = i7 + 1;
                byte b7 = bArr[i7];
                if (b7 < 0) {
                    if (b7 < -32) {
                        if (i9 >= i8) {
                            return b7;
                        }
                        if (b7 >= -62) {
                            i7 += 2;
                            if (bArr[i9] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b7 >= -16) {
                        if (i9 >= i8 - 2) {
                            return Utf8.incompleteStateFor(bArr, i9, i8);
                        }
                        int i10 = i7 + 2;
                        byte b8 = bArr[i9];
                        if (b8 <= -65 && (((b7 << 28) + (b8 + 112)) >> 30) == 0) {
                            int i11 = i7 + 3;
                            if (bArr[i10] <= -65) {
                                i7 += 4;
                                if (bArr[i11] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i9 >= i8 - 1) {
                        return Utf8.incompleteStateFor(bArr, i9, i8);
                    }
                    int i12 = i7 + 2;
                    byte b9 = bArr[i9];
                    if (b9 <= -65 && ((b7 != -32 || b9 >= -96) && (b7 != -19 || b9 < -96))) {
                        i7 += 3;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return -1;
                }
                i7 = i9;
            }
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        String decodeUtf8(byte[] bArr, int i7, int i8) throws InvalidProtocolBufferException {
            if ((i7 | i8 | ((bArr.length - i7) - i8)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i8)));
            }
            int i9 = i7 + i8;
            char[] cArr = new char[i8];
            int i10 = 0;
            while (i7 < i9) {
                byte b7 = bArr[i7];
                if (!DecodeUtil.isOneByte(b7)) {
                    break;
                }
                i7++;
                DecodeUtil.handleOneByte(b7, cArr, i10);
                i10++;
            }
            int i11 = i10;
            while (i7 < i9) {
                int i12 = i7 + 1;
                byte b8 = bArr[i7];
                if (DecodeUtil.isOneByte(b8)) {
                    int i13 = i11 + 1;
                    DecodeUtil.handleOneByte(b8, cArr, i11);
                    while (i12 < i9) {
                        byte b9 = bArr[i12];
                        if (!DecodeUtil.isOneByte(b9)) {
                            break;
                        }
                        i12++;
                        DecodeUtil.handleOneByte(b9, cArr, i13);
                        i13++;
                    }
                    i11 = i13;
                    i7 = i12;
                } else if (DecodeUtil.isTwoBytes(b8)) {
                    if (i12 >= i9) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i7 += 2;
                    DecodeUtil.handleTwoBytes(b8, bArr[i12], cArr, i11);
                    i11++;
                } else if (DecodeUtil.isThreeBytes(b8)) {
                    if (i12 >= i9 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i14 = i7 + 2;
                    i7 += 3;
                    DecodeUtil.handleThreeBytes(b8, bArr[i12], bArr[i14], cArr, i11);
                    i11++;
                } else {
                    if (i12 >= i9 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b10 = bArr[i12];
                    int i15 = i7 + 3;
                    byte b11 = bArr[i7 + 2];
                    i7 += 4;
                    DecodeUtil.handleFourBytes(b8, b10, b11, bArr[i15], cArr, i11);
                    i11 += 2;
                }
            }
            return new String(cArr, 0, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        String decodeUtf8Direct(ByteBuffer byteBuffer, int i7, int i8) throws InvalidProtocolBufferException {
            return decodeUtf8Default(byteBuffer, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        int encodeUtf8(CharSequence charSequence, byte[] bArr, int i7, int i8) {
            int i9;
            int i10;
            char cCharAt;
            int length = charSequence.length();
            int i11 = i8 + i7;
            int i12 = 0;
            while (i12 < length && (i10 = i12 + i7) < i11 && (cCharAt = charSequence.charAt(i12)) < 128) {
                bArr[i10] = (byte) cCharAt;
                i12++;
            }
            if (i12 == length) {
                return i7 + length;
            }
            int i13 = i7 + i12;
            while (i12 < length) {
                char cCharAt2 = charSequence.charAt(i12);
                if (cCharAt2 < 128 && i13 < i11) {
                    bArr[i13] = (byte) cCharAt2;
                    i13++;
                } else if (cCharAt2 < 2048 && i13 <= i11 - 2) {
                    int i14 = i13 + 1;
                    bArr[i13] = (byte) ((cCharAt2 >>> 6) | 960);
                    i13 += 2;
                    bArr[i14] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i13 > i11 - 3) {
                        if (i13 > i11 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i9 = i12 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i9)))) {
                                throw new UnpairedSurrogateException(i12, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i13);
                        }
                        int i15 = i12 + 1;
                        if (i15 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i15);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i13] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                bArr[i13 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i16 = i13 + 3;
                                bArr[i13 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i13 += 4;
                                bArr[i16] = (byte) ((codePoint & 63) | 128);
                                i12 = i15;
                            } else {
                                i12 = i15;
                            }
                        }
                        throw new UnpairedSurrogateException(i12 - 1, length);
                    }
                    bArr[i13] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i17 = i13 + 2;
                    bArr[i13 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i13 += 3;
                    bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
                }
                i12++;
            }
            return i13;
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer) {
            encodeUtf8Default(charSequence, byteBuffer);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int partialIsValidUtf8(int r7, byte[] r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L86
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1c
                r7 = -62
                if (r0 < r7) goto L1b
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
                goto L1b
            L18:
                r9 = r7
                goto L86
            L1b:
                return r2
            L1c:
                r4 = -16
                if (r0 >= r4) goto L49
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L34
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r7 < r10) goto L31
                int r7 = androidx.datastore.preferences.protobuf.Utf8.access$000(r0, r9)
                return r7
            L31:
                r5 = r9
                r9 = r7
                r7 = r5
            L34:
                if (r7 > r3) goto L48
                r4 = -96
                if (r0 != r1) goto L3c
                if (r7 < r4) goto L48
            L3c:
                r1 = -19
                if (r0 != r1) goto L42
                if (r7 >= r4) goto L48
            L42:
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
            L48:
                return r2
            L49:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L5c
                int r7 = r9 + 1
                r1 = r8[r9]
                if (r7 < r10) goto L5a
                int r7 = androidx.datastore.preferences.protobuf.Utf8.access$000(r0, r1)
                return r7
            L5a:
                r9 = 0
                goto L62
            L5c:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L62:
                if (r9 != 0) goto L72
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r9 < r10) goto L6f
                int r7 = androidx.datastore.preferences.protobuf.Utf8.access$100(r0, r1, r7)
                return r7
            L6f:
                r5 = r9
                r9 = r7
                r7 = r5
            L72:
                if (r1 > r3) goto L85
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L85
                if (r9 > r3) goto L85
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r7 <= r3) goto L86
            L85:
                return r2
            L86:
                int r7 = partialIsValidUtf8(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Utf8.SafeProcessor.partialIsValidUtf8(int, byte[], int, int):int");
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        int partialIsValidUtf8Direct(int i7, ByteBuffer byteBuffer, int i8, int i9) {
            return partialIsValidUtf8Default(i7, byteBuffer, i8, i9);
        }

        private static int partialIsValidUtf8(byte[] bArr, int i7, int i8) {
            while (i7 < i8 && bArr[i7] >= 0) {
                i7++;
            }
            if (i7 >= i8) {
                return 0;
            }
            return partialIsValidUtf8NonAscii(bArr, i7, i8);
        }
    }
}
