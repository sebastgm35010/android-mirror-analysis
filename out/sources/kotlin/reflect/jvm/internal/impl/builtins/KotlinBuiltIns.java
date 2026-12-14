package kotlin.reflect.jvm.internal.impl.builtins;

import com.umeng.analytics.pro.bc;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
public abstract class KotlinBuiltIns {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Name f49492g = Name.p("<built-ins module>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ModuleDescriptorImpl f49493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NotNullLazyValue f49494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NotNullLazyValue f49495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final NotNullLazyValue f49496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MemoizedFunctionToNotNull f49497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final StorageManager f49498f;

    class a implements Function0 {
        a() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection invoke() {
            return Arrays.asList(KotlinBuiltIns.this.r().J(StandardNames.A), KotlinBuiltIns.this.r().J(StandardNames.C), KotlinBuiltIns.this.r().J(StandardNames.D), KotlinBuiltIns.this.r().J(StandardNames.B));
        }
    }

    class b implements Function0 {
        b() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e invoke() {
            EnumMap enumMap = new EnumMap(PrimitiveType.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (PrimitiveType primitiveType : PrimitiveType.values()) {
                SimpleType simpleTypeQ = KotlinBuiltIns.this.q(primitiveType.o().f());
                SimpleType simpleTypeQ2 = KotlinBuiltIns.this.q(primitiveType.l().f());
                enumMap.put(primitiveType, simpleTypeQ2);
                map.put(simpleTypeQ, simpleTypeQ2);
                map2.put(simpleTypeQ2, simpleTypeQ);
            }
            return new e(enumMap, map, map2, null);
        }
    }

    class c implements Function1 {
        c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassDescriptor invoke(Name name) {
            ClassifierDescriptor classifierDescriptorF = KotlinBuiltIns.this.s().f(name, NoLookupLocation.FROM_BUILTINS);
            if (classifierDescriptorF == null) {
                throw new AssertionError("Built-in class " + StandardNames.A.c(name) + " is not found");
            }
            if (classifierDescriptorF instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorF;
            }
            throw new AssertionError("Must be a class descriptor " + name + ", but was " + classifierDescriptorF);
        }
    }

    class d implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ModuleDescriptorImpl f49502b;

        d(ModuleDescriptorImpl moduleDescriptorImpl) {
            this.f49502b = moduleDescriptorImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void invoke() {
            if (KotlinBuiltIns.this.f49493a == null) {
                KotlinBuiltIns.this.f49493a = this.f49502b;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + KotlinBuiltIns.this.f49493a + " (attempting to reset to " + this.f49502b + ")");
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map f49504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f49505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map f49506c;

        /* synthetic */ e(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        private static /* synthetic */ void a(int i7) {
            Object[] objArr = new Object[3];
            if (i7 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i7 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private e(Map map, Map map2, Map map3) {
            if (map == null) {
                a(0);
            }
            if (map2 == null) {
                a(1);
            }
            if (map3 == null) {
                a(2);
            }
            this.f49504a = map;
            this.f49505b = map2;
            this.f49506c = map3;
        }
    }

    protected KotlinBuiltIns(StorageManager storageManager) {
        if (storageManager == null) {
            a(0);
        }
        this.f49498f = storageManager;
        this.f49496d = storageManager.e(new a());
        this.f49495c = storageManager.e(new b());
        this.f49497e = storageManager.i(new c());
    }

    private static KotlinType A(KotlinType kotlinType, ModuleDescriptor moduleDescriptor) {
        ClassId classIdN;
        ClassId classIdA;
        ClassDescriptor classDescriptorB;
        if (kotlinType == null) {
            a(72);
        }
        if (moduleDescriptor == null) {
            a(73);
        }
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        if (classifierDescriptorC == null) {
            return null;
        }
        UnsignedTypes unsignedTypes = UnsignedTypes.f49599a;
        if (!unsignedTypes.b(classifierDescriptorC.getName()) || (classIdN = DescriptorUtilsKt.n(classifierDescriptorC)) == null || (classIdA = unsignedTypes.a(classIdN)) == null || (classDescriptorB = FindClassInModuleKt.b(moduleDescriptor, classIdA)) == null) {
            return null;
        }
        return classDescriptorB.p();
    }

    public static boolean A0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(130);
        }
        return i0(kotlinType, StandardNames.FqNames.I0.j());
    }

    public static boolean B0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            a(10);
        }
        while (declarationDescriptor != null) {
            if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                return ((PackageFragmentDescriptor) declarationDescriptor).d().i(StandardNames.f49545z);
            }
            declarationDescriptor = declarationDescriptor.b();
        }
        return false;
    }

    public static boolean C0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(143);
        }
        return m0(kotlinType, StandardNames.FqNames.f49556f);
    }

    public static boolean D0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(133);
        }
        return x0(kotlinType) || A0(kotlinType) || y0(kotlinType) || z0(kotlinType);
    }

    public static PrimitiveType N(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(93);
        }
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        if (classifierDescriptorC == null) {
            return null;
        }
        return P(classifierDescriptorC);
    }

    public static PrimitiveType P(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            a(78);
        }
        if (StandardNames.FqNames.M0.contains(declarationDescriptor.getName())) {
            return (PrimitiveType) StandardNames.FqNames.O0.get(DescriptorUtils.m(declarationDescriptor));
        }
        return null;
    }

    private ClassDescriptor Q(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            a(16);
        }
        return p(primitiveType.o().f());
    }

    public static PrimitiveType S(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            a(77);
        }
        if (StandardNames.FqNames.L0.contains(declarationDescriptor.getName())) {
            return (PrimitiveType) StandardNames.FqNames.N0.get(DescriptorUtils.m(declarationDescriptor));
        }
        return null;
    }

    private static /* synthetic */ void a(int i7) {
        String str;
        int i8;
        switch (i7) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                i8 = 2;
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                i8 = 3;
                break;
        }
        Object[] objArr = new Object[i8];
        switch (i7) {
            case 1:
            case 73:
                objArr[0] = bc.f46024e;
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 77:
            case 78:
            case 90:
            case 97:
            case 104:
            case 108:
            case 109:
            case 144:
            case 147:
            case 148:
            case 150:
            case 158:
            case 159:
            case 160:
            case 161:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 99:
            case 101:
            case 103:
            case 105:
            case 107:
            case 136:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 89:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 98:
            case 100:
            case 106:
            case 110:
            case 111:
            case 112:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 145:
            case 146:
            case 149:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 163:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
                objArr[0] = "arrayType";
                break;
            case 72:
                objArr[0] = "notNullArrayType";
                break;
            case 74:
                objArr[0] = "primitiveType";
                break;
            case 76:
                objArr[0] = "kotlinType";
                break;
            case 79:
            case 83:
                objArr[0] = "projectionType";
                break;
            case 80:
            case 84:
            case 86:
                objArr[0] = "argument";
                break;
            case 81:
                objArr[0] = "annotations";
                break;
            case 102:
                objArr[0] = "typeConstructor";
                break;
            case 113:
                objArr[0] = "classDescriptor";
                break;
            case 162:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i7) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKType";
                break;
            case 23:
                objArr[1] = "getKCallable";
                break;
            case 24:
                objArr[1] = "getKProperty";
                break;
            case 25:
                objArr[1] = "getKProperty0";
                break;
            case 26:
                objArr[1] = "getKProperty1";
                break;
            case 27:
                objArr[1] = "getKProperty2";
                break;
            case 28:
                objArr[1] = "getKMutableProperty0";
                break;
            case 29:
                objArr[1] = "getKMutableProperty1";
                break;
            case 30:
                objArr[1] = "getKMutableProperty2";
                break;
            case 31:
                objArr[1] = "getIterator";
                break;
            case 32:
                objArr[1] = "getIterable";
                break;
            case 33:
                objArr[1] = "getMutableIterable";
                break;
            case 34:
                objArr[1] = "getMutableIterator";
                break;
            case 35:
                objArr[1] = "getCollection";
                break;
            case 36:
                objArr[1] = "getMutableCollection";
                break;
            case 37:
                objArr[1] = "getList";
                break;
            case 38:
                objArr[1] = "getMutableList";
                break;
            case 39:
                objArr[1] = "getSet";
                break;
            case 40:
                objArr[1] = "getMutableSet";
                break;
            case 41:
                objArr[1] = "getMap";
                break;
            case 42:
                objArr[1] = "getMutableMap";
                break;
            case 43:
                objArr[1] = "getMapEntry";
                break;
            case 44:
                objArr[1] = "getMutableMapEntry";
                break;
            case 45:
                objArr[1] = "getListIterator";
                break;
            case 46:
                objArr[1] = "getMutableListIterator";
                break;
            case 48:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 49:
                objArr[1] = "getNothingType";
                break;
            case 50:
                objArr[1] = "getNullableNothingType";
                break;
            case 51:
                objArr[1] = "getAnyType";
                break;
            case 52:
                objArr[1] = "getNullableAnyType";
                break;
            case 53:
                objArr[1] = "getDefaultBound";
                break;
            case 55:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 56:
                objArr[1] = "getNumberType";
                break;
            case 57:
                objArr[1] = "getByteType";
                break;
            case 58:
                objArr[1] = "getShortType";
                break;
            case 59:
                objArr[1] = "getIntType";
                break;
            case 60:
                objArr[1] = "getLongType";
                break;
            case 61:
                objArr[1] = "getFloatType";
                break;
            case 62:
                objArr[1] = "getDoubleType";
                break;
            case 63:
                objArr[1] = "getCharType";
                break;
            case 64:
                objArr[1] = "getBooleanType";
                break;
            case 65:
                objArr[1] = "getUnitType";
                break;
            case 66:
                objArr[1] = "getStringType";
                break;
            case 67:
                objArr[1] = "getIterableType";
                break;
            case 69:
            case 70:
            case 71:
                objArr[1] = "getArrayElementType";
                break;
            case 75:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case 82:
            case 85:
                objArr[1] = "getArrayType";
                break;
            case 87:
                objArr[1] = "getEnumType";
                break;
            case 88:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i7) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 72:
            case 73:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 74:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 76:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 77:
            case 94:
                objArr[2] = "getPrimitiveType";
                break;
            case 78:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
                objArr[2] = "getArrayType";
                break;
            case 86:
                objArr[2] = "getEnumType";
                break;
            case 89:
                objArr[2] = "isArray";
                break;
            case 90:
            case 91:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 92:
                objArr[2] = "isPrimitiveArray";
                break;
            case 93:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 95:
                objArr[2] = "isPrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 97:
                objArr[2] = "isPrimitiveClass";
                break;
            case 98:
            case 99:
            case 100:
            case 101:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 102:
            case 103:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 104:
            case 105:
                objArr[2] = "classFqNameEquals";
                break;
            case 106:
            case 107:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 108:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 109:
            case 110:
                objArr[2] = "isAny";
                break;
            case 111:
            case 113:
                objArr[2] = "isBoolean";
                break;
            case 112:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 114:
                objArr[2] = "isNumber";
                break;
            case 115:
                objArr[2] = "isChar";
                break;
            case 116:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 117:
                objArr[2] = "isInt";
                break;
            case 118:
                objArr[2] = "isByte";
                break;
            case 119:
                objArr[2] = "isLong";
                break;
            case 120:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 121:
                objArr[2] = "isShort";
                break;
            case 122:
                objArr[2] = "isFloat";
                break;
            case 123:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 124:
                objArr[2] = "isDouble";
                break;
            case 125:
                objArr[2] = "isUByte";
                break;
            case 126:
                objArr[2] = "isUShort";
                break;
            case 127:
                objArr[2] = "isUInt";
                break;
            case 128:
                objArr[2] = "isULong";
                break;
            case 129:
                objArr[2] = "isUByteArray";
                break;
            case 130:
                objArr[2] = "isUShortArray";
                break;
            case 131:
                objArr[2] = "isUIntArray";
                break;
            case 132:
                objArr[2] = "isULongArray";
                break;
            case 133:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 134:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 135:
            case 136:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 137:
                objArr[2] = "isNothing";
                break;
            case 138:
                objArr[2] = "isNullableNothing";
                break;
            case 139:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 140:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 141:
                objArr[2] = "isNullableAny";
                break;
            case 142:
                objArr[2] = "isDefaultBound";
                break;
            case 143:
                objArr[2] = "isUnit";
                break;
            case 144:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 145:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 146:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 147:
                objArr[2] = "isMemberOfAny";
                break;
            case 148:
            case 149:
                objArr[2] = "isEnum";
                break;
            case 150:
            case 151:
                objArr[2] = "isComparable";
                break;
            case 152:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 153:
                objArr[2] = "isListOrNullableList";
                break;
            case 154:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 155:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 156:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 157:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 158:
                objArr[2] = "isThrowable";
                break;
            case 159:
                objArr[2] = "isKClass";
                break;
            case 160:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 161:
                objArr[2] = "isCloneable";
                break;
            case 162:
                objArr[2] = "isDeprecated";
                break;
            case 163:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                throw new IllegalStateException(str2);
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static boolean a0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            a(109);
        }
        return e(classDescriptor, StandardNames.FqNames.f49548b);
    }

    public static boolean b0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(140);
        }
        return h0(kotlinType, StandardNames.FqNames.f49548b);
    }

    public static boolean c0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(89);
        }
        return h0(kotlinType, StandardNames.FqNames.f49562i);
    }

    public static boolean d0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            a(90);
        }
        return e(classDescriptor, StandardNames.FqNames.f49562i) || P(classDescriptor) != null;
    }

    private static boolean e(ClassifierDescriptor classifierDescriptor, FqNameUnsafe fqNameUnsafe) {
        if (classifierDescriptor == null) {
            a(104);
        }
        if (fqNameUnsafe == null) {
            a(105);
        }
        return classifierDescriptor.getName().equals(fqNameUnsafe.i()) && fqNameUnsafe.equals(DescriptorUtils.m(classifierDescriptor));
    }

    public static boolean e0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(91);
        }
        return c0(kotlinType) || q0(kotlinType);
    }

    public static boolean f0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(111);
        }
        return i0(kotlinType, StandardNames.FqNames.f49564j);
    }

    public static boolean g0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            a(9);
        }
        return DescriptorUtils.r(declarationDescriptor, BuiltInsPackageFragment.class, false) != null;
    }

    private static boolean h0(KotlinType kotlinType, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType == null) {
            a(98);
        }
        if (fqNameUnsafe == null) {
            a(99);
        }
        return w0(kotlinType.H0(), fqNameUnsafe);
    }

    private static boolean i0(KotlinType kotlinType, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType == null) {
            a(135);
        }
        if (fqNameUnsafe == null) {
            a(136);
        }
        return h0(kotlinType, fqNameUnsafe) && !kotlinType.I0();
    }

    public static boolean j0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(142);
        }
        return p0(kotlinType);
    }

    public static boolean k0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            a(162);
        }
        if (declarationDescriptor.F0().getAnnotations().j(StandardNames.FqNames.f49594y)) {
            return true;
        }
        if (!(declarationDescriptor instanceof PropertyDescriptor)) {
            return false;
        }
        PropertyDescriptor propertyDescriptor = (PropertyDescriptor) declarationDescriptor;
        boolean z6 = propertyDescriptor.z();
        PropertyGetterDescriptor getter = propertyDescriptor.getGetter();
        PropertySetterDescriptor setter = propertyDescriptor.getSetter();
        if (getter != null && k0(getter)) {
            if (!z6) {
                return true;
            }
            if (setter != null && k0(setter)) {
                return true;
            }
        }
        return false;
    }

    public static boolean l0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            a(159);
        }
        return e(classDescriptor, StandardNames.FqNames.f49569l0);
    }

    private static boolean m0(KotlinType kotlinType, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType == null) {
            a(106);
        }
        if (fqNameUnsafe == null) {
            a(107);
        }
        return !kotlinType.I0() && h0(kotlinType, fqNameUnsafe);
    }

    public static boolean n0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(137);
        }
        return o0(kotlinType) && !TypeUtils.l(kotlinType);
    }

    public static boolean o0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(139);
        }
        return h0(kotlinType, StandardNames.FqNames.f49550c);
    }

    private ClassDescriptor p(String str) {
        if (str == null) {
            a(14);
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) this.f49497e.invoke(Name.m(str));
        if (classDescriptor == null) {
            a(15);
        }
        return classDescriptor;
    }

    public static boolean p0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(141);
        }
        return b0(kotlinType) && kotlinType.I0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SimpleType q(String str) {
        if (str == null) {
            a(47);
        }
        SimpleType simpleTypeP = p(str).p();
        if (simpleTypeP == null) {
            a(48);
        }
        return simpleTypeP;
    }

    public static boolean q0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(92);
        }
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        return (classifierDescriptorC == null || P(classifierDescriptorC) == null) ? false : true;
    }

    public static boolean r0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            a(97);
        }
        return S(classDescriptor) != null;
    }

    public static boolean s0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(95);
        }
        return !kotlinType.I0() && t0(kotlinType);
    }

    public static boolean t0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(96);
        }
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        return (classifierDescriptorC instanceof ClassDescriptor) && r0((ClassDescriptor) classifierDescriptorC);
    }

    public static boolean u0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            a(108);
        }
        return e(classDescriptor, StandardNames.FqNames.f49548b) || e(classDescriptor, StandardNames.FqNames.f49550c);
    }

    public static boolean v0(KotlinType kotlinType) {
        return kotlinType != null && m0(kotlinType, StandardNames.FqNames.f49560h);
    }

    public static boolean w0(TypeConstructor typeConstructor, FqNameUnsafe fqNameUnsafe) {
        if (typeConstructor == null) {
            a(102);
        }
        if (fqNameUnsafe == null) {
            a(103);
        }
        ClassifierDescriptor classifierDescriptorC = typeConstructor.c();
        return (classifierDescriptorC instanceof ClassDescriptor) && e(classifierDescriptorC, fqNameUnsafe);
    }

    public static boolean x0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(129);
        }
        return i0(kotlinType, StandardNames.FqNames.H0.j());
    }

    public static boolean y0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(131);
        }
        return i0(kotlinType, StandardNames.FqNames.J0.j());
    }

    public static boolean z0(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(132);
        }
        return i0(kotlinType, StandardNames.FqNames.K0.j());
    }

    public SimpleType B() {
        SimpleType simpleTypeR = R(PrimitiveType.FLOAT);
        if (simpleTypeR == null) {
            a(61);
        }
        return simpleTypeR;
    }

    public ClassDescriptor C(int i7) {
        return p(StandardNames.b(i7));
    }

    public SimpleType D() {
        SimpleType simpleTypeR = R(PrimitiveType.INT);
        if (simpleTypeR == null) {
            a(59);
        }
        return simpleTypeR;
    }

    public ClassDescriptor E() {
        ClassDescriptor classDescriptorO = o(StandardNames.FqNames.f49569l0.l());
        if (classDescriptorO == null) {
            a(21);
        }
        return classDescriptorO;
    }

    public void E0(ModuleDescriptorImpl moduleDescriptorImpl) {
        if (moduleDescriptorImpl == null) {
            a(1);
        }
        this.f49498f.f(new d(moduleDescriptorImpl));
    }

    public SimpleType F() {
        SimpleType simpleTypeR = R(PrimitiveType.LONG);
        if (simpleTypeR == null) {
            a(60);
        }
        return simpleTypeR;
    }

    public ClassDescriptor G() {
        return p("Nothing");
    }

    public SimpleType H() {
        SimpleType simpleTypeP = G().p();
        if (simpleTypeP == null) {
            a(49);
        }
        return simpleTypeP;
    }

    public SimpleType I() {
        SimpleType simpleTypeO0 = i().L0(true);
        if (simpleTypeO0 == null) {
            a(52);
        }
        return simpleTypeO0;
    }

    public SimpleType J() {
        SimpleType simpleTypeO0 = H().L0(true);
        if (simpleTypeO0 == null) {
            a(50);
        }
        return simpleTypeO0;
    }

    public ClassDescriptor K() {
        return p("Number");
    }

    public SimpleType L() {
        SimpleType simpleTypeP = K().p();
        if (simpleTypeP == null) {
            a(56);
        }
        return simpleTypeP;
    }

    protected PlatformDependentDeclarationFilter M() {
        PlatformDependentDeclarationFilter.NoPlatformDependent noPlatformDependent = PlatformDependentDeclarationFilter.NoPlatformDependent.f49818a;
        if (noPlatformDependent == null) {
            a(4);
        }
        return noPlatformDependent;
    }

    public SimpleType O(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            a(74);
        }
        SimpleType simpleType = (SimpleType) ((e) this.f49495c.invoke()).f49504a.get(primitiveType);
        if (simpleType == null) {
            a(75);
        }
        return simpleType;
    }

    public SimpleType R(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            a(54);
        }
        SimpleType simpleTypeP = Q(primitiveType).p();
        if (simpleTypeP == null) {
            a(55);
        }
        return simpleTypeP;
    }

    public SimpleType T() {
        SimpleType simpleTypeR = R(PrimitiveType.SHORT);
        if (simpleTypeR == null) {
            a(58);
        }
        return simpleTypeR;
    }

    protected StorageManager U() {
        StorageManager storageManager = this.f49498f;
        if (storageManager == null) {
            a(6);
        }
        return storageManager;
    }

    public ClassDescriptor V() {
        return p("String");
    }

    public SimpleType W() {
        SimpleType simpleTypeP = V().p();
        if (simpleTypeP == null) {
            a(66);
        }
        return simpleTypeP;
    }

    public ClassDescriptor X(int i7) {
        ClassDescriptor classDescriptorO = o(StandardNames.f49538s.c(Name.m(StandardNames.d(i7))));
        if (classDescriptorO == null) {
            a(18);
        }
        return classDescriptorO;
    }

    public ClassDescriptor Y() {
        return p("Unit");
    }

    public SimpleType Z() {
        SimpleType simpleTypeP = Y().p();
        if (simpleTypeP == null) {
            a(65);
        }
        return simpleTypeP;
    }

    protected void f(boolean z6) {
        ModuleDescriptorImpl moduleDescriptorImpl = new ModuleDescriptorImpl(f49492g, this.f49498f, this, null);
        this.f49493a = moduleDescriptorImpl;
        moduleDescriptorImpl.J0(BuiltInsLoader.f49485a.c().a(this.f49498f, this.f49493a, v(), M(), g(), z6));
        ModuleDescriptorImpl moduleDescriptorImpl2 = this.f49493a;
        moduleDescriptorImpl2.R0(moduleDescriptorImpl2);
    }

    protected AdditionalClassPartsProvider g() {
        AdditionalClassPartsProvider.None none = AdditionalClassPartsProvider.None.f49816a;
        if (none == null) {
            a(3);
        }
        return none;
    }

    public ClassDescriptor h() {
        return p("Any");
    }

    public SimpleType i() {
        SimpleType simpleTypeP = h().p();
        if (simpleTypeP == null) {
            a(51);
        }
        return simpleTypeP;
    }

    public ClassDescriptor j() {
        return p("Array");
    }

    public KotlinType k(KotlinType kotlinType) {
        KotlinType kotlinTypeA;
        if (kotlinType == null) {
            a(68);
        }
        if (c0(kotlinType)) {
            if (kotlinType.F0().size() != 1) {
                throw new IllegalStateException();
            }
            KotlinType type = ((TypeProjection) kotlinType.F0().get(0)).getType();
            if (type == null) {
                a(69);
            }
            return type;
        }
        KotlinType kotlinTypeN = TypeUtils.n(kotlinType);
        KotlinType kotlinType2 = (KotlinType) ((e) this.f49495c.invoke()).f49506c.get(kotlinTypeN);
        if (kotlinType2 != null) {
            return kotlinType2;
        }
        ModuleDescriptor moduleDescriptorI = DescriptorUtils.i(kotlinTypeN);
        if (moduleDescriptorI != null && (kotlinTypeA = A(kotlinTypeN, moduleDescriptorI)) != null) {
            return kotlinTypeA;
        }
        throw new IllegalStateException("not array: " + kotlinType);
    }

    public SimpleType l(Variance variance, KotlinType kotlinType) {
        if (variance == null) {
            a(83);
        }
        if (kotlinType == null) {
            a(84);
        }
        SimpleType simpleTypeM = m(variance, kotlinType, Annotations.f49796c0.b());
        if (simpleTypeM == null) {
            a(85);
        }
        return simpleTypeM;
    }

    public SimpleType m(Variance variance, KotlinType kotlinType, Annotations annotations) {
        if (variance == null) {
            a(79);
        }
        if (kotlinType == null) {
            a(80);
        }
        if (annotations == null) {
            a(81);
        }
        SimpleType simpleTypeH = KotlinTypeFactory.h(TypeAttributesKt.b(annotations), j(), Collections.singletonList(new TypeProjectionImpl(variance, kotlinType)));
        if (simpleTypeH == null) {
            a(82);
        }
        return simpleTypeH;
    }

    public SimpleType n() {
        SimpleType simpleTypeR = R(PrimitiveType.BOOLEAN);
        if (simpleTypeR == null) {
            a(64);
        }
        return simpleTypeR;
    }

    public ClassDescriptor o(FqName fqName) {
        if (fqName == null) {
            a(12);
        }
        ClassDescriptor classDescriptorD = DescriptorUtilKt.d(r(), fqName, NoLookupLocation.FROM_BUILTINS);
        if (classDescriptorD == null) {
            a(13);
        }
        return classDescriptorD;
    }

    public ModuleDescriptorImpl r() {
        if (this.f49493a == null) {
            this.f49493a = (ModuleDescriptorImpl) this.f49494b.invoke();
        }
        ModuleDescriptorImpl moduleDescriptorImpl = this.f49493a;
        if (moduleDescriptorImpl == null) {
            a(7);
        }
        return moduleDescriptorImpl;
    }

    public MemberScope s() {
        MemberScope memberScopeO = r().J(StandardNames.A).o();
        if (memberScopeO == null) {
            a(11);
        }
        return memberScopeO;
    }

    public SimpleType t() {
        SimpleType simpleTypeR = R(PrimitiveType.BYTE);
        if (simpleTypeR == null) {
            a(57);
        }
        return simpleTypeR;
    }

    public SimpleType u() {
        SimpleType simpleTypeR = R(PrimitiveType.CHAR);
        if (simpleTypeR == null) {
            a(63);
        }
        return simpleTypeR;
    }

    protected Iterable v() {
        List listSingletonList = Collections.singletonList(new BuiltInFictitiousFunctionClassFactory(this.f49498f, r()));
        if (listSingletonList == null) {
            a(5);
        }
        return listSingletonList;
    }

    public ClassDescriptor w() {
        ClassDescriptor classDescriptorO = o(StandardNames.FqNames.X);
        if (classDescriptorO == null) {
            a(35);
        }
        return classDescriptorO;
    }

    public ClassDescriptor x() {
        return p("Comparable");
    }

    public SimpleType y() {
        SimpleType simpleTypeI = I();
        if (simpleTypeI == null) {
            a(53);
        }
        return simpleTypeI;
    }

    public SimpleType z() {
        SimpleType simpleTypeR = R(PrimitiveType.DOUBLE);
        if (simpleTypeR == null) {
            a(62);
        }
        return simpleTypeR;
    }
}
