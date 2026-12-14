package kotlin.reflect.jvm.internal.calls;

import com.umeng.analytics.pro.bc;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.g;
import kotlin.collections.k;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0014\u001a\u00020\u0013*\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a@\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00110\u0018¢\u0006\u0002\b\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010\u001f\u001a\u00020\u0011*\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a=\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\n\b\u0000\u0010!*\u0004\u0018\u00010\u0016*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0011*\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010'\u001a\u00020\t*\u0006\u0012\u0002\b\u00030&2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010)\u001a\u00020\t*\u0006\u0012\u0002\b\u00030&2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010(\u001a\u0019\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010&*\u00020\u001cH\u0002¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010&*\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b-\u0010.\u001a\u001f\u00100\u001a\u0004\u0018\u00010/*\u0004\u0018\u00010/2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b0\u00101\"\u001a\u00104\u001a\u0004\u0018\u00010\u001c*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;", "", bc.aN, "(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/types/SimpleType;", "type", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "descriptor", "", "Ljava/lang/reflect/Method;", "p", "(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/util/List;", "n", "(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Ljava/util/List;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "expectedArgsSize", "", "isDefault", "", "g", "(Lkotlin/reflect/jvm/internal/calls/Caller;ILkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)V", "Ljava/lang/reflect/Member;", "member", "Lkotlin/Function1;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "Lkotlin/ExtensionFunctionType;", "isSpecificClass", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "r", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Ljava/lang/reflect/Member;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", bc.aB, "(Ljava/lang/reflect/Member;)Z", "M", bc.aI, "(Lkotlin/reflect/jvm/internal/calls/Caller;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)Lkotlin/reflect/jvm/internal/calls/Caller;", "q", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z", "Ljava/lang/Class;", "m", "(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/reflect/Method;", "k", bc.aO, "(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;", bc.aH, "(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Ljava/lang/Class;", "", bc.aM, "(Ljava/lang/Object;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/Object;", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "expectedReceiverType", "kotlin-reflection"}, k = 2, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,387:1\n1#2:388\n1557#3:389\n1628#3,3:390\n1557#3:393\n1628#3,3:394\n1628#3,3:397\n1755#3,3:400\n1755#3,3:403\n1368#3:406\n1454#3,2:407\n1557#3:409\n1628#3,3:410\n1456#3,3:413\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt\n*L\n257#1:389\n257#1:390,3\n259#1:393\n259#1:394,3\n303#1:397,3\n323#1:400,3\n324#1:403,3\n252#1:406\n252#1:407,2\n253#1:409\n253#1:410,3\n252#1:413,3\n*E\n"})
public final class ValueClassAwareCallerKt {
    private static final boolean a(Member member) {
        Class<?> declaringClass = member.getDeclaringClass();
        if (declaringClass == null) {
            return false;
        }
        return !JvmClassMappingKt.e(declaringClass).r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(Caller caller, int i7, CallableMemberDescriptor callableMemberDescriptor, boolean z6) {
        if (CallerKt.a(caller) == i7) {
            return;
        }
        throw new KotlinReflectionInternalError("Inconsistent number of parameters in the descriptor and Java reflection object: " + CallerKt.a(caller) + " != " + i7 + "\nCalling: " + callableMemberDescriptor + "\nParameter types: " + caller.getParameterTypes() + ")\nDefault: " + z6);
    }

    public static final Object h(Object obj, CallableMemberDescriptor descriptor) {
        KotlinType kotlinTypeL;
        Class clsT;
        Method methodM;
        Intrinsics.j(descriptor, "descriptor");
        return (((descriptor instanceof PropertyDescriptor) && InlineClassesUtilsKt.e((VariableDescriptor) descriptor)) || (kotlinTypeL = l(descriptor)) == null || (clsT = t(kotlinTypeL)) == null || (methodM = m(clsT, descriptor)) == null) ? obj : methodM.invoke(obj, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:21:0x0066->B:37:?, LOOP_END, SYNTHETIC] */
    public static final Caller i(Caller caller, CallableMemberDescriptor descriptor, boolean z6) {
        List list;
        Iterator it;
        KotlinType type;
        KotlinType returnType;
        Intrinsics.j(caller, "<this>");
        Intrinsics.j(descriptor, "descriptor");
        if (!InlineClassesUtilsKt.a(descriptor)) {
            List listY0 = descriptor.y0();
            Intrinsics.i(listY0, "getContextReceiverParameters(...)");
            List list2 = listY0;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                List listG = descriptor.g();
                Intrinsics.i(listG, "getValueParameters(...)");
                list = listG;
                if (!(list instanceof Collection)) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        type = ((ValueParameterDescriptor) it.next()).getType();
                        Intrinsics.i(type, "getType(...)");
                        if (InlineClassesUtilsKt.h(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType != null) {
                    }
                }
                it = list.iterator();
                while (it.hasNext()) {
                    type = ((ValueParameterDescriptor) it.next()).getType();
                    Intrinsics.i(type, "getType(...)");
                    if (InlineClassesUtilsKt.h(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                if (returnType != null) {
                }
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                KotlinType type2 = ((ReceiverParameterDescriptor) it2.next()).getType();
                Intrinsics.i(type2, "getType(...)");
                if (InlineClassesUtilsKt.h(type2)) {
                }
            }
            List listG2 = descriptor.g();
            Intrinsics.i(listG2, "getValueParameters(...)");
            list = listG2;
            if (!(list instanceof Collection) && list.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? caller : caller;
            }
            it = list.iterator();
            while (it.hasNext()) {
                type = ((ValueParameterDescriptor) it.next()).getType();
                Intrinsics.i(type, "getType(...)");
                if (InlineClassesUtilsKt.h(type)) {
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !InlineClassesUtilsKt.c(returnType)) && !q(descriptor)) {
            }
        }
        return new ValueClassAwareCaller(descriptor, caller, z6);
    }

    public static /* synthetic */ Caller j(Caller caller, CallableMemberDescriptor callableMemberDescriptor, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return i(caller, callableMemberDescriptor, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method k(Class cls, CallableMemberDescriptor callableMemberDescriptor) {
        try {
            return cls.getDeclaredMethod("box-impl", m(cls, callableMemberDescriptor).getReturnType());
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No box method found in inline class: " + cls + " (calling " + callableMemberDescriptor + ')');
        }
    }

    private static final KotlinType l(CallableMemberDescriptor callableMemberDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorC0 = callableMemberDescriptor.c0();
        ReceiverParameterDescriptor receiverParameterDescriptorZ = callableMemberDescriptor.Z();
        if (receiverParameterDescriptorC0 != null) {
            return receiverParameterDescriptorC0.getType();
        }
        if (receiverParameterDescriptorZ != null) {
            if (callableMemberDescriptor instanceof ConstructorDescriptor) {
                return receiverParameterDescriptorZ.getType();
            }
            DeclarationDescriptor declarationDescriptorB = callableMemberDescriptor.b();
            ClassDescriptor classDescriptor = declarationDescriptorB instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorB : null;
            if (classDescriptor != null) {
                return classDescriptor.p();
            }
        }
        return null;
    }

    public static final Method m(Class cls, CallableMemberDescriptor descriptor) {
        Intrinsics.j(cls, "<this>");
        Intrinsics.j(descriptor, "descriptor");
        try {
            return cls.getDeclaredMethod("unbox-impl", new Class[0]);
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    public static final List n(SimpleType type) {
        Intrinsics.j(type, "type");
        List listO = o(TypeSubstitutionKt.a(type));
        if (listO == null) {
            return null;
        }
        List list = listO;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        ClassifierDescriptor classifierDescriptorC = type.H0().c();
        Intrinsics.h(classifierDescriptorC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class clsQ = UtilKt.q((ClassDescriptor) classifierDescriptorC);
        Intrinsics.g(clsQ);
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsQ.getDeclaredMethod((String) it2.next(), new Class[0]));
        }
        return arrayList2;
    }

    private static final List o(SimpleType simpleType) {
        Collection collectionE;
        if (!InlineClassesUtilsKt.i(simpleType)) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorC = simpleType.H0().c();
        Intrinsics.h(classifierDescriptorC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        MultiFieldValueClassRepresentation multiFieldValueClassRepresentationT = DescriptorUtilsKt.t((ClassDescriptor) classifierDescriptorC);
        Intrinsics.g(multiFieldValueClassRepresentationT);
        List<Pair> listC = multiFieldValueClassRepresentationT.c();
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listC) {
            Name name = (Name) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
            List listO = o((SimpleType) pair.getSecond());
            if (listO != null) {
                List list = listO;
                collectionE = new ArrayList(g.v(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    collectionE.add(name.k() + '-' + ((String) it.next()));
                }
            } else {
                collectionE = kotlin.collections.e.e(name.k());
            }
            k.A(arrayList, collectionE);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(SimpleType simpleType, CallableMemberDescriptor callableMemberDescriptor) {
        Method methodM;
        List listN = n(simpleType);
        if (listN != null) {
            return listN;
        }
        Class clsT = t(simpleType);
        if (clsT == null || (methodM = m(clsT, callableMemberDescriptor)) == null) {
            return null;
        }
        return kotlin.collections.e.e(methodM);
    }

    private static final boolean q(CallableMemberDescriptor callableMemberDescriptor) {
        KotlinType kotlinTypeL = l(callableMemberDescriptor);
        return kotlinTypeL != null && InlineClassesUtilsKt.h(kotlinTypeL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(CallableMemberDescriptor callableMemberDescriptor, Member member, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ReceiverParameterDescriptor receiverParameterDescriptorC0 = callableMemberDescriptor.c0();
        KotlinType type = receiverParameterDescriptorC0 != null ? receiverParameterDescriptorC0.getType() : null;
        if (type != null) {
            arrayList.add(type);
        } else if (callableMemberDescriptor instanceof ConstructorDescriptor) {
            ClassDescriptor classDescriptorG = ((ConstructorDescriptor) callableMemberDescriptor).G();
            Intrinsics.i(classDescriptorG, "getConstructedClass(...)");
            if (classDescriptorG.u()) {
                DeclarationDescriptor declarationDescriptorB = classDescriptorG.b();
                Intrinsics.h(declarationDescriptorB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                arrayList.add(((ClassDescriptor) declarationDescriptorB).p());
            }
        } else {
            DeclarationDescriptor declarationDescriptorB2 = callableMemberDescriptor.b();
            Intrinsics.i(declarationDescriptorB2, "getContainingDeclaration(...)");
            if ((declarationDescriptorB2 instanceof ClassDescriptor) && ((Boolean) function1.invoke(declarationDescriptorB2)).booleanValue()) {
                if (member == null || !a(member)) {
                    arrayList.add(((ClassDescriptor) declarationDescriptorB2).p());
                } else {
                    SimpleType simpleTypeP = ((ClassDescriptor) declarationDescriptorB2).p();
                    Intrinsics.i(simpleTypeP, "getDefaultType(...)");
                    arrayList.add(TypeUtilsKt.B(simpleTypeP));
                }
            }
        }
        List listG = callableMemberDescriptor.g();
        Intrinsics.i(listG, "getValueParameters(...)");
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it.next()).getType());
        }
        return arrayList;
    }

    public static final Class s(DeclarationDescriptor declarationDescriptor) {
        if (!(declarationDescriptor instanceof ClassDescriptor) || !InlineClassesUtilsKt.b(declarationDescriptor)) {
            return null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
        Class clsQ = UtilKt.q(classDescriptor);
        if (clsQ != null) {
            return clsQ;
        }
        throw new KotlinReflectionInternalError("Class object for the class " + classDescriptor.getName() + " cannot be found (classId=" + DescriptorUtilsKt.n((ClassifierDescriptor) declarationDescriptor) + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class t(KotlinType kotlinType) {
        Class clsS = s(kotlinType.H0().c());
        if (clsS == null) {
            return null;
        }
        if (!TypeUtils.l(kotlinType)) {
            return clsS;
        }
        KotlinType kotlinTypeK = InlineClassesUtilsKt.k(kotlinType);
        if (kotlinTypeK == null || TypeUtils.l(kotlinTypeK) || KotlinBuiltIns.s0(kotlinTypeK)) {
            return null;
        }
        return clsS;
    }

    public static final String u(ClassifierDescriptor classifierDescriptor) {
        Intrinsics.j(classifierDescriptor, "<this>");
        ClassId classIdN = DescriptorUtilsKt.n(classifierDescriptor);
        Intrinsics.g(classIdN);
        return ClassMapperLite.b(classIdN.b());
    }
}
