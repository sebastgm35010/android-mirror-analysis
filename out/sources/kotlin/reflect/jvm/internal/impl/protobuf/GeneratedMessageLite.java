package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class GeneratedMessageLite extends AbstractMessageLite implements Serializable {

    public static abstract class Builder<MessageType extends GeneratedMessageLite, BuilderType extends Builder> extends AbstractMessageLite.Builder<BuilderType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteString f51524b = ByteString.f51489b;

        protected Builder() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: f */
        public Builder l() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public final ByteString g() {
            return this.f51524b;
        }

        public abstract Builder h(GeneratedMessageLite generatedMessageLite);

        public final Builder i(ByteString byteString) {
            this.f51524b = byteString;
            return this;
        }
    }

    public static abstract class ExtendableBuilder<MessageType extends ExtendableMessage<MessageType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType> {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private FieldSet f51525f0 = FieldSet.g();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private boolean f51526g0;

        protected ExtendableBuilder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public FieldSet k() {
            this.f51525f0.q();
            this.f51526g0 = false;
            return this.f51525f0;
        }

        private void m() {
            if (this.f51526g0) {
                return;
            }
            this.f51525f0 = this.f51525f0.clone();
            this.f51526g0 = true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
        public ExtendableBuilder l() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        protected final void n(ExtendableMessage extendableMessage) {
            m();
            this.f51525f0.r(extendableMessage.f51527f0);
        }
    }

    public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage> extends MessageLiteOrBuilder {
    }

    public static class GeneratedExtension<ContainingType extends MessageLite, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageLite f51532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f51533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final MessageLite f51534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final b f51535d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Class f51536e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Method f51537f;

        GeneratedExtension(MessageLite messageLite, Object obj, MessageLite messageLite2, b bVar, Class cls) {
            if (messageLite == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (bVar.getLiteType() == WireFormat.FieldType.MESSAGE && messageLite2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f51532a = messageLite;
            this.f51533b = obj;
            this.f51534c = messageLite2;
            this.f51535d = bVar;
            this.f51536e = cls;
            if (Internal.EnumLite.class.isAssignableFrom(cls)) {
                this.f51537f = GeneratedMessageLite.i(cls, "valueOf", Integer.TYPE);
            } else {
                this.f51537f = null;
            }
        }

        Object a(Object obj) {
            if (!this.f51535d.isRepeated()) {
                return e(obj);
            }
            if (this.f51535d.getLiteJavaType() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(e(it.next()));
            }
            return arrayList;
        }

        public MessageLite b() {
            return this.f51532a;
        }

        public MessageLite c() {
            return this.f51534c;
        }

        public int d() {
            return this.f51535d.getNumber();
        }

        Object e(Object obj) {
            return this.f51535d.getLiteJavaType() == WireFormat.JavaType.ENUM ? GeneratedMessageLite.j(this.f51537f, null, (Integer) obj) : obj;
        }

        Object f(Object obj) {
            return this.f51535d.getLiteJavaType() == WireFormat.JavaType.ENUM ? Integer.valueOf(((Internal.EnumLite) obj).getNumber()) : obj;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f51538a;

        static {
            int[] iArr = new int[WireFormat.JavaType.values().length];
            f51538a = iArr;
            try {
                iArr[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51538a[WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static final class b implements FieldSet.FieldDescriptorLite {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Internal.EnumLiteMap f51539b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final int f51540f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final WireFormat.FieldType f51541g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final boolean f51542h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        final boolean f51543i0;

        b(Internal.EnumLiteMap enumLiteMap, int i7, WireFormat.FieldType fieldType, boolean z6, boolean z7) {
            this.f51539b = enumLiteMap;
            this.f51540f0 = i7;
            this.f51541g0 = fieldType;
            this.f51542h0 = z6;
            this.f51543i0 = z7;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return this.f51540f0 - bVar.f51540f0;
        }

        public Internal.EnumLiteMap f() {
            return this.f51539b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public WireFormat.JavaType getLiteJavaType() {
            return this.f51541g0.f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public WireFormat.FieldType getLiteType() {
            return this.f51541g0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public int getNumber() {
            return this.f51540f0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public MessageLite.Builder h(MessageLite.Builder builder, MessageLite messageLite) {
            return ((Builder) builder).h((GeneratedMessageLite) messageLite);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public boolean isPacked() {
            return this.f51543i0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public boolean isRepeated() {
            return this.f51542h0;
        }
    }

    protected GeneratedMessageLite() {
    }

    static Method i(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e7) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb.append("Generated message class \"");
            sb.append(name);
            sb.append("\" missing method \"");
            sb.append(strValueOf);
            sb.append("\".");
            throw new RuntimeException(sb.toString(), e7);
        }
    }

    static Object j(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e7);
        } catch (InvocationTargetException e8) {
            Throwable cause = e8.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static GeneratedExtension l(MessageLite messageLite, MessageLite messageLite2, Internal.EnumLiteMap enumLiteMap, int i7, WireFormat.FieldType fieldType, boolean z6, Class cls) {
        return new GeneratedExtension(messageLite, Collections.emptyList(), messageLite2, new b(enumLiteMap, i7, fieldType, true, z6), cls);
    }

    public static GeneratedExtension m(MessageLite messageLite, Object obj, MessageLite messageLite2, Internal.EnumLiteMap enumLiteMap, int i7, WireFormat.FieldType fieldType, Class cls) {
        return new GeneratedExtension(messageLite, obj, messageLite2, new b(enumLiteMap, i7, fieldType, false, false), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    public static boolean o(FieldSet fieldSet, MessageLite messageLite, CodedInputStream codedInputStream, CodedOutputStream codedOutputStream, ExtensionRegistryLite extensionRegistryLite, int i7) throws InvalidProtocolBufferException {
        boolean z6;
        boolean z7;
        Object objBuild;
        MessageLite messageLite2;
        int iB = WireFormat.b(i7);
        GeneratedExtension generatedExtensionB = extensionRegistryLite.b(messageLite, WireFormat.a(i7));
        if (generatedExtensionB == null) {
            z7 = true;
            z6 = false;
        } else if (iB == FieldSet.l(generatedExtensionB.f51535d.getLiteType(), false)) {
            z7 = false;
            z6 = false;
        } else {
            b bVar = generatedExtensionB.f51535d;
            if (bVar.f51542h0 && bVar.f51541g0.k() && iB == FieldSet.l(generatedExtensionB.f51535d.getLiteType(), true)) {
                z6 = true;
                z7 = false;
            } else {
                z7 = true;
                z6 = false;
            }
        }
        if (z7) {
            return codedInputStream.P(i7, codedOutputStream);
        }
        if (z6) {
            int iJ = codedInputStream.j(codedInputStream.A());
            if (generatedExtensionB.f51535d.getLiteType() == WireFormat.FieldType.ENUM) {
                while (codedInputStream.e() > 0) {
                    Internal.EnumLite enumLiteFindValueByNumber = generatedExtensionB.f51535d.f().findValueByNumber(codedInputStream.n());
                    if (enumLiteFindValueByNumber == null) {
                        return true;
                    }
                    fieldSet.a(generatedExtensionB.f51535d, generatedExtensionB.f(enumLiteFindValueByNumber));
                }
            } else {
                while (codedInputStream.e() > 0) {
                    fieldSet.a(generatedExtensionB.f51535d, FieldSet.u(codedInputStream, generatedExtensionB.f51535d.getLiteType(), false));
                }
            }
            codedInputStream.i(iJ);
        } else {
            int i8 = a.f51538a[generatedExtensionB.f51535d.getLiteJavaType().ordinal()];
            if (i8 == 1) {
                MessageLite.Builder builder = (generatedExtensionB.f51535d.isRepeated() || (messageLite2 = (MessageLite) fieldSet.h(generatedExtensionB.f51535d)) == null) ? null : messageLite2.toBuilder();
                if (builder == null) {
                    builder = generatedExtensionB.c().newBuilderForType();
                }
                if (generatedExtensionB.f51535d.getLiteType() == WireFormat.FieldType.GROUP) {
                    codedInputStream.r(generatedExtensionB.d(), builder, extensionRegistryLite);
                } else {
                    codedInputStream.v(builder, extensionRegistryLite);
                }
                objBuild = builder.build();
            } else if (i8 != 2) {
                objBuild = FieldSet.u(codedInputStream, generatedExtensionB.f51535d.getLiteType(), false);
            } else {
                int iN = codedInputStream.n();
                Internal.EnumLite enumLiteFindValueByNumber2 = generatedExtensionB.f51535d.f().findValueByNumber(iN);
                if (enumLiteFindValueByNumber2 == null) {
                    codedOutputStream.o0(i7);
                    codedOutputStream.y0(iN);
                    return true;
                }
                objBuild = enumLiteFindValueByNumber2;
            }
            if (generatedExtensionB.f51535d.isRepeated()) {
                fieldSet.a(generatedExtensionB.f51535d, generatedExtensionB.f(objBuild));
            } else {
                fieldSet.v(generatedExtensionB.f51535d, generatedExtensionB.f(objBuild));
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
    public Parser getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    protected void k() {
    }

    protected boolean n(CodedInputStream codedInputStream, CodedOutputStream codedOutputStream, ExtensionRegistryLite extensionRegistryLite, int i7) {
        return codedInputStream.P(i7, codedOutputStream);
    }

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType>> extends GeneratedMessageLite implements ExtendableMessageOrBuilder<MessageType> {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final FieldSet f51527f0;

        /* JADX INFO: Access modifiers changed from: protected */
        public class ExtensionWriter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator f51528a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry f51529b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean f51530c;

            /* synthetic */ ExtensionWriter(ExtendableMessage extendableMessage, boolean z6, a aVar) {
                this(z6);
            }

            public void a(int i7, CodedOutputStream codedOutputStream) {
                while (true) {
                    Map.Entry entry = this.f51529b;
                    if (entry == null || ((b) entry.getKey()).getNumber() >= i7) {
                        return;
                    }
                    b bVar = (b) this.f51529b.getKey();
                    if (this.f51530c && bVar.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !bVar.isRepeated()) {
                        codedOutputStream.f0(bVar.getNumber(), (MessageLite) this.f51529b.getValue());
                    } else {
                        FieldSet.z(bVar, this.f51529b.getValue(), codedOutputStream);
                    }
                    if (this.f51528a.hasNext()) {
                        this.f51529b = (Map.Entry) this.f51528a.next();
                    } else {
                        this.f51529b = null;
                    }
                }
            }

            private ExtensionWriter(boolean z6) {
                Iterator itP = ExtendableMessage.this.f51527f0.p();
                this.f51528a = itP;
                if (itP.hasNext()) {
                    this.f51529b = (Map.Entry) itP.next();
                }
                this.f51530c = z6;
            }
        }

        protected ExtendableMessage() {
            this.f51527f0 = FieldSet.t();
        }

        private void x(GeneratedExtension generatedExtension) {
            if (generatedExtension.b() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        protected void k() {
            this.f51527f0.q();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        protected boolean n(CodedInputStream codedInputStream, CodedOutputStream codedOutputStream, ExtensionRegistryLite extensionRegistryLite, int i7) {
            return GeneratedMessageLite.o(this.f51527f0, getDefaultInstanceForType(), codedInputStream, codedOutputStream, extensionRegistryLite, i7);
        }

        protected boolean q() {
            return this.f51527f0.n();
        }

        protected int r() {
            return this.f51527f0.k();
        }

        public final Object s(GeneratedExtension generatedExtension) {
            x(generatedExtension);
            Object objH = this.f51527f0.h(generatedExtension.f51535d);
            return objH == null ? generatedExtension.f51533b : generatedExtension.a(objH);
        }

        public final Object t(GeneratedExtension generatedExtension, int i7) {
            x(generatedExtension);
            return generatedExtension.e(this.f51527f0.i(generatedExtension.f51535d, i7));
        }

        public final int u(GeneratedExtension generatedExtension) {
            x(generatedExtension);
            return this.f51527f0.j(generatedExtension.f51535d);
        }

        public final boolean v(GeneratedExtension generatedExtension) {
            x(generatedExtension);
            return this.f51527f0.m(generatedExtension.f51535d);
        }

        protected ExtensionWriter w() {
            return new ExtensionWriter(this, false, null);
        }

        protected ExtendableMessage(ExtendableBuilder extendableBuilder) {
            this.f51527f0 = extendableBuilder.k();
        }
    }

    protected GeneratedMessageLite(Builder builder) {
    }
}
