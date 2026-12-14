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
public final class q extends GeneratedMessageV3 implements MessageOrBuilder {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final q f56762l = new q();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Parser f56763m = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f56765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Object f56766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f56767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f56768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Object f56769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile Object f56770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile Object f56771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Object f56772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile Object f56773j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte f56774k;

    class a extends AbstractParser {
        a() {
        }

        @Override // com.google.protobuf.Parser
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            b bVarF = q.F();
            try {
                bVarF.c(codedInputStream, extensionRegistryLite);
                return bVarF.b();
            } catch (InvalidProtocolBufferException e7) {
                throw e7.setUnfinishedMessage(bVarF.b());
            } catch (UninitializedMessageException e8) {
                throw e8.asInvalidProtocolBufferException().setUnfinishedMessage(bVarF.b());
            } catch (IOException e9) {
                throw new InvalidProtocolBufferException(e9).setUnfinishedMessage(bVarF.b());
            }
        }
    }

    public static final class b extends GeneratedMessageV3.Builder implements MessageOrBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f56775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f56776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f56777c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f56778d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f56779e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f56780f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Object f56781g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Object f56782h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Object f56783i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f56784j;

        public q a() {
            q qVarB = b();
            if (qVarB.E()) {
                return qVarB;
            }
            throw GeneratedMessageV3.Builder.newUninitializedMessageException(qVarB);
        }

        public q b() {
            q qVar = new q(this);
            int i7 = this.f56775a;
            int i8 = (i7 & 1) != 0 ? 1 : 0;
            qVar.f56765b = this.f56776b;
            if ((i7 & 2) != 0) {
                i8 |= 2;
            }
            qVar.f56766c = this.f56777c;
            if ((i7 & 4) != 0) {
                i8 |= 4;
            }
            qVar.f56767d = this.f56778d;
            if ((i7 & 8) != 0) {
                i8 |= 8;
            }
            qVar.f56768e = this.f56779e;
            if ((i7 & 16) != 0) {
                i8 |= 16;
            }
            qVar.f56769f = this.f56780f;
            if ((i7 & 32) != 0) {
                i8 |= 32;
            }
            qVar.f56770g = this.f56781g;
            if ((i7 & 64) != 0) {
                i8 |= 64;
            }
            qVar.f56771h = this.f56782h;
            if ((i7 & 128) != 0) {
                i8 |= 128;
            }
            qVar.f56772i = this.f56783i;
            if ((i7 & 256) != 0) {
                i8 |= 256;
            }
            qVar.f56773j = this.f56784j;
            qVar.f56764a = i8;
            onBuilt();
            return qVar;
        }

        public b c(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            extensionRegistryLite.getClass();
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.f56776b = codedInputStream.readBytes();
                                this.f56775a |= 1;
                            } else if (tag == 18) {
                                this.f56777c = codedInputStream.readBytes();
                                this.f56775a |= 2;
                            } else if (tag == 26) {
                                this.f56778d = codedInputStream.readBytes();
                                this.f56775a |= 4;
                            } else if (tag == 34) {
                                this.f56779e = codedInputStream.readBytes();
                                this.f56775a |= 8;
                            } else if (tag == 42) {
                                this.f56780f = codedInputStream.readBytes();
                                this.f56775a |= 16;
                            } else if (tag == 50) {
                                this.f56781g = codedInputStream.readBytes();
                                this.f56775a |= 32;
                            } else if (tag == 58) {
                                this.f56782h = codedInputStream.readBytes();
                                this.f56775a |= 64;
                            } else if (tag == 66) {
                                this.f56783i = codedInputStream.readBytes();
                                this.f56775a |= 128;
                            } else if (tag == 74) {
                                this.f56784j = codedInputStream.readBytes();
                                this.f56775a |= 256;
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

        public b d(q qVar) {
            if (qVar == q.t()) {
                return this;
            }
            if (qVar.v()) {
                this.f56775a |= 1;
                this.f56776b = qVar.f56765b;
                onChanged();
            }
            if (qVar.w()) {
                this.f56775a |= 2;
                this.f56777c = qVar.f56766c;
                onChanged();
            }
            if (qVar.x()) {
                this.f56775a |= 4;
                this.f56778d = qVar.f56767d;
                onChanged();
            }
            if (qVar.y()) {
                this.f56775a |= 8;
                this.f56779e = qVar.f56768e;
                onChanged();
            }
            if (qVar.z()) {
                this.f56775a |= 16;
                this.f56780f = qVar.f56769f;
                onChanged();
            }
            if (qVar.A()) {
                this.f56775a |= 32;
                this.f56781g = qVar.f56770g;
                onChanged();
            }
            if (qVar.B()) {
                this.f56775a |= 64;
                this.f56782h = qVar.f56771h;
                onChanged();
            }
            if (qVar.C()) {
                this.f56775a |= 128;
                this.f56783i = qVar.f56772i;
                onChanged();
            }
            if (qVar.D()) {
                this.f56775a |= 256;
                this.f56784j = qVar.f56773j;
                onChanged();
            }
            e(qVar.u());
            onChanged();
            return this;
        }

        public final b e(UnknownFieldSet unknownFieldSet) {
            return (b) super.mergeUnknownFields(unknownFieldSet);
        }

        public b f(String str) {
            str.getClass();
            this.f56775a |= 1;
            this.f56776b = str;
            onChanged();
            return this;
        }

        public b g(String str) {
            str.getClass();
            this.f56775a |= 2;
            this.f56777c = str;
            onChanged();
            return this;
        }

        public b h(String str) {
            str.getClass();
            this.f56775a |= 4;
            this.f56778d = str;
            onChanged();
            return this;
        }

        public b i(String str) {
            str.getClass();
            this.f56775a |= 8;
            this.f56779e = str;
            onChanged();
            return this;
        }

        public b j(String str) {
            str.getClass();
            this.f56775a |= 16;
            this.f56780f = str;
            onChanged();
            return this;
        }

        public b k(String str) {
            str.getClass();
            this.f56775a |= 32;
            this.f56781g = str;
            onChanged();
            return this;
        }

        public b l(String str) {
            str.getClass();
            this.f56775a |= 64;
            this.f56782h = str;
            onChanged();
            return this;
        }

        public b m(String str) {
            str.getClass();
            this.f56775a |= 128;
            this.f56783i = str;
            onChanged();
            return this;
        }

        public b n(String str) {
            str.getClass();
            this.f56775a |= 256;
            this.f56784j = str;
            onChanged();
            return this;
        }

        private b() {
            this.f56776b = "";
            this.f56777c = "";
            this.f56778d = "";
            this.f56779e = "";
            this.f56780f = "";
            this.f56781g = "";
            this.f56782h = "";
            this.f56783i = "";
            this.f56784j = "";
        }
    }

    public static b F() {
        return f56762l.G();
    }

    public static q t() {
        return f56762l;
    }

    public boolean A() {
        return (this.f56764a & 32) != 0;
    }

    public boolean B() {
        return (this.f56764a & 64) != 0;
    }

    public boolean C() {
        return (this.f56764a & 128) != 0;
    }

    public boolean D() {
        return (this.f56764a & 256) != 0;
    }

    public final boolean E() {
        byte b7 = this.f56774k;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if (!v()) {
            this.f56774k = (byte) 0;
            return false;
        }
        if (!w()) {
            this.f56774k = (byte) 0;
            return false;
        }
        if (!x()) {
            this.f56774k = (byte) 0;
            return false;
        }
        if (!y()) {
            this.f56774k = (byte) 0;
            return false;
        }
        if (!z()) {
            this.f56774k = (byte) 0;
            return false;
        }
        if (!A()) {
            this.f56774k = (byte) 0;
            return false;
        }
        if (!B()) {
            this.f56774k = (byte) 0;
            return false;
        }
        if (!C()) {
            this.f56774k = (byte) 0;
            return false;
        }
        if (D()) {
            this.f56774k = (byte) 1;
            return true;
        }
        this.f56774k = (byte) 0;
        return false;
    }

    public b G() {
        return this == f56762l ? new b() : new b().d(this);
    }

    public final UnknownFieldSet u() {
        return ((GeneratedMessageV3) this).unknownFields;
    }

    public boolean v() {
        return (this.f56764a & 1) != 0;
    }

    public boolean w() {
        return (this.f56764a & 2) != 0;
    }

    public boolean x() {
        return (this.f56764a & 4) != 0;
    }

    public boolean y() {
        return (this.f56764a & 8) != 0;
    }

    public boolean z() {
        return (this.f56764a & 16) != 0;
    }

    private q(GeneratedMessageV3.Builder builder) {
        super(builder);
        this.f56774k = (byte) -1;
    }

    private q() {
        this.f56774k = (byte) -1;
        this.f56765b = "";
        this.f56766c = "";
        this.f56767d = "";
        this.f56768e = "";
        this.f56769f = "";
        this.f56770g = "";
        this.f56771h = "";
        this.f56772i = "";
        this.f56773j = "";
    }
}
