package kotlin.io;

import com.umeng.analytics.pro.bc;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljava/io/InputStream;", "Ljava/io/OutputStream;", "out", "", "bufferSize", "", bc.aB, "(Ljava/io/InputStream;Ljava/io/OutputStream;I)J", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0})
@JvmName(name = "ByteStreamsKt")
public final class ByteStreamsKt {
    public static final long a(InputStream inputStream, OutputStream out, int i7) throws IOException {
        Intrinsics.j(inputStream, "<this>");
        Intrinsics.j(out, "out");
        byte[] bArr = new byte[i7];
        int i8 = inputStream.read(bArr);
        long j7 = 0;
        while (i8 >= 0) {
            out.write(bArr, 0, i8);
            j7 += (long) i8;
            i8 = inputStream.read(bArr);
        }
        return j7;
    }

    public static /* synthetic */ long b(InputStream inputStream, OutputStream outputStream, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 8192;
        }
        return a(inputStream, outputStream, i7);
    }
}
