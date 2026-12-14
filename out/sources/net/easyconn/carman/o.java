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

/* JADX INFO: loaded from: classes7.dex */
public final class o extends GeneratedMessageV3 implements MessageOrBuilder {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final o f56362g = new o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Parser f56363h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f56369f;

    class a extends AbstractParser {
        a() {
        }

        @Override // com.google.protobuf.Parser
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public o parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            b bVarQ = o.q();
            try {
                bVarQ.c(codedInputStream, extensionRegistryLite);
                return bVarQ.b();
            } catch (InvalidProtocolBufferException e7) {
                throw e7.setUnfinishedMessage(bVarQ.b());
            } catch (UninitializedMessageException e8) {
                throw e8.asInvalidProtocolBufferException().setUnfinishedMessage(bVarQ.b());
            } catch (IOException e9) {
                throw new InvalidProtocolBufferException(e9).setUnfinishedMessage(bVarQ.b());
            }
        }
    }

    public static final class b extends GeneratedMessageV3.Builder implements MessageOrBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f56370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f56372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56373d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56374e;

        public o a() {
            o oVarB = b();
            if (oVarB.p()) {
                return oVarB;
            }
            throw GeneratedMessageV3.Builder.newUninitializedMessageException(oVarB);
        }

        public o b() {
            int i7;
            o oVar = new o(this);
            int i8 = this.f56370a;
            if ((i8 & 1) != 0) {
                oVar.f56365b = this.f56371b;
                i7 = 1;
            } else {
                i7 = 0;
            }
            if ((i8 & 2) != 0) {
                oVar.f56366c = this.f56372c;
                i7 |= 2;
            }
            if ((i8 & 4) != 0) {
                oVar.f56367d = this.f56373d;
                i7 |= 4;
            }
            if ((i8 & 8) != 0) {
                i7 |= 8;
            }
            oVar.f56368e = this.f56374e;
            oVar.f56364a = i7;
            onBuilt();
            return oVar;
        }

        public b c(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            extensionRegistryLite.getClass();
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.f56371b = codedInputStream.readUInt32();
                                this.f56370a |= 1;
                            } else if (tag == 16) {
                                this.f56372c = codedInputStream.readUInt32();
                                this.f56370a |= 2;
                            } else if (tag == 24) {
                                this.f56373d = codedInputStream.readUInt32();
                                this.f56370a |= 4;
                            } else if (tag == 32) {
                                int i7 = codedInputStream.readEnum();
                                if (u.a(i7) == null) {
                                    mergeUnknownVarintField(4, i7);
                                } else {
                                    this.f56374e = i7;
                                    this.f56370a |= 8;
                                }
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

        public b d(o oVar) {
            if (oVar == o.f()) {
                return this;
            }
            if (oVar.o()) {
                i(oVar.k());
            }
            if (oVar.n()) {
                h(oVar.i());
            }
            if (oVar.m()) {
                g(oVar.h());
            }
            if (oVar.l()) {
                f(oVar.g());
            }
            e(oVar.j());
            onChanged();
            return this;
        }

        public final b e(UnknownFieldSet unknownFieldSet) {
            return (b) super.mergeUnknownFields(unknownFieldSet);
        }

        public b f(u uVar) {
            uVar.getClass();
            this.f56370a |= 8;
            this.f56374e = uVar.getNumber();
            onChanged();
            return this;
        }

        public b g(int i7) {
            this.f56370a |= 4;
            this.f56373d = i7;
            onChanged();
            return this;
        }

        public b h(int i7) {
            this.f56370a |= 2;
            this.f56372c = i7;
            onChanged();
            return this;
        }

        public b i(int i7) {
            this.f56370a |= 1;
            this.f56371b = i7;
            onChanged();
            return this;
        }

        private b() {
            this.f56374e = 0;
        }
    }

    public static o f() {
        return f56362g;
    }

    public static b q() {
        return f56362g.r();
    }

    public u g() {
        u uVarB = u.b(this.f56368e);
        return uVarB == null ? u.NONE : uVarB;
    }

    public int h() {
        return this.f56367d;
    }

    public int i() {
        return this.f56366c;
    }

    public final UnknownFieldSet j() {
        return ((GeneratedMessageV3) this).unknownFields;
    }

    public int k() {
        return this.f56365b;
    }

    public boolean l() {
        return (this.f56364a & 8) != 0;
    }

    public boolean m() {
        return (this.f56364a & 4) != 0;
    }

    public boolean n() {
        return (this.f56364a & 2) != 0;
    }

    public boolean o() {
        return (this.f56364a & 1) != 0;
    }

    public final boolean p() {
        byte b7 = this.f56369f;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if (!o()) {
            this.f56369f = (byte) 0;
            return false;
        }
        if (!n()) {
            this.f56369f = (byte) 0;
            return false;
        }
        if (!m()) {
            this.f56369f = (byte) 0;
            return false;
        }
        if (l()) {
            this.f56369f = (byte) 1;
            return true;
        }
        this.f56369f = (byte) 0;
        return false;
    }

    public b r() {
        return this == f56362g ? new b() : new b().d(this);
    }

    private o(GeneratedMessageV3.Builder builder) {
        super(builder);
        this.f56369f = (byte) -1;
    }

    private o() {
        this.f56369f = (byte) -1;
        this.f56368e = 0;
    }
}
