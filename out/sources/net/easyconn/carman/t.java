package net.easyconn.carman;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends GeneratedMessageV3 implements MessageOrBuilder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final t f57469f = new t();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Parser f57470g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f57471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f57472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f57473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f57474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f57475e;

    class a extends AbstractParser {
        a() {
        }

        @Override // com.google.protobuf.Parser
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            b bVarN = t.n();
            try {
                bVarN.d(codedInputStream, extensionRegistryLite);
                return bVarN.a();
            } catch (InvalidProtocolBufferException e7) {
                throw e7.setUnfinishedMessage(bVarN.a());
            } catch (UninitializedMessageException e8) {
                throw e8.asInvalidProtocolBufferException().setUnfinishedMessage(bVarN.a());
            } catch (IOException e9) {
                throw new InvalidProtocolBufferException(e9).setUnfinishedMessage(bVarN.a());
            }
        }
    }

    public static final class b extends GeneratedMessageV3.Builder implements MessageOrBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f57476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f57477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private RepeatedFieldBuilderV3 f57478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f57479d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f57480e;

        private void b() {
            if ((this.f57476a & 1) == 0) {
                this.f57477b = new ArrayList(this.f57477b);
                this.f57476a |= 1;
            }
        }

        private RepeatedFieldBuilderV3 c() {
            if (this.f57478c == null) {
                this.f57478c = new RepeatedFieldBuilderV3(this.f57477b, (this.f57476a & 1) != 0, getParentForChildren(), isClean());
                this.f57477b = null;
            }
            return this.f57478c;
        }

        public t a() {
            int i7;
            t tVar = new t(this);
            int i8 = this.f57476a;
            RepeatedFieldBuilderV3 repeatedFieldBuilderV3 = this.f57478c;
            if (repeatedFieldBuilderV3 == null) {
                if ((i8 & 1) != 0) {
                    this.f57477b = Collections.unmodifiableList(this.f57477b);
                    this.f57476a &= -2;
                }
                tVar.f57472b = this.f57477b;
            } else {
                tVar.f57472b = repeatedFieldBuilderV3.build();
            }
            if ((i8 & 2) != 0) {
                tVar.f57473c = this.f57479d;
                i7 = 1;
            } else {
                i7 = 0;
            }
            if ((i8 & 4) != 0) {
                tVar.f57474d = this.f57480e;
                i7 |= 2;
            }
            tVar.f57471a = i7;
            onBuilt();
            return tVar;
        }

        public b d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            extensionRegistryLite.getClass();
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                c cVar = (c) codedInputStream.readMessage(c.f57482f, extensionRegistryLite);
                                RepeatedFieldBuilderV3 repeatedFieldBuilderV3 = this.f57478c;
                                if (repeatedFieldBuilderV3 == null) {
                                    b();
                                    this.f57477b.add(cVar);
                                } else {
                                    repeatedFieldBuilderV3.addMessage(cVar);
                                }
                            } else if (tag == 16) {
                                this.f57479d = codedInputStream.readUInt32();
                                this.f57476a |= 2;
                            } else if (tag == 24) {
                                this.f57480e = codedInputStream.readUInt32();
                                this.f57476a |= 4;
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

        public b e(t tVar) {
            if (tVar == t.g()) {
                return this;
            }
            if (this.f57478c == null) {
                if (!tVar.f57472b.isEmpty()) {
                    if (this.f57477b.isEmpty()) {
                        this.f57477b = tVar.f57472b;
                        this.f57476a &= -2;
                    } else {
                        b();
                        this.f57477b.addAll(tVar.f57472b);
                    }
                    onChanged();
                }
            } else if (!tVar.f57472b.isEmpty()) {
                if (this.f57478c.isEmpty()) {
                    this.f57478c.dispose();
                    this.f57478c = null;
                    this.f57477b = tVar.f57472b;
                    this.f57476a &= -2;
                    this.f57478c = GeneratedMessageV3.alwaysUseFieldBuilders ? c() : null;
                } else {
                    this.f57478c.addAllMessages(tVar.f57472b);
                }
            }
            if (tVar.m()) {
                h(tVar.j());
            }
            if (tVar.l()) {
                g(tVar.h());
            }
            f(tVar.k());
            onChanged();
            return this;
        }

        public final b f(UnknownFieldSet unknownFieldSet) {
            return (b) super.mergeUnknownFields(unknownFieldSet);
        }

        public b g(int i7) {
            this.f57476a |= 4;
            this.f57480e = i7;
            onChanged();
            return this;
        }

        public b h(int i7) {
            this.f57476a |= 2;
            this.f57479d = i7;
            onChanged();
            return this;
        }

        private b() {
            this.f57477b = Collections.emptyList();
        }
    }

    public static final class c extends GeneratedMessageV3 implements MessageOrBuilder {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final c f57481e = new c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Parser f57482f = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f57483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile Object f57484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f57485c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f57486d;

        class a extends AbstractParser {
            a() {
            }

            @Override // com.google.protobuf.Parser
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                b bVarK = c.k();
                try {
                    bVarK.b(codedInputStream, extensionRegistryLite);
                    return bVarK.a();
                } catch (InvalidProtocolBufferException e7) {
                    throw e7.setUnfinishedMessage(bVarK.a());
                } catch (UninitializedMessageException e8) {
                    throw e8.asInvalidProtocolBufferException().setUnfinishedMessage(bVarK.a());
                } catch (IOException e9) {
                    throw new InvalidProtocolBufferException(e9).setUnfinishedMessage(bVarK.a());
                }
            }
        }

        public static final class b extends GeneratedMessageV3.Builder implements MessageOrBuilder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f57487a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Object f57488b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f57489c;

            public c a() {
                c cVar = new c(this);
                int i7 = this.f57487a;
                int i8 = (i7 & 1) != 0 ? 1 : 0;
                cVar.f57484b = this.f57488b;
                if ((i7 & 2) != 0) {
                    cVar.f57485c = this.f57489c;
                    i8 |= 2;
                }
                cVar.f57483a = i8;
                onBuilt();
                return cVar;
            }

            public b b(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                extensionRegistryLite.getClass();
                boolean z6 = false;
                while (!z6) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.f57488b = codedInputStream.readBytes();
                                    this.f57487a |= 1;
                                } else if (tag == 16) {
                                    this.f57489c = codedInputStream.readUInt32();
                                    this.f57487a |= 2;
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

            public b c(c cVar) {
                if (cVar == c.e()) {
                    return this;
                }
                if (cVar.i()) {
                    this.f57487a |= 1;
                    this.f57488b = cVar.f57484b;
                    onChanged();
                }
                if (cVar.j()) {
                    e(cVar.h());
                }
                d(cVar.g());
                onChanged();
                return this;
            }

            public final b d(UnknownFieldSet unknownFieldSet) {
                return (b) super.mergeUnknownFields(unknownFieldSet);
            }

            public b e(int i7) {
                this.f57487a |= 2;
                this.f57489c = i7;
                onChanged();
                return this;
            }

            private b() {
                this.f57488b = "";
            }
        }

        public static c e() {
            return f57481e;
        }

        public static b k() {
            return f57481e.l();
        }

        public String f() {
            Object obj = this.f57484b;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.f57484b = stringUtf8;
            }
            return stringUtf8;
        }

        public final UnknownFieldSet g() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public int h() {
            return this.f57485c;
        }

        public boolean i() {
            return (this.f57483a & 1) != 0;
        }

        public boolean j() {
            return (this.f57483a & 2) != 0;
        }

        public b l() {
            return this == f57481e ? new b() : new b().c(this);
        }

        private c(GeneratedMessageV3.Builder builder) {
            super(builder);
            this.f57486d = (byte) -1;
        }

        private c() {
            this.f57486d = (byte) -1;
            this.f57484b = "";
        }
    }

    public static t g() {
        return f57469f;
    }

    public static b n() {
        return f57469f.p();
    }

    public static t o(ByteBuffer byteBuffer) {
        return (t) f57470g.parseFrom(byteBuffer);
    }

    public int h() {
        return this.f57474d;
    }

    public List i() {
        return this.f57472b;
    }

    public int j() {
        return this.f57473c;
    }

    public final UnknownFieldSet k() {
        return ((GeneratedMessageV3) this).unknownFields;
    }

    public boolean l() {
        return (this.f57471a & 2) != 0;
    }

    public boolean m() {
        return (this.f57471a & 1) != 0;
    }

    public b p() {
        return this == f57469f ? new b() : new b().e(this);
    }

    private t(GeneratedMessageV3.Builder builder) {
        super(builder);
        this.f57475e = (byte) -1;
    }

    private t() {
        this.f57475e = (byte) -1;
        this.f57472b = Collections.emptyList();
    }
}
