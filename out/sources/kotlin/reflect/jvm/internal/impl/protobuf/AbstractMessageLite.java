package kotlin.reflect.jvm.internal.impl.protobuf;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractMessageLite implements MessageLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f51486b = 0;

    UninitializedMessageException f() {
        return new UninitializedMessageException(this);
    }

    public void g(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputStream, CodedOutputStream.u(CodedOutputStream.v(serializedSize) + serializedSize));
        codedOutputStreamJ.o0(serializedSize);
        a(codedOutputStreamJ);
        codedOutputStreamJ.I();
    }

    public static abstract class Builder<BuilderType extends Builder> implements MessageLite.Builder {
        protected static UninitializedMessageException e(MessageLite messageLite) {
            return new UninitializedMessageException(messageLite);
        }

        @Override // 
        /* JADX INFO: renamed from: b */
        public abstract Builder l();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
        /* JADX INFO: renamed from: c */
        public abstract Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);

        static final class a extends FilterInputStream implements InputStreamRetargetInterface {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f51487b;

            a(InputStream inputStream, int i7) {
                super(inputStream);
                this.f51487b = i7;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f51487b);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f51487b <= 0) {
                    return -1;
                }
                int i7 = super.read();
                if (i7 >= 0) {
                    this.f51487b--;
                }
                return i7;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j7) throws IOException {
                long jSkip = super.skip(Math.min(j7, this.f51487b));
                if (jSkip >= 0) {
                    this.f51487b = (int) (((long) this.f51487b) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
            public /* synthetic */ long transferTo(OutputStream outputStream) {
                return DesugarInputStream.transferTo(this, outputStream);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i7, int i8) throws IOException {
                int i9 = this.f51487b;
                if (i9 <= 0) {
                    return -1;
                }
                int i10 = super.read(bArr, i7, Math.min(i8, i9));
                if (i10 >= 0) {
                    this.f51487b -= i10;
                }
                return i10;
            }
        }
    }
}
