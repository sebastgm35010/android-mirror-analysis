package com.google.android.libraries.navigation.internal.qw;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f33923a = {0};

    public static byte[] a(byte[] bArr, int i7) throws IOException {
        Deflater deflater = new Deflater();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr, 0, i7);
            deflaterOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } finally {
            deflater.end();
        }
    }

    public static byte[] b(byte[] bArr, int i7, int i8) throws IOException {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, 0, i7);
        try {
            try {
                byte[] bArr2 = new byte[i8];
                inflater.inflate(bArr2);
                inflater.end();
                return bArr2;
            } catch (DataFormatException e7) {
                throw new IOException(e7);
            }
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static void c(byte[] bArr, int i7, e eVar) throws DataFormatException {
        Inflater inflater = new Inflater(true);
        try {
            inflater.setInput(bArr, 0, i7);
            eVar.d(i7 * 4);
            int iInflate = inflater.inflate(eVar.e(), 0, eVar.a());
            boolean z6 = false;
            while (!inflater.finished()) {
                int iA = eVar.a();
                eVar.d(iA + iA);
                int iInflate2 = inflater.inflate(eVar.e(), iInflate, eVar.a() - iInflate);
                if (iInflate2 == 0) {
                    if (!inflater.needsInput() || z6) {
                        break;
                    }
                    inflater.setInput(f33923a);
                    z6 = true;
                    iInflate2 = 0;
                }
                iInflate += iInflate2;
            }
            eVar.d(iInflate);
        } finally {
            inflater.end();
        }
    }
}
