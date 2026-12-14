package com.ta.utdid2.b.a;

import com.caverock.androidsvg.SVGParser;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes7.dex */
class a implements XmlSerializer {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private OutputStream f1331a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Writer f1332a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private CharsetEncoder f1334a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f45783e;
    private int mPos;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f1330a = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&quot;", null, null, null, "&amp;", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&lt;", null, "&gt;", null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f45782a = "xmlpull.org/v1/doc/features.html#indent-output";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final char[] f1335a = new char[8192];

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ByteBuffer f1333a = ByteBuffer.allocate(8192);

    a() {
    }

    private void a(String str, int i7, int i8) throws IOException {
        if (i8 > 8192) {
            int i9 = i8 + i7;
            while (i7 < i9) {
                int i10 = i7 + 8192;
                a(str, i7, i10 < i9 ? 8192 : i9 - i7);
                i7 = i10;
            }
            return;
        }
        int i11 = this.mPos;
        if (i11 + i8 > 8192) {
            flush();
            i11 = this.mPos;
        }
        str.getChars(i7, i7 + i8, this.f1335a, i11);
        this.mPos = i11 + i8;
    }

    private void append(char c7) throws IOException {
        int i7 = this.mPos;
        if (i7 >= 8191) {
            flush();
            i7 = this.mPos;
        }
        this.f1335a[i7] = c7;
        this.mPos = i7 + 1;
    }

    static String d() {
        return "http://" + f45782a;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer attribute(String str, String str2, String str3) throws IllegalStateException, IOException, IllegalArgumentException {
        append(' ');
        if (str != null) {
            append(str);
            append(':');
        }
        append(str2);
        append("=\"");
        a(str3);
        append('\"');
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void cdsect(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void comment(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void docdecl(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void endDocument() throws IllegalStateException, IOException, IllegalArgumentException {
        flush();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer endTag(String str, String str2) throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.f45783e) {
            append(" />\n");
        } else {
            append("</");
            if (str != null) {
                append(str);
                append(':');
            }
            append(str2);
            append(">\n");
        }
        this.f45783e = false;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void entityRef(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void flush() throws IOException {
        int i7 = this.mPos;
        if (i7 > 0) {
            if (this.f1331a != null) {
                CharBuffer charBufferWrap = CharBuffer.wrap(this.f1335a, 0, i7);
                CoderResult coderResultEncode = this.f1334a.encode(charBufferWrap, this.f1333a, true);
                while (!coderResultEncode.isError()) {
                    if (coderResultEncode.isOverflow()) {
                        a();
                        coderResultEncode = this.f1334a.encode(charBufferWrap, this.f1333a, true);
                    } else {
                        a();
                        this.f1331a.flush();
                    }
                }
                throw new IOException(coderResultEncode.toString());
            }
            this.f1332a.write(this.f1335a, 0, i7);
            this.f1332a.flush();
            this.mPos = 0;
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public int getDepth() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public boolean getFeature(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getName() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getNamespace() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getPrefix(String str, boolean z6) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public Object getProperty(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void ignorableWhitespace(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void processingInstruction(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setFeature(String str, boolean z6) throws IllegalStateException, IllegalArgumentException {
        if (!str.equals(d())) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(OutputStream outputStream, String str) throws IllegalStateException, IOException, IllegalArgumentException {
        if (outputStream == null) {
            throw new IllegalArgumentException();
        }
        try {
            this.f1334a = Charset.forName(str).newEncoder();
            this.f1331a = outputStream;
        } catch (IllegalCharsetNameException e7) {
            throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e7));
        } catch (UnsupportedCharsetException e8) {
            throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e8));
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setPrefix(String str, String str2) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setProperty(String str, Object obj) throws IllegalStateException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void startDocument(String str, Boolean bool) throws IllegalStateException, IOException, IllegalArgumentException {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version='1.0' encoding='utf-8' standalone='");
        sb.append(bool.booleanValue() ? "yes" : SVGParser.XML_STYLESHEET_ATTR_ALTERNATE_NO);
        sb.append("' ?>\n");
        append(sb.toString());
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer startTag(String str, String str2) throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.f45783e) {
            append(">\n");
        }
        append('<');
        if (str != null) {
            append(str);
            append(':');
        }
        append(str2);
        this.f45783e = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(char[] cArr, int i7, int i8) throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.f45783e) {
            append(">");
            this.f45783e = false;
        }
        a(cArr, i7, i8);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.f45783e) {
            append(">");
            this.f45783e = false;
        }
        a(str);
        return this;
    }

    private void append(char[] cArr, int i7, int i8) throws IOException {
        if (i8 > 8192) {
            int i9 = i8 + i7;
            while (i7 < i9) {
                int i10 = i7 + 8192;
                append(cArr, i7, i10 < i9 ? 8192 : i9 - i7);
                i7 = i10;
            }
            return;
        }
        int i11 = this.mPos;
        if (i11 + i8 > 8192) {
            flush();
            i11 = this.mPos;
        }
        System.arraycopy(cArr, i7, this.f1335a, i11, i8);
        this.mPos = i11 + i8;
    }

    private void a(String str) throws IOException {
        String str2;
        int length = str.length();
        String[] strArr = f1330a;
        char length2 = (char) strArr.length;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            char cCharAt = str.charAt(i7);
            if (cCharAt < length2 && (str2 = strArr[cCharAt]) != null) {
                if (i8 < i7) {
                    a(str, i8, i7 - i8);
                }
                i8 = i7 + 1;
                append(str2);
            }
            i7++;
        }
        if (i8 < i7) {
            a(str, i8, i7 - i8);
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(Writer writer) throws IllegalStateException, IOException, IllegalArgumentException {
        this.f1332a = writer;
    }

    private void append(String str) throws IOException {
        a(str, 0, str.length());
    }

    private void a(char[] cArr, int i7, int i8) throws IOException {
        String str;
        String[] strArr = f1330a;
        char length = (char) strArr.length;
        int i9 = i8 + i7;
        int i10 = i7;
        while (i7 < i9) {
            char c7 = cArr[i7];
            if (c7 < length && (str = strArr[c7]) != null) {
                if (i10 < i7) {
                    append(cArr, i10, i7 - i10);
                }
                i10 = i7 + 1;
                append(str);
            }
            i7++;
        }
        if (i10 < i7) {
            append(cArr, i10, i7 - i10);
        }
    }

    private void a() throws IOException {
        int iPosition = this.f1333a.position();
        if (iPosition > 0) {
            this.f1333a.flip();
            this.f1331a.write(this.f1333a.array(), 0, iPosition);
            this.f1333a.clear();
        }
    }
}
