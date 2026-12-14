package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\ntypeParameterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeParameterUtils.kt\norg/jetbrains/kotlin/descriptors/TypeParameterUtilsKt\n+ 2 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n15#2,2:101\n1557#3:103\n1628#3,3:104\n*S KotlinDebug\n*F\n+ 1 typeParameterUtils.kt\norg/jetbrains/kotlin/descriptors/TypeParameterUtilsKt\n*L\n37#1:101,2\n42#1:103\n42#1:104,3\n*E\n"})
public final class TypeParameterUtilsKt {
    public static final PossiblyInnerType d(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        return e(kotlinType, classifierDescriptorC instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorC : null, 0);
    }

    private static final PossiblyInnerType e(KotlinType kotlinType, ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, int i7) {
        if (classifierDescriptorWithTypeParameters == null || ErrorUtils.m(classifierDescriptorWithTypeParameters)) {
            return null;
        }
        int size = classifierDescriptorWithTypeParameters.q().size() + i7;
        if (classifierDescriptorWithTypeParameters.u()) {
            List listSubList = kotlinType.F0().subList(i7, size);
            DeclarationDescriptor declarationDescriptorB = classifierDescriptorWithTypeParameters.b();
            return new PossiblyInnerType(classifierDescriptorWithTypeParameters, listSubList, e(kotlinType, declarationDescriptorB instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) declarationDescriptorB : null, size));
        }
        if (size != kotlinType.F0().size()) {
            DescriptorUtils.E(classifierDescriptorWithTypeParameters);
        }
        return new PossiblyInnerType(classifierDescriptorWithTypeParameters, kotlinType.F0().subList(i7, kotlinType.F0().size()), null);
    }

    private static final a f(TypeParameterDescriptor typeParameterDescriptor, DeclarationDescriptor declarationDescriptor, int i7) {
        return new a(typeParameterDescriptor, declarationDescriptor, i7);
    }

    public static final List g(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters) {
        List listK;
        Object next;
        TypeConstructor typeConstructorK;
        Intrinsics.j(classifierDescriptorWithTypeParameters, "<this>");
        List listQ = classifierDescriptorWithTypeParameters.q();
        Intrinsics.i(listQ, "getDeclaredTypeParameters(...)");
        if (!classifierDescriptorWithTypeParameters.u() && !(classifierDescriptorWithTypeParameters.b() instanceof CallableDescriptor)) {
            return listQ;
        }
        List listH = SequencesKt___SequencesKt.H(SequencesKt___SequencesKt.t(SequencesKt___SequencesKt.o(SequencesKt___SequencesKt.F(DescriptorUtilsKt.u(classifierDescriptorWithTypeParameters), i.f49825b), j.f50046b), k.f50051b));
        Iterator f52632a = DescriptorUtilsKt.u(classifierDescriptorWithTypeParameters).getF52632a();
        do {
            listK = null;
            if (!f52632a.hasNext()) {
                next = null;
                break;
            }
            next = f52632a.next();
        } while (!(next instanceof ClassDescriptor));
        ClassDescriptor classDescriptor = (ClassDescriptor) next;
        if (classDescriptor != null && (typeConstructorK = classDescriptor.k()) != null) {
            listK = typeConstructorK.getParameters();
        }
        if (listK == null) {
            listK = kotlin.collections.f.k();
        }
        if (listH.isEmpty() && listK.isEmpty()) {
            List listQ2 = classifierDescriptorWithTypeParameters.q();
            Intrinsics.i(listQ2, "getDeclaredTypeParameters(...)");
            return listQ2;
        }
        List<TypeParameterDescriptor> listA0 = CollectionsKt___CollectionsKt.A0(listH, listK);
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listA0, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : listA0) {
            Intrinsics.g(typeParameterDescriptor);
            arrayList.add(f(typeParameterDescriptor, classifierDescriptorWithTypeParameters, listQ.size()));
        }
        return CollectionsKt___CollectionsKt.A0(listQ, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(DeclarationDescriptor it) {
        Intrinsics.j(it, "it");
        return it instanceof CallableDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(DeclarationDescriptor it) {
        Intrinsics.j(it, "it");
        return !(it instanceof ConstructorDescriptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Sequence j(DeclarationDescriptor it) {
        Intrinsics.j(it, "it");
        List typeParameters = ((CallableDescriptor) it).getTypeParameters();
        Intrinsics.i(typeParameters, "getTypeParameters(...)");
        return CollectionsKt___CollectionsKt.W(typeParameters);
    }
}
