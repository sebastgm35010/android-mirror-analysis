package com.github.mjdev.libaums.fs.fat32;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B\u000f\b\u0012\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\f\u001a\u00020\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007J\b\u0010\u0016\u001a\u00020\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/ShortName;", "", "name", "", "extension", "(Ljava/lang/String;Ljava/lang/String;)V", "data", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)V", TypedValues.Custom.S_STRING, "getString", "()Ljava/lang/String;", "calculateCheckSum", "", "equals", "", "other", "hashCode", "", "serialize", "", "buffer", "toString", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class ShortName {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int SIZE = 11;
    private ByteBuffer data;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/ShortName$Companion;", "", "()V", "SIZE", "", "parse", "Lcom/github/mjdev/libaums/fs/fat32/ShortName;", "data", "Ljava/nio/ByteBuffer;", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ShortName parse(@NotNull ByteBuffer data) {
            Intrinsics.k(data, "data");
            byte[] bArr = new byte[11];
            data.get(bArr);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            Intrinsics.f(byteBufferWrap, "ByteBuffer.wrap(tmp)");
            return new ShortName(byteBufferWrap, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ShortName(ByteBuffer byteBuffer, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteBuffer);
    }

    public final byte calculateCheckSum() {
        int i7 = 0;
        for (int i8 = 0; i8 < 11; i8++) {
            i7 = this.data.get(i8) + ((i7 & 1) == 1 ? 128 : 0) + ((i7 & 255) >> 1);
        }
        return (byte) (i7 & 255);
    }

    public boolean equals(@Nullable Object other) {
        if (other instanceof ShortName) {
            return Arrays.equals(this.data.array(), ((ShortName) other).data.array());
        }
        return false;
    }

    @NotNull
    public final String getString() {
        char[] cArr = new char[8];
        char[] cArr2 = new char[3];
        for (int i7 = 0; i7 <= 7; i7++) {
            cArr[i7] = (char) ((byte) (((byte) 255) & this.data.get(i7)));
        }
        if (this.data.get(0) == 5) {
            cArr[0] = (char) FatDirectoryEntry.ENTRY_DELETED;
        }
        for (int i8 = 0; i8 <= 2; i8++) {
            cArr2[i8] = (char) ((byte) (this.data.get(i8 + 8) & ((byte) 255)));
        }
        String str = new String(cArr);
        int length = str.length() - 1;
        int i9 = 0;
        boolean z6 = false;
        while (i9 <= length) {
            boolean z7 = str.charAt(!z6 ? i9 : length) <= ' ';
            if (z6) {
                if (!z7) {
                    break;
                }
                length--;
            } else if (z7) {
                i9++;
            } else {
                z6 = true;
            }
        }
        String string = str.subSequence(i9, length + 1).toString();
        String str2 = new String(cArr2);
        int length2 = str2.length() - 1;
        int i10 = 0;
        boolean z8 = false;
        while (i10 <= length2) {
            boolean z9 = str2.charAt(!z8 ? i10 : length2) <= ' ';
            if (z8) {
                if (!z9) {
                    break;
                }
                length2--;
            } else if (z9) {
                i10++;
            } else {
                z8 = true;
            }
        }
        String string2 = str2.subSequence(i10, length2 + 1).toString();
        if (string2.length() == 0) {
            return string;
        }
        return string + '.' + string2;
    }

    public int hashCode() {
        return getString().hashCode();
    }

    public final void serialize(@NotNull ByteBuffer buffer) {
        Intrinsics.k(buffer, "buffer");
        buffer.put(this.data.array(), 0, 11);
    }

    @NotNull
    public String toString() {
        return getString();
    }

    public ShortName(@NotNull String name, @NotNull String extension) {
        Intrinsics.k(name, "name");
        Intrinsics.k(extension, "extension");
        byte[] bArr = new byte[11];
        Arrays.fill(bArr, (byte) 32);
        int iMin = Math.min(name.length(), 8);
        Charset charsetForName = Charset.forName("ASCII");
        Intrinsics.f(charsetForName, "Charset.forName(\"ASCII\")");
        byte[] bytes = name.getBytes(charsetForName);
        Intrinsics.f(bytes, "(this as java.lang.String).getBytes(charset)");
        System.arraycopy(bytes, 0, bArr, 0, iMin);
        Charset charsetForName2 = Charset.forName("ASCII");
        Intrinsics.f(charsetForName2, "Charset.forName(\"ASCII\")");
        byte[] bytes2 = extension.getBytes(charsetForName2);
        Intrinsics.f(bytes2, "(this as java.lang.String).getBytes(charset)");
        System.arraycopy(bytes2, 0, bArr, 8, extension.length());
        if (bArr[0] == ((byte) FatDirectoryEntry.ENTRY_DELETED)) {
            bArr[0] = 5;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Intrinsics.f(byteBufferWrap, "ByteBuffer.wrap(tmp)");
        this.data = byteBufferWrap;
    }

    private ShortName(ByteBuffer byteBuffer) {
        this.data = byteBuffer;
    }
}
