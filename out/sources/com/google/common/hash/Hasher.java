package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
@CanIgnoreReturnValue
@Beta
@ElementTypesAreNonnullByDefault
public interface Hasher extends PrimitiveSink {
    HashCode hash();

    @Deprecated
    int hashCode();

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putBoolean(boolean z6);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putByte(byte b7);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putBytes(ByteBuffer byteBuffer);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putBytes(byte[] bArr);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putBytes(byte[] bArr, int i7, int i8);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putChar(char c7);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putDouble(double d7);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putFloat(float f7);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putInt(int i7);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putLong(long j7);

    <T> Hasher putObject(@ParametricNullness T t6, Funnel<? super T> funnel);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putShort(short s6);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putString(CharSequence charSequence, Charset charset);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putUnencodedChars(CharSequence charSequence);
}
