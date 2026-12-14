package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes8.dex */
public interface h extends d0, ReadableByteChannel {
    f E();

    f F();

    byte[] L();

    String M(Charset charset);

    i N();

    long P(b0 b0Var);

    long Q();

    void S(f fVar, long j7);

    String U(long j7);

    String X();

    byte[] Y(long j7);

    void Z(long j7);

    boolean a0();

    long b(i iVar);

    long b0();

    InputStream c0();

    int d0(t tVar);

    long e(i iVar);

    boolean g(long j7, i iVar);

    i o(long j7);

    h peek();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    boolean request(long j7);

    void skip(long j7);
}
