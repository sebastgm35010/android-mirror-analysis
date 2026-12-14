package kotlin.reflect.jvm.internal.impl.metadata;

import androidx.mediarouter.media.MediaRouter;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ProtocolStringList;

/* JADX INFO: loaded from: classes7.dex */
public final class ProtoBuf {

    public interface AnnotationOrBuilder extends MessageLiteOrBuilder {
    }

    public interface ClassOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface ConstructorOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface ContractOrBuilder extends MessageLiteOrBuilder {
    }

    public interface EffectOrBuilder extends MessageLiteOrBuilder {
    }

    public interface EnumEntryOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface ExpressionOrBuilder extends MessageLiteOrBuilder {
    }

    public interface FunctionOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public enum MemberKind implements Internal.EnumLite {
        DECLARATION(0, 0),
        FAKE_OVERRIDE(1, 1),
        DELEGATION(2, 2),
        SYNTHESIZED(3, 3);

        private static Internal.EnumLiteMap<MemberKind> internalValueMap = new a();
        private final int value;

        static class a implements Internal.EnumLiteMap {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MemberKind findValueByNumber(int i7) {
                return MemberKind.a(i7);
            }
        }

        MemberKind(int i7, int i8) {
            this.value = i8;
        }

        public static MemberKind a(int i7) {
            if (i7 == 0) {
                return DECLARATION;
            }
            if (i7 == 1) {
                return FAKE_OVERRIDE;
            }
            if (i7 == 2) {
                return DELEGATION;
            }
            if (i7 != 3) {
                return null;
            }
            return SYNTHESIZED;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }
    }

    public enum Modality implements Internal.EnumLite {
        FINAL(0, 0),
        OPEN(1, 1),
        ABSTRACT(2, 2),
        SEALED(3, 3);

        private static Internal.EnumLiteMap<Modality> internalValueMap = new a();
        private final int value;

        static class a implements Internal.EnumLiteMap {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Modality findValueByNumber(int i7) {
                return Modality.a(i7);
            }
        }

        Modality(int i7, int i8) {
            this.value = i8;
        }

        public static Modality a(int i7) {
            if (i7 == 0) {
                return FINAL;
            }
            if (i7 == 1) {
                return OPEN;
            }
            if (i7 == 2) {
                return ABSTRACT;
            }
            if (i7 != 3) {
                return null;
            }
            return SEALED;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }
    }

    public interface PackageFragmentOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface PackageOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface PropertyOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final class QualifiedNameTable extends GeneratedMessageLite implements QualifiedNameTableOrBuilder {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private static final QualifiedNameTable f51036j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public static Parser f51037k0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f51038f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private List f51039g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private byte f51040h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51041i0;

        public static final class Builder extends GeneratedMessageLite.Builder<QualifiedNameTable, Builder> implements QualifiedNameTableOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f51042f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private List f51043g0 = Collections.emptyList();

            private Builder() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
                if ((this.f51042f0 & 1) != 1) {
                    this.f51043g0 = new ArrayList(this.f51043g0);
                    this.f51042f0 |= 1;
                }
            }

            private void p() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public QualifiedNameTable build() {
                QualifiedNameTable qualifiedNameTableL = l();
                if (qualifiedNameTableL.isInitialized()) {
                    return qualifiedNameTableL;
                }
                throw AbstractMessageLite.Builder.e(qualifiedNameTableL);
            }

            public QualifiedNameTable l() {
                QualifiedNameTable qualifiedNameTable = new QualifiedNameTable(this);
                if ((this.f51042f0 & 1) == 1) {
                    this.f51043g0 = Collections.unmodifiableList(this.f51043g0);
                    this.f51042f0 &= -2;
                }
                qualifiedNameTable.f51039g0 = this.f51043g0;
                return qualifiedNameTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder h(QualifiedNameTable qualifiedNameTable) {
                if (qualifiedNameTable == QualifiedNameTable.s()) {
                    return this;
                }
                if (!qualifiedNameTable.f51039g0.isEmpty()) {
                    if (this.f51043g0.isEmpty()) {
                        this.f51043g0 = qualifiedNameTable.f51039g0;
                        this.f51042f0 &= -2;
                    } else {
                        o();
                        this.f51043g0.addAll(qualifiedNameTable.f51039g0);
                    }
                }
                i(g().c(qualifiedNameTable.f51038f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                QualifiedNameTable qualifiedNameTable = null;
                try {
                    try {
                        QualifiedNameTable qualifiedNameTable2 = (QualifiedNameTable) QualifiedNameTable.f51037k0.d(codedInputStream, extensionRegistryLite);
                        if (qualifiedNameTable2 != null) {
                            h(qualifiedNameTable2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        QualifiedNameTable qualifiedNameTable3 = (QualifiedNameTable) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            qualifiedNameTable = qualifiedNameTable3;
                            if (qualifiedNameTable != null) {
                                h(qualifiedNameTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (qualifiedNameTable != null) {
                        h(qualifiedNameTable);
                    }
                    throw th;
                }
            }
        }

        public interface QualifiedNameOrBuilder extends MessageLiteOrBuilder {
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public QualifiedNameTable d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new QualifiedNameTable(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            QualifiedNameTable qualifiedNameTable = new QualifiedNameTable(true);
            f51036j0 = qualifiedNameTable;
            qualifiedNameTable.v();
        }

        public static QualifiedNameTable s() {
            return f51036j0;
        }

        private void v() {
            this.f51039g0 = Collections.emptyList();
        }

        public static Builder w() {
            return Builder.n();
        }

        public static Builder x(QualifiedNameTable qualifiedNameTable) {
            return w().h(qualifiedNameTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i7 = 0; i7 < this.f51039g0.size(); i7++) {
                codedOutputStream.d0(1, (MessageLite) this.f51039g0.get(i7));
            }
            codedOutputStream.i0(this.f51038f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51037k0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51041i0;
            if (i7 != -1) {
                return i7;
            }
            int iS = 0;
            for (int i8 = 0; i8 < this.f51039g0.size(); i8++) {
                iS += CodedOutputStream.s(1, (MessageLite) this.f51039g0.get(i8));
            }
            int size = iS + this.f51038f0.size();
            this.f51041i0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51040h0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            for (int i7 = 0; i7 < u(); i7++) {
                if (!t(i7).isInitialized()) {
                    this.f51040h0 = (byte) 0;
                    return false;
                }
            }
            this.f51040h0 = (byte) 1;
            return true;
        }

        public QualifiedName t(int i7) {
            return (QualifiedName) this.f51039g0.get(i7);
        }

        public int u() {
            return this.f51039g0.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return w();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return x(this);
        }

        public static final class QualifiedName extends GeneratedMessageLite implements QualifiedNameOrBuilder {

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private static final QualifiedName f51044m0;

            /* JADX INFO: renamed from: n0, reason: collision with root package name */
            public static Parser f51045n0 = new a();

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private final ByteString f51046f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f51047g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51048h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private int f51049i0;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private Kind f51050j0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private byte f51051k0;

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private int f51052l0;

            public static final class Builder extends GeneratedMessageLite.Builder<QualifiedName, Builder> implements QualifiedNameOrBuilder {

                /* JADX INFO: renamed from: f0, reason: collision with root package name */
                private int f51053f0;

                /* JADX INFO: renamed from: h0, reason: collision with root package name */
                private int f51055h0;

                /* JADX INFO: renamed from: g0, reason: collision with root package name */
                private int f51054g0 = -1;

                /* JADX INFO: renamed from: i0, reason: collision with root package name */
                private Kind f51056i0 = Kind.PACKAGE;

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
                public QualifiedName build() {
                    QualifiedName qualifiedNameL = l();
                    if (qualifiedNameL.isInitialized()) {
                        return qualifiedNameL;
                    }
                    throw AbstractMessageLite.Builder.e(qualifiedNameL);
                }

                public QualifiedName l() {
                    QualifiedName qualifiedName = new QualifiedName(this);
                    int i7 = this.f51053f0;
                    int i8 = (i7 & 1) != 1 ? 0 : 1;
                    qualifiedName.f51048h0 = this.f51054g0;
                    if ((i7 & 2) == 2) {
                        i8 |= 2;
                    }
                    qualifiedName.f51049i0 = this.f51055h0;
                    if ((i7 & 4) == 4) {
                        i8 |= 4;
                    }
                    qualifiedName.f51050j0 = this.f51056i0;
                    qualifiedName.f51047g0 = i8;
                    return qualifiedName;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Builder l() {
                    return n().h(l());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public Builder h(QualifiedName qualifiedName) {
                    if (qualifiedName == QualifiedName.u()) {
                        return this;
                    }
                    if (qualifiedName.z()) {
                        s(qualifiedName.w());
                    }
                    if (qualifiedName.A()) {
                        t(qualifiedName.x());
                    }
                    if (qualifiedName.y()) {
                        r(qualifiedName.v());
                    }
                    i(g().c(qualifiedName.f51046f0));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
                public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    QualifiedName qualifiedName = null;
                    try {
                        try {
                            QualifiedName qualifiedName2 = (QualifiedName) QualifiedName.f51045n0.d(codedInputStream, extensionRegistryLite);
                            if (qualifiedName2 != null) {
                                h(qualifiedName2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e7) {
                            QualifiedName qualifiedName3 = (QualifiedName) e7.f();
                            try {
                                throw e7;
                            } catch (Throwable th) {
                                th = th;
                                qualifiedName = qualifiedName3;
                                if (qualifiedName != null) {
                                    h(qualifiedName);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (qualifiedName != null) {
                            h(qualifiedName);
                        }
                        throw th;
                    }
                }

                public Builder r(Kind kind) {
                    kind.getClass();
                    this.f51053f0 |= 4;
                    this.f51056i0 = kind;
                    return this;
                }

                public Builder s(int i7) {
                    this.f51053f0 |= 1;
                    this.f51054g0 = i7;
                    return this;
                }

                public Builder t(int i7) {
                    this.f51053f0 |= 2;
                    this.f51055h0 = i7;
                    return this;
                }
            }

            public enum Kind implements Internal.EnumLite {
                CLASS(0, 0),
                PACKAGE(1, 1),
                LOCAL(2, 2);

                private static Internal.EnumLiteMap<Kind> internalValueMap = new a();
                private final int value;

                static class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Kind findValueByNumber(int i7) {
                        return Kind.a(i7);
                    }
                }

                Kind(int i7, int i8) {
                    this.value = i8;
                }

                public static Kind a(int i7) {
                    if (i7 == 0) {
                        return CLASS;
                    }
                    if (i7 == 1) {
                        return PACKAGE;
                    }
                    if (i7 != 2) {
                        return null;
                    }
                    return LOCAL;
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
                public QualifiedName d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new QualifiedName(codedInputStream, extensionRegistryLite);
                }
            }

            static {
                QualifiedName qualifiedName = new QualifiedName(true);
                f51044m0 = qualifiedName;
                qualifiedName.B();
            }

            private void B() {
                this.f51048h0 = -1;
                this.f51049i0 = 0;
                this.f51050j0 = Kind.PACKAGE;
            }

            public static Builder C() {
                return Builder.n();
            }

            public static Builder D(QualifiedName qualifiedName) {
                return C().h(qualifiedName);
            }

            public static QualifiedName u() {
                return f51044m0;
            }

            public boolean A() {
                return (this.f51047g0 & 2) == 2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return C();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return D(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public void a(CodedOutputStream codedOutputStream) {
                getSerializedSize();
                if ((this.f51047g0 & 1) == 1) {
                    codedOutputStream.a0(1, this.f51048h0);
                }
                if ((this.f51047g0 & 2) == 2) {
                    codedOutputStream.a0(2, this.f51049i0);
                }
                if ((this.f51047g0 & 4) == 4) {
                    codedOutputStream.S(3, this.f51050j0.getNumber());
                }
                codedOutputStream.i0(this.f51046f0);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f51045n0;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i7 = this.f51052l0;
                if (i7 != -1) {
                    return i7;
                }
                int iO = (this.f51047g0 & 1) == 1 ? CodedOutputStream.o(1, this.f51048h0) : 0;
                if ((this.f51047g0 & 2) == 2) {
                    iO += CodedOutputStream.o(2, this.f51049i0);
                }
                if ((this.f51047g0 & 4) == 4) {
                    iO += CodedOutputStream.h(3, this.f51050j0.getNumber());
                }
                int size = iO + this.f51046f0.size();
                this.f51052l0 = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b7 = this.f51051k0;
                if (b7 == 1) {
                    return true;
                }
                if (b7 == 0) {
                    return false;
                }
                if (A()) {
                    this.f51051k0 = (byte) 1;
                    return true;
                }
                this.f51051k0 = (byte) 0;
                return false;
            }

            public Kind v() {
                return this.f51050j0;
            }

            public int w() {
                return this.f51048h0;
            }

            public int x() {
                return this.f51049i0;
            }

            public boolean y() {
                return (this.f51047g0 & 4) == 4;
            }

            public boolean z() {
                return (this.f51047g0 & 1) == 1;
            }

            private QualifiedName(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f51051k0 = (byte) -1;
                this.f51052l0 = -1;
                this.f51046f0 = builder.g();
            }

            private QualifiedName(boolean z6) {
                this.f51051k0 = (byte) -1;
                this.f51052l0 = -1;
                this.f51046f0 = ByteString.f51489b;
            }

            private QualifiedName(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.f51051k0 = (byte) -1;
                this.f51052l0 = -1;
                B();
                ByteString.Output outputD = ByteString.D();
                CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
                boolean z6 = false;
                while (!z6) {
                    try {
                        try {
                            try {
                                int iK = codedInputStream.K();
                                if (iK != 0) {
                                    if (iK == 8) {
                                        this.f51047g0 |= 1;
                                        this.f51048h0 = codedInputStream.s();
                                    } else if (iK == 16) {
                                        this.f51047g0 |= 2;
                                        this.f51049i0 = codedInputStream.s();
                                    } else if (iK != 24) {
                                        if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                        }
                                    } else {
                                        int iN = codedInputStream.n();
                                        Kind kindA = Kind.a(iN);
                                        if (kindA == null) {
                                            codedOutputStreamJ.o0(iK);
                                            codedOutputStreamJ.o0(iN);
                                        } else {
                                            this.f51047g0 |= 4;
                                            this.f51050j0 = kindA;
                                        }
                                    }
                                }
                                z6 = true;
                            } catch (InvalidProtocolBufferException e7) {
                                throw e7.n(this);
                            }
                        } catch (IOException e8) {
                            throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                        }
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f51046f0 = outputD.l();
                        }
                        k();
                        throw th;
                    }
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused2) {
                } finally {
                    this.f51046f0 = outputD.l();
                }
                k();
            }
        }

        private QualifiedNameTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f51040h0 = (byte) -1;
            this.f51041i0 = -1;
            this.f51038f0 = builder.g();
        }

        private QualifiedNameTable(boolean z6) {
            this.f51040h0 = (byte) -1;
            this.f51041i0 = -1;
            this.f51038f0 = ByteString.f51489b;
        }

        private QualifiedNameTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51040h0 = (byte) -1;
            this.f51041i0 = -1;
            v();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            boolean z7 = false;
            while (!z6) {
                try {
                    try {
                        try {
                            int iK = codedInputStream.K();
                            if (iK != 0) {
                                if (iK != 10) {
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    }
                                } else {
                                    if (!(z7 & true)) {
                                        this.f51039g0 = new ArrayList();
                                        z7 = true;
                                    }
                                    this.f51039g0.add(codedInputStream.u(QualifiedName.f51045n0, extensionRegistryLite));
                                }
                            }
                            z6 = true;
                        } catch (InvalidProtocolBufferException e7) {
                            throw e7.n(this);
                        }
                    } catch (IOException e8) {
                        throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                    }
                } catch (Throwable th) {
                    if (z7 & true) {
                        this.f51039g0 = Collections.unmodifiableList(this.f51039g0);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f51038f0 = outputD.l();
                    }
                    k();
                    throw th;
                }
            }
            if (z7 & true) {
                this.f51039g0 = Collections.unmodifiableList(this.f51039g0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51038f0 = outputD.l();
            }
            k();
        }
    }

    public interface QualifiedNameTableOrBuilder extends MessageLiteOrBuilder {
    }

    public interface StringTableOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class Type extends GeneratedMessageLite.ExtendableMessage<Type> implements TypeOrBuilder {

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        private static final Type f51065y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public static Parser f51066z0 = new a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f51067g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f51068h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private List f51069i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private boolean f51070j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f51071k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private Type f51072l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private int f51073m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private int f51074n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private int f51075o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        private int f51076p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        private int f51077q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private Type f51078r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        private int f51079s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        private Type f51080t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        private int f51081u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        private int f51082v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        private byte f51083w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        private int f51084x0;

        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Type, Builder> implements TypeOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51098h0;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private boolean f51100j0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private int f51101k0;

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private int f51103m0;

            /* JADX INFO: renamed from: n0, reason: collision with root package name */
            private int f51104n0;

            /* JADX INFO: renamed from: o0, reason: collision with root package name */
            private int f51105o0;

            /* JADX INFO: renamed from: p0, reason: collision with root package name */
            private int f51106p0;

            /* JADX INFO: renamed from: q0, reason: collision with root package name */
            private int f51107q0;

            /* JADX INFO: renamed from: s0, reason: collision with root package name */
            private int f51109s0;

            /* JADX INFO: renamed from: u0, reason: collision with root package name */
            private int f51111u0;

            /* JADX INFO: renamed from: v0, reason: collision with root package name */
            private int f51112v0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private List f51099i0 = Collections.emptyList();

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private Type f51102l0 = Type.V();

            /* JADX INFO: renamed from: r0, reason: collision with root package name */
            private Type f51108r0 = Type.V();

            /* JADX INFO: renamed from: t0, reason: collision with root package name */
            private Type f51110t0 = Type.V();

            private Builder() {
                u();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
                if ((this.f51098h0 & 1) != 1) {
                    this.f51099i0 = new ArrayList(this.f51099i0);
                    this.f51098h0 |= 1;
                }
            }

            private void u() {
            }

            public Builder A(int i7) {
                this.f51098h0 |= 4096;
                this.f51111u0 = i7;
                return this;
            }

            public Builder B(int i7) {
                this.f51098h0 |= 32;
                this.f51104n0 = i7;
                return this;
            }

            public Builder C(int i7) {
                this.f51098h0 |= 8192;
                this.f51112v0 = i7;
                return this;
            }

            public Builder D(int i7) {
                this.f51098h0 |= 4;
                this.f51101k0 = i7;
                return this;
            }

            public Builder E(int i7) {
                this.f51098h0 |= 16;
                this.f51103m0 = i7;
                return this;
            }

            public Builder F(boolean z6) {
                this.f51098h0 |= 2;
                this.f51100j0 = z6;
                return this;
            }

            public Builder G(int i7) {
                this.f51098h0 |= 1024;
                this.f51109s0 = i7;
                return this;
            }

            public Builder H(int i7) {
                this.f51098h0 |= 256;
                this.f51107q0 = i7;
                return this;
            }

            public Builder I(int i7) {
                this.f51098h0 |= 64;
                this.f51105o0 = i7;
                return this;
            }

            public Builder J(int i7) {
                this.f51098h0 |= 128;
                this.f51106p0 = i7;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public Type build() {
                Type typeQ = q();
                if (typeQ.isInitialized()) {
                    return typeQ;
                }
                throw AbstractMessageLite.Builder.e(typeQ);
            }

            public Type q() {
                Type type = new Type(this);
                int i7 = this.f51098h0;
                if ((i7 & 1) == 1) {
                    this.f51099i0 = Collections.unmodifiableList(this.f51099i0);
                    this.f51098h0 &= -2;
                }
                type.f51069i0 = this.f51099i0;
                int i8 = (i7 & 2) != 2 ? 0 : 1;
                type.f51070j0 = this.f51100j0;
                if ((i7 & 4) == 4) {
                    i8 |= 2;
                }
                type.f51071k0 = this.f51101k0;
                if ((i7 & 8) == 8) {
                    i8 |= 4;
                }
                type.f51072l0 = this.f51102l0;
                if ((i7 & 16) == 16) {
                    i8 |= 8;
                }
                type.f51073m0 = this.f51103m0;
                if ((i7 & 32) == 32) {
                    i8 |= 16;
                }
                type.f51074n0 = this.f51104n0;
                if ((i7 & 64) == 64) {
                    i8 |= 32;
                }
                type.f51075o0 = this.f51105o0;
                if ((i7 & 128) == 128) {
                    i8 |= 64;
                }
                type.f51076p0 = this.f51106p0;
                if ((i7 & 256) == 256) {
                    i8 |= 128;
                }
                type.f51077q0 = this.f51107q0;
                if ((i7 & 512) == 512) {
                    i8 |= 256;
                }
                type.f51078r0 = this.f51108r0;
                if ((i7 & 1024) == 1024) {
                    i8 |= 512;
                }
                type.f51079s0 = this.f51109s0;
                if ((i7 & 2048) == 2048) {
                    i8 |= 1024;
                }
                type.f51080t0 = this.f51110t0;
                if ((i7 & 4096) == 4096) {
                    i8 |= 2048;
                }
                type.f51081u0 = this.f51111u0;
                if ((i7 & 8192) == 8192) {
                    i8 |= 4096;
                }
                type.f51082v0 = this.f51112v0;
                type.f51068h0 = i8;
                return type;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }

            public Builder v(Type type) {
                if ((this.f51098h0 & 2048) != 2048 || this.f51110t0 == Type.V()) {
                    this.f51110t0 = type;
                } else {
                    this.f51110t0 = Type.w0(this.f51110t0).h(type).q();
                }
                this.f51098h0 |= 2048;
                return this;
            }

            public Builder w(Type type) {
                if ((this.f51098h0 & 8) != 8 || this.f51102l0 == Type.V()) {
                    this.f51102l0 = type;
                } else {
                    this.f51102l0 = Type.w0(this.f51102l0).h(type).q();
                }
                this.f51098h0 |= 8;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public Builder h(Type type) {
                if (type == Type.V()) {
                    return this;
                }
                if (!type.f51069i0.isEmpty()) {
                    if (this.f51099i0.isEmpty()) {
                        this.f51099i0 = type.f51069i0;
                        this.f51098h0 &= -2;
                    } else {
                        t();
                        this.f51099i0.addAll(type.f51069i0);
                    }
                }
                if (type.o0()) {
                    F(type.b0());
                }
                if (type.l0()) {
                    D(type.Y());
                }
                if (type.m0()) {
                    w(type.Z());
                }
                if (type.n0()) {
                    E(type.a0());
                }
                if (type.j0()) {
                    B(type.U());
                }
                if (type.s0()) {
                    I(type.f0());
                }
                if (type.t0()) {
                    J(type.g0());
                }
                if (type.r0()) {
                    H(type.e0());
                }
                if (type.p0()) {
                    z(type.c0());
                }
                if (type.q0()) {
                    G(type.d0());
                }
                if (type.h0()) {
                    v(type.P());
                }
                if (type.i0()) {
                    A(type.Q());
                }
                if (type.k0()) {
                    C(type.X());
                }
                n(type);
                i(g().c(type.f51067g0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Type type = null;
                try {
                    try {
                        Type type2 = (Type) Type.f51066z0.d(codedInputStream, extensionRegistryLite);
                        if (type2 != null) {
                            h(type2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        Type type3 = (Type) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            type = type3;
                            if (type != null) {
                                h(type);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (type != null) {
                        h(type);
                    }
                    throw th;
                }
            }

            public Builder z(Type type) {
                if ((this.f51098h0 & 512) != 512 || this.f51108r0 == Type.V()) {
                    this.f51108r0 = type;
                } else {
                    this.f51108r0 = Type.w0(this.f51108r0).h(type).q();
                }
                this.f51098h0 |= 512;
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Type d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Type(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Type type = new Type(true);
            f51065y0 = type;
            type.u0();
        }

        public static Type V() {
            return f51065y0;
        }

        private void u0() {
            this.f51069i0 = Collections.emptyList();
            this.f51070j0 = false;
            this.f51071k0 = 0;
            this.f51072l0 = V();
            this.f51073m0 = 0;
            this.f51074n0 = 0;
            this.f51075o0 = 0;
            this.f51076p0 = 0;
            this.f51077q0 = 0;
            this.f51078r0 = V();
            this.f51079s0 = 0;
            this.f51080t0 = V();
            this.f51081u0 = 0;
            this.f51082v0 = 0;
        }

        public static Builder v0() {
            return Builder.s();
        }

        public static Builder w0(Type type) {
            return v0().h(type);
        }

        public Type P() {
            return this.f51080t0;
        }

        public int Q() {
            return this.f51081u0;
        }

        public Argument R(int i7) {
            return (Argument) this.f51069i0.get(i7);
        }

        public int S() {
            return this.f51069i0.size();
        }

        public List T() {
            return this.f51069i0;
        }

        public int U() {
            return this.f51074n0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public Type getDefaultInstanceForType() {
            return f51065y0;
        }

        public int X() {
            return this.f51082v0;
        }

        public int Y() {
            return this.f51071k0;
        }

        public Type Z() {
            return this.f51072l0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            if ((this.f51068h0 & 4096) == 4096) {
                codedOutputStream.a0(1, this.f51082v0);
            }
            for (int i7 = 0; i7 < this.f51069i0.size(); i7++) {
                codedOutputStream.d0(2, (MessageLite) this.f51069i0.get(i7));
            }
            if ((this.f51068h0 & 1) == 1) {
                codedOutputStream.L(3, this.f51070j0);
            }
            if ((this.f51068h0 & 2) == 2) {
                codedOutputStream.a0(4, this.f51071k0);
            }
            if ((this.f51068h0 & 4) == 4) {
                codedOutputStream.d0(5, this.f51072l0);
            }
            if ((this.f51068h0 & 16) == 16) {
                codedOutputStream.a0(6, this.f51074n0);
            }
            if ((this.f51068h0 & 32) == 32) {
                codedOutputStream.a0(7, this.f51075o0);
            }
            if ((this.f51068h0 & 8) == 8) {
                codedOutputStream.a0(8, this.f51073m0);
            }
            if ((this.f51068h0 & 64) == 64) {
                codedOutputStream.a0(9, this.f51076p0);
            }
            if ((this.f51068h0 & 256) == 256) {
                codedOutputStream.d0(10, this.f51078r0);
            }
            if ((this.f51068h0 & 512) == 512) {
                codedOutputStream.a0(11, this.f51079s0);
            }
            if ((this.f51068h0 & 128) == 128) {
                codedOutputStream.a0(12, this.f51077q0);
            }
            if ((this.f51068h0 & 1024) == 1024) {
                codedOutputStream.d0(13, this.f51080t0);
            }
            if ((this.f51068h0 & 2048) == 2048) {
                codedOutputStream.a0(14, this.f51081u0);
            }
            extensionWriterW.a(200, codedOutputStream);
            codedOutputStream.i0(this.f51067g0);
        }

        public int a0() {
            return this.f51073m0;
        }

        public boolean b0() {
            return this.f51070j0;
        }

        public Type c0() {
            return this.f51078r0;
        }

        public int d0() {
            return this.f51079s0;
        }

        public int e0() {
            return this.f51077q0;
        }

        public int f0() {
            return this.f51075o0;
        }

        public int g0() {
            return this.f51076p0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51066z0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51084x0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f51068h0 & 4096) == 4096 ? CodedOutputStream.o(1, this.f51082v0) : 0;
            for (int i8 = 0; i8 < this.f51069i0.size(); i8++) {
                iO += CodedOutputStream.s(2, (MessageLite) this.f51069i0.get(i8));
            }
            if ((this.f51068h0 & 1) == 1) {
                iO += CodedOutputStream.a(3, this.f51070j0);
            }
            if ((this.f51068h0 & 2) == 2) {
                iO += CodedOutputStream.o(4, this.f51071k0);
            }
            if ((this.f51068h0 & 4) == 4) {
                iO += CodedOutputStream.s(5, this.f51072l0);
            }
            if ((this.f51068h0 & 16) == 16) {
                iO += CodedOutputStream.o(6, this.f51074n0);
            }
            if ((this.f51068h0 & 32) == 32) {
                iO += CodedOutputStream.o(7, this.f51075o0);
            }
            if ((this.f51068h0 & 8) == 8) {
                iO += CodedOutputStream.o(8, this.f51073m0);
            }
            if ((this.f51068h0 & 64) == 64) {
                iO += CodedOutputStream.o(9, this.f51076p0);
            }
            if ((this.f51068h0 & 256) == 256) {
                iO += CodedOutputStream.s(10, this.f51078r0);
            }
            if ((this.f51068h0 & 512) == 512) {
                iO += CodedOutputStream.o(11, this.f51079s0);
            }
            if ((this.f51068h0 & 128) == 128) {
                iO += CodedOutputStream.o(12, this.f51077q0);
            }
            if ((this.f51068h0 & 1024) == 1024) {
                iO += CodedOutputStream.s(13, this.f51080t0);
            }
            if ((this.f51068h0 & 2048) == 2048) {
                iO += CodedOutputStream.o(14, this.f51081u0);
            }
            int iR = iO + r() + this.f51067g0.size();
            this.f51084x0 = iR;
            return iR;
        }

        public boolean h0() {
            return (this.f51068h0 & 1024) == 1024;
        }

        public boolean i0() {
            return (this.f51068h0 & 2048) == 2048;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51083w0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            for (int i7 = 0; i7 < S(); i7++) {
                if (!R(i7).isInitialized()) {
                    this.f51083w0 = (byte) 0;
                    return false;
                }
            }
            if (m0() && !Z().isInitialized()) {
                this.f51083w0 = (byte) 0;
                return false;
            }
            if (p0() && !c0().isInitialized()) {
                this.f51083w0 = (byte) 0;
                return false;
            }
            if (h0() && !P().isInitialized()) {
                this.f51083w0 = (byte) 0;
                return false;
            }
            if (q()) {
                this.f51083w0 = (byte) 1;
                return true;
            }
            this.f51083w0 = (byte) 0;
            return false;
        }

        public boolean j0() {
            return (this.f51068h0 & 16) == 16;
        }

        public boolean k0() {
            return (this.f51068h0 & 4096) == 4096;
        }

        public boolean l0() {
            return (this.f51068h0 & 2) == 2;
        }

        public boolean m0() {
            return (this.f51068h0 & 4) == 4;
        }

        public boolean n0() {
            return (this.f51068h0 & 8) == 8;
        }

        public boolean o0() {
            return (this.f51068h0 & 1) == 1;
        }

        public boolean p0() {
            return (this.f51068h0 & 256) == 256;
        }

        public boolean q0() {
            return (this.f51068h0 & 512) == 512;
        }

        public boolean r0() {
            return (this.f51068h0 & 128) == 128;
        }

        public boolean s0() {
            return (this.f51068h0 & 32) == 32;
        }

        public boolean t0() {
            return (this.f51068h0 & 64) == 64;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return v0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return w0(this);
        }

        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private static final Argument f51085m0;

            /* JADX INFO: renamed from: n0, reason: collision with root package name */
            public static Parser f51086n0 = new a();

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private final ByteString f51087f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f51088g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private Projection f51089h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private Type f51090i0;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private int f51091j0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private byte f51092k0;

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private int f51093l0;

            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {

                /* JADX INFO: renamed from: f0, reason: collision with root package name */
                private int f51094f0;

                /* JADX INFO: renamed from: g0, reason: collision with root package name */
                private Projection f51095g0 = Projection.INV;

                /* JADX INFO: renamed from: h0, reason: collision with root package name */
                private Type f51096h0 = Type.V();

                /* JADX INFO: renamed from: i0, reason: collision with root package name */
                private int f51097i0;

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
                public Argument build() {
                    Argument argumentL = l();
                    if (argumentL.isInitialized()) {
                        return argumentL;
                    }
                    throw AbstractMessageLite.Builder.e(argumentL);
                }

                public Argument l() {
                    Argument argument = new Argument(this);
                    int i7 = this.f51094f0;
                    int i8 = (i7 & 1) != 1 ? 0 : 1;
                    argument.f51089h0 = this.f51095g0;
                    if ((i7 & 2) == 2) {
                        i8 |= 2;
                    }
                    argument.f51090i0 = this.f51096h0;
                    if ((i7 & 4) == 4) {
                        i8 |= 4;
                    }
                    argument.f51091j0 = this.f51097i0;
                    argument.f51088g0 = i8;
                    return argument;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Builder l() {
                    return n().h(l());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public Builder h(Argument argument) {
                    if (argument == Argument.u()) {
                        return this;
                    }
                    if (argument.y()) {
                        s(argument.v());
                    }
                    if (argument.z()) {
                        r(argument.w());
                    }
                    if (argument.A()) {
                        t(argument.x());
                    }
                    i(g().c(argument.f51087f0));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
                public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    Argument argument = null;
                    try {
                        try {
                            Argument argument2 = (Argument) Argument.f51086n0.d(codedInputStream, extensionRegistryLite);
                            if (argument2 != null) {
                                h(argument2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e7) {
                            Argument argument3 = (Argument) e7.f();
                            try {
                                throw e7;
                            } catch (Throwable th) {
                                th = th;
                                argument = argument3;
                                if (argument != null) {
                                    h(argument);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (argument != null) {
                            h(argument);
                        }
                        throw th;
                    }
                }

                public Builder r(Type type) {
                    if ((this.f51094f0 & 2) != 2 || this.f51096h0 == Type.V()) {
                        this.f51096h0 = type;
                    } else {
                        this.f51096h0 = Type.w0(this.f51096h0).h(type).q();
                    }
                    this.f51094f0 |= 2;
                    return this;
                }

                public Builder s(Projection projection) {
                    projection.getClass();
                    this.f51094f0 |= 1;
                    this.f51095g0 = projection;
                    return this;
                }

                public Builder t(int i7) {
                    this.f51094f0 |= 4;
                    this.f51097i0 = i7;
                    return this;
                }
            }

            public enum Projection implements Internal.EnumLite {
                IN(0, 0),
                OUT(1, 1),
                INV(2, 2),
                STAR(3, 3);

                private static Internal.EnumLiteMap<Projection> internalValueMap = new a();
                private final int value;

                static class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Projection findValueByNumber(int i7) {
                        return Projection.a(i7);
                    }
                }

                Projection(int i7, int i8) {
                    this.value = i8;
                }

                public static Projection a(int i7) {
                    if (i7 == 0) {
                        return IN;
                    }
                    if (i7 == 1) {
                        return OUT;
                    }
                    if (i7 == 2) {
                        return INV;
                    }
                    if (i7 != 3) {
                        return null;
                    }
                    return STAR;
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
                public Argument d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new Argument(codedInputStream, extensionRegistryLite);
                }
            }

            static {
                Argument argument = new Argument(true);
                f51085m0 = argument;
                argument.B();
            }

            private void B() {
                this.f51089h0 = Projection.INV;
                this.f51090i0 = Type.V();
                this.f51091j0 = 0;
            }

            public static Builder C() {
                return Builder.n();
            }

            public static Builder D(Argument argument) {
                return C().h(argument);
            }

            public static Argument u() {
                return f51085m0;
            }

            public boolean A() {
                return (this.f51088g0 & 4) == 4;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return C();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return D(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public void a(CodedOutputStream codedOutputStream) {
                getSerializedSize();
                if ((this.f51088g0 & 1) == 1) {
                    codedOutputStream.S(1, this.f51089h0.getNumber());
                }
                if ((this.f51088g0 & 2) == 2) {
                    codedOutputStream.d0(2, this.f51090i0);
                }
                if ((this.f51088g0 & 4) == 4) {
                    codedOutputStream.a0(3, this.f51091j0);
                }
                codedOutputStream.i0(this.f51087f0);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f51086n0;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i7 = this.f51093l0;
                if (i7 != -1) {
                    return i7;
                }
                int iH = (this.f51088g0 & 1) == 1 ? CodedOutputStream.h(1, this.f51089h0.getNumber()) : 0;
                if ((this.f51088g0 & 2) == 2) {
                    iH += CodedOutputStream.s(2, this.f51090i0);
                }
                if ((this.f51088g0 & 4) == 4) {
                    iH += CodedOutputStream.o(3, this.f51091j0);
                }
                int size = iH + this.f51087f0.size();
                this.f51093l0 = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b7 = this.f51092k0;
                if (b7 == 1) {
                    return true;
                }
                if (b7 == 0) {
                    return false;
                }
                if (!z() || w().isInitialized()) {
                    this.f51092k0 = (byte) 1;
                    return true;
                }
                this.f51092k0 = (byte) 0;
                return false;
            }

            public Projection v() {
                return this.f51089h0;
            }

            public Type w() {
                return this.f51090i0;
            }

            public int x() {
                return this.f51091j0;
            }

            public boolean y() {
                return (this.f51088g0 & 1) == 1;
            }

            public boolean z() {
                return (this.f51088g0 & 2) == 2;
            }

            private Argument(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f51092k0 = (byte) -1;
                this.f51093l0 = -1;
                this.f51087f0 = builder.g();
            }

            private Argument(boolean z6) {
                this.f51092k0 = (byte) -1;
                this.f51093l0 = -1;
                this.f51087f0 = ByteString.f51489b;
            }

            private Argument(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.f51092k0 = (byte) -1;
                this.f51093l0 = -1;
                B();
                ByteString.Output outputD = ByteString.D();
                CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
                boolean z6 = false;
                while (!z6) {
                    try {
                        try {
                            try {
                                int iK = codedInputStream.K();
                                if (iK != 0) {
                                    if (iK == 8) {
                                        int iN = codedInputStream.n();
                                        Projection projectionA = Projection.a(iN);
                                        if (projectionA == null) {
                                            codedOutputStreamJ.o0(iK);
                                            codedOutputStreamJ.o0(iN);
                                        } else {
                                            this.f51088g0 |= 1;
                                            this.f51089h0 = projectionA;
                                        }
                                    } else if (iK == 18) {
                                        Builder builder = (this.f51088g0 & 2) == 2 ? this.f51090i0.toBuilder() : null;
                                        Type type = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                        this.f51090i0 = type;
                                        if (builder != null) {
                                            builder.h(type);
                                            this.f51090i0 = builder.q();
                                        }
                                        this.f51088g0 |= 2;
                                    } else if (iK != 24) {
                                        if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                        }
                                    } else {
                                        this.f51088g0 |= 4;
                                        this.f51091j0 = codedInputStream.s();
                                    }
                                }
                                z6 = true;
                            } catch (InvalidProtocolBufferException e7) {
                                throw e7.n(this);
                            }
                        } catch (IOException e8) {
                            throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                        }
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f51087f0 = outputD.l();
                        }
                        k();
                        throw th;
                    }
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused2) {
                } finally {
                    this.f51087f0 = outputD.l();
                }
                k();
            }
        }

        private Type(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f51083w0 = (byte) -1;
            this.f51084x0 = -1;
            this.f51067g0 = extendableBuilder.g();
        }

        private Type(boolean z6) {
            this.f51083w0 = (byte) -1;
            this.f51084x0 = -1;
            this.f51067g0 = ByteString.f51489b;
        }

        private Type(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder;
            this.f51083w0 = (byte) -1;
            this.f51084x0 = -1;
            u0();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            boolean z7 = false;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        switch (iK) {
                            case 0:
                                break;
                            case 8:
                                this.f51068h0 |= 4096;
                                this.f51082v0 = codedInputStream.s();
                                continue;
                            case 18:
                                if (!(z7 & true)) {
                                    this.f51069i0 = new ArrayList();
                                    z7 = true;
                                }
                                this.f51069i0.add(codedInputStream.u(Argument.f51086n0, extensionRegistryLite));
                                continue;
                            case 24:
                                this.f51068h0 |= 1;
                                this.f51070j0 = codedInputStream.k();
                                continue;
                            case 32:
                                this.f51068h0 |= 2;
                                this.f51071k0 = codedInputStream.s();
                                continue;
                            case 42:
                                builder = (this.f51068h0 & 4) == 4 ? this.f51072l0.toBuilder() : null;
                                Type type = (Type) codedInputStream.u(f51066z0, extensionRegistryLite);
                                this.f51072l0 = type;
                                if (builder != null) {
                                    builder.h(type);
                                    this.f51072l0 = builder.q();
                                }
                                this.f51068h0 |= 4;
                                continue;
                            case 48:
                                this.f51068h0 |= 16;
                                this.f51074n0 = codedInputStream.s();
                                continue;
                            case 56:
                                this.f51068h0 |= 32;
                                this.f51075o0 = codedInputStream.s();
                                continue;
                            case 64:
                                this.f51068h0 |= 8;
                                this.f51073m0 = codedInputStream.s();
                                continue;
                            case 72:
                                this.f51068h0 |= 64;
                                this.f51076p0 = codedInputStream.s();
                                continue;
                            case 82:
                                builder = (this.f51068h0 & 256) == 256 ? this.f51078r0.toBuilder() : null;
                                Type type2 = (Type) codedInputStream.u(f51066z0, extensionRegistryLite);
                                this.f51078r0 = type2;
                                if (builder != null) {
                                    builder.h(type2);
                                    this.f51078r0 = builder.q();
                                }
                                this.f51068h0 |= 256;
                                continue;
                            case 88:
                                this.f51068h0 |= 512;
                                this.f51079s0 = codedInputStream.s();
                                continue;
                            case 96:
                                this.f51068h0 |= 128;
                                this.f51077q0 = codedInputStream.s();
                                continue;
                            case 106:
                                builder = (this.f51068h0 & 1024) == 1024 ? this.f51080t0.toBuilder() : null;
                                Type type3 = (Type) codedInputStream.u(f51066z0, extensionRegistryLite);
                                this.f51080t0 = type3;
                                if (builder != null) {
                                    builder.h(type3);
                                    this.f51080t0 = builder.q();
                                }
                                this.f51068h0 |= 1024;
                                continue;
                            case 112:
                                this.f51068h0 |= 2048;
                                this.f51081u0 = codedInputStream.s();
                                continue;
                            default:
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    break;
                                }
                                break;
                        }
                        z6 = true;
                    } catch (InvalidProtocolBufferException e7) {
                        throw e7.n(this);
                    } catch (IOException e8) {
                        throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                    }
                } catch (Throwable th) {
                    if (z7 & true) {
                        this.f51069i0 = Collections.unmodifiableList(this.f51069i0);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f51067g0 = outputD.l();
                    }
                    k();
                    throw th;
                }
            }
            if (z7 & true) {
                this.f51069i0 = Collections.unmodifiableList(this.f51069i0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51067g0 = outputD.l();
            }
            k();
        }
    }

    public interface TypeAliasOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface TypeOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface TypeParameterOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface TypeTableOrBuilder extends MessageLiteOrBuilder {
    }

    public interface ValueParameterOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface VersionRequirementOrBuilder extends MessageLiteOrBuilder {
    }

    public interface VersionRequirementTableOrBuilder extends MessageLiteOrBuilder {
    }

    public enum Visibility implements Internal.EnumLite {
        INTERNAL(0, 0),
        PRIVATE(1, 1),
        PROTECTED(2, 2),
        PUBLIC(3, 3),
        PRIVATE_TO_THIS(4, 4),
        LOCAL(5, 5);

        private static Internal.EnumLiteMap<Visibility> internalValueMap = new a();
        private final int value;

        static class a implements Internal.EnumLiteMap {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Visibility findValueByNumber(int i7) {
                return Visibility.a(i7);
            }
        }

        Visibility(int i7, int i8) {
            this.value = i8;
        }

        public static Visibility a(int i7) {
            if (i7 == 0) {
                return INTERNAL;
            }
            if (i7 == 1) {
                return PRIVATE;
            }
            if (i7 == 2) {
                return PROTECTED;
            }
            if (i7 == 3) {
                return PUBLIC;
            }
            if (i7 == 4) {
                return PRIVATE_TO_THIS;
            }
            if (i7 != 5) {
                return null;
            }
            return LOCAL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }
    }

    public static final class Annotation extends GeneratedMessageLite implements AnnotationOrBuilder {

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private static final Annotation f50778l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public static Parser f50779m0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f50780f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f50781g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f50782h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private List f50783i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private byte f50784j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f50785k0;

        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private static final Argument f50786l0;

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            public static Parser f50787m0 = new a();

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private final ByteString f50788f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f50789g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f50790h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private Value f50791i0;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private byte f50792j0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private int f50793k0;

            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {

                /* JADX INFO: renamed from: f0, reason: collision with root package name */
                private int f50794f0;

                /* JADX INFO: renamed from: g0, reason: collision with root package name */
                private int f50795g0;

                /* JADX INFO: renamed from: h0, reason: collision with root package name */
                private Value f50796h0 = Value.J();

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
                public Argument build() {
                    Argument argumentL = l();
                    if (argumentL.isInitialized()) {
                        return argumentL;
                    }
                    throw AbstractMessageLite.Builder.e(argumentL);
                }

                public Argument l() {
                    Argument argument = new Argument(this);
                    int i7 = this.f50794f0;
                    int i8 = (i7 & 1) != 1 ? 0 : 1;
                    argument.f50790h0 = this.f50795g0;
                    if ((i7 & 2) == 2) {
                        i8 |= 2;
                    }
                    argument.f50791i0 = this.f50796h0;
                    argument.f50789g0 = i8;
                    return argument;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder l() {
                    return n().h(l());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public Builder h(Argument argument) {
                    if (argument == Argument.t()) {
                        return this;
                    }
                    if (argument.w()) {
                        s(argument.u());
                    }
                    if (argument.x()) {
                        r(argument.v());
                    }
                    i(g().c(argument.f50788f0));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    Argument argument = null;
                    try {
                        try {
                            Argument argument2 = (Argument) Argument.f50787m0.d(codedInputStream, extensionRegistryLite);
                            if (argument2 != null) {
                                h(argument2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e7) {
                            Argument argument3 = (Argument) e7.f();
                            try {
                                throw e7;
                            } catch (Throwable th) {
                                th = th;
                                argument = argument3;
                                if (argument != null) {
                                    h(argument);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (argument != null) {
                            h(argument);
                        }
                        throw th;
                    }
                }

                public Builder r(Value value) {
                    if ((this.f50794f0 & 2) != 2 || this.f50796h0 == Value.J()) {
                        this.f50796h0 = value;
                    } else {
                        this.f50796h0 = Value.d0(this.f50796h0).h(value).l();
                    }
                    this.f50794f0 |= 2;
                    return this;
                }

                public Builder s(int i7) {
                    this.f50794f0 |= 1;
                    this.f50795g0 = i7;
                    return this;
                }
            }

            public interface ValueOrBuilder extends MessageLiteOrBuilder {
            }

            static class a extends AbstractParser {
                a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Argument d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new Argument(codedInputStream, extensionRegistryLite);
                }
            }

            static {
                Argument argument = new Argument(true);
                f50786l0 = argument;
                argument.y();
            }

            public static Builder A(Argument argument) {
                return z().h(argument);
            }

            public static Argument t() {
                return f50786l0;
            }

            private void y() {
                this.f50790h0 = 0;
                this.f50791i0 = Value.J();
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
                if ((this.f50789g0 & 1) == 1) {
                    codedOutputStream.a0(1, this.f50790h0);
                }
                if ((this.f50789g0 & 2) == 2) {
                    codedOutputStream.d0(2, this.f50791i0);
                }
                codedOutputStream.i0(this.f50788f0);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f50787m0;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i7 = this.f50793k0;
                if (i7 != -1) {
                    return i7;
                }
                int iO = (this.f50789g0 & 1) == 1 ? CodedOutputStream.o(1, this.f50790h0) : 0;
                if ((this.f50789g0 & 2) == 2) {
                    iO += CodedOutputStream.s(2, this.f50791i0);
                }
                int size = iO + this.f50788f0.size();
                this.f50793k0 = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b7 = this.f50792j0;
                if (b7 == 1) {
                    return true;
                }
                if (b7 == 0) {
                    return false;
                }
                if (!w()) {
                    this.f50792j0 = (byte) 0;
                    return false;
                }
                if (!x()) {
                    this.f50792j0 = (byte) 0;
                    return false;
                }
                if (v().isInitialized()) {
                    this.f50792j0 = (byte) 1;
                    return true;
                }
                this.f50792j0 = (byte) 0;
                return false;
            }

            public int u() {
                return this.f50790h0;
            }

            public Value v() {
                return this.f50791i0;
            }

            public boolean w() {
                return (this.f50789g0 & 1) == 1;
            }

            public boolean x() {
                return (this.f50789g0 & 2) == 2;
            }

            public static final class Value extends GeneratedMessageLite implements ValueOrBuilder {

                /* JADX INFO: renamed from: u0, reason: collision with root package name */
                private static final Value f50797u0;

                /* JADX INFO: renamed from: v0, reason: collision with root package name */
                public static Parser f50798v0 = new a();

                /* JADX INFO: renamed from: f0, reason: collision with root package name */
                private final ByteString f50799f0;

                /* JADX INFO: renamed from: g0, reason: collision with root package name */
                private int f50800g0;

                /* JADX INFO: renamed from: h0, reason: collision with root package name */
                private Type f50801h0;

                /* JADX INFO: renamed from: i0, reason: collision with root package name */
                private long f50802i0;

                /* JADX INFO: renamed from: j0, reason: collision with root package name */
                private float f50803j0;

                /* JADX INFO: renamed from: k0, reason: collision with root package name */
                private double f50804k0;

                /* JADX INFO: renamed from: l0, reason: collision with root package name */
                private int f50805l0;

                /* JADX INFO: renamed from: m0, reason: collision with root package name */
                private int f50806m0;

                /* JADX INFO: renamed from: n0, reason: collision with root package name */
                private int f50807n0;

                /* JADX INFO: renamed from: o0, reason: collision with root package name */
                private Annotation f50808o0;

                /* JADX INFO: renamed from: p0, reason: collision with root package name */
                private List f50809p0;

                /* JADX INFO: renamed from: q0, reason: collision with root package name */
                private int f50810q0;

                /* JADX INFO: renamed from: r0, reason: collision with root package name */
                private int f50811r0;

                /* JADX INFO: renamed from: s0, reason: collision with root package name */
                private byte f50812s0;

                /* JADX INFO: renamed from: t0, reason: collision with root package name */
                private int f50813t0;

                public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ValueOrBuilder {

                    /* JADX INFO: renamed from: f0, reason: collision with root package name */
                    private int f50814f0;

                    /* JADX INFO: renamed from: h0, reason: collision with root package name */
                    private long f50816h0;

                    /* JADX INFO: renamed from: i0, reason: collision with root package name */
                    private float f50817i0;

                    /* JADX INFO: renamed from: j0, reason: collision with root package name */
                    private double f50818j0;

                    /* JADX INFO: renamed from: k0, reason: collision with root package name */
                    private int f50819k0;

                    /* JADX INFO: renamed from: l0, reason: collision with root package name */
                    private int f50820l0;

                    /* JADX INFO: renamed from: m0, reason: collision with root package name */
                    private int f50821m0;

                    /* JADX INFO: renamed from: p0, reason: collision with root package name */
                    private int f50824p0;

                    /* JADX INFO: renamed from: q0, reason: collision with root package name */
                    private int f50825q0;

                    /* JADX INFO: renamed from: g0, reason: collision with root package name */
                    private Type f50815g0 = Type.BYTE;

                    /* JADX INFO: renamed from: n0, reason: collision with root package name */
                    private Annotation f50822n0 = Annotation.x();

                    /* JADX INFO: renamed from: o0, reason: collision with root package name */
                    private List f50823o0 = Collections.emptyList();

                    private Builder() {
                        p();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static Builder n() {
                        return new Builder();
                    }

                    private void o() {
                        if ((this.f50814f0 & 256) != 256) {
                            this.f50823o0 = new ArrayList(this.f50823o0);
                            this.f50814f0 |= 256;
                        }
                    }

                    private void p() {
                    }

                    public Builder A(int i7) {
                        this.f50814f0 |= 16;
                        this.f50819k0 = i7;
                        return this;
                    }

                    public Builder B(Type type) {
                        type.getClass();
                        this.f50814f0 |= 1;
                        this.f50815g0 = type;
                        return this;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
                    public Value build() {
                        Value valueL = l();
                        if (valueL.isInitialized()) {
                            return valueL;
                        }
                        throw AbstractMessageLite.Builder.e(valueL);
                    }

                    public Value l() {
                        Value value = new Value(this);
                        int i7 = this.f50814f0;
                        int i8 = (i7 & 1) != 1 ? 0 : 1;
                        value.f50801h0 = this.f50815g0;
                        if ((i7 & 2) == 2) {
                            i8 |= 2;
                        }
                        value.f50802i0 = this.f50816h0;
                        if ((i7 & 4) == 4) {
                            i8 |= 4;
                        }
                        value.f50803j0 = this.f50817i0;
                        if ((i7 & 8) == 8) {
                            i8 |= 8;
                        }
                        value.f50804k0 = this.f50818j0;
                        if ((i7 & 16) == 16) {
                            i8 |= 16;
                        }
                        value.f50805l0 = this.f50819k0;
                        if ((i7 & 32) == 32) {
                            i8 |= 32;
                        }
                        value.f50806m0 = this.f50820l0;
                        if ((i7 & 64) == 64) {
                            i8 |= 64;
                        }
                        value.f50807n0 = this.f50821m0;
                        if ((i7 & 128) == 128) {
                            i8 |= 128;
                        }
                        value.f50808o0 = this.f50822n0;
                        if ((this.f50814f0 & 256) == 256) {
                            this.f50823o0 = Collections.unmodifiableList(this.f50823o0);
                            this.f50814f0 &= -257;
                        }
                        value.f50809p0 = this.f50823o0;
                        if ((i7 & 512) == 512) {
                            i8 |= 256;
                        }
                        value.f50810q0 = this.f50824p0;
                        if ((i7 & 1024) == 1024) {
                            i8 |= 512;
                        }
                        value.f50811r0 = this.f50825q0;
                        value.f50800g0 = i8;
                        return value;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder l() {
                        return n().h(l());
                    }

                    public Builder q(Annotation annotation) {
                        if ((this.f50814f0 & 128) != 128 || this.f50822n0 == Annotation.x()) {
                            this.f50822n0 = annotation;
                        } else {
                            this.f50822n0 = Annotation.C(this.f50822n0).h(annotation).l();
                        }
                        this.f50814f0 |= 128;
                        return this;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
                    public Builder h(Value value) {
                        if (value == Value.J()) {
                            return this;
                        }
                        if (value.a0()) {
                            B(value.Q());
                        }
                        if (value.Y()) {
                            z(value.O());
                        }
                        if (value.X()) {
                            y(value.N());
                        }
                        if (value.U()) {
                            v(value.K());
                        }
                        if (value.Z()) {
                            A(value.P());
                        }
                        if (value.T()) {
                            u(value.I());
                        }
                        if (value.V()) {
                            w(value.L());
                        }
                        if (value.R()) {
                            q(value.D());
                        }
                        if (!value.f50809p0.isEmpty()) {
                            if (this.f50823o0.isEmpty()) {
                                this.f50823o0 = value.f50809p0;
                                this.f50814f0 &= -257;
                            } else {
                                o();
                                this.f50823o0.addAll(value.f50809p0);
                            }
                        }
                        if (value.S()) {
                            t(value.E());
                        }
                        if (value.W()) {
                            x(value.M());
                        }
                        i(g().c(value.f50799f0));
                        return this;
                    }

                    /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
                    public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                        Value value = null;
                        try {
                            try {
                                Value value2 = (Value) Value.f50798v0.d(codedInputStream, extensionRegistryLite);
                                if (value2 != null) {
                                    h(value2);
                                }
                                return this;
                            } catch (InvalidProtocolBufferException e7) {
                                Value value3 = (Value) e7.f();
                                try {
                                    throw e7;
                                } catch (Throwable th) {
                                    th = th;
                                    value = value3;
                                    if (value != null) {
                                        h(value);
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (value != null) {
                                h(value);
                            }
                            throw th;
                        }
                    }

                    public Builder t(int i7) {
                        this.f50814f0 |= 512;
                        this.f50824p0 = i7;
                        return this;
                    }

                    public Builder u(int i7) {
                        this.f50814f0 |= 32;
                        this.f50820l0 = i7;
                        return this;
                    }

                    public Builder v(double d7) {
                        this.f50814f0 |= 8;
                        this.f50818j0 = d7;
                        return this;
                    }

                    public Builder w(int i7) {
                        this.f50814f0 |= 64;
                        this.f50821m0 = i7;
                        return this;
                    }

                    public Builder x(int i7) {
                        this.f50814f0 |= 1024;
                        this.f50825q0 = i7;
                        return this;
                    }

                    public Builder y(float f7) {
                        this.f50814f0 |= 4;
                        this.f50817i0 = f7;
                        return this;
                    }

                    public Builder z(long j7) {
                        this.f50814f0 |= 2;
                        this.f50816h0 = j7;
                        return this;
                    }
                }

                public enum Type implements Internal.EnumLite {
                    BYTE(0, 0),
                    CHAR(1, 1),
                    SHORT(2, 2),
                    INT(3, 3),
                    LONG(4, 4),
                    FLOAT(5, 5),
                    DOUBLE(6, 6),
                    BOOLEAN(7, 7),
                    STRING(8, 8),
                    CLASS(9, 9),
                    ENUM(10, 10),
                    ANNOTATION(11, 11),
                    ARRAY(12, 12);

                    private static Internal.EnumLiteMap<Type> internalValueMap = new a();
                    private final int value;

                    static class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public Type findValueByNumber(int i7) {
                            return Type.a(i7);
                        }
                    }

                    Type(int i7, int i8) {
                        this.value = i8;
                    }

                    public static Type a(int i7) {
                        switch (i7) {
                            case 0:
                                return BYTE;
                            case 1:
                                return CHAR;
                            case 2:
                                return SHORT;
                            case 3:
                                return INT;
                            case 4:
                                return LONG;
                            case 5:
                                return FLOAT;
                            case 6:
                                return DOUBLE;
                            case 7:
                                return BOOLEAN;
                            case 8:
                                return STRING;
                            case 9:
                                return CLASS;
                            case 10:
                                return ENUM;
                            case 11:
                                return ANNOTATION;
                            case 12:
                                return ARRAY;
                            default:
                                return null;
                        }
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
                    public Value d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                        return new Value(codedInputStream, extensionRegistryLite);
                    }
                }

                static {
                    Value value = new Value(true);
                    f50797u0 = value;
                    value.b0();
                }

                public static Value J() {
                    return f50797u0;
                }

                private void b0() {
                    this.f50801h0 = Type.BYTE;
                    this.f50802i0 = 0L;
                    this.f50803j0 = 0.0f;
                    this.f50804k0 = 0.0d;
                    this.f50805l0 = 0;
                    this.f50806m0 = 0;
                    this.f50807n0 = 0;
                    this.f50808o0 = Annotation.x();
                    this.f50809p0 = Collections.emptyList();
                    this.f50810q0 = 0;
                    this.f50811r0 = 0;
                }

                public static Builder c0() {
                    return Builder.n();
                }

                public static Builder d0(Value value) {
                    return c0().h(value);
                }

                public Annotation D() {
                    return this.f50808o0;
                }

                public int E() {
                    return this.f50810q0;
                }

                public Value F(int i7) {
                    return (Value) this.f50809p0.get(i7);
                }

                public int G() {
                    return this.f50809p0.size();
                }

                public List H() {
                    return this.f50809p0;
                }

                public int I() {
                    return this.f50806m0;
                }

                public double K() {
                    return this.f50804k0;
                }

                public int L() {
                    return this.f50807n0;
                }

                public int M() {
                    return this.f50811r0;
                }

                public float N() {
                    return this.f50803j0;
                }

                public long O() {
                    return this.f50802i0;
                }

                public int P() {
                    return this.f50805l0;
                }

                public Type Q() {
                    return this.f50801h0;
                }

                public boolean R() {
                    return (this.f50800g0 & 128) == 128;
                }

                public boolean S() {
                    return (this.f50800g0 & 256) == 256;
                }

                public boolean T() {
                    return (this.f50800g0 & 32) == 32;
                }

                public boolean U() {
                    return (this.f50800g0 & 8) == 8;
                }

                public boolean V() {
                    return (this.f50800g0 & 64) == 64;
                }

                public boolean W() {
                    return (this.f50800g0 & 512) == 512;
                }

                public boolean X() {
                    return (this.f50800g0 & 4) == 4;
                }

                public boolean Y() {
                    return (this.f50800g0 & 2) == 2;
                }

                public boolean Z() {
                    return (this.f50800g0 & 16) == 16;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public void a(CodedOutputStream codedOutputStream) {
                    getSerializedSize();
                    if ((this.f50800g0 & 1) == 1) {
                        codedOutputStream.S(1, this.f50801h0.getNumber());
                    }
                    if ((this.f50800g0 & 2) == 2) {
                        codedOutputStream.t0(2, this.f50802i0);
                    }
                    if ((this.f50800g0 & 4) == 4) {
                        codedOutputStream.W(3, this.f50803j0);
                    }
                    if ((this.f50800g0 & 8) == 8) {
                        codedOutputStream.Q(4, this.f50804k0);
                    }
                    if ((this.f50800g0 & 16) == 16) {
                        codedOutputStream.a0(5, this.f50805l0);
                    }
                    if ((this.f50800g0 & 32) == 32) {
                        codedOutputStream.a0(6, this.f50806m0);
                    }
                    if ((this.f50800g0 & 64) == 64) {
                        codedOutputStream.a0(7, this.f50807n0);
                    }
                    if ((this.f50800g0 & 128) == 128) {
                        codedOutputStream.d0(8, this.f50808o0);
                    }
                    for (int i7 = 0; i7 < this.f50809p0.size(); i7++) {
                        codedOutputStream.d0(9, (MessageLite) this.f50809p0.get(i7));
                    }
                    if ((this.f50800g0 & 512) == 512) {
                        codedOutputStream.a0(10, this.f50811r0);
                    }
                    if ((this.f50800g0 & 256) == 256) {
                        codedOutputStream.a0(11, this.f50810q0);
                    }
                    codedOutputStream.i0(this.f50799f0);
                }

                public boolean a0() {
                    return (this.f50800g0 & 1) == 1;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
                public Builder newBuilderForType() {
                    return c0();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
                public Builder toBuilder() {
                    return d0(this);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public Parser getParserForType() {
                    return f50798v0;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public int getSerializedSize() {
                    int i7 = this.f50813t0;
                    if (i7 != -1) {
                        return i7;
                    }
                    int iH = (this.f50800g0 & 1) == 1 ? CodedOutputStream.h(1, this.f50801h0.getNumber()) : 0;
                    if ((this.f50800g0 & 2) == 2) {
                        iH += CodedOutputStream.A(2, this.f50802i0);
                    }
                    if ((this.f50800g0 & 4) == 4) {
                        iH += CodedOutputStream.l(3, this.f50803j0);
                    }
                    if ((this.f50800g0 & 8) == 8) {
                        iH += CodedOutputStream.f(4, this.f50804k0);
                    }
                    if ((this.f50800g0 & 16) == 16) {
                        iH += CodedOutputStream.o(5, this.f50805l0);
                    }
                    if ((this.f50800g0 & 32) == 32) {
                        iH += CodedOutputStream.o(6, this.f50806m0);
                    }
                    if ((this.f50800g0 & 64) == 64) {
                        iH += CodedOutputStream.o(7, this.f50807n0);
                    }
                    if ((this.f50800g0 & 128) == 128) {
                        iH += CodedOutputStream.s(8, this.f50808o0);
                    }
                    for (int i8 = 0; i8 < this.f50809p0.size(); i8++) {
                        iH += CodedOutputStream.s(9, (MessageLite) this.f50809p0.get(i8));
                    }
                    if ((this.f50800g0 & 512) == 512) {
                        iH += CodedOutputStream.o(10, this.f50811r0);
                    }
                    if ((this.f50800g0 & 256) == 256) {
                        iH += CodedOutputStream.o(11, this.f50810q0);
                    }
                    int size = iH + this.f50799f0.size();
                    this.f50813t0 = size;
                    return size;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    byte b7 = this.f50812s0;
                    if (b7 == 1) {
                        return true;
                    }
                    if (b7 == 0) {
                        return false;
                    }
                    if (R() && !D().isInitialized()) {
                        this.f50812s0 = (byte) 0;
                        return false;
                    }
                    for (int i7 = 0; i7 < G(); i7++) {
                        if (!F(i7).isInitialized()) {
                            this.f50812s0 = (byte) 0;
                            return false;
                        }
                    }
                    this.f50812s0 = (byte) 1;
                    return true;
                }

                private Value(GeneratedMessageLite.Builder builder) {
                    super(builder);
                    this.f50812s0 = (byte) -1;
                    this.f50813t0 = -1;
                    this.f50799f0 = builder.g();
                }

                private Value(boolean z6) {
                    this.f50812s0 = (byte) -1;
                    this.f50813t0 = -1;
                    this.f50799f0 = ByteString.f51489b;
                }

                private Value(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    this.f50812s0 = (byte) -1;
                    this.f50813t0 = -1;
                    b0();
                    ByteString.Output outputD = ByteString.D();
                    CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
                    boolean z6 = false;
                    char c7 = 0;
                    while (!z6) {
                        try {
                            try {
                                int iK = codedInputStream.K();
                                switch (iK) {
                                    case 0:
                                        break;
                                    case 8:
                                        int iN = codedInputStream.n();
                                        Type typeA = Type.a(iN);
                                        if (typeA == null) {
                                            codedOutputStreamJ.o0(iK);
                                            codedOutputStreamJ.o0(iN);
                                        } else {
                                            this.f50800g0 |= 1;
                                            this.f50801h0 = typeA;
                                            continue;
                                        }
                                        break;
                                    case 16:
                                        this.f50800g0 |= 2;
                                        this.f50802i0 = codedInputStream.H();
                                        continue;
                                    case 29:
                                        this.f50800g0 |= 4;
                                        this.f50803j0 = codedInputStream.q();
                                        continue;
                                    case 33:
                                        this.f50800g0 |= 8;
                                        this.f50804k0 = codedInputStream.m();
                                        continue;
                                    case 40:
                                        this.f50800g0 |= 16;
                                        this.f50805l0 = codedInputStream.s();
                                        continue;
                                    case 48:
                                        this.f50800g0 |= 32;
                                        this.f50806m0 = codedInputStream.s();
                                        continue;
                                    case 56:
                                        this.f50800g0 |= 64;
                                        this.f50807n0 = codedInputStream.s();
                                        continue;
                                    case 66:
                                        Builder builder = (this.f50800g0 & 128) == 128 ? this.f50808o0.toBuilder() : null;
                                        Annotation annotation = (Annotation) codedInputStream.u(Annotation.f50779m0, extensionRegistryLite);
                                        this.f50808o0 = annotation;
                                        if (builder != null) {
                                            builder.h(annotation);
                                            this.f50808o0 = builder.l();
                                        }
                                        this.f50800g0 |= 128;
                                        continue;
                                    case 74:
                                        if ((c7 & 256) != 256) {
                                            this.f50809p0 = new ArrayList();
                                            c7 = 256;
                                        }
                                        this.f50809p0.add(codedInputStream.u(f50798v0, extensionRegistryLite));
                                        continue;
                                    case 80:
                                        this.f50800g0 |= 512;
                                        this.f50811r0 = codedInputStream.s();
                                        continue;
                                    case 88:
                                        this.f50800g0 |= 256;
                                        this.f50810q0 = codedInputStream.s();
                                        continue;
                                    default:
                                        if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                            break;
                                        }
                                        break;
                                }
                                z6 = true;
                            } catch (InvalidProtocolBufferException e7) {
                                throw e7.n(this);
                            } catch (IOException e8) {
                                throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                            }
                        } catch (Throwable th) {
                            if ((c7 & 256) == 256) {
                                this.f50809p0 = Collections.unmodifiableList(this.f50809p0);
                            }
                            try {
                                codedOutputStreamJ.I();
                            } catch (IOException unused) {
                            } finally {
                                this.f50799f0 = outputD.l();
                            }
                            k();
                            throw th;
                        }
                    }
                    if ((c7 & 256) == 256) {
                        this.f50809p0 = Collections.unmodifiableList(this.f50809p0);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused2) {
                    } finally {
                        this.f50799f0 = outputD.l();
                    }
                    k();
                }
            }

            private Argument(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f50792j0 = (byte) -1;
                this.f50793k0 = -1;
                this.f50788f0 = builder.g();
            }

            private Argument(boolean z6) {
                this.f50792j0 = (byte) -1;
                this.f50793k0 = -1;
                this.f50788f0 = ByteString.f51489b;
            }

            private Argument(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.f50792j0 = (byte) -1;
                this.f50793k0 = -1;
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
                                    this.f50789g0 |= 1;
                                    this.f50790h0 = codedInputStream.s();
                                } else if (iK != 18) {
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    }
                                } else {
                                    Value.Builder builder = (this.f50789g0 & 2) == 2 ? this.f50791i0.toBuilder() : null;
                                    Value value = (Value) codedInputStream.u(Value.f50798v0, extensionRegistryLite);
                                    this.f50791i0 = value;
                                    if (builder != null) {
                                        builder.h(value);
                                        this.f50791i0 = builder.l();
                                    }
                                    this.f50789g0 |= 2;
                                }
                            }
                            z6 = true;
                        } catch (Throwable th) {
                            try {
                                codedOutputStreamJ.I();
                            } catch (IOException unused) {
                            } finally {
                                this.f50788f0 = outputD.l();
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
                    this.f50788f0 = outputD.l();
                }
                k();
            }
        }

        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        public static final class Builder extends GeneratedMessageLite.Builder<Annotation, Builder> implements AnnotationOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f50826f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f50827g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private List f50828h0 = Collections.emptyList();

            private Builder() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
                if ((this.f50826f0 & 2) != 2) {
                    this.f50828h0 = new ArrayList(this.f50828h0);
                    this.f50826f0 |= 2;
                }
            }

            private void p() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public Annotation build() {
                Annotation annotationL = l();
                if (annotationL.isInitialized()) {
                    return annotationL;
                }
                throw AbstractMessageLite.Builder.e(annotationL);
            }

            public Annotation l() {
                Annotation annotation = new Annotation(this);
                int i7 = (this.f50826f0 & 1) != 1 ? 0 : 1;
                annotation.f50782h0 = this.f50827g0;
                if ((this.f50826f0 & 2) == 2) {
                    this.f50828h0 = Collections.unmodifiableList(this.f50828h0);
                    this.f50826f0 &= -3;
                }
                annotation.f50783i0 = this.f50828h0;
                annotation.f50781g0 = i7;
                return annotation;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder h(Annotation annotation) {
                if (annotation == Annotation.x()) {
                    return this;
                }
                if (annotation.z()) {
                    s(annotation.y());
                }
                if (!annotation.f50783i0.isEmpty()) {
                    if (this.f50828h0.isEmpty()) {
                        this.f50828h0 = annotation.f50783i0;
                        this.f50826f0 &= -3;
                    } else {
                        o();
                        this.f50828h0.addAll(annotation.f50783i0);
                    }
                }
                i(g().c(annotation.f50780f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Annotation annotation = null;
                try {
                    try {
                        Annotation annotation2 = (Annotation) Annotation.f50779m0.d(codedInputStream, extensionRegistryLite);
                        if (annotation2 != null) {
                            h(annotation2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        Annotation annotation3 = (Annotation) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            annotation = annotation3;
                            if (annotation != null) {
                                h(annotation);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (annotation != null) {
                        h(annotation);
                    }
                    throw th;
                }
            }

            public Builder s(int i7) {
                this.f50826f0 |= 1;
                this.f50827g0 = i7;
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Annotation d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Annotation(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Annotation annotation = new Annotation(true);
            f50778l0 = annotation;
            annotation.A();
        }

        private void A() {
            this.f50782h0 = 0;
            this.f50783i0 = Collections.emptyList();
        }

        public static Builder B() {
            return Builder.n();
        }

        public static Builder C(Annotation annotation) {
            return B().h(annotation);
        }

        public static Annotation x() {
            return f50778l0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return B();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return C(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f50781g0 & 1) == 1) {
                codedOutputStream.a0(1, this.f50782h0);
            }
            for (int i7 = 0; i7 < this.f50783i0.size(); i7++) {
                codedOutputStream.d0(2, (MessageLite) this.f50783i0.get(i7));
            }
            codedOutputStream.i0(this.f50780f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f50779m0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f50785k0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f50781g0 & 1) == 1 ? CodedOutputStream.o(1, this.f50782h0) : 0;
            for (int i8 = 0; i8 < this.f50783i0.size(); i8++) {
                iO += CodedOutputStream.s(2, (MessageLite) this.f50783i0.get(i8));
            }
            int size = iO + this.f50780f0.size();
            this.f50785k0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f50784j0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            if (!z()) {
                this.f50784j0 = (byte) 0;
                return false;
            }
            for (int i7 = 0; i7 < v(); i7++) {
                if (!u(i7).isInitialized()) {
                    this.f50784j0 = (byte) 0;
                    return false;
                }
            }
            this.f50784j0 = (byte) 1;
            return true;
        }

        public Argument u(int i7) {
            return (Argument) this.f50783i0.get(i7);
        }

        public int v() {
            return this.f50783i0.size();
        }

        public List w() {
            return this.f50783i0;
        }

        public int y() {
            return this.f50782h0;
        }

        public boolean z() {
            return (this.f50781g0 & 1) == 1;
        }

        private Annotation(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f50784j0 = (byte) -1;
            this.f50785k0 = -1;
            this.f50780f0 = builder.g();
        }

        private Annotation(boolean z6) {
            this.f50784j0 = (byte) -1;
            this.f50785k0 = -1;
            this.f50780f0 = ByteString.f51489b;
        }

        private Annotation(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f50784j0 = (byte) -1;
            this.f50785k0 = -1;
            A();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            char c7 = 0;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f50781g0 |= 1;
                                this.f50782h0 = codedInputStream.s();
                            } else if (iK != 18) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                if ((c7 & 2) != 2) {
                                    this.f50783i0 = new ArrayList();
                                    c7 = 2;
                                }
                                this.f50783i0.add(codedInputStream.u(Argument.f50787m0, extensionRegistryLite));
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        if ((c7 & 2) == 2) {
                            this.f50783i0 = Collections.unmodifiableList(this.f50783i0);
                        }
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f50780f0 = outputD.l();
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
            if ((c7 & 2) == 2) {
                this.f50783i0 = Collections.unmodifiableList(this.f50783i0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f50780f0 = outputD.l();
            }
            k();
        }
    }

    public static final class Class extends GeneratedMessageLite.ExtendableMessage<Class> implements ClassOrBuilder {
        private static final Class O0;
        public static Parser P0 = new a();
        private int A0;
        private int B0;
        private Type C0;
        private int D0;
        private List E0;
        private int F0;
        private List G0;
        private List H0;
        private int I0;
        private TypeTable J0;
        private List K0;
        private VersionRequirementTable L0;
        private byte M0;
        private int N0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f50829g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f50830h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f50831i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private int f50832j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f50833k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private List f50834l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private List f50835m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private List f50836n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private int f50837o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        private List f50838p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        private int f50839q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private List f50840r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        private List f50841s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        private int f50842t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        private List f50843u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        private List f50844v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        private List f50845w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        private List f50846x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        private List f50847y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        private List f50848z0;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Class, Builder> implements ClassOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f50849h0;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private int f50851j0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private int f50852k0;

            /* JADX INFO: renamed from: x0, reason: collision with root package name */
            private int f50865x0;

            /* JADX INFO: renamed from: z0, reason: collision with root package name */
            private int f50867z0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private int f50850i0 = 6;

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private List f50853l0 = Collections.emptyList();

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private List f50854m0 = Collections.emptyList();

            /* JADX INFO: renamed from: n0, reason: collision with root package name */
            private List f50855n0 = Collections.emptyList();

            /* JADX INFO: renamed from: o0, reason: collision with root package name */
            private List f50856o0 = Collections.emptyList();

            /* JADX INFO: renamed from: p0, reason: collision with root package name */
            private List f50857p0 = Collections.emptyList();

            /* JADX INFO: renamed from: q0, reason: collision with root package name */
            private List f50858q0 = Collections.emptyList();

            /* JADX INFO: renamed from: r0, reason: collision with root package name */
            private List f50859r0 = Collections.emptyList();

            /* JADX INFO: renamed from: s0, reason: collision with root package name */
            private List f50860s0 = Collections.emptyList();

            /* JADX INFO: renamed from: t0, reason: collision with root package name */
            private List f50861t0 = Collections.emptyList();

            /* JADX INFO: renamed from: u0, reason: collision with root package name */
            private List f50862u0 = Collections.emptyList();

            /* JADX INFO: renamed from: v0, reason: collision with root package name */
            private List f50863v0 = Collections.emptyList();

            /* JADX INFO: renamed from: w0, reason: collision with root package name */
            private List f50864w0 = Collections.emptyList();

            /* JADX INFO: renamed from: y0, reason: collision with root package name */
            private Type f50866y0 = Type.V();
            private List A0 = Collections.emptyList();
            private List B0 = Collections.emptyList();
            private List C0 = Collections.emptyList();
            private TypeTable D0 = TypeTable.u();
            private List E0 = Collections.emptyList();
            private VersionRequirementTable F0 = VersionRequirementTable.s();

            private Builder() {
                L();
            }

            private void A() {
                if ((this.f50849h0 & 262144) != 262144) {
                    this.A0 = new ArrayList(this.A0);
                    this.f50849h0 |= 262144;
                }
            }

            private void B() {
                if ((this.f50849h0 & 1048576) != 1048576) {
                    this.C0 = new ArrayList(this.C0);
                    this.f50849h0 |= 1048576;
                }
            }

            private void C() {
                if ((this.f50849h0 & 524288) != 524288) {
                    this.B0 = new ArrayList(this.B0);
                    this.f50849h0 |= 524288;
                }
            }

            private void D() {
                if ((this.f50849h0 & 64) != 64) {
                    this.f50856o0 = new ArrayList(this.f50856o0);
                    this.f50849h0 |= 64;
                }
            }

            private void E() {
                if ((this.f50849h0 & 2048) != 2048) {
                    this.f50861t0 = new ArrayList(this.f50861t0);
                    this.f50849h0 |= 2048;
                }
            }

            private void F() {
                if ((this.f50849h0 & 16384) != 16384) {
                    this.f50864w0 = new ArrayList(this.f50864w0);
                    this.f50849h0 |= 16384;
                }
            }

            private void G() {
                if ((this.f50849h0 & 32) != 32) {
                    this.f50855n0 = new ArrayList(this.f50855n0);
                    this.f50849h0 |= 32;
                }
            }

            private void H() {
                if ((this.f50849h0 & 16) != 16) {
                    this.f50854m0 = new ArrayList(this.f50854m0);
                    this.f50849h0 |= 16;
                }
            }

            private void I() {
                if ((this.f50849h0 & 4096) != 4096) {
                    this.f50862u0 = new ArrayList(this.f50862u0);
                    this.f50849h0 |= 4096;
                }
            }

            private void J() {
                if ((this.f50849h0 & 8) != 8) {
                    this.f50853l0 = new ArrayList(this.f50853l0);
                    this.f50849h0 |= 8;
                }
            }

            private void K() {
                if ((this.f50849h0 & 4194304) != 4194304) {
                    this.E0 = new ArrayList(this.E0);
                    this.f50849h0 |= 4194304;
                }
            }

            private void L() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
                if ((this.f50849h0 & 512) != 512) {
                    this.f50859r0 = new ArrayList(this.f50859r0);
                    this.f50849h0 |= 512;
                }
            }

            private void u() {
                if ((this.f50849h0 & 256) != 256) {
                    this.f50858q0 = new ArrayList(this.f50858q0);
                    this.f50849h0 |= 256;
                }
            }

            private void x() {
                if ((this.f50849h0 & 128) != 128) {
                    this.f50857p0 = new ArrayList(this.f50857p0);
                    this.f50849h0 |= 128;
                }
            }

            private void y() {
                if ((this.f50849h0 & 8192) != 8192) {
                    this.f50863v0 = new ArrayList(this.f50863v0);
                    this.f50849h0 |= 8192;
                }
            }

            private void z() {
                if ((this.f50849h0 & 1024) != 1024) {
                    this.f50860s0 = new ArrayList(this.f50860s0);
                    this.f50849h0 |= 1024;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public Builder h(Class r6) {
                if (r6 == Class.w0()) {
                    return this;
                }
                if (r6.j1()) {
                    S(r6.B0());
                }
                if (r6.k1()) {
                    T(r6.C0());
                }
                if (r6.i1()) {
                    R(r6.o0());
                }
                if (!r6.f50834l0.isEmpty()) {
                    if (this.f50853l0.isEmpty()) {
                        this.f50853l0 = r6.f50834l0;
                        this.f50849h0 &= -9;
                    } else {
                        J();
                        this.f50853l0.addAll(r6.f50834l0);
                    }
                }
                if (!r6.f50835m0.isEmpty()) {
                    if (this.f50854m0.isEmpty()) {
                        this.f50854m0 = r6.f50835m0;
                        this.f50849h0 &= -17;
                    } else {
                        H();
                        this.f50854m0.addAll(r6.f50835m0);
                    }
                }
                if (!r6.f50836n0.isEmpty()) {
                    if (this.f50855n0.isEmpty()) {
                        this.f50855n0 = r6.f50836n0;
                        this.f50849h0 &= -33;
                    } else {
                        G();
                        this.f50855n0.addAll(r6.f50836n0);
                    }
                }
                if (!r6.f50838p0.isEmpty()) {
                    if (this.f50856o0.isEmpty()) {
                        this.f50856o0 = r6.f50838p0;
                        this.f50849h0 &= -65;
                    } else {
                        D();
                        this.f50856o0.addAll(r6.f50838p0);
                    }
                }
                if (!r6.f50840r0.isEmpty()) {
                    if (this.f50857p0.isEmpty()) {
                        this.f50857p0 = r6.f50840r0;
                        this.f50849h0 &= -129;
                    } else {
                        x();
                        this.f50857p0.addAll(r6.f50840r0);
                    }
                }
                if (!r6.f50841s0.isEmpty()) {
                    if (this.f50858q0.isEmpty()) {
                        this.f50858q0 = r6.f50841s0;
                        this.f50849h0 &= -257;
                    } else {
                        u();
                        this.f50858q0.addAll(r6.f50841s0);
                    }
                }
                if (!r6.f50843u0.isEmpty()) {
                    if (this.f50859r0.isEmpty()) {
                        this.f50859r0 = r6.f50843u0;
                        this.f50849h0 &= -513;
                    } else {
                        t();
                        this.f50859r0.addAll(r6.f50843u0);
                    }
                }
                if (!r6.f50844v0.isEmpty()) {
                    if (this.f50860s0.isEmpty()) {
                        this.f50860s0 = r6.f50844v0;
                        this.f50849h0 &= -1025;
                    } else {
                        z();
                        this.f50860s0.addAll(r6.f50844v0);
                    }
                }
                if (!r6.f50845w0.isEmpty()) {
                    if (this.f50861t0.isEmpty()) {
                        this.f50861t0 = r6.f50845w0;
                        this.f50849h0 &= -2049;
                    } else {
                        E();
                        this.f50861t0.addAll(r6.f50845w0);
                    }
                }
                if (!r6.f50846x0.isEmpty()) {
                    if (this.f50862u0.isEmpty()) {
                        this.f50862u0 = r6.f50846x0;
                        this.f50849h0 &= -4097;
                    } else {
                        I();
                        this.f50862u0.addAll(r6.f50846x0);
                    }
                }
                if (!r6.f50847y0.isEmpty()) {
                    if (this.f50863v0.isEmpty()) {
                        this.f50863v0 = r6.f50847y0;
                        this.f50849h0 &= -8193;
                    } else {
                        y();
                        this.f50863v0.addAll(r6.f50847y0);
                    }
                }
                if (!r6.f50848z0.isEmpty()) {
                    if (this.f50864w0.isEmpty()) {
                        this.f50864w0 = r6.f50848z0;
                        this.f50849h0 &= -16385;
                    } else {
                        F();
                        this.f50864w0.addAll(r6.f50848z0);
                    }
                }
                if (r6.l1()) {
                    U(r6.G0());
                }
                if (r6.m1()) {
                    O(r6.H0());
                }
                if (r6.n1()) {
                    V(r6.I0());
                }
                if (!r6.E0.isEmpty()) {
                    if (this.A0.isEmpty()) {
                        this.A0 = r6.E0;
                        this.f50849h0 &= -262145;
                    } else {
                        A();
                        this.A0.addAll(r6.E0);
                    }
                }
                if (!r6.G0.isEmpty()) {
                    if (this.B0.isEmpty()) {
                        this.B0 = r6.G0;
                        this.f50849h0 &= -524289;
                    } else {
                        C();
                        this.B0.addAll(r6.G0);
                    }
                }
                if (!r6.H0.isEmpty()) {
                    if (this.C0.isEmpty()) {
                        this.C0 = r6.H0;
                        this.f50849h0 &= -1048577;
                    } else {
                        B();
                        this.C0.addAll(r6.H0);
                    }
                }
                if (r6.o1()) {
                    P(r6.f1());
                }
                if (!r6.K0.isEmpty()) {
                    if (this.E0.isEmpty()) {
                        this.E0 = r6.K0;
                        this.f50849h0 &= -4194305;
                    } else {
                        K();
                        this.E0.addAll(r6.K0);
                    }
                }
                if (r6.p1()) {
                    Q(r6.h1());
                }
                n(r6);
                i(g().c(r6.f50829g0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Class r6 = null;
                try {
                    try {
                        Class r7 = (Class) Class.P0.d(codedInputStream, extensionRegistryLite);
                        if (r7 != null) {
                            h(r7);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        Class r8 = (Class) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            r6 = r8;
                            if (r6 != null) {
                                h(r6);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (r6 != null) {
                        h(r6);
                    }
                    throw th;
                }
            }

            public Builder O(Type type) {
                if ((this.f50849h0 & 65536) != 65536 || this.f50866y0 == Type.V()) {
                    this.f50866y0 = type;
                } else {
                    this.f50866y0 = Type.w0(this.f50866y0).h(type).q();
                }
                this.f50849h0 |= 65536;
                return this;
            }

            public Builder P(TypeTable typeTable) {
                if ((this.f50849h0 & 2097152) != 2097152 || this.D0 == TypeTable.u()) {
                    this.D0 = typeTable;
                } else {
                    this.D0 = TypeTable.C(this.D0).h(typeTable).l();
                }
                this.f50849h0 |= 2097152;
                return this;
            }

            public Builder Q(VersionRequirementTable versionRequirementTable) {
                if ((this.f50849h0 & 8388608) != 8388608 || this.F0 == VersionRequirementTable.s()) {
                    this.F0 = versionRequirementTable;
                } else {
                    this.F0 = VersionRequirementTable.x(this.F0).h(versionRequirementTable).l();
                }
                this.f50849h0 |= 8388608;
                return this;
            }

            public Builder R(int i7) {
                this.f50849h0 |= 4;
                this.f50852k0 = i7;
                return this;
            }

            public Builder S(int i7) {
                this.f50849h0 |= 1;
                this.f50850i0 = i7;
                return this;
            }

            public Builder T(int i7) {
                this.f50849h0 |= 2;
                this.f50851j0 = i7;
                return this;
            }

            public Builder U(int i7) {
                this.f50849h0 |= 32768;
                this.f50865x0 = i7;
                return this;
            }

            public Builder V(int i7) {
                this.f50849h0 |= 131072;
                this.f50867z0 = i7;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public Class build() {
                Class classQ = q();
                if (classQ.isInitialized()) {
                    return classQ;
                }
                throw AbstractMessageLite.Builder.e(classQ);
            }

            public Class q() {
                Class r6 = new Class(this);
                int i7 = this.f50849h0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                r6.f50831i0 = this.f50850i0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                r6.f50832j0 = this.f50851j0;
                if ((i7 & 4) == 4) {
                    i8 |= 4;
                }
                r6.f50833k0 = this.f50852k0;
                if ((this.f50849h0 & 8) == 8) {
                    this.f50853l0 = Collections.unmodifiableList(this.f50853l0);
                    this.f50849h0 &= -9;
                }
                r6.f50834l0 = this.f50853l0;
                if ((this.f50849h0 & 16) == 16) {
                    this.f50854m0 = Collections.unmodifiableList(this.f50854m0);
                    this.f50849h0 &= -17;
                }
                r6.f50835m0 = this.f50854m0;
                if ((this.f50849h0 & 32) == 32) {
                    this.f50855n0 = Collections.unmodifiableList(this.f50855n0);
                    this.f50849h0 &= -33;
                }
                r6.f50836n0 = this.f50855n0;
                if ((this.f50849h0 & 64) == 64) {
                    this.f50856o0 = Collections.unmodifiableList(this.f50856o0);
                    this.f50849h0 &= -65;
                }
                r6.f50838p0 = this.f50856o0;
                if ((this.f50849h0 & 128) == 128) {
                    this.f50857p0 = Collections.unmodifiableList(this.f50857p0);
                    this.f50849h0 &= -129;
                }
                r6.f50840r0 = this.f50857p0;
                if ((this.f50849h0 & 256) == 256) {
                    this.f50858q0 = Collections.unmodifiableList(this.f50858q0);
                    this.f50849h0 &= -257;
                }
                r6.f50841s0 = this.f50858q0;
                if ((this.f50849h0 & 512) == 512) {
                    this.f50859r0 = Collections.unmodifiableList(this.f50859r0);
                    this.f50849h0 &= -513;
                }
                r6.f50843u0 = this.f50859r0;
                if ((this.f50849h0 & 1024) == 1024) {
                    this.f50860s0 = Collections.unmodifiableList(this.f50860s0);
                    this.f50849h0 &= -1025;
                }
                r6.f50844v0 = this.f50860s0;
                if ((this.f50849h0 & 2048) == 2048) {
                    this.f50861t0 = Collections.unmodifiableList(this.f50861t0);
                    this.f50849h0 &= -2049;
                }
                r6.f50845w0 = this.f50861t0;
                if ((this.f50849h0 & 4096) == 4096) {
                    this.f50862u0 = Collections.unmodifiableList(this.f50862u0);
                    this.f50849h0 &= -4097;
                }
                r6.f50846x0 = this.f50862u0;
                if ((this.f50849h0 & 8192) == 8192) {
                    this.f50863v0 = Collections.unmodifiableList(this.f50863v0);
                    this.f50849h0 &= -8193;
                }
                r6.f50847y0 = this.f50863v0;
                if ((this.f50849h0 & 16384) == 16384) {
                    this.f50864w0 = Collections.unmodifiableList(this.f50864w0);
                    this.f50849h0 &= -16385;
                }
                r6.f50848z0 = this.f50864w0;
                if ((i7 & 32768) == 32768) {
                    i8 |= 8;
                }
                r6.B0 = this.f50865x0;
                if ((i7 & 65536) == 65536) {
                    i8 |= 16;
                }
                r6.C0 = this.f50866y0;
                if ((i7 & 131072) == 131072) {
                    i8 |= 32;
                }
                r6.D0 = this.f50867z0;
                if ((this.f50849h0 & 262144) == 262144) {
                    this.A0 = Collections.unmodifiableList(this.A0);
                    this.f50849h0 &= -262145;
                }
                r6.E0 = this.A0;
                if ((this.f50849h0 & 524288) == 524288) {
                    this.B0 = Collections.unmodifiableList(this.B0);
                    this.f50849h0 &= -524289;
                }
                r6.G0 = this.B0;
                if ((this.f50849h0 & 1048576) == 1048576) {
                    this.C0 = Collections.unmodifiableList(this.C0);
                    this.f50849h0 &= -1048577;
                }
                r6.H0 = this.C0;
                if ((i7 & 2097152) == 2097152) {
                    i8 |= 64;
                }
                r6.J0 = this.D0;
                if ((this.f50849h0 & 4194304) == 4194304) {
                    this.E0 = Collections.unmodifiableList(this.E0);
                    this.f50849h0 &= -4194305;
                }
                r6.K0 = this.E0;
                if ((i7 & 8388608) == 8388608) {
                    i8 |= 128;
                }
                r6.L0 = this.F0;
                r6.f50830h0 = i8;
                return r6;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }
        }

        public enum Kind implements Internal.EnumLite {
            CLASS(0, 0),
            INTERFACE(1, 1),
            ENUM_CLASS(2, 2),
            ENUM_ENTRY(3, 3),
            ANNOTATION_CLASS(4, 4),
            OBJECT(5, 5),
            COMPANION_OBJECT(6, 6);

            private static Internal.EnumLiteMap<Kind> internalValueMap = new a();
            private final int value;

            static class a implements Internal.EnumLiteMap {
                a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Kind findValueByNumber(int i7) {
                    return Kind.a(i7);
                }
            }

            Kind(int i7, int i8) {
                this.value = i8;
            }

            public static Kind a(int i7) {
                switch (i7) {
                    case 0:
                        return CLASS;
                    case 1:
                        return INTERFACE;
                    case 2:
                        return ENUM_CLASS;
                    case 3:
                        return ENUM_ENTRY;
                    case 4:
                        return ANNOTATION_CLASS;
                    case 5:
                        return OBJECT;
                    case 6:
                        return COMPANION_OBJECT;
                    default:
                        return null;
                }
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
            public Class d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Class(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Class r6 = new Class(true);
            O0 = r6;
            r6.q1();
        }

        private void q1() {
            this.f50831i0 = 6;
            this.f50832j0 = 0;
            this.f50833k0 = 0;
            this.f50834l0 = Collections.emptyList();
            this.f50835m0 = Collections.emptyList();
            this.f50836n0 = Collections.emptyList();
            this.f50838p0 = Collections.emptyList();
            this.f50840r0 = Collections.emptyList();
            this.f50841s0 = Collections.emptyList();
            this.f50843u0 = Collections.emptyList();
            this.f50844v0 = Collections.emptyList();
            this.f50845w0 = Collections.emptyList();
            this.f50846x0 = Collections.emptyList();
            this.f50847y0 = Collections.emptyList();
            this.f50848z0 = Collections.emptyList();
            this.B0 = 0;
            this.C0 = Type.V();
            this.D0 = 0;
            this.E0 = Collections.emptyList();
            this.G0 = Collections.emptyList();
            this.H0 = Collections.emptyList();
            this.J0 = TypeTable.u();
            this.K0 = Collections.emptyList();
            this.L0 = VersionRequirementTable.s();
        }

        public static Builder r1() {
            return Builder.s();
        }

        public static Builder s1(Class r6) {
            return r1().h(r6);
        }

        public static Class u1(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Class) P0.b(inputStream, extensionRegistryLite);
        }

        public static Class w0() {
            return O0;
        }

        public List A0() {
            return this.f50847y0;
        }

        public int B0() {
            return this.f50831i0;
        }

        public int C0() {
            return this.f50832j0;
        }

        public Function D0(int i7) {
            return (Function) this.f50844v0.get(i7);
        }

        public int E0() {
            return this.f50844v0.size();
        }

        public List F0() {
            return this.f50844v0;
        }

        public int G0() {
            return this.B0;
        }

        public Type H0() {
            return this.C0;
        }

        public int I0() {
            return this.D0;
        }

        public int J0() {
            return this.E0.size();
        }

        public List K0() {
            return this.E0;
        }

        public Type L0(int i7) {
            return (Type) this.G0.get(i7);
        }

        public int M0() {
            return this.G0.size();
        }

        public int N0() {
            return this.H0.size();
        }

        public List O0() {
            return this.H0;
        }

        public List P0() {
            return this.G0;
        }

        public List Q0() {
            return this.f50838p0;
        }

        public Property R0(int i7) {
            return (Property) this.f50845w0.get(i7);
        }

        public int S0() {
            return this.f50845w0.size();
        }

        public List T0() {
            return this.f50845w0;
        }

        public List U0() {
            return this.f50848z0;
        }

        public Type V0(int i7) {
            return (Type) this.f50835m0.get(i7);
        }

        public int W0() {
            return this.f50835m0.size();
        }

        public List X0() {
            return this.f50836n0;
        }

        public List Y0() {
            return this.f50835m0;
        }

        public TypeAlias Z0(int i7) {
            return (TypeAlias) this.f50846x0.get(i7);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            if ((this.f50830h0 & 1) == 1) {
                codedOutputStream.a0(1, this.f50831i0);
            }
            if (X0().size() > 0) {
                codedOutputStream.o0(18);
                codedOutputStream.o0(this.f50837o0);
            }
            for (int i7 = 0; i7 < this.f50836n0.size(); i7++) {
                codedOutputStream.b0(((Integer) this.f50836n0.get(i7)).intValue());
            }
            if ((this.f50830h0 & 2) == 2) {
                codedOutputStream.a0(3, this.f50832j0);
            }
            if ((this.f50830h0 & 4) == 4) {
                codedOutputStream.a0(4, this.f50833k0);
            }
            for (int i8 = 0; i8 < this.f50834l0.size(); i8++) {
                codedOutputStream.d0(5, (MessageLite) this.f50834l0.get(i8));
            }
            for (int i9 = 0; i9 < this.f50835m0.size(); i9++) {
                codedOutputStream.d0(6, (MessageLite) this.f50835m0.get(i9));
            }
            if (Q0().size() > 0) {
                codedOutputStream.o0(58);
                codedOutputStream.o0(this.f50839q0);
            }
            for (int i10 = 0; i10 < this.f50838p0.size(); i10++) {
                codedOutputStream.b0(((Integer) this.f50838p0.get(i10)).intValue());
            }
            for (int i11 = 0; i11 < this.f50843u0.size(); i11++) {
                codedOutputStream.d0(8, (MessageLite) this.f50843u0.get(i11));
            }
            for (int i12 = 0; i12 < this.f50844v0.size(); i12++) {
                codedOutputStream.d0(9, (MessageLite) this.f50844v0.get(i12));
            }
            for (int i13 = 0; i13 < this.f50845w0.size(); i13++) {
                codedOutputStream.d0(10, (MessageLite) this.f50845w0.get(i13));
            }
            for (int i14 = 0; i14 < this.f50846x0.size(); i14++) {
                codedOutputStream.d0(11, (MessageLite) this.f50846x0.get(i14));
            }
            for (int i15 = 0; i15 < this.f50847y0.size(); i15++) {
                codedOutputStream.d0(13, (MessageLite) this.f50847y0.get(i15));
            }
            if (U0().size() > 0) {
                codedOutputStream.o0(130);
                codedOutputStream.o0(this.A0);
            }
            for (int i16 = 0; i16 < this.f50848z0.size(); i16++) {
                codedOutputStream.b0(((Integer) this.f50848z0.get(i16)).intValue());
            }
            if ((this.f50830h0 & 8) == 8) {
                codedOutputStream.a0(17, this.B0);
            }
            if ((this.f50830h0 & 16) == 16) {
                codedOutputStream.d0(18, this.C0);
            }
            if ((this.f50830h0 & 32) == 32) {
                codedOutputStream.a0(19, this.D0);
            }
            for (int i17 = 0; i17 < this.f50840r0.size(); i17++) {
                codedOutputStream.d0(20, (MessageLite) this.f50840r0.get(i17));
            }
            if (u0().size() > 0) {
                codedOutputStream.o0(170);
                codedOutputStream.o0(this.f50842t0);
            }
            for (int i18 = 0; i18 < this.f50841s0.size(); i18++) {
                codedOutputStream.b0(((Integer) this.f50841s0.get(i18)).intValue());
            }
            if (K0().size() > 0) {
                codedOutputStream.o0(178);
                codedOutputStream.o0(this.F0);
            }
            for (int i19 = 0; i19 < this.E0.size(); i19++) {
                codedOutputStream.b0(((Integer) this.E0.get(i19)).intValue());
            }
            for (int i20 = 0; i20 < this.G0.size(); i20++) {
                codedOutputStream.d0(23, (MessageLite) this.G0.get(i20));
            }
            if (O0().size() > 0) {
                codedOutputStream.o0(194);
                codedOutputStream.o0(this.I0);
            }
            for (int i21 = 0; i21 < this.H0.size(); i21++) {
                codedOutputStream.b0(((Integer) this.H0.get(i21)).intValue());
            }
            if ((this.f50830h0 & 64) == 64) {
                codedOutputStream.d0(30, this.J0);
            }
            for (int i22 = 0; i22 < this.K0.size(); i22++) {
                codedOutputStream.a0(31, ((Integer) this.K0.get(i22)).intValue());
            }
            if ((this.f50830h0 & 128) == 128) {
                codedOutputStream.d0(32, this.L0);
            }
            extensionWriterW.a(19000, codedOutputStream);
            codedOutputStream.i0(this.f50829g0);
        }

        public int a1() {
            return this.f50846x0.size();
        }

        public List b1() {
            return this.f50846x0;
        }

        public TypeParameter c1(int i7) {
            return (TypeParameter) this.f50834l0.get(i7);
        }

        public int d1() {
            return this.f50834l0.size();
        }

        public List e1() {
            return this.f50834l0;
        }

        public TypeTable f1() {
            return this.J0;
        }

        public List g1() {
            return this.K0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return P0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.N0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f50830h0 & 1) == 1 ? CodedOutputStream.o(1, this.f50831i0) : 0;
            int iP = 0;
            for (int i8 = 0; i8 < this.f50836n0.size(); i8++) {
                iP += CodedOutputStream.p(((Integer) this.f50836n0.get(i8)).intValue());
            }
            int iS = iO + iP;
            if (!X0().isEmpty()) {
                iS = iS + 1 + CodedOutputStream.p(iP);
            }
            this.f50837o0 = iP;
            if ((this.f50830h0 & 2) == 2) {
                iS += CodedOutputStream.o(3, this.f50832j0);
            }
            if ((this.f50830h0 & 4) == 4) {
                iS += CodedOutputStream.o(4, this.f50833k0);
            }
            for (int i9 = 0; i9 < this.f50834l0.size(); i9++) {
                iS += CodedOutputStream.s(5, (MessageLite) this.f50834l0.get(i9));
            }
            for (int i10 = 0; i10 < this.f50835m0.size(); i10++) {
                iS += CodedOutputStream.s(6, (MessageLite) this.f50835m0.get(i10));
            }
            int iP2 = 0;
            for (int i11 = 0; i11 < this.f50838p0.size(); i11++) {
                iP2 += CodedOutputStream.p(((Integer) this.f50838p0.get(i11)).intValue());
            }
            int iS2 = iS + iP2;
            if (!Q0().isEmpty()) {
                iS2 = iS2 + 1 + CodedOutputStream.p(iP2);
            }
            this.f50839q0 = iP2;
            for (int i12 = 0; i12 < this.f50843u0.size(); i12++) {
                iS2 += CodedOutputStream.s(8, (MessageLite) this.f50843u0.get(i12));
            }
            for (int i13 = 0; i13 < this.f50844v0.size(); i13++) {
                iS2 += CodedOutputStream.s(9, (MessageLite) this.f50844v0.get(i13));
            }
            for (int i14 = 0; i14 < this.f50845w0.size(); i14++) {
                iS2 += CodedOutputStream.s(10, (MessageLite) this.f50845w0.get(i14));
            }
            for (int i15 = 0; i15 < this.f50846x0.size(); i15++) {
                iS2 += CodedOutputStream.s(11, (MessageLite) this.f50846x0.get(i15));
            }
            for (int i16 = 0; i16 < this.f50847y0.size(); i16++) {
                iS2 += CodedOutputStream.s(13, (MessageLite) this.f50847y0.get(i16));
            }
            int iP3 = 0;
            for (int i17 = 0; i17 < this.f50848z0.size(); i17++) {
                iP3 += CodedOutputStream.p(((Integer) this.f50848z0.get(i17)).intValue());
            }
            int iS3 = iS2 + iP3;
            if (!U0().isEmpty()) {
                iS3 = iS3 + 2 + CodedOutputStream.p(iP3);
            }
            this.A0 = iP3;
            if ((this.f50830h0 & 8) == 8) {
                iS3 += CodedOutputStream.o(17, this.B0);
            }
            if ((this.f50830h0 & 16) == 16) {
                iS3 += CodedOutputStream.s(18, this.C0);
            }
            if ((this.f50830h0 & 32) == 32) {
                iS3 += CodedOutputStream.o(19, this.D0);
            }
            for (int i18 = 0; i18 < this.f50840r0.size(); i18++) {
                iS3 += CodedOutputStream.s(20, (MessageLite) this.f50840r0.get(i18));
            }
            int iP4 = 0;
            for (int i19 = 0; i19 < this.f50841s0.size(); i19++) {
                iP4 += CodedOutputStream.p(((Integer) this.f50841s0.get(i19)).intValue());
            }
            int iP5 = iS3 + iP4;
            if (!u0().isEmpty()) {
                iP5 = iP5 + 2 + CodedOutputStream.p(iP4);
            }
            this.f50842t0 = iP4;
            int iP6 = 0;
            for (int i20 = 0; i20 < this.E0.size(); i20++) {
                iP6 += CodedOutputStream.p(((Integer) this.E0.get(i20)).intValue());
            }
            int iS4 = iP5 + iP6;
            if (!K0().isEmpty()) {
                iS4 = iS4 + 2 + CodedOutputStream.p(iP6);
            }
            this.F0 = iP6;
            for (int i21 = 0; i21 < this.G0.size(); i21++) {
                iS4 += CodedOutputStream.s(23, (MessageLite) this.G0.get(i21));
            }
            int iP7 = 0;
            for (int i22 = 0; i22 < this.H0.size(); i22++) {
                iP7 += CodedOutputStream.p(((Integer) this.H0.get(i22)).intValue());
            }
            int iS5 = iS4 + iP7;
            if (!O0().isEmpty()) {
                iS5 = iS5 + 2 + CodedOutputStream.p(iP7);
            }
            this.I0 = iP7;
            if ((this.f50830h0 & 64) == 64) {
                iS5 += CodedOutputStream.s(30, this.J0);
            }
            int iP8 = 0;
            for (int i23 = 0; i23 < this.K0.size(); i23++) {
                iP8 += CodedOutputStream.p(((Integer) this.K0.get(i23)).intValue());
            }
            int size = iS5 + iP8 + (g1().size() * 2);
            if ((this.f50830h0 & 128) == 128) {
                size += CodedOutputStream.s(32, this.L0);
            }
            int iR = size + r() + this.f50829g0.size();
            this.N0 = iR;
            return iR;
        }

        public VersionRequirementTable h1() {
            return this.L0;
        }

        public boolean i1() {
            return (this.f50830h0 & 4) == 4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.M0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            if (!k1()) {
                this.M0 = (byte) 0;
                return false;
            }
            for (int i7 = 0; i7 < d1(); i7++) {
                if (!c1(i7).isInitialized()) {
                    this.M0 = (byte) 0;
                    return false;
                }
            }
            for (int i8 = 0; i8 < W0(); i8++) {
                if (!V0(i8).isInitialized()) {
                    this.M0 = (byte) 0;
                    return false;
                }
            }
            for (int i9 = 0; i9 < t0(); i9++) {
                if (!s0(i9).isInitialized()) {
                    this.M0 = (byte) 0;
                    return false;
                }
            }
            for (int i10 = 0; i10 < q0(); i10++) {
                if (!p0(i10).isInitialized()) {
                    this.M0 = (byte) 0;
                    return false;
                }
            }
            for (int i11 = 0; i11 < E0(); i11++) {
                if (!D0(i11).isInitialized()) {
                    this.M0 = (byte) 0;
                    return false;
                }
            }
            for (int i12 = 0; i12 < S0(); i12++) {
                if (!R0(i12).isInitialized()) {
                    this.M0 = (byte) 0;
                    return false;
                }
            }
            for (int i13 = 0; i13 < a1(); i13++) {
                if (!Z0(i13).isInitialized()) {
                    this.M0 = (byte) 0;
                    return false;
                }
            }
            for (int i14 = 0; i14 < z0(); i14++) {
                if (!y0(i14).isInitialized()) {
                    this.M0 = (byte) 0;
                    return false;
                }
            }
            if (m1() && !H0().isInitialized()) {
                this.M0 = (byte) 0;
                return false;
            }
            for (int i15 = 0; i15 < M0(); i15++) {
                if (!L0(i15).isInitialized()) {
                    this.M0 = (byte) 0;
                    return false;
                }
            }
            if (o1() && !f1().isInitialized()) {
                this.M0 = (byte) 0;
                return false;
            }
            if (q()) {
                this.M0 = (byte) 1;
                return true;
            }
            this.M0 = (byte) 0;
            return false;
        }

        public boolean j1() {
            return (this.f50830h0 & 1) == 1;
        }

        public boolean k1() {
            return (this.f50830h0 & 2) == 2;
        }

        public boolean l1() {
            return (this.f50830h0 & 8) == 8;
        }

        public boolean m1() {
            return (this.f50830h0 & 16) == 16;
        }

        public boolean n1() {
            return (this.f50830h0 & 32) == 32;
        }

        public int o0() {
            return this.f50833k0;
        }

        public boolean o1() {
            return (this.f50830h0 & 64) == 64;
        }

        public Constructor p0(int i7) {
            return (Constructor) this.f50843u0.get(i7);
        }

        public boolean p1() {
            return (this.f50830h0 & 128) == 128;
        }

        public int q0() {
            return this.f50843u0.size();
        }

        public List r0() {
            return this.f50843u0;
        }

        public Type s0(int i7) {
            return (Type) this.f50840r0.get(i7);
        }

        public int t0() {
            return this.f50840r0.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return r1();
        }

        public List u0() {
            return this.f50841s0;
        }

        public List v0() {
            return this.f50840r0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return s1(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
        public Class getDefaultInstanceForType() {
            return O0;
        }

        public EnumEntry y0(int i7) {
            return (EnumEntry) this.f50847y0.get(i7);
        }

        public int z0() {
            return this.f50847y0.size();
        }

        private Class(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f50837o0 = -1;
            this.f50839q0 = -1;
            this.f50842t0 = -1;
            this.A0 = -1;
            this.F0 = -1;
            this.I0 = -1;
            this.M0 = (byte) -1;
            this.N0 = -1;
            this.f50829g0 = extendableBuilder.g();
        }

        private Class(boolean z6) {
            this.f50837o0 = -1;
            this.f50839q0 = -1;
            this.f50842t0 = -1;
            this.A0 = -1;
            this.F0 = -1;
            this.I0 = -1;
            this.M0 = (byte) -1;
            this.N0 = -1;
            this.f50829g0 = ByteString.f51489b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Class(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            boolean z6;
            this.f50837o0 = -1;
            this.f50839q0 = -1;
            this.f50842t0 = -1;
            this.A0 = -1;
            this.F0 = -1;
            this.I0 = -1;
            this.M0 = (byte) -1;
            this.N0 = -1;
            q1();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z7 = false;
            int i7 = 0;
            while (!z7) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        switch (iK) {
                            case 0:
                                z6 = true;
                                z7 = true;
                                continue;
                            case 8:
                                z6 = true;
                                this.f50830h0 |= 1;
                                this.f50831i0 = codedInputStream.s();
                                continue;
                            case 16:
                                if ((i7 & 32) != 32) {
                                    this.f50836n0 = new ArrayList();
                                    i7 |= 32;
                                }
                                this.f50836n0.add(Integer.valueOf(codedInputStream.s()));
                                break;
                            case 18:
                                int iJ = codedInputStream.j(codedInputStream.A());
                                if ((i7 & 32) != 32 && codedInputStream.e() > 0) {
                                    this.f50836n0 = new ArrayList();
                                    i7 |= 32;
                                }
                                while (codedInputStream.e() > 0) {
                                    this.f50836n0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ);
                                break;
                            case 24:
                                this.f50830h0 |= 2;
                                this.f50832j0 = codedInputStream.s();
                                break;
                            case 32:
                                this.f50830h0 |= 4;
                                this.f50833k0 = codedInputStream.s();
                                break;
                            case 42:
                                if ((i7 & 8) != 8) {
                                    this.f50834l0 = new ArrayList();
                                    i7 |= 8;
                                }
                                this.f50834l0.add(codedInputStream.u(TypeParameter.f51139s0, extensionRegistryLite));
                                break;
                            case 50:
                                if ((i7 & 16) != 16) {
                                    this.f50835m0 = new ArrayList();
                                    i7 |= 16;
                                }
                                this.f50835m0.add(codedInputStream.u(Type.f51066z0, extensionRegistryLite));
                                break;
                            case 56:
                                if ((i7 & 64) != 64) {
                                    this.f50838p0 = new ArrayList();
                                    i7 |= 64;
                                }
                                this.f50838p0.add(Integer.valueOf(codedInputStream.s()));
                                break;
                            case 58:
                                int iJ2 = codedInputStream.j(codedInputStream.A());
                                if ((i7 & 64) != 64 && codedInputStream.e() > 0) {
                                    this.f50838p0 = new ArrayList();
                                    i7 |= 64;
                                }
                                while (codedInputStream.e() > 0) {
                                    this.f50838p0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ2);
                                break;
                            case 66:
                                if ((i7 & 512) != 512) {
                                    this.f50843u0 = new ArrayList();
                                    i7 |= 512;
                                }
                                this.f50843u0.add(codedInputStream.u(Constructor.f50869o0, extensionRegistryLite));
                                break;
                            case 74:
                                if ((i7 & 1024) != 1024) {
                                    this.f50844v0 = new ArrayList();
                                    i7 |= 1024;
                                }
                                this.f50844v0.add(codedInputStream.u(Function.A0, extensionRegistryLite));
                                break;
                            case 82:
                                if ((i7 & 2048) != 2048) {
                                    this.f50845w0 = new ArrayList();
                                    i7 |= 2048;
                                }
                                this.f50845w0.add(codedInputStream.u(Property.A0, extensionRegistryLite));
                                break;
                            case 90:
                                if ((i7 & 4096) != 4096) {
                                    this.f50846x0 = new ArrayList();
                                    i7 |= 4096;
                                }
                                this.f50846x0.add(codedInputStream.u(TypeAlias.f51114u0, extensionRegistryLite));
                                break;
                            case 106:
                                if ((i7 & 8192) != 8192) {
                                    this.f50847y0 = new ArrayList();
                                    i7 |= 8192;
                                }
                                this.f50847y0.add(codedInputStream.u(EnumEntry.f50905m0, extensionRegistryLite));
                                break;
                            case 128:
                                if ((i7 & 16384) != 16384) {
                                    this.f50848z0 = new ArrayList();
                                    i7 |= 16384;
                                }
                                this.f50848z0.add(Integer.valueOf(codedInputStream.s()));
                                break;
                            case 130:
                                int iJ3 = codedInputStream.j(codedInputStream.A());
                                if ((i7 & 16384) != 16384 && codedInputStream.e() > 0) {
                                    this.f50848z0 = new ArrayList();
                                    i7 |= 16384;
                                }
                                while (codedInputStream.e() > 0) {
                                    this.f50848z0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ3);
                                break;
                            case 136:
                                this.f50830h0 |= 8;
                                this.B0 = codedInputStream.s();
                                break;
                            case 146:
                                Type.Builder builder = (this.f50830h0 & 16) == 16 ? this.C0.toBuilder() : null;
                                Type type = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                this.C0 = type;
                                if (builder != 0) {
                                    builder.h(type);
                                    this.C0 = builder.q();
                                }
                                this.f50830h0 |= 16;
                                break;
                            case 152:
                                this.f50830h0 |= 32;
                                this.D0 = codedInputStream.s();
                                break;
                            case 162:
                                if ((i7 & 128) != 128) {
                                    this.f50840r0 = new ArrayList();
                                    i7 |= 128;
                                }
                                this.f50840r0.add(codedInputStream.u(Type.f51066z0, extensionRegistryLite));
                                break;
                            case 168:
                                if ((i7 & 256) != 256) {
                                    this.f50841s0 = new ArrayList();
                                    i7 |= 256;
                                }
                                this.f50841s0.add(Integer.valueOf(codedInputStream.s()));
                                break;
                            case 170:
                                int iJ4 = codedInputStream.j(codedInputStream.A());
                                if ((i7 & 256) != 256 && codedInputStream.e() > 0) {
                                    this.f50841s0 = new ArrayList();
                                    i7 |= 256;
                                }
                                while (codedInputStream.e() > 0) {
                                    this.f50841s0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ4);
                                break;
                            case 176:
                                if ((i7 & 262144) != 262144) {
                                    this.E0 = new ArrayList();
                                    i7 |= 262144;
                                }
                                this.E0.add(Integer.valueOf(codedInputStream.s()));
                                break;
                            case 178:
                                int iJ5 = codedInputStream.j(codedInputStream.A());
                                if ((i7 & 262144) != 262144 && codedInputStream.e() > 0) {
                                    this.E0 = new ArrayList();
                                    i7 |= 262144;
                                }
                                while (codedInputStream.e() > 0) {
                                    this.E0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ5);
                                break;
                            case 186:
                                if ((i7 & 524288) != 524288) {
                                    this.G0 = new ArrayList();
                                    i7 |= 524288;
                                }
                                this.G0.add(codedInputStream.u(Type.f51066z0, extensionRegistryLite));
                                break;
                            case PsExtractor.AUDIO_STREAM /* 192 */:
                                if ((i7 & 1048576) != 1048576) {
                                    this.H0 = new ArrayList();
                                    i7 |= 1048576;
                                }
                                this.H0.add(Integer.valueOf(codedInputStream.s()));
                                break;
                            case 194:
                                int iJ6 = codedInputStream.j(codedInputStream.A());
                                if ((i7 & 1048576) != 1048576 && codedInputStream.e() > 0) {
                                    this.H0 = new ArrayList();
                                    i7 |= 1048576;
                                }
                                while (codedInputStream.e() > 0) {
                                    this.H0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ6);
                                break;
                            case 242:
                                TypeTable.Builder builder2 = (this.f50830h0 & 64) == 64 ? this.J0.toBuilder() : null;
                                TypeTable typeTable = (TypeTable) codedInputStream.u(TypeTable.f51159m0, extensionRegistryLite);
                                this.J0 = typeTable;
                                if (builder2 != 0) {
                                    builder2.h(typeTable);
                                    this.J0 = builder2.l();
                                }
                                this.f50830h0 |= 64;
                                break;
                            case 248:
                                if ((i7 & 4194304) != 4194304) {
                                    this.K0 = new ArrayList();
                                    i7 |= 4194304;
                                }
                                this.K0.add(Integer.valueOf(codedInputStream.s()));
                                break;
                            case 250:
                                int iJ7 = codedInputStream.j(codedInputStream.A());
                                if ((i7 & 4194304) != 4194304 && codedInputStream.e() > 0) {
                                    this.K0 = new ArrayList();
                                    i7 |= 4194304;
                                }
                                while (codedInputStream.e() > 0) {
                                    this.K0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ7);
                                break;
                            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED /* 258 */:
                                VersionRequirementTable.Builder builder3 = (this.f50830h0 & 128) == 128 ? this.L0.toBuilder() : null;
                                VersionRequirementTable versionRequirementTable = (VersionRequirementTable) codedInputStream.u(VersionRequirementTable.f51208k0, extensionRegistryLite);
                                this.L0 = versionRequirementTable;
                                if (builder3 != 0) {
                                    builder3.h(versionRequirementTable);
                                    this.L0 = builder3.l();
                                }
                                this.f50830h0 |= 128;
                                break;
                            default:
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    z7 = true;
                                }
                                break;
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        if ((i7 & 32) == 32) {
                            this.f50836n0 = Collections.unmodifiableList(this.f50836n0);
                        }
                        if ((i7 & 8) == 8) {
                            this.f50834l0 = Collections.unmodifiableList(this.f50834l0);
                        }
                        if ((i7 & 16) == 16) {
                            this.f50835m0 = Collections.unmodifiableList(this.f50835m0);
                        }
                        if ((i7 & 64) == 64) {
                            this.f50838p0 = Collections.unmodifiableList(this.f50838p0);
                        }
                        if ((i7 & 512) == 512) {
                            this.f50843u0 = Collections.unmodifiableList(this.f50843u0);
                        }
                        if ((i7 & 1024) == 1024) {
                            this.f50844v0 = Collections.unmodifiableList(this.f50844v0);
                        }
                        if ((i7 & 2048) == 2048) {
                            this.f50845w0 = Collections.unmodifiableList(this.f50845w0);
                        }
                        if ((i7 & 4096) == 4096) {
                            this.f50846x0 = Collections.unmodifiableList(this.f50846x0);
                        }
                        if ((i7 & 8192) == 8192) {
                            this.f50847y0 = Collections.unmodifiableList(this.f50847y0);
                        }
                        if ((i7 & 16384) == 16384) {
                            this.f50848z0 = Collections.unmodifiableList(this.f50848z0);
                        }
                        if ((i7 & 128) == 128) {
                            this.f50840r0 = Collections.unmodifiableList(this.f50840r0);
                        }
                        if ((i7 & 256) == 256) {
                            this.f50841s0 = Collections.unmodifiableList(this.f50841s0);
                        }
                        if ((i7 & 262144) == 262144) {
                            this.E0 = Collections.unmodifiableList(this.E0);
                        }
                        if ((i7 & 524288) == 524288) {
                            this.G0 = Collections.unmodifiableList(this.G0);
                        }
                        if ((i7 & 1048576) == 1048576) {
                            this.H0 = Collections.unmodifiableList(this.H0);
                        }
                        if ((i7 & 4194304) == 4194304) {
                            this.K0 = Collections.unmodifiableList(this.K0);
                        }
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f50829g0 = outputD.l();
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
            if ((i7 & 32) == 32) {
                this.f50836n0 = Collections.unmodifiableList(this.f50836n0);
            }
            if ((i7 & 8) == 8) {
                this.f50834l0 = Collections.unmodifiableList(this.f50834l0);
            }
            if ((i7 & 16) == 16) {
                this.f50835m0 = Collections.unmodifiableList(this.f50835m0);
            }
            if ((i7 & 64) == 64) {
                this.f50838p0 = Collections.unmodifiableList(this.f50838p0);
            }
            if ((i7 & 512) == 512) {
                this.f50843u0 = Collections.unmodifiableList(this.f50843u0);
            }
            if ((i7 & 1024) == 1024) {
                this.f50844v0 = Collections.unmodifiableList(this.f50844v0);
            }
            if ((i7 & 2048) == 2048) {
                this.f50845w0 = Collections.unmodifiableList(this.f50845w0);
            }
            if ((i7 & 4096) == 4096) {
                this.f50846x0 = Collections.unmodifiableList(this.f50846x0);
            }
            if ((i7 & 8192) == 8192) {
                this.f50847y0 = Collections.unmodifiableList(this.f50847y0);
            }
            if ((i7 & 16384) == 16384) {
                this.f50848z0 = Collections.unmodifiableList(this.f50848z0);
            }
            if ((i7 & 128) == 128) {
                this.f50840r0 = Collections.unmodifiableList(this.f50840r0);
            }
            if ((i7 & 256) == 256) {
                this.f50841s0 = Collections.unmodifiableList(this.f50841s0);
            }
            if ((i7 & 262144) == 262144) {
                this.E0 = Collections.unmodifiableList(this.E0);
            }
            if ((i7 & 524288) == 524288) {
                this.G0 = Collections.unmodifiableList(this.G0);
            }
            if ((i7 & 1048576) == 1048576) {
                this.H0 = Collections.unmodifiableList(this.H0);
            }
            if ((i7 & 4194304) == 4194304) {
                this.K0 = Collections.unmodifiableList(this.K0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f50829g0 = outputD.l();
            }
            k();
        }
    }

    public static final class Constructor extends GeneratedMessageLite.ExtendableMessage<Constructor> implements ConstructorOrBuilder {

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private static final Constructor f50868n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public static Parser f50869o0 = new a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f50870g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f50871h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f50872i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private List f50873j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private List f50874k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private byte f50875l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private int f50876m0;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Constructor, Builder> implements ConstructorOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f50877h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private int f50878i0 = 6;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private List f50879j0 = Collections.emptyList();

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private List f50880k0 = Collections.emptyList();

            private Builder() {
                x();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
                if ((this.f50877h0 & 2) != 2) {
                    this.f50879j0 = new ArrayList(this.f50879j0);
                    this.f50877h0 |= 2;
                }
            }

            private void u() {
                if ((this.f50877h0 & 4) != 4) {
                    this.f50880k0 = new ArrayList(this.f50880k0);
                    this.f50877h0 |= 4;
                }
            }

            private void x() {
            }

            public Builder A(int i7) {
                this.f50877h0 |= 1;
                this.f50878i0 = i7;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public Constructor build() {
                Constructor constructorQ = q();
                if (constructorQ.isInitialized()) {
                    return constructorQ;
                }
                throw AbstractMessageLite.Builder.e(constructorQ);
            }

            public Constructor q() {
                Constructor constructor = new Constructor(this);
                int i7 = (this.f50877h0 & 1) != 1 ? 0 : 1;
                constructor.f50872i0 = this.f50878i0;
                if ((this.f50877h0 & 2) == 2) {
                    this.f50879j0 = Collections.unmodifiableList(this.f50879j0);
                    this.f50877h0 &= -3;
                }
                constructor.f50873j0 = this.f50879j0;
                if ((this.f50877h0 & 4) == 4) {
                    this.f50880k0 = Collections.unmodifiableList(this.f50880k0);
                    this.f50877h0 &= -5;
                }
                constructor.f50874k0 = this.f50880k0;
                constructor.f50871h0 = i7;
                return constructor;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public Builder h(Constructor constructor) {
                if (constructor == Constructor.F()) {
                    return this;
                }
                if (constructor.M()) {
                    A(constructor.H());
                }
                if (!constructor.f50873j0.isEmpty()) {
                    if (this.f50879j0.isEmpty()) {
                        this.f50879j0 = constructor.f50873j0;
                        this.f50877h0 &= -3;
                    } else {
                        t();
                        this.f50879j0.addAll(constructor.f50873j0);
                    }
                }
                if (!constructor.f50874k0.isEmpty()) {
                    if (this.f50880k0.isEmpty()) {
                        this.f50880k0 = constructor.f50874k0;
                        this.f50877h0 &= -5;
                    } else {
                        u();
                        this.f50880k0.addAll(constructor.f50874k0);
                    }
                }
                n(constructor);
                i(g().c(constructor.f50870g0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Constructor constructor = null;
                try {
                    try {
                        Constructor constructor2 = (Constructor) Constructor.f50869o0.d(codedInputStream, extensionRegistryLite);
                        if (constructor2 != null) {
                            h(constructor2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        Constructor constructor3 = (Constructor) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            constructor = constructor3;
                            if (constructor != null) {
                                h(constructor);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (constructor != null) {
                        h(constructor);
                    }
                    throw th;
                }
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Constructor d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Constructor(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Constructor constructor = new Constructor(true);
            f50868n0 = constructor;
            constructor.N();
        }

        public static Constructor F() {
            return f50868n0;
        }

        private void N() {
            this.f50872i0 = 6;
            this.f50873j0 = Collections.emptyList();
            this.f50874k0 = Collections.emptyList();
        }

        public static Builder O() {
            return Builder.s();
        }

        public static Builder P(Constructor constructor) {
            return O().h(constructor);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public Constructor getDefaultInstanceForType() {
            return f50868n0;
        }

        public int H() {
            return this.f50872i0;
        }

        public ValueParameter I(int i7) {
            return (ValueParameter) this.f50873j0.get(i7);
        }

        public int J() {
            return this.f50873j0.size();
        }

        public List K() {
            return this.f50873j0;
        }

        public List L() {
            return this.f50874k0;
        }

        public boolean M() {
            return (this.f50871h0 & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return O();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return P(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            if ((this.f50871h0 & 1) == 1) {
                codedOutputStream.a0(1, this.f50872i0);
            }
            for (int i7 = 0; i7 < this.f50873j0.size(); i7++) {
                codedOutputStream.d0(2, (MessageLite) this.f50873j0.get(i7));
            }
            for (int i8 = 0; i8 < this.f50874k0.size(); i8++) {
                codedOutputStream.a0(31, ((Integer) this.f50874k0.get(i8)).intValue());
            }
            extensionWriterW.a(19000, codedOutputStream);
            codedOutputStream.i0(this.f50870g0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f50869o0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f50876m0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f50871h0 & 1) == 1 ? CodedOutputStream.o(1, this.f50872i0) : 0;
            for (int i8 = 0; i8 < this.f50873j0.size(); i8++) {
                iO += CodedOutputStream.s(2, (MessageLite) this.f50873j0.get(i8));
            }
            int iP = 0;
            for (int i9 = 0; i9 < this.f50874k0.size(); i9++) {
                iP += CodedOutputStream.p(((Integer) this.f50874k0.get(i9)).intValue());
            }
            int size = iO + iP + (L().size() * 2) + r() + this.f50870g0.size();
            this.f50876m0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f50875l0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            for (int i7 = 0; i7 < J(); i7++) {
                if (!I(i7).isInitialized()) {
                    this.f50875l0 = (byte) 0;
                    return false;
                }
            }
            if (q()) {
                this.f50875l0 = (byte) 1;
                return true;
            }
            this.f50875l0 = (byte) 0;
            return false;
        }

        private Constructor(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f50875l0 = (byte) -1;
            this.f50876m0 = -1;
            this.f50870g0 = extendableBuilder.g();
        }

        private Constructor(boolean z6) {
            this.f50875l0 = (byte) -1;
            this.f50876m0 = -1;
            this.f50870g0 = ByteString.f51489b;
        }

        private Constructor(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f50875l0 = (byte) -1;
            this.f50876m0 = -1;
            N();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            int i7 = 0;
            while (!z6) {
                try {
                    try {
                        try {
                            int iK = codedInputStream.K();
                            if (iK != 0) {
                                if (iK == 8) {
                                    this.f50871h0 |= 1;
                                    this.f50872i0 = codedInputStream.s();
                                } else if (iK == 18) {
                                    if ((i7 & 2) != 2) {
                                        this.f50873j0 = new ArrayList();
                                        i7 |= 2;
                                    }
                                    this.f50873j0.add(codedInputStream.u(ValueParameter.f51170r0, extensionRegistryLite));
                                } else if (iK == 248) {
                                    if ((i7 & 4) != 4) {
                                        this.f50874k0 = new ArrayList();
                                        i7 |= 4;
                                    }
                                    this.f50874k0.add(Integer.valueOf(codedInputStream.s()));
                                } else if (iK != 250) {
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    }
                                } else {
                                    int iJ = codedInputStream.j(codedInputStream.A());
                                    if ((i7 & 4) != 4 && codedInputStream.e() > 0) {
                                        this.f50874k0 = new ArrayList();
                                        i7 |= 4;
                                    }
                                    while (codedInputStream.e() > 0) {
                                        this.f50874k0.add(Integer.valueOf(codedInputStream.s()));
                                    }
                                    codedInputStream.i(iJ);
                                }
                            }
                            z6 = true;
                        } catch (InvalidProtocolBufferException e7) {
                            throw e7.n(this);
                        }
                    } catch (IOException e8) {
                        throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                    }
                } catch (Throwable th) {
                    if ((i7 & 2) == 2) {
                        this.f50873j0 = Collections.unmodifiableList(this.f50873j0);
                    }
                    if ((i7 & 4) == 4) {
                        this.f50874k0 = Collections.unmodifiableList(this.f50874k0);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f50870g0 = outputD.l();
                    }
                    k();
                    throw th;
                }
            }
            if ((i7 & 2) == 2) {
                this.f50873j0 = Collections.unmodifiableList(this.f50873j0);
            }
            if ((i7 & 4) == 4) {
                this.f50874k0 = Collections.unmodifiableList(this.f50874k0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f50870g0 = outputD.l();
            }
            k();
        }
    }

    public static final class Contract extends GeneratedMessageLite implements ContractOrBuilder {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private static final Contract f50881j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public static Parser f50882k0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f50883f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private List f50884g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private byte f50885h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f50886i0;

        public static final class Builder extends GeneratedMessageLite.Builder<Contract, Builder> implements ContractOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f50887f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private List f50888g0 = Collections.emptyList();

            private Builder() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
                if ((this.f50887f0 & 1) != 1) {
                    this.f50888g0 = new ArrayList(this.f50888g0);
                    this.f50887f0 |= 1;
                }
            }

            private void p() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public Contract build() {
                Contract contractL = l();
                if (contractL.isInitialized()) {
                    return contractL;
                }
                throw AbstractMessageLite.Builder.e(contractL);
            }

            public Contract l() {
                Contract contract = new Contract(this);
                if ((this.f50887f0 & 1) == 1) {
                    this.f50888g0 = Collections.unmodifiableList(this.f50888g0);
                    this.f50887f0 &= -2;
                }
                contract.f50884g0 = this.f50888g0;
                return contract;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder h(Contract contract) {
                if (contract == Contract.s()) {
                    return this;
                }
                if (!contract.f50884g0.isEmpty()) {
                    if (this.f50888g0.isEmpty()) {
                        this.f50888g0 = contract.f50884g0;
                        this.f50887f0 &= -2;
                    } else {
                        o();
                        this.f50888g0.addAll(contract.f50884g0);
                    }
                }
                i(g().c(contract.f50883f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Contract contract = null;
                try {
                    try {
                        Contract contract2 = (Contract) Contract.f50882k0.d(codedInputStream, extensionRegistryLite);
                        if (contract2 != null) {
                            h(contract2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        Contract contract3 = (Contract) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            contract = contract3;
                            if (contract != null) {
                                h(contract);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (contract != null) {
                        h(contract);
                    }
                    throw th;
                }
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Contract d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Contract(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Contract contract = new Contract(true);
            f50881j0 = contract;
            contract.v();
        }

        public static Contract s() {
            return f50881j0;
        }

        private void v() {
            this.f50884g0 = Collections.emptyList();
        }

        public static Builder w() {
            return Builder.n();
        }

        public static Builder x(Contract contract) {
            return w().h(contract);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i7 = 0; i7 < this.f50884g0.size(); i7++) {
                codedOutputStream.d0(1, (MessageLite) this.f50884g0.get(i7));
            }
            codedOutputStream.i0(this.f50883f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f50882k0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f50886i0;
            if (i7 != -1) {
                return i7;
            }
            int iS = 0;
            for (int i8 = 0; i8 < this.f50884g0.size(); i8++) {
                iS += CodedOutputStream.s(1, (MessageLite) this.f50884g0.get(i8));
            }
            int size = iS + this.f50883f0.size();
            this.f50886i0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f50885h0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            for (int i7 = 0; i7 < u(); i7++) {
                if (!t(i7).isInitialized()) {
                    this.f50885h0 = (byte) 0;
                    return false;
                }
            }
            this.f50885h0 = (byte) 1;
            return true;
        }

        public Effect t(int i7) {
            return (Effect) this.f50884g0.get(i7);
        }

        public int u() {
            return this.f50884g0.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return w();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return x(this);
        }

        private Contract(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f50885h0 = (byte) -1;
            this.f50886i0 = -1;
            this.f50883f0 = builder.g();
        }

        private Contract(boolean z6) {
            this.f50885h0 = (byte) -1;
            this.f50886i0 = -1;
            this.f50883f0 = ByteString.f51489b;
        }

        private Contract(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f50885h0 = (byte) -1;
            this.f50886i0 = -1;
            v();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            boolean z7 = false;
            while (!z6) {
                try {
                    try {
                        try {
                            int iK = codedInputStream.K();
                            if (iK != 0) {
                                if (iK != 10) {
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    }
                                } else {
                                    if (!(z7 & true)) {
                                        this.f50884g0 = new ArrayList();
                                        z7 = true;
                                    }
                                    this.f50884g0.add(codedInputStream.u(Effect.f50890o0, extensionRegistryLite));
                                }
                            }
                            z6 = true;
                        } catch (InvalidProtocolBufferException e7) {
                            throw e7.n(this);
                        }
                    } catch (IOException e8) {
                        throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                    }
                } catch (Throwable th) {
                    if (z7 & true) {
                        this.f50884g0 = Collections.unmodifiableList(this.f50884g0);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f50883f0 = outputD.l();
                    }
                    k();
                    throw th;
                }
            }
            if (z7 & true) {
                this.f50884g0 = Collections.unmodifiableList(this.f50884g0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f50883f0 = outputD.l();
            }
            k();
        }
    }

    public static final class Effect extends GeneratedMessageLite implements EffectOrBuilder {

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private static final Effect f50889n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public static Parser f50890o0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f50891f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f50892g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private EffectType f50893h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private List f50894i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private Expression f50895j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private InvocationKind f50896k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private byte f50897l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private int f50898m0;

        public static final class Builder extends GeneratedMessageLite.Builder<Effect, Builder> implements EffectOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f50899f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private EffectType f50900g0 = EffectType.RETURNS_CONSTANT;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private List f50901h0 = Collections.emptyList();

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private Expression f50902i0 = Expression.D();

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private InvocationKind f50903j0 = InvocationKind.AT_MOST_ONCE;

            private Builder() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
                if ((this.f50899f0 & 2) != 2) {
                    this.f50901h0 = new ArrayList(this.f50901h0);
                    this.f50899f0 |= 2;
                }
            }

            private void p() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public Effect build() {
                Effect effectL = l();
                if (effectL.isInitialized()) {
                    return effectL;
                }
                throw AbstractMessageLite.Builder.e(effectL);
            }

            public Effect l() {
                Effect effect = new Effect(this);
                int i7 = this.f50899f0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                effect.f50893h0 = this.f50900g0;
                if ((this.f50899f0 & 2) == 2) {
                    this.f50901h0 = Collections.unmodifiableList(this.f50901h0);
                    this.f50899f0 &= -3;
                }
                effect.f50894i0 = this.f50901h0;
                if ((i7 & 4) == 4) {
                    i8 |= 2;
                }
                effect.f50895j0 = this.f50902i0;
                if ((i7 & 8) == 8) {
                    i8 |= 4;
                }
                effect.f50896k0 = this.f50903j0;
                effect.f50892g0 = i8;
                return effect;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            public Builder q(Expression expression) {
                if ((this.f50899f0 & 4) != 4 || this.f50902i0 == Expression.D()) {
                    this.f50902i0 = expression;
                } else {
                    this.f50902i0 = Expression.R(this.f50902i0).h(expression).l();
                }
                this.f50899f0 |= 4;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder h(Effect effect) {
                if (effect == Effect.x()) {
                    return this;
                }
                if (effect.D()) {
                    t(effect.A());
                }
                if (!effect.f50894i0.isEmpty()) {
                    if (this.f50901h0.isEmpty()) {
                        this.f50901h0 = effect.f50894i0;
                        this.f50899f0 &= -3;
                    } else {
                        o();
                        this.f50901h0.addAll(effect.f50894i0);
                    }
                }
                if (effect.C()) {
                    q(effect.w());
                }
                if (effect.E()) {
                    u(effect.B());
                }
                i(g().c(effect.f50891f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Effect effect = null;
                try {
                    try {
                        Effect effect2 = (Effect) Effect.f50890o0.d(codedInputStream, extensionRegistryLite);
                        if (effect2 != null) {
                            h(effect2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        Effect effect3 = (Effect) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            effect = effect3;
                            if (effect != null) {
                                h(effect);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (effect != null) {
                        h(effect);
                    }
                    throw th;
                }
            }

            public Builder t(EffectType effectType) {
                effectType.getClass();
                this.f50899f0 |= 1;
                this.f50900g0 = effectType;
                return this;
            }

            public Builder u(InvocationKind invocationKind) {
                invocationKind.getClass();
                this.f50899f0 |= 8;
                this.f50903j0 = invocationKind;
                return this;
            }
        }

        public enum EffectType implements Internal.EnumLite {
            RETURNS_CONSTANT(0, 0),
            CALLS(1, 1),
            RETURNS_NOT_NULL(2, 2);

            private static Internal.EnumLiteMap<EffectType> internalValueMap = new a();
            private final int value;

            static class a implements Internal.EnumLiteMap {
                a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public EffectType findValueByNumber(int i7) {
                    return EffectType.a(i7);
                }
            }

            EffectType(int i7, int i8) {
                this.value = i8;
            }

            public static EffectType a(int i7) {
                if (i7 == 0) {
                    return RETURNS_CONSTANT;
                }
                if (i7 == 1) {
                    return CALLS;
                }
                if (i7 != 2) {
                    return null;
                }
                return RETURNS_NOT_NULL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }
        }

        public enum InvocationKind implements Internal.EnumLite {
            AT_MOST_ONCE(0, 0),
            EXACTLY_ONCE(1, 1),
            AT_LEAST_ONCE(2, 2);

            private static Internal.EnumLiteMap<InvocationKind> internalValueMap = new a();
            private final int value;

            static class a implements Internal.EnumLiteMap {
                a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public InvocationKind findValueByNumber(int i7) {
                    return InvocationKind.a(i7);
                }
            }

            InvocationKind(int i7, int i8) {
                this.value = i8;
            }

            public static InvocationKind a(int i7) {
                if (i7 == 0) {
                    return AT_MOST_ONCE;
                }
                if (i7 == 1) {
                    return EXACTLY_ONCE;
                }
                if (i7 != 2) {
                    return null;
                }
                return AT_LEAST_ONCE;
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
            public Effect d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Effect(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Effect effect = new Effect(true);
            f50889n0 = effect;
            effect.F();
        }

        private void F() {
            this.f50893h0 = EffectType.RETURNS_CONSTANT;
            this.f50894i0 = Collections.emptyList();
            this.f50895j0 = Expression.D();
            this.f50896k0 = InvocationKind.AT_MOST_ONCE;
        }

        public static Builder G() {
            return Builder.n();
        }

        public static Builder H(Effect effect) {
            return G().h(effect);
        }

        public static Effect x() {
            return f50889n0;
        }

        public EffectType A() {
            return this.f50893h0;
        }

        public InvocationKind B() {
            return this.f50896k0;
        }

        public boolean C() {
            return (this.f50892g0 & 2) == 2;
        }

        public boolean D() {
            return (this.f50892g0 & 1) == 1;
        }

        public boolean E() {
            return (this.f50892g0 & 4) == 4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return G();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return H(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f50892g0 & 1) == 1) {
                codedOutputStream.S(1, this.f50893h0.getNumber());
            }
            for (int i7 = 0; i7 < this.f50894i0.size(); i7++) {
                codedOutputStream.d0(2, (MessageLite) this.f50894i0.get(i7));
            }
            if ((this.f50892g0 & 2) == 2) {
                codedOutputStream.d0(3, this.f50895j0);
            }
            if ((this.f50892g0 & 4) == 4) {
                codedOutputStream.S(4, this.f50896k0.getNumber());
            }
            codedOutputStream.i0(this.f50891f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f50890o0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f50898m0;
            if (i7 != -1) {
                return i7;
            }
            int iH = (this.f50892g0 & 1) == 1 ? CodedOutputStream.h(1, this.f50893h0.getNumber()) : 0;
            for (int i8 = 0; i8 < this.f50894i0.size(); i8++) {
                iH += CodedOutputStream.s(2, (MessageLite) this.f50894i0.get(i8));
            }
            if ((this.f50892g0 & 2) == 2) {
                iH += CodedOutputStream.s(3, this.f50895j0);
            }
            if ((this.f50892g0 & 4) == 4) {
                iH += CodedOutputStream.h(4, this.f50896k0.getNumber());
            }
            int size = iH + this.f50891f0.size();
            this.f50898m0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f50897l0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            for (int i7 = 0; i7 < z(); i7++) {
                if (!y(i7).isInitialized()) {
                    this.f50897l0 = (byte) 0;
                    return false;
                }
            }
            if (!C() || w().isInitialized()) {
                this.f50897l0 = (byte) 1;
                return true;
            }
            this.f50897l0 = (byte) 0;
            return false;
        }

        public Expression w() {
            return this.f50895j0;
        }

        public Expression y(int i7) {
            return (Expression) this.f50894i0.get(i7);
        }

        public int z() {
            return this.f50894i0.size();
        }

        private Effect(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f50897l0 = (byte) -1;
            this.f50898m0 = -1;
            this.f50891f0 = builder.g();
        }

        private Effect(boolean z6) {
            this.f50897l0 = (byte) -1;
            this.f50898m0 = -1;
            this.f50891f0 = ByteString.f51489b;
        }

        private Effect(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f50897l0 = (byte) -1;
            this.f50898m0 = -1;
            F();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            char c7 = 0;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                int iN = codedInputStream.n();
                                EffectType effectTypeA = EffectType.a(iN);
                                if (effectTypeA == null) {
                                    codedOutputStreamJ.o0(iK);
                                    codedOutputStreamJ.o0(iN);
                                } else {
                                    this.f50892g0 |= 1;
                                    this.f50893h0 = effectTypeA;
                                }
                            } else if (iK == 18) {
                                if ((c7 & 2) != 2) {
                                    this.f50894i0 = new ArrayList();
                                    c7 = 2;
                                }
                                this.f50894i0.add(codedInputStream.u(Expression.f50914r0, extensionRegistryLite));
                            } else if (iK == 26) {
                                Expression.Builder builder = (this.f50892g0 & 2) == 2 ? this.f50895j0.toBuilder() : null;
                                Expression expression = (Expression) codedInputStream.u(Expression.f50914r0, extensionRegistryLite);
                                this.f50895j0 = expression;
                                if (builder != null) {
                                    builder.h(expression);
                                    this.f50895j0 = builder.l();
                                }
                                this.f50892g0 |= 2;
                            } else if (iK != 32) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                int iN2 = codedInputStream.n();
                                InvocationKind invocationKindA = InvocationKind.a(iN2);
                                if (invocationKindA == null) {
                                    codedOutputStreamJ.o0(iK);
                                    codedOutputStreamJ.o0(iN2);
                                } else {
                                    this.f50892g0 |= 4;
                                    this.f50896k0 = invocationKindA;
                                }
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        if ((c7 & 2) == 2) {
                            this.f50894i0 = Collections.unmodifiableList(this.f50894i0);
                        }
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f50891f0 = outputD.l();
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
            if ((c7 & 2) == 2) {
                this.f50894i0 = Collections.unmodifiableList(this.f50894i0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f50891f0 = outputD.l();
            }
            k();
        }
    }

    public static final class EnumEntry extends GeneratedMessageLite.ExtendableMessage<EnumEntry> implements EnumEntryOrBuilder {

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private static final EnumEntry f50904l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public static Parser f50905m0 = new a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f50906g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f50907h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f50908i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private byte f50909j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f50910k0;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<EnumEntry, Builder> implements EnumEntryOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f50911h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private int f50912i0;

            private Builder() {
                t();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public EnumEntry build() {
                EnumEntry enumEntryQ = q();
                if (enumEntryQ.isInitialized()) {
                    return enumEntryQ;
                }
                throw AbstractMessageLite.Builder.e(enumEntryQ);
            }

            public EnumEntry q() {
                EnumEntry enumEntry = new EnumEntry(this);
                int i7 = (this.f50911h0 & 1) != 1 ? 0 : 1;
                enumEntry.f50908i0 = this.f50912i0;
                enumEntry.f50907h0 = i7;
                return enumEntry;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public Builder h(EnumEntry enumEntry) {
                if (enumEntry == EnumEntry.B()) {
                    return this;
                }
                if (enumEntry.E()) {
                    w(enumEntry.D());
                }
                n(enumEntry);
                i(g().c(enumEntry.f50906g0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                EnumEntry enumEntry = null;
                try {
                    try {
                        EnumEntry enumEntry2 = (EnumEntry) EnumEntry.f50905m0.d(codedInputStream, extensionRegistryLite);
                        if (enumEntry2 != null) {
                            h(enumEntry2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        EnumEntry enumEntry3 = (EnumEntry) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            enumEntry = enumEntry3;
                            if (enumEntry != null) {
                                h(enumEntry);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (enumEntry != null) {
                        h(enumEntry);
                    }
                    throw th;
                }
            }

            public Builder w(int i7) {
                this.f50911h0 |= 1;
                this.f50912i0 = i7;
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public EnumEntry d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new EnumEntry(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            EnumEntry enumEntry = new EnumEntry(true);
            f50904l0 = enumEntry;
            enumEntry.F();
        }

        public static EnumEntry B() {
            return f50904l0;
        }

        private void F() {
            this.f50908i0 = 0;
        }

        public static Builder G() {
            return Builder.s();
        }

        public static Builder H(EnumEntry enumEntry) {
            return G().h(enumEntry);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public EnumEntry getDefaultInstanceForType() {
            return f50904l0;
        }

        public int D() {
            return this.f50908i0;
        }

        public boolean E() {
            return (this.f50907h0 & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return G();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return H(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            if ((this.f50907h0 & 1) == 1) {
                codedOutputStream.a0(1, this.f50908i0);
            }
            extensionWriterW.a(200, codedOutputStream);
            codedOutputStream.i0(this.f50906g0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f50905m0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f50910k0;
            if (i7 != -1) {
                return i7;
            }
            int iO = ((this.f50907h0 & 1) == 1 ? CodedOutputStream.o(1, this.f50908i0) : 0) + r() + this.f50906g0.size();
            this.f50910k0 = iO;
            return iO;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f50909j0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            if (q()) {
                this.f50909j0 = (byte) 1;
                return true;
            }
            this.f50909j0 = (byte) 0;
            return false;
        }

        private EnumEntry(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f50909j0 = (byte) -1;
            this.f50910k0 = -1;
            this.f50906g0 = extendableBuilder.g();
        }

        private EnumEntry(boolean z6) {
            this.f50909j0 = (byte) -1;
            this.f50910k0 = -1;
            this.f50906g0 = ByteString.f51489b;
        }

        private EnumEntry(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f50909j0 = (byte) -1;
            this.f50910k0 = -1;
            F();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        try {
                            int iK = codedInputStream.K();
                            if (iK != 0) {
                                if (iK != 8) {
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    }
                                } else {
                                    this.f50907h0 |= 1;
                                    this.f50908i0 = codedInputStream.s();
                                }
                            }
                            z6 = true;
                        } catch (InvalidProtocolBufferException e7) {
                            throw e7.n(this);
                        }
                    } catch (IOException e8) {
                        throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                    }
                } catch (Throwable th) {
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f50906g0 = outputD.l();
                    }
                    k();
                    throw th;
                }
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f50906g0 = outputD.l();
            }
            k();
        }
    }

    public static final class Expression extends GeneratedMessageLite implements ExpressionOrBuilder {

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        private static final Expression f50913q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public static Parser f50914r0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f50915f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f50916g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f50917h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f50918i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private ConstantValue f50919j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private Type f50920k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private int f50921l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private List f50922m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private List f50923n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private byte f50924o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        private int f50925p0;

        public static final class Builder extends GeneratedMessageLite.Builder<Expression, Builder> implements ExpressionOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f50926f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f50927g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f50928h0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private int f50931k0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private ConstantValue f50929i0 = ConstantValue.TRUE;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private Type f50930j0 = Type.V();

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private List f50932l0 = Collections.emptyList();

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private List f50933m0 = Collections.emptyList();

            private Builder() {
                q();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
                if ((this.f50926f0 & 32) != 32) {
                    this.f50932l0 = new ArrayList(this.f50932l0);
                    this.f50926f0 |= 32;
                }
            }

            private void p() {
                if ((this.f50926f0 & 64) != 64) {
                    this.f50933m0 = new ArrayList(this.f50933m0);
                    this.f50926f0 |= 64;
                }
            }

            private void q() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public Expression build() {
                Expression expressionL = l();
                if (expressionL.isInitialized()) {
                    return expressionL;
                }
                throw AbstractMessageLite.Builder.e(expressionL);
            }

            public Expression l() {
                Expression expression = new Expression(this);
                int i7 = this.f50926f0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                expression.f50917h0 = this.f50927g0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                expression.f50918i0 = this.f50928h0;
                if ((i7 & 4) == 4) {
                    i8 |= 4;
                }
                expression.f50919j0 = this.f50929i0;
                if ((i7 & 8) == 8) {
                    i8 |= 8;
                }
                expression.f50920k0 = this.f50930j0;
                if ((i7 & 16) == 16) {
                    i8 |= 16;
                }
                expression.f50921l0 = this.f50931k0;
                if ((this.f50926f0 & 32) == 32) {
                    this.f50932l0 = Collections.unmodifiableList(this.f50932l0);
                    this.f50926f0 &= -33;
                }
                expression.f50922m0 = this.f50932l0;
                if ((this.f50926f0 & 64) == 64) {
                    this.f50933m0 = Collections.unmodifiableList(this.f50933m0);
                    this.f50926f0 &= -65;
                }
                expression.f50923n0 = this.f50933m0;
                expression.f50916g0 = i8;
                return expression;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder h(Expression expression) {
                if (expression == Expression.D()) {
                    return this;
                }
                if (expression.L()) {
                    v(expression.E());
                }
                if (expression.O()) {
                    x(expression.J());
                }
                if (expression.K()) {
                    u(expression.C());
                }
                if (expression.M()) {
                    t(expression.F());
                }
                if (expression.N()) {
                    w(expression.G());
                }
                if (!expression.f50922m0.isEmpty()) {
                    if (this.f50932l0.isEmpty()) {
                        this.f50932l0 = expression.f50922m0;
                        this.f50926f0 &= -33;
                    } else {
                        o();
                        this.f50932l0.addAll(expression.f50922m0);
                    }
                }
                if (!expression.f50923n0.isEmpty()) {
                    if (this.f50933m0.isEmpty()) {
                        this.f50933m0 = expression.f50923n0;
                        this.f50926f0 &= -65;
                    } else {
                        p();
                        this.f50933m0.addAll(expression.f50923n0);
                    }
                }
                i(g().c(expression.f50915f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Expression expression = null;
                try {
                    try {
                        Expression expression2 = (Expression) Expression.f50914r0.d(codedInputStream, extensionRegistryLite);
                        if (expression2 != null) {
                            h(expression2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        Expression expression3 = (Expression) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            expression = expression3;
                            if (expression != null) {
                                h(expression);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (expression != null) {
                        h(expression);
                    }
                    throw th;
                }
            }

            public Builder t(Type type) {
                if ((this.f50926f0 & 8) != 8 || this.f50930j0 == Type.V()) {
                    this.f50930j0 = type;
                } else {
                    this.f50930j0 = Type.w0(this.f50930j0).h(type).q();
                }
                this.f50926f0 |= 8;
                return this;
            }

            public Builder u(ConstantValue constantValue) {
                constantValue.getClass();
                this.f50926f0 |= 4;
                this.f50929i0 = constantValue;
                return this;
            }

            public Builder v(int i7) {
                this.f50926f0 |= 1;
                this.f50927g0 = i7;
                return this;
            }

            public Builder w(int i7) {
                this.f50926f0 |= 16;
                this.f50931k0 = i7;
                return this;
            }

            public Builder x(int i7) {
                this.f50926f0 |= 2;
                this.f50928h0 = i7;
                return this;
            }
        }

        public enum ConstantValue implements Internal.EnumLite {
            TRUE(0, 0),
            FALSE(1, 1),
            NULL(2, 2);

            private static Internal.EnumLiteMap<ConstantValue> internalValueMap = new a();
            private final int value;

            static class a implements Internal.EnumLiteMap {
                a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public ConstantValue findValueByNumber(int i7) {
                    return ConstantValue.a(i7);
                }
            }

            ConstantValue(int i7, int i8) {
                this.value = i8;
            }

            public static ConstantValue a(int i7) {
                if (i7 == 0) {
                    return TRUE;
                }
                if (i7 == 1) {
                    return FALSE;
                }
                if (i7 != 2) {
                    return null;
                }
                return NULL;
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
            public Expression d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Expression(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Expression expression = new Expression(true);
            f50913q0 = expression;
            expression.P();
        }

        public static Expression D() {
            return f50913q0;
        }

        private void P() {
            this.f50917h0 = 0;
            this.f50918i0 = 0;
            this.f50919j0 = ConstantValue.TRUE;
            this.f50920k0 = Type.V();
            this.f50921l0 = 0;
            this.f50922m0 = Collections.emptyList();
            this.f50923n0 = Collections.emptyList();
        }

        public static Builder Q() {
            return Builder.n();
        }

        public static Builder R(Expression expression) {
            return Q().h(expression);
        }

        public Expression A(int i7) {
            return (Expression) this.f50922m0.get(i7);
        }

        public int B() {
            return this.f50922m0.size();
        }

        public ConstantValue C() {
            return this.f50919j0;
        }

        public int E() {
            return this.f50917h0;
        }

        public Type F() {
            return this.f50920k0;
        }

        public int G() {
            return this.f50921l0;
        }

        public Expression H(int i7) {
            return (Expression) this.f50923n0.get(i7);
        }

        public int I() {
            return this.f50923n0.size();
        }

        public int J() {
            return this.f50918i0;
        }

        public boolean K() {
            return (this.f50916g0 & 4) == 4;
        }

        public boolean L() {
            return (this.f50916g0 & 1) == 1;
        }

        public boolean M() {
            return (this.f50916g0 & 8) == 8;
        }

        public boolean N() {
            return (this.f50916g0 & 16) == 16;
        }

        public boolean O() {
            return (this.f50916g0 & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return Q();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return R(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f50916g0 & 1) == 1) {
                codedOutputStream.a0(1, this.f50917h0);
            }
            if ((this.f50916g0 & 2) == 2) {
                codedOutputStream.a0(2, this.f50918i0);
            }
            if ((this.f50916g0 & 4) == 4) {
                codedOutputStream.S(3, this.f50919j0.getNumber());
            }
            if ((this.f50916g0 & 8) == 8) {
                codedOutputStream.d0(4, this.f50920k0);
            }
            if ((this.f50916g0 & 16) == 16) {
                codedOutputStream.a0(5, this.f50921l0);
            }
            for (int i7 = 0; i7 < this.f50922m0.size(); i7++) {
                codedOutputStream.d0(6, (MessageLite) this.f50922m0.get(i7));
            }
            for (int i8 = 0; i8 < this.f50923n0.size(); i8++) {
                codedOutputStream.d0(7, (MessageLite) this.f50923n0.get(i8));
            }
            codedOutputStream.i0(this.f50915f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f50914r0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f50925p0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f50916g0 & 1) == 1 ? CodedOutputStream.o(1, this.f50917h0) : 0;
            if ((this.f50916g0 & 2) == 2) {
                iO += CodedOutputStream.o(2, this.f50918i0);
            }
            if ((this.f50916g0 & 4) == 4) {
                iO += CodedOutputStream.h(3, this.f50919j0.getNumber());
            }
            if ((this.f50916g0 & 8) == 8) {
                iO += CodedOutputStream.s(4, this.f50920k0);
            }
            if ((this.f50916g0 & 16) == 16) {
                iO += CodedOutputStream.o(5, this.f50921l0);
            }
            for (int i8 = 0; i8 < this.f50922m0.size(); i8++) {
                iO += CodedOutputStream.s(6, (MessageLite) this.f50922m0.get(i8));
            }
            for (int i9 = 0; i9 < this.f50923n0.size(); i9++) {
                iO += CodedOutputStream.s(7, (MessageLite) this.f50923n0.get(i9));
            }
            int size = iO + this.f50915f0.size();
            this.f50925p0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f50924o0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            if (M() && !F().isInitialized()) {
                this.f50924o0 = (byte) 0;
                return false;
            }
            for (int i7 = 0; i7 < B(); i7++) {
                if (!A(i7).isInitialized()) {
                    this.f50924o0 = (byte) 0;
                    return false;
                }
            }
            for (int i8 = 0; i8 < I(); i8++) {
                if (!H(i8).isInitialized()) {
                    this.f50924o0 = (byte) 0;
                    return false;
                }
            }
            this.f50924o0 = (byte) 1;
            return true;
        }

        private Expression(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f50924o0 = (byte) -1;
            this.f50925p0 = -1;
            this.f50915f0 = builder.g();
        }

        private Expression(boolean z6) {
            this.f50924o0 = (byte) -1;
            this.f50925p0 = -1;
            this.f50915f0 = ByteString.f51489b;
        }

        private Expression(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f50924o0 = (byte) -1;
            this.f50925p0 = -1;
            P();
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
                                this.f50916g0 |= 1;
                                this.f50917h0 = codedInputStream.s();
                            } else if (iK == 16) {
                                this.f50916g0 |= 2;
                                this.f50918i0 = codedInputStream.s();
                            } else if (iK == 24) {
                                int iN = codedInputStream.n();
                                ConstantValue constantValueA = ConstantValue.a(iN);
                                if (constantValueA == null) {
                                    codedOutputStreamJ.o0(iK);
                                    codedOutputStreamJ.o0(iN);
                                } else {
                                    this.f50916g0 |= 4;
                                    this.f50919j0 = constantValueA;
                                }
                            } else if (iK == 34) {
                                Type.Builder builder = (this.f50916g0 & 8) == 8 ? this.f50920k0.toBuilder() : null;
                                Type type = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                this.f50920k0 = type;
                                if (builder != null) {
                                    builder.h(type);
                                    this.f50920k0 = builder.q();
                                }
                                this.f50916g0 |= 8;
                            } else if (iK == 40) {
                                this.f50916g0 |= 16;
                                this.f50921l0 = codedInputStream.s();
                            } else if (iK == 50) {
                                if ((i7 & 32) != 32) {
                                    this.f50922m0 = new ArrayList();
                                    i7 |= 32;
                                }
                                this.f50922m0.add(codedInputStream.u(f50914r0, extensionRegistryLite));
                            } else if (iK != 58) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                if ((i7 & 64) != 64) {
                                    this.f50923n0 = new ArrayList();
                                    i7 |= 64;
                                }
                                this.f50923n0.add(codedInputStream.u(f50914r0, extensionRegistryLite));
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        if ((i7 & 32) == 32) {
                            this.f50922m0 = Collections.unmodifiableList(this.f50922m0);
                        }
                        if ((i7 & 64) == 64) {
                            this.f50923n0 = Collections.unmodifiableList(this.f50923n0);
                        }
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f50915f0 = outputD.l();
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
            if ((i7 & 32) == 32) {
                this.f50922m0 = Collections.unmodifiableList(this.f50922m0);
            }
            if ((i7 & 64) == 64) {
                this.f50923n0 = Collections.unmodifiableList(this.f50923n0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f50915f0 = outputD.l();
            }
            k();
        }
    }

    public static final class Function extends GeneratedMessageLite.ExtendableMessage<Function> implements FunctionOrBuilder {
        public static Parser A0 = new a();

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        private static final Function f50934z0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f50935g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f50936h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f50937i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private int f50938j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f50939k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private Type f50940l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private int f50941m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private List f50942n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private Type f50943o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        private int f50944p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        private List f50945q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private List f50946r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        private int f50947s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        private List f50948t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        private TypeTable f50949u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        private List f50950v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        private Contract f50951w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        private byte f50952x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        private int f50953y0;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Function, Builder> implements FunctionOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f50954h0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private int f50957k0;

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private int f50959m0;

            /* JADX INFO: renamed from: p0, reason: collision with root package name */
            private int f50962p0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private int f50955i0 = 6;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private int f50956j0 = 6;

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private Type f50958l0 = Type.V();

            /* JADX INFO: renamed from: n0, reason: collision with root package name */
            private List f50960n0 = Collections.emptyList();

            /* JADX INFO: renamed from: o0, reason: collision with root package name */
            private Type f50961o0 = Type.V();

            /* JADX INFO: renamed from: q0, reason: collision with root package name */
            private List f50963q0 = Collections.emptyList();

            /* JADX INFO: renamed from: r0, reason: collision with root package name */
            private List f50964r0 = Collections.emptyList();

            /* JADX INFO: renamed from: s0, reason: collision with root package name */
            private List f50965s0 = Collections.emptyList();

            /* JADX INFO: renamed from: t0, reason: collision with root package name */
            private TypeTable f50966t0 = TypeTable.u();

            /* JADX INFO: renamed from: u0, reason: collision with root package name */
            private List f50967u0 = Collections.emptyList();

            /* JADX INFO: renamed from: v0, reason: collision with root package name */
            private Contract f50968v0 = Contract.s();

            private Builder() {
                A();
            }

            private void A() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
                if ((this.f50954h0 & 512) != 512) {
                    this.f50964r0 = new ArrayList(this.f50964r0);
                    this.f50954h0 |= 512;
                }
            }

            private void u() {
                if ((this.f50954h0 & 256) != 256) {
                    this.f50963q0 = new ArrayList(this.f50963q0);
                    this.f50954h0 |= 256;
                }
            }

            private void x() {
                if ((this.f50954h0 & 32) != 32) {
                    this.f50960n0 = new ArrayList(this.f50960n0);
                    this.f50954h0 |= 32;
                }
            }

            private void y() {
                if ((this.f50954h0 & 1024) != 1024) {
                    this.f50965s0 = new ArrayList(this.f50965s0);
                    this.f50954h0 |= 1024;
                }
            }

            private void z() {
                if ((this.f50954h0 & 4096) != 4096) {
                    this.f50967u0 = new ArrayList(this.f50967u0);
                    this.f50954h0 |= 4096;
                }
            }

            public Builder B(Contract contract) {
                if ((this.f50954h0 & 8192) != 8192 || this.f50968v0 == Contract.s()) {
                    this.f50968v0 = contract;
                } else {
                    this.f50968v0 = Contract.x(this.f50968v0).h(contract).l();
                }
                this.f50954h0 |= 8192;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public Builder h(Function function) {
                if (function == Function.Y()) {
                    return this;
                }
                if (function.q0()) {
                    H(function.a0());
                }
                if (function.s0()) {
                    J(function.c0());
                }
                if (function.r0()) {
                    I(function.b0());
                }
                if (function.v0()) {
                    F(function.f0());
                }
                if (function.w0()) {
                    L(function.g0());
                }
                if (!function.f50942n0.isEmpty()) {
                    if (this.f50960n0.isEmpty()) {
                        this.f50960n0 = function.f50942n0;
                        this.f50954h0 &= -33;
                    } else {
                        x();
                        this.f50960n0.addAll(function.f50942n0);
                    }
                }
                if (function.t0()) {
                    E(function.d0());
                }
                if (function.u0()) {
                    K(function.e0());
                }
                if (!function.f50945q0.isEmpty()) {
                    if (this.f50963q0.isEmpty()) {
                        this.f50963q0 = function.f50945q0;
                        this.f50954h0 &= -257;
                    } else {
                        u();
                        this.f50963q0.addAll(function.f50945q0);
                    }
                }
                if (!function.f50946r0.isEmpty()) {
                    if (this.f50964r0.isEmpty()) {
                        this.f50964r0 = function.f50946r0;
                        this.f50954h0 &= -513;
                    } else {
                        t();
                        this.f50964r0.addAll(function.f50946r0);
                    }
                }
                if (!function.f50948t0.isEmpty()) {
                    if (this.f50965s0.isEmpty()) {
                        this.f50965s0 = function.f50948t0;
                        this.f50954h0 &= -1025;
                    } else {
                        y();
                        this.f50965s0.addAll(function.f50948t0);
                    }
                }
                if (function.x0()) {
                    G(function.k0());
                }
                if (!function.f50950v0.isEmpty()) {
                    if (this.f50967u0.isEmpty()) {
                        this.f50967u0 = function.f50950v0;
                        this.f50954h0 &= -4097;
                    } else {
                        z();
                        this.f50967u0.addAll(function.f50950v0);
                    }
                }
                if (function.p0()) {
                    B(function.X());
                }
                n(function);
                i(g().c(function.f50935g0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Function function = null;
                try {
                    try {
                        Function function2 = (Function) Function.A0.d(codedInputStream, extensionRegistryLite);
                        if (function2 != null) {
                            h(function2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        Function function3 = (Function) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            function = function3;
                            if (function != null) {
                                h(function);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (function != null) {
                        h(function);
                    }
                    throw th;
                }
            }

            public Builder E(Type type) {
                if ((this.f50954h0 & 64) != 64 || this.f50961o0 == Type.V()) {
                    this.f50961o0 = type;
                } else {
                    this.f50961o0 = Type.w0(this.f50961o0).h(type).q();
                }
                this.f50954h0 |= 64;
                return this;
            }

            public Builder F(Type type) {
                if ((this.f50954h0 & 8) != 8 || this.f50958l0 == Type.V()) {
                    this.f50958l0 = type;
                } else {
                    this.f50958l0 = Type.w0(this.f50958l0).h(type).q();
                }
                this.f50954h0 |= 8;
                return this;
            }

            public Builder G(TypeTable typeTable) {
                if ((this.f50954h0 & 2048) != 2048 || this.f50966t0 == TypeTable.u()) {
                    this.f50966t0 = typeTable;
                } else {
                    this.f50966t0 = TypeTable.C(this.f50966t0).h(typeTable).l();
                }
                this.f50954h0 |= 2048;
                return this;
            }

            public Builder H(int i7) {
                this.f50954h0 |= 1;
                this.f50955i0 = i7;
                return this;
            }

            public Builder I(int i7) {
                this.f50954h0 |= 4;
                this.f50957k0 = i7;
                return this;
            }

            public Builder J(int i7) {
                this.f50954h0 |= 2;
                this.f50956j0 = i7;
                return this;
            }

            public Builder K(int i7) {
                this.f50954h0 |= 128;
                this.f50962p0 = i7;
                return this;
            }

            public Builder L(int i7) {
                this.f50954h0 |= 16;
                this.f50959m0 = i7;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public Function build() {
                Function functionQ = q();
                if (functionQ.isInitialized()) {
                    return functionQ;
                }
                throw AbstractMessageLite.Builder.e(functionQ);
            }

            public Function q() {
                Function function = new Function(this);
                int i7 = this.f50954h0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                function.f50937i0 = this.f50955i0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                function.f50938j0 = this.f50956j0;
                if ((i7 & 4) == 4) {
                    i8 |= 4;
                }
                function.f50939k0 = this.f50957k0;
                if ((i7 & 8) == 8) {
                    i8 |= 8;
                }
                function.f50940l0 = this.f50958l0;
                if ((i7 & 16) == 16) {
                    i8 |= 16;
                }
                function.f50941m0 = this.f50959m0;
                if ((this.f50954h0 & 32) == 32) {
                    this.f50960n0 = Collections.unmodifiableList(this.f50960n0);
                    this.f50954h0 &= -33;
                }
                function.f50942n0 = this.f50960n0;
                if ((i7 & 64) == 64) {
                    i8 |= 32;
                }
                function.f50943o0 = this.f50961o0;
                if ((i7 & 128) == 128) {
                    i8 |= 64;
                }
                function.f50944p0 = this.f50962p0;
                if ((this.f50954h0 & 256) == 256) {
                    this.f50963q0 = Collections.unmodifiableList(this.f50963q0);
                    this.f50954h0 &= -257;
                }
                function.f50945q0 = this.f50963q0;
                if ((this.f50954h0 & 512) == 512) {
                    this.f50964r0 = Collections.unmodifiableList(this.f50964r0);
                    this.f50954h0 &= -513;
                }
                function.f50946r0 = this.f50964r0;
                if ((this.f50954h0 & 1024) == 1024) {
                    this.f50965s0 = Collections.unmodifiableList(this.f50965s0);
                    this.f50954h0 &= -1025;
                }
                function.f50948t0 = this.f50965s0;
                if ((i7 & 2048) == 2048) {
                    i8 |= 128;
                }
                function.f50949u0 = this.f50966t0;
                if ((this.f50954h0 & 4096) == 4096) {
                    this.f50967u0 = Collections.unmodifiableList(this.f50967u0);
                    this.f50954h0 &= -4097;
                }
                function.f50950v0 = this.f50967u0;
                if ((i7 & 8192) == 8192) {
                    i8 |= 256;
                }
                function.f50951w0 = this.f50968v0;
                function.f50936h0 = i8;
                return function;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Function d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Function(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Function function = new Function(true);
            f50934z0 = function;
            function.y0();
        }

        public static Builder A0(Function function) {
            return z0().h(function);
        }

        public static Function C0(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Function) A0.b(inputStream, extensionRegistryLite);
        }

        public static Function Y() {
            return f50934z0;
        }

        private void y0() {
            this.f50937i0 = 6;
            this.f50938j0 = 6;
            this.f50939k0 = 0;
            this.f50940l0 = Type.V();
            this.f50941m0 = 0;
            this.f50942n0 = Collections.emptyList();
            this.f50943o0 = Type.V();
            this.f50944p0 = 0;
            this.f50945q0 = Collections.emptyList();
            this.f50946r0 = Collections.emptyList();
            this.f50948t0 = Collections.emptyList();
            this.f50949u0 = TypeTable.u();
            this.f50950v0 = Collections.emptyList();
            this.f50951w0 = Contract.s();
        }

        public static Builder z0() {
            return Builder.s();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return z0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return A0(this);
        }

        public Type T(int i7) {
            return (Type) this.f50945q0.get(i7);
        }

        public int U() {
            return this.f50945q0.size();
        }

        public List V() {
            return this.f50946r0;
        }

        public List W() {
            return this.f50945q0;
        }

        public Contract X() {
            return this.f50951w0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public Function getDefaultInstanceForType() {
            return f50934z0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            if ((this.f50936h0 & 2) == 2) {
                codedOutputStream.a0(1, this.f50938j0);
            }
            if ((this.f50936h0 & 4) == 4) {
                codedOutputStream.a0(2, this.f50939k0);
            }
            if ((this.f50936h0 & 8) == 8) {
                codedOutputStream.d0(3, this.f50940l0);
            }
            for (int i7 = 0; i7 < this.f50942n0.size(); i7++) {
                codedOutputStream.d0(4, (MessageLite) this.f50942n0.get(i7));
            }
            if ((this.f50936h0 & 32) == 32) {
                codedOutputStream.d0(5, this.f50943o0);
            }
            for (int i8 = 0; i8 < this.f50948t0.size(); i8++) {
                codedOutputStream.d0(6, (MessageLite) this.f50948t0.get(i8));
            }
            if ((this.f50936h0 & 16) == 16) {
                codedOutputStream.a0(7, this.f50941m0);
            }
            if ((this.f50936h0 & 64) == 64) {
                codedOutputStream.a0(8, this.f50944p0);
            }
            if ((this.f50936h0 & 1) == 1) {
                codedOutputStream.a0(9, this.f50937i0);
            }
            for (int i9 = 0; i9 < this.f50945q0.size(); i9++) {
                codedOutputStream.d0(10, (MessageLite) this.f50945q0.get(i9));
            }
            if (V().size() > 0) {
                codedOutputStream.o0(90);
                codedOutputStream.o0(this.f50947s0);
            }
            for (int i10 = 0; i10 < this.f50946r0.size(); i10++) {
                codedOutputStream.b0(((Integer) this.f50946r0.get(i10)).intValue());
            }
            if ((this.f50936h0 & 128) == 128) {
                codedOutputStream.d0(30, this.f50949u0);
            }
            for (int i11 = 0; i11 < this.f50950v0.size(); i11++) {
                codedOutputStream.a0(31, ((Integer) this.f50950v0.get(i11)).intValue());
            }
            if ((this.f50936h0 & 256) == 256) {
                codedOutputStream.d0(32, this.f50951w0);
            }
            extensionWriterW.a(19000, codedOutputStream);
            codedOutputStream.i0(this.f50935g0);
        }

        public int a0() {
            return this.f50937i0;
        }

        public int b0() {
            return this.f50939k0;
        }

        public int c0() {
            return this.f50938j0;
        }

        public Type d0() {
            return this.f50943o0;
        }

        public int e0() {
            return this.f50944p0;
        }

        public Type f0() {
            return this.f50940l0;
        }

        public int g0() {
            return this.f50941m0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return A0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f50953y0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f50936h0 & 2) == 2 ? CodedOutputStream.o(1, this.f50938j0) : 0;
            if ((this.f50936h0 & 4) == 4) {
                iO += CodedOutputStream.o(2, this.f50939k0);
            }
            if ((this.f50936h0 & 8) == 8) {
                iO += CodedOutputStream.s(3, this.f50940l0);
            }
            for (int i8 = 0; i8 < this.f50942n0.size(); i8++) {
                iO += CodedOutputStream.s(4, (MessageLite) this.f50942n0.get(i8));
            }
            if ((this.f50936h0 & 32) == 32) {
                iO += CodedOutputStream.s(5, this.f50943o0);
            }
            for (int i9 = 0; i9 < this.f50948t0.size(); i9++) {
                iO += CodedOutputStream.s(6, (MessageLite) this.f50948t0.get(i9));
            }
            if ((this.f50936h0 & 16) == 16) {
                iO += CodedOutputStream.o(7, this.f50941m0);
            }
            if ((this.f50936h0 & 64) == 64) {
                iO += CodedOutputStream.o(8, this.f50944p0);
            }
            if ((this.f50936h0 & 1) == 1) {
                iO += CodedOutputStream.o(9, this.f50937i0);
            }
            for (int i10 = 0; i10 < this.f50945q0.size(); i10++) {
                iO += CodedOutputStream.s(10, (MessageLite) this.f50945q0.get(i10));
            }
            int iP = 0;
            for (int i11 = 0; i11 < this.f50946r0.size(); i11++) {
                iP += CodedOutputStream.p(((Integer) this.f50946r0.get(i11)).intValue());
            }
            int iS = iO + iP;
            if (!V().isEmpty()) {
                iS = iS + 1 + CodedOutputStream.p(iP);
            }
            this.f50947s0 = iP;
            if ((this.f50936h0 & 128) == 128) {
                iS += CodedOutputStream.s(30, this.f50949u0);
            }
            int iP2 = 0;
            for (int i12 = 0; i12 < this.f50950v0.size(); i12++) {
                iP2 += CodedOutputStream.p(((Integer) this.f50950v0.get(i12)).intValue());
            }
            int size = iS + iP2 + (o0().size() * 2);
            if ((this.f50936h0 & 256) == 256) {
                size += CodedOutputStream.s(32, this.f50951w0);
            }
            int iR = size + r() + this.f50935g0.size();
            this.f50953y0 = iR;
            return iR;
        }

        public TypeParameter h0(int i7) {
            return (TypeParameter) this.f50942n0.get(i7);
        }

        public int i0() {
            return this.f50942n0.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f50952x0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            if (!r0()) {
                this.f50952x0 = (byte) 0;
                return false;
            }
            if (v0() && !f0().isInitialized()) {
                this.f50952x0 = (byte) 0;
                return false;
            }
            for (int i7 = 0; i7 < i0(); i7++) {
                if (!h0(i7).isInitialized()) {
                    this.f50952x0 = (byte) 0;
                    return false;
                }
            }
            if (t0() && !d0().isInitialized()) {
                this.f50952x0 = (byte) 0;
                return false;
            }
            for (int i8 = 0; i8 < U(); i8++) {
                if (!T(i8).isInitialized()) {
                    this.f50952x0 = (byte) 0;
                    return false;
                }
            }
            for (int i9 = 0; i9 < m0(); i9++) {
                if (!l0(i9).isInitialized()) {
                    this.f50952x0 = (byte) 0;
                    return false;
                }
            }
            if (x0() && !k0().isInitialized()) {
                this.f50952x0 = (byte) 0;
                return false;
            }
            if (p0() && !X().isInitialized()) {
                this.f50952x0 = (byte) 0;
                return false;
            }
            if (q()) {
                this.f50952x0 = (byte) 1;
                return true;
            }
            this.f50952x0 = (byte) 0;
            return false;
        }

        public List j0() {
            return this.f50942n0;
        }

        public TypeTable k0() {
            return this.f50949u0;
        }

        public ValueParameter l0(int i7) {
            return (ValueParameter) this.f50948t0.get(i7);
        }

        public int m0() {
            return this.f50948t0.size();
        }

        public List n0() {
            return this.f50948t0;
        }

        public List o0() {
            return this.f50950v0;
        }

        public boolean p0() {
            return (this.f50936h0 & 256) == 256;
        }

        public boolean q0() {
            return (this.f50936h0 & 1) == 1;
        }

        public boolean r0() {
            return (this.f50936h0 & 4) == 4;
        }

        public boolean s0() {
            return (this.f50936h0 & 2) == 2;
        }

        public boolean t0() {
            return (this.f50936h0 & 32) == 32;
        }

        public boolean u0() {
            return (this.f50936h0 & 64) == 64;
        }

        public boolean v0() {
            return (this.f50936h0 & 8) == 8;
        }

        public boolean w0() {
            return (this.f50936h0 & 16) == 16;
        }

        public boolean x0() {
            return (this.f50936h0 & 128) == 128;
        }

        private Function(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f50947s0 = -1;
            this.f50952x0 = (byte) -1;
            this.f50953y0 = -1;
            this.f50935g0 = extendableBuilder.g();
        }

        private Function(boolean z6) {
            this.f50947s0 = -1;
            this.f50952x0 = (byte) -1;
            this.f50953y0 = -1;
            this.f50935g0 = ByteString.f51489b;
        }

        private Function(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f50947s0 = -1;
            this.f50952x0 = (byte) -1;
            this.f50953y0 = -1;
            y0();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            int i7 = 0;
            while (!z6) {
                try {
                    try {
                        try {
                            int iK = codedInputStream.K();
                            switch (iK) {
                                case 0:
                                    break;
                                case 8:
                                    this.f50936h0 |= 2;
                                    this.f50938j0 = codedInputStream.s();
                                    continue;
                                case 16:
                                    this.f50936h0 |= 4;
                                    this.f50939k0 = codedInputStream.s();
                                    continue;
                                case 26:
                                    Type.Builder builder = (this.f50936h0 & 8) == 8 ? this.f50940l0.toBuilder() : null;
                                    Type type = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                    this.f50940l0 = type;
                                    if (builder != null) {
                                        builder.h(type);
                                        this.f50940l0 = builder.q();
                                    }
                                    this.f50936h0 |= 8;
                                    continue;
                                case 34:
                                    int i8 = (i7 == true ? 1 : 0) & 32;
                                    i7 = i7;
                                    if (i8 != 32) {
                                        this.f50942n0 = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 32;
                                    }
                                    this.f50942n0.add(codedInputStream.u(TypeParameter.f51139s0, extensionRegistryLite));
                                    continue;
                                case 42:
                                    Type.Builder builder2 = (this.f50936h0 & 32) == 32 ? this.f50943o0.toBuilder() : null;
                                    Type type2 = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                    this.f50943o0 = type2;
                                    if (builder2 != null) {
                                        builder2.h(type2);
                                        this.f50943o0 = builder2.q();
                                    }
                                    this.f50936h0 |= 32;
                                    continue;
                                case 50:
                                    int i9 = (i7 == true ? 1 : 0) & 1024;
                                    i7 = i7;
                                    if (i9 != 1024) {
                                        this.f50948t0 = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 1024;
                                    }
                                    this.f50948t0.add(codedInputStream.u(ValueParameter.f51170r0, extensionRegistryLite));
                                    continue;
                                case 56:
                                    this.f50936h0 |= 16;
                                    this.f50941m0 = codedInputStream.s();
                                    continue;
                                case 64:
                                    this.f50936h0 |= 64;
                                    this.f50944p0 = codedInputStream.s();
                                    continue;
                                case 72:
                                    this.f50936h0 |= 1;
                                    this.f50937i0 = codedInputStream.s();
                                    continue;
                                case 82:
                                    int i10 = (i7 == true ? 1 : 0) & 256;
                                    i7 = i7;
                                    if (i10 != 256) {
                                        this.f50945q0 = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 256;
                                    }
                                    this.f50945q0.add(codedInputStream.u(Type.f51066z0, extensionRegistryLite));
                                    continue;
                                case 88:
                                    int i11 = (i7 == true ? 1 : 0) & 512;
                                    i7 = i7;
                                    if (i11 != 512) {
                                        this.f50946r0 = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 512;
                                    }
                                    this.f50946r0.add(Integer.valueOf(codedInputStream.s()));
                                    continue;
                                case 90:
                                    int iJ = codedInputStream.j(codedInputStream.A());
                                    int i12 = (i7 == true ? 1 : 0) & 512;
                                    i7 = i7;
                                    if (i12 != 512) {
                                        i7 = i7;
                                        if (codedInputStream.e() > 0) {
                                            this.f50946r0 = new ArrayList();
                                            i7 = (i7 == true ? 1 : 0) | 512;
                                        }
                                    }
                                    while (codedInputStream.e() > 0) {
                                        this.f50946r0.add(Integer.valueOf(codedInputStream.s()));
                                    }
                                    codedInputStream.i(iJ);
                                    continue;
                                case 242:
                                    TypeTable.Builder builder3 = (this.f50936h0 & 128) == 128 ? this.f50949u0.toBuilder() : null;
                                    TypeTable typeTable = (TypeTable) codedInputStream.u(TypeTable.f51159m0, extensionRegistryLite);
                                    this.f50949u0 = typeTable;
                                    if (builder3 != null) {
                                        builder3.h(typeTable);
                                        this.f50949u0 = builder3.l();
                                    }
                                    this.f50936h0 |= 128;
                                    continue;
                                case 248:
                                    int i13 = (i7 == true ? 1 : 0) & 4096;
                                    i7 = i7;
                                    if (i13 != 4096) {
                                        this.f50950v0 = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 4096;
                                    }
                                    this.f50950v0.add(Integer.valueOf(codedInputStream.s()));
                                    continue;
                                case 250:
                                    int iJ2 = codedInputStream.j(codedInputStream.A());
                                    int i14 = (i7 == true ? 1 : 0) & 4096;
                                    i7 = i7;
                                    if (i14 != 4096) {
                                        i7 = i7;
                                        if (codedInputStream.e() > 0) {
                                            this.f50950v0 = new ArrayList();
                                            i7 = (i7 == true ? 1 : 0) | 4096;
                                        }
                                    }
                                    while (codedInputStream.e() > 0) {
                                        this.f50950v0.add(Integer.valueOf(codedInputStream.s()));
                                    }
                                    codedInputStream.i(iJ2);
                                    continue;
                                case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED /* 258 */:
                                    Contract.Builder builder4 = (this.f50936h0 & 256) == 256 ? this.f50951w0.toBuilder() : null;
                                    Contract contract = (Contract) codedInputStream.u(Contract.f50882k0, extensionRegistryLite);
                                    this.f50951w0 = contract;
                                    if (builder4 != null) {
                                        builder4.h(contract);
                                        this.f50951w0 = builder4.l();
                                    }
                                    this.f50936h0 |= 256;
                                    continue;
                                default:
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                        break;
                                    }
                                    break;
                            }
                            z6 = true;
                        } catch (InvalidProtocolBufferException e7) {
                            throw e7.n(this);
                        }
                    } catch (IOException e8) {
                        throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                    }
                } catch (Throwable th) {
                    if (((i7 == true ? 1 : 0) & 32) == 32) {
                        this.f50942n0 = Collections.unmodifiableList(this.f50942n0);
                    }
                    if (((i7 == true ? 1 : 0) & 1024) == 1024) {
                        this.f50948t0 = Collections.unmodifiableList(this.f50948t0);
                    }
                    if (((i7 == true ? 1 : 0) & 256) == 256) {
                        this.f50945q0 = Collections.unmodifiableList(this.f50945q0);
                    }
                    if (((i7 == true ? 1 : 0) & 512) == 512) {
                        this.f50946r0 = Collections.unmodifiableList(this.f50946r0);
                    }
                    if (((i7 == true ? 1 : 0) & 4096) == 4096) {
                        this.f50950v0 = Collections.unmodifiableList(this.f50950v0);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f50935g0 = outputD.l();
                    }
                    k();
                    throw th;
                }
            }
            if (((i7 == true ? 1 : 0) & 32) == 32) {
                this.f50942n0 = Collections.unmodifiableList(this.f50942n0);
            }
            if (((i7 == true ? 1 : 0) & 1024) == 1024) {
                this.f50948t0 = Collections.unmodifiableList(this.f50948t0);
            }
            if (((i7 == true ? 1 : 0) & 256) == 256) {
                this.f50945q0 = Collections.unmodifiableList(this.f50945q0);
            }
            if (((i7 == true ? 1 : 0) & 512) == 512) {
                this.f50946r0 = Collections.unmodifiableList(this.f50946r0);
            }
            if (((i7 == true ? 1 : 0) & 4096) == 4096) {
                this.f50950v0 = Collections.unmodifiableList(this.f50950v0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f50935g0 = outputD.l();
            }
            k();
        }
    }

    public static final class Package extends GeneratedMessageLite.ExtendableMessage<Package> implements PackageOrBuilder {

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        private static final Package f50969p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public static Parser f50970q0 = new a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f50971g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f50972h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private List f50973i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private List f50974j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private List f50975k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private TypeTable f50976l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private VersionRequirementTable f50977m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private byte f50978n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private int f50979o0;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Package, Builder> implements PackageOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f50980h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private List f50981i0 = Collections.emptyList();

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private List f50982j0 = Collections.emptyList();

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private List f50983k0 = Collections.emptyList();

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private TypeTable f50984l0 = TypeTable.u();

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private VersionRequirementTable f50985m0 = VersionRequirementTable.s();

            private Builder() {
                y();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
                if ((this.f50980h0 & 1) != 1) {
                    this.f50981i0 = new ArrayList(this.f50981i0);
                    this.f50980h0 |= 1;
                }
            }

            private void u() {
                if ((this.f50980h0 & 2) != 2) {
                    this.f50982j0 = new ArrayList(this.f50982j0);
                    this.f50980h0 |= 2;
                }
            }

            private void x() {
                if ((this.f50980h0 & 4) != 4) {
                    this.f50983k0 = new ArrayList(this.f50983k0);
                    this.f50980h0 |= 4;
                }
            }

            private void y() {
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Package r6 = null;
                try {
                    try {
                        Package r7 = (Package) Package.f50970q0.d(codedInputStream, extensionRegistryLite);
                        if (r7 != null) {
                            h(r7);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        Package r8 = (Package) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            r6 = r8;
                            if (r6 != null) {
                                h(r6);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (r6 != null) {
                        h(r6);
                    }
                    throw th;
                }
            }

            public Builder B(TypeTable typeTable) {
                if ((this.f50980h0 & 8) != 8 || this.f50984l0 == TypeTable.u()) {
                    this.f50984l0 = typeTable;
                } else {
                    this.f50984l0 = TypeTable.C(this.f50984l0).h(typeTable).l();
                }
                this.f50980h0 |= 8;
                return this;
            }

            public Builder C(VersionRequirementTable versionRequirementTable) {
                if ((this.f50980h0 & 16) != 16 || this.f50985m0 == VersionRequirementTable.s()) {
                    this.f50985m0 = versionRequirementTable;
                } else {
                    this.f50985m0 = VersionRequirementTable.x(this.f50985m0).h(versionRequirementTable).l();
                }
                this.f50980h0 |= 16;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public Package build() {
                Package packageQ = q();
                if (packageQ.isInitialized()) {
                    return packageQ;
                }
                throw AbstractMessageLite.Builder.e(packageQ);
            }

            public Package q() {
                Package r6 = new Package(this);
                int i7 = this.f50980h0;
                if ((i7 & 1) == 1) {
                    this.f50981i0 = Collections.unmodifiableList(this.f50981i0);
                    this.f50980h0 &= -2;
                }
                r6.f50973i0 = this.f50981i0;
                if ((this.f50980h0 & 2) == 2) {
                    this.f50982j0 = Collections.unmodifiableList(this.f50982j0);
                    this.f50980h0 &= -3;
                }
                r6.f50974j0 = this.f50982j0;
                if ((this.f50980h0 & 4) == 4) {
                    this.f50983k0 = Collections.unmodifiableList(this.f50983k0);
                    this.f50980h0 &= -5;
                }
                r6.f50975k0 = this.f50983k0;
                int i8 = (i7 & 8) != 8 ? 0 : 1;
                r6.f50976l0 = this.f50984l0;
                if ((i7 & 16) == 16) {
                    i8 |= 2;
                }
                r6.f50977m0 = this.f50985m0;
                r6.f50972h0 = i8;
                return r6;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public Builder h(Package r6) {
                if (r6 == Package.I()) {
                    return this;
                }
                if (!r6.f50973i0.isEmpty()) {
                    if (this.f50981i0.isEmpty()) {
                        this.f50981i0 = r6.f50973i0;
                        this.f50980h0 &= -2;
                    } else {
                        t();
                        this.f50981i0.addAll(r6.f50973i0);
                    }
                }
                if (!r6.f50974j0.isEmpty()) {
                    if (this.f50982j0.isEmpty()) {
                        this.f50982j0 = r6.f50974j0;
                        this.f50980h0 &= -3;
                    } else {
                        u();
                        this.f50982j0.addAll(r6.f50974j0);
                    }
                }
                if (!r6.f50975k0.isEmpty()) {
                    if (this.f50983k0.isEmpty()) {
                        this.f50983k0 = r6.f50975k0;
                        this.f50980h0 &= -5;
                    } else {
                        x();
                        this.f50983k0.addAll(r6.f50975k0);
                    }
                }
                if (r6.V()) {
                    B(r6.T());
                }
                if (r6.W()) {
                    C(r6.U());
                }
                n(r6);
                i(g().c(r6.f50971g0));
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Package d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Package(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Package r6 = new Package(true);
            f50969p0 = r6;
            r6.X();
        }

        public static Package I() {
            return f50969p0;
        }

        private void X() {
            this.f50973i0 = Collections.emptyList();
            this.f50974j0 = Collections.emptyList();
            this.f50975k0 = Collections.emptyList();
            this.f50976l0 = TypeTable.u();
            this.f50977m0 = VersionRequirementTable.s();
        }

        public static Builder Y() {
            return Builder.s();
        }

        public static Builder Z(Package r6) {
            return Y().h(r6);
        }

        public static Package b0(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Package) f50970q0.b(inputStream, extensionRegistryLite);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Package getDefaultInstanceForType() {
            return f50969p0;
        }

        public Function K(int i7) {
            return (Function) this.f50973i0.get(i7);
        }

        public int L() {
            return this.f50973i0.size();
        }

        public List M() {
            return this.f50973i0;
        }

        public Property N(int i7) {
            return (Property) this.f50974j0.get(i7);
        }

        public int O() {
            return this.f50974j0.size();
        }

        public List P() {
            return this.f50974j0;
        }

        public TypeAlias Q(int i7) {
            return (TypeAlias) this.f50975k0.get(i7);
        }

        public int R() {
            return this.f50975k0.size();
        }

        public List S() {
            return this.f50975k0;
        }

        public TypeTable T() {
            return this.f50976l0;
        }

        public VersionRequirementTable U() {
            return this.f50977m0;
        }

        public boolean V() {
            return (this.f50972h0 & 1) == 1;
        }

        public boolean W() {
            return (this.f50972h0 & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            for (int i7 = 0; i7 < this.f50973i0.size(); i7++) {
                codedOutputStream.d0(3, (MessageLite) this.f50973i0.get(i7));
            }
            for (int i8 = 0; i8 < this.f50974j0.size(); i8++) {
                codedOutputStream.d0(4, (MessageLite) this.f50974j0.get(i8));
            }
            for (int i9 = 0; i9 < this.f50975k0.size(); i9++) {
                codedOutputStream.d0(5, (MessageLite) this.f50975k0.get(i9));
            }
            if ((this.f50972h0 & 1) == 1) {
                codedOutputStream.d0(30, this.f50976l0);
            }
            if ((this.f50972h0 & 2) == 2) {
                codedOutputStream.d0(32, this.f50977m0);
            }
            extensionWriterW.a(200, codedOutputStream);
            codedOutputStream.i0(this.f50971g0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return Y();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return Z(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f50970q0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f50979o0;
            if (i7 != -1) {
                return i7;
            }
            int iS = 0;
            for (int i8 = 0; i8 < this.f50973i0.size(); i8++) {
                iS += CodedOutputStream.s(3, (MessageLite) this.f50973i0.get(i8));
            }
            for (int i9 = 0; i9 < this.f50974j0.size(); i9++) {
                iS += CodedOutputStream.s(4, (MessageLite) this.f50974j0.get(i9));
            }
            for (int i10 = 0; i10 < this.f50975k0.size(); i10++) {
                iS += CodedOutputStream.s(5, (MessageLite) this.f50975k0.get(i10));
            }
            if ((this.f50972h0 & 1) == 1) {
                iS += CodedOutputStream.s(30, this.f50976l0);
            }
            if ((this.f50972h0 & 2) == 2) {
                iS += CodedOutputStream.s(32, this.f50977m0);
            }
            int iR = iS + r() + this.f50971g0.size();
            this.f50979o0 = iR;
            return iR;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f50978n0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            for (int i7 = 0; i7 < L(); i7++) {
                if (!K(i7).isInitialized()) {
                    this.f50978n0 = (byte) 0;
                    return false;
                }
            }
            for (int i8 = 0; i8 < O(); i8++) {
                if (!N(i8).isInitialized()) {
                    this.f50978n0 = (byte) 0;
                    return false;
                }
            }
            for (int i9 = 0; i9 < R(); i9++) {
                if (!Q(i9).isInitialized()) {
                    this.f50978n0 = (byte) 0;
                    return false;
                }
            }
            if (V() && !T().isInitialized()) {
                this.f50978n0 = (byte) 0;
                return false;
            }
            if (q()) {
                this.f50978n0 = (byte) 1;
                return true;
            }
            this.f50978n0 = (byte) 0;
            return false;
        }

        private Package(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f50978n0 = (byte) -1;
            this.f50979o0 = -1;
            this.f50971g0 = extendableBuilder.g();
        }

        private Package(boolean z6) {
            this.f50978n0 = (byte) -1;
            this.f50979o0 = -1;
            this.f50971g0 = ByteString.f51489b;
        }

        private Package(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f50978n0 = (byte) -1;
            this.f50979o0 = -1;
            X();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            int i7 = 0;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 26) {
                                int i8 = (i7 == true ? 1 : 0) & 1;
                                i7 = i7;
                                if (i8 != 1) {
                                    this.f50973i0 = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 1;
                                }
                                this.f50973i0.add(codedInputStream.u(Function.A0, extensionRegistryLite));
                            } else if (iK == 34) {
                                int i9 = (i7 == true ? 1 : 0) & 2;
                                i7 = i7;
                                if (i9 != 2) {
                                    this.f50974j0 = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 2;
                                }
                                this.f50974j0.add(codedInputStream.u(Property.A0, extensionRegistryLite));
                            } else if (iK != 42) {
                                if (iK == 242) {
                                    TypeTable.Builder builder = (this.f50972h0 & 1) == 1 ? this.f50976l0.toBuilder() : null;
                                    TypeTable typeTable = (TypeTable) codedInputStream.u(TypeTable.f51159m0, extensionRegistryLite);
                                    this.f50976l0 = typeTable;
                                    if (builder != null) {
                                        builder.h(typeTable);
                                        this.f50976l0 = builder.l();
                                    }
                                    this.f50972h0 |= 1;
                                } else if (iK != 258) {
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    }
                                } else {
                                    VersionRequirementTable.Builder builder2 = (this.f50972h0 & 2) == 2 ? this.f50977m0.toBuilder() : null;
                                    VersionRequirementTable versionRequirementTable = (VersionRequirementTable) codedInputStream.u(VersionRequirementTable.f51208k0, extensionRegistryLite);
                                    this.f50977m0 = versionRequirementTable;
                                    if (builder2 != null) {
                                        builder2.h(versionRequirementTable);
                                        this.f50977m0 = builder2.l();
                                    }
                                    this.f50972h0 |= 2;
                                }
                            } else {
                                int i10 = (i7 == true ? 1 : 0) & 4;
                                i7 = i7;
                                if (i10 != 4) {
                                    this.f50975k0 = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 4;
                                }
                                this.f50975k0.add(codedInputStream.u(TypeAlias.f51114u0, extensionRegistryLite));
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        if (((i7 == true ? 1 : 0) & 1) == 1) {
                            this.f50973i0 = Collections.unmodifiableList(this.f50973i0);
                        }
                        if (((i7 == true ? 1 : 0) & 2) == 2) {
                            this.f50974j0 = Collections.unmodifiableList(this.f50974j0);
                        }
                        if (((i7 == true ? 1 : 0) & 4) == 4) {
                            this.f50975k0 = Collections.unmodifiableList(this.f50975k0);
                        }
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f50971g0 = outputD.l();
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
            if (((i7 == true ? 1 : 0) & 1) == 1) {
                this.f50973i0 = Collections.unmodifiableList(this.f50973i0);
            }
            if (((i7 == true ? 1 : 0) & 2) == 2) {
                this.f50974j0 = Collections.unmodifiableList(this.f50974j0);
            }
            if (((i7 == true ? 1 : 0) & 4) == 4) {
                this.f50975k0 = Collections.unmodifiableList(this.f50975k0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f50971g0 = outputD.l();
            }
            k();
        }
    }

    public static final class PackageFragment extends GeneratedMessageLite.ExtendableMessage<PackageFragment> implements PackageFragmentOrBuilder {

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private static final PackageFragment f50986o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public static Parser f50987p0 = new a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f50988g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f50989h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private StringTable f50990i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private QualifiedNameTable f50991j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private Package f50992k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private List f50993l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private byte f50994m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private int f50995n0;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<PackageFragment, Builder> implements PackageFragmentOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f50996h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private StringTable f50997i0 = StringTable.s();

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private QualifiedNameTable f50998j0 = QualifiedNameTable.s();

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private Package f50999k0 = Package.I();

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private List f51000l0 = Collections.emptyList();

            private Builder() {
                u();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
                if ((this.f50996h0 & 8) != 8) {
                    this.f51000l0 = new ArrayList(this.f51000l0);
                    this.f50996h0 |= 8;
                }
            }

            private void u() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public PackageFragment build() {
                PackageFragment packageFragmentQ = q();
                if (packageFragmentQ.isInitialized()) {
                    return packageFragmentQ;
                }
                throw AbstractMessageLite.Builder.e(packageFragmentQ);
            }

            public PackageFragment q() {
                PackageFragment packageFragment = new PackageFragment(this);
                int i7 = this.f50996h0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                packageFragment.f50990i0 = this.f50997i0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                packageFragment.f50991j0 = this.f50998j0;
                if ((i7 & 4) == 4) {
                    i8 |= 4;
                }
                packageFragment.f50992k0 = this.f50999k0;
                if ((this.f50996h0 & 8) == 8) {
                    this.f51000l0 = Collections.unmodifiableList(this.f51000l0);
                    this.f50996h0 &= -9;
                }
                packageFragment.f50993l0 = this.f51000l0;
                packageFragment.f50989h0 = i8;
                return packageFragment;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public Builder h(PackageFragment packageFragment) {
                if (packageFragment == PackageFragment.I()) {
                    return this;
                }
                if (packageFragment.P()) {
                    z(packageFragment.M());
                }
                if (packageFragment.O()) {
                    y(packageFragment.L());
                }
                if (packageFragment.N()) {
                    x(packageFragment.K());
                }
                if (!packageFragment.f50993l0.isEmpty()) {
                    if (this.f51000l0.isEmpty()) {
                        this.f51000l0 = packageFragment.f50993l0;
                        this.f50996h0 &= -9;
                    } else {
                        t();
                        this.f51000l0.addAll(packageFragment.f50993l0);
                    }
                }
                n(packageFragment);
                i(g().c(packageFragment.f50988g0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                PackageFragment packageFragment = null;
                try {
                    try {
                        PackageFragment packageFragment2 = (PackageFragment) PackageFragment.f50987p0.d(codedInputStream, extensionRegistryLite);
                        if (packageFragment2 != null) {
                            h(packageFragment2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        PackageFragment packageFragment3 = (PackageFragment) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            packageFragment = packageFragment3;
                            if (packageFragment != null) {
                                h(packageFragment);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (packageFragment != null) {
                        h(packageFragment);
                    }
                    throw th;
                }
            }

            public Builder x(Package r6) {
                if ((this.f50996h0 & 4) != 4 || this.f50999k0 == Package.I()) {
                    this.f50999k0 = r6;
                } else {
                    this.f50999k0 = Package.Z(this.f50999k0).h(r6).q();
                }
                this.f50996h0 |= 4;
                return this;
            }

            public Builder y(QualifiedNameTable qualifiedNameTable) {
                if ((this.f50996h0 & 2) != 2 || this.f50998j0 == QualifiedNameTable.s()) {
                    this.f50998j0 = qualifiedNameTable;
                } else {
                    this.f50998j0 = QualifiedNameTable.x(this.f50998j0).h(qualifiedNameTable).l();
                }
                this.f50996h0 |= 2;
                return this;
            }

            public Builder z(StringTable stringTable) {
                if ((this.f50996h0 & 1) != 1 || this.f50997i0 == StringTable.s()) {
                    this.f50997i0 = stringTable;
                } else {
                    this.f50997i0 = StringTable.x(this.f50997i0).h(stringTable).l();
                }
                this.f50996h0 |= 1;
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public PackageFragment d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new PackageFragment(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            PackageFragment packageFragment = new PackageFragment(true);
            f50986o0 = packageFragment;
            packageFragment.Q();
        }

        public static PackageFragment I() {
            return f50986o0;
        }

        private void Q() {
            this.f50990i0 = StringTable.s();
            this.f50991j0 = QualifiedNameTable.s();
            this.f50992k0 = Package.I();
            this.f50993l0 = Collections.emptyList();
        }

        public static Builder R() {
            return Builder.s();
        }

        public static Builder S(PackageFragment packageFragment) {
            return R().h(packageFragment);
        }

        public static PackageFragment U(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PackageFragment) f50987p0.b(inputStream, extensionRegistryLite);
        }

        public Class F(int i7) {
            return (Class) this.f50993l0.get(i7);
        }

        public int G() {
            return this.f50993l0.size();
        }

        public List H() {
            return this.f50993l0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public PackageFragment getDefaultInstanceForType() {
            return f50986o0;
        }

        public Package K() {
            return this.f50992k0;
        }

        public QualifiedNameTable L() {
            return this.f50991j0;
        }

        public StringTable M() {
            return this.f50990i0;
        }

        public boolean N() {
            return (this.f50989h0 & 4) == 4;
        }

        public boolean O() {
            return (this.f50989h0 & 2) == 2;
        }

        public boolean P() {
            return (this.f50989h0 & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return R();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return S(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            if ((this.f50989h0 & 1) == 1) {
                codedOutputStream.d0(1, this.f50990i0);
            }
            if ((this.f50989h0 & 2) == 2) {
                codedOutputStream.d0(2, this.f50991j0);
            }
            if ((this.f50989h0 & 4) == 4) {
                codedOutputStream.d0(3, this.f50992k0);
            }
            for (int i7 = 0; i7 < this.f50993l0.size(); i7++) {
                codedOutputStream.d0(4, (MessageLite) this.f50993l0.get(i7));
            }
            extensionWriterW.a(200, codedOutputStream);
            codedOutputStream.i0(this.f50988g0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f50987p0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f50995n0;
            if (i7 != -1) {
                return i7;
            }
            int iS = (this.f50989h0 & 1) == 1 ? CodedOutputStream.s(1, this.f50990i0) : 0;
            if ((this.f50989h0 & 2) == 2) {
                iS += CodedOutputStream.s(2, this.f50991j0);
            }
            if ((this.f50989h0 & 4) == 4) {
                iS += CodedOutputStream.s(3, this.f50992k0);
            }
            for (int i8 = 0; i8 < this.f50993l0.size(); i8++) {
                iS += CodedOutputStream.s(4, (MessageLite) this.f50993l0.get(i8));
            }
            int iR = iS + r() + this.f50988g0.size();
            this.f50995n0 = iR;
            return iR;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f50994m0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            if (O() && !L().isInitialized()) {
                this.f50994m0 = (byte) 0;
                return false;
            }
            if (N() && !K().isInitialized()) {
                this.f50994m0 = (byte) 0;
                return false;
            }
            for (int i7 = 0; i7 < G(); i7++) {
                if (!F(i7).isInitialized()) {
                    this.f50994m0 = (byte) 0;
                    return false;
                }
            }
            if (q()) {
                this.f50994m0 = (byte) 1;
                return true;
            }
            this.f50994m0 = (byte) 0;
            return false;
        }

        private PackageFragment(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f50994m0 = (byte) -1;
            this.f50995n0 = -1;
            this.f50988g0 = extendableBuilder.g();
        }

        private PackageFragment(boolean z6) {
            this.f50994m0 = (byte) -1;
            this.f50995n0 = -1;
            this.f50988g0 = ByteString.f51489b;
        }

        private PackageFragment(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f50994m0 = (byte) -1;
            this.f50995n0 = -1;
            Q();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            char c7 = 0;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 10) {
                                StringTable.Builder builder = (this.f50989h0 & 1) == 1 ? this.f50990i0.toBuilder() : null;
                                StringTable stringTable = (StringTable) codedInputStream.u(StringTable.f51058k0, extensionRegistryLite);
                                this.f50990i0 = stringTable;
                                if (builder != null) {
                                    builder.h(stringTable);
                                    this.f50990i0 = builder.l();
                                }
                                this.f50989h0 |= 1;
                            } else if (iK == 18) {
                                QualifiedNameTable.Builder builder2 = (this.f50989h0 & 2) == 2 ? this.f50991j0.toBuilder() : null;
                                QualifiedNameTable qualifiedNameTable = (QualifiedNameTable) codedInputStream.u(QualifiedNameTable.f51037k0, extensionRegistryLite);
                                this.f50991j0 = qualifiedNameTable;
                                if (builder2 != null) {
                                    builder2.h(qualifiedNameTable);
                                    this.f50991j0 = builder2.l();
                                }
                                this.f50989h0 |= 2;
                            } else if (iK == 26) {
                                Package.Builder builder3 = (this.f50989h0 & 4) == 4 ? this.f50992k0.toBuilder() : null;
                                Package r6 = (Package) codedInputStream.u(Package.f50970q0, extensionRegistryLite);
                                this.f50992k0 = r6;
                                if (builder3 != null) {
                                    builder3.h(r6);
                                    this.f50992k0 = builder3.q();
                                }
                                this.f50989h0 |= 4;
                            } else if (iK != 34) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                int i7 = (c7 == true ? 1 : 0) & '\b';
                                c7 = c7;
                                if (i7 != 8) {
                                    this.f50993l0 = new ArrayList();
                                    c7 = '\b';
                                }
                                this.f50993l0.add(codedInputStream.u(Class.P0, extensionRegistryLite));
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        if (((c7 == true ? 1 : 0) & '\b') == 8) {
                            this.f50993l0 = Collections.unmodifiableList(this.f50993l0);
                        }
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f50988g0 = outputD.l();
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
            if (((c7 == true ? 1 : 0) & '\b') == 8) {
                this.f50993l0 = Collections.unmodifiableList(this.f50993l0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f50988g0 = outputD.l();
            }
            k();
        }
    }

    public static final class Property extends GeneratedMessageLite.ExtendableMessage<Property> implements PropertyOrBuilder {
        public static Parser A0 = new a();

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        private static final Property f51001z0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f51002g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f51003h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51004i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private int f51005j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f51006k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private Type f51007l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private int f51008m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private List f51009n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private Type f51010o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        private int f51011p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        private List f51012q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private List f51013r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        private int f51014s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        private ValueParameter f51015t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        private int f51016u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        private int f51017v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        private List f51018w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        private byte f51019x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        private int f51020y0;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Property, Builder> implements PropertyOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51021h0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private int f51024k0;

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private int f51026m0;

            /* JADX INFO: renamed from: p0, reason: collision with root package name */
            private int f51029p0;

            /* JADX INFO: renamed from: t0, reason: collision with root package name */
            private int f51033t0;

            /* JADX INFO: renamed from: u0, reason: collision with root package name */
            private int f51034u0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private int f51022i0 = 518;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private int f51023j0 = 2054;

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private Type f51025l0 = Type.V();

            /* JADX INFO: renamed from: n0, reason: collision with root package name */
            private List f51027n0 = Collections.emptyList();

            /* JADX INFO: renamed from: o0, reason: collision with root package name */
            private Type f51028o0 = Type.V();

            /* JADX INFO: renamed from: q0, reason: collision with root package name */
            private List f51030q0 = Collections.emptyList();

            /* JADX INFO: renamed from: r0, reason: collision with root package name */
            private List f51031r0 = Collections.emptyList();

            /* JADX INFO: renamed from: s0, reason: collision with root package name */
            private ValueParameter f51032s0 = ValueParameter.G();

            /* JADX INFO: renamed from: v0, reason: collision with root package name */
            private List f51035v0 = Collections.emptyList();

            private Builder() {
                z();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
                if ((this.f51021h0 & 512) != 512) {
                    this.f51031r0 = new ArrayList(this.f51031r0);
                    this.f51021h0 |= 512;
                }
            }

            private void u() {
                if ((this.f51021h0 & 256) != 256) {
                    this.f51030q0 = new ArrayList(this.f51030q0);
                    this.f51021h0 |= 256;
                }
            }

            private void x() {
                if ((this.f51021h0 & 32) != 32) {
                    this.f51027n0 = new ArrayList(this.f51027n0);
                    this.f51021h0 |= 32;
                }
            }

            private void y() {
                if ((this.f51021h0 & 8192) != 8192) {
                    this.f51035v0 = new ArrayList(this.f51035v0);
                    this.f51021h0 |= 8192;
                }
            }

            private void z() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public Builder h(Property property) {
                if (property == Property.W()) {
                    return this;
                }
                if (property.m0()) {
                    F(property.Y());
                }
                if (property.p0()) {
                    I(property.b0());
                }
                if (property.o0()) {
                    H(property.a0());
                }
                if (property.s0()) {
                    D(property.e0());
                }
                if (property.t0()) {
                    K(property.f0());
                }
                if (!property.f51009n0.isEmpty()) {
                    if (this.f51027n0.isEmpty()) {
                        this.f51027n0 = property.f51009n0;
                        this.f51021h0 &= -33;
                    } else {
                        x();
                        this.f51027n0.addAll(property.f51009n0);
                    }
                }
                if (property.q0()) {
                    C(property.c0());
                }
                if (property.r0()) {
                    J(property.d0());
                }
                if (!property.f51012q0.isEmpty()) {
                    if (this.f51030q0.isEmpty()) {
                        this.f51030q0 = property.f51012q0;
                        this.f51021h0 &= -257;
                    } else {
                        u();
                        this.f51030q0.addAll(property.f51012q0);
                    }
                }
                if (!property.f51013r0.isEmpty()) {
                    if (this.f51031r0.isEmpty()) {
                        this.f51031r0 = property.f51013r0;
                        this.f51021h0 &= -513;
                    } else {
                        t();
                        this.f51031r0.addAll(property.f51013r0);
                    }
                }
                if (property.v0()) {
                    E(property.h0());
                }
                if (property.n0()) {
                    G(property.Z());
                }
                if (property.u0()) {
                    L(property.g0());
                }
                if (!property.f51018w0.isEmpty()) {
                    if (this.f51035v0.isEmpty()) {
                        this.f51035v0 = property.f51018w0;
                        this.f51021h0 &= -8193;
                    } else {
                        y();
                        this.f51035v0.addAll(property.f51018w0);
                    }
                }
                n(property);
                i(g().c(property.f51002g0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Property property = null;
                try {
                    try {
                        Property property2 = (Property) Property.A0.d(codedInputStream, extensionRegistryLite);
                        if (property2 != null) {
                            h(property2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        Property property3 = (Property) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            property = property3;
                            if (property != null) {
                                h(property);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (property != null) {
                        h(property);
                    }
                    throw th;
                }
            }

            public Builder C(Type type) {
                if ((this.f51021h0 & 64) != 64 || this.f51028o0 == Type.V()) {
                    this.f51028o0 = type;
                } else {
                    this.f51028o0 = Type.w0(this.f51028o0).h(type).q();
                }
                this.f51021h0 |= 64;
                return this;
            }

            public Builder D(Type type) {
                if ((this.f51021h0 & 8) != 8 || this.f51025l0 == Type.V()) {
                    this.f51025l0 = type;
                } else {
                    this.f51025l0 = Type.w0(this.f51025l0).h(type).q();
                }
                this.f51021h0 |= 8;
                return this;
            }

            public Builder E(ValueParameter valueParameter) {
                if ((this.f51021h0 & 1024) != 1024 || this.f51032s0 == ValueParameter.G()) {
                    this.f51032s0 = valueParameter;
                } else {
                    this.f51032s0 = ValueParameter.W(this.f51032s0).h(valueParameter).q();
                }
                this.f51021h0 |= 1024;
                return this;
            }

            public Builder F(int i7) {
                this.f51021h0 |= 1;
                this.f51022i0 = i7;
                return this;
            }

            public Builder G(int i7) {
                this.f51021h0 |= 2048;
                this.f51033t0 = i7;
                return this;
            }

            public Builder H(int i7) {
                this.f51021h0 |= 4;
                this.f51024k0 = i7;
                return this;
            }

            public Builder I(int i7) {
                this.f51021h0 |= 2;
                this.f51023j0 = i7;
                return this;
            }

            public Builder J(int i7) {
                this.f51021h0 |= 128;
                this.f51029p0 = i7;
                return this;
            }

            public Builder K(int i7) {
                this.f51021h0 |= 16;
                this.f51026m0 = i7;
                return this;
            }

            public Builder L(int i7) {
                this.f51021h0 |= 4096;
                this.f51034u0 = i7;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public Property build() {
                Property propertyQ = q();
                if (propertyQ.isInitialized()) {
                    return propertyQ;
                }
                throw AbstractMessageLite.Builder.e(propertyQ);
            }

            public Property q() {
                Property property = new Property(this);
                int i7 = this.f51021h0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                property.f51004i0 = this.f51022i0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                property.f51005j0 = this.f51023j0;
                if ((i7 & 4) == 4) {
                    i8 |= 4;
                }
                property.f51006k0 = this.f51024k0;
                if ((i7 & 8) == 8) {
                    i8 |= 8;
                }
                property.f51007l0 = this.f51025l0;
                if ((i7 & 16) == 16) {
                    i8 |= 16;
                }
                property.f51008m0 = this.f51026m0;
                if ((this.f51021h0 & 32) == 32) {
                    this.f51027n0 = Collections.unmodifiableList(this.f51027n0);
                    this.f51021h0 &= -33;
                }
                property.f51009n0 = this.f51027n0;
                if ((i7 & 64) == 64) {
                    i8 |= 32;
                }
                property.f51010o0 = this.f51028o0;
                if ((i7 & 128) == 128) {
                    i8 |= 64;
                }
                property.f51011p0 = this.f51029p0;
                if ((this.f51021h0 & 256) == 256) {
                    this.f51030q0 = Collections.unmodifiableList(this.f51030q0);
                    this.f51021h0 &= -257;
                }
                property.f51012q0 = this.f51030q0;
                if ((this.f51021h0 & 512) == 512) {
                    this.f51031r0 = Collections.unmodifiableList(this.f51031r0);
                    this.f51021h0 &= -513;
                }
                property.f51013r0 = this.f51031r0;
                if ((i7 & 1024) == 1024) {
                    i8 |= 128;
                }
                property.f51015t0 = this.f51032s0;
                if ((i7 & 2048) == 2048) {
                    i8 |= 256;
                }
                property.f51016u0 = this.f51033t0;
                if ((i7 & 4096) == 4096) {
                    i8 |= 512;
                }
                property.f51017v0 = this.f51034u0;
                if ((this.f51021h0 & 8192) == 8192) {
                    this.f51035v0 = Collections.unmodifiableList(this.f51035v0);
                    this.f51021h0 &= -8193;
                }
                property.f51018w0 = this.f51035v0;
                property.f51003h0 = i8;
                return property;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Property d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Property(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Property property = new Property(true);
            f51001z0 = property;
            property.w0();
        }

        public static Property W() {
            return f51001z0;
        }

        private void w0() {
            this.f51004i0 = 518;
            this.f51005j0 = 2054;
            this.f51006k0 = 0;
            this.f51007l0 = Type.V();
            this.f51008m0 = 0;
            this.f51009n0 = Collections.emptyList();
            this.f51010o0 = Type.V();
            this.f51011p0 = 0;
            this.f51012q0 = Collections.emptyList();
            this.f51013r0 = Collections.emptyList();
            this.f51015t0 = ValueParameter.G();
            this.f51016u0 = 0;
            this.f51017v0 = 0;
            this.f51018w0 = Collections.emptyList();
        }

        public static Builder x0() {
            return Builder.s();
        }

        public static Builder y0(Property property) {
            return x0().h(property);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return y0(this);
        }

        public Type S(int i7) {
            return (Type) this.f51012q0.get(i7);
        }

        public int T() {
            return this.f51012q0.size();
        }

        public List U() {
            return this.f51013r0;
        }

        public List V() {
            return this.f51012q0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public Property getDefaultInstanceForType() {
            return f51001z0;
        }

        public int Y() {
            return this.f51004i0;
        }

        public int Z() {
            return this.f51016u0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            if ((this.f51003h0 & 2) == 2) {
                codedOutputStream.a0(1, this.f51005j0);
            }
            if ((this.f51003h0 & 4) == 4) {
                codedOutputStream.a0(2, this.f51006k0);
            }
            if ((this.f51003h0 & 8) == 8) {
                codedOutputStream.d0(3, this.f51007l0);
            }
            for (int i7 = 0; i7 < this.f51009n0.size(); i7++) {
                codedOutputStream.d0(4, (MessageLite) this.f51009n0.get(i7));
            }
            if ((this.f51003h0 & 32) == 32) {
                codedOutputStream.d0(5, this.f51010o0);
            }
            if ((this.f51003h0 & 128) == 128) {
                codedOutputStream.d0(6, this.f51015t0);
            }
            if ((this.f51003h0 & 256) == 256) {
                codedOutputStream.a0(7, this.f51016u0);
            }
            if ((this.f51003h0 & 512) == 512) {
                codedOutputStream.a0(8, this.f51017v0);
            }
            if ((this.f51003h0 & 16) == 16) {
                codedOutputStream.a0(9, this.f51008m0);
            }
            if ((this.f51003h0 & 64) == 64) {
                codedOutputStream.a0(10, this.f51011p0);
            }
            if ((this.f51003h0 & 1) == 1) {
                codedOutputStream.a0(11, this.f51004i0);
            }
            for (int i8 = 0; i8 < this.f51012q0.size(); i8++) {
                codedOutputStream.d0(12, (MessageLite) this.f51012q0.get(i8));
            }
            if (U().size() > 0) {
                codedOutputStream.o0(106);
                codedOutputStream.o0(this.f51014s0);
            }
            for (int i9 = 0; i9 < this.f51013r0.size(); i9++) {
                codedOutputStream.b0(((Integer) this.f51013r0.get(i9)).intValue());
            }
            for (int i10 = 0; i10 < this.f51018w0.size(); i10++) {
                codedOutputStream.a0(31, ((Integer) this.f51018w0.get(i10)).intValue());
            }
            extensionWriterW.a(19000, codedOutputStream);
            codedOutputStream.i0(this.f51002g0);
        }

        public int a0() {
            return this.f51006k0;
        }

        public int b0() {
            return this.f51005j0;
        }

        public Type c0() {
            return this.f51010o0;
        }

        public int d0() {
            return this.f51011p0;
        }

        public Type e0() {
            return this.f51007l0;
        }

        public int f0() {
            return this.f51008m0;
        }

        public int g0() {
            return this.f51017v0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return A0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51020y0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f51003h0 & 2) == 2 ? CodedOutputStream.o(1, this.f51005j0) : 0;
            if ((this.f51003h0 & 4) == 4) {
                iO += CodedOutputStream.o(2, this.f51006k0);
            }
            if ((this.f51003h0 & 8) == 8) {
                iO += CodedOutputStream.s(3, this.f51007l0);
            }
            for (int i8 = 0; i8 < this.f51009n0.size(); i8++) {
                iO += CodedOutputStream.s(4, (MessageLite) this.f51009n0.get(i8));
            }
            if ((this.f51003h0 & 32) == 32) {
                iO += CodedOutputStream.s(5, this.f51010o0);
            }
            if ((this.f51003h0 & 128) == 128) {
                iO += CodedOutputStream.s(6, this.f51015t0);
            }
            if ((this.f51003h0 & 256) == 256) {
                iO += CodedOutputStream.o(7, this.f51016u0);
            }
            if ((this.f51003h0 & 512) == 512) {
                iO += CodedOutputStream.o(8, this.f51017v0);
            }
            if ((this.f51003h0 & 16) == 16) {
                iO += CodedOutputStream.o(9, this.f51008m0);
            }
            if ((this.f51003h0 & 64) == 64) {
                iO += CodedOutputStream.o(10, this.f51011p0);
            }
            if ((this.f51003h0 & 1) == 1) {
                iO += CodedOutputStream.o(11, this.f51004i0);
            }
            for (int i9 = 0; i9 < this.f51012q0.size(); i9++) {
                iO += CodedOutputStream.s(12, (MessageLite) this.f51012q0.get(i9));
            }
            int iP = 0;
            for (int i10 = 0; i10 < this.f51013r0.size(); i10++) {
                iP += CodedOutputStream.p(((Integer) this.f51013r0.get(i10)).intValue());
            }
            int iP2 = iO + iP;
            if (!U().isEmpty()) {
                iP2 = iP2 + 1 + CodedOutputStream.p(iP);
            }
            this.f51014s0 = iP;
            int iP3 = 0;
            for (int i11 = 0; i11 < this.f51018w0.size(); i11++) {
                iP3 += CodedOutputStream.p(((Integer) this.f51018w0.get(i11)).intValue());
            }
            int size = iP2 + iP3 + (l0().size() * 2) + r() + this.f51002g0.size();
            this.f51020y0 = size;
            return size;
        }

        public ValueParameter h0() {
            return this.f51015t0;
        }

        public TypeParameter i0(int i7) {
            return (TypeParameter) this.f51009n0.get(i7);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51019x0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            if (!o0()) {
                this.f51019x0 = (byte) 0;
                return false;
            }
            if (s0() && !e0().isInitialized()) {
                this.f51019x0 = (byte) 0;
                return false;
            }
            for (int i7 = 0; i7 < j0(); i7++) {
                if (!i0(i7).isInitialized()) {
                    this.f51019x0 = (byte) 0;
                    return false;
                }
            }
            if (q0() && !c0().isInitialized()) {
                this.f51019x0 = (byte) 0;
                return false;
            }
            for (int i8 = 0; i8 < T(); i8++) {
                if (!S(i8).isInitialized()) {
                    this.f51019x0 = (byte) 0;
                    return false;
                }
            }
            if (v0() && !h0().isInitialized()) {
                this.f51019x0 = (byte) 0;
                return false;
            }
            if (q()) {
                this.f51019x0 = (byte) 1;
                return true;
            }
            this.f51019x0 = (byte) 0;
            return false;
        }

        public int j0() {
            return this.f51009n0.size();
        }

        public List k0() {
            return this.f51009n0;
        }

        public List l0() {
            return this.f51018w0;
        }

        public boolean m0() {
            return (this.f51003h0 & 1) == 1;
        }

        public boolean n0() {
            return (this.f51003h0 & 256) == 256;
        }

        public boolean o0() {
            return (this.f51003h0 & 4) == 4;
        }

        public boolean p0() {
            return (this.f51003h0 & 2) == 2;
        }

        public boolean q0() {
            return (this.f51003h0 & 32) == 32;
        }

        public boolean r0() {
            return (this.f51003h0 & 64) == 64;
        }

        public boolean s0() {
            return (this.f51003h0 & 8) == 8;
        }

        public boolean t0() {
            return (this.f51003h0 & 16) == 16;
        }

        public boolean u0() {
            return (this.f51003h0 & 512) == 512;
        }

        public boolean v0() {
            return (this.f51003h0 & 128) == 128;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return x0();
        }

        private Property(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f51014s0 = -1;
            this.f51019x0 = (byte) -1;
            this.f51020y0 = -1;
            this.f51002g0 = extendableBuilder.g();
        }

        private Property(boolean z6) {
            this.f51014s0 = -1;
            this.f51019x0 = (byte) -1;
            this.f51020y0 = -1;
            this.f51002g0 = ByteString.f51489b;
        }

        private Property(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51014s0 = -1;
            this.f51019x0 = (byte) -1;
            this.f51020y0 = -1;
            w0();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            int i7 = 0;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        switch (iK) {
                            case 0:
                                break;
                            case 8:
                                this.f51003h0 |= 2;
                                this.f51005j0 = codedInputStream.s();
                                continue;
                            case 16:
                                this.f51003h0 |= 4;
                                this.f51006k0 = codedInputStream.s();
                                continue;
                            case 26:
                                Type.Builder builder = (this.f51003h0 & 8) == 8 ? this.f51007l0.toBuilder() : null;
                                Type type = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                this.f51007l0 = type;
                                if (builder != null) {
                                    builder.h(type);
                                    this.f51007l0 = builder.q();
                                }
                                this.f51003h0 |= 8;
                                continue;
                            case 34:
                                int i8 = (i7 == true ? 1 : 0) & 32;
                                i7 = i7;
                                if (i8 != 32) {
                                    this.f51009n0 = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 32;
                                }
                                this.f51009n0.add(codedInputStream.u(TypeParameter.f51139s0, extensionRegistryLite));
                                continue;
                            case 42:
                                Type.Builder builder2 = (this.f51003h0 & 32) == 32 ? this.f51010o0.toBuilder() : null;
                                Type type2 = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                this.f51010o0 = type2;
                                if (builder2 != null) {
                                    builder2.h(type2);
                                    this.f51010o0 = builder2.q();
                                }
                                this.f51003h0 |= 32;
                                continue;
                            case 50:
                                ValueParameter.Builder builder3 = (this.f51003h0 & 128) == 128 ? this.f51015t0.toBuilder() : null;
                                ValueParameter valueParameter = (ValueParameter) codedInputStream.u(ValueParameter.f51170r0, extensionRegistryLite);
                                this.f51015t0 = valueParameter;
                                if (builder3 != null) {
                                    builder3.h(valueParameter);
                                    this.f51015t0 = builder3.q();
                                }
                                this.f51003h0 |= 128;
                                continue;
                            case 56:
                                this.f51003h0 |= 256;
                                this.f51016u0 = codedInputStream.s();
                                continue;
                            case 64:
                                this.f51003h0 |= 512;
                                this.f51017v0 = codedInputStream.s();
                                continue;
                            case 72:
                                this.f51003h0 |= 16;
                                this.f51008m0 = codedInputStream.s();
                                continue;
                            case 80:
                                this.f51003h0 |= 64;
                                this.f51011p0 = codedInputStream.s();
                                continue;
                            case 88:
                                this.f51003h0 |= 1;
                                this.f51004i0 = codedInputStream.s();
                                continue;
                            case 98:
                                int i9 = (i7 == true ? 1 : 0) & 256;
                                i7 = i7;
                                if (i9 != 256) {
                                    this.f51012q0 = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 256;
                                }
                                this.f51012q0.add(codedInputStream.u(Type.f51066z0, extensionRegistryLite));
                                continue;
                            case 104:
                                int i10 = (i7 == true ? 1 : 0) & 512;
                                i7 = i7;
                                if (i10 != 512) {
                                    this.f51013r0 = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 512;
                                }
                                this.f51013r0.add(Integer.valueOf(codedInputStream.s()));
                                continue;
                            case 106:
                                int iJ = codedInputStream.j(codedInputStream.A());
                                int i11 = (i7 == true ? 1 : 0) & 512;
                                i7 = i7;
                                if (i11 != 512) {
                                    i7 = i7;
                                    if (codedInputStream.e() > 0) {
                                        this.f51013r0 = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 512;
                                    }
                                }
                                while (codedInputStream.e() > 0) {
                                    this.f51013r0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ);
                                continue;
                            case 248:
                                int i12 = (i7 == true ? 1 : 0) & 8192;
                                i7 = i7;
                                if (i12 != 8192) {
                                    this.f51018w0 = new ArrayList();
                                    i7 = (i7 == true ? 1 : 0) | 8192;
                                }
                                this.f51018w0.add(Integer.valueOf(codedInputStream.s()));
                                continue;
                            case 250:
                                int iJ2 = codedInputStream.j(codedInputStream.A());
                                int i13 = (i7 == true ? 1 : 0) & 8192;
                                i7 = i7;
                                if (i13 != 8192) {
                                    i7 = i7;
                                    if (codedInputStream.e() > 0) {
                                        this.f51018w0 = new ArrayList();
                                        i7 = (i7 == true ? 1 : 0) | 8192;
                                    }
                                }
                                while (codedInputStream.e() > 0) {
                                    this.f51018w0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ2);
                                continue;
                            default:
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    break;
                                }
                                break;
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        if (((i7 == true ? 1 : 0) & 32) == 32) {
                            this.f51009n0 = Collections.unmodifiableList(this.f51009n0);
                        }
                        if (((i7 == true ? 1 : 0) & 256) == 256) {
                            this.f51012q0 = Collections.unmodifiableList(this.f51012q0);
                        }
                        if (((i7 == true ? 1 : 0) & 512) == 512) {
                            this.f51013r0 = Collections.unmodifiableList(this.f51013r0);
                        }
                        if (((i7 == true ? 1 : 0) & 8192) == 8192) {
                            this.f51018w0 = Collections.unmodifiableList(this.f51018w0);
                        }
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f51002g0 = outputD.l();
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
            if (((i7 == true ? 1 : 0) & 32) == 32) {
                this.f51009n0 = Collections.unmodifiableList(this.f51009n0);
            }
            if (((i7 == true ? 1 : 0) & 256) == 256) {
                this.f51012q0 = Collections.unmodifiableList(this.f51012q0);
            }
            if (((i7 == true ? 1 : 0) & 512) == 512) {
                this.f51013r0 = Collections.unmodifiableList(this.f51013r0);
            }
            if (((i7 == true ? 1 : 0) & 8192) == 8192) {
                this.f51018w0 = Collections.unmodifiableList(this.f51018w0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51002g0 = outputD.l();
            }
            k();
        }
    }

    public static final class StringTable extends GeneratedMessageLite implements StringTableOrBuilder {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private static final StringTable f51057j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public static Parser f51058k0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f51059f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private LazyStringList f51060g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private byte f51061h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51062i0;

        public static final class Builder extends GeneratedMessageLite.Builder<StringTable, Builder> implements StringTableOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f51063f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private LazyStringList f51064g0 = LazyStringArrayList.f51554f0;

            private Builder() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
                if ((this.f51063f0 & 1) != 1) {
                    this.f51064g0 = new LazyStringArrayList(this.f51064g0);
                    this.f51063f0 |= 1;
                }
            }

            private void p() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public StringTable build() {
                StringTable stringTableL = l();
                if (stringTableL.isInitialized()) {
                    return stringTableL;
                }
                throw AbstractMessageLite.Builder.e(stringTableL);
            }

            public StringTable l() {
                StringTable stringTable = new StringTable(this);
                if ((this.f51063f0 & 1) == 1) {
                    this.f51064g0 = this.f51064g0.getUnmodifiableView();
                    this.f51063f0 &= -2;
                }
                stringTable.f51060g0 = this.f51064g0;
                return stringTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder h(StringTable stringTable) {
                if (stringTable == StringTable.s()) {
                    return this;
                }
                if (!stringTable.f51060g0.isEmpty()) {
                    if (this.f51064g0.isEmpty()) {
                        this.f51064g0 = stringTable.f51060g0;
                        this.f51063f0 &= -2;
                    } else {
                        o();
                        this.f51064g0.addAll(stringTable.f51060g0);
                    }
                }
                i(g().c(stringTable.f51059f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                StringTable stringTable = null;
                try {
                    try {
                        StringTable stringTable2 = (StringTable) StringTable.f51058k0.d(codedInputStream, extensionRegistryLite);
                        if (stringTable2 != null) {
                            h(stringTable2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        StringTable stringTable3 = (StringTable) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            stringTable = stringTable3;
                            if (stringTable != null) {
                                h(stringTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (stringTable != null) {
                        h(stringTable);
                    }
                    throw th;
                }
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public StringTable d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new StringTable(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            StringTable stringTable = new StringTable(true);
            f51057j0 = stringTable;
            stringTable.v();
        }

        public static StringTable s() {
            return f51057j0;
        }

        private void v() {
            this.f51060g0 = LazyStringArrayList.f51554f0;
        }

        public static Builder w() {
            return Builder.n();
        }

        public static Builder x(StringTable stringTable) {
            return w().h(stringTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i7 = 0; i7 < this.f51060g0.size(); i7++) {
                codedOutputStream.O(1, this.f51060g0.getByteString(i7));
            }
            codedOutputStream.i0(this.f51059f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51058k0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51062i0;
            if (i7 != -1) {
                return i7;
            }
            int iE = 0;
            for (int i8 = 0; i8 < this.f51060g0.size(); i8++) {
                iE += CodedOutputStream.e(this.f51060g0.getByteString(i8));
            }
            int size = iE + u().size() + this.f51059f0.size();
            this.f51062i0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51061h0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            this.f51061h0 = (byte) 1;
            return true;
        }

        public String t(int i7) {
            return this.f51060g0.get(i7);
        }

        public ProtocolStringList u() {
            return this.f51060g0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return w();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return x(this);
        }

        private StringTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f51061h0 = (byte) -1;
            this.f51062i0 = -1;
            this.f51059f0 = builder.g();
        }

        private StringTable(boolean z6) {
            this.f51061h0 = (byte) -1;
            this.f51062i0 = -1;
            this.f51059f0 = ByteString.f51489b;
        }

        private StringTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51061h0 = (byte) -1;
            this.f51062i0 = -1;
            v();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            boolean z7 = false;
            while (!z6) {
                try {
                    try {
                        try {
                            int iK = codedInputStream.K();
                            if (iK != 0) {
                                if (iK != 10) {
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    }
                                } else {
                                    ByteString byteStringL = codedInputStream.l();
                                    if (!(z7 & true)) {
                                        this.f51060g0 = new LazyStringArrayList();
                                        z7 = true;
                                    }
                                    this.f51060g0.f(byteStringL);
                                }
                            }
                            z6 = true;
                        } catch (InvalidProtocolBufferException e7) {
                            throw e7.n(this);
                        }
                    } catch (IOException e8) {
                        throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                    }
                } catch (Throwable th) {
                    if (z7 & true) {
                        this.f51060g0 = this.f51060g0.getUnmodifiableView();
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f51059f0 = outputD.l();
                    }
                    k();
                    throw th;
                }
            }
            if (z7 & true) {
                this.f51060g0 = this.f51060g0.getUnmodifiableView();
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51059f0 = outputD.l();
            }
            k();
        }
    }

    public static final class TypeAlias extends GeneratedMessageLite.ExtendableMessage<TypeAlias> implements TypeAliasOrBuilder {

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        private static final TypeAlias f51113t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public static Parser f51114u0 = new a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f51115g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f51116h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51117i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private int f51118j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private List f51119k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private Type f51120l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private int f51121m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private Type f51122n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private int f51123o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        private List f51124p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        private List f51125q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private byte f51126r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        private int f51127s0;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeAlias, Builder> implements TypeAliasOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51128h0;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private int f51130j0;

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private int f51133m0;

            /* JADX INFO: renamed from: o0, reason: collision with root package name */
            private int f51135o0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private int f51129i0 = 6;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private List f51131k0 = Collections.emptyList();

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private Type f51132l0 = Type.V();

            /* JADX INFO: renamed from: n0, reason: collision with root package name */
            private Type f51134n0 = Type.V();

            /* JADX INFO: renamed from: p0, reason: collision with root package name */
            private List f51136p0 = Collections.emptyList();

            /* JADX INFO: renamed from: q0, reason: collision with root package name */
            private List f51137q0 = Collections.emptyList();

            private Builder() {
                y();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
                if ((this.f51128h0 & 128) != 128) {
                    this.f51136p0 = new ArrayList(this.f51136p0);
                    this.f51128h0 |= 128;
                }
            }

            private void u() {
                if ((this.f51128h0 & 4) != 4) {
                    this.f51131k0 = new ArrayList(this.f51131k0);
                    this.f51128h0 |= 4;
                }
            }

            private void x() {
                if ((this.f51128h0 & 256) != 256) {
                    this.f51137q0 = new ArrayList(this.f51137q0);
                    this.f51128h0 |= 256;
                }
            }

            private void y() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public Builder h(TypeAlias typeAlias) {
                if (typeAlias == TypeAlias.P()) {
                    return this;
                }
                if (typeAlias.d0()) {
                    E(typeAlias.T());
                }
                if (typeAlias.e0()) {
                    F(typeAlias.U());
                }
                if (!typeAlias.f51119k0.isEmpty()) {
                    if (this.f51131k0.isEmpty()) {
                        this.f51131k0 = typeAlias.f51119k0;
                        this.f51128h0 &= -5;
                    } else {
                        u();
                        this.f51131k0.addAll(typeAlias.f51119k0);
                    }
                }
                if (typeAlias.f0()) {
                    C(typeAlias.Y());
                }
                if (typeAlias.g0()) {
                    G(typeAlias.Z());
                }
                if (typeAlias.b0()) {
                    z(typeAlias.R());
                }
                if (typeAlias.c0()) {
                    D(typeAlias.S());
                }
                if (!typeAlias.f51124p0.isEmpty()) {
                    if (this.f51136p0.isEmpty()) {
                        this.f51136p0 = typeAlias.f51124p0;
                        this.f51128h0 &= -129;
                    } else {
                        t();
                        this.f51136p0.addAll(typeAlias.f51124p0);
                    }
                }
                if (!typeAlias.f51125q0.isEmpty()) {
                    if (this.f51137q0.isEmpty()) {
                        this.f51137q0 = typeAlias.f51125q0;
                        this.f51128h0 &= -257;
                    } else {
                        x();
                        this.f51137q0.addAll(typeAlias.f51125q0);
                    }
                }
                n(typeAlias);
                i(g().c(typeAlias.f51115g0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                TypeAlias typeAlias = null;
                try {
                    try {
                        TypeAlias typeAlias2 = (TypeAlias) TypeAlias.f51114u0.d(codedInputStream, extensionRegistryLite);
                        if (typeAlias2 != null) {
                            h(typeAlias2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        TypeAlias typeAlias3 = (TypeAlias) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            typeAlias = typeAlias3;
                            if (typeAlias != null) {
                                h(typeAlias);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (typeAlias != null) {
                        h(typeAlias);
                    }
                    throw th;
                }
            }

            public Builder C(Type type) {
                if ((this.f51128h0 & 8) != 8 || this.f51132l0 == Type.V()) {
                    this.f51132l0 = type;
                } else {
                    this.f51132l0 = Type.w0(this.f51132l0).h(type).q();
                }
                this.f51128h0 |= 8;
                return this;
            }

            public Builder D(int i7) {
                this.f51128h0 |= 64;
                this.f51135o0 = i7;
                return this;
            }

            public Builder E(int i7) {
                this.f51128h0 |= 1;
                this.f51129i0 = i7;
                return this;
            }

            public Builder F(int i7) {
                this.f51128h0 |= 2;
                this.f51130j0 = i7;
                return this;
            }

            public Builder G(int i7) {
                this.f51128h0 |= 16;
                this.f51133m0 = i7;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public TypeAlias build() {
                TypeAlias typeAliasQ = q();
                if (typeAliasQ.isInitialized()) {
                    return typeAliasQ;
                }
                throw AbstractMessageLite.Builder.e(typeAliasQ);
            }

            public TypeAlias q() {
                TypeAlias typeAlias = new TypeAlias(this);
                int i7 = this.f51128h0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                typeAlias.f51117i0 = this.f51129i0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                typeAlias.f51118j0 = this.f51130j0;
                if ((this.f51128h0 & 4) == 4) {
                    this.f51131k0 = Collections.unmodifiableList(this.f51131k0);
                    this.f51128h0 &= -5;
                }
                typeAlias.f51119k0 = this.f51131k0;
                if ((i7 & 8) == 8) {
                    i8 |= 4;
                }
                typeAlias.f51120l0 = this.f51132l0;
                if ((i7 & 16) == 16) {
                    i8 |= 8;
                }
                typeAlias.f51121m0 = this.f51133m0;
                if ((i7 & 32) == 32) {
                    i8 |= 16;
                }
                typeAlias.f51122n0 = this.f51134n0;
                if ((i7 & 64) == 64) {
                    i8 |= 32;
                }
                typeAlias.f51123o0 = this.f51135o0;
                if ((this.f51128h0 & 128) == 128) {
                    this.f51136p0 = Collections.unmodifiableList(this.f51136p0);
                    this.f51128h0 &= -129;
                }
                typeAlias.f51124p0 = this.f51136p0;
                if ((this.f51128h0 & 256) == 256) {
                    this.f51137q0 = Collections.unmodifiableList(this.f51137q0);
                    this.f51128h0 &= -257;
                }
                typeAlias.f51125q0 = this.f51137q0;
                typeAlias.f51116h0 = i8;
                return typeAlias;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }

            public Builder z(Type type) {
                if ((this.f51128h0 & 32) != 32 || this.f51134n0 == Type.V()) {
                    this.f51134n0 = type;
                } else {
                    this.f51134n0 = Type.w0(this.f51134n0).h(type).q();
                }
                this.f51128h0 |= 32;
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeAlias d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TypeAlias(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            TypeAlias typeAlias = new TypeAlias(true);
            f51113t0 = typeAlias;
            typeAlias.h0();
        }

        public static TypeAlias P() {
            return f51113t0;
        }

        private void h0() {
            this.f51117i0 = 6;
            this.f51118j0 = 0;
            this.f51119k0 = Collections.emptyList();
            this.f51120l0 = Type.V();
            this.f51121m0 = 0;
            this.f51122n0 = Type.V();
            this.f51123o0 = 0;
            this.f51124p0 = Collections.emptyList();
            this.f51125q0 = Collections.emptyList();
        }

        public static Builder i0() {
            return Builder.s();
        }

        public static Builder j0(TypeAlias typeAlias) {
            return i0().h(typeAlias);
        }

        public static TypeAlias l0(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (TypeAlias) f51114u0.a(inputStream, extensionRegistryLite);
        }

        public Annotation M(int i7) {
            return (Annotation) this.f51124p0.get(i7);
        }

        public int N() {
            return this.f51124p0.size();
        }

        public List O() {
            return this.f51124p0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public TypeAlias getDefaultInstanceForType() {
            return f51113t0;
        }

        public Type R() {
            return this.f51122n0;
        }

        public int S() {
            return this.f51123o0;
        }

        public int T() {
            return this.f51117i0;
        }

        public int U() {
            return this.f51118j0;
        }

        public TypeParameter V(int i7) {
            return (TypeParameter) this.f51119k0.get(i7);
        }

        public int W() {
            return this.f51119k0.size();
        }

        public List X() {
            return this.f51119k0;
        }

        public Type Y() {
            return this.f51120l0;
        }

        public int Z() {
            return this.f51121m0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            if ((this.f51116h0 & 1) == 1) {
                codedOutputStream.a0(1, this.f51117i0);
            }
            if ((this.f51116h0 & 2) == 2) {
                codedOutputStream.a0(2, this.f51118j0);
            }
            for (int i7 = 0; i7 < this.f51119k0.size(); i7++) {
                codedOutputStream.d0(3, (MessageLite) this.f51119k0.get(i7));
            }
            if ((this.f51116h0 & 4) == 4) {
                codedOutputStream.d0(4, this.f51120l0);
            }
            if ((this.f51116h0 & 8) == 8) {
                codedOutputStream.a0(5, this.f51121m0);
            }
            if ((this.f51116h0 & 16) == 16) {
                codedOutputStream.d0(6, this.f51122n0);
            }
            if ((this.f51116h0 & 32) == 32) {
                codedOutputStream.a0(7, this.f51123o0);
            }
            for (int i8 = 0; i8 < this.f51124p0.size(); i8++) {
                codedOutputStream.d0(8, (MessageLite) this.f51124p0.get(i8));
            }
            for (int i9 = 0; i9 < this.f51125q0.size(); i9++) {
                codedOutputStream.a0(31, ((Integer) this.f51125q0.get(i9)).intValue());
            }
            extensionWriterW.a(200, codedOutputStream);
            codedOutputStream.i0(this.f51115g0);
        }

        public List a0() {
            return this.f51125q0;
        }

        public boolean b0() {
            return (this.f51116h0 & 16) == 16;
        }

        public boolean c0() {
            return (this.f51116h0 & 32) == 32;
        }

        public boolean d0() {
            return (this.f51116h0 & 1) == 1;
        }

        public boolean e0() {
            return (this.f51116h0 & 2) == 2;
        }

        public boolean f0() {
            return (this.f51116h0 & 4) == 4;
        }

        public boolean g0() {
            return (this.f51116h0 & 8) == 8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51114u0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51127s0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f51116h0 & 1) == 1 ? CodedOutputStream.o(1, this.f51117i0) : 0;
            if ((this.f51116h0 & 2) == 2) {
                iO += CodedOutputStream.o(2, this.f51118j0);
            }
            for (int i8 = 0; i8 < this.f51119k0.size(); i8++) {
                iO += CodedOutputStream.s(3, (MessageLite) this.f51119k0.get(i8));
            }
            if ((this.f51116h0 & 4) == 4) {
                iO += CodedOutputStream.s(4, this.f51120l0);
            }
            if ((this.f51116h0 & 8) == 8) {
                iO += CodedOutputStream.o(5, this.f51121m0);
            }
            if ((this.f51116h0 & 16) == 16) {
                iO += CodedOutputStream.s(6, this.f51122n0);
            }
            if ((this.f51116h0 & 32) == 32) {
                iO += CodedOutputStream.o(7, this.f51123o0);
            }
            for (int i9 = 0; i9 < this.f51124p0.size(); i9++) {
                iO += CodedOutputStream.s(8, (MessageLite) this.f51124p0.get(i9));
            }
            int iP = 0;
            for (int i10 = 0; i10 < this.f51125q0.size(); i10++) {
                iP += CodedOutputStream.p(((Integer) this.f51125q0.get(i10)).intValue());
            }
            int size = iO + iP + (a0().size() * 2) + r() + this.f51115g0.size();
            this.f51127s0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51126r0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            if (!e0()) {
                this.f51126r0 = (byte) 0;
                return false;
            }
            for (int i7 = 0; i7 < W(); i7++) {
                if (!V(i7).isInitialized()) {
                    this.f51126r0 = (byte) 0;
                    return false;
                }
            }
            if (f0() && !Y().isInitialized()) {
                this.f51126r0 = (byte) 0;
                return false;
            }
            if (b0() && !R().isInitialized()) {
                this.f51126r0 = (byte) 0;
                return false;
            }
            for (int i8 = 0; i8 < N(); i8++) {
                if (!M(i8).isInitialized()) {
                    this.f51126r0 = (byte) 0;
                    return false;
                }
            }
            if (q()) {
                this.f51126r0 = (byte) 1;
                return true;
            }
            this.f51126r0 = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return i0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return j0(this);
        }

        private TypeAlias(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f51126r0 = (byte) -1;
            this.f51127s0 = -1;
            this.f51115g0 = extendableBuilder.g();
        }

        private TypeAlias(boolean z6) {
            this.f51126r0 = (byte) -1;
            this.f51127s0 = -1;
            this.f51115g0 = ByteString.f51489b;
        }

        private TypeAlias(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Type.Builder builder;
            this.f51126r0 = (byte) -1;
            this.f51127s0 = -1;
            h0();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            int i7 = 0;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        switch (iK) {
                            case 0:
                                break;
                            case 8:
                                this.f51116h0 |= 1;
                                this.f51117i0 = codedInputStream.s();
                                continue;
                            case 16:
                                this.f51116h0 |= 2;
                                this.f51118j0 = codedInputStream.s();
                                continue;
                            case 26:
                                if ((i7 & 4) != 4) {
                                    this.f51119k0 = new ArrayList();
                                    i7 |= 4;
                                }
                                this.f51119k0.add(codedInputStream.u(TypeParameter.f51139s0, extensionRegistryLite));
                                continue;
                            case 34:
                                builder = (this.f51116h0 & 4) == 4 ? this.f51120l0.toBuilder() : null;
                                Type type = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                this.f51120l0 = type;
                                if (builder != null) {
                                    builder.h(type);
                                    this.f51120l0 = builder.q();
                                }
                                this.f51116h0 |= 4;
                                continue;
                            case 40:
                                this.f51116h0 |= 8;
                                this.f51121m0 = codedInputStream.s();
                                continue;
                            case 50:
                                builder = (this.f51116h0 & 16) == 16 ? this.f51122n0.toBuilder() : null;
                                Type type2 = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                this.f51122n0 = type2;
                                if (builder != null) {
                                    builder.h(type2);
                                    this.f51122n0 = builder.q();
                                }
                                this.f51116h0 |= 16;
                                continue;
                            case 56:
                                this.f51116h0 |= 32;
                                this.f51123o0 = codedInputStream.s();
                                continue;
                            case 66:
                                if ((i7 & 128) != 128) {
                                    this.f51124p0 = new ArrayList();
                                    i7 |= 128;
                                }
                                this.f51124p0.add(codedInputStream.u(Annotation.f50779m0, extensionRegistryLite));
                                continue;
                            case 248:
                                if ((i7 & 256) != 256) {
                                    this.f51125q0 = new ArrayList();
                                    i7 |= 256;
                                }
                                this.f51125q0.add(Integer.valueOf(codedInputStream.s()));
                                continue;
                            case 250:
                                int iJ = codedInputStream.j(codedInputStream.A());
                                if ((i7 & 256) != 256 && codedInputStream.e() > 0) {
                                    this.f51125q0 = new ArrayList();
                                    i7 |= 256;
                                }
                                while (codedInputStream.e() > 0) {
                                    this.f51125q0.add(Integer.valueOf(codedInputStream.s()));
                                }
                                codedInputStream.i(iJ);
                                continue;
                            default:
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    break;
                                }
                                break;
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        if ((i7 & 4) == 4) {
                            this.f51119k0 = Collections.unmodifiableList(this.f51119k0);
                        }
                        if ((i7 & 128) == 128) {
                            this.f51124p0 = Collections.unmodifiableList(this.f51124p0);
                        }
                        if ((i7 & 256) == 256) {
                            this.f51125q0 = Collections.unmodifiableList(this.f51125q0);
                        }
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f51115g0 = outputD.l();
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
            if ((i7 & 4) == 4) {
                this.f51119k0 = Collections.unmodifiableList(this.f51119k0);
            }
            if ((i7 & 128) == 128) {
                this.f51124p0 = Collections.unmodifiableList(this.f51124p0);
            }
            if ((i7 & 256) == 256) {
                this.f51125q0 = Collections.unmodifiableList(this.f51125q0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51115g0 = outputD.l();
            }
            k();
        }
    }

    public static final class TypeParameter extends GeneratedMessageLite.ExtendableMessage<TypeParameter> implements TypeParameterOrBuilder {

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private static final TypeParameter f51138r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public static Parser f51139s0 = new a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f51140g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f51141h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51142i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private int f51143j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private boolean f51144k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private Variance f51145l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private List f51146m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private List f51147n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private int f51148o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        private byte f51149p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        private int f51150q0;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeParameter, Builder> implements TypeParameterOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51151h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private int f51152i0;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private int f51153j0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private boolean f51154k0;

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private Variance f51155l0 = Variance.INV;

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private List f51156m0 = Collections.emptyList();

            /* JADX INFO: renamed from: n0, reason: collision with root package name */
            private List f51157n0 = Collections.emptyList();

            private Builder() {
                x();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
                if ((this.f51151h0 & 32) != 32) {
                    this.f51157n0 = new ArrayList(this.f51157n0);
                    this.f51151h0 |= 32;
                }
            }

            private void u() {
                if ((this.f51151h0 & 16) != 16) {
                    this.f51156m0 = new ArrayList(this.f51156m0);
                    this.f51151h0 |= 16;
                }
            }

            private void x() {
            }

            public Builder A(int i7) {
                this.f51151h0 |= 1;
                this.f51152i0 = i7;
                return this;
            }

            public Builder B(int i7) {
                this.f51151h0 |= 2;
                this.f51153j0 = i7;
                return this;
            }

            public Builder C(boolean z6) {
                this.f51151h0 |= 4;
                this.f51154k0 = z6;
                return this;
            }

            public Builder D(Variance variance) {
                variance.getClass();
                this.f51151h0 |= 8;
                this.f51155l0 = variance;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public TypeParameter build() {
                TypeParameter typeParameterQ = q();
                if (typeParameterQ.isInitialized()) {
                    return typeParameterQ;
                }
                throw AbstractMessageLite.Builder.e(typeParameterQ);
            }

            public TypeParameter q() {
                TypeParameter typeParameter = new TypeParameter(this);
                int i7 = this.f51151h0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                typeParameter.f51142i0 = this.f51152i0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                typeParameter.f51143j0 = this.f51153j0;
                if ((i7 & 4) == 4) {
                    i8 |= 4;
                }
                typeParameter.f51144k0 = this.f51154k0;
                if ((i7 & 8) == 8) {
                    i8 |= 8;
                }
                typeParameter.f51145l0 = this.f51155l0;
                if ((this.f51151h0 & 16) == 16) {
                    this.f51156m0 = Collections.unmodifiableList(this.f51156m0);
                    this.f51151h0 &= -17;
                }
                typeParameter.f51146m0 = this.f51156m0;
                if ((this.f51151h0 & 32) == 32) {
                    this.f51157n0 = Collections.unmodifiableList(this.f51157n0);
                    this.f51151h0 &= -33;
                }
                typeParameter.f51147n0 = this.f51157n0;
                typeParameter.f51141h0 = i8;
                return typeParameter;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public Builder h(TypeParameter typeParameter) {
                if (typeParameter == TypeParameter.I()) {
                    return this;
                }
                if (typeParameter.S()) {
                    A(typeParameter.K());
                }
                if (typeParameter.T()) {
                    B(typeParameter.L());
                }
                if (typeParameter.U()) {
                    C(typeParameter.M());
                }
                if (typeParameter.V()) {
                    D(typeParameter.R());
                }
                if (!typeParameter.f51146m0.isEmpty()) {
                    if (this.f51156m0.isEmpty()) {
                        this.f51156m0 = typeParameter.f51146m0;
                        this.f51151h0 &= -17;
                    } else {
                        u();
                        this.f51156m0.addAll(typeParameter.f51146m0);
                    }
                }
                if (!typeParameter.f51147n0.isEmpty()) {
                    if (this.f51157n0.isEmpty()) {
                        this.f51157n0 = typeParameter.f51147n0;
                        this.f51151h0 &= -33;
                    } else {
                        t();
                        this.f51157n0.addAll(typeParameter.f51147n0);
                    }
                }
                n(typeParameter);
                i(g().c(typeParameter.f51140g0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                TypeParameter typeParameter = null;
                try {
                    try {
                        TypeParameter typeParameter2 = (TypeParameter) TypeParameter.f51139s0.d(codedInputStream, extensionRegistryLite);
                        if (typeParameter2 != null) {
                            h(typeParameter2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        TypeParameter typeParameter3 = (TypeParameter) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            typeParameter = typeParameter3;
                            if (typeParameter != null) {
                                h(typeParameter);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (typeParameter != null) {
                        h(typeParameter);
                    }
                    throw th;
                }
            }
        }

        public enum Variance implements Internal.EnumLite {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2);

            private static Internal.EnumLiteMap<Variance> internalValueMap = new a();
            private final int value;

            static class a implements Internal.EnumLiteMap {
                a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Variance findValueByNumber(int i7) {
                    return Variance.a(i7);
                }
            }

            Variance(int i7, int i8) {
                this.value = i8;
            }

            public static Variance a(int i7) {
                if (i7 == 0) {
                    return IN;
                }
                if (i7 == 1) {
                    return OUT;
                }
                if (i7 != 2) {
                    return null;
                }
                return INV;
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
            public TypeParameter d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TypeParameter(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            TypeParameter typeParameter = new TypeParameter(true);
            f51138r0 = typeParameter;
            typeParameter.W();
        }

        public static TypeParameter I() {
            return f51138r0;
        }

        private void W() {
            this.f51142i0 = 0;
            this.f51143j0 = 0;
            this.f51144k0 = false;
            this.f51145l0 = Variance.INV;
            this.f51146m0 = Collections.emptyList();
            this.f51147n0 = Collections.emptyList();
        }

        public static Builder X() {
            return Builder.s();
        }

        public static Builder Y(TypeParameter typeParameter) {
            return X().h(typeParameter);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public TypeParameter getDefaultInstanceForType() {
            return f51138r0;
        }

        public int K() {
            return this.f51142i0;
        }

        public int L() {
            return this.f51143j0;
        }

        public boolean M() {
            return this.f51144k0;
        }

        public Type N(int i7) {
            return (Type) this.f51146m0.get(i7);
        }

        public int O() {
            return this.f51146m0.size();
        }

        public List P() {
            return this.f51147n0;
        }

        public List Q() {
            return this.f51146m0;
        }

        public Variance R() {
            return this.f51145l0;
        }

        public boolean S() {
            return (this.f51141h0 & 1) == 1;
        }

        public boolean T() {
            return (this.f51141h0 & 2) == 2;
        }

        public boolean U() {
            return (this.f51141h0 & 4) == 4;
        }

        public boolean V() {
            return (this.f51141h0 & 8) == 8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return X();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            if ((this.f51141h0 & 1) == 1) {
                codedOutputStream.a0(1, this.f51142i0);
            }
            if ((this.f51141h0 & 2) == 2) {
                codedOutputStream.a0(2, this.f51143j0);
            }
            if ((this.f51141h0 & 4) == 4) {
                codedOutputStream.L(3, this.f51144k0);
            }
            if ((this.f51141h0 & 8) == 8) {
                codedOutputStream.S(4, this.f51145l0.getNumber());
            }
            for (int i7 = 0; i7 < this.f51146m0.size(); i7++) {
                codedOutputStream.d0(5, (MessageLite) this.f51146m0.get(i7));
            }
            if (P().size() > 0) {
                codedOutputStream.o0(50);
                codedOutputStream.o0(this.f51148o0);
            }
            for (int i8 = 0; i8 < this.f51147n0.size(); i8++) {
                codedOutputStream.b0(((Integer) this.f51147n0.get(i8)).intValue());
            }
            extensionWriterW.a(1000, codedOutputStream);
            codedOutputStream.i0(this.f51140g0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return Y(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51139s0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51150q0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f51141h0 & 1) == 1 ? CodedOutputStream.o(1, this.f51142i0) : 0;
            if ((this.f51141h0 & 2) == 2) {
                iO += CodedOutputStream.o(2, this.f51143j0);
            }
            if ((this.f51141h0 & 4) == 4) {
                iO += CodedOutputStream.a(3, this.f51144k0);
            }
            if ((this.f51141h0 & 8) == 8) {
                iO += CodedOutputStream.h(4, this.f51145l0.getNumber());
            }
            for (int i8 = 0; i8 < this.f51146m0.size(); i8++) {
                iO += CodedOutputStream.s(5, (MessageLite) this.f51146m0.get(i8));
            }
            int iP = 0;
            for (int i9 = 0; i9 < this.f51147n0.size(); i9++) {
                iP += CodedOutputStream.p(((Integer) this.f51147n0.get(i9)).intValue());
            }
            int iP2 = iO + iP;
            if (!P().isEmpty()) {
                iP2 = iP2 + 1 + CodedOutputStream.p(iP);
            }
            this.f51148o0 = iP;
            int iR = iP2 + r() + this.f51140g0.size();
            this.f51150q0 = iR;
            return iR;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51149p0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            if (!S()) {
                this.f51149p0 = (byte) 0;
                return false;
            }
            if (!T()) {
                this.f51149p0 = (byte) 0;
                return false;
            }
            for (int i7 = 0; i7 < O(); i7++) {
                if (!N(i7).isInitialized()) {
                    this.f51149p0 = (byte) 0;
                    return false;
                }
            }
            if (q()) {
                this.f51149p0 = (byte) 1;
                return true;
            }
            this.f51149p0 = (byte) 0;
            return false;
        }

        private TypeParameter(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f51148o0 = -1;
            this.f51149p0 = (byte) -1;
            this.f51150q0 = -1;
            this.f51140g0 = extendableBuilder.g();
        }

        private TypeParameter(boolean z6) {
            this.f51148o0 = -1;
            this.f51149p0 = (byte) -1;
            this.f51150q0 = -1;
            this.f51140g0 = ByteString.f51489b;
        }

        private TypeParameter(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51148o0 = -1;
            this.f51149p0 = (byte) -1;
            this.f51150q0 = -1;
            W();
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
                                this.f51141h0 |= 1;
                                this.f51142i0 = codedInputStream.s();
                            } else if (iK == 16) {
                                this.f51141h0 |= 2;
                                this.f51143j0 = codedInputStream.s();
                            } else if (iK == 24) {
                                this.f51141h0 |= 4;
                                this.f51144k0 = codedInputStream.k();
                            } else if (iK == 32) {
                                int iN = codedInputStream.n();
                                Variance varianceA = Variance.a(iN);
                                if (varianceA == null) {
                                    codedOutputStreamJ.o0(iK);
                                    codedOutputStreamJ.o0(iN);
                                } else {
                                    this.f51141h0 |= 8;
                                    this.f51145l0 = varianceA;
                                }
                            } else if (iK == 42) {
                                if ((i7 & 16) != 16) {
                                    this.f51146m0 = new ArrayList();
                                    i7 |= 16;
                                }
                                this.f51146m0.add(codedInputStream.u(Type.f51066z0, extensionRegistryLite));
                            } else if (iK == 48) {
                                if ((i7 & 32) != 32) {
                                    this.f51147n0 = new ArrayList();
                                    i7 |= 32;
                                }
                                this.f51147n0.add(Integer.valueOf(codedInputStream.s()));
                            } else if (iK != 50) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                int iJ = codedInputStream.j(codedInputStream.A());
                                if ((i7 & 32) != 32 && codedInputStream.e() > 0) {
                                    this.f51147n0 = new ArrayList();
                                    i7 |= 32;
                                }
                                while (codedInputStream.e() > 0) {
                                    this.f51147n0.add(Integer.valueOf(codedInputStream.s()));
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
                    if ((i7 & 16) == 16) {
                        this.f51146m0 = Collections.unmodifiableList(this.f51146m0);
                    }
                    if ((i7 & 32) == 32) {
                        this.f51147n0 = Collections.unmodifiableList(this.f51147n0);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f51140g0 = outputD.l();
                    }
                    k();
                    throw th;
                }
            }
            if ((i7 & 16) == 16) {
                this.f51146m0 = Collections.unmodifiableList(this.f51146m0);
            }
            if ((i7 & 32) == 32) {
                this.f51147n0 = Collections.unmodifiableList(this.f51147n0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51140g0 = outputD.l();
            }
            k();
        }
    }

    public static final class TypeTable extends GeneratedMessageLite implements TypeTableOrBuilder {

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private static final TypeTable f51158l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public static Parser f51159m0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f51160f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f51161g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private List f51162h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51163i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private byte f51164j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f51165k0;

        public static final class Builder extends GeneratedMessageLite.Builder<TypeTable, Builder> implements TypeTableOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f51166f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private List f51167g0 = Collections.emptyList();

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51168h0 = -1;

            private Builder() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
                if ((this.f51166f0 & 1) != 1) {
                    this.f51167g0 = new ArrayList(this.f51167g0);
                    this.f51166f0 |= 1;
                }
            }

            private void p() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public TypeTable build() {
                TypeTable typeTableL = l();
                if (typeTableL.isInitialized()) {
                    return typeTableL;
                }
                throw AbstractMessageLite.Builder.e(typeTableL);
            }

            public TypeTable l() {
                TypeTable typeTable = new TypeTable(this);
                int i7 = this.f51166f0;
                if ((i7 & 1) == 1) {
                    this.f51167g0 = Collections.unmodifiableList(this.f51167g0);
                    this.f51166f0 &= -2;
                }
                typeTable.f51162h0 = this.f51167g0;
                int i8 = (i7 & 2) != 2 ? 0 : 1;
                typeTable.f51163i0 = this.f51168h0;
                typeTable.f51161g0 = i8;
                return typeTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder h(TypeTable typeTable) {
                if (typeTable == TypeTable.u()) {
                    return this;
                }
                if (!typeTable.f51162h0.isEmpty()) {
                    if (this.f51167g0.isEmpty()) {
                        this.f51167g0 = typeTable.f51162h0;
                        this.f51166f0 &= -2;
                    } else {
                        o();
                        this.f51167g0.addAll(typeTable.f51162h0);
                    }
                }
                if (typeTable.z()) {
                    s(typeTable.v());
                }
                i(g().c(typeTable.f51160f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                TypeTable typeTable = null;
                try {
                    try {
                        TypeTable typeTable2 = (TypeTable) TypeTable.f51159m0.d(codedInputStream, extensionRegistryLite);
                        if (typeTable2 != null) {
                            h(typeTable2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        TypeTable typeTable3 = (TypeTable) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            typeTable = typeTable3;
                            if (typeTable != null) {
                                h(typeTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (typeTable != null) {
                        h(typeTable);
                    }
                    throw th;
                }
            }

            public Builder s(int i7) {
                this.f51166f0 |= 2;
                this.f51168h0 = i7;
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeTable d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TypeTable(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            TypeTable typeTable = new TypeTable(true);
            f51158l0 = typeTable;
            typeTable.A();
        }

        private void A() {
            this.f51162h0 = Collections.emptyList();
            this.f51163i0 = -1;
        }

        public static Builder B() {
            return Builder.n();
        }

        public static Builder C(TypeTable typeTable) {
            return B().h(typeTable);
        }

        public static TypeTable u() {
            return f51158l0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return B();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return C(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i7 = 0; i7 < this.f51162h0.size(); i7++) {
                codedOutputStream.d0(1, (MessageLite) this.f51162h0.get(i7));
            }
            if ((this.f51161g0 & 1) == 1) {
                codedOutputStream.a0(2, this.f51163i0);
            }
            codedOutputStream.i0(this.f51160f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51159m0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51165k0;
            if (i7 != -1) {
                return i7;
            }
            int iO = 0;
            for (int i8 = 0; i8 < this.f51162h0.size(); i8++) {
                iO += CodedOutputStream.s(1, (MessageLite) this.f51162h0.get(i8));
            }
            if ((this.f51161g0 & 1) == 1) {
                iO += CodedOutputStream.o(2, this.f51163i0);
            }
            int size = iO + this.f51160f0.size();
            this.f51165k0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51164j0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            for (int i7 = 0; i7 < x(); i7++) {
                if (!w(i7).isInitialized()) {
                    this.f51164j0 = (byte) 0;
                    return false;
                }
            }
            this.f51164j0 = (byte) 1;
            return true;
        }

        public int v() {
            return this.f51163i0;
        }

        public Type w(int i7) {
            return (Type) this.f51162h0.get(i7);
        }

        public int x() {
            return this.f51162h0.size();
        }

        public List y() {
            return this.f51162h0;
        }

        public boolean z() {
            return (this.f51161g0 & 1) == 1;
        }

        private TypeTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f51164j0 = (byte) -1;
            this.f51165k0 = -1;
            this.f51160f0 = builder.g();
        }

        private TypeTable(boolean z6) {
            this.f51164j0 = (byte) -1;
            this.f51165k0 = -1;
            this.f51160f0 = ByteString.f51489b;
        }

        private TypeTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51164j0 = (byte) -1;
            this.f51165k0 = -1;
            A();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            boolean z7 = false;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 10) {
                                if (!(z7 & true)) {
                                    this.f51162h0 = new ArrayList();
                                    z7 = true;
                                }
                                this.f51162h0.add(codedInputStream.u(Type.f51066z0, extensionRegistryLite));
                            } else if (iK != 16) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                this.f51161g0 |= 1;
                                this.f51163i0 = codedInputStream.s();
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        if (z7 & true) {
                            this.f51162h0 = Collections.unmodifiableList(this.f51162h0);
                        }
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f51160f0 = outputD.l();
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
            if (z7 & true) {
                this.f51162h0 = Collections.unmodifiableList(this.f51162h0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51160f0 = outputD.l();
            }
            k();
        }
    }

    public static final class ValueParameter extends GeneratedMessageLite.ExtendableMessage<ValueParameter> implements ValueParameterOrBuilder {

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        private static final ValueParameter f51169q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public static Parser f51170r0 = new a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ByteString f51171g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f51172h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51173i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private int f51174j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private Type f51175k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private int f51176l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private Type f51177m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private int f51178n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private byte f51179o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        private int f51180p0;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<ValueParameter, Builder> implements ValueParameterOrBuilder {

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51181h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private int f51182i0;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private int f51183j0;

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private int f51185l0;

            /* JADX INFO: renamed from: n0, reason: collision with root package name */
            private int f51187n0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private Type f51184k0 = Type.V();

            /* JADX INFO: renamed from: m0, reason: collision with root package name */
            private Type f51186m0 = Type.V();

            private Builder() {
                t();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder s() {
                return new Builder();
            }

            private void t() {
            }

            public Builder A(int i7) {
                this.f51181h0 |= 8;
                this.f51185l0 = i7;
                return this;
            }

            public Builder B(int i7) {
                this.f51181h0 |= 32;
                this.f51187n0 = i7;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public ValueParameter build() {
                ValueParameter valueParameterQ = q();
                if (valueParameterQ.isInitialized()) {
                    return valueParameterQ;
                }
                throw AbstractMessageLite.Builder.e(valueParameterQ);
            }

            public ValueParameter q() {
                ValueParameter valueParameter = new ValueParameter(this);
                int i7 = this.f51181h0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                valueParameter.f51173i0 = this.f51182i0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                valueParameter.f51174j0 = this.f51183j0;
                if ((i7 & 4) == 4) {
                    i8 |= 4;
                }
                valueParameter.f51175k0 = this.f51184k0;
                if ((i7 & 8) == 8) {
                    i8 |= 8;
                }
                valueParameter.f51176l0 = this.f51185l0;
                if ((i7 & 16) == 16) {
                    i8 |= 16;
                }
                valueParameter.f51177m0 = this.f51186m0;
                if ((i7 & 32) == 32) {
                    i8 |= 32;
                }
                valueParameter.f51178n0 = this.f51187n0;
                valueParameter.f51172h0 = i8;
                return valueParameter;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return s().h(q());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public Builder h(ValueParameter valueParameter) {
                if (valueParameter == ValueParameter.G()) {
                    return this;
                }
                if (valueParameter.O()) {
                    y(valueParameter.I());
                }
                if (valueParameter.P()) {
                    z(valueParameter.J());
                }
                if (valueParameter.Q()) {
                    w(valueParameter.K());
                }
                if (valueParameter.R()) {
                    A(valueParameter.L());
                }
                if (valueParameter.S()) {
                    x(valueParameter.M());
                }
                if (valueParameter.T()) {
                    B(valueParameter.N());
                }
                n(valueParameter);
                i(g().c(valueParameter.f51171g0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                ValueParameter valueParameter = null;
                try {
                    try {
                        ValueParameter valueParameter2 = (ValueParameter) ValueParameter.f51170r0.d(codedInputStream, extensionRegistryLite);
                        if (valueParameter2 != null) {
                            h(valueParameter2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        ValueParameter valueParameter3 = (ValueParameter) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            valueParameter = valueParameter3;
                            if (valueParameter != null) {
                                h(valueParameter);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (valueParameter != null) {
                        h(valueParameter);
                    }
                    throw th;
                }
            }

            public Builder w(Type type) {
                if ((this.f51181h0 & 4) != 4 || this.f51184k0 == Type.V()) {
                    this.f51184k0 = type;
                } else {
                    this.f51184k0 = Type.w0(this.f51184k0).h(type).q();
                }
                this.f51181h0 |= 4;
                return this;
            }

            public Builder x(Type type) {
                if ((this.f51181h0 & 16) != 16 || this.f51186m0 == Type.V()) {
                    this.f51186m0 = type;
                } else {
                    this.f51186m0 = Type.w0(this.f51186m0).h(type).q();
                }
                this.f51181h0 |= 16;
                return this;
            }

            public Builder y(int i7) {
                this.f51181h0 |= 1;
                this.f51182i0 = i7;
                return this;
            }

            public Builder z(int i7) {
                this.f51181h0 |= 2;
                this.f51183j0 = i7;
                return this;
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public ValueParameter d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new ValueParameter(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            ValueParameter valueParameter = new ValueParameter(true);
            f51169q0 = valueParameter;
            valueParameter.U();
        }

        public static ValueParameter G() {
            return f51169q0;
        }

        private void U() {
            this.f51173i0 = 0;
            this.f51174j0 = 0;
            this.f51175k0 = Type.V();
            this.f51176l0 = 0;
            this.f51177m0 = Type.V();
            this.f51178n0 = 0;
        }

        public static Builder V() {
            return Builder.s();
        }

        public static Builder W(ValueParameter valueParameter) {
            return V().h(valueParameter);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public ValueParameter getDefaultInstanceForType() {
            return f51169q0;
        }

        public int I() {
            return this.f51173i0;
        }

        public int J() {
            return this.f51174j0;
        }

        public Type K() {
            return this.f51175k0;
        }

        public int L() {
            return this.f51176l0;
        }

        public Type M() {
            return this.f51177m0;
        }

        public int N() {
            return this.f51178n0;
        }

        public boolean O() {
            return (this.f51172h0 & 1) == 1;
        }

        public boolean P() {
            return (this.f51172h0 & 2) == 2;
        }

        public boolean Q() {
            return (this.f51172h0 & 4) == 4;
        }

        public boolean R() {
            return (this.f51172h0 & 8) == 8;
        }

        public boolean S() {
            return (this.f51172h0 & 16) == 16;
        }

        public boolean T() {
            return (this.f51172h0 & 32) == 32;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return V();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return W(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterW = w();
            if ((this.f51172h0 & 1) == 1) {
                codedOutputStream.a0(1, this.f51173i0);
            }
            if ((this.f51172h0 & 2) == 2) {
                codedOutputStream.a0(2, this.f51174j0);
            }
            if ((this.f51172h0 & 4) == 4) {
                codedOutputStream.d0(3, this.f51175k0);
            }
            if ((this.f51172h0 & 16) == 16) {
                codedOutputStream.d0(4, this.f51177m0);
            }
            if ((this.f51172h0 & 8) == 8) {
                codedOutputStream.a0(5, this.f51176l0);
            }
            if ((this.f51172h0 & 32) == 32) {
                codedOutputStream.a0(6, this.f51178n0);
            }
            extensionWriterW.a(200, codedOutputStream);
            codedOutputStream.i0(this.f51171g0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51170r0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51180p0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f51172h0 & 1) == 1 ? CodedOutputStream.o(1, this.f51173i0) : 0;
            if ((this.f51172h0 & 2) == 2) {
                iO += CodedOutputStream.o(2, this.f51174j0);
            }
            if ((this.f51172h0 & 4) == 4) {
                iO += CodedOutputStream.s(3, this.f51175k0);
            }
            if ((this.f51172h0 & 16) == 16) {
                iO += CodedOutputStream.s(4, this.f51177m0);
            }
            if ((this.f51172h0 & 8) == 8) {
                iO += CodedOutputStream.o(5, this.f51176l0);
            }
            if ((this.f51172h0 & 32) == 32) {
                iO += CodedOutputStream.o(6, this.f51178n0);
            }
            int iR = iO + r() + this.f51171g0.size();
            this.f51180p0 = iR;
            return iR;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51179o0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            if (!P()) {
                this.f51179o0 = (byte) 0;
                return false;
            }
            if (Q() && !K().isInitialized()) {
                this.f51179o0 = (byte) 0;
                return false;
            }
            if (S() && !M().isInitialized()) {
                this.f51179o0 = (byte) 0;
                return false;
            }
            if (q()) {
                this.f51179o0 = (byte) 1;
                return true;
            }
            this.f51179o0 = (byte) 0;
            return false;
        }

        private ValueParameter(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f51179o0 = (byte) -1;
            this.f51180p0 = -1;
            this.f51171g0 = extendableBuilder.g();
        }

        private ValueParameter(boolean z6) {
            this.f51179o0 = (byte) -1;
            this.f51180p0 = -1;
            this.f51171g0 = ByteString.f51489b;
        }

        private ValueParameter(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Type.Builder builder;
            this.f51179o0 = (byte) -1;
            this.f51180p0 = -1;
            U();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f51172h0 |= 1;
                                this.f51173i0 = codedInputStream.s();
                            } else if (iK != 16) {
                                if (iK == 26) {
                                    builder = (this.f51172h0 & 4) == 4 ? this.f51175k0.toBuilder() : null;
                                    Type type = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                    this.f51175k0 = type;
                                    if (builder != null) {
                                        builder.h(type);
                                        this.f51175k0 = builder.q();
                                    }
                                    this.f51172h0 |= 4;
                                } else if (iK == 34) {
                                    builder = (this.f51172h0 & 16) == 16 ? this.f51177m0.toBuilder() : null;
                                    Type type2 = (Type) codedInputStream.u(Type.f51066z0, extensionRegistryLite);
                                    this.f51177m0 = type2;
                                    if (builder != null) {
                                        builder.h(type2);
                                        this.f51177m0 = builder.q();
                                    }
                                    this.f51172h0 |= 16;
                                } else if (iK == 40) {
                                    this.f51172h0 |= 8;
                                    this.f51176l0 = codedInputStream.s();
                                } else if (iK != 48) {
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    }
                                } else {
                                    this.f51172h0 |= 32;
                                    this.f51178n0 = codedInputStream.s();
                                }
                            } else {
                                this.f51172h0 |= 2;
                                this.f51174j0 = codedInputStream.s();
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f51171g0 = outputD.l();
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
                this.f51171g0 = outputD.l();
            }
            k();
        }
    }

    public static final class VersionRequirement extends GeneratedMessageLite implements VersionRequirementOrBuilder {

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        private static final VersionRequirement f51188p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public static Parser f51189q0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f51190f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f51191g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f51192h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51193i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private Level f51194j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f51195k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private int f51196l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private VersionKind f51197m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private byte f51198n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private int f51199o0;

        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirement, Builder> implements VersionRequirementOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f51200f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f51201g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            private int f51202h0;

            /* JADX INFO: renamed from: j0, reason: collision with root package name */
            private int f51204j0;

            /* JADX INFO: renamed from: k0, reason: collision with root package name */
            private int f51205k0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            private Level f51203i0 = Level.ERROR;

            /* JADX INFO: renamed from: l0, reason: collision with root package name */
            private VersionKind f51206l0 = VersionKind.LANGUAGE_VERSION;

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
            public VersionRequirement build() {
                VersionRequirement versionRequirementL = l();
                if (versionRequirementL.isInitialized()) {
                    return versionRequirementL;
                }
                throw AbstractMessageLite.Builder.e(versionRequirementL);
            }

            public VersionRequirement l() {
                VersionRequirement versionRequirement = new VersionRequirement(this);
                int i7 = this.f51200f0;
                int i8 = (i7 & 1) != 1 ? 0 : 1;
                versionRequirement.f51192h0 = this.f51201g0;
                if ((i7 & 2) == 2) {
                    i8 |= 2;
                }
                versionRequirement.f51193i0 = this.f51202h0;
                if ((i7 & 4) == 4) {
                    i8 |= 4;
                }
                versionRequirement.f51194j0 = this.f51203i0;
                if ((i7 & 8) == 8) {
                    i8 |= 8;
                }
                versionRequirement.f51195k0 = this.f51204j0;
                if ((i7 & 16) == 16) {
                    i8 |= 16;
                }
                versionRequirement.f51196l0 = this.f51205k0;
                if ((i7 & 32) == 32) {
                    i8 |= 32;
                }
                versionRequirement.f51197m0 = this.f51206l0;
                versionRequirement.f51191g0 = i8;
                return versionRequirement;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public Builder h(VersionRequirement versionRequirement) {
                if (versionRequirement == VersionRequirement.x()) {
                    return this;
                }
                if (versionRequirement.H()) {
                    u(versionRequirement.B());
                }
                if (versionRequirement.I()) {
                    v(versionRequirement.C());
                }
                if (versionRequirement.F()) {
                    s(versionRequirement.z());
                }
                if (versionRequirement.E()) {
                    r(versionRequirement.y());
                }
                if (versionRequirement.G()) {
                    t(versionRequirement.A());
                }
                if (versionRequirement.J()) {
                    w(versionRequirement.D());
                }
                i(g().c(versionRequirement.f51190f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                VersionRequirement versionRequirement = null;
                try {
                    try {
                        VersionRequirement versionRequirement2 = (VersionRequirement) VersionRequirement.f51189q0.d(codedInputStream, extensionRegistryLite);
                        if (versionRequirement2 != null) {
                            h(versionRequirement2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        VersionRequirement versionRequirement3 = (VersionRequirement) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            versionRequirement = versionRequirement3;
                            if (versionRequirement != null) {
                                h(versionRequirement);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (versionRequirement != null) {
                        h(versionRequirement);
                    }
                    throw th;
                }
            }

            public Builder r(int i7) {
                this.f51200f0 |= 8;
                this.f51204j0 = i7;
                return this;
            }

            public Builder s(Level level) {
                level.getClass();
                this.f51200f0 |= 4;
                this.f51203i0 = level;
                return this;
            }

            public Builder t(int i7) {
                this.f51200f0 |= 16;
                this.f51205k0 = i7;
                return this;
            }

            public Builder u(int i7) {
                this.f51200f0 |= 1;
                this.f51201g0 = i7;
                return this;
            }

            public Builder v(int i7) {
                this.f51200f0 |= 2;
                this.f51202h0 = i7;
                return this;
            }

            public Builder w(VersionKind versionKind) {
                versionKind.getClass();
                this.f51200f0 |= 32;
                this.f51206l0 = versionKind;
                return this;
            }
        }

        public enum Level implements Internal.EnumLite {
            WARNING(0, 0),
            ERROR(1, 1),
            HIDDEN(2, 2);

            private static Internal.EnumLiteMap<Level> internalValueMap = new a();
            private final int value;

            static class a implements Internal.EnumLiteMap {
                a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Level findValueByNumber(int i7) {
                    return Level.a(i7);
                }
            }

            Level(int i7, int i8) {
                this.value = i8;
            }

            public static Level a(int i7) {
                if (i7 == 0) {
                    return WARNING;
                }
                if (i7 == 1) {
                    return ERROR;
                }
                if (i7 != 2) {
                    return null;
                }
                return HIDDEN;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }
        }

        public enum VersionKind implements Internal.EnumLite {
            LANGUAGE_VERSION(0, 0),
            COMPILER_VERSION(1, 1),
            API_VERSION(2, 2);

            private static Internal.EnumLiteMap<VersionKind> internalValueMap = new a();
            private final int value;

            static class a implements Internal.EnumLiteMap {
                a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public VersionKind findValueByNumber(int i7) {
                    return VersionKind.a(i7);
                }
            }

            VersionKind(int i7, int i8) {
                this.value = i8;
            }

            public static VersionKind a(int i7) {
                if (i7 == 0) {
                    return LANGUAGE_VERSION;
                }
                if (i7 == 1) {
                    return COMPILER_VERSION;
                }
                if (i7 != 2) {
                    return null;
                }
                return API_VERSION;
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
            public VersionRequirement d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new VersionRequirement(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            VersionRequirement versionRequirement = new VersionRequirement(true);
            f51188p0 = versionRequirement;
            versionRequirement.K();
        }

        private void K() {
            this.f51192h0 = 0;
            this.f51193i0 = 0;
            this.f51194j0 = Level.ERROR;
            this.f51195k0 = 0;
            this.f51196l0 = 0;
            this.f51197m0 = VersionKind.LANGUAGE_VERSION;
        }

        public static Builder L() {
            return Builder.n();
        }

        public static Builder M(VersionRequirement versionRequirement) {
            return L().h(versionRequirement);
        }

        public static VersionRequirement x() {
            return f51188p0;
        }

        public int A() {
            return this.f51196l0;
        }

        public int B() {
            return this.f51192h0;
        }

        public int C() {
            return this.f51193i0;
        }

        public VersionKind D() {
            return this.f51197m0;
        }

        public boolean E() {
            return (this.f51191g0 & 8) == 8;
        }

        public boolean F() {
            return (this.f51191g0 & 4) == 4;
        }

        public boolean G() {
            return (this.f51191g0 & 16) == 16;
        }

        public boolean H() {
            return (this.f51191g0 & 1) == 1;
        }

        public boolean I() {
            return (this.f51191g0 & 2) == 2;
        }

        public boolean J() {
            return (this.f51191g0 & 32) == 32;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return L();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return M(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f51191g0 & 1) == 1) {
                codedOutputStream.a0(1, this.f51192h0);
            }
            if ((this.f51191g0 & 2) == 2) {
                codedOutputStream.a0(2, this.f51193i0);
            }
            if ((this.f51191g0 & 4) == 4) {
                codedOutputStream.S(3, this.f51194j0.getNumber());
            }
            if ((this.f51191g0 & 8) == 8) {
                codedOutputStream.a0(4, this.f51195k0);
            }
            if ((this.f51191g0 & 16) == 16) {
                codedOutputStream.a0(5, this.f51196l0);
            }
            if ((this.f51191g0 & 32) == 32) {
                codedOutputStream.S(6, this.f51197m0.getNumber());
            }
            codedOutputStream.i0(this.f51190f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51189q0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51199o0;
            if (i7 != -1) {
                return i7;
            }
            int iO = (this.f51191g0 & 1) == 1 ? CodedOutputStream.o(1, this.f51192h0) : 0;
            if ((this.f51191g0 & 2) == 2) {
                iO += CodedOutputStream.o(2, this.f51193i0);
            }
            if ((this.f51191g0 & 4) == 4) {
                iO += CodedOutputStream.h(3, this.f51194j0.getNumber());
            }
            if ((this.f51191g0 & 8) == 8) {
                iO += CodedOutputStream.o(4, this.f51195k0);
            }
            if ((this.f51191g0 & 16) == 16) {
                iO += CodedOutputStream.o(5, this.f51196l0);
            }
            if ((this.f51191g0 & 32) == 32) {
                iO += CodedOutputStream.h(6, this.f51197m0.getNumber());
            }
            int size = iO + this.f51190f0.size();
            this.f51199o0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51198n0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            this.f51198n0 = (byte) 1;
            return true;
        }

        public int y() {
            return this.f51195k0;
        }

        public Level z() {
            return this.f51194j0;
        }

        private VersionRequirement(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f51198n0 = (byte) -1;
            this.f51199o0 = -1;
            this.f51190f0 = builder.g();
        }

        private VersionRequirement(boolean z6) {
            this.f51198n0 = (byte) -1;
            this.f51199o0 = -1;
            this.f51190f0 = ByteString.f51489b;
        }

        private VersionRequirement(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51198n0 = (byte) -1;
            this.f51199o0 = -1;
            K();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            while (!z6) {
                try {
                    try {
                        int iK = codedInputStream.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f51191g0 |= 1;
                                this.f51192h0 = codedInputStream.s();
                            } else if (iK == 16) {
                                this.f51191g0 |= 2;
                                this.f51193i0 = codedInputStream.s();
                            } else if (iK == 24) {
                                int iN = codedInputStream.n();
                                Level levelA = Level.a(iN);
                                if (levelA == null) {
                                    codedOutputStreamJ.o0(iK);
                                    codedOutputStreamJ.o0(iN);
                                } else {
                                    this.f51191g0 |= 4;
                                    this.f51194j0 = levelA;
                                }
                            } else if (iK == 32) {
                                this.f51191g0 |= 8;
                                this.f51195k0 = codedInputStream.s();
                            } else if (iK == 40) {
                                this.f51191g0 |= 16;
                                this.f51196l0 = codedInputStream.s();
                            } else if (iK != 48) {
                                if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                }
                            } else {
                                int iN2 = codedInputStream.n();
                                VersionKind versionKindA = VersionKind.a(iN2);
                                if (versionKindA == null) {
                                    codedOutputStreamJ.o0(iK);
                                    codedOutputStreamJ.o0(iN2);
                                } else {
                                    this.f51191g0 |= 32;
                                    this.f51197m0 = versionKindA;
                                }
                            }
                        }
                        z6 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } finally {
                            this.f51190f0 = outputD.l();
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
                this.f51190f0 = outputD.l();
            }
            k();
        }
    }

    public static final class VersionRequirementTable extends GeneratedMessageLite implements VersionRequirementTableOrBuilder {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private static final VersionRequirementTable f51207j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public static Parser f51208k0 = new a();

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final ByteString f51209f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private List f51210g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private byte f51211h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f51212i0;

        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirementTable, Builder> implements VersionRequirementTableOrBuilder {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private int f51213f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private List f51214g0 = Collections.emptyList();

            private Builder() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Builder n() {
                return new Builder();
            }

            private void o() {
                if ((this.f51213f0 & 1) != 1) {
                    this.f51214g0 = new ArrayList(this.f51214g0);
                    this.f51213f0 |= 1;
                }
            }

            private void p() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public VersionRequirementTable build() {
                VersionRequirementTable versionRequirementTableL = l();
                if (versionRequirementTableL.isInitialized()) {
                    return versionRequirementTableL;
                }
                throw AbstractMessageLite.Builder.e(versionRequirementTableL);
            }

            public VersionRequirementTable l() {
                VersionRequirementTable versionRequirementTable = new VersionRequirementTable(this);
                if ((this.f51213f0 & 1) == 1) {
                    this.f51214g0 = Collections.unmodifiableList(this.f51214g0);
                    this.f51213f0 &= -2;
                }
                versionRequirementTable.f51210g0 = this.f51214g0;
                return versionRequirementTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder l() {
                return n().h(l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder h(VersionRequirementTable versionRequirementTable) {
                if (versionRequirementTable == VersionRequirementTable.s()) {
                    return this;
                }
                if (!versionRequirementTable.f51210g0.isEmpty()) {
                    if (this.f51214g0.isEmpty()) {
                        this.f51214g0 = versionRequirementTable.f51210g0;
                        this.f51213f0 &= -2;
                    } else {
                        o();
                        this.f51214g0.addAll(versionRequirementTable.f51210g0);
                    }
                }
                i(g().c(versionRequirementTable.f51209f0));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                VersionRequirementTable versionRequirementTable = null;
                try {
                    try {
                        VersionRequirementTable versionRequirementTable2 = (VersionRequirementTable) VersionRequirementTable.f51208k0.d(codedInputStream, extensionRegistryLite);
                        if (versionRequirementTable2 != null) {
                            h(versionRequirementTable2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e7) {
                        VersionRequirementTable versionRequirementTable3 = (VersionRequirementTable) e7.f();
                        try {
                            throw e7;
                        } catch (Throwable th) {
                            th = th;
                            versionRequirementTable = versionRequirementTable3;
                            if (versionRequirementTable != null) {
                                h(versionRequirementTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (versionRequirementTable != null) {
                        h(versionRequirementTable);
                    }
                    throw th;
                }
            }
        }

        static class a extends AbstractParser {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public VersionRequirementTable d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new VersionRequirementTable(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            VersionRequirementTable versionRequirementTable = new VersionRequirementTable(true);
            f51207j0 = versionRequirementTable;
            versionRequirementTable.v();
        }

        public static VersionRequirementTable s() {
            return f51207j0;
        }

        private void v() {
            this.f51210g0 = Collections.emptyList();
        }

        public static Builder w() {
            return Builder.n();
        }

        public static Builder x(VersionRequirementTable versionRequirementTable) {
            return w().h(versionRequirementTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i7 = 0; i7 < this.f51210g0.size(); i7++) {
                codedOutputStream.d0(1, (MessageLite) this.f51210g0.get(i7));
            }
            codedOutputStream.i0(this.f51209f0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f51208k0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i7 = this.f51212i0;
            if (i7 != -1) {
                return i7;
            }
            int iS = 0;
            for (int i8 = 0; i8 < this.f51210g0.size(); i8++) {
                iS += CodedOutputStream.s(1, (MessageLite) this.f51210g0.get(i8));
            }
            int size = iS + this.f51209f0.size();
            this.f51212i0 = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b7 = this.f51211h0;
            if (b7 == 1) {
                return true;
            }
            if (b7 == 0) {
                return false;
            }
            this.f51211h0 = (byte) 1;
            return true;
        }

        public int t() {
            return this.f51210g0.size();
        }

        public List u() {
            return this.f51210g0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return w();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return x(this);
        }

        private VersionRequirementTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f51211h0 = (byte) -1;
            this.f51212i0 = -1;
            this.f51209f0 = builder.g();
        }

        private VersionRequirementTable(boolean z6) {
            this.f51211h0 = (byte) -1;
            this.f51212i0 = -1;
            this.f51209f0 = ByteString.f51489b;
        }

        private VersionRequirementTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f51211h0 = (byte) -1;
            this.f51212i0 = -1;
            v();
            ByteString.Output outputD = ByteString.D();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(outputD, 1);
            boolean z6 = false;
            boolean z7 = false;
            while (!z6) {
                try {
                    try {
                        try {
                            int iK = codedInputStream.K();
                            if (iK != 0) {
                                if (iK != 10) {
                                    if (!n(codedInputStream, codedOutputStreamJ, extensionRegistryLite, iK)) {
                                    }
                                } else {
                                    if (!(z7 & true)) {
                                        this.f51210g0 = new ArrayList();
                                        z7 = true;
                                    }
                                    this.f51210g0.add(codedInputStream.u(VersionRequirement.f51189q0, extensionRegistryLite));
                                }
                            }
                            z6 = true;
                        } catch (InvalidProtocolBufferException e7) {
                            throw e7.n(this);
                        }
                    } catch (IOException e8) {
                        throw new InvalidProtocolBufferException(e8.getMessage()).n(this);
                    }
                } catch (Throwable th) {
                    if (z7 & true) {
                        this.f51210g0 = Collections.unmodifiableList(this.f51210g0);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } finally {
                        this.f51209f0 = outputD.l();
                    }
                    k();
                    throw th;
                }
            }
            if (z7 & true) {
                this.f51210g0 = Collections.unmodifiableList(this.f51210g0);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } finally {
                this.f51209f0 = outputD.l();
            }
            k();
        }
    }
}
