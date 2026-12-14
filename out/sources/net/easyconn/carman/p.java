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
public final class p extends GeneratedMessageV3 implements MessageOrBuilder {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final p f56376j = new p();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Parser f56377k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f56379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Object f56380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f56381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f56382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Object f56383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile Object f56384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile Object f56385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f56386i;

    class a extends AbstractParser {
        a() {
        }

        @Override // com.google.protobuf.Parser
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            b bVarZ = p.z();
            try {
                bVarZ.c(codedInputStream, extensionRegistryLite);
                return bVarZ.b();
            } catch (InvalidProtocolBufferException e7) {
                throw e7.setUnfinishedMessage(bVarZ.b());
            } catch (UninitializedMessageException e8) {
                throw e8.asInvalidProtocolBufferException().setUnfinishedMessage(bVarZ.b());
            } catch (IOException e9) {
                throw new InvalidProtocolBufferException(e9).setUnfinishedMessage(bVarZ.b());
            }
        }
    }

    public static final class b extends GeneratedMessageV3.Builder implements MessageOrBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f56387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f56388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f56389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f56390d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f56391e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f56392f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Object f56393g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Object f56394h;

        public p a() {
            p pVarB = b();
            if (pVarB.y()) {
                return pVarB;
            }
            throw GeneratedMessageV3.Builder.newUninitializedMessageException(pVarB);
        }

        public p b() {
            int i7;
            p pVar = new p(this);
            int i8 = this.f56387a;
            if ((i8 & 1) != 0) {
                pVar.f56379b = this.f56388b;
                i7 = 1;
            } else {
                i7 = 0;
            }
            if ((i8 & 2) != 0) {
                i7 |= 2;
            }
            pVar.f56380c = this.f56389c;
            if ((i8 & 4) != 0) {
                i7 |= 4;
            }
            pVar.f56381d = this.f56390d;
            if ((i8 & 8) != 0) {
                i7 |= 8;
            }
            pVar.f56382e = this.f56391e;
            if ((i8 & 16) != 0) {
                i7 |= 16;
            }
            pVar.f56383f = this.f56392f;
            if ((i8 & 32) != 0) {
                i7 |= 32;
            }
            pVar.f56384g = this.f56393g;
            if ((i8 & 64) != 0) {
                i7 |= 64;
            }
            pVar.f56385h = this.f56394h;
            pVar.f56378a = i7;
            onBuilt();
            return pVar;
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
                                this.f56388b = codedInputStream.readBool();
                                this.f56387a |= 1;
                            } else if (tag == 18) {
                                this.f56389c = codedInputStream.readBytes();
                                this.f56387a |= 2;
                            } else if (tag == 26) {
                                this.f56390d = codedInputStream.readBytes();
                                this.f56387a |= 4;
                            } else if (tag == 34) {
                                this.f56391e = codedInputStream.readBytes();
                                this.f56387a |= 8;
                            } else if (tag == 42) {
                                this.f56392f = codedInputStream.readBytes();
                                this.f56387a |= 16;
                            } else if (tag == 50) {
                                this.f56393g = codedInputStream.readBytes();
                                this.f56387a |= 32;
                            } else if (tag == 58) {
                                this.f56394h = codedInputStream.readBytes();
                                this.f56387a |= 64;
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

        public b d(p pVar) {
            if (pVar == p.o()) {
                return this;
            }
            if (pVar.w()) {
                k(pVar.p());
            }
            if (pVar.r()) {
                this.f56387a |= 2;
                this.f56389c = pVar.f56380c;
                onChanged();
            }
            if (pVar.v()) {
                this.f56387a |= 4;
                this.f56390d = pVar.f56381d;
                onChanged();
            }
            if (pVar.s()) {
                this.f56387a |= 8;
                this.f56391e = pVar.f56382e;
                onChanged();
            }
            if (pVar.x()) {
                this.f56387a |= 16;
                this.f56392f = pVar.f56383f;
                onChanged();
            }
            if (pVar.t()) {
                this.f56387a |= 32;
                this.f56393g = pVar.f56384g;
                onChanged();
            }
            if (pVar.u()) {
                this.f56387a |= 64;
                this.f56394h = pVar.f56385h;
                onChanged();
            }
            e(pVar.q());
            onChanged();
            return this;
        }

        public final b e(UnknownFieldSet unknownFieldSet) {
            return (b) super.mergeUnknownFields(unknownFieldSet);
        }

        public b f(String str) {
            str.getClass();
            this.f56387a |= 2;
            this.f56389c = str;
            onChanged();
            return this;
        }

        public b g(String str) {
            str.getClass();
            this.f56387a |= 8;
            this.f56391e = str;
            onChanged();
            return this;
        }

        public b h(String str) {
            str.getClass();
            this.f56387a |= 32;
            this.f56393g = str;
            onChanged();
            return this;
        }

        public b i(String str) {
            str.getClass();
            this.f56387a |= 64;
            this.f56394h = str;
            onChanged();
            return this;
        }

        public b j(String str) {
            str.getClass();
            this.f56387a |= 4;
            this.f56390d = str;
            onChanged();
            return this;
        }

        public b k(boolean z6) {
            this.f56387a |= 1;
            this.f56388b = z6;
            onChanged();
            return this;
        }

        public b l(String str) {
            str.getClass();
            this.f56387a |= 16;
            this.f56392f = str;
            onChanged();
            return this;
        }

        private b() {
            this.f56389c = "";
            this.f56390d = "";
            this.f56391e = "";
            this.f56392f = "";
            this.f56393g = "";
            this.f56394h = "";
        }
    }

    public static p o() {
        return f56376j;
    }

    public static b z() {
        return f56376j.A();
    }

    public b A() {
        return this == f56376j ? new b() : new b().d(this);
    }

    public boolean p() {
        return this.f56379b;
    }

    public final UnknownFieldSet q() {
        return ((GeneratedMessageV3) this).unknownFields;
    }

    public boolean r() {
        return (this.f56378a & 2) != 0;
    }

    public boolean s() {
        return (this.f56378a & 8) != 0;
    }

    public boolean t() {
        return (this.f56378a & 32) != 0;
    }

    public boolean u() {
        return (this.f56378a & 64) != 0;
    }

    public boolean v() {
        return (this.f56378a & 4) != 0;
    }

    public boolean w() {
        return (this.f56378a & 1) != 0;
    }

    public boolean x() {
        return (this.f56378a & 16) != 0;
    }

    public final boolean y() {
        byte b7 = this.f56386i;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if (!w()) {
            this.f56386i = (byte) 0;
            return false;
        }
        if (!r()) {
            this.f56386i = (byte) 0;
            return false;
        }
        if (!v()) {
            this.f56386i = (byte) 0;
            return false;
        }
        if (!s()) {
            this.f56386i = (byte) 0;
            return false;
        }
        if (!x()) {
            this.f56386i = (byte) 0;
            return false;
        }
        if (!t()) {
            this.f56386i = (byte) 0;
            return false;
        }
        if (u()) {
            this.f56386i = (byte) 1;
            return true;
        }
        this.f56386i = (byte) 0;
        return false;
    }

    private p(GeneratedMessageV3.Builder builder) {
        super(builder);
        this.f56386i = (byte) -1;
    }

    private p() {
        this.f56386i = (byte) -1;
        this.f56380c = "";
        this.f56381d = "";
        this.f56382e = "";
        this.f56383f = "";
        this.f56384g = "";
        this.f56385h = "";
    }
}
