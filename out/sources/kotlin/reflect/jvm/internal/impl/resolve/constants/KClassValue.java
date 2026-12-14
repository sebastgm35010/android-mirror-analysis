package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class KClassValue extends ConstantValue<Value> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f51748b = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ConstantValue a(KotlinType argumentType) {
            Intrinsics.j(argumentType, "argumentType");
            if (KotlinTypeKt.a(argumentType)) {
                return null;
            }
            KotlinType type = argumentType;
            int i7 = 0;
            while (KotlinBuiltIns.c0(type)) {
                type = ((TypeProjection) CollectionsKt___CollectionsKt.E0(type.F0())).getType();
                i7++;
            }
            ClassifierDescriptor classifierDescriptorC = type.H0().c();
            if (classifierDescriptorC instanceof ClassDescriptor) {
                ClassId classIdN = DescriptorUtilsKt.n(classifierDescriptorC);
                return classIdN == null ? new KClassValue(new Value.LocalClass(argumentType)) : new KClassValue(classIdN, i7);
            }
            if (!(classifierDescriptorC instanceof TypeParameterDescriptor)) {
                return null;
            }
            ClassId.Companion companion = ClassId.f51393d;
            FqName fqNameL = StandardNames.FqNames.f49548b.l();
            Intrinsics.i(fqNameL, "toSafe(...)");
            return new KClassValue(companion.c(fqNameL), 0);
        }

        private Companion() {
        }
    }

    public static abstract class Value {

        public static final class LocalClass extends Value {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final KotlinType f51749a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocalClass(KotlinType type) {
                super(null);
                Intrinsics.j(type, "type");
                this.f51749a = type;
            }

            public final KotlinType a() {
                return this.f51749a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LocalClass) && Intrinsics.e(this.f51749a, ((LocalClass) obj).f51749a);
            }

            public int hashCode() {
                return this.f51749a.hashCode();
            }

            public String toString() {
                return "LocalClass(type=" + this.f51749a + ')';
            }
        }

        public static final class NormalClass extends Value {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ClassLiteralValue f51750a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NormalClass(ClassLiteralValue value) {
                super(null);
                Intrinsics.j(value, "value");
                this.f51750a = value;
            }

            public final int a() {
                return this.f51750a.c();
            }

            public final ClassId b() {
                return this.f51750a.d();
            }

            public final ClassLiteralValue c() {
                return this.f51750a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof NormalClass) && Intrinsics.e(this.f51750a, ((NormalClass) obj).f51750a);
            }

            public int hashCode() {
                return this.f51750a.hashCode();
            }

            public String toString() {
                return "NormalClass(value=" + this.f51750a + ')';
            }
        }

        public /* synthetic */ Value(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Value() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KClassValue(Value value) {
        super(value);
        Intrinsics.j(value, "value");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public KotlinType a(ModuleDescriptor module) {
        Intrinsics.j(module, "module");
        TypeAttributes typeAttributesJ = TypeAttributes.f52255f0.j();
        ClassDescriptor classDescriptorE = module.m().E();
        Intrinsics.i(classDescriptorE, "getKClass(...)");
        return KotlinTypeFactory.h(typeAttributesJ, classDescriptorE, e.e(new TypeProjectionImpl(c(module))));
    }

    public final KotlinType c(ModuleDescriptor module) {
        Intrinsics.j(module, "module");
        Value value = (Value) b();
        if (value instanceof Value.LocalClass) {
            return ((Value.LocalClass) b()).a();
        }
        if (!(value instanceof Value.NormalClass)) {
            throw new NoWhenBranchMatchedException();
        }
        ClassLiteralValue classLiteralValueC = ((Value.NormalClass) b()).c();
        ClassId classIdA = classLiteralValueC.a();
        int iB = classLiteralValueC.b();
        ClassDescriptor classDescriptorB = FindClassInModuleKt.b(module, classIdA);
        if (classDescriptorB == null) {
            return ErrorUtils.d(ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE, classIdA.toString(), String.valueOf(iB));
        }
        SimpleType simpleTypeP = classDescriptorB.p();
        Intrinsics.i(simpleTypeP, "getDefaultType(...)");
        KotlinType kotlinTypeD = TypeUtilsKt.D(simpleTypeP);
        for (int i7 = 0; i7 < iB; i7++) {
            kotlinTypeD = module.m().l(Variance.INVARIANT, kotlinTypeD);
        }
        return kotlinTypeD;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KClassValue(ClassLiteralValue value) {
        this(new Value.NormalClass(value));
        Intrinsics.j(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KClassValue(ClassId classId, int i7) {
        this(new ClassLiteralValue(classId, i7));
        Intrinsics.j(classId, "classId");
    }
}
