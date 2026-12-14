package com.hp.hpl.sparta;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.io.IOException;
import java.io.Reader;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
class ParseCharStream implements ParseSource {
    private static final char[] BEGIN_CDATA;
    private static final char[] BEGIN_ETAG;
    private static final char[] CHARREF_BEGIN;
    private static final char[] COMMENT_BEGIN;
    private static final char[] COMMENT_END;
    private static final boolean DEBUG = true;
    private static final char[] DOCTYPE_BEGIN;
    private static final char[] ENCODING;
    private static final char[] END_CDATA;
    private static final char[] END_EMPTYTAG;
    private static final char[] ENTITY_BEGIN;
    public static final int HISTORY_LENGTH = 100;
    private static final boolean H_DEBUG = false;
    private static final char[] MARKUPDECL_BEGIN;
    private static final int MAX_COMMON_CHAR = 128;
    private static final char[] NDATA;
    private static final char[] PI_BEGIN;
    private static final char[] PUBLIC;
    private static final char[] QU_END;
    private static final char[] SYSTEM;
    private static final int TMP_BUF_SIZE = 255;
    private static final char[] VERSION;
    private static final char[] VERSIONNUM_PUNC_CHARS;
    private static final char[] XML_BEGIN;
    private final int CBUF_SIZE;
    private final char[] cbuf_;
    private int ch_;
    private int curPos_;
    private String docTypeName_;
    private final String encoding_;
    private int endPos_;
    private final Hashtable entities_;
    private boolean eos_;
    private final ParseHandler handler_;
    private final CharCircBuffer history_;
    private boolean isExternalDtd_;
    private int lineNumber_;
    private final ParseLog log_;
    private final Hashtable pes_;
    private final Reader reader_;
    private String systemId_;
    private final char[] tmpBuf_;
    private static final char[] NAME_PUNCT_CHARS = {'.', '-', '_', ':'};
    private static final boolean[] IS_NAME_CHAR = new boolean[128];

    static {
        for (char c7 = 0; c7 < 128; c7 = (char) (c7 + 1)) {
            IS_NAME_CHAR[c7] = isNameChar(c7);
        }
        COMMENT_BEGIN = "<!--".toCharArray();
        COMMENT_END = "-->".toCharArray();
        PI_BEGIN = "<?".toCharArray();
        QU_END = "?>".toCharArray();
        DOCTYPE_BEGIN = "<!DOCTYPE".toCharArray();
        XML_BEGIN = "<?xml".toCharArray();
        ENCODING = "encoding".toCharArray();
        VERSION = WiseOpenHianalyticsData.UNION_VERSION.toCharArray();
        VERSIONNUM_PUNC_CHARS = new char[]{'_', '.', ':', '-'};
        MARKUPDECL_BEGIN = "<!".toCharArray();
        CHARREF_BEGIN = "&#".toCharArray();
        ENTITY_BEGIN = "<!ENTITY".toCharArray();
        NDATA = "NDATA".toCharArray();
        SYSTEM = "SYSTEM".toCharArray();
        PUBLIC = "PUBLIC".toCharArray();
        BEGIN_CDATA = "<![CDATA[".toCharArray();
        END_CDATA = "]]>".toCharArray();
        END_EMPTYTAG = "/>".toCharArray();
        BEGIN_ETAG = "</".toCharArray();
    }

    public ParseCharStream(String str, Reader reader, ParseLog parseLog, String str2, ParseHandler parseHandler) throws ParseException, IOException {
        this(str, reader, null, parseLog, str2, parseHandler);
    }

    private int fillBuf() throws IOException {
        if (this.eos_) {
            return -1;
        }
        int i7 = this.endPos_;
        char[] cArr = this.cbuf_;
        if (i7 == cArr.length) {
            this.endPos_ = 0;
            this.curPos_ = 0;
        }
        Reader reader = this.reader_;
        int i8 = this.endPos_;
        int i9 = reader.read(cArr, i8, cArr.length - i8);
        if (i9 <= 0) {
            this.eos_ = true;
            return -1;
        }
        this.endPos_ += i9;
        return i9;
    }

    private boolean isCdSect() throws ParseException, IOException {
        return isSymbol(BEGIN_CDATA);
    }

    private final boolean isChar(char c7) throws ParseException, IOException {
        if (this.curPos_ < this.endPos_ || fillBuf() != -1) {
            return this.cbuf_[this.curPos_] == c7;
        }
        throw new ParseException(this, "unexpected end of expression.");
    }

    private final boolean isComment() throws ParseException, IOException {
        return isSymbol(COMMENT_BEGIN);
    }

    private boolean isDeclSep() throws ParseException, IOException {
        return isPeReference() || isS();
    }

    private boolean isDocTypeDecl() throws ParseException, IOException {
        return isSymbol(DOCTYPE_BEGIN);
    }

    private boolean isETag() throws ParseException, IOException {
        return isSymbol(BEGIN_ETAG);
    }

    private boolean isEncodingDecl() throws ParseException, IOException {
        return isSymbol(ENCODING);
    }

    private boolean isEntityDecl() throws ParseException, IOException {
        return isSymbol(ENTITY_BEGIN);
    }

    private final boolean isEntityValue() throws ParseException, IOException {
        return isChar('\'', '\"');
    }

    private static boolean isExtender(char c7) {
        if (c7 == 183 || c7 == 903 || c7 == 1600 || c7 == 3654 || c7 == 3782 || c7 == 12293 || c7 == 720 || c7 == 721 || c7 == 12445 || c7 == 12446) {
            return true;
        }
        switch (c7) {
            case 12337:
            case 12338:
            case 12339:
            case 12340:
            case 12341:
                return true;
            default:
                switch (c7) {
                    case 12540:
                    case 12541:
                    case 12542:
                        return true;
                    default:
                        return false;
                }
        }
    }

    private boolean isExternalId() throws ParseException, IOException {
        return isSymbol(SYSTEM) || isSymbol(PUBLIC);
    }

    private static final boolean isIn(char c7, char[] cArr) {
        for (char c8 : cArr) {
            if (c7 == c8) {
                return true;
            }
        }
        return false;
    }

    private static boolean isLetter(char c7) {
        return "abcdefghijklmnopqrstuvwxyz".indexOf(Character.toLowerCase(c7)) != -1;
    }

    private boolean isMisc() throws ParseException, IOException {
        return isComment() || isPi() || isS();
    }

    private boolean isNameChar() throws ParseException, IOException {
        char cPeekChar = peekChar();
        return cPeekChar < 128 ? IS_NAME_CHAR[cPeekChar] : isNameChar(cPeekChar);
    }

    private boolean isPeReference() throws ParseException, IOException {
        return isChar('%');
    }

    private final boolean isPi() throws ParseException, IOException {
        return isSymbol(PI_BEGIN);
    }

    private final boolean isReference() throws ParseException, IOException {
        return isChar('&');
    }

    private final boolean isS() throws ParseException, IOException {
        return isChar(' ', '\t', '\r', '\n');
    }

    private final boolean isSymbol(char[] cArr) throws ParseException, IOException {
        int length = cArr.length;
        if (this.endPos_ - this.curPos_ < length && fillBuf(length) <= 0) {
            this.ch_ = -1;
            return false;
        }
        char[] cArr2 = this.cbuf_;
        int i7 = this.endPos_;
        this.ch_ = cArr2[i7 - 1];
        if (i7 - this.curPos_ < length) {
            return false;
        }
        for (int i8 = 0; i8 < length; i8++) {
            if (this.cbuf_[this.curPos_ + i8] != cArr[i8]) {
                return false;
            }
        }
        return true;
    }

    private boolean isVersionNumChar() throws ParseException, IOException {
        char cPeekChar = peekChar();
        return Character.isDigit(cPeekChar) || ('a' <= cPeekChar && cPeekChar <= 'z') || (('Z' <= cPeekChar && cPeekChar <= 'Z') || isIn(cPeekChar, VERSIONNUM_PUNC_CHARS));
    }

    private boolean isXmlDecl() throws ParseException, IOException {
        return isSymbol(XML_BEGIN);
    }

    private final char peekChar() throws ParseException, IOException {
        if (this.curPos_ < this.endPos_ || fillBuf() != -1) {
            return this.cbuf_[this.curPos_];
        }
        throw new ParseException(this, "unexpected end of expression.");
    }

    private String readAttValue() throws ParseException, IOException {
        char c7 = readChar('\'', '\"');
        StringBuffer stringBuffer = new StringBuffer();
        while (!isChar(c7)) {
            if (isReference()) {
                stringBuffer.append(readReference());
            } else {
                stringBuffer.append(readChar());
            }
        }
        readChar(c7);
        return stringBuffer.toString();
    }

    private void readAttribute(Element element) throws ParseException, IOException {
        String name = readName();
        readEq();
        String attValue = readAttValue();
        if (element.getAttribute(name) != null) {
            ParseLog parseLog = this.log_;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Element ");
            stringBuffer.append(this);
            stringBuffer.append(" contains attribute ");
            stringBuffer.append(name);
            stringBuffer.append("more than once");
            parseLog.warning(stringBuffer.toString(), this.systemId_, getLineNumber());
        }
        element.setAttribute(name, attValue);
    }

    private void readCdSect() throws ParseException, IOException {
        char[] cArr;
        readSymbol(BEGIN_CDATA);
        StringBuffer stringBuffer = null;
        int i7 = 0;
        while (true) {
            cArr = END_CDATA;
            if (isSymbol(cArr)) {
                break;
            }
            if (i7 >= 255) {
                if (stringBuffer == null) {
                    stringBuffer = new StringBuffer(i7);
                    stringBuffer.append(this.tmpBuf_, 0, i7);
                } else {
                    stringBuffer.append(this.tmpBuf_, 0, i7);
                }
                i7 = 0;
            }
            this.tmpBuf_[i7] = readChar();
            i7++;
        }
        readSymbol(cArr);
        if (stringBuffer == null) {
            this.handler_.characters(this.tmpBuf_, 0, i7);
            return;
        }
        stringBuffer.append(this.tmpBuf_, 0, i7);
        char[] charArray = stringBuffer.toString().toCharArray();
        this.handler_.characters(charArray, 0, charArray.length);
    }

    private final char readChar() throws ParseException, IOException {
        if (this.curPos_ >= this.endPos_ && fillBuf() == -1) {
            throw new ParseException(this, "unexpected end of expression.");
        }
        char[] cArr = this.cbuf_;
        int i7 = this.curPos_;
        char c7 = cArr[i7];
        if (c7 == '\n') {
            this.lineNumber_++;
        }
        this.curPos_ = i7 + 1;
        return c7;
    }

    private char readCharRef() throws ParseException, IOException {
        int i7;
        readSymbol(CHARREF_BEGIN);
        if (isChar('x')) {
            readChar();
            i7 = 16;
        } else {
            i7 = 10;
        }
        int i8 = 0;
        while (!isChar(';')) {
            int i9 = i8 + 1;
            this.tmpBuf_[i8] = readChar();
            if (i9 >= 255) {
                this.log_.warning("Tmp buffer overflow on readCharRef", this.systemId_, getLineNumber());
                return ' ';
            }
            i8 = i9;
        }
        readChar(';');
        String str = new String(this.tmpBuf_, 0, i8);
        try {
            return (char) Integer.parseInt(str, i7);
        } catch (NumberFormatException unused) {
            ParseLog parseLog = this.log_;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("\"");
            stringBuffer.append(str);
            stringBuffer.append("\" is not a valid ");
            stringBuffer.append(i7 == 16 ? "hexadecimal" : "decimal");
            stringBuffer.append(" number");
            parseLog.warning(stringBuffer.toString(), this.systemId_, getLineNumber());
            return ' ';
        }
    }

    private final void readComment() throws ParseException, IOException {
        readSymbol(COMMENT_BEGIN);
        while (true) {
            char[] cArr = COMMENT_END;
            if (isSymbol(cArr)) {
                readSymbol(cArr);
                return;
            }
            readChar();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    private void readContent() throws ParseException, IOException {
        readPossibleCharData();
        boolean z6 = true;
        while (z6) {
            if (isETag()) {
                z6 = false;
            } else if (isReference()) {
                char[] reference = readReference();
                this.handler_.characters(reference, 0, reference.length);
            } else if (isCdSect()) {
                readCdSect();
            } else if (isPi()) {
                readPi();
            } else if (isComment()) {
                readComment();
            } else if (isChar('<')) {
                readElement();
            } else {
                z6 = false;
            }
            readPossibleCharData();
        }
    }

    private void readDeclSep() throws ParseException, IOException {
        if (isPeReference()) {
            readPeReference();
        } else {
            readS();
        }
    }

    private void readDocTypeDecl() throws ParseException, IOException {
        readSymbol(DOCTYPE_BEGIN);
        readS();
        this.docTypeName_ = readName();
        if (isS()) {
            readS();
            if (!isChar('>') && !isChar('[')) {
                this.isExternalDtd_ = true;
                readExternalId();
                if (isS()) {
                    readS();
                }
            }
        }
        if (isChar('[')) {
            readChar();
            while (!isChar(']')) {
                if (isDeclSep()) {
                    readDeclSep();
                } else {
                    readMarkupDecl();
                }
            }
            readChar(']');
            if (isS()) {
                readS();
            }
        }
        readChar('>');
    }

    private void readETag(Element element) throws ParseException, IOException {
        readSymbol(BEGIN_ETAG);
        String name = readName();
        if (!name.equals(element.getTagName())) {
            ParseLog parseLog = this.log_;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("end tag (");
            stringBuffer.append(name);
            stringBuffer.append(") does not match begin tag (");
            stringBuffer.append(element.getTagName());
            stringBuffer.append(")");
            parseLog.warning(stringBuffer.toString(), this.systemId_, getLineNumber());
        }
        if (isS()) {
            readS();
        }
        readChar('>');
    }

    private final Element readElement() throws ParseException, IOException {
        Element element = new Element();
        boolean emptyElementTagOrSTag = readEmptyElementTagOrSTag(element);
        this.handler_.startElement(element);
        if (emptyElementTagOrSTag) {
            readContent();
            readETag(element);
        }
        this.handler_.endElement(element);
        return element;
    }

    private boolean readEmptyElementTagOrSTag(Element element) throws ParseException, IOException {
        readChar('<');
        element.setTagName(readName());
        while (isS()) {
            readS();
            if (!isChar('/', '>')) {
                readAttribute(element);
            }
        }
        if (isS()) {
            readS();
        }
        boolean zIsChar = isChar('>');
        if (zIsChar) {
            readChar('>');
        } else {
            readSymbol(END_EMPTYTAG);
        }
        return zIsChar;
    }

    private String readEncodingDecl() throws ParseException, IOException {
        readSymbol(ENCODING);
        readEq();
        char c7 = readChar('\'', '\"');
        StringBuffer stringBuffer = new StringBuffer();
        while (!isChar(c7)) {
            stringBuffer.append(readChar());
        }
        readChar(c7);
        return stringBuffer.toString();
    }

    private void readEntityDecl() throws ParseException, IOException {
        String name;
        String externalId;
        Hashtable hashtable;
        readSymbol(ENTITY_BEGIN);
        readS();
        if (isChar('%')) {
            readChar('%');
            readS();
            name = readName();
            readS();
            externalId = isEntityValue() ? readEntityValue() : readExternalId();
            hashtable = this.pes_;
        } else {
            name = readName();
            readS();
            if (isEntityValue()) {
                externalId = readEntityValue();
            } else {
                if (!isExternalId()) {
                    throw new ParseException(this, "expecting double-quote, \"PUBLIC\" or \"SYSTEM\" while reading entity declaration");
                }
                externalId = readExternalId();
                if (isS()) {
                    readS();
                }
                char[] cArr = NDATA;
                if (isSymbol(cArr)) {
                    readSymbol(cArr);
                    readS();
                    readName();
                }
            }
            hashtable = this.entities_;
        }
        hashtable.put(name, externalId);
        if (isS()) {
            readS();
        }
        readChar('>');
    }

    private String readEntityRef() throws ParseException, IOException {
        ParseLog parseLog;
        StringBuffer stringBuffer;
        String str;
        readChar('&');
        String name = readName();
        String str2 = (String) this.entities_.get(name);
        if (str2 == null) {
            if (this.isExternalDtd_) {
                parseLog = this.log_;
                stringBuffer = new StringBuffer();
                stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                stringBuffer.append(name);
                str = "; not found -- possibly defined in external DTD)";
            } else {
                parseLog = this.log_;
                stringBuffer = new StringBuffer();
                stringBuffer.append("No declaration of &");
                stringBuffer.append(name);
                str = ";";
            }
            stringBuffer.append(str);
            parseLog.warning(stringBuffer.toString(), this.systemId_, getLineNumber());
            str2 = "";
        }
        readChar(';');
        return str2;
    }

    private final String readEntityValue() throws ParseException, IOException {
        char c7 = readChar('\'', '\"');
        StringBuffer stringBuffer = new StringBuffer();
        while (!isChar(c7)) {
            if (isPeReference()) {
                stringBuffer.append(readPeReference());
            } else if (isReference()) {
                stringBuffer.append(readReference());
            } else {
                stringBuffer.append(readChar());
            }
        }
        readChar(c7);
        return stringBuffer.toString();
    }

    private final void readEq() throws ParseException, IOException {
        if (isS()) {
            readS();
        }
        readChar('=');
        if (isS()) {
            readS();
        }
    }

    private String readExternalId() throws ParseException, IOException {
        char[] cArr = SYSTEM;
        if (isSymbol(cArr)) {
            readSymbol(cArr);
        } else {
            char[] cArr2 = PUBLIC;
            if (!isSymbol(cArr2)) {
                throw new ParseException(this, "expecting \"SYSTEM\" or \"PUBLIC\" while reading external ID");
            }
            readSymbol(cArr2);
            readS();
            readPubidLiteral();
        }
        readS();
        readSystemLiteral();
        return "(WARNING: external ID not read)";
    }

    private void readMarkupDecl() throws ParseException, IOException {
        if (isPi()) {
            readPi();
            return;
        }
        if (isComment()) {
            readComment();
            return;
        }
        if (isEntityDecl()) {
            readEntityDecl();
            return;
        }
        if (!isSymbol(MARKUPDECL_BEGIN)) {
            throw new ParseException(this, "expecting processing instruction, comment, or \"<!\"");
        }
        while (!isChar('>')) {
            if (isChar('\'', '\"')) {
                char c7 = readChar();
                while (!isChar(c7)) {
                    readChar();
                }
                readChar(c7);
            } else {
                readChar();
            }
        }
        readChar('>');
    }

    private void readMisc() throws ParseException, IOException {
        if (isComment()) {
            readComment();
        } else if (isPi()) {
            readPi();
        } else {
            if (!isS()) {
                throw new ParseException(this, "expecting comment or processing instruction or space");
            }
            readS();
        }
    }

    private final String readName() throws ParseException, IOException {
        this.tmpBuf_[0] = readNameStartChar();
        StringBuffer stringBuffer = null;
        int i7 = 1;
        while (isNameChar()) {
            if (i7 >= 255) {
                if (stringBuffer == null) {
                    stringBuffer = new StringBuffer(i7);
                    stringBuffer.append(this.tmpBuf_, 0, i7);
                } else {
                    stringBuffer.append(this.tmpBuf_, 0, i7);
                }
                i7 = 0;
            }
            this.tmpBuf_[i7] = readChar();
            i7++;
        }
        if (stringBuffer == null) {
            return Sparta.intern(new String(this.tmpBuf_, 0, i7));
        }
        stringBuffer.append(this.tmpBuf_, 0, i7);
        return stringBuffer.toString();
    }

    private char readNameStartChar() throws ParseException, IOException {
        char c7 = readChar();
        if (isLetter(c7) || c7 == '_' || c7 == ':') {
            return c7;
        }
        throw new ParseException(this, c7, "letter, underscore, colon");
    }

    private String readPeReference() throws ParseException, IOException {
        readChar('%');
        String name = readName();
        String str = (String) this.pes_.get(name);
        if (str == null) {
            ParseLog parseLog = this.log_;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("No declaration of %");
            stringBuffer.append(name);
            stringBuffer.append(";");
            parseLog.warning(stringBuffer.toString(), this.systemId_, getLineNumber());
            str = "";
        }
        readChar(';');
        return str;
    }

    private final void readPi() throws ParseException, IOException {
        readSymbol(PI_BEGIN);
        while (true) {
            char[] cArr = QU_END;
            if (isSymbol(cArr)) {
                readSymbol(cArr);
                return;
            }
            readChar();
        }
    }

    private void readPossibleCharData() throws ParseException, IOException {
        int i7;
        loop0: while (true) {
            i7 = 0;
            do {
                if (isChar('<') || isChar('&') || isSymbol(END_CDATA)) {
                    break loop0;
                }
                this.tmpBuf_[i7] = readChar();
                if (this.tmpBuf_[i7] == '\r' && peekChar() == '\n') {
                    this.tmpBuf_[i7] = readChar();
                }
                i7++;
            } while (i7 != 255);
            this.handler_.characters(this.tmpBuf_, 0, 255);
        }
        if (i7 > 0) {
            this.handler_.characters(this.tmpBuf_, 0, i7);
        }
    }

    private void readProlog() throws ParseException, IOException {
        if (isXmlDecl()) {
            readXmlDecl();
        }
        while (isMisc()) {
            readMisc();
        }
        if (isDocTypeDecl()) {
            readDocTypeDecl();
            while (isMisc()) {
                readMisc();
            }
        }
    }

    private final void readPubidLiteral() throws ParseException, IOException {
        readSystemLiteral();
    }

    private final char[] readReference() throws ParseException, IOException {
        return isSymbol(CHARREF_BEGIN) ? new char[]{readCharRef()} : readEntityRef().toCharArray();
    }

    private final void readS() throws ParseException, IOException {
        readChar(' ', '\t', '\r', '\n');
        while (isChar(' ', '\t', '\r', '\n')) {
            readChar();
        }
    }

    private final void readSymbol(char[] cArr) throws ParseException, IOException {
        int length = cArr.length;
        if (this.endPos_ - this.curPos_ < length && fillBuf(length) <= 0) {
            this.ch_ = -1;
            throw new ParseException(this, "end of XML file", cArr);
        }
        char[] cArr2 = this.cbuf_;
        int i7 = this.endPos_;
        this.ch_ = cArr2[i7 - 1];
        if (i7 - this.curPos_ < length) {
            throw new ParseException(this, "end of XML file", cArr);
        }
        for (int i8 = 0; i8 < length; i8++) {
            if (this.cbuf_[this.curPos_ + i8] != cArr[i8]) {
                throw new ParseException(this, new String(this.cbuf_, this.curPos_, length), cArr);
            }
        }
        this.curPos_ += length;
    }

    private final void readSystemLiteral() throws ParseException, IOException {
        char c7 = readChar();
        while (peekChar() != c7) {
            readChar();
        }
        readChar(c7);
    }

    private void readVersionInfo() throws ParseException, IOException {
        readS();
        readSymbol(VERSION);
        readEq();
        char c7 = readChar('\'', '\"');
        readVersionNum();
        readChar(c7);
    }

    private void readVersionNum() throws ParseException, IOException {
        do {
            readChar();
        } while (isVersionNumChar());
    }

    private void readXmlDecl() throws ParseException, IOException {
        readSymbol(XML_BEGIN);
        readVersionInfo();
        if (isS()) {
            readS();
        }
        if (isEncodingDecl()) {
            String encodingDecl = readEncodingDecl();
            if (this.encoding_ != null && !encodingDecl.toLowerCase().equals(this.encoding_)) {
                throw new EncodingMismatchException(this.systemId_, encodingDecl, this.encoding_);
            }
        }
        while (true) {
            char[] cArr = QU_END;
            if (isSymbol(cArr)) {
                readSymbol(cArr);
                return;
            }
            readChar();
        }
    }

    final String getHistory() {
        return "";
    }

    int getLastCharRead() {
        return this.ch_;
    }

    @Override // com.hp.hpl.sparta.ParseSource
    public int getLineNumber() {
        return this.lineNumber_;
    }

    ParseLog getLog() {
        return this.log_;
    }

    @Override // com.hp.hpl.sparta.ParseSource
    public String getSystemId() {
        return this.systemId_;
    }

    @Override // com.hp.hpl.sparta.ParseSource
    public String toString() {
        return this.systemId_;
    }

    public ParseCharStream(String str, Reader reader, char[] cArr, ParseLog parseLog, String str2, ParseHandler parseHandler) throws ParseException, IOException {
        this.docTypeName_ = null;
        Hashtable hashtable = new Hashtable();
        this.entities_ = hashtable;
        this.pes_ = new Hashtable();
        this.ch_ = -2;
        this.isExternalDtd_ = false;
        this.CBUF_SIZE = 1024;
        this.curPos_ = 0;
        this.endPos_ = 0;
        this.eos_ = false;
        this.tmpBuf_ = new char[255];
        this.lineNumber_ = 1;
        this.history_ = null;
        parseLog = parseLog == null ? ParseSource.DEFAULT_LOG : parseLog;
        this.log_ = parseLog;
        this.encoding_ = str2 == null ? null : str2.toLowerCase();
        hashtable.put("lt", "<");
        hashtable.put("gt", ">");
        hashtable.put("amp", ContainerUtils.FIELD_DELIMITER);
        hashtable.put("apos", "'");
        hashtable.put("quot", "\"");
        if (cArr != null) {
            this.cbuf_ = cArr;
            this.curPos_ = 0;
            this.endPos_ = cArr.length;
            this.eos_ = true;
            this.reader_ = null;
        } else {
            this.reader_ = reader;
            this.cbuf_ = new char[1024];
            fillBuf();
        }
        this.systemId_ = str;
        this.handler_ = parseHandler;
        parseHandler.setParseSource(this);
        readProlog();
        parseHandler.startDocument();
        Element element = readElement();
        String str3 = this.docTypeName_;
        if (str3 != null && !str3.equals(element.getTagName())) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("DOCTYPE name \"");
            stringBuffer.append(this.docTypeName_);
            stringBuffer.append("\" not same as tag name, \"");
            stringBuffer.append(element.getTagName());
            stringBuffer.append("\" of root element");
            parseLog.warning(stringBuffer.toString(), this.systemId_, getLineNumber());
        }
        while (isMisc()) {
            readMisc();
        }
        Reader reader2 = this.reader_;
        if (reader2 != null) {
            reader2.close();
        }
        this.handler_.endDocument();
    }

    private int fillBuf(int i7) throws IOException {
        int i8;
        int i9;
        if (this.eos_) {
            return -1;
        }
        int i10 = 0;
        if (this.cbuf_.length - this.curPos_ < i7) {
            int i11 = 0;
            while (true) {
                i8 = this.curPos_;
                int i12 = i8 + i11;
                i9 = this.endPos_;
                if (i12 >= i9) {
                    break;
                }
                char[] cArr = this.cbuf_;
                cArr[i11] = cArr[i8 + i11];
                i11++;
            }
            int i13 = i9 - i8;
            this.endPos_ = i13;
            this.curPos_ = 0;
            i10 = i13;
        }
        int iFillBuf = fillBuf();
        if (iFillBuf != -1) {
            return i10 + iFillBuf;
        }
        if (i10 == 0) {
            return -1;
        }
        return i10;
    }

    private final boolean isChar(char c7, char c8) throws ParseException, IOException {
        if (this.curPos_ >= this.endPos_ && fillBuf() == -1) {
            return false;
        }
        char c9 = this.cbuf_[this.curPos_];
        return c9 == c7 || c9 == c8;
    }

    private static boolean isNameChar(char c7) {
        return Character.isDigit(c7) || isLetter(c7) || isIn(c7, NAME_PUNCT_CHARS) || isExtender(c7);
    }

    private final char readChar(char c7, char c8) throws ParseException, IOException {
        char c9 = readChar();
        if (c9 == c7 || c9 == c8) {
            return c9;
        }
        throw new ParseException(this, c9, new char[]{c7, c8});
    }

    public ParseCharStream(String str, char[] cArr, ParseLog parseLog, String str2, ParseHandler parseHandler) throws ParseException, IOException {
        this(str, null, cArr, parseLog, str2, parseHandler);
    }

    private final boolean isChar(char c7, char c8, char c9, char c10) throws ParseException, IOException {
        if (this.curPos_ >= this.endPos_ && fillBuf() == -1) {
            return false;
        }
        char c11 = this.cbuf_[this.curPos_];
        return c11 == c7 || c11 == c8 || c11 == c9 || c11 == c10;
    }

    private final char readChar(char c7, char c8, char c9, char c10) throws ParseException, IOException {
        char c11 = readChar();
        if (c11 == c7 || c11 == c8 || c11 == c9 || c11 == c10) {
            return c11;
        }
        throw new ParseException(this, c11, new char[]{c7, c8, c9, c10});
    }

    private final void readChar(char c7) throws ParseException, IOException {
        char c8 = readChar();
        if (c8 != c7) {
            throw new ParseException(this, c8, c7);
        }
    }
}
