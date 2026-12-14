package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class DataSourceUtil {
    private DataSourceUtil() {
    }

    public static void closeQuietly(@Nullable DataSource dataSource) {
        if (dataSource != null) {
            try {
                dataSource.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[] readExactly(DataSource dataSource, int i7) throws IOException {
        byte[] bArr = new byte[i7];
        int i8 = 0;
        while (i8 < i7) {
            int i9 = dataSource.read(bArr, i8, i7 - i8);
            if (i9 == -1) {
                throw new IllegalStateException("Not enough data could be read: " + i8 + " < " + i7);
            }
            i8 += i9;
        }
        return bArr;
    }

    public static byte[] readToEnd(DataSource dataSource) throws IOException {
        byte[] bArrCopyOf = new byte[1024];
        int i7 = 0;
        int i8 = 0;
        while (i7 != -1) {
            if (i8 == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            i7 = dataSource.read(bArrCopyOf, i8, bArrCopyOf.length - i8);
            if (i7 != -1) {
                i8 += i7;
            }
        }
        return Arrays.copyOf(bArrCopyOf, i8);
    }
}
