package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.io.CharTypes;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.google.maps.android.BuildConfig;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public final class ReaderBasedJsonParser extends ParserBase {
    protected final int _hashSeed;
    protected char[] _inputBuffer;
    protected ObjectCodec _objectCodec;
    protected Reader _reader;
    protected final CharsToNameCanonicalizer _symbols;
    protected boolean _tokenIncomplete;

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.json.ReaderBasedJsonParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$fasterxml$jackson$core$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$com$fasterxml$jackson$core$JsonToken = iArr;
            try {
                iArr[JsonToken.FIELD_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ReaderBasedJsonParser(IOContext iOContext, int i7, Reader reader, ObjectCodec objectCodec, CharsToNameCanonicalizer charsToNameCanonicalizer) {
        super(iOContext, i7);
        this._tokenIncomplete = false;
        this._reader = reader;
        this._inputBuffer = iOContext.allocTokenBuffer();
        this._objectCodec = objectCodec;
        this._symbols = charsToNameCanonicalizer;
        this._hashSeed = charsToNameCanonicalizer.hashSeed();
    }

    private JsonToken _nextAfterName() {
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        this._currToken = jsonToken;
        return jsonToken;
    }

    private String _parseFieldName2(int i7, int i8, int i9) throws IOException {
        char c_decodeEscaped;
        this._textBuffer.resetWithShared(this._inputBuffer, i7, this._inputPtr - i7);
        char[] currentSegment = this._textBuffer.getCurrentSegment();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOF(": was expecting closing '" + ((char) i9) + "' for name");
            }
            char[] cArr = this._inputBuffer;
            int i10 = this._inputPtr;
            this._inputPtr = i10 + 1;
            char c7 = cArr[i10];
            if (c7 > '\\') {
                c_decodeEscaped = c7;
            } else if (c7 == '\\') {
                c_decodeEscaped = _decodeEscaped();
            } else {
                if (c7 <= i9) {
                    if (c7 == i9) {
                        this._textBuffer.setCurrentLength(currentSegmentSize);
                        TextBuffer textBuffer = this._textBuffer;
                        return this._symbols.findSymbol(textBuffer.getTextBuffer(), textBuffer.getTextOffset(), textBuffer.size(), i8);
                    }
                    if (c7 < ' ') {
                        _throwUnquotedSpace(c7, "name");
                    }
                }
                c_decodeEscaped = c7;
            }
            i8 = (i8 * 33) + c7;
            int i11 = currentSegmentSize + 1;
            currentSegment[currentSegmentSize] = c_decodeEscaped;
            if (i11 >= currentSegment.length) {
                currentSegment = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            } else {
                currentSegmentSize = i11;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[SYNTHETIC] */
    private String _parseUnusualFieldName2(int i7, int i8, int[] iArr) throws IOException {
        int i9;
        this._textBuffer.resetWithShared(this._inputBuffer, i7, this._inputPtr - i7);
        char[] currentSegment = this._textBuffer.getCurrentSegment();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int length = iArr.length;
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                break;
            }
            char c7 = this._inputBuffer[this._inputPtr];
            if (c7 <= length) {
                if (iArr[c7] != 0) {
                    break;
                }
                this._inputPtr++;
                i8 = (i8 * 33) + c7;
                i9 = currentSegmentSize + 1;
                currentSegment[currentSegmentSize] = c7;
                if (i9 >= currentSegment.length) {
                    currentSegment = this._textBuffer.finishCurrentSegment();
                    currentSegmentSize = 0;
                } else {
                    currentSegmentSize = i9;
                }
            } else {
                if (!Character.isJavaIdentifierPart(c7)) {
                    break;
                }
                this._inputPtr++;
                i8 = (i8 * 33) + c7;
                i9 = currentSegmentSize + 1;
                currentSegment[currentSegmentSize] = c7;
                if (i9 >= currentSegment.length) {
                    currentSegment = this._textBuffer.finishCurrentSegment();
                    currentSegmentSize = 0;
                } else {
                    currentSegmentSize = i9;
                }
            }
        }
        this._textBuffer.setCurrentLength(currentSegmentSize);
        TextBuffer textBuffer = this._textBuffer;
        return this._symbols.findSymbol(textBuffer.getTextBuffer(), textBuffer.getTextOffset(), textBuffer.size(), i8);
    }

    private void _skipCComment() throws IOException {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                break;
            }
            char[] cArr = this._inputBuffer;
            int i7 = this._inputPtr;
            int i8 = i7 + 1;
            this._inputPtr = i8;
            char c7 = cArr[i7];
            if (c7 <= '*') {
                if (c7 == '*') {
                    if (i8 >= this._inputEnd && !loadMore()) {
                        break;
                    }
                    char[] cArr2 = this._inputBuffer;
                    int i9 = this._inputPtr;
                    if (cArr2[i9] == '/') {
                        this._inputPtr = i9 + 1;
                        return;
                    }
                } else if (c7 < ' ') {
                    if (c7 == '\n') {
                        _skipLF();
                    } else if (c7 == '\r') {
                        _skipCR();
                    } else if (c7 != '\t') {
                        _throwInvalidSpace(c7);
                    }
                }
            }
        }
        _reportInvalidEOF(" in a comment");
    }

    private void _skipComment() throws IOException {
        if (!isEnabled(JsonParser.Feature.ALLOW_COMMENTS)) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this._inputPtr >= this._inputEnd && !loadMore()) {
            _reportInvalidEOF(" in a comment");
        }
        char[] cArr = this._inputBuffer;
        int i7 = this._inputPtr;
        this._inputPtr = i7 + 1;
        char c7 = cArr[i7];
        if (c7 == '/') {
            _skipCppComment();
        } else if (c7 == '*') {
            _skipCComment();
        } else {
            _reportUnexpectedChar(c7, "was expecting either '*' or '/' for a comment");
        }
    }

    private void _skipCppComment() throws IOException {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                return;
            }
            char[] cArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            char c7 = cArr[i7];
            if (c7 < ' ') {
                if (c7 == '\n') {
                    _skipLF();
                    return;
                } else if (c7 == '\r') {
                    _skipCR();
                    return;
                } else if (c7 != '\t') {
                    _throwInvalidSpace(c7);
                }
            }
        }
    }

    private int _skipWS() throws IOException {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                throw _constructError("Unexpected end-of-input within/between " + this._parsingContext.getTypeDesc() + " entries");
            }
            char[] cArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            char c7 = cArr[i7];
            if (c7 > ' ') {
                if (c7 != '/') {
                    return c7;
                }
                _skipComment();
            } else if (c7 != ' ') {
                if (c7 == '\n') {
                    _skipLF();
                } else if (c7 == '\r') {
                    _skipCR();
                } else if (c7 != '\t') {
                    _throwInvalidSpace(c7);
                }
            }
        }
    }

    private int _skipWSOrEnd() throws IOException {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _handleEOF();
                return -1;
            }
            char[] cArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            char c7 = cArr[i7];
            if (c7 > ' ') {
                if (c7 != '/') {
                    return c7;
                }
                _skipComment();
            } else if (c7 != ' ') {
                if (c7 == '\n') {
                    _skipLF();
                } else if (c7 == '\r') {
                    _skipCR();
                } else if (c7 != '\t') {
                    _throwInvalidSpace(c7);
                }
            }
        }
    }

    private char _verifyNoLeadingZeroes() throws IOException {
        char c7;
        if ((this._inputPtr >= this._inputEnd && !loadMore()) || (c7 = this._inputBuffer[this._inputPtr]) < '0' || c7 > '9') {
            return '0';
        }
        if (!isEnabled(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
            reportInvalidNumber("Leading zeroes not allowed");
        }
        this._inputPtr++;
        if (c7 == '0') {
            do {
                if (this._inputPtr >= this._inputEnd && !loadMore()) {
                    break;
                }
                char[] cArr = this._inputBuffer;
                int i7 = this._inputPtr;
                c7 = cArr[i7];
                if (c7 < '0' || c7 > '9') {
                    return '0';
                }
                this._inputPtr = i7 + 1;
            } while (c7 == '0');
        }
        return c7;
    }

    private JsonToken parseNumberText2(boolean z6) throws IOException {
        int i7;
        char nextChar;
        boolean z7;
        int i8;
        char nextChar2;
        int i9;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int i10 = 0;
        if (z6) {
            cArrEmptyAndGetCurrentSegment[0] = '-';
            i7 = 1;
        } else {
            i7 = 0;
        }
        int i11 = this._inputPtr;
        if (i11 < this._inputEnd) {
            char[] cArr = this._inputBuffer;
            this._inputPtr = i11 + 1;
            nextChar = cArr[i11];
        } else {
            nextChar = getNextChar("No digit following minus sign");
        }
        if (nextChar == '0') {
            nextChar = _verifyNoLeadingZeroes();
        }
        int i12 = 0;
        while (true) {
            if (nextChar >= '0' && nextChar <= '9') {
                i12++;
                if (i7 >= cArrEmptyAndGetCurrentSegment.length) {
                    cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                    i7 = 0;
                }
                int i13 = i7 + 1;
                cArrEmptyAndGetCurrentSegment[i7] = nextChar;
                if (this._inputPtr >= this._inputEnd && !loadMore()) {
                    nextChar = 0;
                    i7 = i13;
                    z7 = true;
                    break;
                }
                char[] cArr2 = this._inputBuffer;
                int i14 = this._inputPtr;
                this._inputPtr = i14 + 1;
                nextChar = cArr2[i14];
                i7 = i13;
            } else {
                z7 = false;
                break;
            }
        }
        if (i12 == 0) {
            reportInvalidNumber("Missing integer part (next char " + ParserMinimalBase._getCharDesc(nextChar) + ")");
        }
        if (nextChar == '.') {
            cArrEmptyAndGetCurrentSegment[i7] = nextChar;
            i7++;
            i8 = 0;
            while (true) {
                if (this._inputPtr >= this._inputEnd && !loadMore()) {
                    z7 = true;
                    break;
                }
                char[] cArr3 = this._inputBuffer;
                int i15 = this._inputPtr;
                this._inputPtr = i15 + 1;
                nextChar = cArr3[i15];
                if (nextChar < '0' || nextChar > '9') {
                    break;
                }
                i8++;
                if (i7 >= cArrEmptyAndGetCurrentSegment.length) {
                    cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                    i7 = 0;
                }
                cArrEmptyAndGetCurrentSegment[i7] = nextChar;
                i7++;
            }
            if (i8 == 0) {
                reportUnexpectedNumberChar(nextChar, "Decimal point not followed by a digit");
            }
        } else {
            i8 = 0;
        }
        if (nextChar == 'e' || nextChar == 'E') {
            if (i7 >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                i7 = 0;
            }
            int i16 = i7 + 1;
            cArrEmptyAndGetCurrentSegment[i7] = nextChar;
            int i17 = this._inputPtr;
            if (i17 < this._inputEnd) {
                char[] cArr4 = this._inputBuffer;
                this._inputPtr = i17 + 1;
                nextChar2 = cArr4[i17];
            } else {
                nextChar2 = getNextChar("expected a digit for number exponent");
            }
            if (nextChar2 == '-' || nextChar2 == '+') {
                if (i16 >= cArrEmptyAndGetCurrentSegment.length) {
                    cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                    i16 = 0;
                }
                int i18 = i16 + 1;
                cArrEmptyAndGetCurrentSegment[i16] = nextChar2;
                int i19 = this._inputPtr;
                if (i19 < this._inputEnd) {
                    char[] cArr5 = this._inputBuffer;
                    this._inputPtr = i19 + 1;
                    nextChar2 = cArr5[i19];
                } else {
                    nextChar2 = getNextChar("expected a digit for number exponent");
                }
                i16 = i18;
            }
            int i20 = 0;
            while (true) {
                if (nextChar2 <= '9' && nextChar2 >= '0') {
                    i20++;
                    if (i16 >= cArrEmptyAndGetCurrentSegment.length) {
                        cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                        i16 = 0;
                    }
                    i9 = i16 + 1;
                    cArrEmptyAndGetCurrentSegment[i16] = nextChar2;
                    if (this._inputPtr >= this._inputEnd && !loadMore()) {
                        i10 = i20;
                        z7 = true;
                        break;
                    }
                    char[] cArr6 = this._inputBuffer;
                    int i21 = this._inputPtr;
                    this._inputPtr = i21 + 1;
                    nextChar2 = cArr6[i21];
                    i16 = i9;
                } else {
                    i10 = i20;
                    i9 = i16;
                    break;
                }
            }
            if (i10 == 0) {
                reportUnexpectedNumberChar(nextChar2, "Exponent indicator not followed by a digit");
            }
            i7 = i9;
        }
        if (!z7) {
            this._inputPtr--;
        }
        this._textBuffer.setCurrentLength(i7);
        return reset(z6, i12, i8, i10);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected void _closeInput() throws IOException {
        if (this._reader != null) {
            if (this._ioContext.isResourceManaged() || isEnabled(JsonParser.Feature.AUTO_CLOSE_SOURCE)) {
                this._reader.close();
            }
            this._reader = null;
        }
    }

    protected byte[] _decodeBase64(Base64Variant base64Variant) throws IOException {
        ByteArrayBuilder byteArrayBuilder_getByteArrayBuilder = _getByteArrayBuilder();
        while (true) {
            if (this._inputPtr >= this._inputEnd) {
                loadMoreGuaranteed();
            }
            char[] cArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            char c7 = cArr[i7];
            if (c7 > ' ') {
                int iDecodeBase64Char = base64Variant.decodeBase64Char(c7);
                if (iDecodeBase64Char < 0) {
                    if (c7 == '\"') {
                        return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                    }
                    iDecodeBase64Char = _decodeBase64Escape(base64Variant, c7, 0);
                    if (iDecodeBase64Char < 0) {
                        continue;
                    }
                }
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                char[] cArr2 = this._inputBuffer;
                int i8 = this._inputPtr;
                this._inputPtr = i8 + 1;
                char c8 = cArr2[i8];
                int iDecodeBase64Char2 = base64Variant.decodeBase64Char(c8);
                if (iDecodeBase64Char2 < 0) {
                    iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, c8, 1);
                }
                int i9 = (iDecodeBase64Char << 6) | iDecodeBase64Char2;
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                char[] cArr3 = this._inputBuffer;
                int i10 = this._inputPtr;
                this._inputPtr = i10 + 1;
                char c9 = cArr3[i10];
                int iDecodeBase64Char3 = base64Variant.decodeBase64Char(c9);
                if (iDecodeBase64Char3 < 0) {
                    if (iDecodeBase64Char3 != -2) {
                        if (c9 == '\"' && !base64Variant.usesPadding()) {
                            byteArrayBuilder_getByteArrayBuilder.append(i9 >> 4);
                            return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                        }
                        iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, c9, 2);
                    }
                    if (iDecodeBase64Char3 == -2) {
                        if (this._inputPtr >= this._inputEnd) {
                            loadMoreGuaranteed();
                        }
                        char[] cArr4 = this._inputBuffer;
                        int i11 = this._inputPtr;
                        this._inputPtr = i11 + 1;
                        char c10 = cArr4[i11];
                        if (!base64Variant.usesPaddingChar(c10)) {
                            throw reportInvalidBase64Char(base64Variant, c10, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                        byteArrayBuilder_getByteArrayBuilder.append(i9 >> 4);
                    }
                }
                int i12 = (i9 << 6) | iDecodeBase64Char3;
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                char[] cArr5 = this._inputBuffer;
                int i13 = this._inputPtr;
                this._inputPtr = i13 + 1;
                char c11 = cArr5[i13];
                int iDecodeBase64Char4 = base64Variant.decodeBase64Char(c11);
                if (iDecodeBase64Char4 < 0) {
                    if (iDecodeBase64Char4 != -2) {
                        if (c11 == '\"' && !base64Variant.usesPadding()) {
                            byteArrayBuilder_getByteArrayBuilder.appendTwoBytes(i12 >> 2);
                            return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                        }
                        iDecodeBase64Char4 = _decodeBase64Escape(base64Variant, c11, 3);
                    }
                    if (iDecodeBase64Char4 == -2) {
                        byteArrayBuilder_getByteArrayBuilder.appendTwoBytes(i12 >> 2);
                    }
                }
                byteArrayBuilder_getByteArrayBuilder.appendThreeBytes((i12 << 6) | iDecodeBase64Char4);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected char _decodeEscaped() throws IOException {
        if (this._inputPtr >= this._inputEnd && !loadMore()) {
            _reportInvalidEOF(" in character escape sequence");
        }
        char[] cArr = this._inputBuffer;
        int i7 = this._inputPtr;
        this._inputPtr = i7 + 1;
        char c7 = cArr[i7];
        if (c7 == '\"' || c7 == '/' || c7 == '\\') {
            return c7;
        }
        if (c7 == 'b') {
            return '\b';
        }
        if (c7 == 'f') {
            return '\f';
        }
        if (c7 == 'n') {
            return '\n';
        }
        if (c7 == 'r') {
            return '\r';
        }
        if (c7 == 't') {
            return '\t';
        }
        if (c7 != 'u') {
            return _handleUnrecognizedCharacterEscape(c7);
        }
        int i8 = 0;
        for (int i9 = 0; i9 < 4; i9++) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOF(" in character escape sequence");
            }
            char[] cArr2 = this._inputBuffer;
            int i10 = this._inputPtr;
            this._inputPtr = i10 + 1;
            char c8 = cArr2[i10];
            int iCharToHex = CharTypes.charToHex(c8);
            if (iCharToHex < 0) {
                _reportUnexpectedChar(c8, "expected a hex-digit for character escape sequence");
            }
            i8 = (i8 << 4) | iCharToHex;
        }
        return (char) i8;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected void _finishString() throws IOException {
        int i7 = this._inputPtr;
        int i8 = this._inputEnd;
        if (i7 < i8) {
            int[] inputCodeLatin1 = CharTypes.getInputCodeLatin1();
            int length = inputCodeLatin1.length;
            do {
                char[] cArr = this._inputBuffer;
                char c7 = cArr[i7];
                if (c7 < length && inputCodeLatin1[c7] != 0) {
                    if (c7 != '\"') {
                        break;
                    }
                    TextBuffer textBuffer = this._textBuffer;
                    int i9 = this._inputPtr;
                    textBuffer.resetWithShared(cArr, i9, i7 - i9);
                    this._inputPtr = i7 + 1;
                    return;
                }
                i7++;
            } while (i7 < i8);
        }
        TextBuffer textBuffer2 = this._textBuffer;
        char[] cArr2 = this._inputBuffer;
        int i10 = this._inputPtr;
        textBuffer2.resetWithCopy(cArr2, i10, i7 - i10);
        this._inputPtr = i7;
        _finishString2();
    }

    protected void _finishString2() throws IOException {
        char[] currentSegment = this._textBuffer.getCurrentSegment();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOF(": was expecting closing quote for a string value");
            }
            char[] cArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            char c_decodeEscaped = cArr[i7];
            if (c_decodeEscaped <= '\\') {
                if (c_decodeEscaped == '\\') {
                    c_decodeEscaped = _decodeEscaped();
                } else if (c_decodeEscaped <= '\"') {
                    if (c_decodeEscaped == '\"') {
                        this._textBuffer.setCurrentLength(currentSegmentSize);
                        return;
                    } else if (c_decodeEscaped < ' ') {
                        _throwUnquotedSpace(c_decodeEscaped, "string value");
                    }
                }
            }
            if (currentSegmentSize >= currentSegment.length) {
                currentSegment = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            currentSegment[currentSegmentSize] = c_decodeEscaped;
            currentSegmentSize++;
        }
    }

    protected String _getText2(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        int i7 = AnonymousClass1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[jsonToken.ordinal()];
        if (i7 != 1) {
            return (i7 == 2 || i7 == 3 || i7 == 4) ? this._textBuffer.contentsAsString() : jsonToken.asString();
        }
        return this._parsingContext.getCurrentName();
    }

    protected JsonToken _handleApostropheValue() throws IOException {
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOF(": was expecting closing quote for a string value");
            }
            char[] cArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            char c_decodeEscaped = cArr[i7];
            if (c_decodeEscaped <= '\\') {
                if (c_decodeEscaped == '\\') {
                    c_decodeEscaped = _decodeEscaped();
                } else if (c_decodeEscaped <= '\'') {
                    if (c_decodeEscaped == '\'') {
                        this._textBuffer.setCurrentLength(currentSegmentSize);
                        return JsonToken.VALUE_STRING;
                    }
                    if (c_decodeEscaped < ' ') {
                        _throwUnquotedSpace(c_decodeEscaped, "string value");
                    }
                }
            }
            if (currentSegmentSize >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            cArrEmptyAndGetCurrentSegment[currentSegmentSize] = c_decodeEscaped;
            currentSegmentSize++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ??, r9v1 ??, r9v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    protected com.fasterxml.jackson.core.JsonToken _handleInvalidNumberStart(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ??, r9v1 ??, r9v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    protected JsonToken _handleUnexpectedValue(int i7) throws IOException {
        if (i7 != 39) {
            if (i7 == 43) {
                if (this._inputPtr >= this._inputEnd && !loadMore()) {
                    _reportInvalidEOFInValue();
                }
                char[] cArr = this._inputBuffer;
                int i8 = this._inputPtr;
                this._inputPtr = i8 + 1;
                return _handleInvalidNumberStart(cArr[i8], false);
            }
            if (i7 == 78) {
                _matchToken("NaN", 1);
                if (isEnabled(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS)) {
                    return resetAsNaN("NaN", Double.NaN);
                }
                _reportError("Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
            }
        } else if (isEnabled(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return _handleApostropheValue();
        }
        _reportUnexpectedChar(i7, "expected a valid value (number, String, array, object, 'true', 'false' or 'null')");
        return null;
    }

    protected String _handleUnusualFieldName(int i7) throws IOException {
        if (i7 == 39 && isEnabled(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return _parseApostropheFieldName();
        }
        if (!isEnabled(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            _reportUnexpectedChar(i7, "was expecting double-quote to start field name");
        }
        int[] inputCodeLatin1JsNames = CharTypes.getInputCodeLatin1JsNames();
        int length = inputCodeLatin1JsNames.length;
        if (i7 >= length ? !Character.isJavaIdentifierPart((char) i7) : !(inputCodeLatin1JsNames[i7] == 0 && (i7 < 48 || i7 > 57))) {
            _reportUnexpectedChar(i7, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int i8 = this._inputPtr;
        int i9 = this._hashSeed;
        int i10 = this._inputEnd;
        if (i8 < i10) {
            do {
                char[] cArr = this._inputBuffer;
                char c7 = cArr[i8];
                if (c7 < length) {
                    if (inputCodeLatin1JsNames[c7] != 0) {
                        int i11 = this._inputPtr - 1;
                        this._inputPtr = i8;
                        return this._symbols.findSymbol(cArr, i11, i8 - i11, i9);
                    }
                } else if (!Character.isJavaIdentifierPart(c7)) {
                    int i12 = this._inputPtr - 1;
                    this._inputPtr = i8;
                    return this._symbols.findSymbol(this._inputBuffer, i12, i8 - i12, i9);
                }
                i9 = (i9 * 33) + c7;
                i8++;
            } while (i8 < i10);
        }
        int i13 = this._inputPtr - 1;
        this._inputPtr = i8;
        return _parseUnusualFieldName2(i13, i9, inputCodeLatin1JsNames);
    }

    protected void _matchToken(String str, int i7) throws IOException {
        int i8;
        char c7;
        int length = str.length();
        do {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOFInValue();
            }
            if (this._inputBuffer[this._inputPtr] != str.charAt(i7)) {
                _reportInvalidToken(str.substring(0, i7), "'null', 'true', 'false' or NaN");
            }
            i8 = this._inputPtr + 1;
            this._inputPtr = i8;
            i7++;
        } while (i7 < length);
        if ((i8 < this._inputEnd || loadMore()) && (c7 = this._inputBuffer[this._inputPtr]) >= '0' && c7 != ']' && c7 != '}' && Character.isJavaIdentifierPart(c7)) {
            _reportInvalidToken(str.substring(0, i7), "'null', 'true', 'false' or NaN");
        }
    }

    protected String _parseApostropheFieldName() throws IOException {
        int i7 = this._inputPtr;
        int i8 = this._hashSeed;
        int i9 = this._inputEnd;
        if (i7 < i9) {
            int[] inputCodeLatin1 = CharTypes.getInputCodeLatin1();
            int length = inputCodeLatin1.length;
            do {
                char[] cArr = this._inputBuffer;
                char c7 = cArr[i7];
                if (c7 != '\'') {
                    if (c7 < length && inputCodeLatin1[c7] != 0) {
                        break;
                    }
                    i8 = (i8 * 33) + c7;
                    i7++;
                } else {
                    int i10 = this._inputPtr;
                    this._inputPtr = i7 + 1;
                    return this._symbols.findSymbol(cArr, i10, i7 - i10, i8);
                }
            } while (i7 < i9);
        }
        int i11 = this._inputPtr;
        this._inputPtr = i7;
        return _parseFieldName2(i11, i8, 39);
    }

    protected String _parseFieldName(int i7) throws IOException {
        if (i7 != 34) {
            return _handleUnusualFieldName(i7);
        }
        int i8 = this._inputPtr;
        int i9 = this._hashSeed;
        int i10 = this._inputEnd;
        if (i8 < i10) {
            int[] inputCodeLatin1 = CharTypes.getInputCodeLatin1();
            int length = inputCodeLatin1.length;
            do {
                char[] cArr = this._inputBuffer;
                char c7 = cArr[i8];
                if (c7 < length && inputCodeLatin1[c7] != 0) {
                    if (c7 != '\"') {
                        break;
                    }
                    int i11 = this._inputPtr;
                    this._inputPtr = i8 + 1;
                    return this._symbols.findSymbol(cArr, i11, i8 - i11, i9);
                }
                i9 = (i9 * 33) + c7;
                i8++;
            } while (i8 < i10);
        }
        int i12 = this._inputPtr;
        this._inputPtr = i8;
        return _parseFieldName2(i12, i9, 34);
    }

    protected int _readBinary(Base64Variant base64Variant, OutputStream outputStream, byte[] bArr) throws IOException {
        int length = bArr.length - 3;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (this._inputPtr >= this._inputEnd) {
                loadMoreGuaranteed();
            }
            char[] cArr = this._inputBuffer;
            int i9 = this._inputPtr;
            this._inputPtr = i9 + 1;
            char c7 = cArr[i9];
            if (c7 > ' ') {
                int iDecodeBase64Char = base64Variant.decodeBase64Char(c7);
                if (iDecodeBase64Char < 0) {
                    if (c7 == '\"') {
                        break;
                    }
                    iDecodeBase64Char = _decodeBase64Escape(base64Variant, c7, 0);
                    if (iDecodeBase64Char < 0) {
                        continue;
                    }
                }
                if (i7 > length) {
                    i8 += i7;
                    outputStream.write(bArr, 0, i7);
                    i7 = 0;
                }
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                char[] cArr2 = this._inputBuffer;
                int i10 = this._inputPtr;
                this._inputPtr = i10 + 1;
                char c8 = cArr2[i10];
                int iDecodeBase64Char2 = base64Variant.decodeBase64Char(c8);
                if (iDecodeBase64Char2 < 0) {
                    iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, c8, 1);
                }
                int i11 = (iDecodeBase64Char << 6) | iDecodeBase64Char2;
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                char[] cArr3 = this._inputBuffer;
                int i12 = this._inputPtr;
                this._inputPtr = i12 + 1;
                char c9 = cArr3[i12];
                int iDecodeBase64Char3 = base64Variant.decodeBase64Char(c9);
                if (iDecodeBase64Char3 < 0) {
                    if (iDecodeBase64Char3 != -2) {
                        if (c9 == '\"' && !base64Variant.usesPadding()) {
                            bArr[i7] = (byte) (i11 >> 4);
                            i7++;
                            break;
                        }
                        iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, c9, 2);
                    }
                    if (iDecodeBase64Char3 == -2) {
                        if (this._inputPtr >= this._inputEnd) {
                            loadMoreGuaranteed();
                        }
                        char[] cArr4 = this._inputBuffer;
                        int i13 = this._inputPtr;
                        this._inputPtr = i13 + 1;
                        char c10 = cArr4[i13];
                        if (!base64Variant.usesPaddingChar(c10)) {
                            throw reportInvalidBase64Char(base64Variant, c10, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                        bArr[i7] = (byte) (i11 >> 4);
                        i7++;
                    }
                }
                int i14 = (i11 << 6) | iDecodeBase64Char3;
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                char[] cArr5 = this._inputBuffer;
                int i15 = this._inputPtr;
                this._inputPtr = i15 + 1;
                char c11 = cArr5[i15];
                int iDecodeBase64Char4 = base64Variant.decodeBase64Char(c11);
                if (iDecodeBase64Char4 < 0) {
                    if (iDecodeBase64Char4 != -2) {
                        if (c11 == '\"' && !base64Variant.usesPadding()) {
                            int i16 = i7 + 1;
                            bArr[i7] = (byte) (i14 >> 10);
                            i7 += 2;
                            bArr[i16] = (byte) (i14 >> 2);
                            break;
                        }
                        iDecodeBase64Char4 = _decodeBase64Escape(base64Variant, c11, 3);
                    }
                    if (iDecodeBase64Char4 == -2) {
                        int i17 = i7 + 1;
                        bArr[i7] = (byte) (i14 >> 10);
                        i7 += 2;
                        bArr[i17] = (byte) (i14 >> 2);
                    }
                }
                int i18 = (i14 << 6) | iDecodeBase64Char4;
                bArr[i7] = (byte) (i18 >> 16);
                int i19 = i7 + 2;
                bArr[i7 + 1] = (byte) (i18 >> 8);
                i7 += 3;
                bArr[i19] = (byte) i18;
            }
        }
        this._tokenIncomplete = false;
        if (i7 <= 0) {
            return i8;
        }
        int i20 = i8 + i7;
        outputStream.write(bArr, 0, i7);
        return i20;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected void _releaseBuffers() throws IOException {
        super._releaseBuffers();
        char[] cArr = this._inputBuffer;
        if (cArr != null) {
            this._inputBuffer = null;
            this._ioContext.releaseTokenBuffer(cArr);
        }
    }

    protected void _reportInvalidToken(String str, String str2) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                break;
            }
            char c7 = this._inputBuffer[this._inputPtr];
            if (!Character.isJavaIdentifierPart(c7)) {
                break;
            }
            this._inputPtr++;
            sb.append(c7);
        }
        _reportError("Unrecognized token '" + sb.toString() + "': was expecting ");
    }

    protected void _skipCR() throws IOException {
        if (this._inputPtr < this._inputEnd || loadMore()) {
            char[] cArr = this._inputBuffer;
            int i7 = this._inputPtr;
            if (cArr[i7] == '\n') {
                this._inputPtr = i7 + 1;
            }
        }
        this._currInputRow++;
        this._currInputRowStart = this._inputPtr;
    }

    protected void _skipLF() throws IOException {
        this._currInputRow++;
        this._currInputRowStart = this._inputPtr;
    }

    protected void _skipString() throws IOException {
        this._tokenIncomplete = false;
        int i7 = this._inputPtr;
        int i8 = this._inputEnd;
        char[] cArr = this._inputBuffer;
        while (true) {
            if (i7 >= i8) {
                this._inputPtr = i7;
                if (!loadMore()) {
                    _reportInvalidEOF(": was expecting closing quote for a string value");
                }
                i7 = this._inputPtr;
                i8 = this._inputEnd;
            }
            int i9 = i7 + 1;
            char c7 = cArr[i7];
            if (c7 <= '\\') {
                if (c7 == '\\') {
                    this._inputPtr = i9;
                    _decodeEscaped();
                    i7 = this._inputPtr;
                    i8 = this._inputEnd;
                } else if (c7 <= '\"') {
                    if (c7 == '\"') {
                        this._inputPtr = i9;
                        return;
                    } else if (c7 < ' ') {
                        this._inputPtr = i9;
                        _throwUnquotedSpace(c7, "string value");
                    }
                }
            }
            i7 = i9;
        }
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this._symbols.release();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public byte[] getBinaryValue(Base64Variant base64Variant) throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.VALUE_STRING && (jsonToken != JsonToken.VALUE_EMBEDDED_OBJECT || this._binaryValue == null)) {
            _reportError("Current token (" + this._currToken + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this._tokenIncomplete) {
            try {
                this._binaryValue = _decodeBase64(base64Variant);
                this._tokenIncomplete = false;
            } catch (IllegalArgumentException e7) {
                throw _constructError("Failed to decode VALUE_STRING as base64 (" + base64Variant + "): " + e7.getMessage());
            }
        } else if (this._binaryValue == null) {
            ByteArrayBuilder byteArrayBuilder_getByteArrayBuilder = _getByteArrayBuilder();
            _decodeBase64(getText(), byteArrayBuilder_getByteArrayBuilder, base64Variant);
            this._binaryValue = byteArrayBuilder_getByteArrayBuilder.toByteArray();
        }
        return this._binaryValue;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public ObjectCodec getCodec() {
        return this._objectCodec;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public Object getEmbeddedObject() throws IOException {
        return null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public Object getInputSource() {
        return this._reader;
    }

    protected char getNextChar(String str) throws IOException {
        if (this._inputPtr >= this._inputEnd && !loadMore()) {
            _reportInvalidEOF(str);
        }
        char[] cArr = this._inputBuffer;
        int i7 = this._inputPtr;
        this._inputPtr = i7 + 1;
        return cArr[i7];
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public String getText() throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return _getText2(jsonToken);
        }
        if (this._tokenIncomplete) {
            this._tokenIncomplete = false;
            _finishString();
        }
        return this._textBuffer.contentsAsString();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public char[] getTextCharacters() throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == null) {
            return null;
        }
        int i7 = AnonymousClass1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[jsonToken.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3 && i7 != 4) {
                    return this._currToken.asCharArray();
                }
            } else if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                _finishString();
            }
            return this._textBuffer.getTextBuffer();
        }
        if (!this._nameCopied) {
            String currentName = this._parsingContext.getCurrentName();
            int length = currentName.length();
            char[] cArr = this._nameCopyBuffer;
            if (cArr == null) {
                this._nameCopyBuffer = this._ioContext.allocNameCopyBuffer(length);
            } else if (cArr.length < length) {
                this._nameCopyBuffer = new char[length];
            }
            currentName.getChars(0, length, this._nameCopyBuffer, 0);
            this._nameCopied = true;
        }
        return this._nameCopyBuffer;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public int getTextLength() throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == null) {
            return 0;
        }
        int i7 = AnonymousClass1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[jsonToken.ordinal()];
        if (i7 == 1) {
            return this._parsingContext.getCurrentName().length();
        }
        if (i7 != 2) {
            if (i7 != 3 && i7 != 4) {
                return this._currToken.asCharArray().length;
            }
        } else if (this._tokenIncomplete) {
            this._tokenIncomplete = false;
            _finishString();
        }
        return this._textBuffer.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r0 != 4) goto L16;
     */
    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getTextOffset() throws java.io.IOException {
        /*
            r3 = this;
            com.fasterxml.jackson.core.JsonToken r0 = r3._currToken
            r1 = 0
            if (r0 == 0) goto L27
            int[] r2 = com.fasterxml.jackson.core.json.ReaderBasedJsonParser.AnonymousClass1.$SwitchMap$com$fasterxml$jackson$core$JsonToken
            int r0 = r0.ordinal()
            r0 = r2[r0]
            r2 = 2
            if (r0 == r2) goto L17
            r2 = 3
            if (r0 == r2) goto L20
            r2 = 4
            if (r0 == r2) goto L20
            goto L27
        L17:
            boolean r0 = r3._tokenIncomplete
            if (r0 == 0) goto L20
            r3._tokenIncomplete = r1
            r3._finishString()
        L20:
            com.fasterxml.jackson.core.util.TextBuffer r0 = r3._textBuffer
            int r0 = r0.getTextOffset()
            return r0
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.ReaderBasedJsonParser.getTextOffset():int");
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public String getValueAsString() throws IOException {
        if (this._currToken != JsonToken.VALUE_STRING) {
            return super.getValueAsString(null);
        }
        if (this._tokenIncomplete) {
            this._tokenIncomplete = false;
            _finishString();
        }
        return this._textBuffer.contentsAsString();
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected boolean loadMore() throws IOException {
        long j7 = this._currInputProcessed;
        int i7 = this._inputEnd;
        this._currInputProcessed = j7 + ((long) i7);
        this._currInputRowStart -= i7;
        Reader reader = this._reader;
        if (reader != null) {
            char[] cArr = this._inputBuffer;
            int i8 = reader.read(cArr, 0, cArr.length);
            if (i8 > 0) {
                this._inputPtr = 0;
                this._inputEnd = i8;
                return true;
            }
            _closeInput();
            if (i8 == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this._inputEnd);
            }
        }
        return false;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public Boolean nextBooleanValue() throws IOException {
        if (this._currToken != JsonToken.FIELD_NAME) {
            int i7 = AnonymousClass1.$SwitchMap$com$fasterxml$jackson$core$JsonToken[nextToken().ordinal()];
            if (i7 == 5) {
                return Boolean.TRUE;
            }
            if (i7 != 6) {
                return null;
            }
            return Boolean.FALSE;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_TRUE) {
            return Boolean.TRUE;
        }
        if (jsonToken == JsonToken.VALUE_FALSE) {
            return Boolean.FALSE;
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public int nextIntValue(int i7) throws IOException {
        if (this._currToken != JsonToken.FIELD_NAME) {
            return nextToken() == JsonToken.VALUE_NUMBER_INT ? getIntValue() : i7;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
            return getIntValue();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return i7;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public long nextLongValue(long j7) throws IOException {
        if (this._currToken != JsonToken.FIELD_NAME) {
            return nextToken() == JsonToken.VALUE_NUMBER_INT ? getLongValue() : j7;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
            return getLongValue();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return j7;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public String nextTextValue() throws IOException {
        if (this._currToken != JsonToken.FIELD_NAME) {
            if (nextToken() == JsonToken.VALUE_STRING) {
                return getText();
            }
            return null;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                _finishString();
            }
            return this._textBuffer.contentsAsString();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x010e  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public JsonToken nextToken() throws IOException {
        JsonToken numberText;
        this._numTypesValid = 0;
        JsonToken jsonToken = this._currToken;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            return _nextAfterName();
        }
        if (this._tokenIncomplete) {
            _skipString();
        }
        int i_skipWSOrEnd = _skipWSOrEnd();
        if (i_skipWSOrEnd < 0) {
            close();
            this._currToken = null;
            return null;
        }
        long j7 = this._currInputProcessed;
        int i7 = this._inputPtr;
        this._tokenInputTotal = (j7 + ((long) i7)) - 1;
        this._tokenInputRow = this._currInputRow;
        this._tokenInputCol = (i7 - this._currInputRowStart) - 1;
        this._binaryValue = null;
        if (i_skipWSOrEnd == 93) {
            if (!this._parsingContext.inArray()) {
                _reportMismatchedEndMarker(i_skipWSOrEnd, '}');
            }
            this._parsingContext = this._parsingContext.getParent();
            JsonToken jsonToken3 = JsonToken.END_ARRAY;
            this._currToken = jsonToken3;
            return jsonToken3;
        }
        if (i_skipWSOrEnd == 125) {
            if (!this._parsingContext.inObject()) {
                _reportMismatchedEndMarker(i_skipWSOrEnd, ']');
            }
            this._parsingContext = this._parsingContext.getParent();
            JsonToken jsonToken4 = JsonToken.END_OBJECT;
            this._currToken = jsonToken4;
            return jsonToken4;
        }
        if (this._parsingContext.expectComma()) {
            if (i_skipWSOrEnd != 44) {
                _reportUnexpectedChar(i_skipWSOrEnd, "was expecting comma to separate " + this._parsingContext.getTypeDesc() + " entries");
            }
            i_skipWSOrEnd = _skipWS();
        }
        boolean zInObject = this._parsingContext.inObject();
        if (zInObject) {
            this._parsingContext.setCurrentName(_parseFieldName(i_skipWSOrEnd));
            this._currToken = jsonToken2;
            int i_skipWS = _skipWS();
            if (i_skipWS != 58) {
                _reportUnexpectedChar(i_skipWS, "was expecting a colon to separate field name and value");
            }
            i_skipWSOrEnd = _skipWS();
        }
        if (i_skipWSOrEnd == 34) {
            this._tokenIncomplete = true;
            numberText = JsonToken.VALUE_STRING;
        } else if (i_skipWSOrEnd == 45) {
            numberText = parseNumberText(i_skipWSOrEnd);
        } else if (i_skipWSOrEnd == 91) {
            if (!zInObject) {
                this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
            }
            numberText = JsonToken.START_ARRAY;
        } else if (i_skipWSOrEnd == 93) {
            _reportUnexpectedChar(i_skipWSOrEnd, "expected a value");
            _matchToken("true", 1);
            numberText = JsonToken.VALUE_TRUE;
        } else if (i_skipWSOrEnd == 102) {
            _matchToken(DirectionsCriteria.OVERVIEW_FALSE, 1);
            numberText = JsonToken.VALUE_FALSE;
        } else if (i_skipWSOrEnd == 110) {
            _matchToken(BuildConfig.TRAVIS, 1);
            numberText = JsonToken.VALUE_NULL;
        } else if (i_skipWSOrEnd == 116) {
            _matchToken("true", 1);
            numberText = JsonToken.VALUE_TRUE;
        } else if (i_skipWSOrEnd == 123) {
            if (!zInObject) {
                this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
            }
            numberText = JsonToken.START_OBJECT;
        } else if (i_skipWSOrEnd != 125) {
            switch (i_skipWSOrEnd) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    numberText = parseNumberText(i_skipWSOrEnd);
                    break;
                default:
                    numberText = _handleUnexpectedValue(i_skipWSOrEnd);
                    break;
            }
        } else {
            _reportUnexpectedChar(i_skipWSOrEnd, "expected a value");
            _matchToken("true", 1);
            numberText = JsonToken.VALUE_TRUE;
        }
        if (zInObject) {
            this._nextToken = numberText;
            return this._currToken;
        }
        this._currToken = numberText;
        return numberText;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r15v0 ??, r15v2 ??, r15v17 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    protected com.fasterxml.jackson.core.JsonToken parseNumberText(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r15v0 ??, r15v2 ??, r15v17 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    @Override // com.fasterxml.jackson.core.JsonParser
    public int readBinaryValue(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        if (!this._tokenIncomplete || this._currToken != JsonToken.VALUE_STRING) {
            byte[] binaryValue = getBinaryValue(base64Variant);
            outputStream.write(binaryValue);
            return binaryValue.length;
        }
        byte[] bArrAllocBase64Buffer = this._ioContext.allocBase64Buffer();
        try {
            return _readBinary(base64Variant, outputStream, bArrAllocBase64Buffer);
        } finally {
            this._ioContext.releaseBase64Buffer(bArrAllocBase64Buffer);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public int releaseBuffered(Writer writer) throws IOException {
        int i7 = this._inputEnd;
        int i8 = this._inputPtr;
        int i9 = i7 - i8;
        if (i9 < 1) {
            return 0;
        }
        writer.write(this._inputBuffer, i8, i9);
        return i9;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public void setCodec(ObjectCodec objectCodec) {
        this._objectCodec = objectCodec;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.core.Versioned
    public Version version() {
        return CoreVersion.instance.version();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public String getValueAsString(String str) throws IOException {
        if (this._currToken == JsonToken.VALUE_STRING) {
            if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                _finishString();
            }
            return this._textBuffer.contentsAsString();
        }
        return super.getValueAsString(str);
    }
}
