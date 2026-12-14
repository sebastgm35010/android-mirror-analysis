package com.google.android.libraries.navigation.internal.yq;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static void a(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException("Unable to create parent directories of ".concat(file.toString()));
        }
    }

    public static byte[] b(File file) throws Throwable {
        q qVar = new q(file);
        n nVar = new n(n.f40605a);
        try {
            FileInputStream fileInputStreamB = qVar.b();
            nVar.b(fileInputStreamB);
            long size = fileInputStreamB.getChannel().size();
            ar.e(size >= 0, "expectedSize (%s) must be non-negative", size);
            if (size > 2147483639) {
                throw new OutOfMemoryError(size + " bytes is too large to fit in a byte array");
            }
            int i7 = (int) size;
            byte[] bArrC = new byte[i7];
            int i8 = i7;
            while (i8 > 0) {
                int i9 = i7 - i8;
                int i10 = fileInputStreamB.read(bArrC, i9, i8);
                if (i10 == -1) {
                    bArrC = Arrays.copyOf(bArrC, i9);
                    nVar.close();
                    return bArrC;
                }
                i8 -= i10;
            }
            int i11 = fileInputStreamB.read();
            if (i11 != -1) {
                ArrayDeque arrayDeque = new ArrayDeque(22);
                arrayDeque.add(bArrC);
                arrayDeque.add(new byte[]{(byte) i11});
                bArrC = k.c(fileInputStreamB, arrayDeque, i7 + 1);
            }
            nVar.close();
            return bArrC;
        } catch (Throwable th) {
            try {
                throw nVar.a(th);
            } catch (Throwable th2) {
                nVar.close();
                throw th2;
            }
        }
    }
}
