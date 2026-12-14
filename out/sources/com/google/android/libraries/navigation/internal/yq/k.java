package com.google.android.libraries.navigation.internal.yq;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f40603a = 0;

    static {
        new j();
    }

    public static void a(InputStream inputStream, byte[] bArr, int i7, int i8) throws IOException {
        ar.q(bArr);
        if (i8 < 0) {
            throw new IndexOutOfBoundsException(String.format("len (%s) cannot be negative", Integer.valueOf(i8)));
        }
        ar.j(i7, i7 + i8, bArr.length);
        int i9 = 0;
        while (i9 < i8) {
            int i10 = inputStream.read(bArr, i7 + i9, i8 - i9);
            if (i10 == -1) {
                break;
            } else {
                i9 += i10;
            }
        }
        if (i9 != i8) {
            throw new EOFException(com.google.android.libraries.navigation.internal.b.b.k(i8, i9, "reached end of stream after reading ", " bytes; ", " bytes expected"));
        }
    }

    public static byte[] b(InputStream inputStream) throws IOException {
        ar.q(inputStream);
        return c(inputStream, new ArrayDeque(20), 0);
    }

    public static byte[] c(InputStream inputStream, Queue queue, int i7) throws IOException {
        int iHighestOneBit = Integer.highestOneBit(i7);
        int iMin = Math.min(8192, Math.max(128, iHighestOneBit + iHighestOneBit));
        while (i7 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i7);
            byte[] bArr = new byte[iMin2];
            queue.add(bArr);
            int i8 = 0;
            while (i8 < iMin2) {
                int i9 = inputStream.read(bArr, i8, iMin2 - i8);
                if (i9 == -1) {
                    return d(queue, i7);
                }
                i8 += i9;
                i7 += i9;
            }
            iMin = com.google.android.libraries.navigation.internal.za.i.e(((long) iMin) * ((long) (iMin < 4096 ? 4 : 2)));
        }
        if (inputStream.read() == -1) {
            return d(queue, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    private static byte[] d(Queue queue, int i7) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) queue.remove();
        int length = bArr.length;
        if (length == i7) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i7);
        int i8 = i7 - length;
        while (i8 > 0) {
            byte[] bArr2 = (byte[]) queue.remove();
            int iMin = Math.min(i8, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i7 - i8, iMin);
            i8 -= iMin;
        }
        return bArrCopyOf;
    }
}
