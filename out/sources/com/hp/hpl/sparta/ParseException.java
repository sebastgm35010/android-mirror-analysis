package com.hp.hpl.sparta;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes5.dex */
public class ParseException extends Exception {
    private Throwable cause_;
    private int lineNumber_;

    public ParseException(ParseCharStream parseCharStream, char c7, char c8) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("got '");
        stringBuffer.append(c7);
        stringBuffer.append("' instead of expected '");
        stringBuffer.append(c8);
        stringBuffer.append("'");
        this(parseCharStream, stringBuffer.toString());
    }

    static String charRepr(int i7) {
        if (i7 == -1) {
            return "EOF";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("");
        stringBuffer.append((char) i7);
        return stringBuffer.toString();
    }

    private static String toMessage(String str, int i7, int i8, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append("(");
        stringBuffer.append(i7);
        stringBuffer.append("): \n");
        stringBuffer.append(str2);
        stringBuffer.append("\nLast character read was '");
        stringBuffer.append(charRepr(i8));
        stringBuffer.append("'\n");
        stringBuffer.append(str3);
        return stringBuffer.toString();
    }

    private static String toString(char[] cArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cArr[0]);
        for (int i7 = 1; i7 < cArr.length; i7++) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("or ");
            stringBuffer2.append(cArr[i7]);
            stringBuffer.append(stringBuffer2.toString());
        }
        return stringBuffer.toString();
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause_;
    }

    public int getLineNumber() {
        return this.lineNumber_;
    }

    public ParseException(ParseCharStream parseCharStream, char c7, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("got '");
        stringBuffer.append(c7);
        stringBuffer.append("' instead of ");
        stringBuffer.append(str);
        stringBuffer.append(" as expected");
        this(parseCharStream, stringBuffer.toString());
    }

    public ParseException(ParseCharStream parseCharStream, char c7, char[] cArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("got '");
        stringBuffer.append(c7);
        stringBuffer.append("' instead of ");
        stringBuffer.append(toString(cArr));
        this(parseCharStream, stringBuffer.toString());
    }

    public ParseException(ParseCharStream parseCharStream, String str) {
        this(parseCharStream.getLog(), parseCharStream.getSystemId(), parseCharStream.getLineNumber(), parseCharStream.getLastCharRead(), parseCharStream.getHistory(), str);
    }

    public ParseException(ParseCharStream parseCharStream, String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("got \"");
        stringBuffer.append(str);
        stringBuffer.append("\" instead of \"");
        stringBuffer.append(str2);
        stringBuffer.append("\" as expected");
        this(parseCharStream, stringBuffer.toString());
    }

    public ParseException(ParseCharStream parseCharStream, String str, char[] cArr) {
        this(parseCharStream, str, new String(cArr));
    }

    public ParseException(ParseLog parseLog, String str, int i7, int i8, String str2, String str3) {
        this(str, i7, i8, str2, str3);
        parseLog.error(str3, str, i7);
    }

    public ParseException(String str) {
        super(str);
        this.lineNumber_ = -1;
        this.cause_ = null;
    }

    public ParseException(String str, int i7, int i8, String str2, String str3) {
        super(toMessage(str, i7, i8, str2, str3));
        this.cause_ = null;
        this.lineNumber_ = i7;
    }

    public ParseException(String str, Throwable th) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(th);
        super(stringBuffer.toString());
        this.lineNumber_ = -1;
        this.cause_ = th;
    }
}
