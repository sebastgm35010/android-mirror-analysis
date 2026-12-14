package net.easyconn.carman;

import com.google.protobuf.AbstractParser;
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
public final class n extends GeneratedMessageV3 implements MessageOrBuilder {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final n f56337l = new n();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Parser f56338m = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f56344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f56346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f56347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f56348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte f56349k;

    class a extends AbstractParser {
        a() {
        }

        @Override // com.google.protobuf.Parser
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            b bVarE = n.E();
            try {
                bVarE.b(codedInputStream, extensionRegistryLite);
                return bVarE.a();
            } catch (InvalidProtocolBufferException e7) {
                throw e7.setUnfinishedMessage(bVarE.a());
            } catch (UninitializedMessageException e8) {
                throw e8.asInvalidProtocolBufferException().setUnfinishedMessage(bVarE.a());
            } catch (IOException e9) {
                throw new InvalidProtocolBufferException(e9).setUnfinishedMessage(bVarE.a());
            }
        }
    }

    public static final class b extends GeneratedMessageV3.Builder implements MessageOrBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f56350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f56352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56353d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56354e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56355f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f56356g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f56357h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f56358i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f56359j;

        public n a() {
            int i7;
            n nVar = new n(this);
            int i8 = this.f56350a;
            if ((i8 & 1) != 0) {
                nVar.f56340b = this.f56351b;
                i7 = 1;
            } else {
                i7 = 0;
            }
            if ((i8 & 2) != 0) {
                nVar.f56341c = this.f56352c;
                i7 |= 2;
            }
            if ((i8 & 4) != 0) {
                nVar.f56342d = this.f56353d;
                i7 |= 4;
            }
            if ((i8 & 8) != 0) {
                i7 |= 8;
            }
            nVar.f56343e = this.f56354e;
            if ((i8 & 16) != 0) {
                nVar.f56344f = this.f56355f;
                i7 |= 16;
            }
            if ((i8 & 32) != 0) {
                nVar.f56345g = this.f56356g;
                i7 |= 32;
            }
            if ((i8 & 64) != 0) {
                nVar.f56346h = this.f56357h;
                i7 |= 64;
            }
            if ((i8 & 128) != 0) {
                nVar.f56347i = this.f56358i;
                i7 |= 128;
            }
            if ((i8 & 256) != 0) {
                nVar.f56348j = this.f56359j;
                i7 |= 256;
            }
            nVar.f56339a = i7;
            onBuilt();
            return nVar;
        }

        public b b(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            extensionRegistryLite.getClass();
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.f56351b = codedInputStream.readUInt32();
                                this.f56350a |= 1;
                            } else if (tag == 16) {
                                this.f56352c = codedInputStream.readUInt32();
                                this.f56350a |= 2;
                            } else if (tag == 24) {
                                this.f56353d = codedInputStream.readUInt32();
                                this.f56350a |= 4;
                            } else if (tag == 32) {
                                int i7 = codedInputStream.readEnum();
                                if (u.a(i7) == null) {
                                    mergeUnknownVarintField(4, i7);
                                } else {
                                    this.f56354e = i7;
                                    this.f56350a |= 8;
                                }
                            } else if (tag == 40) {
                                this.f56355f = codedInputStream.readUInt32();
                                this.f56350a |= 16;
                            } else if (tag == 48) {
                                this.f56356g = codedInputStream.readUInt32();
                                this.f56350a |= 32;
                            } else if (tag == 61) {
                                this.f56357h = codedInputStream.readFloat();
                                this.f56350a |= 64;
                            } else if (tag == 69) {
                                this.f56358i = codedInputStream.readFloat();
                                this.f56350a |= 128;
                            } else if (tag == 72) {
                                this.f56359j = codedInputStream.readUInt32();
                                this.f56350a |= 256;
                            } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                            }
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

        public b c(n nVar) {
            if (nVar == n.l()) {
                return this;
            }
            if (nVar.D()) {
                m(nVar.u());
            }
            if (nVar.x()) {
                g(nVar.n());
            }
            if (nVar.C()) {
                l(nVar.t());
            }
            if (nVar.B()) {
                k(nVar.s());
            }
            if (nVar.y()) {
                h(nVar.o());
            }
            if (nVar.v()) {
                e(nVar.k());
            }
            if (nVar.A()) {
                j(nVar.q());
            }
            if (nVar.z()) {
                i(nVar.p());
            }
            if (nVar.w()) {
                f(nVar.m());
            }
            d(nVar.r());
            onChanged();
            return this;
        }

        public final b d(UnknownFieldSet unknownFieldSet) {
            return (b) super.mergeUnknownFields(unknownFieldSet);
        }

        public b e(int i7) {
            this.f56350a |= 32;
            this.f56356g = i7;
            onChanged();
            return this;
        }

        public b f(int i7) {
            this.f56350a |= 256;
            this.f56359j = i7;
            onChanged();
            return this;
        }

        public b g(int i7) {
            this.f56350a |= 2;
            this.f56352c = i7;
            onChanged();
            return this;
        }

        public b h(int i7) {
            this.f56350a |= 16;
            this.f56355f = i7;
            onChanged();
            return this;
        }

        public b i(float f7) {
            this.f56350a |= 128;
            this.f56358i = f7;
            onChanged();
            return this;
        }

        public b j(float f7) {
            this.f56350a |= 64;
            this.f56357h = f7;
            onChanged();
            return this;
        }

        public b k(u uVar) {
            uVar.getClass();
            this.f56350a |= 8;
            this.f56354e = uVar.getNumber();
            onChanged();
            return this;
        }

        public b l(int i7) {
            this.f56350a |= 4;
            this.f56353d = i7;
            onChanged();
            return this;
        }

        public b m(int i7) {
            this.f56350a |= 1;
            this.f56351b = i7;
            onChanged();
            return this;
        }

        private b() {
            this.f56354e = 0;
        }
    }

    public static b E() {
        return f56337l.G();
    }

    public static n F(ByteBuffer byteBuffer) {
        return (n) f56338m.parseFrom(byteBuffer);
    }

    public static n l() {
        return f56337l;
    }

    public boolean A() {
        return (this.f56339a & 64) != 0;
    }

    public boolean B() {
        return (this.f56339a & 8) != 0;
    }

    public boolean C() {
        return (this.f56339a & 4) != 0;
    }

    public boolean D() {
        return (this.f56339a & 1) != 0;
    }

    public b G() {
        return this == f56337l ? new b() : new b().c(this);
    }

    public int k() {
        return this.f56345g;
    }

    public int m() {
        return this.f56348j;
    }

    public int n() {
        return this.f56341c;
    }

    public int o() {
        return this.f56344f;
    }

    public float p() {
        return this.f56347i;
    }

    public float q() {
        return this.f56346h;
    }

    public final UnknownFieldSet r() {
        return ((GeneratedMessageV3) this).unknownFields;
    }

    public u s() {
        u uVarB = u.b(this.f56343e);
        return uVarB == null ? u.NONE : uVarB;
    }

    public int t() {
        return this.f56342d;
    }

    public int u() {
        return this.f56340b;
    }

    public boolean v() {
        return (this.f56339a & 32) != 0;
    }

    public boolean w() {
        return (this.f56339a & 256) != 0;
    }

    public boolean x() {
        return (this.f56339a & 2) != 0;
    }

    public boolean y() {
        return (this.f56339a & 16) != 0;
    }

    public boolean z() {
        return (this.f56339a & 128) != 0;
    }

    private n(GeneratedMessageV3.Builder builder) {
        super(builder);
        this.f56349k = (byte) -1;
    }

    private n() {
        this.f56349k = (byte) -1;
        this.f56343e = 0;
    }
}
