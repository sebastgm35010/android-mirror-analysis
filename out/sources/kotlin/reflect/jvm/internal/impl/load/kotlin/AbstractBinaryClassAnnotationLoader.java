package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader.AnnotationsContainer;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAbstractBinaryClassAnnotationLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,338:1\n1557#2:339\n1628#2,3:340\n1557#2:343\n1628#2,3:344\n*S KotlinDebug\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader\n*L\n197#1:339\n197#1:340,3\n201#1:343\n201#1:344,3\n*E\n"})
public abstract class AbstractBinaryClassAnnotationLoader<A, S extends AnnotationsContainer<? extends A>> implements AnnotationLoader<A> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f50640b = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KotlinClassFinder f50641a;

    public static abstract class AnnotationsContainer<A> {
        public abstract Map a();
    }

    @SourceDebugExtension({"SMAP\nAbstractBinaryClassAnnotationLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n1#2:339\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KotlinJvmBinaryClass a(ProtoContainer container, boolean z6, boolean z7, Boolean bool, boolean z8, KotlinClassFinder kotlinClassFinder, JvmMetadataVersion jvmMetadataVersion) {
            ProtoContainer.Class classH;
            Intrinsics.j(container, "container");
            Intrinsics.j(kotlinClassFinder, "kotlinClassFinder");
            Intrinsics.j(jvmMetadataVersion, "jvmMetadataVersion");
            if (z6) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
                }
                if (container instanceof ProtoContainer.Class) {
                    ProtoContainer.Class r8 = (ProtoContainer.Class) container;
                    if (r8.g() == ProtoBuf.Class.Kind.INTERFACE) {
                        ClassId classIdE = r8.e();
                        Name nameM = Name.m("DefaultImpls");
                        Intrinsics.i(nameM, "identifier(...)");
                        return KotlinClassFinderKt.b(kotlinClassFinder, classIdE.d(nameM), jvmMetadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof ProtoContainer.Package)) {
                    SourceElement sourceElementC = container.c();
                    JvmPackagePartSource jvmPackagePartSource = sourceElementC instanceof JvmPackagePartSource ? (JvmPackagePartSource) sourceElementC : null;
                    JvmClassName jvmClassNameF = jvmPackagePartSource != null ? jvmPackagePartSource.f() : null;
                    if (jvmClassNameF != null) {
                        ClassId.Companion companion = ClassId.f51393d;
                        String strF = jvmClassNameF.f();
                        Intrinsics.i(strF, "getInternalName(...)");
                        return KotlinClassFinderKt.b(kotlinClassFinder, companion.c(new FqName(m.D(strF, '/', '.', false, 4, null))), jvmMetadataVersion);
                    }
                }
            }
            if (z7 && (container instanceof ProtoContainer.Class)) {
                ProtoContainer.Class r9 = (ProtoContainer.Class) container;
                if (r9.g() == ProtoBuf.Class.Kind.COMPANION_OBJECT && (classH = r9.h()) != null && (classH.g() == ProtoBuf.Class.Kind.CLASS || classH.g() == ProtoBuf.Class.Kind.ENUM_CLASS || (z8 && (classH.g() == ProtoBuf.Class.Kind.INTERFACE || classH.g() == ProtoBuf.Class.Kind.ANNOTATION_CLASS)))) {
                    SourceElement sourceElementC2 = classH.c();
                    KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = sourceElementC2 instanceof KotlinJvmBinarySourceElement ? (KotlinJvmBinarySourceElement) sourceElementC2 : null;
                    if (kotlinJvmBinarySourceElement != null) {
                        return kotlinJvmBinarySourceElement.d();
                    }
                    return null;
                }
            }
            if (!(container instanceof ProtoContainer.Package) || !(container.c() instanceof JvmPackagePartSource)) {
                return null;
            }
            SourceElement sourceElementC3 = container.c();
            Intrinsics.h(sourceElementC3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            JvmPackagePartSource jvmPackagePartSource2 = (JvmPackagePartSource) sourceElementC3;
            KotlinJvmBinaryClass kotlinJvmBinaryClassG = jvmPackagePartSource2.g();
            return kotlinJvmBinaryClassG == null ? KotlinClassFinderKt.b(kotlinClassFinder, jvmPackagePartSource2.d(), jvmMetadataVersion) : kotlinJvmBinaryClassG;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50642a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f50642a = iArr;
        }
    }

    private enum a {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());
    }

    public AbstractBinaryClassAnnotationLoader(KotlinClassFinder kotlinClassFinder) {
        Intrinsics.j(kotlinClassFinder, "kotlinClassFinder");
        this.f50641a = kotlinClassFinder;
    }

    private final KotlinJvmBinaryClass A(ProtoContainer.Class r6) {
        SourceElement sourceElementC = r6.c();
        KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = sourceElementC instanceof KotlinJvmBinarySourceElement ? (KotlinJvmBinarySourceElement) sourceElementC : null;
        if (kotlinJvmBinarySourceElement != null) {
            return kotlinJvmBinarySourceElement.d();
        }
        return null;
    }

    private final int m(ProtoContainer protoContainer, MessageLite messageLite) {
        if (messageLite instanceof ProtoBuf.Function) {
            if (!ProtoTypeTableUtilKt.g((ProtoBuf.Function) messageLite)) {
                return 0;
            }
        } else if (messageLite instanceof ProtoBuf.Property) {
            if (!ProtoTypeTableUtilKt.h((ProtoBuf.Property) messageLite)) {
                return 0;
            }
        } else {
            if (!(messageLite instanceof ProtoBuf.Constructor)) {
                throw new UnsupportedOperationException("Unsupported message: " + messageLite.getClass());
            }
            Intrinsics.h(protoContainer, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
            ProtoContainer.Class r6 = (ProtoContainer.Class) protoContainer;
            if (r6.g() == ProtoBuf.Class.Kind.ENUM_CLASS) {
                return 2;
            }
            if (!r6.i()) {
                return 0;
            }
        }
        return 1;
    }

    private final List n(ProtoContainer protoContainer, MemberSignature memberSignature, boolean z6, boolean z7, Boolean bool, boolean z8) {
        List list;
        KotlinJvmBinaryClass kotlinJvmBinaryClassP = p(protoContainer, f50640b.a(protoContainer, z6, z7, bool, z8, this.f50641a, u()));
        return (kotlinJvmBinaryClassP == null || (list = (List) q(kotlinJvmBinaryClassP).a().get(memberSignature)) == null) ? f.k() : list;
    }

    static /* synthetic */ List o(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, ProtoContainer protoContainer, MemberSignature memberSignature, boolean z6, boolean z7, Boolean bool, boolean z8, int i7, Object obj) {
        if (obj == null) {
            return abstractBinaryClassAnnotationLoader.n(protoContainer, memberSignature, (i7 & 4) != 0 ? false : z6, (i7 & 8) != 0 ? false : z7, (i7 & 16) != 0 ? null : bool, (i7 & 32) != 0 ? false : z8);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
    }

    public static /* synthetic */ MemberSignature t(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, MessageLite messageLite, NameResolver nameResolver, TypeTable typeTable, AnnotatedCallableKind annotatedCallableKind, boolean z6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((i7 & 16) != 0) {
            z6 = false;
        }
        return abstractBinaryClassAnnotationLoader.s(messageLite, nameResolver, typeTable, annotatedCallableKind, z6);
    }

    private final List z(ProtoContainer protoContainer, ProtoBuf.Property property, a aVar) {
        Boolean boolD = Flags.B.d(property.Y());
        Intrinsics.i(boolD, "get(...)");
        boolD.booleanValue();
        boolean zF = JvmProtoBufUtil.f(property);
        if (aVar == a.PROPERTY) {
            MemberSignature memberSignatureB = AbstractBinaryClassAnnotationLoaderKt.b(property, protoContainer.b(), protoContainer.d(), false, true, false, 40, null);
            return memberSignatureB == null ? f.k() : o(this, protoContainer, memberSignatureB, true, false, boolD, zF, 8, null);
        }
        MemberSignature memberSignatureB2 = AbstractBinaryClassAnnotationLoaderKt.b(property, protoContainer.b(), protoContainer.d(), true, false, false, 48, null);
        if (memberSignatureB2 == null) {
            return f.k();
        }
        return StringsKt__StringsKt.N(memberSignatureB2.a(), "$delegate", false, 2, null) != (aVar == a.DELEGATE_FIELD) ? f.k() : n(protoContainer, memberSignatureB2, true, true, boolD, zF);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List a(ProtoContainer container, MessageLite callableProto, AnnotatedCallableKind kind, int i7, ProtoBuf.ValueParameter proto) {
        Intrinsics.j(container, "container");
        Intrinsics.j(callableProto, "callableProto");
        Intrinsics.j(kind, "kind");
        Intrinsics.j(proto, "proto");
        MemberSignature memberSignatureT = t(this, callableProto, container.b(), container.d(), kind, false, 16, null);
        if (memberSignatureT == null) {
            return f.k();
        }
        return o(this, container, MemberSignature.f50718b.e(memberSignatureT, i7 + m(container, callableProto)), false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List b(ProtoContainer.Class container) {
        Intrinsics.j(container, "container");
        KotlinJvmBinaryClass kotlinJvmBinaryClassA = A(container);
        if (kotlinJvmBinaryClassA != null) {
            final ArrayList arrayList = new ArrayList(1);
            kotlinJvmBinaryClassA.d(new KotlinJvmBinaryClass.AnnotationVisitor() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader$loadClassAnnotations$1
                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
                public void a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
                public KotlinJvmBinaryClass.AnnotationArgumentVisitor c(ClassId classId, SourceElement source) {
                    Intrinsics.j(classId, "classId");
                    Intrinsics.j(source, "source");
                    return this.f50643a.y(classId, source, arrayList);
                }
            }, r(kotlinJvmBinaryClassA));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.a()).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List c(ProtoContainer container, ProtoBuf.EnumEntry proto) {
        Intrinsics.j(container, "container");
        Intrinsics.j(proto, "proto");
        return o(this, container, MemberSignature.f50718b.a(container.b().getString(proto.D()), ClassMapperLite.b(((ProtoContainer.Class) container).e().b())), false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List d(ProtoBuf.TypeParameter proto, NameResolver nameResolver) {
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        Object objS = proto.s(JvmProtoBuf.f51279h);
        Intrinsics.i(objS, "getExtension(...)");
        Iterable<ProtoBuf.Annotation> iterable = (Iterable) objS;
        ArrayList arrayList = new ArrayList(g.v(iterable, 10));
        for (ProtoBuf.Annotation annotation : iterable) {
            Intrinsics.g(annotation);
            arrayList.add(k(annotation, nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List f(ProtoContainer container, ProtoBuf.Property proto) {
        Intrinsics.j(container, "container");
        Intrinsics.j(proto, "proto");
        return z(container, proto, a.BACKING_FIELD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List g(ProtoContainer container, MessageLite proto, AnnotatedCallableKind kind) {
        Intrinsics.j(container, "container");
        Intrinsics.j(proto, "proto");
        Intrinsics.j(kind, "kind");
        MemberSignature memberSignatureT = t(this, proto, container.b(), container.d(), kind, false, 16, null);
        return memberSignatureT != null ? o(this, container, MemberSignature.f50718b.e(memberSignatureT, 0), false, false, null, false, 60, null) : f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List h(ProtoBuf.Type proto, NameResolver nameResolver) {
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        Object objS = proto.s(JvmProtoBuf.f51277f);
        Intrinsics.i(objS, "getExtension(...)");
        Iterable<ProtoBuf.Annotation> iterable = (Iterable) objS;
        ArrayList arrayList = new ArrayList(g.v(iterable, 10));
        for (ProtoBuf.Annotation annotation : iterable) {
            Intrinsics.g(annotation);
            arrayList.add(k(annotation, nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List i(ProtoContainer container, MessageLite proto, AnnotatedCallableKind kind) {
        Intrinsics.j(container, "container");
        Intrinsics.j(proto, "proto");
        Intrinsics.j(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return z(container, (ProtoBuf.Property) proto, a.PROPERTY);
        }
        MemberSignature memberSignatureT = t(this, proto, container.b(), container.d(), kind, false, 16, null);
        return memberSignatureT == null ? f.k() : o(this, container, memberSignatureT, false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public abstract Object k(ProtoBuf.Annotation annotation, NameResolver nameResolver);

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List l(ProtoContainer container, ProtoBuf.Property proto) {
        Intrinsics.j(container, "container");
        Intrinsics.j(proto, "proto");
        return z(container, proto, a.DELEGATE_FIELD);
    }

    protected final KotlinJvmBinaryClass p(ProtoContainer container, KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        Intrinsics.j(container, "container");
        if (kotlinJvmBinaryClass != null) {
            return kotlinJvmBinaryClass;
        }
        if (container instanceof ProtoContainer.Class) {
            return A((ProtoContainer.Class) container);
        }
        return null;
    }

    protected abstract AnnotationsContainer q(KotlinJvmBinaryClass kotlinJvmBinaryClass);

    protected byte[] r(KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.j(kotlinClass, "kotlinClass");
        return null;
    }

    protected final MemberSignature s(MessageLite proto, NameResolver nameResolver, TypeTable typeTable, AnnotatedCallableKind kind, boolean z6) {
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(typeTable, "typeTable");
        Intrinsics.j(kind, "kind");
        if (proto instanceof ProtoBuf.Constructor) {
            MemberSignature.Companion companion = MemberSignature.f50718b;
            JvmMemberSignature.Method methodB = JvmProtoBufUtil.f51383a.b((ProtoBuf.Constructor) proto, nameResolver, typeTable);
            if (methodB == null) {
                return null;
            }
            return companion.b(methodB);
        }
        if (proto instanceof ProtoBuf.Function) {
            MemberSignature.Companion companion2 = MemberSignature.f50718b;
            JvmMemberSignature.Method methodE = JvmProtoBufUtil.f51383a.e((ProtoBuf.Function) proto, nameResolver, typeTable);
            if (methodE == null) {
                return null;
            }
            return companion2.b(methodE);
        }
        if (!(proto instanceof ProtoBuf.Property)) {
            return null;
        }
        GeneratedMessageLite.GeneratedExtension propertySignature = JvmProtoBuf.f51275d;
        Intrinsics.i(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.a((GeneratedMessageLite.ExtendableMessage) proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        int i7 = WhenMappings.f50642a[kind.ordinal()];
        if (i7 == 1) {
            if (!jvmPropertySignature.E()) {
                return null;
            }
            MemberSignature.Companion companion3 = MemberSignature.f50718b;
            JvmProtoBuf.JvmMethodSignature jvmMethodSignatureZ = jvmPropertySignature.z();
            Intrinsics.i(jvmMethodSignatureZ, "getGetter(...)");
            return companion3.c(nameResolver, jvmMethodSignatureZ);
        }
        if (i7 != 2) {
            if (i7 != 3) {
                return null;
            }
            return AbstractBinaryClassAnnotationLoaderKt.a((ProtoBuf.Property) proto, nameResolver, typeTable, true, true, z6);
        }
        if (!jvmPropertySignature.F()) {
            return null;
        }
        MemberSignature.Companion companion4 = MemberSignature.f50718b;
        JvmProtoBuf.JvmMethodSignature jvmMethodSignatureA = jvmPropertySignature.A();
        Intrinsics.i(jvmMethodSignatureA, "getSetter(...)");
        return companion4.c(nameResolver, jvmMethodSignatureA);
    }

    public abstract JvmMetadataVersion u();

    protected final KotlinClassFinder v() {
        return this.f50641a;
    }

    protected final boolean w(ClassId classId) {
        KotlinJvmBinaryClass kotlinJvmBinaryClassB;
        Intrinsics.j(classId, "classId");
        return classId.e() != null && Intrinsics.e(classId.h().f(), "Container") && (kotlinJvmBinaryClassB = KotlinClassFinderKt.b(this.f50641a, classId, u())) != null && SpecialJvmAnnotations.f49481a.c(kotlinJvmBinaryClassB);
    }

    protected abstract KotlinJvmBinaryClass.AnnotationArgumentVisitor x(ClassId classId, SourceElement sourceElement, List list);

    protected final KotlinJvmBinaryClass.AnnotationArgumentVisitor y(ClassId annotationClassId, SourceElement source, List result) {
        Intrinsics.j(annotationClassId, "annotationClassId");
        Intrinsics.j(source, "source");
        Intrinsics.j(result, "result");
        if (SpecialJvmAnnotations.f49481a.b().contains(annotationClassId)) {
            return null;
        }
        return x(annotationClassId, source, result);
    }
}
