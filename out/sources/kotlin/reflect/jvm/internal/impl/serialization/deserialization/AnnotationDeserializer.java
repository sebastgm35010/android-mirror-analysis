package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.BooleanValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.CharValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.DoubleValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.FloatValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAnnotationDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/AnnotationDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n121#1:147\n121#1:148\n121#1:149\n121#1:150\n1202#2,2:128\n1230#2,4:130\n1611#2,9:134\n1863#2:143\n1864#2:145\n1620#2:146\n1557#2:151\n1628#2,3:152\n1734#2,3:155\n1#3:144\n*S KotlinDebug\n*F\n+ 1 AnnotationDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/AnnotationDeserializer\n*L\n74#1:147\n76#1:148\n77#1:149\n78#1:150\n47#1:128,2\n47#1:130,4\n48#1:134,9\n48#1:143\n48#1:145\n48#1:146\n87#1:151\n87#1:152,3\n112#1:155,3\n48#1:144\n*E\n"})
public final class AnnotationDeserializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ModuleDescriptor f51884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotFoundClasses f51885b;

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51886a;

        static {
            int[] iArr = new int[ProtoBuf.Annotation.Argument.Value.Type.values().length];
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f51886a = iArr;
        }
    }

    public AnnotationDeserializer(ModuleDescriptor module, NotFoundClasses notFoundClasses) {
        Intrinsics.j(module, "module");
        Intrinsics.j(notFoundClasses, "notFoundClasses");
        this.f51884a = module;
        this.f51885b = notFoundClasses;
    }

    private final boolean b(ConstantValue constantValue, KotlinType kotlinType, ProtoBuf.Annotation.Argument.Value value) {
        ProtoBuf.Annotation.Argument.Value.Type typeQ = value.Q();
        int i7 = typeQ == null ? -1 : WhenMappings.f51886a[typeQ.ordinal()];
        if (i7 == 10) {
            ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
            ClassDescriptor classDescriptor = classifierDescriptorC instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorC : null;
            if (classDescriptor != null && !KotlinBuiltIns.l0(classDescriptor)) {
                return false;
            }
        } else {
            if (i7 != 13) {
                return Intrinsics.e(constantValue.a(this.f51884a), kotlinType);
            }
            if (!(constantValue instanceof ArrayValue) || ((List) ((ArrayValue) constantValue).b()).size() != value.H().size()) {
                throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + constantValue).toString());
            }
            KotlinType kotlinTypeK = c().k(kotlinType);
            Intrinsics.i(kotlinTypeK, "getArrayElementType(...)");
            ArrayValue arrayValue = (ArrayValue) constantValue;
            Iterable iterableL = kotlin.collections.f.l((Collection) arrayValue.b());
            if (!(iterableL instanceof Collection) || !((Collection) iterableL).isEmpty()) {
                Iterator it = iterableL.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    ConstantValue constantValue2 = (ConstantValue) ((List) arrayValue.b()).get(iNextInt);
                    ProtoBuf.Annotation.Argument.Value valueF = value.F(iNextInt);
                    Intrinsics.i(valueF, "getArrayElement(...)");
                    if (!b(constantValue2, kotlinTypeK, valueF)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private final KotlinBuiltIns c() {
        return this.f51884a.m();
    }

    private final Pair d(ProtoBuf.Annotation.Argument argument, Map map, NameResolver nameResolver) {
        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) map.get(NameResolverUtilKt.b(nameResolver, argument.u()));
        if (valueParameterDescriptor == null) {
            return null;
        }
        Name nameB = NameResolverUtilKt.b(nameResolver, argument.u());
        KotlinType type = valueParameterDescriptor.getType();
        Intrinsics.i(type, "getType(...)");
        ProtoBuf.Annotation.Argument.Value valueV = argument.v();
        Intrinsics.i(valueV, "getValue(...)");
        return new Pair(nameB, g(type, valueV, nameResolver));
    }

    private final ClassDescriptor e(ClassId classId) {
        return FindClassInModuleKt.d(this.f51884a, classId, this.f51885b);
    }

    private final ConstantValue g(KotlinType kotlinType, ProtoBuf.Annotation.Argument.Value value, NameResolver nameResolver) {
        ConstantValue constantValueF = f(kotlinType, value, nameResolver);
        if (!b(constantValueF, kotlinType, value)) {
            constantValueF = null;
        }
        if (constantValueF != null) {
            return constantValueF;
        }
        return ErrorValue.f51736b.a("Unexpected argument value: actual type " + value.Q() + " != expected type " + kotlinType);
    }

    public final AnnotationDescriptor a(ProtoBuf.Annotation proto, NameResolver nameResolver) {
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        ClassDescriptor classDescriptorE = e(NameResolverUtilKt.a(nameResolver, proto.y()));
        Map mapI = t.i();
        if (proto.v() != 0 && !ErrorUtils.m(classDescriptorE) && DescriptorUtils.t(classDescriptorE)) {
            Collection collectionL = classDescriptorE.l();
            Intrinsics.i(collectionL, "getConstructors(...)");
            ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) CollectionsKt___CollectionsKt.F0(collectionL);
            if (classConstructorDescriptor != null) {
                List listG = classConstructorDescriptor.g();
                Intrinsics.i(listG, "getValueParameters(...)");
                List list = listG;
                LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(s.e(kotlin.collections.g.v(list, 10)), 16));
                for (Object obj : list) {
                    linkedHashMap.put(((ValueParameterDescriptor) obj).getName(), obj);
                }
                List<ProtoBuf.Annotation.Argument> listW = proto.w();
                Intrinsics.i(listW, "getArgumentList(...)");
                ArrayList arrayList = new ArrayList();
                for (ProtoBuf.Annotation.Argument argument : listW) {
                    Intrinsics.g(argument);
                    Pair pairD = d(argument, linkedHashMap, nameResolver);
                    if (pairD != null) {
                        arrayList.add(pairD);
                    }
                }
                mapI = t.s(arrayList);
            }
        }
        return new AnnotationDescriptorImpl(classDescriptorE.p(), mapI, SourceElement.f49767a);
    }

    public final ConstantValue f(KotlinType expectedType, ProtoBuf.Annotation.Argument.Value value, NameResolver nameResolver) {
        ConstantValue uByteValue;
        Intrinsics.j(expectedType, "expectedType");
        Intrinsics.j(value, "value");
        Intrinsics.j(nameResolver, "nameResolver");
        Boolean boolD = Flags.P.d(value.M());
        Intrinsics.i(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        ProtoBuf.Annotation.Argument.Value.Type typeQ = value.Q();
        switch (typeQ == null ? -1 : WhenMappings.f51886a[typeQ.ordinal()]) {
            case 1:
                byte bO = (byte) value.O();
                uByteValue = zBooleanValue ? new UByteValue(bO) : new ByteValue(bO);
                break;
            case 2:
                return new CharValue((char) value.O());
            case 3:
                short sO = (short) value.O();
                uByteValue = zBooleanValue ? new UShortValue(sO) : new ShortValue(sO);
                break;
            case 4:
                int iO = (int) value.O();
                uByteValue = zBooleanValue ? new UIntValue(iO) : new IntValue(iO);
                break;
            case 5:
                long jO = value.O();
                return zBooleanValue ? new ULongValue(jO) : new LongValue(jO);
            case 6:
                return new FloatValue(value.N());
            case 7:
                return new DoubleValue(value.K());
            case 8:
                return new BooleanValue(value.O() != 0);
            case 9:
                return new StringValue(nameResolver.getString(value.P()));
            case 10:
                return new KClassValue(NameResolverUtilKt.a(nameResolver, value.I()), value.E());
            case 11:
                return new EnumValue(NameResolverUtilKt.a(nameResolver, value.I()), NameResolverUtilKt.b(nameResolver, value.L()));
            case 12:
                ProtoBuf.Annotation annotationD = value.D();
                Intrinsics.i(annotationD, "getAnnotation(...)");
                return new AnnotationValue(a(annotationD, nameResolver));
            case 13:
                ConstantValueFactory constantValueFactory = ConstantValueFactory.f51733a;
                List listH = value.H();
                Intrinsics.i(listH, "getArrayElementList(...)");
                List<ProtoBuf.Annotation.Argument.Value> list = listH;
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                for (ProtoBuf.Annotation.Argument.Value value2 : list) {
                    SimpleType simpleTypeI = c().i();
                    Intrinsics.i(simpleTypeI, "getAnyType(...)");
                    Intrinsics.g(value2);
                    arrayList.add(f(simpleTypeI, value2, nameResolver));
                }
                return constantValueFactory.c(arrayList, expectedType);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.Q() + " (expected " + expectedType + ')').toString());
        }
        return uByteValue;
    }
}
