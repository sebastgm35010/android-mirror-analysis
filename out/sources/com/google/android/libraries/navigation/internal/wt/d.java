package com.google.android.libraries.navigation.internal.wt;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DataFormatException;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends InputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f38910a;

    public d(e eVar) {
        this.f38910a = eVar;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        try {
            int iInflate = this.f38910a.f38911a.inflate(bArr, i7, i8);
            if (iInflate > 0) {
                return iInflate;
            }
            if (this.f38910a.f38911a.getRemaining() == 0) {
                return -1;
            }
            throw new IOException("Read no bytes but did not reach end of stream");
        } catch (DataFormatException e7) {
            throw new IOException(e7);
        }
    }
}
