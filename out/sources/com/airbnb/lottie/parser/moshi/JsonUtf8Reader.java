package com.airbnb.lottie.parser.moshi;

import androidx.annotation.Nullable;
import com.google.maps.android.BuildConfig;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.io.EOFException;
import java.io.IOException;
import okio.f;
import okio.h;
import okio.i;

/* JADX INFO: loaded from: classes.dex */
final class JsonUtf8Reader extends JsonReader {
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_BUFFERED_NAME = 15;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 18;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 16;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 17;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    private final f buffer;
    private int peeked = 0;
    private long peekedLong;
    private int peekedNumberLength;

    @Nullable
    private String peekedString;
    private final h source;
    private static final i SINGLE_QUOTE_OR_SLASH = i.k("'\\");
    private static final i DOUBLE_QUOTE_OR_SLASH = i.k("\"\\");
    private static final i UNQUOTED_STRING_TERMINALS = i.k("{}[]:, \n\t\r\f/\\;#=");
    private static final i LINEFEED_OR_CARRIAGE_RETURN = i.k("\n\r");
    private static final i CLOSING_BLOCK_COMMENT = i.k("*/");

    JsonUtf8Reader(h hVar) {
        if (hVar == null) {
            throw new NullPointerException("source == null");
        }
        this.source = hVar;
        this.buffer = hVar.E();
        pushScope(6);
    }

    private void checkLenient() throws IOException {
        if (!this.lenient) {
            throw syntaxError("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int doPeek() throws IOException {
        int[] iArr = this.scopes;
        int i7 = this.stackSize;
        int i8 = iArr[i7 - 1];
        if (i8 == 1) {
            iArr[i7 - 1] = 2;
        } else if (i8 == 2) {
            int iNextNonWhitespace = nextNonWhitespace(true);
            this.buffer.readByte();
            if (iNextNonWhitespace != 44) {
                if (iNextNonWhitespace != 59) {
                    if (iNextNonWhitespace != 93) {
                        throw syntaxError("Unterminated array");
                    }
                    this.peeked = 4;
                    return 4;
                }
                checkLenient();
            }
        } else {
            if (i8 == 3 || i8 == 5) {
                iArr[i7 - 1] = 4;
                if (i8 == 5) {
                    int iNextNonWhitespace2 = nextNonWhitespace(true);
                    this.buffer.readByte();
                    if (iNextNonWhitespace2 != 44) {
                        if (iNextNonWhitespace2 != 59) {
                            if (iNextNonWhitespace2 != 125) {
                                throw syntaxError("Unterminated object");
                            }
                            this.peeked = 2;
                            return 2;
                        }
                        checkLenient();
                    }
                }
                int iNextNonWhitespace3 = nextNonWhitespace(true);
                if (iNextNonWhitespace3 == 34) {
                    this.buffer.readByte();
                    this.peeked = 13;
                    return 13;
                }
                if (iNextNonWhitespace3 == 39) {
                    this.buffer.readByte();
                    checkLenient();
                    this.peeked = 12;
                    return 12;
                }
                if (iNextNonWhitespace3 != 125) {
                    checkLenient();
                    if (!isLiteral((char) iNextNonWhitespace3)) {
                        throw syntaxError("Expected name");
                    }
                    this.peeked = 14;
                    return 14;
                }
                if (i8 == 5) {
                    throw syntaxError("Expected name");
                }
                this.buffer.readByte();
                this.peeked = 2;
                return 2;
            }
            if (i8 == 4) {
                iArr[i7 - 1] = 5;
                int iNextNonWhitespace4 = nextNonWhitespace(true);
                this.buffer.readByte();
                if (iNextNonWhitespace4 != 58) {
                    if (iNextNonWhitespace4 != 61) {
                        throw syntaxError("Expected ':'");
                    }
                    checkLenient();
                    if (this.source.request(1L) && this.buffer.s(0L) == 62) {
                        this.buffer.readByte();
                    }
                }
            } else if (i8 == 6) {
                iArr[i7 - 1] = 7;
            } else if (i8 == 7) {
                if (nextNonWhitespace(false) == -1) {
                    this.peeked = 18;
                    return 18;
                }
                checkLenient();
            } else if (i8 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iNextNonWhitespace5 = nextNonWhitespace(true);
        if (iNextNonWhitespace5 == 34) {
            this.buffer.readByte();
            this.peeked = 9;
            return 9;
        }
        if (iNextNonWhitespace5 == 39) {
            checkLenient();
            this.buffer.readByte();
            this.peeked = 8;
            return 8;
        }
        if (iNextNonWhitespace5 != 44 && iNextNonWhitespace5 != 59) {
            if (iNextNonWhitespace5 == 91) {
                this.buffer.readByte();
                this.peeked = 3;
                return 3;
            }
            if (iNextNonWhitespace5 != 93) {
                if (iNextNonWhitespace5 == 123) {
                    this.buffer.readByte();
                    this.peeked = 1;
                    return 1;
                }
                int iPeekKeyword = peekKeyword();
                if (iPeekKeyword != 0) {
                    return iPeekKeyword;
                }
                int iPeekNumber = peekNumber();
                if (iPeekNumber != 0) {
                    return iPeekNumber;
                }
                if (!isLiteral(this.buffer.s(0L))) {
                    throw syntaxError("Expected value");
                }
                checkLenient();
                this.peeked = 10;
                return 10;
            }
            if (i8 == 1) {
                this.buffer.readByte();
                this.peeked = 4;
                return 4;
            }
        }
        if (i8 != 1 && i8 != 2) {
            throw syntaxError("Unexpected value");
        }
        checkLenient();
        this.peeked = 7;
        return 7;
    }

    private int findName(String str, JsonReader.Options options) {
        int length = options.strings.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (str.equals(options.strings[i7])) {
                this.peeked = 0;
                this.pathNames[this.stackSize - 1] = str;
                return i7;
            }
        }
        return -1;
    }

    private boolean isLiteral(int i7) throws IOException {
        if (i7 == 9 || i7 == 10 || i7 == 12 || i7 == 13 || i7 == 32) {
            return false;
        }
        if (i7 != 35) {
            if (i7 == 44) {
                return false;
            }
            if (i7 != 47 && i7 != 61) {
                if (i7 == 123 || i7 == 125 || i7 == 58) {
                    return false;
                }
                if (i7 != 59) {
                    switch (i7) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        checkLenient();
        return false;
    }

    private int nextNonWhitespace(boolean z6) throws IOException {
        byte bS;
        while (true) {
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (!this.source.request(i8)) {
                    if (z6) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bS = this.buffer.s(i7);
                if (bS == 10 || bS == 32 || bS == 13 || bS == 9) {
                    i7 = i8;
                }
            }
            this.buffer.skip(i7);
            if (bS == 47) {
                if (!this.source.request(2L)) {
                    return bS;
                }
                checkLenient();
                byte bS2 = this.buffer.s(1L);
                if (bS2 == 42) {
                    this.buffer.readByte();
                    this.buffer.readByte();
                    if (!skipToEndOfBlockComment()) {
                        throw syntaxError("Unterminated comment");
                    }
                } else {
                    if (bS2 != 47) {
                        return bS;
                    }
                    this.buffer.readByte();
                    this.buffer.readByte();
                    skipToEndOfLine();
                }
            } else {
                if (bS != 35) {
                    return bS;
                }
                checkLenient();
                skipToEndOfLine();
            }
        }
    }

    private String nextQuotedValue(i iVar) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jE = this.source.e(iVar);
            if (jE == -1) {
                throw syntaxError("Unterminated string");
            }
            if (this.buffer.s(jE) != 92) {
                if (sb == null) {
                    String strO = this.buffer.O(jE);
                    this.buffer.readByte();
                    return strO;
                }
                sb.append(this.buffer.O(jE));
                this.buffer.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.buffer.O(jE));
            this.buffer.readByte();
            sb.append(readEscapeCharacter());
        }
    }

    private String nextUnquotedValue() throws IOException {
        long jE = this.source.e(UNQUOTED_STRING_TERMINALS);
        return jE != -1 ? this.buffer.O(jE) : this.buffer.G();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private int peekKeyword() throws IOException {
        String str;
        String str2;
        int i7;
        byte bS = this.buffer.s(0L);
        if (bS == 116 || bS == 84) {
            str = "true";
            str2 = "TRUE";
            i7 = 5;
        } else if (bS == 102 || bS == 70) {
            str = DirectionsCriteria.OVERVIEW_FALSE;
            str2 = "FALSE";
            i7 = 6;
        } else {
            if (bS != 110 && bS != 78) {
                return 0;
            }
            str = BuildConfig.TRAVIS;
            str2 = "NULL";
            i7 = 7;
        }
        int length = str.length();
        int i8 = 1;
        while (i8 < length) {
            int i9 = i8 + 1;
            if (!this.source.request(i9)) {
                return 0;
            }
            byte bS2 = this.buffer.s(i8);
            if (bS2 != str.charAt(i8) && bS2 != str2.charAt(i8)) {
                return 0;
            }
            i8 = i9;
        }
        if (this.source.request(length + 1) && isLiteral(this.buffer.s(length))) {
            return 0;
        }
        this.buffer.skip(length);
        this.peeked = i7;
        return i7;
    }

    private int peekNumber() throws IOException {
        char c7;
        boolean z6 = true;
        long j7 = 0;
        int i7 = 0;
        char c8 = 0;
        boolean z7 = false;
        boolean z8 = true;
        while (true) {
            int i8 = i7 + 1;
            if (!this.source.request(i8)) {
                break;
            }
            byte bS = this.buffer.s(i7);
            if (bS != 43) {
                if (bS == 69 || bS == 101) {
                    if (c8 != 2 && c8 != 4) {
                        return 0;
                    }
                    c8 = 5;
                } else if (bS == 45) {
                    c7 = 6;
                    if (c8 == 0) {
                        c8 = 1;
                        z7 = true;
                    } else if (c8 != 5) {
                        return 0;
                    }
                } else if (bS != 46) {
                    if (bS < 48 || bS > 57) {
                        if (!isLiteral(bS)) {
                            break;
                        }
                        return 0;
                    }
                    if (c8 == z6 || c8 == 0) {
                        j7 = -(bS - 48);
                        c8 = 2;
                    } else if (c8 == 2) {
                        if (j7 == 0) {
                            return 0;
                        }
                        long j8 = (10 * j7) - ((long) (bS - 48));
                        z8 &= j7 > MIN_INCOMPLETE_INTEGER || (j7 == MIN_INCOMPLETE_INTEGER && j8 < j7);
                        j7 = j8;
                    } else if (c8 == 3) {
                        c8 = 4;
                    } else if (c8 == 5 || c8 == 6) {
                        c8 = 7;
                    }
                } else {
                    if (c8 != 2) {
                        return 0;
                    }
                    c8 = 3;
                }
                i7 = i8;
                z6 = true;
            } else {
                c7 = 6;
                if (c8 != 5) {
                    return 0;
                }
            }
            c8 = c7;
            i7 = i8;
            z6 = true;
        }
        if (c8 == 2 && z8 && ((j7 != Long.MIN_VALUE || z7) && (j7 != 0 || !z7))) {
            if (!z7) {
                j7 = -j7;
            }
            this.peekedLong = j7;
            this.buffer.skip(i7);
            this.peeked = 16;
            return 16;
        }
        if (c8 != 2 && c8 != 4 && c8 != 7) {
            return 0;
        }
        this.peekedNumberLength = i7;
        this.peeked = 17;
        return 17;
    }

    private char readEscapeCharacter() throws IOException {
        int i7;
        if (!this.source.request(1L)) {
            throw syntaxError("Unterminated escape sequence");
        }
        byte b7 = this.buffer.readByte();
        if (b7 == 10 || b7 == 34 || b7 == 39 || b7 == 47 || b7 == 92) {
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
            if (this.lenient) {
                return (char) b7;
            }
            throw syntaxError("Invalid escape sequence: \\" + ((char) b7));
        }
        if (!this.source.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c7 = 0;
        for (int i8 = 0; i8 < 4; i8++) {
            byte bS = this.buffer.s(i8);
            char c8 = (char) (c7 << 4);
            if (bS >= 48 && bS <= 57) {
                i7 = bS - 48;
            } else if (bS >= 97 && bS <= 102) {
                i7 = bS - 87;
            } else {
                if (bS < 65 || bS > 70) {
                    throw syntaxError("\\u" + this.buffer.O(4L));
                }
                i7 = bS - 55;
            }
            c7 = (char) (c8 + i7);
        }
        this.buffer.skip(4L);
        return c7;
    }

    private void skipQuotedValue(i iVar) throws IOException {
        while (true) {
            long jE = this.source.e(iVar);
            if (jE == -1) {
                throw syntaxError("Unterminated string");
            }
            if (this.buffer.s(jE) != 92) {
                this.buffer.skip(jE + 1);
                return;
            } else {
                this.buffer.skip(jE + 1);
                readEscapeCharacter();
            }
        }
    }

    private boolean skipToEndOfBlockComment() throws IOException {
        h hVar = this.source;
        i iVar = CLOSING_BLOCK_COMMENT;
        long jB = hVar.b(iVar);
        boolean z6 = jB != -1;
        f fVar = this.buffer;
        fVar.skip(z6 ? jB + ((long) iVar.Q()) : fVar.g0());
        return z6;
    }

    private void skipToEndOfLine() throws IOException {
        long jE = this.source.e(LINEFEED_OR_CARRIAGE_RETURN);
        f fVar = this.buffer;
        fVar.skip(jE != -1 ? jE + 1 : fVar.g0());
    }

    private void skipUnquotedValue() throws IOException {
        long jE = this.source.e(UNQUOTED_STRING_TERMINALS);
        f fVar = this.buffer;
        if (jE == -1) {
            jE = fVar.g0();
        }
        fVar.skip(jE);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void beginArray() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 3) {
            pushScope(1);
            this.pathIndices[this.stackSize - 1] = 0;
            this.peeked = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + peek() + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void beginObject() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 1) {
            pushScope(3);
            this.peeked = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + peek() + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.peeked = 0;
        this.scopes[0] = 8;
        this.stackSize = 1;
        this.buffer.k();
        this.source.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void endArray() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + peek() + " at path " + getPath());
        }
        int i7 = this.stackSize;
        this.stackSize = i7 - 1;
        int[] iArr = this.pathIndices;
        int i8 = i7 - 2;
        iArr[i8] = iArr[i8] + 1;
        this.peeked = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void endObject() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + peek() + " at path " + getPath());
        }
        int i7 = this.stackSize;
        int i8 = i7 - 1;
        this.stackSize = i8;
        this.pathNames[i8] = null;
        int[] iArr = this.pathIndices;
        int i9 = i7 - 2;
        iArr[i9] = iArr[i9] + 1;
        this.peeked = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean hasNext() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        return (iDoPeek == 2 || iDoPeek == 4 || iDoPeek == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean nextBoolean() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 5) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i7 = this.stackSize - 1;
            iArr[i7] = iArr[i7] + 1;
            return true;
        }
        if (iDoPeek == 6) {
            this.peeked = 0;
            int[] iArr2 = this.pathIndices;
            int i8 = this.stackSize - 1;
            iArr2[i8] = iArr2[i8] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + peek() + " at path " + getPath());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public double nextDouble() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i7 = this.stackSize - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 17) {
            this.peekedString = this.buffer.O(this.peekedNumberLength);
        } else if (iDoPeek == 9) {
            this.peekedString = nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 8) {
            this.peekedString = nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 10) {
            this.peekedString = nextUnquotedValue();
        } else if (iDoPeek != 11) {
            throw new JsonDataException("Expected a double but was " + peek() + " at path " + getPath());
        }
        this.peeked = 11;
        try {
            double d7 = Double.parseDouble(this.peekedString);
            if (this.lenient || !(Double.isNaN(d7) || Double.isInfinite(d7))) {
                this.peekedString = null;
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i8 = this.stackSize - 1;
                iArr2[i8] = iArr2[i8] + 1;
                return d7;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d7 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.peekedString + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int nextInt() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            long j7 = this.peekedLong;
            int i7 = (int) j7;
            if (j7 == i7) {
                this.peeked = 0;
                int[] iArr = this.pathIndices;
                int i8 = this.stackSize - 1;
                iArr[i8] = iArr[i8] + 1;
                return i7;
            }
            throw new JsonDataException("Expected an int but was " + this.peekedLong + " at path " + getPath());
        }
        if (iDoPeek == 17) {
            this.peekedString = this.buffer.O(this.peekedNumberLength);
        } else if (iDoPeek == 9 || iDoPeek == 8) {
            String strNextQuotedValue = iDoPeek == 9 ? nextQuotedValue(DOUBLE_QUOTE_OR_SLASH) : nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
            this.peekedString = strNextQuotedValue;
            try {
                int i9 = Integer.parseInt(strNextQuotedValue);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i10 = this.stackSize - 1;
                iArr2[i10] = iArr2[i10] + 1;
                return i9;
            } catch (NumberFormatException unused) {
            }
        } else if (iDoPeek != 11) {
            throw new JsonDataException("Expected an int but was " + peek() + " at path " + getPath());
        }
        this.peeked = 11;
        try {
            double d7 = Double.parseDouble(this.peekedString);
            int i11 = (int) d7;
            if (i11 == d7) {
                this.peekedString = null;
                this.peeked = 0;
                int[] iArr3 = this.pathIndices;
                int i12 = this.stackSize - 1;
                iArr3[i12] = iArr3[i12] + 1;
                return i11;
            }
            throw new JsonDataException("Expected an int but was " + this.peekedString + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.peekedString + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String nextName() throws IOException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            strNextQuotedValue = nextUnquotedValue();
        } else if (iDoPeek == 13) {
            strNextQuotedValue = nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 12) {
            strNextQuotedValue = nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
        } else {
            if (iDoPeek != 15) {
                throw new JsonDataException("Expected a name but was " + peek() + " at path " + getPath());
            }
            strNextQuotedValue = this.peekedString;
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = strNextQuotedValue;
        return strNextQuotedValue;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String nextString() throws IOException {
        String strO;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 10) {
            strO = nextUnquotedValue();
        } else if (iDoPeek == 9) {
            strO = nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 8) {
            strO = nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 11) {
            strO = this.peekedString;
            this.peekedString = null;
        } else if (iDoPeek == 16) {
            strO = Long.toString(this.peekedLong);
        } else {
            if (iDoPeek != 17) {
                throw new JsonDataException("Expected a string but was " + peek() + " at path " + getPath());
            }
            strO = this.buffer.O(this.peekedNumberLength);
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i7 = this.stackSize - 1;
        iArr[i7] = iArr[i7] + 1;
        return strO;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public JsonReader.Token peek() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int selectName(JsonReader.Options options) throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek < 12 || iDoPeek > 15) {
            return -1;
        }
        if (iDoPeek == 15) {
            return findName(this.peekedString, options);
        }
        int iD0 = this.source.d0(options.doubleQuoteSuffix);
        if (iD0 != -1) {
            this.peeked = 0;
            this.pathNames[this.stackSize - 1] = options.strings[iD0];
            return iD0;
        }
        String str = this.pathNames[this.stackSize - 1];
        String strNextName = nextName();
        int iFindName = findName(strNextName, options);
        if (iFindName == -1) {
            this.peeked = 15;
            this.peekedString = strNextName;
            this.pathNames[this.stackSize - 1] = str;
        }
        return iFindName;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void skipName() throws IOException {
        if (this.failOnUnknown) {
            throw new JsonDataException("Cannot skip unexpected " + peek() + " at " + getPath());
        }
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            skipUnquotedValue();
        } else if (iDoPeek == 13) {
            skipQuotedValue(DOUBLE_QUOTE_OR_SLASH);
        } else if (iDoPeek == 12) {
            skipQuotedValue(SINGLE_QUOTE_OR_SLASH);
        } else if (iDoPeek != 15) {
            throw new JsonDataException("Expected a name but was " + peek() + " at path " + getPath());
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = BuildConfig.TRAVIS;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void skipValue() throws IOException {
        if (this.failOnUnknown) {
            throw new JsonDataException("Cannot skip unexpected " + peek() + " at " + getPath());
        }
        int i7 = 0;
        do {
            int iDoPeek = this.peeked;
            if (iDoPeek == 0) {
                iDoPeek = doPeek();
            }
            if (iDoPeek == 3) {
                pushScope(1);
            } else {
                if (iDoPeek == 1) {
                    pushScope(3);
                } else if (iDoPeek == 4) {
                    i7--;
                    if (i7 < 0) {
                        throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    this.stackSize--;
                } else if (iDoPeek == 2) {
                    i7--;
                    if (i7 < 0) {
                        throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    this.stackSize--;
                } else if (iDoPeek == 14 || iDoPeek == 10) {
                    skipUnquotedValue();
                } else if (iDoPeek == 9 || iDoPeek == 13) {
                    skipQuotedValue(DOUBLE_QUOTE_OR_SLASH);
                } else if (iDoPeek == 8 || iDoPeek == 12) {
                    skipQuotedValue(SINGLE_QUOTE_OR_SLASH);
                } else if (iDoPeek == 17) {
                    this.buffer.skip(this.peekedNumberLength);
                } else if (iDoPeek == 18) {
                    throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                }
                this.peeked = 0;
            }
            i7++;
            this.peeked = 0;
        } while (i7 != 0);
        int[] iArr = this.pathIndices;
        int i8 = this.stackSize;
        int i9 = i8 - 1;
        iArr[i9] = iArr[i9] + 1;
        this.pathNames[i8 - 1] = BuildConfig.TRAVIS;
    }

    public String toString() {
        return "JsonReader(" + this.source + ")";
    }
}
