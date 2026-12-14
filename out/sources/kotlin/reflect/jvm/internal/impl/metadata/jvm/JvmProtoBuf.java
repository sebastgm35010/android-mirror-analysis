package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmProtoBuf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51283l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51284m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f51285n;

    public interface JvmFieldSignatureOrBuilder extends MessageLiteOrBuilder {
    }

    public interface JvmMethodSignatureOrBuilder extends MessageLiteOrBuilder {
    }

    public interface JvmPropertySignatureOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class StringTableTypes extends GeneratedMessageLite implements StringTableTypesOrBuilder {

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private static final StringTableTypes f51325l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public static Parser f51326m0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f51327f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private List f51328g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private List f51329h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51330i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private byte f51331j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f51332k0;

        public static final class Builder extends GeneratedMessageLite.Builder<StringTableTypes, Builder> implements StringTableTypesOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f51333f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private List f51334g0 = Collections.emptyList();

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private List f51335h0 = Collections.emptyList();

            private Builder() {
                q();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
                if ((this.f51333f0 & 2) != 2) {
                    this.f51335h0 = new ArrayList(this.f51335h0);
                    this.f51333f0 |= 2;
                }
            }

            private void p() {
                if ((this.f51333f0 & 1) != 1) {
                    this.f51334g0 = new ArrayList(this.f51334g0);
                    this.f51333f0 |= 1;
                }
            }

            private void q() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public StringTableTypes build() {
                StringTableTypes stringTableTypesL = l();
                if (stringTableTypesL.isInitialized()) {
                    return stringTableTypesL;
                }
                throw AbstractMessageLite.Builder.e(stringTableTypesL);
            }

            public StringTableTypes l() {
                StringTableTypes stringTableTypes = new StringTableTypes(this);
                if ((this.f51333f0 & 1) == 1) {
                    this.f51334g0 = Collections.unmodifiableList(this.f51334g0);
                    this.f51333f0 &= -2;
                }
                stringTableTypes.f51328g0 = this.f51334g0;
                if ((this.f51333f0 & 2) == 2) {
                    this.f51335h0 = Collections.unmodifiableList(this.f51335h0);
                    this.f51333f0 &= -3;
                }
                stringTableTypes.f51329h0 = this.f51335h0;
                return stringTableTypes;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder h(StringTableTypes stringTableTypes) {
                if (stringTableTypes == StringTableTypes.u()) {
                    return this;
                }
                if (!stringTableTypes.f51328g0.isEmpty()) {
                    if (this.f51334g0.isEmpty()) {
                        this.f51334g0 = stringTableTypes.f51328g0;
                        this.f51333f0 &= -2;
                    } else {
                        p();
                        this.f51334g0.addAll(stringTableTypes.f51328g0);
                    }
                }
                if (!stringTableTypes.f51329h0.isEmpty()) {
                    if (this.f51335h0.isEmpty()) {
                        this.f51335h0 = stringTableTypes.f51329h0;
                        this.f51333f0 &= -3;
                    } else {
                        o();
                        this.f51335h0.addAll(stringTableTypes.f51329h0);
                    }
                }
                i(g().c(stringTableTypes.f51327f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                StringTableTypes stringTableTypes = null;
                try {
                    try {
                        StringTableTypes stringTableTypes2 = (StringTableTypes) StringTableTypes.f51326m0.d(codedInputStream, extensionRegistryLite);
                        if (stringTableTypes2 != null) {
                            h(stringTableTypes2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        StringTableTypes stringTableTypes3 = (StringTableTypes) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            stringTableTypes = stringTableTypes3;
                            if (stringTableTypes != null) {
                                h(stringTableTypes);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (stringTableTypes != null) {
                        h(stringTableTypes);
                    }
                    throw th;
                }
            }
        }

        public interface RecordOrBuilder extends MessageLiteOrBuilder {
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public StringTableTypes d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new StringTableTypes(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            StringTableTypes stringTableTypes = new StringTableTypes(true);
            f51325l0 = stringTableTypes;
            stringTableTypes.x();
        }

        public static StringTableTypes B(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (StringTableTypes) f51326m0.a(inputStream, extensionRegistryLite);
        }

        public static StringTableTypes u() {
            return f51325l0;
        }

        private void x() {
            this.f51328g0 = Collections.emptyList();
            this.f51329h0 = Collections.emptyList();
        }

        public static Builder y() {
            return Builder.n();
        }

        public static Builder z(StringTableTypes stringTableTypes) {
            return y().h(stringTableTypes);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return y();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return z(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i7 = 0; i7 < this.f51328g0.size(); i7++) {
                codedOutputStream.d0(1, (MessageLite) this.f51328g0.get(i7));
            }
            if (v().size() > 0) {
                codedOutputStream.o0(42);
                codedOutputStream.o0(this.f51330i0);
            }
            for (int i8 = 0; i8 < this.f51329h0.size(); i8++) {
                codedOutputStream.b0(((Integer) this.f51329h0.get(i8)).intValue());
            }
            codedOutputStream.i0(this.f51327f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51326m0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51332k0;
            if (i7 != -1) {
                return i7;
            }
            int iS = 0;
            for (int i8 = 0; i8 < this.f51328g0.size(); i8++) {
                iS += CodedOutputStream.s(1, (MessageLite) this.f51328g0.get(i8));
            }
            int iP = 0;
            for (int i9 = 0; i9 < this.f51329h0.size(); i9++) {
                iP += CodedOutputStream.p(((Integer) this.f51329h0.get(i9)).intValue());
            }
            int iP2 = iS + iP;
            if (!v().isEmpty()) {
                iP2 = iP2 + 1 + CodedOutputStream.p(iP);
            }
            this.f51330i0 = iP;
            int size = iP2 + this.f51327f0.size();
            this.f51332k0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51331j0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            this.f51331j0 = (byte) 1;
            return true;
        }

        public List v() {
            return this.f51329h0;
        }

        public List w() {
            return this.f51328g0;
        }

        public static final class Record extends GeneratedMessageLite implements RecordOrBuilder {

            /* JADX INFO: renamed from: r0, reason: collision with root package name */
            private static final Record f51336r0;

            /* JADX INFO: renamed from: s0, reason: collision with root package name */
            public static Parser f51337s0 = new a();

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private final ByteString f51338f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f51339g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51340h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private int f51341i0;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private Object f51342j0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private Operation f51343k0;

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private List f51344l0;

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private int f51345m0;

            /* JADX INFO: renamed from: n0, reason: collision with root package name */
            private List f51346n0;

            /* JADX INFO: renamed from: o0, reason: collision with root package name */
            private int f51347o0;

            /* JADX INFO: renamed from: p0, reason: collision with root package name */
            private byte f51348p0;

            /* JADX INFO: renamed from: q0, reason: collision with root package name */
            private int f51349q0;

            public static final class Builder extends GeneratedMessageLite.Builder<Record, Builder> implements RecordOrBuilder {

                /* JADX INFO: renamed from: f0, reason: collision with root package name */
                private int f51350f0;

                /* JADX INFO: renamed from: h0, reason: collision with root package name */
                private int f51352h0;

                /* JADX INFO: renamed from: g0, reason: collision with root package name */
                private int f51351g0 = 1;

                /* JADX INFO: renamed from: i0, reason: collision with root package name */
                private Object f51353i0 = "";

                /* JADX INFO: renamed from: j0, reason: collision with root package name */
                private Operation f51354j0 = Operation.NONE;

                /* JADX INFO: renamed from: k0, reason: collision with root package name */
                private List f51355k0 = Collections.emptyList();

                /* JADX INFO: renamed from: l0, reason: collision with root package name */
                private List f51356l0 = Collections.emptyList();

                private Builder() {
                    q();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static Builder n() {
                    return new Builder();
                }

                private void o() {
                    if ((this.f51350f0 & 32) != 32) {
                        this.f51356l0 = new ArrayList(this.f51356l0);
                        this.f51350f0 |= 32;
                    }
                }

                private void p() {
                    if ((this.f51350f0 & 16) != 16) {
                        this.f51355k0 = new ArrayList(this.f51355k0);
                        this.f51350f0 |= 16;
                    }
                }

                private void q() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
                public Record build() {
                    Record recordL = l();
                    if (recordL.isInitialized()) {
                        return recordL;
                    }
                    throw AbstractMessageLite.Builder.e(recordL);
                }

                public Record l() {
                    Record record = new Record(this);
                    int i7 = this.f51350f0;
                    int i8 = (i7 & 1) != 1 ? 0 : 1;
                    record.f51340h0 = this.f51351g0;
                    if ((i7 & 2) == 2) {
                        i8 |= 2;
                    }
                    record.f51341i0 = this.f51352h0;
                    if ((i7 & 4) == 4) {
                        i8 |= 4;
                    }
                    record.f51342j0 = this.f51353i0;
                    if ((i7 & 8) == 8) {
                        i8 |= 8;
                    }
                    record.f51343k0 = this.f51354j0;
                    if ((this.f51350f0 & 16) == 16) {
                        this.f51355k0 = Collections.unmodifiableList(this.f51355k0);
                        this.f51350f0 &= -17;
                    }
                    record.f51344l0 = this.f51355k0;
                    if ((this.f51350f0 & 32) == 32) {
                        this.f51356l0 = Collections.unmodifiableList(this.f51356l0);
                        this.f51350f0 &= -33;
                    }
                    record.f51346n0 = this.f51356l0;
                    record.f51339g0 = i8;
                    return record;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Builder l() {
                    return n().h(l());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
                public Builder h(Record record) {
                    if (record == Record.A()) {
                        return this;
                    }
                    if (record.M()) {
                        v(record.D());
                    }
                    if (record.L()) {
                        u(record.C());
                    }
                    if (record.N()) {
                        this.f51350f0 |= 4;
                        this.f51353i0 = record.f51342j0;
                    }
                    if (record.K()) {
                        t(record.B());
                    }
                    if (!record.f51344l0.isEmpty()) {
                        if (this.f51355k0.isEmpty()) {
                            this.f51355k0 = record.f51344l0;
                            this.f51350f0 &= -17;
                        } else {
                            p();
                            this.f51355k0.addAll(record.f51344l0);
                        }
                    }
                    if (!record.f51346n0.isEmpty()) {
                        if (this.f51356l0.isEmpty()) {
                            this.f51356l0 = record.f51346n0;
                            this.f51350f0 &= -33;
                        } else {
                            o();
                            this.f51356l0.addAll(record.f51346n0);
                        }
                    }
                    i(g().c(record.f51338f0));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
                public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    Record record = null;
                    try {
                        try {
                            Record record2 = (Record) Record.f51337s0.d(codedInputStream, extensionRegistryLite);
                            if (record2 != null) {
                                h(record2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e7) {
                            Record record3 = (Record) e7.f();
                            try {
                                throw e7;
                            } catch (Throwable th) {
                                th = th;
                                record = record3;
                                if (record != null) {
                                    h(record);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (record != null) {
                            h(record);
                        }
                        throw th;
                    }
                }

                public Builder t(Operation operation) {
                    operation.getClass();
                    this.f51350f0 |= 8;
                    this.f51354j0 = operation;
                    return this;
                }

                public Builder u(int i7) {
                    this.f51350f0 |= 2;
                    this.f51352h0 = i7;
                    return this;
                }

                public Builder v(int i7) {
                    this.f51350f0 |= 1;
                    this.f51351g0 = i7;
                    return this;
                }
            }

            public enum Operation implements Internal.EnumLite {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);

                private static Internal.EnumLiteMap<Operation> internalValueMap = new a();
                private final int value;

                static class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Operation findValueByNumber(int i7) {
                        return Operation.a(i7);
                    }
                }

                Operation(int i7, int i8) {
                    this.value = i8;
                }

                public static Operation a(int i7) {
                    if (i7 == 0) {
                        return NONE;
                    }
                    if (i7 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i7 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }
            }

            static class a extends AbstractParser {
                a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Record d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new Record(codedInputStream, extensionRegistryLite);
                }
            }

            static {
                Record record = new Record(true);
                f51336r0 = record;
                record.O();
            }

            public static Record A() {
                return f51336r0;
            }

            private void O() {
                this.f51340h0 = 1;
                this.f51341i0 = 0;
                this.f51342j0 = "";
                this.f51343k0 = Operation.NONE;
                this.f51344l0 = Collections.emptyList();
                this.f51346n0 = Collections.emptyList();
            }

            public static Builder P() {
                return Builder.n();
            }

            public static Builder Q(Record record) {
                return P().h(record);
            }

            public Operation B() {
                return this.f51343k0;
            }

            public int C() {
                return this.f51341i0;
            }

            public int D() {
                return this.f51340h0;
            }

            public int E() {
                return this.f51346n0.size();
            }

            public List F() {
                return this.f51346n0;
            }

            public String G() {
                Object obj = this.f51342j0;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String strN = byteString.N();
                if (byteString.p()) {
                    this.f51342j0 = strN;
                }
                return strN;
            }

            public ByteString H() {
                Object obj = this.f51342j0;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringH = ByteString.h((String) obj);
                this.f51342j0 = byteStringH;
                return byteStringH;
            }

            public int I() {
                return this.f51344l0.size();
            }

            public List J() {
                return this.f51344l0;
            }

            public boolean K() {
                return (this.f51339g0 & 8) == 8;
            }

            public boolean L() {
                return (this.f51339g0 & 2) == 2;
            }

            public boolean M() {
                return (this.f51339g0 & 1) == 1;
            }

            public boolean N() {
                return (this.f51339g0 & 4) == 4;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return P();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return Q(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public void a(CodedOutputStream codedOutputStream) {
                getSerializedSize();
                if ((this.f51339g0 & 1) == 1) {
                    codedOutputStream.a0(1, this.f51340h0);
                }
                if ((this.f51339g0 & 2) == 2) {
                    codedOutputStream.a0(2, this.f51341i0);
                }
                if ((this.f51339g0 & 8) == 8) {
                    codedOutputStream.S(3, this.f51343k0.getNumber());
                }
                if (J().size() > 0) {
                    codedOutputStream.o0(34);
                    codedOutputStream.o0(this.f51345m0);
                }
                for (int i7 = 0; i7 < this.f51344l0.size(); i7++) {
                    codedOutputStream.b0(((Integer) this.f51344l0.get(i7)).intValue());
                }
                if (F().size() > 0) {
                    codedOutputStream.o0(42);
                    codedOutputStream.o0(this.f51347o0);
                }
                for (int i8 = 0; i8 < this.f51346n0.size(); i8++) {
                    codedOutputStream.b0(((Integer) this.f51346n0.get(i8)).intValue());
                }
                if ((this.f51339g0 & 4) == 4) {
                    codedOutputStream.O(6, H());
                }
                codedOutputStream.i0(this.f51338f0);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f51337s0;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i7 = this.f51349q0;
                if (i7 != -1) {
                    return i7;
                }
                int iO = (this.f51339g0 & 1) == 1 ? CodedOutputStream.o(1, this.f51340h0) : 0;
                if ((this.f51339g0 & 2) == 2) {
                    iO += CodedOutputStream.o(2, this.f51341i0);
                }
                if ((this.f51339g0 & 8) == 8) {
                    iO += CodedOutputStream.h(3, this.f51343k0.getNumber());
                }
                int iP = 0;
                for (int i8 = 0; i8 < this.f51344l0.size(); i8++) {
                    iP += CodedOutputStream.p(((Integer) this.f51344l0.get(i8)).intValue());
                }
                int iP2 = iO + iP;
                if (!J().isEmpty()) {
                    iP2 = iP2 + 1 + CodedOutputStream.p(iP);
                }
                this.f51345m0 = iP;
                int iP3 = 0;
                for (int i9 = 0; i9 < this.f51346n0.size(); i9++) {
                    iP3 += CodedOutputStream.p(((Integer) this.f51346n0.get(i9)).intValue());
                }
                int iD = iP2 + iP3;
                if (!F().isEmpty()) {
                    iD = iD + 1 + CodedOutputStream.p(iP3);
                }
                this.f51347o0 = iP3;
                if ((this.f51339g0 & 4) == 4) {
                    iD += CodedOutputStream.d(6, H());
                }
                int size = iD + this.f51338f0.size();
                this.f51349q0 = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b7 = this.f51348p0;
                if (b7 == 1) {
                    return true;
                }
                if (b7 == 0) {
                    return false;
                }
                this.f51348p0 = (byte) 1;
                return true;
            }

            private Record(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f51345m0 = -1;
                this.f51347o0 = -1;
                this.f51348p0 = (byte) -1;
                this.f51349q0 = -1;
                this.f51338f0 = builder.g();
            }

            private Record(boolean z6) {
                this.f51345m0 = -1;
                this.f51347o0 = -1;
                this.f51348p0 = (byte) -1;
                this.f51349q0 = -1;
                this.f51338f0 = ByteString.f51489b;
            }

            private Record(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.f51345m0 = -1;
                this.f51347o0 = -1;
                this.f51348p0 = (byte) -1;
                this.f51349q0 = -1;
                O();
                ByteString.Output outputD = ByteString.D();
                CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
                boolean z6 = false;
                int i7 = 0;
                while (!z6) {
                    try {
                        try {
                            int iK = codedInputStream.K();
                            if (iK != 0) {
                                if (iK == 8) {
                                    this.f51339g0 |= 1;
                                    this.f51340h0 = codedInputStream.s();
                                } else if (iK == 16) {
                                    this.f51339g0 |= 2;
                                    this.f51341i0 = codedInputStream.s();
                                } else if (iK == 24) {
                                    int iN = codedInputStream.n();
                                    Operation operationA = Operation.a(iN);
                                    if (operationA == null) {
                                        codedOutputStreamJ.o0(iK);
                                        codedOutputStreamJ.o0(iN);
                                    } else {
                                        this.f51339g0 |= 8;
                                        this.f51343k0 = operationA;
                                    }
                                } else if (iK == 32) {
                                    if ((i7 & 16) != 16) {
                                        this.f51344l0 = new ArrayList();
                                        i7 |= 16;
                                    }
                                    this.f51344l0.add(Integer.valueOf(codedInputStream.s()));
                                } else if (iK == 34) {
                                    int iJ = codedInputStream.j(codedInputStream.A());
                                    if ((i7 & 16) != 16 && codedInputStream.e() > 0) {
                                        this.f51344l0 = new ArrayList();
                                        i7 |= 16;
                                    }
                                    while (codedInputStream.e() > 0) {
                                        this.f51344l0.add(Integer.valueOf(codedInputStream.s()));
                                    }
                                    codedInputStream.i(iJ);
                                } else if (iK == 40) {
                                    if ((i7 & 32) != 32) {
                                        this.f51346n0 = new ArrayList();
                                        i7 |= 32;
                                    }
                                    this.f51346n0.add(Integer.valueOf(codedInputStream.s()));
                                } else if (iK == 42) {
                                    int iJ2 = codedInputStream.j(codedInputStream.A());
                                    if ((i7 & 32) != 32 && codedInputStream.e() > 0) {
                                        this.f51346n0 = new ArrayList();
                                        i7 |= 32;
                                    }
                                    while (codedInputStream.e() > 0) {
                                        this.f51346n0.add(Integer.valueOf(codedInputStream.s()));
                                    }
                                    codedInputStream.i(iJ2);
                                } else if (iK != 50) {
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    }
                                } else {
                                    ByteString byteStringL = codedInputStream.l();
                                    this.f51339g0 |= 4;
                                    this.f51342j0 = byteStringL;
                                }
                            }
                            z6 = true;
                        } catch (Throwable th) {
                            if ((i7 & 16) == 16) {
                                this.f51344l0 = Collections.unmodifiableList(this.f51344l0);
                            }
                            if ((i7 & 32) == 32) {
                                this.f51346n0 = Collections.unmodifiableList(this.f51346n0);
                            }
                            try {
                                codedOutputStreamJ.I();
                            } catch (IOException unused) {
                            } finally {
                                this.f51338f0 = outputD.l();
                            }
                            k();
                            throw th;
                        }
                    } catch (InvalidProtocolBufferException e7) {
                        throw e7.n(this);
                    } catch (IOException e8) {
                        throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                    }
                }
                if ((i7 & 16) == 16) {
                    this.f51344l0 = Collections.unmodifiableList(this.f51344l0);
                }
                if ((i7 & 32) == 32) {
                    this.f51346n0 = Collections.unmodifiableList(this.f51346n0);
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused2) {
                } finally {
                    this.f51338f0 = outputD.l();
                }
                k();
            }
        }

        private StringTableTypes(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f51330i0 = -1;
            this.f51331j0 = (byte) -1;
            this.f51332k0 = -1;
            this.f51327f0 = builder.g();
        }

        private StringTableTypes(boolean z6) {
            this.f51330i0 = -1;
            this.f51331j0 = (byte) -1;
            this.f51332k0 = -1;
            this.f51327f0 = ByteString.f51489b;
        }

        private StringTableTypes(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51330i0 = -1;
            this.f51331j0 = (byte) -1;
            this.f51332k0 = -1;
            x();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            int i7 = 0;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 10) {
                                if ((i7 & 1) != 1) {
                                    this.f51328g0 = new ArrayList();
                                    i7 |= 1;
                                }
                                this.f51328g0.add(codedInputStream.u(Record.f51337s0, extensionRegistryLite));
                            } else if (iK == 40) {
                                if ((i7 & 2) != 2) {
                                    this.f51329h0 = new ArrayList();
                                    i7 |= 2;
                                }
                                this.f51329h0.add(Integer.valueOf(codedInputStream.s()));
                            } else if (iK != 42) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                int iJ = codedInputStream.j(codedInputStream.A());
                                if ((i7 & 2) != 2 && codedInputStream.e() > 0) {
                                    this.f51329h0 = new ArrayList();
                                    i7 |= 2;
                                }
                                while (codedInputStream.e() > 0) {
                                    this.f51329h0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ);
                            }
                        }
                        z6 = true;
                    } catch (InvalidProtocolBufferException e7) {
                        throw e7.n(this);
                    } catch (IOException e8) {
                        throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                    }
                } catch (Throwable th) {
                    if ((i7 & 1) == 1) {
                        this.f51328g0 = Collections.unmodifiableList(this.f51328g0);
                    }
                    if ((i7 & 2) == 2) {
                        this.f51329h0 = Collections.unmodifiableList(this.f51329h0);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f51327f0 = outputD.l();
                    }
                    k();
                    throw th;
                }
            }
            if ((i7 & 1) == 1) {
                this.f51328g0 = Collections.unmodifiableList(this.f51328g0);
            }
            if ((i7 & 2) == 2) {
                this.f51329h0 = Collections.unmodifiableList(this.f51329h0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51327f0 = outputD.l();
            }
            k();
        }
    }

    public interface StringTableTypesOrBuilder extends MessageLiteOrBuilder {
    }

    static {
        ProtoBuf.Constructor constructorF = ProtoBuf.Constructor.F();
        JvmMethodSignature jvmMethodSignatureT = JvmMethodSignature.t();
        JvmMethodSignature jvmMethodSignatureT2 = JvmMethodSignature.t();
        WireFormat.FieldType fieldType = WireFormat.FieldType.MESSAGE;
        f51272a = GeneratedMessageLite.m(constructorF, jvmMethodSignatureT, jvmMethodSignatureT2, null, 100, fieldType, JvmMethodSignature.class);
        f51273b = GeneratedMessageLite.m(ProtoBuf.Function.Y(), JvmMethodSignature.t(), JvmMethodSignature.t(), null, 100, fieldType, JvmMethodSignature.class);
        ProtoBuf.Function functionY = ProtoBuf.Function.Y();
        WireFormat.FieldType fieldType2 = WireFormat.FieldType.INT32;
        f51274c = GeneratedMessageLite.m(functionY, 0, null, null, 101, fieldType2, Integer.class);
        f51275d = GeneratedMessageLite.m(ProtoBuf.Property.W(), JvmPropertySignature.w(), JvmPropertySignature.w(), null, 100, fieldType, JvmPropertySignature.class);
        f51276e = GeneratedMessageLite.m(ProtoBuf.Property.W(), 0, null, null, 101, fieldType2, Integer.class);
        f51277f = GeneratedMessageLite.l(ProtoBuf.Type.V(), ProtoBuf.Annotation.x(), null, 100, fieldType, false, ProtoBuf.Annotation.class);
        f51278g = GeneratedMessageLite.m(ProtoBuf.Type.V(), Boolean.FALSE, null, null, 101, WireFormat.FieldType.BOOL, Boolean.class);
        f51279h = GeneratedMessageLite.l(ProtoBuf.TypeParameter.I(), ProtoBuf.Annotation.x(), null, 100, fieldType, false, ProtoBuf.Annotation.class);
        f51280i = GeneratedMessageLite.m(ProtoBuf.Class.w0(), 0, null, null, 101, fieldType2, Integer.class);
        f51281j = GeneratedMessageLite.l(ProtoBuf.Class.w0(), ProtoBuf.Property.W(), null, 102, fieldType, false, ProtoBuf.Property.class);
        f51282k = GeneratedMessageLite.m(ProtoBuf.Class.w0(), 0, null, null, 103, fieldType2, Integer.class);
        f51283l = GeneratedMessageLite.m(ProtoBuf.Class.w0(), 0, null, null, 104, fieldType2, Integer.class);
        f51284m = GeneratedMessageLite.m(ProtoBuf.Package.I(), 0, null, null, 101, fieldType2, Integer.class);
        f51285n = GeneratedMessageLite.l(ProtoBuf.Package.I(), ProtoBuf.Property.W(), null, 102, fieldType, false, ProtoBuf.Property.class);
    }

    public static void a(ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.a(f51272a);
        extensionRegistryLite.a(f51273b);
        extensionRegistryLite.a(f51274c);
        extensionRegistryLite.a(f51275d);
        extensionRegistryLite.a(f51276e);
        extensionRegistryLite.a(f51277f);
        extensionRegistryLite.a(f51278g);
        extensionRegistryLite.a(f51279h);
        extensionRegistryLite.a(f51280i);
        extensionRegistryLite.a(f51281j);
        extensionRegistryLite.a(f51282k);
        extensionRegistryLite.a(f51283l);
        extensionRegistryLite.a(f51284m);
        extensionRegistryLite.a(f51285n);
    }

    public static final class JvmFieldSignature extends GeneratedMessageLite implements JvmFieldSignatureOrBuilder {

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private static final JvmFieldSignature f51286l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public static Parser f51287m0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f51288f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f51289g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f51290h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51291i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private byte f51292j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f51293k0;

        public static final class Builder extends GeneratedMessageLite.Builder<JvmFieldSignature, Builder> implements JvmFieldSignatureOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f51294f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f51295g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51296h0;

            private Builder() {
                o();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public JvmFieldSignature build() {
                JvmFieldSignature jvmFieldSignatureL = l();
                if (jvmFieldSignatureL.isInitialized()) {
                    return jvmFieldSignatureL;
                }
                throw AbstractMessageLite.Builder.e(jvmFieldSignatureL);
            }

            public JvmFieldSignature l() {
                JvmFieldSignature jvmFieldSignature = new JvmFieldSignature(this);
                int i7 = this.f51294f0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                jvmFieldSignature.f51290h0 = this.f51295g0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                jvmFieldSignature.f51291i0 = this.f51296h0;
                jvmFieldSignature.f51289g0 = i8;
                return jvmFieldSignature;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public Builder h(JvmFieldSignature jvmFieldSignature) {
                if (jvmFieldSignature == JvmFieldSignature.t()) {
                    return this;
                }
                if (jvmFieldSignature.x()) {
                    s(jvmFieldSignature.v());
                }
                if (jvmFieldSignature.w()) {
                    r(jvmFieldSignature.u());
                }
                i(g().c(jvmFieldSignature.f51288f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                JvmFieldSignature jvmFieldSignature = null;
                try {
                    try {
                        JvmFieldSignature jvmFieldSignature2 = (JvmFieldSignature) JvmFieldSignature.f51287m0.d(codedInputStream, extensionRegistryLite);
                        if (jvmFieldSignature2 != null) {
                            h(jvmFieldSignature2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        JvmFieldSignature jvmFieldSignature3 = (JvmFieldSignature) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            jvmFieldSignature = jvmFieldSignature3;
                            if (jvmFieldSignature != null) {
                                h(jvmFieldSignature);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (jvmFieldSignature != null) {
                        h(jvmFieldSignature);
                    }
                    throw th;
                }
            }

            public Builder r(int i7) {
                this.f51294f0 |= 2;
                this.f51296h0 = i7;
                return this;
            }

            public Builder s(int i7) {
                this.f51294f0 |= 1;
                this.f51295g0 = i7;
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmFieldSignature d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new JvmFieldSignature(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            JvmFieldSignature jvmFieldSignature = new JvmFieldSignature(true);
            f51286l0 = jvmFieldSignature;
            jvmFieldSignature.y();
        }

        public static Builder A(JvmFieldSignature jvmFieldSignature) {
            return z().h(jvmFieldSignature);
        }

        public static JvmFieldSignature t() {
            return f51286l0;
        }

        private void y() {
            this.f51290h0 = 0;
            this.f51291i0 = 0;
        }

        public static Builder z() {
            return Builder.n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return z();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return A(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f51289g0 & 1) == 1) {
                codedOutputStream.a0(1, this.f51290h0);
            }
            if ((this.f51289g0 & 2) == 2) {
                codedOutputStream.a0(2, this.f51291i0);
            }
            codedOutputStream.i0(this.f51288f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51287m0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51293k0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f51289g0 & 1) == 1 ? CodedOutputStream.o(1, this.f51290h0) : 0;
            if ((this.f51289g0 & 2) == 2) {
                iO += CodedOutputStream.o(2, this.f51291i0);
            }
            int size = iO + this.f51288f0.size();
            this.f51293k0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51292j0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            this.f51292j0 = (byte) 1;
            return true;
        }

        public int u() {
            return this.f51291i0;
        }

        public int v() {
            return this.f51290h0;
        }

        public boolean w() {
            return (this.f51289g0 & 2) == 2;
        }

        public boolean x() {
            return (this.f51289g0 & 1) == 1;
        }

        private JvmFieldSignature(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f51292j0 = (byte) -1;
            this.f51293k0 = -1;
            this.f51288f0 = builder.g();
        }

        private JvmFieldSignature(boolean z6) {
            this.f51292j0 = (byte) -1;
            this.f51293k0 = -1;
            this.f51288f0 = ByteString.f51489b;
        }

        private JvmFieldSignature(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51292j0 = (byte) -1;
            this.f51293k0 = -1;
            y();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f51289g0 |= 1;
                                this.f51290h0 = codedInputStream.s();
                            } else if (iK != 16) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                this.f51289g0 |= 2;
                                this.f51291i0 = codedInputStream.s();
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f51288f0 = outputD.l();
                        }
                        k();
                        throw th;
                    }
                } catch (InvalidProtocolBufferException e7) {
                    throw e7.n(this);
                } catch (IOException e8) {
                    throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                }
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51288f0 = outputD.l();
            }
            k();
        }
    }

    public static final class JvmMethodSignature extends GeneratedMessageLite implements JvmMethodSignatureOrBuilder {

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private static final JvmMethodSignature f51297l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public static Parser f51298m0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f51299f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f51300g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f51301h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51302i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private byte f51303j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f51304k0;

        public static final class Builder extends GeneratedMessageLite.Builder<JvmMethodSignature, Builder> implements JvmMethodSignatureOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f51305f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f51306g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51307h0;

            private Builder() {
                o();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public JvmMethodSignature build() {
                JvmMethodSignature jvmMethodSignatureL = l();
                if (jvmMethodSignatureL.isInitialized()) {
                    return jvmMethodSignatureL;
                }
                throw AbstractMessageLite.Builder.e(jvmMethodSignatureL);
            }

            public JvmMethodSignature l() {
                JvmMethodSignature jvmMethodSignature = new JvmMethodSignature(this);
                int i7 = this.f51305f0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                jvmMethodSignature.f51301h0 = this.f51306g0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                jvmMethodSignature.f51302i0 = this.f51307h0;
                jvmMethodSignature.f51300g0 = i8;
                return jvmMethodSignature;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public Builder h(JvmMethodSignature jvmMethodSignature) {
                if (jvmMethodSignature == JvmMethodSignature.t()) {
                    return this;
                }
                if (jvmMethodSignature.x()) {
                    s(jvmMethodSignature.v());
                }
                if (jvmMethodSignature.w()) {
                    r(jvmMethodSignature.u());
                }
                i(g().c(jvmMethodSignature.f51299f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                JvmMethodSignature jvmMethodSignature = null;
                try {
                    try {
                        JvmMethodSignature jvmMethodSignature2 = (JvmMethodSignature) JvmMethodSignature.f51298m0.d(codedInputStream, extensionRegistryLite);
                        if (jvmMethodSignature2 != null) {
                            h(jvmMethodSignature2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        JvmMethodSignature jvmMethodSignature3 = (JvmMethodSignature) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            jvmMethodSignature = jvmMethodSignature3;
                            if (jvmMethodSignature != null) {
                                h(jvmMethodSignature);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (jvmMethodSignature != null) {
                        h(jvmMethodSignature);
                    }
                    throw th;
                }
            }

            public Builder r(int i7) {
                this.f51305f0 |= 2;
                this.f51307h0 = i7;
                return this;
            }

            public Builder s(int i7) {
                this.f51305f0 |= 1;
                this.f51306g0 = i7;
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmMethodSignature d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new JvmMethodSignature(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            JvmMethodSignature jvmMethodSignature = new JvmMethodSignature(true);
            f51297l0 = jvmMethodSignature;
            jvmMethodSignature.y();
        }

        public static Builder A(JvmMethodSignature jvmMethodSignature) {
            return z().h(jvmMethodSignature);
        }

        public static JvmMethodSignature t() {
            return f51297l0;
        }

        private void y() {
            this.f51301h0 = 0;
            this.f51302i0 = 0;
        }

        public static Builder z() {
            return Builder.n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return z();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return A(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f51300g0 & 1) == 1) {
                codedOutputStream.a0(1, this.f51301h0);
            }
            if ((this.f51300g0 & 2) == 2) {
                codedOutputStream.a0(2, this.f51302i0);
            }
            codedOutputStream.i0(this.f51299f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51298m0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51304k0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f51300g0 & 1) == 1 ? CodedOutputStream.o(1, this.f51301h0) : 0;
            if ((this.f51300g0 & 2) == 2) {
                iO += CodedOutputStream.o(2, this.f51302i0);
            }
            int size = iO + this.f51299f0.size();
            this.f51304k0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51303j0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            this.f51303j0 = (byte) 1;
            return true;
        }

        public int u() {
            return this.f51302i0;
        }

        public int v() {
            return this.f51301h0;
        }

        public boolean w() {
            return (this.f51300g0 & 2) == 2;
        }

        public boolean x() {
            return (this.f51300g0 & 1) == 1;
        }

        private JvmMethodSignature(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f51303j0 = (byte) -1;
            this.f51304k0 = -1;
            this.f51299f0 = builder.g();
        }

        private JvmMethodSignature(boolean z6) {
            this.f51303j0 = (byte) -1;
            this.f51304k0 = -1;
            this.f51299f0 = ByteString.f51489b;
        }

        private JvmMethodSignature(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51303j0 = (byte) -1;
            this.f51304k0 = -1;
            y();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f51300g0 |= 1;
                                this.f51301h0 = codedInputStream.s();
                            } else if (iK != 16) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                this.f51300g0 |= 2;
                                this.f51302i0 = codedInputStream.s();
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f51299f0 = outputD.l();
                        }
                        k();
                        throw th;
                    }
                } catch (InvalidProtocolBufferException e7) {
                    throw e7.n(this);
                } catch (IOException e8) {
                    throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                }
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51299f0 = outputD.l();
            }
            k();
        }
    }

    public static final class JvmPropertySignature extends GeneratedMessageLite implements JvmPropertySignatureOrBuilder {

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private static final JvmPropertySignature f51308o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public static Parser f51309p0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f51310f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f51311g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private JvmFieldSignature f51312h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private JvmMethodSignature f51313i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private JvmMethodSignature f51314j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private JvmMethodSignature f51315k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private JvmMethodSignature f51316l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private byte f51317m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private int f51318n0;

        public static final class Builder extends GeneratedMessageLite.Builder<JvmPropertySignature, Builder> implements JvmPropertySignatureOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f51319f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private JvmFieldSignature f51320g0 = JvmFieldSignature.t();

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private JvmMethodSignature f51321h0 = JvmMethodSignature.t();

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private JvmMethodSignature f51322i0 = JvmMethodSignature.t();

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private JvmMethodSignature f51323j0 = JvmMethodSignature.t();

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private JvmMethodSignature f51324k0 = JvmMethodSignature.t();

            private Builder() {
                o();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public JvmPropertySignature build() {
                JvmPropertySignature jvmPropertySignatureL = l();
                if (jvmPropertySignatureL.isInitialized()) {
                    return jvmPropertySignatureL;
                }
                throw AbstractMessageLite.Builder.e(jvmPropertySignatureL);
            }

            public JvmPropertySignature l() {
                JvmPropertySignature jvmPropertySignature = new JvmPropertySignature(this);
                int i7 = this.f51319f0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                jvmPropertySignature.f51312h0 = this.f51320g0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                jvmPropertySignature.f51313i0 = this.f51321h0;
                if ((i7 & 4) == 4) {
                    i8 |= 4;
                }
                jvmPropertySignature.f51314j0 = this.f51322i0;
                if ((i7 & 8) == 8) {
                    i8 |= 8;
                }
                jvmPropertySignature.f51315k0 = this.f51323j0;
                if ((i7 & 16) == 16) {
                    i8 |= 16;
                }
                jvmPropertySignature.f51316l0 = this.f51324k0;
                jvmPropertySignature.f51311g0 = i8;
                return jvmPropertySignature;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            public Builder p(JvmMethodSignature jvmMethodSignature) {
                if ((this.f51319f0 & 16) != 16 || this.f51324k0 == JvmMethodSignature.t()) {
                    this.f51324k0 = jvmMethodSignature;
                } else {
                    this.f51324k0 = JvmMethodSignature.A(this.f51324k0).h(jvmMethodSignature).l();
                }
                this.f51319f0 |= 16;
                return this;
            }

            public Builder q(JvmFieldSignature jvmFieldSignature) {
                if ((this.f51319f0 & 1) != 1 || this.f51320g0 == JvmFieldSignature.t()) {
                    this.f51320g0 = jvmFieldSignature;
                } else {
                    this.f51320g0 = JvmFieldSignature.A(this.f51320g0).h(jvmFieldSignature).l();
                }
                this.f51319f0 |= 1;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder h(JvmPropertySignature jvmPropertySignature) {
                if (jvmPropertySignature == JvmPropertySignature.w()) {
                    return this;
                }
                if (jvmPropertySignature.D()) {
                    q(jvmPropertySignature.y());
                }
                if (jvmPropertySignature.G()) {
                    v(jvmPropertySignature.B());
                }
                if (jvmPropertySignature.E()) {
                    t(jvmPropertySignature.z());
                }
                if (jvmPropertySignature.F()) {
                    u(jvmPropertySignature.A());
                }
                if (jvmPropertySignature.C()) {
                    p(jvmPropertySignature.x());
                }
                i(g().c(jvmPropertySignature.f51310f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                JvmPropertySignature jvmPropertySignature = null;
                try {
                    try {
                        JvmPropertySignature jvmPropertySignature2 = (JvmPropertySignature) JvmPropertySignature.f51309p0.d(codedInputStream, extensionRegistryLite);
                        if (jvmPropertySignature2 != null) {
                            h(jvmPropertySignature2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        JvmPropertySignature jvmPropertySignature3 = (JvmPropertySignature) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            jvmPropertySignature = jvmPropertySignature3;
                            if (jvmPropertySignature != null) {
                                h(jvmPropertySignature);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (jvmPropertySignature != null) {
                        h(jvmPropertySignature);
                    }
                    throw th;
                }
            }

            public Builder t(JvmMethodSignature jvmMethodSignature) {
                if ((this.f51319f0 & 4) != 4 || this.f51322i0 == JvmMethodSignature.t()) {
                    this.f51322i0 = jvmMethodSignature;
                } else {
                    this.f51322i0 = JvmMethodSignature.A(this.f51322i0).h(jvmMethodSignature).l();
                }
                this.f51319f0 |= 4;
                return this;
            }

            public Builder u(JvmMethodSignature jvmMethodSignature) {
                if ((this.f51319f0 & 8) != 8 || this.f51323j0 == JvmMethodSignature.t()) {
                    this.f51323j0 = jvmMethodSignature;
                } else {
                    this.f51323j0 = JvmMethodSignature.A(this.f51323j0).h(jvmMethodSignature).l();
                }
                this.f51319f0 |= 8;
                return this;
            }

            public Builder v(JvmMethodSignature jvmMethodSignature) {
                if ((this.f51319f0 & 2) != 2 || this.f51321h0 == JvmMethodSignature.t()) {
                    this.f51321h0 = jvmMethodSignature;
                } else {
                    this.f51321h0 = JvmMethodSignature.A(this.f51321h0).h(jvmMethodSignature).l();
                }
                this.f51319f0 |= 2;
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmPropertySignature d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new JvmPropertySignature(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            JvmPropertySignature jvmPropertySignature = new JvmPropertySignature(true);
            f51308o0 = jvmPropertySignature;
            jvmPropertySignature.H();
        }

        private void H() {
            this.f51312h0 = JvmFieldSignature.t();
            this.f51313i0 = JvmMethodSignature.t();
            this.f51314j0 = JvmMethodSignature.t();
            this.f51315k0 = JvmMethodSignature.t();
            this.f51316l0 = JvmMethodSignature.t();
        }

        public static Builder I() {
            return Builder.n();
        }

        public static Builder J(JvmPropertySignature jvmPropertySignature) {
            return I().h(jvmPropertySignature);
        }

        public static JvmPropertySignature w() {
            return f51308o0;
        }

        public JvmMethodSignature A() {
            return this.f51315k0;
        }

        public JvmMethodSignature B() {
            return this.f51313i0;
        }

        public boolean C() {
            return (this.f51311g0 & 16) == 16;
        }

        public boolean D() {
            return (this.f51311g0 & 1) == 1;
        }

        public boolean E() {
            return (this.f51311g0 & 4) == 4;
        }

        public boolean F() {
            return (this.f51311g0 & 8) == 8;
        }

        public boolean G() {
            return (this.f51311g0 & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return I();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return J(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f51311g0 & 1) == 1) {
                codedOutputStream.d0(1, this.f51312h0);
            }
            if ((this.f51311g0 & 2) == 2) {
                codedOutputStream.d0(2, this.f51313i0);
            }
            if ((this.f51311g0 & 4) == 4) {
                codedOutputStream.d0(3, this.f51314j0);
            }
            if ((this.f51311g0 & 8) == 8) {
                codedOutputStream.d0(4, this.f51315k0);
            }
            if ((this.f51311g0 & 16) == 16) {
                codedOutputStream.d0(5, this.f51316l0);
            }
            codedOutputStream.i0(this.f51310f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51309p0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51318n0;
            if (i7 != -1) {
                return i7;
            }
            int iS = (this.f51311g0 & 1) == 1 ? CodedOutputStream.s(1, this.f51312h0) : 0;
            if ((this.f51311g0 & 2) == 2) {
                iS += CodedOutputStream.s(2, this.f51313i0);
            }
            if ((this.f51311g0 & 4) == 4) {
                iS += CodedOutputStream.s(3, this.f51314j0);
            }
            if ((this.f51311g0 & 8) == 8) {
                iS += CodedOutputStream.s(4, this.f51315k0);
            }
            if ((this.f51311g0 & 16) == 16) {
                iS += CodedOutputStream.s(5, this.f51316l0);
            }
            int size = iS + this.f51310f0.size();
            this.f51318n0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51317m0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            this.f51317m0 = (byte) 1;
            return true;
        }

        public JvmMethodSignature x() {
            return this.f51316l0;
        }

        public JvmFieldSignature y() {
            return this.f51312h0;
        }

        public JvmMethodSignature z() {
            return this.f51314j0;
        }

        private JvmPropertySignature(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f51317m0 = (byte) -1;
            this.f51318n0 = -1;
            this.f51310f0 = builder.g();
        }

        private JvmPropertySignature(boolean z6) {
            this.f51317m0 = (byte) -1;
            this.f51318n0 = -1;
            this.f51310f0 = ByteString.f51489b;
        }

        private JvmPropertySignature(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51317m0 = (byte) -1;
            this.f51318n0 = -1;
            H();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 10) {
                                JvmFieldSignature.Builder builder = (this.f51311g0 & 1) == 1 ? this.f51312h0.toBuilder() : null;
                                JvmFieldSignature jvmFieldSignature = (JvmFieldSignature) codedInputStream.u(JvmFieldSignature.f51287m0, extensionRegistryLite);
                                this.f51312h0 = jvmFieldSignature;
                                if (builder != null) {
                                    builder.h(jvmFieldSignature);
                                    this.f51312h0 = builder.l();
                                }
                                this.f51311g0 |= 1;
                            } else if (iK == 18) {
                                JvmMethodSignature.Builder builder2 = (this.f51311g0 & 2) == 2 ? this.f51313i0.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature = (JvmMethodSignature) codedInputStream.u(JvmMethodSignature.f51298m0, extensionRegistryLite);
                                this.f51313i0 = jvmMethodSignature;
                                if (builder2 != null) {
                                    builder2.h(jvmMethodSignature);
                                    this.f51313i0 = builder2.l();
                                }
                                this.f51311g0 |= 2;
                            } else if (iK == 26) {
                                JvmMethodSignature.Builder builder3 = (this.f51311g0 & 4) == 4 ? this.f51314j0.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature2 = (JvmMethodSignature) codedInputStream.u(JvmMethodSignature.f51298m0, extensionRegistryLite);
                                this.f51314j0 = jvmMethodSignature2;
                                if (builder3 != null) {
                                    builder3.h(jvmMethodSignature2);
                                    this.f51314j0 = builder3.l();
                                }
                                this.f51311g0 |= 4;
                            } else if (iK == 34) {
                                JvmMethodSignature.Builder builder4 = (this.f51311g0 & 8) == 8 ? this.f51315k0.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature3 = (JvmMethodSignature) codedInputStream.u(JvmMethodSignature.f51298m0, extensionRegistryLite);
                                this.f51315k0 = jvmMethodSignature3;
                                if (builder4 != null) {
                                    builder4.h(jvmMethodSignature3);
                                    this.f51315k0 = builder4.l();
                                }
                                this.f51311g0 |= 8;
                            } else if (iK != 42) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                JvmMethodSignature.Builder builder5 = (this.f51311g0 & 16) == 16 ? this.f51316l0.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature4 = (JvmMethodSignature) codedInputStream.u(JvmMethodSignature.f51298m0, extensionRegistryLite);
                                this.f51316l0 = jvmMethodSignature4;
                                if (builder5 != null) {
                                    builder5.h(jvmMethodSignature4);
                                    this.f51316l0 = builder5.l();
                                }
                                this.f51311g0 |= 16;
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f51310f0 = outputD.l();
                        }
                        k();
                        throw th;
                    }
                } catch (InvalidProtocolBufferException e7) {
                    throw e7.n(this);
                } catch (IOException e8) {
                    throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                }
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51310f0 = outputD.l();
            }
            k();
        }
    }
}
