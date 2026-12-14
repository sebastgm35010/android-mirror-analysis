package com.google.android.libraries.navigation.internal.ld;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class h {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @Deprecated
    public static byte[] b(InputStream inputStream, boolean z6) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i7 = inputStream.read(bArr, 0, 1024);
                if (i7 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i7);
            } catch (Throwable th) {
                if (z6) {
                    a(inputStream);
                    a(byteArrayOutputStream);
                }
                throw th;
            }
        }
        if (z6) {
            a(inputStream);
            a(byteArrayOutputStream);
        }
        return byteArrayOutputStream.toByteArray();
    }
}
