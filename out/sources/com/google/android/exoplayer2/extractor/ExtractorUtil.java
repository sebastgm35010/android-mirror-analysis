package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class ExtractorUtil {
    private ExtractorUtil() {
    }

    @Pure
    public static void checkContainerInput(boolean z6, @Nullable String str) throws ParserException {
        if (!z6) {
            throw ParserException.createForMalformedContainer(str, null);
        }
    }

    public static boolean peekFullyQuietly(ExtractorInput extractorInput, byte[] bArr, int i7, int i8, boolean z6) throws IOException {
        try {
            return extractorInput.peekFully(bArr, i7, i8, z6);
        } catch (EOFException e7) {
            if (z6) {
                return false;
            }
            throw e7;
        }
    }

    public static int peekToLength(ExtractorInput extractorInput, byte[] bArr, int i7, int i8) throws IOException {
        int i9 = 0;
        while (i9 < i8) {
            int iPeek = extractorInput.peek(bArr, i7 + i9, i8 - i9);
            if (iPeek == -1) {
                break;
            }
            i9 += iPeek;
        }
        return i9;
    }

    public static boolean readFullyQuietly(ExtractorInput extractorInput, byte[] bArr, int i7, int i8) throws IOException {
        try {
            extractorInput.readFully(bArr, i7, i8);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean skipFullyQuietly(ExtractorInput extractorInput, int i7) throws IOException {
        try {
            extractorInput.skipFully(i7);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
