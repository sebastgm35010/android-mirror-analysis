package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class LineBuffer {
    private StringBuilder line = new StringBuilder();
    private boolean sawReturn;

    LineBuffer() {
    }

    @CanIgnoreReturnValue
    private boolean finishLine(boolean z6) throws IOException {
        String str;
        if (this.sawReturn) {
            str = z6 ? HttpProxyConstants.CRLF : "\r";
        } else {
            str = z6 ? "\n" : "";
        }
        handleLine(this.line.toString(), str);
        this.line = new StringBuilder();
        this.sawReturn = false;
        return z6;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    protected void add(char[] cArr, int i7, int i8) throws IOException {
        int i9;
        if (!this.sawReturn || i8 <= 0) {
            i9 = i7;
        } else {
            if (finishLine(cArr[i7] == '\n')) {
                i9 = i7 + 1;
            } else {
                i9 = i7;
            }
        }
        int i10 = i7 + i8;
        int i11 = i9;
        while (i9 < i10) {
            char c7 = cArr[i9];
            if (c7 != '\n') {
                if (c7 == '\r') {
                    this.line.append(cArr, i11, i9 - i11);
                    this.sawReturn = true;
                    int i12 = i9 + 1;
                    if (i12 < i10) {
                        if (finishLine(cArr[i12] == '\n')) {
                            i9 = i12;
                        }
                    }
                }
                i9++;
            } else {
                this.line.append(cArr, i11, i9 - i11);
                finishLine(true);
            }
            i11 = i9 + 1;
            i9++;
        }
        this.line.append(cArr, i11, i10 - i11);
    }

    protected void finish() throws IOException {
        if (this.sawReturn || this.line.length() > 0) {
            finishLine(false);
        }
    }

    protected abstract void handleLine(String str, String str2) throws IOException;
}
