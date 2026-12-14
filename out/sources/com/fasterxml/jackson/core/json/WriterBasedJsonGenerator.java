package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.io.CharTypes;
import com.fasterxml.jackson.core.io.CharacterEscapes;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.NumberOutput;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class WriterBasedJsonGenerator extends JsonGeneratorImpl {
    protected static final char[] HEX_CHARS = CharTypes.copyHexChars();
    protected static final int SHORT_WRITE = 32;
    protected SerializableString _currentEscape;
    protected char[] _entityBuffer;
    protected char[] _outputBuffer;
    protected int _outputEnd;
    protected int _outputHead;
    protected int _outputTail;
    protected final Writer _writer;

    public WriterBasedJsonGenerator(IOContext iOContext, int i7, ObjectCodec objectCodec, Writer writer) {
        super(iOContext, i7, objectCodec);
        this._outputHead = 0;
        this._outputTail = 0;
        this._writer = writer;
        char[] cArrAllocConcatBuffer = iOContext.allocConcatBuffer();
        this._outputBuffer = cArrAllocConcatBuffer;
        this._outputEnd = cArrAllocConcatBuffer.length;
    }

    private char[] _allocateEntityBuffer() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u', 0, 0, 0, 0};
        this._entityBuffer = cArr;
        return cArr;
    }

    private void _appendCharacterEscape(char c7, int i7) throws IOException {
        String value;
        int i8;
        if (i7 >= 0) {
            if (this._outputTail + 2 > this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr = this._outputBuffer;
            int i9 = this._outputTail;
            cArr[i9] = '\\';
            this._outputTail = i9 + 2;
            cArr[i9 + 1] = (char) i7;
            return;
        }
        if (i7 == -2) {
            SerializableString serializableString = this._currentEscape;
            if (serializableString == null) {
                value = this._characterEscapes.getEscapeSequence(c7).getValue();
            } else {
                value = serializableString.getValue();
                this._currentEscape = null;
            }
            int length = value.length();
            if (this._outputTail + length > this._outputEnd) {
                _flushBuffer();
                if (length > this._outputEnd) {
                    this._writer.write(value);
                    return;
                }
            }
            value.getChars(0, length, this._outputBuffer, this._outputTail);
            this._outputTail += length;
            return;
        }
        if (this._outputTail + 2 > this._outputEnd) {
            _flushBuffer();
        }
        int i10 = this._outputTail;
        char[] cArr2 = this._outputBuffer;
        cArr2[i10] = '\\';
        int i11 = i10 + 2;
        cArr2[i10 + 1] = 'u';
        if (c7 > 255) {
            int i12 = c7 >> '\b';
            int i13 = i10 + 3;
            char[] cArr3 = HEX_CHARS;
            cArr2[i11] = cArr3[(i12 & 255) >> 4];
            i8 = i10 + 4;
            cArr2[i13] = cArr3[i12 & 15];
            c7 = (char) (c7 & 255);
        } else {
            int i14 = i10 + 3;
            cArr2[i11] = '0';
            i8 = i10 + 4;
            cArr2[i14] = '0';
        }
        int i15 = i8 + 1;
        char[] cArr4 = HEX_CHARS;
        cArr2[i8] = cArr4[c7 >> 4];
        cArr2[i15] = cArr4[c7 & 15];
        this._outputTail = i15;
    }

    private void _prependOrWriteCharacterEscape(char c7, int i7) throws IOException {
        String value;
        int i8;
        if (i7 >= 0) {
            int i9 = this._outputTail;
            if (i9 >= 2) {
                int i10 = i9 - 2;
                this._outputHead = i10;
                char[] cArr = this._outputBuffer;
                cArr[i10] = '\\';
                cArr[i9 - 1] = (char) i7;
                return;
            }
            char[] cArr_allocateEntityBuffer = this._entityBuffer;
            if (cArr_allocateEntityBuffer == null) {
                cArr_allocateEntityBuffer = _allocateEntityBuffer();
            }
            this._outputHead = this._outputTail;
            cArr_allocateEntityBuffer[1] = (char) i7;
            this._writer.write(cArr_allocateEntityBuffer, 0, 2);
            return;
        }
        if (i7 == -2) {
            SerializableString serializableString = this._currentEscape;
            if (serializableString == null) {
                value = this._characterEscapes.getEscapeSequence(c7).getValue();
            } else {
                value = serializableString.getValue();
                this._currentEscape = null;
            }
            int length = value.length();
            int i11 = this._outputTail;
            if (i11 < length) {
                this._outputHead = i11;
                this._writer.write(value);
                return;
            } else {
                int i12 = i11 - length;
                this._outputHead = i12;
                value.getChars(0, length, this._outputBuffer, i12);
                return;
            }
        }
        int i13 = this._outputTail;
        if (i13 < 6) {
            char[] cArr_allocateEntityBuffer2 = this._entityBuffer;
            if (cArr_allocateEntityBuffer2 == null) {
                cArr_allocateEntityBuffer2 = _allocateEntityBuffer();
            }
            this._outputHead = this._outputTail;
            if (c7 <= 255) {
                char[] cArr2 = HEX_CHARS;
                cArr_allocateEntityBuffer2[6] = cArr2[c7 >> 4];
                cArr_allocateEntityBuffer2[7] = cArr2[c7 & 15];
                this._writer.write(cArr_allocateEntityBuffer2, 2, 6);
                return;
            }
            int i14 = c7 >> '\b';
            char[] cArr3 = HEX_CHARS;
            cArr_allocateEntityBuffer2[10] = cArr3[(i14 & 255) >> 4];
            cArr_allocateEntityBuffer2[11] = cArr3[i14 & 15];
            cArr_allocateEntityBuffer2[12] = cArr3[(c7 & 255) >> 4];
            cArr_allocateEntityBuffer2[13] = cArr3[c7 & 15];
            this._writer.write(cArr_allocateEntityBuffer2, 8, 6);
            return;
        }
        char[] cArr4 = this._outputBuffer;
        int i15 = i13 - 6;
        this._outputHead = i15;
        cArr4[i15] = '\\';
        cArr4[i13 - 5] = 'u';
        if (c7 > 255) {
            int i16 = c7 >> '\b';
            char[] cArr5 = HEX_CHARS;
            cArr4[i13 - 4] = cArr5[(i16 & 255) >> 4];
            i8 = i13 - 3;
            cArr4[i8] = cArr5[i16 & 15];
            c7 = (char) (c7 & 255);
        } else {
            cArr4[i13 - 4] = '0';
            i8 = i13 - 3;
            cArr4[i8] = '0';
        }
        char[] cArr6 = HEX_CHARS;
        cArr4[i8 + 1] = cArr6[c7 >> 4];
        cArr4[i8 + 2] = cArr6[c7 & 15];
    }

    private int _readMore(InputStream inputStream, byte[] bArr, int i7, int i8, int i9) throws IOException {
        int i10 = 0;
        while (i7 < i8) {
            bArr[i10] = bArr[i7];
            i10++;
            i7++;
        }
        int iMin = Math.min(i9, bArr.length);
        do {
            int i11 = inputStream.read(bArr, i10, iMin - i10);
            if (i11 < 0) {
                return i10;
            }
            i10 += i11;
        } while (i10 < 3);
        return i10;
    }

    private void _writeLongString(String str) throws IOException {
        _flushBuffer();
        int length = str.length();
        int i7 = 0;
        while (true) {
            int i8 = this._outputEnd;
            if (i7 + i8 > length) {
                i8 = length - i7;
            }
            int i9 = i7 + i8;
            str.getChars(i7, i9, this._outputBuffer, 0);
            if (this._characterEscapes != null) {
                _writeSegmentCustom(i8);
            } else {
                int i10 = this._maximumNonEscapedChar;
                if (i10 != 0) {
                    _writeSegmentASCII(i8, i10);
                } else {
                    _writeSegment(i8);
                }
            }
            if (i9 >= length) {
                return;
            } else {
                i7 = i9;
            }
        }
    }

    private void _writeNull() throws IOException {
        if (this._outputTail + 4 >= this._outputEnd) {
            _flushBuffer();
        }
        int i7 = this._outputTail;
        char[] cArr = this._outputBuffer;
        cArr[i7] = 'n';
        cArr[i7 + 1] = 'u';
        cArr[i7 + 2] = 'l';
        cArr[i7 + 3] = 'l';
        this._outputTail = i7 + 4;
    }

    private void _writeQuotedInt(int i7) throws IOException {
        if (this._outputTail + 13 >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i8 = this._outputTail;
        int i9 = i8 + 1;
        this._outputTail = i9;
        cArr[i8] = '\"';
        int iOutputInt = NumberOutput.outputInt(i7, cArr, i9);
        char[] cArr2 = this._outputBuffer;
        this._outputTail = iOutputInt + 1;
        cArr2[iOutputInt] = '\"';
    }

    private void _writeQuotedLong(long j7) throws IOException {
        if (this._outputTail + 23 >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i7 = this._outputTail;
        int i8 = i7 + 1;
        this._outputTail = i8;
        cArr[i7] = '\"';
        int iOutputLong = NumberOutput.outputLong(j7, cArr, i8);
        char[] cArr2 = this._outputBuffer;
        this._outputTail = iOutputLong + 1;
        cArr2[iOutputLong] = '\"';
    }

    private void _writeQuotedRaw(Object obj) throws IOException {
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i7 = this._outputTail;
        this._outputTail = i7 + 1;
        cArr[i7] = '\"';
        writeRaw(obj.toString());
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i8 = this._outputTail;
        this._outputTail = i8 + 1;
        cArr2[i8] = '\"';
    }

    private void _writeSegment(int i7) throws IOException {
        char[] cArr;
        char c7;
        int[] iArr = this._outputEscapes;
        int length = iArr.length;
        int i8 = 0;
        int i_prependOrWriteCharacterEscape = 0;
        while (i8 < i7) {
            do {
                cArr = this._outputBuffer;
                c7 = cArr[i8];
                if (c7 < length && iArr[c7] != 0) {
                    break;
                } else {
                    i8++;
                }
            } while (i8 < i7);
            int i9 = i8 - i_prependOrWriteCharacterEscape;
            if (i9 > 0) {
                this._writer.write(cArr, i_prependOrWriteCharacterEscape, i9);
                if (i8 >= i7) {
                    return;
                }
            }
            i8++;
            i_prependOrWriteCharacterEscape = _prependOrWriteCharacterEscape(this._outputBuffer, i8, i7, c7, iArr[c7]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d A[PHI: r4
  0x001d: PHI (r4v5 int) = (r4v2 int), (r4v6 int) binds: [B:9:0x0019, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    private void _writeSegmentASCII(int i7, int i8) throws IOException {
        char[] cArr;
        char c7;
        int[] iArr = this._outputEscapes;
        int iMin = Math.min(iArr.length, i8 + 1);
        int i9 = 0;
        int i_prependOrWriteCharacterEscape = 0;
        int i10 = 0;
        while (i9 < i7) {
            do {
                cArr = this._outputBuffer;
                c7 = cArr[i9];
                if (c7 < iMin) {
                    i10 = iArr[c7];
                    if (i10 != 0) {
                        break;
                    } else {
                        i9++;
                    }
                } else {
                    if (c7 > i8) {
                        i10 = -1;
                        break;
                    }
                    i9++;
                }
            } while (i9 < i7);
            int i11 = i9 - i_prependOrWriteCharacterEscape;
            if (i11 > 0) {
                this._writer.write(cArr, i_prependOrWriteCharacterEscape, i11);
                if (i9 >= i7) {
                    return;
                }
            }
            i9++;
            i_prependOrWriteCharacterEscape = _prependOrWriteCharacterEscape(this._outputBuffer, i9, i7, c7, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031 A[PHI: r6
  0x0031: PHI (r6v6 int) = (r6v2 int), (r6v7 int) binds: [B:15:0x002d, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    private void _writeSegmentCustom(int i7) throws IOException {
        char c7;
        int[] iArr = this._outputEscapes;
        int i8 = this._maximumNonEscapedChar;
        if (i8 < 1) {
            i8 = 65535;
        }
        int iMin = Math.min(iArr.length, i8 + 1);
        CharacterEscapes characterEscapes = this._characterEscapes;
        int i9 = 0;
        int i_prependOrWriteCharacterEscape = 0;
        int i10 = 0;
        while (i9 < i7) {
            do {
                c7 = this._outputBuffer[i9];
                if (c7 < iMin) {
                    i10 = iArr[c7];
                    if (i10 != 0) {
                        break;
                    } else {
                        i9++;
                    }
                } else {
                    if (c7 > i8) {
                        i10 = -1;
                        break;
                    }
                    SerializableString escapeSequence = characterEscapes.getEscapeSequence(c7);
                    this._currentEscape = escapeSequence;
                    if (escapeSequence != null) {
                        i10 = -2;
                        break;
                    }
                    i9++;
                }
            } while (i9 < i7);
            int i11 = i9 - i_prependOrWriteCharacterEscape;
            if (i11 > 0) {
                this._writer.write(this._outputBuffer, i_prependOrWriteCharacterEscape, i11);
                if (i9 >= i7) {
                    return;
                }
            }
            i9++;
            i_prependOrWriteCharacterEscape = _prependOrWriteCharacterEscape(this._outputBuffer, i9, i7, c7, i10);
        }
    }

    private void _writeString(String str) throws IOException {
        int length = str.length();
        int i7 = this._outputEnd;
        if (length > i7) {
            _writeLongString(str);
            return;
        }
        if (this._outputTail + length > i7) {
            _flushBuffer();
        }
        str.getChars(0, length, this._outputBuffer, this._outputTail);
        if (this._characterEscapes != null) {
            _writeStringCustom(length);
            return;
        }
        int i8 = this._maximumNonEscapedChar;
        if (i8 != 0) {
            _writeStringASCII(length, i8);
        } else {
            _writeString2(length);
        }
    }

    private void _writeString2(int i7) throws IOException {
        int i8;
        int i9 = this._outputTail + i7;
        int[] iArr = this._outputEscapes;
        int length = iArr.length;
        while (this._outputTail < i9) {
            do {
                char[] cArr = this._outputBuffer;
                int i10 = this._outputTail;
                char c7 = cArr[i10];
                if (c7 >= length || iArr[c7] == 0) {
                    i8 = i10 + 1;
                    this._outputTail = i8;
                } else {
                    int i11 = this._outputHead;
                    int i12 = i10 - i11;
                    if (i12 > 0) {
                        this._writer.write(cArr, i11, i12);
                    }
                    char[] cArr2 = this._outputBuffer;
                    int i13 = this._outputTail;
                    this._outputTail = i13 + 1;
                    char c8 = cArr2[i13];
                    _prependOrWriteCharacterEscape(c8, iArr[c8]);
                }
            } while (i8 < i9);
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:22:0x002a A[SYNTHETIC] */
    private void _writeStringASCII(int i7, int i8) throws IOException {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = this._outputTail + i7;
        int[] iArr = this._outputEscapes;
        int iMin = Math.min(iArr.length, i8 + 1);
        while (this._outputTail < i13) {
            do {
                char[] cArr = this._outputBuffer;
                int i14 = this._outputTail;
                char c7 = cArr[i14];
                if (c7 < iMin) {
                    i9 = iArr[c7];
                    if (i9 != 0) {
                        i10 = this._outputHead;
                        i11 = i14 - i10;
                        if (i11 > 0) {
                            this._writer.write(cArr, i10, i11);
                        }
                        this._outputTail++;
                        _prependOrWriteCharacterEscape(c7, i9);
                    }
                    i12 = i14 + 1;
                    this._outputTail = i12;
                } else {
                    if (c7 > i8) {
                        i9 = -1;
                        i10 = this._outputHead;
                        i11 = i14 - i10;
                        if (i11 > 0) {
                            this._writer.write(cArr, i10, i11);
                        }
                        this._outputTail++;
                        _prependOrWriteCharacterEscape(c7, i9);
                    }
                    i12 = i14 + 1;
                    this._outputTail = i12;
                }
            } while (i12 < i13);
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[SYNTHETIC] */
    private void _writeStringCustom(int i7) throws IOException {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = this._outputTail + i7;
        int[] iArr = this._outputEscapes;
        int i13 = this._maximumNonEscapedChar;
        if (i13 < 1) {
            i13 = 65535;
        }
        int iMin = Math.min(iArr.length, i13 + 1);
        CharacterEscapes characterEscapes = this._characterEscapes;
        while (this._outputTail < i12) {
            do {
                char c7 = this._outputBuffer[this._outputTail];
                if (c7 < iMin) {
                    i8 = iArr[c7];
                    if (i8 != 0) {
                        int i14 = this._outputTail;
                        i9 = this._outputHead;
                        i10 = i14 - i9;
                        if (i10 > 0) {
                            this._writer.write(this._outputBuffer, i9, i10);
                        }
                        this._outputTail++;
                        _prependOrWriteCharacterEscape(c7, i8);
                    }
                    i11 = this._outputTail + 1;
                    this._outputTail = i11;
                } else {
                    if (c7 > i13) {
                        i8 = -1;
                    } else {
                        SerializableString escapeSequence = characterEscapes.getEscapeSequence(c7);
                        this._currentEscape = escapeSequence;
                        if (escapeSequence != null) {
                            i8 = -2;
                        }
                        i11 = this._outputTail + 1;
                        this._outputTail = i11;
                    }
                    int i15 = this._outputTail;
                    i9 = this._outputHead;
                    i10 = i15 - i9;
                    if (i10 > 0) {
                        this._writer.write(this._outputBuffer, i9, i10);
                    }
                    this._outputTail++;
                    _prependOrWriteCharacterEscape(c7, i8);
                }
            } while (i11 < i12);
            return;
        }
    }

    private void writeRawLong(String str) throws IOException {
        int i7 = this._outputEnd;
        int i8 = this._outputTail;
        int i9 = i7 - i8;
        str.getChars(0, i9, this._outputBuffer, i8);
        this._outputTail += i9;
        _flushBuffer();
        int length = str.length() - i9;
        while (true) {
            int i10 = this._outputEnd;
            if (length <= i10) {
                str.getChars(i9, i9 + length, this._outputBuffer, 0);
                this._outputHead = 0;
                this._outputTail = length;
                return;
            } else {
                int i11 = i9 + i10;
                str.getChars(i9, i11, this._outputBuffer, 0);
                this._outputHead = 0;
                this._outputTail = i10;
                _flushBuffer();
                length -= i10;
                i9 = i11;
            }
        }
    }

    protected void _flushBuffer() throws IOException {
        int i7 = this._outputTail;
        int i8 = this._outputHead;
        int i9 = i7 - i8;
        if (i9 > 0) {
            this._outputHead = 0;
            this._outputTail = 0;
            this._writer.write(this._outputBuffer, i8, i9);
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase
    protected void _releaseBuffers() {
        char[] cArr = this._outputBuffer;
        if (cArr != null) {
            this._outputBuffer = null;
            this._ioContext.releaseConcatBuffer(cArr);
        }
    }

    protected void _verifyPrettyValueWrite(String str, int i7) throws IOException {
        if (i7 == 0) {
            if (this._writeContext.inArray()) {
                this._cfgPrettyPrinter.beforeArrayValues(this);
                return;
            } else {
                if (this._writeContext.inObject()) {
                    this._cfgPrettyPrinter.beforeObjectEntries(this);
                    return;
                }
                return;
            }
        }
        if (i7 == 1) {
            this._cfgPrettyPrinter.writeArrayValueSeparator(this);
            return;
        }
        if (i7 == 2) {
            this._cfgPrettyPrinter.writeObjectFieldValueSeparator(this);
        } else if (i7 != 3) {
            _cantHappen();
        } else {
            this._cfgPrettyPrinter.writeRootValueSeparator(this);
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase
    protected void _verifyValueWrite(String str) throws IOException {
        char c7;
        SerializableString serializableString;
        int iWriteValue = this._writeContext.writeValue();
        if (iWriteValue == 5) {
            _reportError("Can not " + str + ", expecting field name");
        }
        if (this._cfgPrettyPrinter != null) {
            _verifyPrettyValueWrite(str, iWriteValue);
            return;
        }
        if (iWriteValue == 1) {
            c7 = ',';
        } else {
            if (iWriteValue != 2) {
                if (iWriteValue == 3 && (serializableString = this._rootValueSeparator) != null) {
                    writeRaw(serializableString.getValue());
                    return;
                }
                return;
            }
            c7 = ':';
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i7 = this._outputTail;
        cArr[i7] = c7;
        this._outputTail = i7 + 1;
    }

    protected void _writeBinary(Base64Variant base64Variant, byte[] bArr, int i7, int i8) throws IOException {
        int iEncodeBase64Chunk;
        int i9 = i8 - 3;
        int i10 = this._outputEnd - 6;
        int maxLineLength = base64Variant.getMaxLineLength();
        loop0: while (true) {
            int i11 = maxLineLength >> 2;
            do {
                if (i7 > i9) {
                    break loop0;
                }
                if (this._outputTail > i10) {
                    _flushBuffer();
                }
                int i12 = i7 + 2;
                int i13 = ((bArr[i7 + 1] & 255) | (bArr[i7] << 8)) << 8;
                i7 += 3;
                iEncodeBase64Chunk = base64Variant.encodeBase64Chunk(i13 | (bArr[i12] & 255), this._outputBuffer, this._outputTail);
                this._outputTail = iEncodeBase64Chunk;
                i11--;
            } while (i11 > 0);
            char[] cArr = this._outputBuffer;
            cArr[iEncodeBase64Chunk] = '\\';
            this._outputTail = iEncodeBase64Chunk + 2;
            cArr[iEncodeBase64Chunk + 1] = 'n';
            maxLineLength = base64Variant.getMaxLineLength();
        }
        int i14 = i8 - i7;
        if (i14 > 0) {
            if (this._outputTail > i10) {
                _flushBuffer();
            }
            int i15 = i7 + 1;
            int i16 = bArr[i7] << 16;
            if (i14 == 2) {
                i16 |= (bArr[i15] & 255) << 8;
            }
            this._outputTail = base64Variant.encodeBase64Partial(i16, i14, this._outputBuffer, this._outputTail);
        }
    }

    protected void _writeFieldName(String str, boolean z6) throws IOException {
        if (this._cfgPrettyPrinter != null) {
            _writePPFieldName(str, z6);
            return;
        }
        if (this._outputTail + 1 >= this._outputEnd) {
            _flushBuffer();
        }
        if (z6) {
            char[] cArr = this._outputBuffer;
            int i7 = this._outputTail;
            this._outputTail = i7 + 1;
            cArr[i7] = ',';
        }
        if (!isEnabled(JsonGenerator.Feature.QUOTE_FIELD_NAMES)) {
            _writeString(str);
            return;
        }
        char[] cArr2 = this._outputBuffer;
        int i8 = this._outputTail;
        this._outputTail = i8 + 1;
        cArr2[i8] = '\"';
        _writeString(str);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr3 = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr3[i9] = '\"';
    }

    protected void _writePPFieldName(String str, boolean z6) throws IOException {
        if (z6) {
            this._cfgPrettyPrinter.writeObjectEntrySeparator(this);
        } else {
            this._cfgPrettyPrinter.beforeObjectEntries(this);
        }
        if (!isEnabled(JsonGenerator.Feature.QUOTE_FIELD_NAMES)) {
            _writeString(str);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i7 = this._outputTail;
        this._outputTail = i7 + 1;
        cArr[i7] = '\"';
        _writeString(str);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i8 = this._outputTail;
        this._outputTail = i8 + 1;
        cArr2[i8] = '\"';
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this._outputBuffer != null && isEnabled(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                JsonWriteContext outputContext = getOutputContext();
                if (!outputContext.inArray()) {
                    if (!outputContext.inObject()) {
                        break;
                    } else {
                        writeEndObject();
                    }
                } else {
                    writeEndArray();
                }
            }
        }
        _flushBuffer();
        if (this._writer != null) {
            if (this._ioContext.isResourceManaged() || isEnabled(JsonGenerator.Feature.AUTO_CLOSE_TARGET)) {
                this._writer.close();
            } else if (isEnabled(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
                this._writer.flush();
            }
        }
        _releaseBuffers();
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() throws IOException {
        _flushBuffer();
        if (this._writer == null || !isEnabled(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        this._writer.flush();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public Object getOutputTarget() {
        return this._writer;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeBinary(Base64Variant base64Variant, byte[] bArr, int i7, int i8) throws IOException {
        _verifyValueWrite("write binary value");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = '\"';
        _writeBinary(base64Variant, bArr, i7, i8 + i7);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i10 = this._outputTail;
        this._outputTail = i10 + 1;
        cArr2[i10] = '\"';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeBoolean(boolean z6) throws IOException {
        int i7;
        _verifyValueWrite("write boolean value");
        if (this._outputTail + 5 >= this._outputEnd) {
            _flushBuffer();
        }
        int i8 = this._outputTail;
        char[] cArr = this._outputBuffer;
        if (z6) {
            cArr[i8] = 't';
            cArr[i8 + 1] = 'r';
            cArr[i8 + 2] = 'u';
            i7 = i8 + 3;
            cArr[i7] = 'e';
        } else {
            cArr[i8] = 'f';
            cArr[i8 + 1] = 'a';
            cArr[i8 + 2] = 'l';
            cArr[i8 + 3] = 's';
            i7 = i8 + 4;
            cArr[i7] = 'e';
        }
        this._outputTail = i7 + 1;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeEndArray() throws IOException {
        if (!this._writeContext.inArray()) {
            _reportError("Current context not an ARRAY but " + this._writeContext.getTypeDesc());
        }
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeEndArray(this, this._writeContext.getEntryCount());
        } else {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr = this._outputBuffer;
            int i7 = this._outputTail;
            this._outputTail = i7 + 1;
            cArr[i7] = ']';
        }
        this._writeContext = this._writeContext.getParent();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeEndObject() throws IOException {
        if (!this._writeContext.inObject()) {
            _reportError("Current context not an object but " + this._writeContext.getTypeDesc());
        }
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeEndObject(this, this._writeContext.getEntryCount());
        } else {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr = this._outputBuffer;
            int i7 = this._outputTail;
            this._outputTail = i7 + 1;
            cArr[i7] = '}';
        }
        this._writeContext = this._writeContext.getParent();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeFieldName(String str) throws IOException {
        int iWriteFieldName = this._writeContext.writeFieldName(str);
        if (iWriteFieldName == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        _writeFieldName(str, iWriteFieldName == 1);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNull() throws IOException {
        _verifyValueWrite("write null value");
        _writeNull();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(int i7) throws IOException {
        _verifyValueWrite("write number");
        if (this._cfgNumbersAsStrings) {
            _writeQuotedInt(i7);
            return;
        }
        if (this._outputTail + 11 >= this._outputEnd) {
            _flushBuffer();
        }
        this._outputTail = NumberOutput.outputInt(i7, this._outputBuffer, this._outputTail);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(String str) throws IOException {
        int length = str.length();
        int i7 = this._outputEnd - this._outputTail;
        if (i7 == 0) {
            _flushBuffer();
            i7 = this._outputEnd - this._outputTail;
        }
        if (i7 < length) {
            writeRawLong(str);
        } else {
            str.getChars(0, length, this._outputBuffer, this._outputTail);
            this._outputTail += length;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRawUTF8String(byte[] bArr, int i7, int i8) throws IOException {
        _reportUnsupportedOperation();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeStartArray() throws IOException {
        _verifyValueWrite("start an array");
        this._writeContext = this._writeContext.createChildArrayContext();
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeStartArray(this);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i7 = this._outputTail;
        this._outputTail = i7 + 1;
        cArr[i7] = '[';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeStartObject() throws IOException {
        _verifyValueWrite("start an object");
        this._writeContext = this._writeContext.createChildObjectContext();
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeStartObject(this);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i7 = this._outputTail;
        this._outputTail = i7 + 1;
        cArr[i7] = '{';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeString(String str) throws IOException {
        _verifyValueWrite("write text value");
        if (str == null) {
            _writeNull();
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i7 = this._outputTail;
        this._outputTail = i7 + 1;
        cArr[i7] = '\"';
        _writeString(str);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i8 = this._outputTail;
        this._outputTail = i8 + 1;
        cArr2[i8] = '\"';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeUTF8String(byte[] bArr, int i7, int i8) throws IOException {
        _reportUnsupportedOperation();
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    public void writeFieldName(SerializableString serializableString) throws IOException {
        int iWriteFieldName = this._writeContext.writeFieldName(serializableString.getValue());
        if (iWriteFieldName == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        _writeFieldName(serializableString, iWriteFieldName == 1);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(long j7) throws IOException {
        _verifyValueWrite("write number");
        if (this._cfgNumbersAsStrings) {
            _writeQuotedLong(j7);
            return;
        }
        if (this._outputTail + 21 >= this._outputEnd) {
            _flushBuffer();
        }
        this._outputTail = NumberOutput.outputLong(j7, this._outputBuffer, this._outputTail);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(String str, int i7, int i8) throws IOException {
        int i9 = this._outputEnd - this._outputTail;
        if (i9 < i8) {
            _flushBuffer();
            i9 = this._outputEnd - this._outputTail;
        }
        if (i9 >= i8) {
            str.getChars(i7, i7 + i8, this._outputBuffer, this._outputTail);
            this._outputTail += i8;
        } else {
            writeRawLong(str.substring(i7, i8 + i7));
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    public int writeBinary(Base64Variant base64Variant, InputStream inputStream, int i7) throws IOException {
        _verifyValueWrite("write binary value");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i8 = this._outputTail;
        this._outputTail = i8 + 1;
        cArr[i8] = '\"';
        byte[] bArrAllocBase64Buffer = this._ioContext.allocBase64Buffer();
        try {
            if (i7 < 0) {
                i7 = _writeBinary(base64Variant, inputStream, bArrAllocBase64Buffer);
            } else {
                int i_writeBinary = _writeBinary(base64Variant, inputStream, bArrAllocBase64Buffer, i7);
                if (i_writeBinary > 0) {
                    _reportError("Too few bytes available: missing " + i_writeBinary + " bytes (out of " + i7 + ")");
                }
            }
            this._ioContext.releaseBase64Buffer(bArrAllocBase64Buffer);
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr2 = this._outputBuffer;
            int i9 = this._outputTail;
            this._outputTail = i9 + 1;
            cArr2[i9] = '\"';
            return i7;
        } catch (Throwable th) {
            this._ioContext.releaseBase64Buffer(bArrAllocBase64Buffer);
            throw th;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeString(char[] cArr, int i7, int i8) throws IOException {
        _verifyValueWrite("write text value");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr2[i9] = '\"';
        _writeString(cArr, i7, i8);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr3 = this._outputBuffer;
        int i10 = this._outputTail;
        this._outputTail = i10 + 1;
        cArr3[i10] = '\"';
    }

    private void _writeString(char[] cArr, int i7, int i8) throws IOException {
        if (this._characterEscapes != null) {
            _writeStringCustom(cArr, i7, i8);
            return;
        }
        int i9 = this._maximumNonEscapedChar;
        if (i9 != 0) {
            _writeStringASCII(cArr, i7, i8, i9);
            return;
        }
        int i10 = i8 + i7;
        int[] iArr = this._outputEscapes;
        int length = iArr.length;
        while (i7 < i10) {
            int i11 = i7;
            do {
                char c7 = cArr[i11];
                if (c7 < length && iArr[c7] != 0) {
                    break;
                } else {
                    i11++;
                }
            } while (i11 < i10);
            int i12 = i11 - i7;
            if (i12 < 32) {
                if (this._outputTail + i12 > this._outputEnd) {
                    _flushBuffer();
                }
                if (i12 > 0) {
                    System.arraycopy(cArr, i7, this._outputBuffer, this._outputTail, i12);
                    this._outputTail += i12;
                }
            } else {
                _flushBuffer();
                this._writer.write(cArr, i7, i12);
            }
            if (i11 >= i10) {
                return;
            }
            i7 = i11 + 1;
            char c8 = cArr[i11];
            _appendCharacterEscape(c8, iArr[c8]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b A[PHI: r2
  0x001b: PHI (r2v6 int) = (r2v3 int), (r2v7 int) binds: [B:10:0x0017, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    private void _writeStringASCII(char[] cArr, int i7, int i8, int i9) throws IOException {
        char c7;
        int i10 = i8 + i7;
        int[] iArr = this._outputEscapes;
        int iMin = Math.min(iArr.length, i9 + 1);
        int i11 = 0;
        while (i7 < i10) {
            int i12 = i7;
            do {
                c7 = cArr[i12];
                if (c7 < iMin) {
                    i11 = iArr[c7];
                    if (i11 != 0) {
                        break;
                    } else {
                        i12++;
                    }
                } else {
                    if (c7 > i9) {
                        i11 = -1;
                        break;
                    }
                    i12++;
                }
            } while (i12 < i10);
            int i13 = i12 - i7;
            if (i13 < 32) {
                if (this._outputTail + i13 > this._outputEnd) {
                    _flushBuffer();
                }
                if (i13 > 0) {
                    System.arraycopy(cArr, i7, this._outputBuffer, this._outputTail, i13);
                    this._outputTail += i13;
                }
            } else {
                _flushBuffer();
                this._writer.write(cArr, i7, i13);
            }
            if (i12 >= i10) {
                return;
            }
            i7 = i12 + 1;
            _appendCharacterEscape(c7, i11);
        }
    }

    protected void _writePPFieldName(SerializableString serializableString, boolean z6) throws IOException {
        if (z6) {
            this._cfgPrettyPrinter.writeObjectEntrySeparator(this);
        } else {
            this._cfgPrettyPrinter.beforeObjectEntries(this);
        }
        char[] cArrAsQuotedChars = serializableString.asQuotedChars();
        if (isEnabled(JsonGenerator.Feature.QUOTE_FIELD_NAMES)) {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr = this._outputBuffer;
            int i7 = this._outputTail;
            this._outputTail = i7 + 1;
            cArr[i7] = '\"';
            writeRaw(cArrAsQuotedChars, 0, cArrAsQuotedChars.length);
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr2 = this._outputBuffer;
            int i8 = this._outputTail;
            this._outputTail = i8 + 1;
            cArr2[i8] = '\"';
            return;
        }
        writeRaw(cArrAsQuotedChars, 0, cArrAsQuotedChars.length);
    }

    public void _writeFieldName(SerializableString serializableString, boolean z6) throws IOException {
        if (this._cfgPrettyPrinter != null) {
            _writePPFieldName(serializableString, z6);
            return;
        }
        if (this._outputTail + 1 >= this._outputEnd) {
            _flushBuffer();
        }
        if (z6) {
            char[] cArr = this._outputBuffer;
            int i7 = this._outputTail;
            this._outputTail = i7 + 1;
            cArr[i7] = ',';
        }
        char[] cArrAsQuotedChars = serializableString.asQuotedChars();
        if (!isEnabled(JsonGenerator.Feature.QUOTE_FIELD_NAMES)) {
            writeRaw(cArrAsQuotedChars, 0, cArrAsQuotedChars.length);
            return;
        }
        char[] cArr2 = this._outputBuffer;
        int i8 = this._outputTail;
        int i9 = i8 + 1;
        this._outputTail = i9;
        cArr2[i8] = '\"';
        int length = cArrAsQuotedChars.length;
        if (i9 + length + 1 >= this._outputEnd) {
            writeRaw(cArrAsQuotedChars, 0, length);
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr3 = this._outputBuffer;
            int i10 = this._outputTail;
            this._outputTail = i10 + 1;
            cArr3[i10] = '\"';
            return;
        }
        System.arraycopy(cArrAsQuotedChars, 0, cArr2, i9, length);
        int i11 = this._outputTail + length;
        char[] cArr4 = this._outputBuffer;
        this._outputTail = i11 + 1;
        cArr4[i11] = '\"';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(BigInteger bigInteger) throws IOException {
        _verifyValueWrite("write number");
        if (bigInteger == null) {
            _writeNull();
        } else if (this._cfgNumbersAsStrings) {
            _writeQuotedRaw(bigInteger);
        } else {
            writeRaw(bigInteger.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(SerializableString serializableString) throws IOException {
        writeRaw(serializableString.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f A[PHI: r4
  0x002f: PHI (r4v6 int) = (r4v2 int), (r4v7 int) binds: [B:16:0x002b, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    private void _writeStringCustom(char[] cArr, int i7, int i8) throws IOException {
        char c7;
        int i9 = i8 + i7;
        int[] iArr = this._outputEscapes;
        int i10 = this._maximumNonEscapedChar;
        if (i10 < 1) {
            i10 = 65535;
        }
        int iMin = Math.min(iArr.length, i10 + 1);
        CharacterEscapes characterEscapes = this._characterEscapes;
        int i11 = 0;
        while (i7 < i9) {
            int i12 = i7;
            do {
                c7 = cArr[i12];
                if (c7 < iMin) {
                    i11 = iArr[c7];
                    if (i11 != 0) {
                        break;
                    } else {
                        i12++;
                    }
                } else {
                    if (c7 > i10) {
                        i11 = -1;
                        break;
                    }
                    SerializableString escapeSequence = characterEscapes.getEscapeSequence(c7);
                    this._currentEscape = escapeSequence;
                    if (escapeSequence != null) {
                        i11 = -2;
                        break;
                    }
                    i12++;
                }
            } while (i12 < i9);
            int i13 = i12 - i7;
            if (i13 < 32) {
                if (this._outputTail + i13 > this._outputEnd) {
                    _flushBuffer();
                }
                if (i13 > 0) {
                    System.arraycopy(cArr, i7, this._outputBuffer, this._outputTail, i13);
                    this._outputTail += i13;
                }
            } else {
                _flushBuffer();
                this._writer.write(cArr, i7, i13);
            }
            if (i12 >= i9) {
                return;
            }
            i7 = i12 + 1;
            _appendCharacterEscape(c7, i11);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(char[] cArr, int i7, int i8) throws IOException {
        if (i8 < 32) {
            if (i8 > this._outputEnd - this._outputTail) {
                _flushBuffer();
            }
            System.arraycopy(cArr, i7, this._outputBuffer, this._outputTail, i8);
            this._outputTail += i8;
            return;
        }
        _flushBuffer();
        this._writer.write(cArr, i7, i8);
    }

    protected int _writeBinary(Base64Variant base64Variant, InputStream inputStream, byte[] bArr, int i7) throws IOException {
        int i_readMore;
        int i8 = this._outputEnd - 6;
        int i9 = 2;
        int i10 = -3;
        int i11 = i7;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        int i12 = 0;
        int i_readMore2 = 0;
        while (i11 > 2) {
            if (i12 > i10) {
                i_readMore2 = _readMore(inputStream, bArr, i12, i_readMore2, i11);
                if (i_readMore2 < 3) {
                    i12 = 0;
                    break;
                }
                i10 = i_readMore2 - 3;
                i12 = 0;
            }
            if (this._outputTail > i8) {
                _flushBuffer();
            }
            int i13 = i12 + 2;
            int i14 = ((bArr[i12 + 1] & 255) | (bArr[i12] << 8)) << 8;
            i12 += 3;
            i11 -= 3;
            int iEncodeBase64Chunk = base64Variant.encodeBase64Chunk(i14 | (bArr[i13] & 255), this._outputBuffer, this._outputTail);
            this._outputTail = iEncodeBase64Chunk;
            maxLineLength--;
            if (maxLineLength <= 0) {
                char[] cArr = this._outputBuffer;
                cArr[iEncodeBase64Chunk] = '\\';
                this._outputTail = iEncodeBase64Chunk + 2;
                cArr[iEncodeBase64Chunk + 1] = 'n';
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        if (i11 <= 0 || (i_readMore = _readMore(inputStream, bArr, i12, i_readMore2, i11)) <= 0) {
            return i11;
        }
        if (this._outputTail > i8) {
            _flushBuffer();
        }
        int i15 = bArr[0] << 16;
        if (1 < i_readMore) {
            i15 |= (bArr[1] & 255) << 8;
        } else {
            i9 = 1;
        }
        this._outputTail = base64Variant.encodeBase64Partial(i15, i9, this._outputBuffer, this._outputTail);
        return i11 - i9;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(double d7) throws IOException {
        if (!this._cfgNumbersAsStrings && ((!Double.isNaN(d7) && !Double.isInfinite(d7)) || !isEnabled(JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS))) {
            _verifyValueWrite("write number");
            writeRaw(String.valueOf(d7));
        } else {
            writeString(String.valueOf(d7));
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    public void writeString(SerializableString serializableString) throws IOException {
        _verifyValueWrite("write text value");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i7 = this._outputTail;
        this._outputTail = i7 + 1;
        cArr[i7] = '\"';
        char[] cArrAsQuotedChars = serializableString.asQuotedChars();
        int length = cArrAsQuotedChars.length;
        if (length < 32) {
            if (length > this._outputEnd - this._outputTail) {
                _flushBuffer();
            }
            System.arraycopy(cArrAsQuotedChars, 0, this._outputBuffer, this._outputTail, length);
            this._outputTail += length;
        } else {
            _flushBuffer();
            this._writer.write(cArrAsQuotedChars, 0, length);
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i8 = this._outputTail;
        this._outputTail = i8 + 1;
        cArr2[i8] = '\"';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(char c7) throws IOException {
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i7 = this._outputTail;
        this._outputTail = i7 + 1;
        cArr[i7] = c7;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(float f7) throws IOException {
        if (!this._cfgNumbersAsStrings && ((!Float.isNaN(f7) && !Float.isInfinite(f7)) || !isEnabled(JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS))) {
            _verifyValueWrite("write number");
            writeRaw(String.valueOf(f7));
        } else {
            writeString(String.valueOf(f7));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(BigDecimal bigDecimal) throws IOException {
        _verifyValueWrite("write number");
        if (bigDecimal == null) {
            _writeNull();
        } else if (this._cfgNumbersAsStrings) {
            _writeQuotedRaw(bigDecimal);
        } else {
            writeRaw(bigDecimal.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(String str) throws IOException {
        _verifyValueWrite("write number");
        if (this._cfgNumbersAsStrings) {
            _writeQuotedRaw(str);
        } else {
            writeRaw(str);
        }
    }

    protected int _writeBinary(Base64Variant base64Variant, InputStream inputStream, byte[] bArr) throws IOException {
        int i7 = this._outputEnd - 6;
        int i8 = 2;
        int i9 = -3;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        int i10 = 0;
        int i_readMore = 0;
        int i11 = 0;
        while (true) {
            if (i10 > i9) {
                i_readMore = _readMore(inputStream, bArr, i10, i_readMore, bArr.length);
                if (i_readMore < 3) {
                    break;
                }
                i9 = i_readMore - 3;
                i10 = 0;
            }
            if (this._outputTail > i7) {
                _flushBuffer();
            }
            int i12 = i10 + 2;
            int i13 = ((bArr[i10 + 1] & 255) | (bArr[i10] << 8)) << 8;
            i10 += 3;
            i11 += 3;
            int iEncodeBase64Chunk = base64Variant.encodeBase64Chunk(i13 | (bArr[i12] & 255), this._outputBuffer, this._outputTail);
            this._outputTail = iEncodeBase64Chunk;
            maxLineLength--;
            if (maxLineLength <= 0) {
                char[] cArr = this._outputBuffer;
                cArr[iEncodeBase64Chunk] = '\\';
                this._outputTail = iEncodeBase64Chunk + 2;
                cArr[iEncodeBase64Chunk + 1] = 'n';
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        if (i_readMore <= 0) {
            return i11;
        }
        if (this._outputTail > i7) {
            _flushBuffer();
        }
        int i14 = bArr[0] << 16;
        if (1 < i_readMore) {
            i14 |= (bArr[1] & 255) << 8;
        } else {
            i8 = 1;
        }
        int i15 = i11 + i8;
        this._outputTail = base64Variant.encodeBase64Partial(i14, i8, this._outputBuffer, this._outputTail);
        return i15;
    }

    private int _prependOrWriteCharacterEscape(char[] cArr, int i7, int i8, char c7, int i9) throws IOException {
        String value;
        int i10;
        if (i9 >= 0) {
            if (i7 > 1 && i7 < i8) {
                int i11 = i7 - 2;
                cArr[i11] = '\\';
                cArr[i7 - 1] = (char) i9;
                return i11;
            }
            char[] cArr_allocateEntityBuffer = this._entityBuffer;
            if (cArr_allocateEntityBuffer == null) {
                cArr_allocateEntityBuffer = _allocateEntityBuffer();
            }
            cArr_allocateEntityBuffer[1] = (char) i9;
            this._writer.write(cArr_allocateEntityBuffer, 0, 2);
            return i7;
        }
        if (i9 == -2) {
            SerializableString serializableString = this._currentEscape;
            if (serializableString == null) {
                value = this._characterEscapes.getEscapeSequence(c7).getValue();
            } else {
                value = serializableString.getValue();
                this._currentEscape = null;
            }
            int length = value.length();
            if (i7 >= length && i7 < i8) {
                int i12 = i7 - length;
                value.getChars(0, length, cArr, i12);
                return i12;
            }
            this._writer.write(value);
            return i7;
        }
        if (i7 > 5 && i7 < i8) {
            cArr[i7 - 6] = '\\';
            int i13 = i7 - 4;
            cArr[i7 - 5] = 'u';
            if (c7 > 255) {
                int i14 = c7 >> '\b';
                int i15 = i7 - 3;
                char[] cArr2 = HEX_CHARS;
                cArr[i13] = cArr2[(i14 & 255) >> 4];
                i10 = i7 - 2;
                cArr[i15] = cArr2[i14 & 15];
                c7 = (char) (c7 & 255);
            } else {
                int i16 = i7 - 3;
                cArr[i13] = '0';
                i10 = i7 - 2;
                cArr[i16] = '0';
            }
            char[] cArr3 = HEX_CHARS;
            cArr[i10] = cArr3[c7 >> 4];
            cArr[i10 + 1] = cArr3[c7 & 15];
            return i10 - 4;
        }
        char[] cArr_allocateEntityBuffer2 = this._entityBuffer;
        if (cArr_allocateEntityBuffer2 == null) {
            cArr_allocateEntityBuffer2 = _allocateEntityBuffer();
        }
        this._outputHead = this._outputTail;
        if (c7 > 255) {
            int i17 = c7 >> '\b';
            char[] cArr4 = HEX_CHARS;
            cArr_allocateEntityBuffer2[10] = cArr4[(i17 & 255) >> 4];
            cArr_allocateEntityBuffer2[11] = cArr4[i17 & 15];
            cArr_allocateEntityBuffer2[12] = cArr4[(c7 & 255) >> 4];
            cArr_allocateEntityBuffer2[13] = cArr4[c7 & 15];
            this._writer.write(cArr_allocateEntityBuffer2, 8, 6);
            return i7;
        }
        char[] cArr5 = HEX_CHARS;
        cArr_allocateEntityBuffer2[6] = cArr5[c7 >> 4];
        cArr_allocateEntityBuffer2[7] = cArr5[c7 & 15];
        this._writer.write(cArr_allocateEntityBuffer2, 2, 6);
        return i7;
    }
}
