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
public final class s extends GeneratedMessageV3 implements MessageOrBuilder {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s f56798c = new s();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Parser f56799d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f56800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f56801b;

    class a extends AbstractParser {
        a() {
        }

        @Override // com.google.protobuf.Parser
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            b bVarG = s.g();
            try {
                bVarG.d(codedInputStream, extensionRegistryLite);
                return bVarG.a();
            } catch (InvalidProtocolBufferException e7) {
                throw e7.setUnfinishedMessage(bVarG.a());
            } catch (UninitializedMessageException e8) {
                throw e8.asInvalidProtocolBufferException().setUnfinishedMessage(bVarG.a());
            } catch (IOException e9) {
                throw new InvalidProtocolBufferException(e9).setUnfinishedMessage(bVarG.a());
            }
        }
    }

    public static final class b extends GeneratedMessageV3.Builder implements MessageOrBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f56802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f56803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private RepeatedFieldBuilderV3 f56804c;

        private void b() {
            if ((this.f56802a & 1) == 0) {
                this.f56803b = new ArrayList(this.f56803b);
                this.f56802a |= 1;
            }
        }

        private RepeatedFieldBuilderV3 c() {
            if (this.f56804c == null) {
                this.f56804c = new RepeatedFieldBuilderV3(this.f56803b, (this.f56802a & 1) != 0, getParentForChildren(), isClean());
                this.f56803b = null;
            }
            return this.f56804c;
        }

        public s a() {
            s sVar = new s(this);
            int i7 = this.f56802a;
            RepeatedFieldBuilderV3 repeatedFieldBuilderV3 = this.f56804c;
            if (repeatedFieldBuilderV3 == null) {
                if ((i7 & 1) != 0) {
                    this.f56803b = Collections.unmodifiableList(this.f56803b);
                    this.f56802a &= -2;
                }
                sVar.f56800a = this.f56803b;
            } else {
                sVar.f56800a = repeatedFieldBuilderV3.build();
            }
            onBuilt();
            return sVar;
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
                                c cVar = (c) codedInputStream.readMessage(c.f56806f, extensionRegistryLite);
                                RepeatedFieldBuilderV3 repeatedFieldBuilderV3 = this.f56804c;
                                if (repeatedFieldBuilderV3 == null) {
                                    b();
                                    this.f56803b.add(cVar);
                                } else {
                                    repeatedFieldBuilderV3.addMessage(cVar);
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

        public b e(s sVar) {
            if (sVar == s.d()) {
                return this;
            }
            if (this.f56804c == null) {
                if (!sVar.f56800a.isEmpty()) {
                    if (this.f56803b.isEmpty()) {
                        this.f56803b = sVar.f56800a;
                        this.f56802a &= -2;
                    } else {
                        b();
                        this.f56803b.addAll(sVar.f56800a);
                    }
                    onChanged();
                }
            } else if (!sVar.f56800a.isEmpty()) {
                if (this.f56804c.isEmpty()) {
                    this.f56804c.dispose();
                    this.f56804c = null;
                    this.f56803b = sVar.f56800a;
                    this.f56802a &= -2;
                    this.f56804c = GeneratedMessageV3.alwaysUseFieldBuilders ? c() : null;
                } else {
                    this.f56804c.addAllMessages(sVar.f56800a);
                }
            }
            f(sVar.f());
            onChanged();
            return this;
        }

        public final b f(UnknownFieldSet unknownFieldSet) {
            return (b) super.mergeUnknownFields(unknownFieldSet);
        }

        private b() {
            this.f56803b = Collections.emptyList();
        }
    }

    public static final class c extends GeneratedMessageV3 implements MessageOrBuilder {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final c f56805e = new c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Parser f56806f = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f56807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile Object f56808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f56809c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f56810d;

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
            private int f56811a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Object f56812b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f56813c;

            public c a() {
                c cVar = new c(this);
                int i7 = this.f56811a;
                int i8 = (i7 & 1) != 0 ? 1 : 0;
                cVar.f56808b = this.f56812b;
                if ((i7 & 2) != 0) {
                    cVar.f56809c = this.f56813c;
                    i8 |= 2;
                }
                cVar.f56807a = i8;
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
                                    this.f56812b = codedInputStream.readBytes();
                                    this.f56811a |= 1;
                                } else if (tag == 16) {
                                    this.f56813c = codedInputStream.readUInt32();
                                    this.f56811a |= 2;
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
                    this.f56811a |= 1;
                    this.f56812b = cVar.f56808b;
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
                this.f56811a |= 2;
                this.f56813c = i7;
                onChanged();
                return this;
            }

            private b() {
                this.f56812b = "";
            }
        }

        public static c e() {
            return f56805e;
        }

        public static b k() {
            return f56805e.l();
        }

        public String f() {
            Object obj = this.f56808b;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.f56808b = stringUtf8;
            }
            return stringUtf8;
        }

        public final UnknownFieldSet g() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public int h() {
            return this.f56809c;
        }

        public boolean i() {
            return (this.f56807a & 1) != 0;
        }

        public boolean j() {
            return (this.f56807a & 2) != 0;
        }

        public b l() {
            return this == f56805e ? new b() : new b().c(this);
        }

        private c(GeneratedMessageV3.Builder builder) {
            super(builder);
            this.f56810d = (byte) -1;
        }

        private c() {
            this.f56810d = (byte) -1;
            this.f56808b = "";
        }
    }

    public static s d() {
        return f56798c;
    }

    public static b g() {
        return f56798c.i();
    }

    public static s h(ByteBuffer byteBuffer) {
        return (s) f56799d.parseFrom(byteBuffer);
    }

    public List e() {
        return this.f56800a;
    }

    public final UnknownFieldSet f() {
        return ((GeneratedMessageV3) this).unknownFields;
    }

    public b i() {
        return this == f56798c ? new b() : new b().e(this);
    }

    private s(GeneratedMessageV3.Builder builder) {
        super(builder);
        this.f56801b = (byte) -1;
    }

    private s() {
        this.f56801b = (byte) -1;
        this.f56800a = Collections.emptyList();
    }
}
