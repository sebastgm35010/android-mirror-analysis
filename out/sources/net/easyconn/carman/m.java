package net.easyconn.carman;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends GeneratedMessageV3 implements MessageOrBuilder {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final m f55538m = new m();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Parser f55539n = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f55541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Object f55542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f55543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile Object f55547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f55548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile Object f55549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f55550k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f55551l;

    class a extends AbstractParser {
        a() {
        }

        @Override // com.google.protobuf.Parser
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            b bVarM = m.M();
            try {
                bVarM.b(codedInputStream, extensionRegistryLite);
                return bVarM.a();
            } catch (InvalidProtocolBufferException e7) {
                throw e7.setUnfinishedMessage(bVarM.a());
            } catch (UninitializedMessageException e8) {
                throw e8.asInvalidProtocolBufferException().setUnfinishedMessage(bVarM.a());
            } catch (IOException e9) {
                throw new InvalidProtocolBufferException(e9).setUnfinishedMessage(bVarM.a());
            }
        }
    }

    public static final class b extends GeneratedMessageV3.Builder implements MessageOrBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f55552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f55553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f55554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f55555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f55556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f55557f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f55558g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Object f55559h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f55560i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f55561j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f55562k;

        public m a() {
            m mVar = new m(this);
            int i7 = this.f55552a;
            int i8 = (i7 & 1) != 0 ? 1 : 0;
            mVar.f55541b = this.f55553b;
            if ((i7 & 2) != 0) {
                i8 |= 2;
            }
            mVar.f55542c = this.f55554c;
            if ((i7 & 4) != 0) {
                i8 |= 4;
            }
            mVar.f55543d = this.f55555d;
            if ((i7 & 8) != 0) {
                mVar.f55544e = this.f55556e;
                i8 |= 8;
            }
            if ((i7 & 16) != 0) {
                mVar.f55545f = this.f55557f;
                i8 |= 16;
            }
            if ((i7 & 32) != 0) {
                mVar.f55546g = this.f55558g;
                i8 |= 32;
            }
            if ((i7 & 64) != 0) {
                i8 |= 64;
            }
            mVar.f55547h = this.f55559h;
            if ((i7 & 128) != 0) {
                mVar.f55548i = this.f55560i;
                i8 |= 128;
            }
            if ((i7 & 256) != 0) {
                i8 |= 256;
            }
            mVar.f55549j = this.f55561j;
            if ((i7 & 512) != 0) {
                mVar.f55550k = this.f55562k;
                i8 |= 512;
            }
            mVar.f55540a = i8;
            onBuilt();
            return mVar;
        }

        public b b(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            extensionRegistryLite.getClass();
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        switch (tag) {
                            case 0:
                                break;
                            case 10:
                                this.f55553b = codedInputStream.readBytes();
                                this.f55552a |= 1;
                                continue;
                            case 18:
                                this.f55554c = codedInputStream.readBytes();
                                this.f55552a |= 2;
                                continue;
                            case 26:
                                this.f55555d = codedInputStream.readBytes();
                                this.f55552a |= 4;
                                continue;
                            case 32:
                                this.f55556e = codedInputStream.readUInt32();
                                this.f55552a |= 8;
                                continue;
                            case 40:
                                this.f55557f = codedInputStream.readUInt32();
                                this.f55552a |= 16;
                                continue;
                            case 48:
                                this.f55558g = codedInputStream.readUInt32();
                                this.f55552a |= 32;
                                continue;
                            case 58:
                                this.f55559h = codedInputStream.readBytes();
                                this.f55552a |= 64;
                                continue;
                            case 64:
                                this.f55560i = codedInputStream.readUInt64();
                                this.f55552a |= 128;
                                continue;
                            case 74:
                                this.f55561j = codedInputStream.readBytes();
                                this.f55552a |= 256;
                                continue;
                            case 80:
                                this.f55562k = codedInputStream.readUInt32();
                                this.f55552a |= 512;
                                continue;
                            default:
                                if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                    break;
                                }
                                break;
                        }
                        z6 = true;
                    } catch (InvalidProtocolBufferException e7) {
                        throw e7.unwrapIOException();
                    }
                } catch (Throwable th) {
                    onChanged();
                    throw th;
                }
            }
            onChanged();
            return this;
        }

        public b c(m mVar) {
            if (mVar == m.r()) {
                return this;
            }
            if (mVar.I()) {
                this.f55552a |= 1;
                this.f55553b = mVar.f55541b;
                onChanged();
            }
            if (mVar.G()) {
                this.f55552a |= 2;
                this.f55554c = mVar.f55542c;
                onChanged();
            }
            if (mVar.L()) {
                this.f55552a |= 4;
                this.f55555d = mVar.f55543d;
                onChanged();
            }
            if (mVar.C()) {
                e(mVar.q());
            }
            if (mVar.J()) {
                h(mVar.y());
            }
            if (mVar.D()) {
                f(mVar.s());
            }
            if (mVar.H()) {
                this.f55552a |= 64;
                this.f55559h = mVar.f55547h;
                onChanged();
            }
            if (mVar.K()) {
                i(mVar.z());
            }
            if (mVar.F()) {
                this.f55552a |= 256;
                this.f55561j = mVar.f55549j;
                onChanged();
            }
            if (mVar.E()) {
                g(mVar.t());
            }
            d(mVar.A());
            onChanged();
            return this;
        }

        public final b d(UnknownFieldSet unknownFieldSet) {
            return (b) super.mergeUnknownFields(unknownFieldSet);
        }

        public b e(int i7) {
            this.f55552a |= 8;
            this.f55556e = i7;
            onChanged();
            return this;
        }

        public b f(int i7) {
            this.f55552a |= 32;
            this.f55558g = i7;
            onChanged();
            return this;
        }

        public b g(int i7) {
            this.f55552a |= 512;
            this.f55562k = i7;
            onChanged();
            return this;
        }

        public b h(int i7) {
            this.f55552a |= 16;
            this.f55557f = i7;
            onChanged();
            return this;
        }

        public b i(long j7) {
            this.f55552a |= 128;
            this.f55560i = j7;
            onChanged();
            return this;
        }

        private b() {
            this.f55553b = "";
            this.f55554c = "";
            this.f55555d = "";
            this.f55559h = "";
            this.f55561j = "";
        }
    }

    public static b M() {
        return f55538m.O();
    }

    public static m N(ByteBuffer byteBuffer) {
        return (m) f55539n.parseFrom(byteBuffer);
    }

    public static m r() {
        return f55538m;
    }

    public final UnknownFieldSet A() {
        return ((GeneratedMessageV3) this).unknownFields;
    }

    public String B() {
        Object obj = this.f55543d;
        if (obj instanceof String) {
            return (String) obj;
        }
        ByteString byteString = (ByteString) obj;
        String stringUtf8 = byteString.toStringUtf8();
        if (byteString.isValidUtf8()) {
            this.f55543d = stringUtf8;
        }
        return stringUtf8;
    }

    public boolean C() {
        return (this.f55540a & 8) != 0;
    }

    public boolean D() {
        return (this.f55540a & 32) != 0;
    }

    public boolean E() {
        return (this.f55540a & 512) != 0;
    }

    public boolean F() {
        return (this.f55540a & 256) != 0;
    }

    public boolean G() {
        return (this.f55540a & 2) != 0;
    }

    public boolean H() {
        return (this.f55540a & 64) != 0;
    }

    public boolean I() {
        return (this.f55540a & 1) != 0;
    }

    public boolean J() {
        return (this.f55540a & 16) != 0;
    }

    public boolean K() {
        return (this.f55540a & 128) != 0;
    }

    public boolean L() {
        return (this.f55540a & 4) != 0;
    }

    public b O() {
        return this == f55538m ? new b() : new b().c(this);
    }

    public int q() {
        return this.f55544e;
    }

    public int s() {
        return this.f55546g;
    }

    public int t() {
        return this.f55550k;
    }

    public String u() {
        Object obj = this.f55549j;
        if (obj instanceof String) {
            return (String) obj;
        }
        ByteString byteString = (ByteString) obj;
        String stringUtf8 = byteString.toStringUtf8();
        if (byteString.isValidUtf8()) {
            this.f55549j = stringUtf8;
        }
        return stringUtf8;
    }

    public String v() {
        Object obj = this.f55542c;
        if (obj instanceof String) {
            return (String) obj;
        }
        ByteString byteString = (ByteString) obj;
        String stringUtf8 = byteString.toStringUtf8();
        if (byteString.isValidUtf8()) {
            this.f55542c = stringUtf8;
        }
        return stringUtf8;
    }

    public String w() {
        Object obj = this.f55547h;
        if (obj instanceof String) {
            return (String) obj;
        }
        ByteString byteString = (ByteString) obj;
        String stringUtf8 = byteString.toStringUtf8();
        if (byteString.isValidUtf8()) {
            this.f55547h = stringUtf8;
        }
        return stringUtf8;
    }

    public String x() {
        Object obj = this.f55541b;
        if (obj instanceof String) {
            return (String) obj;
        }
        ByteString byteString = (ByteString) obj;
        String stringUtf8 = byteString.toStringUtf8();
        if (byteString.isValidUtf8()) {
            this.f55541b = stringUtf8;
        }
        return stringUtf8;
    }

    public int y() {
        return this.f55545f;
    }

    public long z() {
        return this.f55548i;
    }

    private m(GeneratedMessageV3.Builder builder) {
        super(builder);
        this.f55551l = (byte) -1;
    }

    private m() {
        this.f55551l = (byte) -1;
        this.f55541b = "";
        this.f55542c = "";
        this.f55543d = "";
        this.f55547h = "";
        this.f55549j = "";
    }
}
