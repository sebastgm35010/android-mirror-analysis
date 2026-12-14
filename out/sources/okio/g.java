package okio;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes8.dex */
public interface g extends b0, WritableByteChannel {
    f E();

    f F();

    g H(String str, int i7, int i8);

    g I(long j7);

    g J(long j7);

    g K(i iVar);

    g R();

    g T();

    g V(String str);

    long W(d0 d0Var);

    @Override // okio.b0, java.io.Flushable
    void flush();

    g write(byte[] bArr);

    g write(byte[] bArr, int i7, int i8);

    g writeByte(int i7);

    g writeInt(int i7);

    g writeShort(int i7);
}
