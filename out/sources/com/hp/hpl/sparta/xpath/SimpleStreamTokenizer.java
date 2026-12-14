package com.hp.hpl.sparta.xpath;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleStreamTokenizer {
    private static final int QUOTE = -6;
    public static final int TT_EOF = -1;
    public static final int TT_NUMBER = -2;
    public static final int TT_WORD = -3;
    private static final int WHITESPACE = -5;
    private int nextType_;
    private final Reader reader_;
    public int ttype = Integer.MIN_VALUE;
    public int nval = Integer.MIN_VALUE;
    public String sval = "";
    private final StringBuffer buf_ = new StringBuffer();
    private final int[] charType_ = new int[256];
    private boolean pushedBack_ = false;
    private char inQuote_ = 0;

    public SimpleStreamTokenizer(Reader reader) throws IOException {
        char c7 = 0;
        this.reader_ = reader;
        while (true) {
            int[] iArr = this.charType_;
            if (c7 >= iArr.length) {
                nextToken();
                return;
            }
            if (('A' <= c7 && c7 <= 'Z') || (('a' <= c7 && c7 <= 'z') || c7 == '-')) {
                iArr[c7] = -3;
            } else if ('0' <= c7 && c7 <= '9') {
                iArr[c7] = -2;
            } else if (c7 < 0 || c7 > ' ') {
                iArr[c7] = c7;
            } else {
                iArr[c7] = -5;
            }
            c7 = (char) (c7 + 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    public int nextToken() throws IOException {
        int i7;
        int i8;
        char c7;
        boolean z6;
        boolean z7;
        String string;
        int i9;
        int i10;
        if (this.pushedBack_) {
            this.pushedBack_ = false;
            return this.ttype;
        }
        this.ttype = this.nextType_;
        do {
            boolean z8 = false;
            do {
                i7 = this.reader_.read();
                if (i7 != -1) {
                    i8 = this.charType_[i7];
                } else {
                    if (this.inQuote_ != 0) {
                        throw new IOException("Unterminated quote");
                    }
                    i8 = -1;
                }
                c7 = this.inQuote_;
                z6 = c7 == 0 && i8 == -5;
                z8 = z8 || z6;
            } while (z6);
            if (i8 == 39 || i8 == 34) {
                if (c7 == 0) {
                    this.inQuote_ = (char) i8;
                } else if (c7 == i8) {
                    this.inQuote_ = (char) 0;
                }
            }
            char c8 = this.inQuote_;
            if (c8 != 0) {
                i8 = c8;
            }
            z7 = z8 || !(((i10 = this.ttype) < -1 || i10 == 39 || i10 == 34) && i10 == i8);
            if (z7) {
                int i11 = this.ttype;
                if (i11 != -3) {
                    if (i11 == -2) {
                        this.nval = Integer.parseInt(this.buf_.toString());
                        this.buf_.setLength(0);
                    } else if (i11 == 34 || i11 == 39) {
                        string = this.buf_.toString().substring(1, this.buf_.length() - 1);
                    }
                    if (i8 != -5) {
                        if (i8 == -6) {
                            i9 = i7;
                        } else {
                            i9 = i8;
                        }
                        this.nextType_ = i9;
                    }
                } else {
                    string = this.buf_.toString();
                }
                this.sval = string;
                this.buf_.setLength(0);
                if (i8 != -5) {
                    if (i8 == -6) {
                        i9 = i7;
                    } else {
                        i9 = i8;
                    }
                    this.nextType_ = i9;
                }
            }
            if (i8 == -3 || i8 == -2 || i8 == 34 || i8 == 39) {
                this.buf_.append((char) i7);
            }
        } while (!z7);
        return this.ttype;
    }

    public void ordinaryChar(char c7) {
        this.charType_[c7] = c7;
    }

    public void pushBack() {
        this.pushedBack_ = true;
    }

    public String toString() {
        int i7 = this.ttype;
        if (i7 != -3) {
            if (i7 == -2) {
                return Integer.toString(this.nval);
            }
            if (i7 == -1) {
                return "(EOF)";
            }
            if (i7 != 34) {
                if (i7 != 39) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("'");
                    stringBuffer.append((char) this.ttype);
                    stringBuffer.append("'");
                    return stringBuffer.toString();
                }
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("'");
                stringBuffer2.append(this.sval);
                stringBuffer2.append("'");
                return stringBuffer2.toString();
            }
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("\"");
        stringBuffer3.append(this.sval);
        stringBuffer3.append("\"");
        return stringBuffer3.toString();
    }

    public void wordChars(char c7, char c8) {
        while (c7 <= c8) {
            this.charType_[c7] = -3;
            c7 = (char) (c7 + 1);
        }
    }
}
