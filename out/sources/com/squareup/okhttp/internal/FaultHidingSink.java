package com.squareup.okhttp.internal;

import java.io.IOException;
import okio.b0;
import okio.f;
import okio.k;

/* JADX INFO: loaded from: classes7.dex */
class FaultHidingSink extends k {
    private boolean hasErrors;

    public FaultHidingSink(b0 b0Var) {
        super(b0Var);
    }

    @Override // okio.k, okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.hasErrors) {
            return;
        }
        try {
            super.close();
        } catch (IOException e7) {
            this.hasErrors = true;
            onException(e7);
        }
    }

    @Override // okio.k, okio.b0, java.io.Flushable
    public void flush() throws IOException {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e7) {
            this.hasErrors = true;
            onException(e7);
        }
    }

    protected void onException(IOException iOException) {
    }

    @Override // okio.k, okio.b0
    public void write(f fVar, long j7) throws IOException {
        if (this.hasErrors) {
            fVar.skip(j7);
            return;
        }
        try {
            super.write(fVar, j7);
        } catch (IOException e7) {
            this.hasErrors = true;
            onException(e7);
        }
    }
}
