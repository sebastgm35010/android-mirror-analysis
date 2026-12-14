package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.io.CharTypes;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.sym.BytesToNameCanonicalizer;
import com.fasterxml.jackson.core.sym.Name;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.maps.android.BuildConfig;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class UTF8StreamJsonParser extends ParserBase {
    static final byte BYTE_LF = 10;
    protected boolean _bufferRecyclable;
    protected byte[] _inputBuffer;
    protected InputStream _inputStream;
    protected ObjectCodec _objectCodec;
    private int _quad1;
    protected int[] _quadBuffer;
    protected final BytesToNameCanonicalizer _symbols;
    protected boolean _tokenIncomplete;
    private static final int[] sInputCodesUtf8 = CharTypes.getInputCodeUtf8();
    private static final int[] sInputCodesLatin1 = CharTypes.getInputCodeLatin1();

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.json.UTF8StreamJsonParser$1, reason: invalid class name */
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

    public UTF8StreamJsonParser(IOContext iOContext, int i7, InputStream inputStream, ObjectCodec objectCodec, BytesToNameCanonicalizer bytesToNameCanonicalizer, byte[] bArr, int i8, int i9, boolean z6) {
        super(iOContext, i7);
        this._quadBuffer = new int[16];
        this._tokenIncomplete = false;
        this._inputStream = inputStream;
        this._objectCodec = objectCodec;
        this._symbols = bytesToNameCanonicalizer;
        this._inputBuffer = bArr;
        this._inputPtr = i8;
        this._inputEnd = i9;
        this._bufferRecyclable = z6;
    }

    private int _decodeUtf8_2(int i7) throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i8 = this._inputPtr;
        int i9 = i8 + 1;
        this._inputPtr = i9;
        byte b7 = bArr[i8];
        if ((b7 & 192) != 128) {
            _reportInvalidOther(b7 & 255, i9);
        }
        return ((i7 & 31) << 6) | (b7 & 63);
    }

    private int _decodeUtf8_3(int i7) throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        int i8 = i7 & 15;
        byte[] bArr = this._inputBuffer;
        int i9 = this._inputPtr;
        int i10 = i9 + 1;
        this._inputPtr = i10;
        byte b7 = bArr[i9];
        if ((b7 & 192) != 128) {
            _reportInvalidOther(b7 & 255, i10);
        }
        int i11 = (i8 << 6) | (b7 & 63);
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr2 = this._inputBuffer;
        int i12 = this._inputPtr;
        int i13 = i12 + 1;
        this._inputPtr = i13;
        byte b8 = bArr2[i12];
        if ((b8 & 192) != 128) {
            _reportInvalidOther(b8 & 255, i13);
        }
        return (i11 << 6) | (b8 & 63);
    }

    private int _decodeUtf8_3fast(int i7) throws IOException {
        int i8 = i7 & 15;
        byte[] bArr = this._inputBuffer;
        int i9 = this._inputPtr;
        int i10 = i9 + 1;
        this._inputPtr = i10;
        byte b7 = bArr[i9];
        if ((b7 & 192) != 128) {
            _reportInvalidOther(b7 & 255, i10);
        }
        int i11 = (i8 << 6) | (b7 & 63);
        byte[] bArr2 = this._inputBuffer;
        int i12 = this._inputPtr;
        int i13 = i12 + 1;
        this._inputPtr = i13;
        byte b8 = bArr2[i12];
        if ((b8 & 192) != 128) {
            _reportInvalidOther(b8 & 255, i13);
        }
        return (i11 << 6) | (b8 & 63);
    }

    private int _decodeUtf8_4(int i7) throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i8 = this._inputPtr;
        int i9 = i8 + 1;
        this._inputPtr = i9;
        byte b7 = bArr[i8];
        if ((b7 & 192) != 128) {
            _reportInvalidOther(b7 & 255, i9);
        }
        int i10 = ((i7 & 7) << 6) | (b7 & 63);
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr2 = this._inputBuffer;
        int i11 = this._inputPtr;
        int i12 = i11 + 1;
        this._inputPtr = i12;
        byte b8 = bArr2[i11];
        if ((b8 & 192) != 128) {
            _reportInvalidOther(b8 & 255, i12);
        }
        int i13 = (i10 << 6) | (b8 & 63);
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr3 = this._inputBuffer;
        int i14 = this._inputPtr;
        int i15 = i14 + 1;
        this._inputPtr = i15;
        byte b9 = bArr3[i14];
        if ((b9 & 192) != 128) {
            _reportInvalidOther(b9 & 255, i15);
        }
        return ((i13 << 6) | (b9 & 63)) - 65536;
    }

    private void _finishString2(char[] cArr, int i7) throws IOException {
        int[] iArr = sInputCodesUtf8;
        byte[] bArr = this._inputBuffer;
        while (true) {
            int i8 = this._inputPtr;
            if (i8 >= this._inputEnd) {
                loadMoreGuaranteed();
                i8 = this._inputPtr;
            }
            int i9 = 0;
            if (i7 >= cArr.length) {
                cArr = this._textBuffer.finishCurrentSegment();
                i7 = 0;
            }
            int iMin = Math.min(this._inputEnd, (cArr.length - i7) + i8);
            while (true) {
                if (i8 >= iMin) {
                    this._inputPtr = i8;
                    break;
                }
                int i10 = i8 + 1;
                int i_decodeEscaped = bArr[i8] & 255;
                int i11 = iArr[i_decodeEscaped];
                if (i11 != 0) {
                    this._inputPtr = i10;
                    if (i_decodeEscaped != 34) {
                        if (i11 == 1) {
                            i_decodeEscaped = _decodeEscaped();
                        } else if (i11 == 2) {
                            i_decodeEscaped = _decodeUtf8_2(i_decodeEscaped);
                        } else if (i11 == 3) {
                            i_decodeEscaped = this._inputEnd - i10 >= 2 ? _decodeUtf8_3fast(i_decodeEscaped) : _decodeUtf8_3(i_decodeEscaped);
                        } else if (i11 == 4) {
                            int i_decodeUtf8_4 = _decodeUtf8_4(i_decodeEscaped);
                            int i12 = i7 + 1;
                            cArr[i7] = (char) ((i_decodeUtf8_4 >> 10) | 55296);
                            if (i12 >= cArr.length) {
                                cArr = this._textBuffer.finishCurrentSegment();
                                i7 = 0;
                            } else {
                                i7 = i12;
                            }
                            i_decodeEscaped = (i_decodeUtf8_4 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) | 56320;
                        } else if (i_decodeEscaped < 32) {
                            _throwUnquotedSpace(i_decodeEscaped, "string value");
                        } else {
                            _reportInvalidChar(i_decodeEscaped);
                        }
                        if (i7 >= cArr.length) {
                            cArr = this._textBuffer.finishCurrentSegment();
                        } else {
                            i9 = i7;
                        }
                        i7 = i9 + 1;
                        cArr[i9] = (char) i_decodeEscaped;
                        break;
                    }
                    this._textBuffer.setCurrentLength(i7);
                    return;
                }
                cArr[i7] = (char) i_decodeEscaped;
                i8 = i10;
                i7++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    private boolean _isNextTokenNameMaybe(int i7, SerializableString serializableString) throws IOException {
        JsonToken numberText;
        String name = _parseFieldName(i7).getName();
        this._parsingContext.setCurrentName(name);
        boolean zEquals = name.equals(serializableString.getValue());
        this._currToken = JsonToken.FIELD_NAME;
        int i_skipWS = _skipWS();
        if (i_skipWS != 58) {
            _reportUnexpectedChar(i_skipWS, "was expecting a colon to separate field name and value");
        }
        int i_skipWS2 = _skipWS();
        if (i_skipWS2 == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return zEquals;
        }
        if (i_skipWS2 == 45) {
            numberText = parseNumberText(i_skipWS2);
        } else if (i_skipWS2 == 91) {
            numberText = JsonToken.START_ARRAY;
        } else if (i_skipWS2 == 93) {
            _reportUnexpectedChar(i_skipWS2, "expected a value");
            _matchToken("true", 1);
            numberText = JsonToken.VALUE_TRUE;
        } else if (i_skipWS2 == 102) {
            _matchToken(DirectionsCriteria.OVERVIEW_FALSE, 1);
            numberText = JsonToken.VALUE_FALSE;
        } else if (i_skipWS2 == 110) {
            _matchToken(BuildConfig.TRAVIS, 1);
            numberText = JsonToken.VALUE_NULL;
        } else if (i_skipWS2 == 116) {
            _matchToken("true", 1);
            numberText = JsonToken.VALUE_TRUE;
        } else if (i_skipWS2 == 123) {
            numberText = JsonToken.START_OBJECT;
        } else if (i_skipWS2 != 125) {
            switch (i_skipWS2) {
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
                    numberText = parseNumberText(i_skipWS2);
                    break;
                default:
                    numberText = _handleUnexpectedValue(i_skipWS2);
                    break;
            }
        } else {
            _reportUnexpectedChar(i_skipWS2, "expected a value");
            _matchToken("true", 1);
            numberText = JsonToken.VALUE_TRUE;
        }
        this._nextToken = numberText;
        return zEquals;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    private void _isNextTokenNameYes() throws IOException {
        int i_skipColon;
        int i7 = this._inputPtr;
        if (i7 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            if (bArr[i7] == 58) {
                this._inputPtr = i7 + 2;
                byte b7 = bArr[i7 + 1];
                if (b7 == 34) {
                    this._tokenIncomplete = true;
                    this._nextToken = JsonToken.VALUE_STRING;
                    return;
                } else {
                    if (b7 == 123) {
                        this._nextToken = JsonToken.START_OBJECT;
                        return;
                    }
                    if (b7 == 91) {
                        this._nextToken = JsonToken.START_ARRAY;
                        return;
                    }
                    i_skipColon = b7 & 255;
                    if (i_skipColon <= 32 || i_skipColon == 47) {
                        this._inputPtr = i7 + 1;
                        i_skipColon = _skipWS();
                    }
                }
            } else {
                i_skipColon = _skipColon();
            }
        } else {
            i_skipColon = _skipColon();
        }
        if (i_skipColon == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return;
        }
        if (i_skipColon != 45) {
            if (i_skipColon == 91) {
                this._nextToken = JsonToken.START_ARRAY;
                return;
            }
            if (i_skipColon == 93) {
                _reportUnexpectedChar(i_skipColon, "expected a value");
            } else {
                if (i_skipColon == 102) {
                    _matchToken(DirectionsCriteria.OVERVIEW_FALSE, 1);
                    this._nextToken = JsonToken.VALUE_FALSE;
                    return;
                }
                if (i_skipColon == 110) {
                    _matchToken(BuildConfig.TRAVIS, 1);
                    this._nextToken = JsonToken.VALUE_NULL;
                    return;
                } else if (i_skipColon != 116) {
                    if (i_skipColon == 123) {
                        this._nextToken = JsonToken.START_OBJECT;
                        return;
                    }
                    if (i_skipColon != 125) {
                        switch (i_skipColon) {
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
                                break;
                            default:
                                this._nextToken = _handleUnexpectedValue(i_skipColon);
                                break;
                        }
                        return;
                    }
                    _reportUnexpectedChar(i_skipColon, "expected a value");
                }
            }
            _matchToken("true", 1);
            this._nextToken = JsonToken.VALUE_TRUE;
            return;
        }
        this._nextToken = parseNumberText(i_skipColon);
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

    private JsonToken _nextTokenNotInObject(int i7) throws IOException {
        if (i7 == 34) {
            this._tokenIncomplete = true;
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            this._currToken = jsonToken;
            return jsonToken;
        }
        if (i7 != 45) {
            if (i7 == 91) {
                this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
                JsonToken jsonToken2 = JsonToken.START_ARRAY;
                this._currToken = jsonToken2;
                return jsonToken2;
            }
            if (i7 == 93) {
                _reportUnexpectedChar(i7, "expected a value");
            } else {
                if (i7 == 102) {
                    _matchToken(DirectionsCriteria.OVERVIEW_FALSE, 1);
                    JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
                    this._currToken = jsonToken3;
                    return jsonToken3;
                }
                if (i7 == 110) {
                    _matchToken(BuildConfig.TRAVIS, 1);
                    JsonToken jsonToken4 = JsonToken.VALUE_NULL;
                    this._currToken = jsonToken4;
                    return jsonToken4;
                }
                if (i7 != 116) {
                    if (i7 == 123) {
                        this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
                        JsonToken jsonToken5 = JsonToken.START_OBJECT;
                        this._currToken = jsonToken5;
                        return jsonToken5;
                    }
                    if (i7 != 125) {
                        switch (i7) {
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
                                break;
                            default:
                                JsonToken jsonToken_handleUnexpectedValue = _handleUnexpectedValue(i7);
                                this._currToken = jsonToken_handleUnexpectedValue;
                                return jsonToken_handleUnexpectedValue;
                        }
                    }
                    _reportUnexpectedChar(i7, "expected a value");
                }
            }
            _matchToken("true", 1);
            JsonToken jsonToken6 = JsonToken.VALUE_TRUE;
            this._currToken = jsonToken6;
            return jsonToken6;
        }
        JsonToken numberText = parseNumberText(i7);
        this._currToken = numberText;
        return numberText;
    }

    private JsonToken _parseFloatText(char[] cArr, int i7, int i8, boolean z6, int i9) throws IOException {
        int i10;
        boolean z7;
        int i11 = 0;
        if (i8 == 46) {
            cArr[i7] = (char) i8;
            i7++;
            i10 = 0;
            while (true) {
                if (this._inputPtr >= this._inputEnd && !loadMore()) {
                    z7 = true;
                    break;
                }
                byte[] bArr = this._inputBuffer;
                int i12 = this._inputPtr;
                this._inputPtr = i12 + 1;
                i8 = bArr[i12] & 255;
                if (i8 < 48 || i8 > 57) {
                    z7 = false;
                    break;
                }
                i10++;
                if (i7 >= cArr.length) {
                    cArr = this._textBuffer.finishCurrentSegment();
                    i7 = 0;
                }
                cArr[i7] = (char) i8;
                i7++;
            }
            if (i10 == 0) {
                reportUnexpectedNumberChar(i8, "Decimal point not followed by a digit");
            }
        } else {
            i10 = 0;
            z7 = false;
        }
        if (i8 == 101 || i8 == 69) {
            if (i7 >= cArr.length) {
                cArr = this._textBuffer.finishCurrentSegment();
                i7 = 0;
            }
            int i13 = i7 + 1;
            cArr[i7] = (char) i8;
            if (this._inputPtr >= this._inputEnd) {
                loadMoreGuaranteed();
            }
            byte[] bArr2 = this._inputBuffer;
            int i14 = this._inputPtr;
            this._inputPtr = i14 + 1;
            int i15 = bArr2[i14] & 255;
            if (i15 == 45 || i15 == 43) {
                if (i13 >= cArr.length) {
                    cArr = this._textBuffer.finishCurrentSegment();
                    i13 = 0;
                }
                int i16 = i13 + 1;
                cArr[i13] = (char) i15;
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                byte[] bArr3 = this._inputBuffer;
                int i17 = this._inputPtr;
                this._inputPtr = i17 + 1;
                i15 = bArr3[i17] & 255;
                i13 = i16;
            }
            int i18 = 0;
            while (true) {
                if (i15 <= 57 && i15 >= 48) {
                    i18++;
                    if (i13 >= cArr.length) {
                        cArr = this._textBuffer.finishCurrentSegment();
                        i13 = 0;
                    }
                    int i19 = i13 + 1;
                    cArr[i13] = (char) i15;
                    if (this._inputPtr >= this._inputEnd && !loadMore()) {
                        i11 = i18;
                        z7 = true;
                        i13 = i19;
                        break;
                    }
                    byte[] bArr4 = this._inputBuffer;
                    int i20 = this._inputPtr;
                    this._inputPtr = i20 + 1;
                    i15 = bArr4[i20] & 255;
                    i13 = i19;
                } else {
                    i11 = i18;
                    break;
                }
            }
            if (i11 == 0) {
                reportUnexpectedNumberChar(i15, "Exponent indicator not followed by a digit");
            }
            i7 = i13;
        }
        if (!z7) {
            this._inputPtr--;
        }
        this._textBuffer.setCurrentLength(i7);
        return resetFloat(z6, i9, i10, i11);
    }

    private JsonToken _parserNumber2(char[] cArr, int i7, boolean z6, int i8) throws IOException {
        char[] cArrFinishCurrentSegment = cArr;
        int i9 = i7;
        int i10 = i8;
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                this._textBuffer.setCurrentLength(i9);
                return resetInt(z6, i10);
            }
            byte[] bArr = this._inputBuffer;
            int i11 = this._inputPtr;
            this._inputPtr = i11 + 1;
            int i12 = bArr[i11] & 255;
            if (i12 > 57 || i12 < 48) {
                if (i12 == 46 || i12 == 101 || i12 == 69) {
                    return _parseFloatText(cArrFinishCurrentSegment, i9, i12, z6, i10);
                }
                this._inputPtr = i11;
                this._textBuffer.setCurrentLength(i9);
                return resetInt(z6, i10);
            }
            if (i9 >= cArrFinishCurrentSegment.length) {
                i9 = 0;
                cArrFinishCurrentSegment = this._textBuffer.finishCurrentSegment();
            }
            cArrFinishCurrentSegment[i9] = (char) i12;
            i10++;
            i9++;
        }
    }

    private void _skipCComment() throws IOException {
        int[] inputCodeComment = CharTypes.getInputCodeComment();
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                break;
            }
            byte[] bArr = this._inputBuffer;
            int i7 = this._inputPtr;
            int i8 = i7 + 1;
            this._inputPtr = i8;
            int i9 = bArr[i7] & 255;
            int i10 = inputCodeComment[i9];
            if (i10 != 0) {
                if (i10 == 2) {
                    _skipUtf8_2(i9);
                } else if (i10 == 3) {
                    _skipUtf8_3(i9);
                } else if (i10 == 4) {
                    _skipUtf8_4(i9);
                } else if (i10 == 10) {
                    _skipLF();
                } else if (i10 == 13) {
                    _skipCR();
                } else if (i10 == 42) {
                    if (i8 >= this._inputEnd && !loadMore()) {
                        break;
                    }
                    byte[] bArr2 = this._inputBuffer;
                    int i11 = this._inputPtr;
                    if (bArr2[i11] == 47) {
                        this._inputPtr = i11 + 1;
                        return;
                    }
                } else {
                    _reportInvalidChar(i9);
                }
            }
        }
        _reportInvalidEOF(" in a comment");
    }

    private int _skipColon() throws IOException {
        int i7;
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i8 = this._inputPtr;
        int i9 = i8 + 1;
        this._inputPtr = i9;
        byte b7 = bArr[i8];
        if (b7 != 58) {
            int i10 = b7 & 255;
            while (true) {
                if (i10 != 9) {
                    if (i10 == 10) {
                        _skipLF();
                    } else if (i10 == 13) {
                        _skipCR();
                    } else if (i10 != 32) {
                        if (i10 != 47) {
                            break;
                        }
                        _skipComment();
                    }
                }
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                byte[] bArr2 = this._inputBuffer;
                int i11 = this._inputPtr;
                this._inputPtr = i11 + 1;
                i10 = bArr2[i11] & 255;
            }
            if (i10 < 32) {
                _throwInvalidSpace(i10);
            }
            if (i10 != 58) {
                _reportUnexpectedChar(i10, "was expecting a colon to separate field name and value");
            }
        } else if (i9 < this._inputEnd && (i7 = bArr[i9] & 255) > 32 && i7 != 47) {
            this._inputPtr = i8 + 2;
            return i7;
        }
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                throw _constructError("Unexpected end-of-input within/between " + this._parsingContext.getTypeDesc() + " entries");
            }
            byte[] bArr3 = this._inputBuffer;
            int i12 = this._inputPtr;
            this._inputPtr = i12 + 1;
            int i13 = bArr3[i12] & 255;
            if (i13 > 32) {
                if (i13 != 47) {
                    return i13;
                }
                _skipComment();
            } else if (i13 != 32) {
                if (i13 == 10) {
                    _skipLF();
                } else if (i13 == 13) {
                    _skipCR();
                } else if (i13 != 9) {
                    _throwInvalidSpace(i13);
                }
            }
        }
    }

    private void _skipComment() throws IOException {
        if (!isEnabled(JsonParser.Feature.ALLOW_COMMENTS)) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this._inputPtr >= this._inputEnd && !loadMore()) {
            _reportInvalidEOF(" in a comment");
        }
        byte[] bArr = this._inputBuffer;
        int i7 = this._inputPtr;
        this._inputPtr = i7 + 1;
        int i8 = bArr[i7] & 255;
        if (i8 == 47) {
            _skipCppComment();
        } else if (i8 == 42) {
            _skipCComment();
        } else {
            _reportUnexpectedChar(i8, "was expecting either '*' or '/' for a comment");
        }
    }

    private void _skipCppComment() throws IOException {
        int[] inputCodeComment = CharTypes.getInputCodeComment();
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                return;
            }
            byte[] bArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            int i8 = bArr[i7] & 255;
            int i9 = inputCodeComment[i8];
            if (i9 != 0) {
                if (i9 == 2) {
                    _skipUtf8_2(i8);
                } else if (i9 == 3) {
                    _skipUtf8_3(i8);
                } else if (i9 == 4) {
                    _skipUtf8_4(i8);
                } else if (i9 == 10) {
                    _skipLF();
                    return;
                } else if (i9 == 13) {
                    _skipCR();
                    return;
                } else if (i9 != 42) {
                    _reportInvalidChar(i8);
                }
            }
        }
    }

    private void _skipUtf8_2(int i7) throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i8 = this._inputPtr;
        int i9 = i8 + 1;
        this._inputPtr = i9;
        byte b7 = bArr[i8];
        if ((b7 & 192) != 128) {
            _reportInvalidOther(b7 & 255, i9);
        }
    }

    private void _skipUtf8_3(int i7) throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i8 = this._inputPtr;
        int i9 = i8 + 1;
        this._inputPtr = i9;
        byte b7 = bArr[i8];
        if ((b7 & 192) != 128) {
            _reportInvalidOther(b7 & 255, i9);
        }
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr2 = this._inputBuffer;
        int i10 = this._inputPtr;
        int i11 = i10 + 1;
        this._inputPtr = i11;
        byte b8 = bArr2[i10];
        if ((b8 & 192) != 128) {
            _reportInvalidOther(b8 & 255, i11);
        }
    }

    private void _skipUtf8_4(int i7) throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i8 = this._inputPtr;
        int i9 = i8 + 1;
        this._inputPtr = i9;
        byte b7 = bArr[i8];
        if ((b7 & 192) != 128) {
            _reportInvalidOther(b7 & 255, i9);
        }
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr2 = this._inputBuffer;
        int i10 = this._inputPtr;
        int i11 = i10 + 1;
        this._inputPtr = i11;
        byte b8 = bArr2[i10];
        if ((b8 & 192) != 128) {
            _reportInvalidOther(b8 & 255, i11);
        }
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr3 = this._inputBuffer;
        int i12 = this._inputPtr;
        int i13 = i12 + 1;
        this._inputPtr = i13;
        byte b9 = bArr3[i12];
        if ((b9 & 192) != 128) {
            _reportInvalidOther(b9 & 255, i13);
        }
    }

    private int _skipWS() throws IOException {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                throw _constructError("Unexpected end-of-input within/between " + this._parsingContext.getTypeDesc() + " entries");
            }
            byte[] bArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            int i8 = bArr[i7] & 255;
            if (i8 > 32) {
                if (i8 != 47) {
                    return i8;
                }
                _skipComment();
            } else if (i8 != 32) {
                if (i8 == 10) {
                    _skipLF();
                } else if (i8 == 13) {
                    _skipCR();
                } else if (i8 != 9) {
                    _throwInvalidSpace(i8);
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
            byte[] bArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            int i8 = bArr[i7] & 255;
            if (i8 > 32) {
                if (i8 != 47) {
                    return i8;
                }
                _skipComment();
            } else if (i8 != 32) {
                if (i8 == 10) {
                    _skipLF();
                } else if (i8 == 13) {
                    _skipCR();
                } else if (i8 != 9) {
                    _throwInvalidSpace(i8);
                }
            }
        }
    }

    private int _verifyNoLeadingZeroes() throws IOException {
        int i7;
        if ((this._inputPtr >= this._inputEnd && !loadMore()) || (i7 = this._inputBuffer[this._inputPtr] & 255) < 48 || i7 > 57) {
            return 48;
        }
        if (!isEnabled(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
            reportInvalidNumber("Leading zeroes not allowed");
        }
        this._inputPtr++;
        if (i7 == 48) {
            do {
                if (this._inputPtr >= this._inputEnd && !loadMore()) {
                    break;
                }
                byte[] bArr = this._inputBuffer;
                int i8 = this._inputPtr;
                i7 = bArr[i8] & 255;
                if (i7 < 48 || i7 > 57) {
                    return 48;
                }
                this._inputPtr = i8 + 1;
            } while (i7 == 48);
        }
        return i7;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7 A[PHI: r5 r14
  0x00b7: PHI (r5v17 int) = (r5v16 int), (r5v28 int) binds: [B:28:0x0080, B:37:0x00b2] A[DONT_GENERATE, DONT_INLINE]
  0x00b7: PHI (r14v6 int) = (r14v5 int), (r14v15 int) binds: [B:28:0x0080, B:37:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    private Name addName(int[] iArr, int i7, int i8) throws JsonParseException {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = ((i7 << 2) - 4) + i8;
        if (i8 < 4) {
            int i19 = i7 - 1;
            i9 = iArr[i19];
            iArr[i19] = i9 << ((4 - i8) << 3);
        } else {
            i9 = 0;
        }
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int i20 = 0;
        int i21 = 0;
        while (i20 < i18) {
            int i22 = iArr[i20 >> 2] >> ((3 - (i20 & 3)) << 3);
            int i23 = i22 & 255;
            int i24 = i20 + 1;
            if (i23 > 127) {
                if ((i22 & 224) == 192) {
                    i10 = i22 & 31;
                } else {
                    if ((i22 & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                        i10 = i22 & 15;
                        i11 = 2;
                    } else if ((i22 & 248) == 240) {
                        i10 = i22 & 7;
                        i11 = 3;
                    } else {
                        _reportInvalidInitial(i23);
                        i10 = 1;
                    }
                    if (i24 + i11 > i18) {
                        _reportInvalidEOF(" in field name");
                    }
                    i12 = iArr[i24 >> 2] >> ((3 - (i24 & 3)) << 3);
                    i24 = i20 + 2;
                    if ((i12 & PsExtractor.AUDIO_STREAM) != 128) {
                        _reportInvalidOther(i12);
                    }
                    i13 = (i10 << 6) | (i12 & 63);
                    if (i11 > 1) {
                        i15 = iArr[i24 >> 2] >> ((3 - (i24 & 3)) << 3);
                        i24 = i20 + 3;
                        if ((i15 & PsExtractor.AUDIO_STREAM) != 128) {
                            _reportInvalidOther(i15);
                        }
                        i16 = (i13 << 6) | (i15 & 63);
                        if (i11 > 2) {
                            i17 = iArr[i24 >> 2] >> ((3 - (i24 & 3)) << 3);
                            i24 = i20 + 4;
                            if ((i17 & PsExtractor.AUDIO_STREAM) != 128) {
                                _reportInvalidOther(i17 & 255);
                            }
                            i13 = (i16 << 6) | (i17 & 63);
                            i23 = i13;
                            i14 = 2;
                        } else {
                            i23 = i16;
                            i14 = 2;
                        }
                    } else {
                        i23 = i13;
                        i14 = 2;
                    }
                    if (i11 > i14) {
                        int i25 = i23 - 65536;
                        if (i21 >= cArrEmptyAndGetCurrentSegment.length) {
                            cArrEmptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                        }
                        cArrEmptyAndGetCurrentSegment[i21] = (char) ((i25 >> 10) + 55296);
                        i23 = (i25 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) | 56320;
                        i21++;
                    }
                }
                i11 = 1;
                if (i24 + i11 > i18) {
                    _reportInvalidEOF(" in field name");
                }
                i12 = iArr[i24 >> 2] >> ((3 - (i24 & 3)) << 3);
                i24 = i20 + 2;
                if ((i12 & PsExtractor.AUDIO_STREAM) != 128) {
                    _reportInvalidOther(i12);
                }
                i13 = (i10 << 6) | (i12 & 63);
                if (i11 > 1) {
                    i15 = iArr[i24 >> 2] >> ((3 - (i24 & 3)) << 3);
                    i24 = i20 + 3;
                    if ((i15 & PsExtractor.AUDIO_STREAM) != 128) {
                        _reportInvalidOther(i15);
                    }
                    i16 = (i13 << 6) | (i15 & 63);
                    if (i11 > 2) {
                        i17 = iArr[i24 >> 2] >> ((3 - (i24 & 3)) << 3);
                        i24 = i20 + 4;
                        if ((i17 & PsExtractor.AUDIO_STREAM) != 128) {
                            _reportInvalidOther(i17 & 255);
                        }
                        i13 = (i16 << 6) | (i17 & 63);
                        i23 = i13;
                        i14 = 2;
                    } else {
                        i23 = i16;
                        i14 = 2;
                    }
                } else {
                    i23 = i13;
                    i14 = 2;
                }
                if (i11 > i14) {
                    int i26 = i23 - 65536;
                    if (i21 >= cArrEmptyAndGetCurrentSegment.length) {
                        cArrEmptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                    }
                    cArrEmptyAndGetCurrentSegment[i21] = (char) ((i26 >> 10) + 55296);
                    i23 = (i26 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) | 56320;
                    i21++;
                }
            }
            i20 = i24;
            if (i21 >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
            }
            cArrEmptyAndGetCurrentSegment[i21] = (char) i23;
            i21++;
        }
        String str = new String(cArrEmptyAndGetCurrentSegment, 0, i21);
        if (i8 < 4) {
            iArr[i7 - 1] = i9;
        }
        return this._symbols.addName(str, iArr, i7);
    }

    private Name findName(int i7, int i8) throws JsonParseException {
        Name nameFindName = this._symbols.findName(i7);
        if (nameFindName != null) {
            return nameFindName;
        }
        int[] iArr = this._quadBuffer;
        iArr[0] = i7;
        return addName(iArr, 1, i8);
    }

    public static int[] growArrayBy(int[] iArr, int i7) {
        if (iArr == null) {
            return new int[i7];
        }
        int length = iArr.length;
        int[] iArr2 = new int[i7 + length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        return iArr2;
    }

    private int nextByte() throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i7 = this._inputPtr;
        this._inputPtr = i7 + 1;
        return bArr[i7] & 255;
    }

    private Name parseFieldName(int i7, int i8, int i9) throws IOException {
        return parseEscapedFieldName(this._quadBuffer, 0, i7, i8, i9);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected void _closeInput() throws IOException {
        if (this._inputStream != null) {
            if (this._ioContext.isResourceManaged() || isEnabled(JsonParser.Feature.AUTO_CLOSE_SOURCE)) {
                this._inputStream.close();
            }
            this._inputStream = null;
        }
    }

    protected byte[] _decodeBase64(Base64Variant base64Variant) throws IOException {
        ByteArrayBuilder byteArrayBuilder_getByteArrayBuilder = _getByteArrayBuilder();
        while (true) {
            if (this._inputPtr >= this._inputEnd) {
                loadMoreGuaranteed();
            }
            byte[] bArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            int i8 = bArr[i7] & 255;
            if (i8 > 32) {
                int iDecodeBase64Char = base64Variant.decodeBase64Char(i8);
                if (iDecodeBase64Char < 0) {
                    if (i8 == 34) {
                        return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                    }
                    iDecodeBase64Char = _decodeBase64Escape(base64Variant, i8, 0);
                    if (iDecodeBase64Char < 0) {
                        continue;
                    }
                }
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                byte[] bArr2 = this._inputBuffer;
                int i9 = this._inputPtr;
                this._inputPtr = i9 + 1;
                int i10 = bArr2[i9] & 255;
                int iDecodeBase64Char2 = base64Variant.decodeBase64Char(i10);
                if (iDecodeBase64Char2 < 0) {
                    iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, i10, 1);
                }
                int i11 = (iDecodeBase64Char << 6) | iDecodeBase64Char2;
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                byte[] bArr3 = this._inputBuffer;
                int i12 = this._inputPtr;
                this._inputPtr = i12 + 1;
                int i13 = bArr3[i12] & 255;
                int iDecodeBase64Char3 = base64Variant.decodeBase64Char(i13);
                if (iDecodeBase64Char3 < 0) {
                    if (iDecodeBase64Char3 != -2) {
                        if (i13 == 34 && !base64Variant.usesPadding()) {
                            byteArrayBuilder_getByteArrayBuilder.append(i11 >> 4);
                            return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                        }
                        iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, i13, 2);
                    }
                    if (iDecodeBase64Char3 == -2) {
                        if (this._inputPtr >= this._inputEnd) {
                            loadMoreGuaranteed();
                        }
                        byte[] bArr4 = this._inputBuffer;
                        int i14 = this._inputPtr;
                        this._inputPtr = i14 + 1;
                        int i15 = bArr4[i14] & 255;
                        if (!base64Variant.usesPaddingChar(i15)) {
                            throw reportInvalidBase64Char(base64Variant, i15, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                        byteArrayBuilder_getByteArrayBuilder.append(i11 >> 4);
                    }
                }
                int i16 = (i11 << 6) | iDecodeBase64Char3;
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                byte[] bArr5 = this._inputBuffer;
                int i17 = this._inputPtr;
                this._inputPtr = i17 + 1;
                int i18 = bArr5[i17] & 255;
                int iDecodeBase64Char4 = base64Variant.decodeBase64Char(i18);
                if (iDecodeBase64Char4 < 0) {
                    if (iDecodeBase64Char4 != -2) {
                        if (i18 == 34 && !base64Variant.usesPadding()) {
                            byteArrayBuilder_getByteArrayBuilder.appendTwoBytes(i16 >> 2);
                            return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                        }
                        iDecodeBase64Char4 = _decodeBase64Escape(base64Variant, i18, 3);
                    }
                    if (iDecodeBase64Char4 == -2) {
                        byteArrayBuilder_getByteArrayBuilder.appendTwoBytes(i16 >> 2);
                    }
                }
                byteArrayBuilder_getByteArrayBuilder.appendThreeBytes((i16 << 6) | iDecodeBase64Char4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    protected int _decodeCharForError(int i7) throws IOException {
        char c7;
        int iNextByte;
        int i8;
        int iNextByte2;
        int i9;
        int iNextByte3;
        if (i7 >= 0) {
            return i7;
        }
        if ((i7 & 224) != 192) {
            if ((i7 & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                i7 &= 15;
                c7 = 2;
            } else if ((i7 & 248) == 240) {
                i7 &= 7;
                c7 = 3;
            } else {
                _reportInvalidInitial(i7 & 255);
            }
            iNextByte = nextByte();
            if ((iNextByte & PsExtractor.AUDIO_STREAM) != 128) {
                _reportInvalidOther(iNextByte & 255);
            }
            i8 = (i7 << 6) | (iNextByte & 63);
            if (c7 > 1) {
                return i8;
            }
            iNextByte2 = nextByte();
            if ((iNextByte2 & PsExtractor.AUDIO_STREAM) != 128) {
                _reportInvalidOther(iNextByte2 & 255);
            }
            i9 = (i8 << 6) | (iNextByte2 & 63);
            if (c7 > 2) {
                return i9;
            }
            iNextByte3 = nextByte();
            if ((iNextByte3 & PsExtractor.AUDIO_STREAM) != 128) {
                _reportInvalidOther(iNextByte3 & 255);
            }
            return (i9 << 6) | (iNextByte3 & 63);
        }
        i7 &= 31;
        c7 = 1;
        iNextByte = nextByte();
        if ((iNextByte & PsExtractor.AUDIO_STREAM) != 128) {
            _reportInvalidOther(iNextByte & 255);
        }
        i8 = (i7 << 6) | (iNextByte & 63);
        if (c7 > 1) {
            return i8;
        }
        iNextByte2 = nextByte();
        if ((iNextByte2 & PsExtractor.AUDIO_STREAM) != 128) {
            _reportInvalidOther(iNextByte2 & 255);
        }
        i9 = (i8 << 6) | (iNextByte2 & 63);
        if (c7 > 2) {
            return i9;
        }
        iNextByte3 = nextByte();
        if ((iNextByte3 & PsExtractor.AUDIO_STREAM) != 128) {
            _reportInvalidOther(iNextByte3 & 255);
        }
        return (i9 << 6) | (iNextByte3 & 63);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected char _decodeEscaped() throws IOException {
        if (this._inputPtr >= this._inputEnd && !loadMore()) {
            _reportInvalidEOF(" in character escape sequence");
        }
        byte[] bArr = this._inputBuffer;
        int i7 = this._inputPtr;
        this._inputPtr = i7 + 1;
        byte b7 = bArr[i7];
        if (b7 == 34 || b7 == 47 || b7 == 92) {
            return (char) b7;
        }
        if (b7 == 98) {
            return '\b';
        }
        if (b7 == 102) {
            return '\f';
        }
        if (b7 == 110) {
            return '\n';
        }
        if (b7 == 114) {
            return '\r';
        }
        if (b7 == 116) {
            return '\t';
        }
        if (b7 != 117) {
            return _handleUnrecognizedCharacterEscape((char) _decodeCharForError(b7));
        }
        int i8 = 0;
        for (int i9 = 0; i9 < 4; i9++) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOF(" in character escape sequence");
            }
            byte[] bArr2 = this._inputBuffer;
            int i10 = this._inputPtr;
            this._inputPtr = i10 + 1;
            byte b8 = bArr2[i10];
            int iCharToHex = CharTypes.charToHex(b8);
            if (iCharToHex < 0) {
                _reportUnexpectedChar(b8, "expected a hex-digit for character escape sequence");
            }
            i8 = (i8 << 4) | iCharToHex;
        }
        return (char) i8;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected void _finishString() throws IOException {
        int i7 = this._inputPtr;
        if (i7 >= this._inputEnd) {
            loadMoreGuaranteed();
            i7 = this._inputPtr;
        }
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = sInputCodesUtf8;
        int iMin = Math.min(this._inputEnd, cArrEmptyAndGetCurrentSegment.length + i7);
        byte[] bArr = this._inputBuffer;
        int i8 = 0;
        while (i7 < iMin) {
            int i9 = bArr[i7] & 255;
            if (iArr[i9] != 0) {
                if (i9 != 34) {
                    break;
                }
                this._inputPtr = i7 + 1;
                this._textBuffer.setCurrentLength(i8);
                return;
            }
            i7++;
            cArrEmptyAndGetCurrentSegment[i8] = (char) i9;
            i8++;
        }
        this._inputPtr = i7;
        _finishString2(cArrEmptyAndGetCurrentSegment, i8);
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
        int[] iArr = sInputCodesUtf8;
        byte[] bArr = this._inputBuffer;
        int i7 = 0;
        while (true) {
            if (this._inputPtr >= this._inputEnd) {
                loadMoreGuaranteed();
            }
            if (i7 >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                i7 = 0;
            }
            int i8 = this._inputEnd;
            int length = this._inputPtr + (cArrEmptyAndGetCurrentSegment.length - i7);
            if (length < i8) {
                i8 = length;
            }
            while (true) {
                int i9 = this._inputPtr;
                if (i9 >= i8) {
                    break;
                }
                int i10 = i9 + 1;
                this._inputPtr = i10;
                int i_decodeEscaped = bArr[i9] & 255;
                if (i_decodeEscaped == 39 || iArr[i_decodeEscaped] != 0) {
                    if (i_decodeEscaped != 39) {
                        int i11 = iArr[i_decodeEscaped];
                        if (i11 != 1) {
                            if (i11 == 2) {
                                i_decodeEscaped = _decodeUtf8_2(i_decodeEscaped);
                            } else if (i11 == 3) {
                                i_decodeEscaped = this._inputEnd - i10 >= 2 ? _decodeUtf8_3fast(i_decodeEscaped) : _decodeUtf8_3(i_decodeEscaped);
                            } else if (i11 != 4) {
                                if (i_decodeEscaped < 32) {
                                    _throwUnquotedSpace(i_decodeEscaped, "string value");
                                }
                                _reportInvalidChar(i_decodeEscaped);
                            } else {
                                int i_decodeUtf8_4 = _decodeUtf8_4(i_decodeEscaped);
                                int i12 = i7 + 1;
                                cArrEmptyAndGetCurrentSegment[i7] = (char) ((i_decodeUtf8_4 >> 10) | 55296);
                                if (i12 >= cArrEmptyAndGetCurrentSegment.length) {
                                    cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                                    i7 = 0;
                                } else {
                                    i7 = i12;
                                }
                                i_decodeEscaped = 56320 | (i_decodeUtf8_4 & AnalyticsListener.EVENT_DRM_KEYS_LOADED);
                            }
                        } else if (i_decodeEscaped != 34) {
                            i_decodeEscaped = _decodeEscaped();
                        }
                        if (i7 >= cArrEmptyAndGetCurrentSegment.length) {
                            cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                            i7 = 0;
                        }
                        cArrEmptyAndGetCurrentSegment[i7] = (char) i_decodeEscaped;
                        i7++;
                        break;
                    }
                    this._textBuffer.setCurrentLength(i7);
                    return JsonToken.VALUE_STRING;
                }
                cArrEmptyAndGetCurrentSegment[i7] = (char) i_decodeEscaped;
                i7++;
            }
        }
    }

    protected JsonToken _handleInvalidNumberStart(int i7, boolean z6) throws IOException {
        if (i7 == 73) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOFInValue();
            }
            byte[] bArr = this._inputBuffer;
            int i8 = this._inputPtr;
            this._inputPtr = i8 + 1;
            i7 = bArr[i8];
            if (i7 == 78) {
                String str = z6 ? "-INF" : "+INF";
                _matchToken(str, 3);
                if (isEnabled(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS)) {
                    return resetAsNaN(str, z6 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
                }
                _reportError("Non-standard token '" + str + "': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
            } else if (i7 == 110) {
                String str2 = z6 ? "-Infinity" : "+Infinity";
                _matchToken(str2, 3);
                if (isEnabled(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS)) {
                    return resetAsNaN(str2, z6 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
                }
                _reportError("Non-standard token '" + str2 + "': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
            }
        }
        reportUnexpectedNumberChar(i7, "expected digit (0-9) to follow minus sign, for valid numeric value");
        return null;
    }

    protected JsonToken _handleUnexpectedValue(int i7) throws IOException {
        if (i7 != 39) {
            if (i7 == 43) {
                if (this._inputPtr >= this._inputEnd && !loadMore()) {
                    _reportInvalidEOFInValue();
                }
                byte[] bArr = this._inputBuffer;
                int i8 = this._inputPtr;
                this._inputPtr = i8 + 1;
                return _handleInvalidNumberStart(bArr[i8] & 255, false);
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

    protected Name _handleUnusualFieldName(int i7) throws IOException {
        if (i7 == 39 && isEnabled(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return _parseApostropheFieldName();
        }
        if (!isEnabled(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            _reportUnexpectedChar(i7, "was expecting double-quote to start field name");
        }
        int[] inputCodeUtf8JsNames = CharTypes.getInputCodeUtf8JsNames();
        if (inputCodeUtf8JsNames[i7] != 0) {
            _reportUnexpectedChar(i7, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int[] iArrGrowArrayBy = this._quadBuffer;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i8 < 4) {
                i8++;
                i10 = i7 | (i10 << 8);
            } else {
                if (i9 >= iArrGrowArrayBy.length) {
                    iArrGrowArrayBy = growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                    this._quadBuffer = iArrGrowArrayBy;
                }
                iArrGrowArrayBy[i9] = i10;
                i10 = i7;
                i9++;
                i8 = 1;
            }
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOF(" in field name");
            }
            byte[] bArr = this._inputBuffer;
            int i11 = this._inputPtr;
            i7 = bArr[i11] & 255;
            if (inputCodeUtf8JsNames[i7] != 0) {
                break;
            }
            this._inputPtr = i11 + 1;
        }
        if (i8 > 0) {
            if (i9 >= iArrGrowArrayBy.length) {
                iArrGrowArrayBy = growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                this._quadBuffer = iArrGrowArrayBy;
            }
            iArrGrowArrayBy[i9] = i10;
            i9++;
        }
        Name nameFindName = this._symbols.findName(iArrGrowArrayBy, i9);
        return nameFindName == null ? addName(iArrGrowArrayBy, i9, i8) : nameFindName;
    }

    protected boolean _loadToHaveAtLeast(int i7) throws IOException {
        if (this._inputStream == null) {
            return false;
        }
        int i8 = this._inputEnd;
        int i9 = this._inputPtr;
        int i10 = i8 - i9;
        if (i10 <= 0 || i9 <= 0) {
            this._inputEnd = 0;
        } else {
            this._currInputProcessed += (long) i9;
            this._currInputRowStart -= i9;
            byte[] bArr = this._inputBuffer;
            System.arraycopy(bArr, i9, bArr, 0, i10);
            this._inputEnd = i10;
        }
        this._inputPtr = 0;
        while (true) {
            int i11 = this._inputEnd;
            if (i11 >= i7) {
                return true;
            }
            InputStream inputStream = this._inputStream;
            byte[] bArr2 = this._inputBuffer;
            int i12 = inputStream.read(bArr2, i11, bArr2.length - i11);
            if (i12 < 1) {
                _closeInput();
                if (i12 != 0) {
                    return false;
                }
                throw new IOException("InputStream.read() returned 0 characters when trying to read " + i10 + " bytes");
            }
            this._inputEnd += i12;
        }
    }

    protected void _matchToken(String str, int i7) throws IOException {
        int i8;
        int i9;
        int length = str.length();
        do {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOF(" in a value");
            }
            if (this._inputBuffer[this._inputPtr] != str.charAt(i7)) {
                _reportInvalidToken(str.substring(0, i7), "'null', 'true', 'false' or NaN");
            }
            i8 = this._inputPtr + 1;
            this._inputPtr = i8;
            i7++;
        } while (i7 < length);
        if ((i8 < this._inputEnd || loadMore()) && (i9 = this._inputBuffer[this._inputPtr] & 255) >= 48 && i9 != 93 && i9 != 125 && Character.isJavaIdentifierPart((char) _decodeCharForError(i9))) {
            this._inputPtr++;
            _reportInvalidToken(str.substring(0, i7), "'null', 'true', 'false' or NaN");
        }
    }

    protected Name _parseApostropheFieldName() throws IOException {
        if (this._inputPtr >= this._inputEnd && !loadMore()) {
            _reportInvalidEOF(": was expecting closing ''' for name");
        }
        byte[] bArr = this._inputBuffer;
        int i7 = this._inputPtr;
        this._inputPtr = i7 + 1;
        int i_decodeEscaped = bArr[i7] & 255;
        if (i_decodeEscaped == 39) {
            return BytesToNameCanonicalizer.getEmptyName();
        }
        int[] iArrGrowArrayBy = this._quadBuffer;
        int[] iArr = sInputCodesLatin1;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i_decodeEscaped != 39) {
            if (i_decodeEscaped != 34 && iArr[i_decodeEscaped] != 0) {
                if (i_decodeEscaped != 92) {
                    _throwUnquotedSpace(i_decodeEscaped, "name");
                } else {
                    i_decodeEscaped = _decodeEscaped();
                }
                if (i_decodeEscaped > 127) {
                    if (i8 >= 4) {
                        if (i9 >= iArrGrowArrayBy.length) {
                            iArrGrowArrayBy = growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                            this._quadBuffer = iArrGrowArrayBy;
                        }
                        iArrGrowArrayBy[i9] = i10;
                        i10 = 0;
                        i9++;
                        i8 = 0;
                    }
                    if (i_decodeEscaped < 2048) {
                        i10 = (i10 << 8) | (i_decodeEscaped >> 6) | PsExtractor.AUDIO_STREAM;
                        i8++;
                    } else {
                        int i11 = (i10 << 8) | (i_decodeEscaped >> 12) | 224;
                        int i12 = i8 + 1;
                        if (i12 >= 4) {
                            if (i9 >= iArrGrowArrayBy.length) {
                                iArrGrowArrayBy = growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                                this._quadBuffer = iArrGrowArrayBy;
                            }
                            iArrGrowArrayBy[i9] = i11;
                            i11 = 0;
                            i9++;
                            i12 = 0;
                        }
                        i10 = (i11 << 8) | ((i_decodeEscaped >> 6) & 63) | 128;
                        i8 = i12 + 1;
                    }
                    i_decodeEscaped = (i_decodeEscaped & 63) | 128;
                }
            }
            if (i8 < 4) {
                i8++;
                i10 = i_decodeEscaped | (i10 << 8);
            } else {
                if (i9 >= iArrGrowArrayBy.length) {
                    iArrGrowArrayBy = growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                    this._quadBuffer = iArrGrowArrayBy;
                }
                iArrGrowArrayBy[i9] = i10;
                i10 = i_decodeEscaped;
                i9++;
                i8 = 1;
            }
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOF(" in field name");
            }
            byte[] bArr2 = this._inputBuffer;
            int i13 = this._inputPtr;
            this._inputPtr = i13 + 1;
            i_decodeEscaped = bArr2[i13] & 255;
        }
        if (i8 > 0) {
            if (i9 >= iArrGrowArrayBy.length) {
                iArrGrowArrayBy = growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                this._quadBuffer = iArrGrowArrayBy;
            }
            iArrGrowArrayBy[i9] = i10;
            i9++;
        }
        Name nameFindName = this._symbols.findName(iArrGrowArrayBy, i9);
        return nameFindName == null ? addName(iArrGrowArrayBy, i9, i8) : nameFindName;
    }

    protected Name _parseFieldName(int i7) throws IOException {
        if (i7 != 34) {
            return _handleUnusualFieldName(i7);
        }
        int i8 = this._inputPtr;
        if (i8 + 9 > this._inputEnd) {
            return slowParseFieldName();
        }
        byte[] bArr = this._inputBuffer;
        int[] iArr = sInputCodesLatin1;
        int i9 = i8 + 1;
        this._inputPtr = i9;
        int i10 = bArr[i8] & 255;
        if (iArr[i10] != 0) {
            return i10 == 34 ? BytesToNameCanonicalizer.getEmptyName() : parseFieldName(0, i10, 0);
        }
        int i11 = i8 + 2;
        this._inputPtr = i11;
        int i12 = bArr[i9] & 255;
        if (iArr[i12] != 0) {
            return i12 == 34 ? findName(i10, 1) : parseFieldName(i10, i12, 1);
        }
        int i13 = i12 | (i10 << 8);
        int i14 = i8 + 3;
        this._inputPtr = i14;
        int i15 = bArr[i11] & 255;
        if (iArr[i15] != 0) {
            return i15 == 34 ? findName(i13, 2) : parseFieldName(i13, i15, 2);
        }
        int i16 = (i13 << 8) | i15;
        int i17 = i8 + 4;
        this._inputPtr = i17;
        int i18 = bArr[i14] & 255;
        if (iArr[i18] != 0) {
            return i18 == 34 ? findName(i16, 3) : parseFieldName(i16, i18, 3);
        }
        int i19 = (i16 << 8) | i18;
        this._inputPtr = i8 + 5;
        int i20 = bArr[i17] & 255;
        if (iArr[i20] != 0) {
            return i20 == 34 ? findName(i19, 4) : parseFieldName(i19, i20, 4);
        }
        this._quad1 = i19;
        return parseMediumFieldName(i20, iArr);
    }

    protected int _readBinary(Base64Variant base64Variant, OutputStream outputStream, byte[] bArr) throws IOException {
        int length = bArr.length - 3;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (this._inputPtr >= this._inputEnd) {
                loadMoreGuaranteed();
            }
            byte[] bArr2 = this._inputBuffer;
            int i9 = this._inputPtr;
            this._inputPtr = i9 + 1;
            int i10 = bArr2[i9] & 255;
            if (i10 > 32) {
                int iDecodeBase64Char = base64Variant.decodeBase64Char(i10);
                if (iDecodeBase64Char < 0) {
                    if (i10 == 34) {
                        break;
                    }
                    iDecodeBase64Char = _decodeBase64Escape(base64Variant, i10, 0);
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
                byte[] bArr3 = this._inputBuffer;
                int i11 = this._inputPtr;
                this._inputPtr = i11 + 1;
                int i12 = bArr3[i11] & 255;
                int iDecodeBase64Char2 = base64Variant.decodeBase64Char(i12);
                if (iDecodeBase64Char2 < 0) {
                    iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, i12, 1);
                }
                int i13 = (iDecodeBase64Char << 6) | iDecodeBase64Char2;
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                byte[] bArr4 = this._inputBuffer;
                int i14 = this._inputPtr;
                this._inputPtr = i14 + 1;
                int i15 = bArr4[i14] & 255;
                int iDecodeBase64Char3 = base64Variant.decodeBase64Char(i15);
                if (iDecodeBase64Char3 < 0) {
                    if (iDecodeBase64Char3 != -2) {
                        if (i15 == 34 && !base64Variant.usesPadding()) {
                            bArr[i7] = (byte) (i13 >> 4);
                            i7++;
                            break;
                        }
                        iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, i15, 2);
                    }
                    if (iDecodeBase64Char3 == -2) {
                        if (this._inputPtr >= this._inputEnd) {
                            loadMoreGuaranteed();
                        }
                        byte[] bArr5 = this._inputBuffer;
                        int i16 = this._inputPtr;
                        this._inputPtr = i16 + 1;
                        int i17 = bArr5[i16] & 255;
                        if (!base64Variant.usesPaddingChar(i17)) {
                            throw reportInvalidBase64Char(base64Variant, i17, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                        bArr[i7] = (byte) (i13 >> 4);
                        i7++;
                    }
                }
                int i18 = (i13 << 6) | iDecodeBase64Char3;
                if (this._inputPtr >= this._inputEnd) {
                    loadMoreGuaranteed();
                }
                byte[] bArr6 = this._inputBuffer;
                int i19 = this._inputPtr;
                this._inputPtr = i19 + 1;
                int i20 = bArr6[i19] & 255;
                int iDecodeBase64Char4 = base64Variant.decodeBase64Char(i20);
                if (iDecodeBase64Char4 < 0) {
                    if (iDecodeBase64Char4 != -2) {
                        if (i20 == 34 && !base64Variant.usesPadding()) {
                            int i21 = i7 + 1;
                            bArr[i7] = (byte) (i18 >> 10);
                            i7 += 2;
                            bArr[i21] = (byte) (i18 >> 2);
                            break;
                        }
                        iDecodeBase64Char4 = _decodeBase64Escape(base64Variant, i20, 3);
                    }
                    if (iDecodeBase64Char4 == -2) {
                        int i22 = i7 + 1;
                        bArr[i7] = (byte) (i18 >> 10);
                        i7 += 2;
                        bArr[i22] = (byte) (i18 >> 2);
                    }
                }
                int i23 = (i18 << 6) | iDecodeBase64Char4;
                bArr[i7] = (byte) (i23 >> 16);
                int i24 = i7 + 2;
                bArr[i7 + 1] = (byte) (i23 >> 8);
                i7 += 3;
                bArr[i24] = (byte) i23;
            }
        }
        this._tokenIncomplete = false;
        if (i7 <= 0) {
            return i8;
        }
        int i25 = i8 + i7;
        outputStream.write(bArr, 0, i7);
        return i25;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected void _releaseBuffers() throws IOException {
        byte[] bArr;
        super._releaseBuffers();
        if (!this._bufferRecyclable || (bArr = this._inputBuffer) == null) {
            return;
        }
        this._inputBuffer = null;
        this._ioContext.releaseReadIOBuffer(bArr);
    }

    protected void _reportInvalidChar(int i7) throws JsonParseException {
        if (i7 < 32) {
            _throwInvalidSpace(i7);
        }
        _reportInvalidInitial(i7);
    }

    protected void _reportInvalidInitial(int i7) throws JsonParseException {
        _reportError("Invalid UTF-8 start byte 0x" + Integer.toHexString(i7));
    }

    protected void _reportInvalidOther(int i7) throws JsonParseException {
        _reportError("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i7));
    }

    protected void _reportInvalidToken(String str, String str2) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                break;
            }
            byte[] bArr = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            char c_decodeCharForError = (char) _decodeCharForError(bArr[i7]);
            if (!Character.isJavaIdentifierPart(c_decodeCharForError)) {
                break;
            } else {
                sb.append(c_decodeCharForError);
            }
        }
        _reportError("Unrecognized token '" + sb.toString() + "': was expecting " + str2);
    }

    protected void _skipCR() throws IOException {
        if (this._inputPtr < this._inputEnd || loadMore()) {
            byte[] bArr = this._inputBuffer;
            int i7 = this._inputPtr;
            if (bArr[i7] == 10) {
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
        int[] iArr = sInputCodesUtf8;
        byte[] bArr = this._inputBuffer;
        while (true) {
            int i7 = this._inputPtr;
            int i8 = this._inputEnd;
            if (i7 >= i8) {
                loadMoreGuaranteed();
                i7 = this._inputPtr;
                i8 = this._inputEnd;
            }
            while (true) {
                if (i7 >= i8) {
                    this._inputPtr = i7;
                    break;
                }
                int i9 = i7 + 1;
                int i10 = bArr[i7] & 255;
                int i11 = iArr[i10];
                if (i11 != 0) {
                    this._inputPtr = i9;
                    if (i10 != 34) {
                        if (i11 == 1) {
                            _decodeEscaped();
                            break;
                        }
                        if (i11 == 2) {
                            _skipUtf8_2(i10);
                            break;
                        }
                        if (i11 == 3) {
                            _skipUtf8_3(i10);
                            break;
                        }
                        if (i11 == 4) {
                            _skipUtf8_4(i10);
                            break;
                        } else if (i10 >= 32) {
                            _reportInvalidChar(i10);
                            break;
                        } else {
                            _throwUnquotedSpace(i10, "string value");
                            break;
                        }
                    }
                    return;
                }
                i7 = i9;
            }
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
        return this._inputStream;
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
            int[] r2 = com.fasterxml.jackson.core.json.UTF8StreamJsonParser.AnonymousClass1.$SwitchMap$com$fasterxml$jackson$core$JsonToken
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
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8StreamJsonParser.getTextOffset():int");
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
        InputStream inputStream = this._inputStream;
        if (inputStream != null) {
            byte[] bArr = this._inputBuffer;
            int i8 = inputStream.read(bArr, 0, bArr.length);
            if (i8 > 0) {
                this._inputPtr = 0;
                this._inputEnd = i8;
                return true;
            }
            _closeInput();
            if (i8 == 0) {
                throw new IOException("InputStream.read() returned 0 characters when trying to read " + this._inputBuffer.length + " bytes");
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
    public boolean nextFieldName(SerializableString serializableString) throws IOException {
        this._numTypesValid = 0;
        if (this._currToken == JsonToken.FIELD_NAME) {
            _nextAfterName();
            return false;
        }
        if (this._tokenIncomplete) {
            _skipString();
        }
        int i_skipWSOrEnd = _skipWSOrEnd();
        if (i_skipWSOrEnd < 0) {
            close();
            this._currToken = null;
            return false;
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
            this._currToken = JsonToken.END_ARRAY;
            return false;
        }
        if (i_skipWSOrEnd == 125) {
            if (!this._parsingContext.inObject()) {
                _reportMismatchedEndMarker(i_skipWSOrEnd, ']');
            }
            this._parsingContext = this._parsingContext.getParent();
            this._currToken = JsonToken.END_OBJECT;
            return false;
        }
        if (this._parsingContext.expectComma()) {
            if (i_skipWSOrEnd != 44) {
                _reportUnexpectedChar(i_skipWSOrEnd, "was expecting comma to separate " + this._parsingContext.getTypeDesc() + " entries");
            }
            i_skipWSOrEnd = _skipWS();
        }
        if (!this._parsingContext.inObject()) {
            _nextTokenNotInObject(i_skipWSOrEnd);
            return false;
        }
        if (i_skipWSOrEnd == 34) {
            byte[] bArrAsQuotedUTF8 = serializableString.asQuotedUTF8();
            int length = bArrAsQuotedUTF8.length;
            int i8 = this._inputPtr;
            if (i8 + length < this._inputEnd) {
                int i9 = i8 + length;
                if (this._inputBuffer[i9] == 34) {
                    for (int i10 = 0; i10 != length; i10++) {
                        if (bArrAsQuotedUTF8[i10] == this._inputBuffer[i8 + i10]) {
                        }
                    }
                    this._inputPtr = i9 + 1;
                    this._parsingContext.setCurrentName(serializableString.getValue());
                    this._currToken = JsonToken.FIELD_NAME;
                    _isNextTokenNameYes();
                    return true;
                }
            }
        }
        return _isNextTokenNameMaybe(i_skipWSOrEnd, serializableString);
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

    /* JADX WARN: Code duplicated, block: B:62:0x0112  */
    /* JADX WARN: Code duplicated, block: B:65:0x0122  */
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
        if (!this._parsingContext.inObject()) {
            return _nextTokenNotInObject(i_skipWSOrEnd);
        }
        this._parsingContext.setCurrentName(_parseFieldName(i_skipWSOrEnd).getName());
        this._currToken = jsonToken2;
        int i_skipWS = _skipWS();
        if (i_skipWS != 58) {
            _reportUnexpectedChar(i_skipWS, "was expecting a colon to separate field name and value");
        }
        int i_skipWS2 = _skipWS();
        if (i_skipWS2 == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return this._currToken;
        }
        if (i_skipWS2 == 45) {
            numberText = parseNumberText(i_skipWS2);
        } else if (i_skipWS2 == 91) {
            numberText = JsonToken.START_ARRAY;
        } else if (i_skipWS2 == 93) {
            _reportUnexpectedChar(i_skipWS2, "expected a value");
            _matchToken("true", 1);
            numberText = JsonToken.VALUE_TRUE;
        } else if (i_skipWS2 == 102) {
            _matchToken(DirectionsCriteria.OVERVIEW_FALSE, 1);
            numberText = JsonToken.VALUE_FALSE;
        } else if (i_skipWS2 == 110) {
            _matchToken(BuildConfig.TRAVIS, 1);
            numberText = JsonToken.VALUE_NULL;
        } else if (i_skipWS2 == 116) {
            _matchToken("true", 1);
            numberText = JsonToken.VALUE_TRUE;
        } else if (i_skipWS2 == 123) {
            numberText = JsonToken.START_OBJECT;
        } else if (i_skipWS2 != 125) {
            switch (i_skipWS2) {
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
                    numberText = parseNumberText(i_skipWS2);
                    break;
                default:
                    numberText = _handleUnexpectedValue(i_skipWS2);
                    break;
            }
        } else {
            _reportUnexpectedChar(i_skipWS2, "expected a value");
            _matchToken("true", 1);
            numberText = JsonToken.VALUE_TRUE;
        }
        this._nextToken = numberText;
        return this._currToken;
    }

    protected Name parseEscapedFieldName(int[] iArr, int i7, int i8, int i9, int i10) throws IOException {
        int[] iArr2 = sInputCodesLatin1;
        while (true) {
            if (iArr2[i9] != 0) {
                if (i9 == 34) {
                    break;
                }
                if (i9 != 92) {
                    _throwUnquotedSpace(i9, "name");
                } else {
                    i9 = _decodeEscaped();
                }
                if (i9 > 127) {
                    int i11 = 0;
                    if (i10 >= 4) {
                        if (i7 >= iArr.length) {
                            iArr = growArrayBy(iArr, iArr.length);
                            this._quadBuffer = iArr;
                        }
                        iArr[i7] = i8;
                        i7++;
                        i8 = 0;
                        i10 = 0;
                    }
                    if (i9 < 2048) {
                        i8 = (i8 << 8) | (i9 >> 6) | PsExtractor.AUDIO_STREAM;
                        i10++;
                    } else {
                        int i12 = (i8 << 8) | (i9 >> 12) | 224;
                        int i13 = i10 + 1;
                        if (i13 >= 4) {
                            if (i7 >= iArr.length) {
                                iArr = growArrayBy(iArr, iArr.length);
                                this._quadBuffer = iArr;
                            }
                            iArr[i7] = i12;
                            i7++;
                            i13 = 0;
                        } else {
                            i11 = i12;
                        }
                        i8 = (i11 << 8) | ((i9 >> 6) & 63) | 128;
                        i10 = i13 + 1;
                    }
                    i9 = (i9 & 63) | 128;
                }
            }
            if (i10 < 4) {
                i10++;
                i8 = (i8 << 8) | i9;
            } else {
                if (i7 >= iArr.length) {
                    iArr = growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                iArr[i7] = i8;
                i8 = i9;
                i7++;
                i10 = 1;
            }
            if (this._inputPtr >= this._inputEnd && !loadMore()) {
                _reportInvalidEOF(" in field name");
            }
            byte[] bArr = this._inputBuffer;
            int i14 = this._inputPtr;
            this._inputPtr = i14 + 1;
            i9 = bArr[i14] & 255;
        }
        if (i10 > 0) {
            if (i7 >= iArr.length) {
                iArr = growArrayBy(iArr, iArr.length);
                this._quadBuffer = iArr;
            }
            iArr[i7] = i8;
            i7++;
        }
        Name nameFindName = this._symbols.findName(iArr, i7);
        return nameFindName == null ? addName(iArr, i7, i10) : nameFindName;
    }

    protected Name parseLongFieldName(int i7) throws IOException {
        int[] iArr = sInputCodesLatin1;
        int i8 = 2;
        while (true) {
            int i9 = this._inputEnd;
            int i10 = this._inputPtr;
            if (i9 - i10 < 4) {
                return parseEscapedFieldName(this._quadBuffer, i8, 0, i7, 0);
            }
            byte[] bArr = this._inputBuffer;
            int i11 = i10 + 1;
            this._inputPtr = i11;
            int i12 = bArr[i10] & 255;
            if (iArr[i12] != 0) {
                return i12 == 34 ? findName(this._quadBuffer, i8, i7, 1) : parseEscapedFieldName(this._quadBuffer, i8, i7, i12, 1);
            }
            int i13 = (i7 << 8) | i12;
            int i14 = i10 + 2;
            this._inputPtr = i14;
            int i15 = bArr[i11] & 255;
            if (iArr[i15] != 0) {
                return i15 == 34 ? findName(this._quadBuffer, i8, i13, 2) : parseEscapedFieldName(this._quadBuffer, i8, i13, i15, 2);
            }
            int i16 = (i13 << 8) | i15;
            int i17 = i10 + 3;
            this._inputPtr = i17;
            int i18 = bArr[i14] & 255;
            if (iArr[i18] != 0) {
                return i18 == 34 ? findName(this._quadBuffer, i8, i16, 3) : parseEscapedFieldName(this._quadBuffer, i8, i16, i18, 3);
            }
            int i19 = (i16 << 8) | i18;
            this._inputPtr = i10 + 4;
            int i20 = bArr[i17] & 255;
            if (iArr[i20] != 0) {
                return i20 == 34 ? findName(this._quadBuffer, i8, i19, 4) : parseEscapedFieldName(this._quadBuffer, i8, i19, i20, 4);
            }
            int[] iArr2 = this._quadBuffer;
            if (i8 >= iArr2.length) {
                this._quadBuffer = growArrayBy(iArr2, i8);
            }
            this._quadBuffer[i8] = i19;
            i8++;
            i7 = i20;
        }
    }

    protected Name parseMediumFieldName(int i7, int[] iArr) throws IOException {
        byte[] bArr = this._inputBuffer;
        int i8 = this._inputPtr;
        int i9 = i8 + 1;
        this._inputPtr = i9;
        int i10 = bArr[i8] & 255;
        if (iArr[i10] != 0) {
            return i10 == 34 ? findName(this._quad1, i7, 1) : parseFieldName(this._quad1, i7, i10, 1);
        }
        int i11 = (i7 << 8) | i10;
        int i12 = i8 + 2;
        this._inputPtr = i12;
        int i13 = bArr[i9] & 255;
        if (iArr[i13] != 0) {
            return i13 == 34 ? findName(this._quad1, i11, 2) : parseFieldName(this._quad1, i11, i13, 2);
        }
        int i14 = (i11 << 8) | i13;
        int i15 = i8 + 3;
        this._inputPtr = i15;
        int i16 = bArr[i12] & 255;
        if (iArr[i16] != 0) {
            return i16 == 34 ? findName(this._quad1, i14, 3) : parseFieldName(this._quad1, i14, i16, 3);
        }
        int i17 = (i14 << 8) | i16;
        this._inputPtr = i8 + 4;
        int i18 = bArr[i15] & 255;
        if (iArr[i18] != 0) {
            return i18 == 34 ? findName(this._quad1, i17, 4) : parseFieldName(this._quad1, i17, i18, 4);
        }
        int[] iArr2 = this._quadBuffer;
        iArr2[0] = this._quad1;
        iArr2[1] = i17;
        return parseLongFieldName(i18);
    }

    protected JsonToken parseNumberText(int i7) throws IOException {
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int i8 = 1;
        int i9 = 0;
        boolean z6 = i7 == 45;
        if (z6) {
            cArrEmptyAndGetCurrentSegment[0] = '-';
            if (this._inputPtr >= this._inputEnd) {
                loadMoreGuaranteed();
            }
            byte[] bArr = this._inputBuffer;
            int i10 = this._inputPtr;
            this._inputPtr = i10 + 1;
            i7 = bArr[i10] & 255;
            if (i7 < 48 || i7 > 57) {
                return _handleInvalidNumberStart(i7, true);
            }
            i9 = 1;
        }
        if (i7 == 48) {
            i7 = _verifyNoLeadingZeroes();
        }
        int i11 = i9 + 1;
        cArrEmptyAndGetCurrentSegment[i9] = (char) i7;
        int length = this._inputPtr + cArrEmptyAndGetCurrentSegment.length;
        int i12 = this._inputEnd;
        if (length > i12) {
            length = i12;
        }
        while (true) {
            int i13 = this._inputPtr;
            if (i13 >= length) {
                return _parserNumber2(cArrEmptyAndGetCurrentSegment, i11, z6, i8);
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i13 + 1;
            int i14 = bArr2[i13] & 255;
            if (i14 < 48 || i14 > 57) {
                if (i14 == 46 || i14 == 101 || i14 == 69) {
                    return _parseFloatText(cArrEmptyAndGetCurrentSegment, i11, i14, z6, i8);
                }
                this._inputPtr = i13;
                this._textBuffer.setCurrentLength(i11);
                return resetInt(z6, i8);
            }
            i8++;
            cArrEmptyAndGetCurrentSegment[i11] = (char) i14;
            i11++;
        }
    }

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
    public int releaseBuffered(OutputStream outputStream) throws IOException {
        int i7 = this._inputEnd;
        int i8 = this._inputPtr;
        int i9 = i7 - i8;
        if (i9 < 1) {
            return 0;
        }
        outputStream.write(this._inputBuffer, i8, i9);
        return i9;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public void setCodec(ObjectCodec objectCodec) {
        this._objectCodec = objectCodec;
    }

    protected Name slowParseFieldName() throws IOException {
        if (this._inputPtr >= this._inputEnd && !loadMore()) {
            _reportInvalidEOF(": was expecting closing '\"' for name");
        }
        byte[] bArr = this._inputBuffer;
        int i7 = this._inputPtr;
        this._inputPtr = i7 + 1;
        int i8 = bArr[i7] & 255;
        return i8 == 34 ? BytesToNameCanonicalizer.getEmptyName() : parseEscapedFieldName(this._quadBuffer, 0, 0, i8, 0);
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.core.Versioned
    public Version version() {
        return CoreVersion.instance.version();
    }

    private Name parseFieldName(int i7, int i8, int i9, int i10) throws IOException {
        int[] iArr = this._quadBuffer;
        iArr[0] = i7;
        return parseEscapedFieldName(iArr, 1, i8, i9, i10);
    }

    protected void _reportInvalidOther(int i7, int i8) throws JsonParseException {
        this._inputPtr = i8;
        _reportInvalidOther(i7);
    }

    private Name findName(int i7, int i8, int i9) throws JsonParseException {
        Name nameFindName = this._symbols.findName(i7, i8);
        if (nameFindName != null) {
            return nameFindName;
        }
        int[] iArr = this._quadBuffer;
        iArr[0] = i7;
        iArr[1] = i8;
        return addName(iArr, 2, i9);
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

    private Name findName(int[] iArr, int i7, int i8, int i9) throws JsonParseException {
        if (i7 >= iArr.length) {
            iArr = growArrayBy(iArr, iArr.length);
            this._quadBuffer = iArr;
        }
        int i10 = i7 + 1;
        iArr[i7] = i8;
        Name nameFindName = this._symbols.findName(iArr, i10);
        return nameFindName == null ? addName(iArr, i10, i9) : nameFindName;
    }
}
