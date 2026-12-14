package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Iterator;
import java.util.Set;
import kotlin.collections.w;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nClassDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/ClassDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n295#3,2:93\n*S KotlinDebug\n*F\n+ 1 ClassDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/ClassDeserializer\n*L\n57#1:93,2\n*E\n"})
public final class ClassDeserializer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f51891c = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f51892d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeserializationComponents f51893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f51894b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set a() {
            return ClassDeserializer.f51892d;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClassId f51895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClassData f51896b;

        public a(ClassId classId, ClassData classData) {
            Intrinsics.j(classId, "classId");
            this.f51895a = classId;
            this.f51896b = classData;
        }

        public final ClassData a() {
            return this.f51896b;
        }

        public final ClassId b() {
            return this.f51895a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.e(this.f51895a, ((a) obj).f51895a);
        }

        public int hashCode() {
            return this.f51895a.hashCode();
        }
    }

    static {
        ClassId.Companion companion = ClassId.f51393d;
        FqName fqNameL = StandardNames.FqNames.f49552d.l();
        Intrinsics.i(fqNameL, "toSafe(...)");
        f51892d = w.d(companion.c(fqNameL));
    }

    public ClassDeserializer(DeserializationComponents components) {
        Intrinsics.j(components, "components");
        this.f51893a = components;
        this.f51894b = components.u().c(new b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassDescriptor c(ClassDeserializer this$0, a key) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(key, "key");
        return this$0.d(key);
    }

    private final ClassDescriptor d(a aVar) {
        Object next;
        DeserializationContext deserializationContextA;
        PackageFragmentDescriptor packageFragmentDescriptor;
        ClassId classIdB = aVar.b();
        Iterator it = this.f51893a.l().iterator();
        while (it.hasNext()) {
            ClassDescriptor classDescriptorB = ((ClassDescriptorFactory) it.next()).b(classIdB);
            if (classDescriptorB != null) {
                return classDescriptorB;
            }
        }
        if (f51892d.contains(classIdB)) {
            return null;
        }
        ClassData classDataA = aVar.a();
        if (classDataA == null && (classDataA = this.f51893a.e().a(classIdB)) == null) {
            return null;
        }
        NameResolver nameResolverA = classDataA.a();
        ProtoBuf.Class classB = classDataA.b();
        BinaryVersion binaryVersionC = classDataA.c();
        SourceElement sourceElementD = classDataA.d();
        ClassId classIdE = classIdB.e();
        if (classIdE != null) {
            ClassDescriptor classDescriptorF = f(this, classIdE, null, 2, null);
            DeserializedClassDescriptor deserializedClassDescriptor = classDescriptorF instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) classDescriptorF : null;
            if (deserializedClassDescriptor == null || !deserializedClassDescriptor.f1(classIdB.h())) {
                return null;
            }
            deserializationContextA = deserializedClassDescriptor.Y0();
        } else {
            Iterator it2 = PackageFragmentProviderKt.c(this.f51893a.s(), classIdB.f()).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                packageFragmentDescriptor = (PackageFragmentDescriptor) next;
                if (!(packageFragmentDescriptor instanceof DeserializedPackageFragment)) {
                    break;
                }
            } while (!((DeserializedPackageFragment) packageFragmentDescriptor).F0(classIdB.h()));
            PackageFragmentDescriptor packageFragmentDescriptor2 = (PackageFragmentDescriptor) next;
            if (packageFragmentDescriptor2 == null) {
                return null;
            }
            DeserializationComponents deserializationComponents = this.f51893a;
            ProtoBuf.TypeTable typeTableF1 = classB.f1();
            Intrinsics.i(typeTableF1, "getTypeTable(...)");
            TypeTable typeTable = new TypeTable(typeTableF1);
            VersionRequirementTable.Companion companion = VersionRequirementTable.f51269b;
            ProtoBuf.VersionRequirementTable versionRequirementTableH1 = classB.h1();
            Intrinsics.i(versionRequirementTableH1, "getVersionRequirementTable(...)");
            deserializationContextA = deserializationComponents.a(packageFragmentDescriptor2, nameResolverA, typeTable, companion.a(versionRequirementTableH1), binaryVersionC, null);
        }
        return new DeserializedClassDescriptor(deserializationContextA, classB, nameResolverA, binaryVersionC, sourceElementD);
    }

    public static /* synthetic */ ClassDescriptor f(ClassDeserializer classDeserializer, ClassId classId, ClassData classData, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            classData = null;
        }
        return classDeserializer.e(classId, classData);
    }

    public final ClassDescriptor e(ClassId classId, ClassData classData) {
        Intrinsics.j(classId, "classId");
        return (ClassDescriptor) this.f51894b.invoke(new a(classId, classData));
    }
}
