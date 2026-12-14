package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAbstractSignatureParts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSignatureParts.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/AbstractSignatureParts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n1#2:235\n1#2:258\n1#2:281\n774#3:236\n865#3,2:237\n1734#3,3:239\n1755#3,3:242\n1755#3,3:245\n1611#3,9:248\n1863#3:257\n1864#3:259\n1620#3:260\n1734#3,3:261\n1557#3:264\n1628#3,3:265\n1755#3,3:268\n1611#3,9:271\n1863#3:280\n1864#3:282\n1620#3:283\n1863#3,2:284\n3436#3,7:286\n*S KotlinDebug\n*F\n+ 1 AbstractSignatureParts.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/AbstractSignatureParts\n*L\n162#1:258\n188#1:281\n90#1:236\n90#1:237,2\n159#1:239,3\n161#1:242,3\n162#1:245,3\n162#1:248,9\n162#1:257\n162#1:259\n162#1:260\n165#1:261,3\n175#1:264\n175#1:265,3\n183#1:268,3\n188#1:271,9\n188#1:280\n188#1:282\n188#1:283\n201#1:284,2\n215#1:286,7\n*E\n"})
public abstract class AbstractSignatureParts<TAnnotation> {

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KotlinTypeMarker f50542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final JavaTypeQualifiersByElementType f50543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TypeParameterMarker f50544c;

        public a(KotlinTypeMarker kotlinTypeMarker, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, TypeParameterMarker typeParameterMarker) {
            this.f50542a = kotlinTypeMarker;
            this.f50543b = javaTypeQualifiersByElementType;
            this.f50544c = typeParameterMarker;
        }

        public final JavaTypeQualifiersByElementType a() {
            return this.f50543b;
        }

        public final KotlinTypeMarker b() {
            return this.f50542a;
        }

        public final TypeParameterMarker c() {
            return this.f50544c;
        }
    }

    private final NullabilityQualifierWithMigrationStatus G(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2) {
        if (nullabilityQualifierWithMigrationStatus == null) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (nullabilityQualifierWithMigrationStatus2 == null) {
            return nullabilityQualifierWithMigrationStatus;
        }
        if (nullabilityQualifierWithMigrationStatus.d() && !nullabilityQualifierWithMigrationStatus2.d()) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (nullabilityQualifierWithMigrationStatus.d() || !nullabilityQualifierWithMigrationStatus2.d()) {
            return (nullabilityQualifierWithMigrationStatus.c().compareTo(nullabilityQualifierWithMigrationStatus2.c()) >= 0 && nullabilityQualifierWithMigrationStatus.c().compareTo(nullabilityQualifierWithMigrationStatus2.c()) > 0) ? nullabilityQualifierWithMigrationStatus : nullabilityQualifierWithMigrationStatus2;
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    private final List H(KotlinTypeMarker kotlinTypeMarker) {
        return j(new a(kotlinTypeMarker, f(kotlinTypeMarker, r()), null), new c(this, A()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable I(AbstractSignatureParts this$0, TypeSystemContext this_with, a it) {
        KotlinTypeMarker kotlinTypeMarkerB;
        TypeConstructorMarker typeConstructorMarkerG;
        List listZ0;
        a aVar;
        KotlinTypeMarker kotlinTypeMarkerB2;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(this_with, "$this_with");
        Intrinsics.j(it, "it");
        if ((this$0.z() && (kotlinTypeMarkerB2 = it.b()) != null && this_with.p(kotlinTypeMarkerB2)) || (kotlinTypeMarkerB = it.b()) == null || (typeConstructorMarkerG = this_with.G(kotlinTypeMarkerB)) == null || (listZ0 = this_with.z0(typeConstructorMarkerG)) == null) {
            return null;
        }
        List list = listZ0;
        List listE0 = this_with.e0(it.b());
        Iterator it2 = list.iterator();
        Iterator it3 = listE0.iterator();
        ArrayList arrayList = new ArrayList(Math.min(kotlin.collections.g.v(list, 10), kotlin.collections.g.v(listE0, 10)));
        while (it2.hasNext() && it3.hasNext()) {
            Object next = it2.next();
            TypeArgumentMarker typeArgumentMarker = (TypeArgumentMarker) it3.next();
            TypeParameterMarker typeParameterMarker = (TypeParameterMarker) next;
            if (this_with.o(typeArgumentMarker)) {
                aVar = new a(null, it.a(), typeParameterMarker);
            } else {
                KotlinTypeMarker kotlinTypeMarkerT = this_with.T(typeArgumentMarker);
                aVar = new a(kotlinTypeMarkerT, this$0.f(kotlinTypeMarkerT, it.a()), typeParameterMarker);
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JavaTypeQualifiers e(TypeEnhancementInfo typeEnhancementInfo, JavaTypeQualifiers[] computedResult, int i7) {
        Map mapA;
        JavaTypeQualifiers javaTypeQualifiers;
        Intrinsics.j(computedResult, "$computedResult");
        if (typeEnhancementInfo == null || (mapA = typeEnhancementInfo.a()) == null || (javaTypeQualifiers = (JavaTypeQualifiers) mapA.get(Integer.valueOf(i7))) == null) {
            return (i7 < 0 || i7 >= computedResult.length) ? JavaTypeQualifiers.f50551e.a() : computedResult[i7];
        }
        return javaTypeQualifiers;
    }

    private final JavaTypeQualifiersByElementType f(KotlinTypeMarker kotlinTypeMarker, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType) {
        return m().d(javaTypeQualifiersByElementType, n(kotlinTypeMarker));
    }

    private final JavaTypeQualifiers g(KotlinTypeMarker kotlinTypeMarker) {
        NullabilityQualifier nullabilityQualifierY;
        NullabilityQualifier nullabilityQualifierY2 = y(kotlinTypeMarker);
        MutabilityQualifier mutabilityQualifier = null;
        if (nullabilityQualifierY2 == null) {
            KotlinTypeMarker kotlinTypeMarkerV = v(kotlinTypeMarker);
            nullabilityQualifierY = kotlinTypeMarkerV != null ? y(kotlinTypeMarkerV) : null;
        } else {
            nullabilityQualifierY = nullabilityQualifierY2;
        }
        TypeSystemContext typeSystemContextA = A();
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f49643a;
        if (javaToKotlinClassMap.l(x(typeSystemContextA.Q(kotlinTypeMarker)))) {
            mutabilityQualifier = MutabilityQualifier.READ_ONLY;
        } else if (javaToKotlinClassMap.k(x(typeSystemContextA.q(kotlinTypeMarker)))) {
            mutabilityQualifier = MutabilityQualifier.MUTABLE;
        }
        return new JavaTypeQualifiers(nullabilityQualifierY, mutabilityQualifier, A().I(kotlinTypeMarker) || F(kotlinTypeMarker), nullabilityQualifierY != nullabilityQualifierY2);
    }

    private final JavaTypeQualifiers h(a aVar) {
        List listK;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusO;
        KotlinTypeMarker kotlinTypeMarkerB;
        TypeConstructorMarker typeConstructorMarkerG;
        if (aVar.b() == null) {
            TypeSystemContext typeSystemContextA = A();
            TypeParameterMarker typeParameterMarkerC = aVar.c();
            if ((typeParameterMarkerC != null ? typeSystemContextA.c0(typeParameterMarkerC) : null) == TypeVariance.IN) {
                return JavaTypeQualifiers.f50551e.a();
            }
        }
        boolean z6 = false;
        boolean z7 = aVar.c() == null;
        KotlinTypeMarker kotlinTypeMarkerB2 = aVar.b();
        if (kotlinTypeMarkerB2 == null || (listK = n(kotlinTypeMarkerB2)) == null) {
            listK = kotlin.collections.f.k();
        }
        TypeSystemContext typeSystemContextA2 = A();
        KotlinTypeMarker kotlinTypeMarkerB3 = aVar.b();
        TypeParameterMarker typeParameterMarkerA0 = (kotlinTypeMarkerB3 == null || (typeConstructorMarkerG = typeSystemContextA2.G(kotlinTypeMarkerB3)) == null) ? null : typeSystemContextA2.a0(typeConstructorMarkerG);
        boolean z8 = q() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
        if (z7) {
            if (z8 || !u() || (kotlinTypeMarkerB = aVar.b()) == null || !B(kotlinTypeMarkerB)) {
                listK = CollectionsKt___CollectionsKt.y0(p(), listK);
            } else {
                Iterable iterableP = p();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterableP) {
                    if (!m().o(obj)) {
                        arrayList.add(obj);
                    }
                }
                listK = CollectionsKt___CollectionsKt.A0(arrayList, listK);
            }
        }
        MutabilityQualifier mutabilityQualifierG = m().g(listK);
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusH = m().h(listK, new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.a(this, aVar));
        if (nullabilityQualifierWithMigrationStatusH != null) {
            NullabilityQualifier nullabilityQualifierC = nullabilityQualifierWithMigrationStatusH.c();
            if (nullabilityQualifierWithMigrationStatusH.c() == NullabilityQualifier.NOT_NULL && typeParameterMarkerA0 != null) {
                z6 = true;
            }
            return new JavaTypeQualifiers(nullabilityQualifierC, mutabilityQualifierG, z6, nullabilityQualifierWithMigrationStatusH.d());
        }
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityTypeQ = (z7 || z8) ? q() : AnnotationQualifierApplicabilityType.TYPE_USE;
        JavaTypeQualifiersByElementType javaTypeQualifiersByElementTypeA = aVar.a();
        JavaDefaultQualifiers javaDefaultQualifiersA = javaTypeQualifiersByElementTypeA != null ? javaTypeQualifiersByElementTypeA.a(annotationQualifierApplicabilityTypeQ) : null;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusO2 = typeParameterMarkerA0 != null ? o(typeParameterMarkerA0) : null;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusT = t(nullabilityQualifierWithMigrationStatusO2, javaDefaultQualifiersA);
        boolean z9 = (nullabilityQualifierWithMigrationStatusO2 != null ? nullabilityQualifierWithMigrationStatusO2.c() : null) == NullabilityQualifier.NOT_NULL || !(typeParameterMarkerA0 == null || javaDefaultQualifiersA == null || !javaDefaultQualifiersA.c());
        TypeParameterMarker typeParameterMarkerC2 = aVar.c();
        if (typeParameterMarkerC2 == null || (nullabilityQualifierWithMigrationStatusO = o(typeParameterMarkerC2)) == null) {
            nullabilityQualifierWithMigrationStatusO = null;
        } else if (nullabilityQualifierWithMigrationStatusO.c() == NullabilityQualifier.NULLABLE) {
            nullabilityQualifierWithMigrationStatusO = NullabilityQualifierWithMigrationStatus.b(nullabilityQualifierWithMigrationStatusO, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null);
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusG = G(nullabilityQualifierWithMigrationStatusO, nullabilityQualifierWithMigrationStatusT);
        NullabilityQualifier nullabilityQualifierC2 = nullabilityQualifierWithMigrationStatusG != null ? nullabilityQualifierWithMigrationStatusG.c() : null;
        if (nullabilityQualifierWithMigrationStatusG != null && nullabilityQualifierWithMigrationStatusG.d()) {
            z6 = true;
        }
        return new JavaTypeQualifiers(nullabilityQualifierC2, mutabilityQualifierG, z9, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(AbstractSignatureParts this$0, a this_extractQualifiersFromAnnotations, Object extractNullability) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(this_extractQualifiersFromAnnotations, "$this_extractQualifiersFromAnnotations");
        Intrinsics.j(extractNullability, "$this$extractNullability");
        return this$0.l(extractNullability, this_extractQualifiersFromAnnotations.b());
    }

    private final List j(Object obj, Function1 function1) {
        ArrayList arrayList = new ArrayList(1);
        k(obj, arrayList, function1);
        return arrayList;
    }

    private final void k(Object obj, List list, Function1 function1) {
        list.add(obj);
        Iterable iterable = (Iterable) function1.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                k(it.next(), list, function1);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[LOOP:3: B:46:0x00b3->B:72:?, LOOP_END, SYNTHETIC] */
    private final NullabilityQualifierWithMigrationStatus o(TypeParameterMarker typeParameterMarker) {
        List arrayList;
        List list;
        Iterator it;
        NullabilityQualifier nullabilityQualifier;
        boolean z6;
        TypeSystemContext typeSystemContextA = A();
        if (!E(typeParameterMarker)) {
            return null;
        }
        List listA = typeSystemContextA.A(typeParameterMarker);
        List list2 = listA;
        boolean z7 = list2 instanceof Collection;
        if (!z7 || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!typeSystemContextA.s((KotlinTypeMarker) it2.next())) {
                    if (!z7 || !list2.isEmpty()) {
                        Iterator it3 = list2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (y((KotlinTypeMarker) it3.next()) != null) {
                                    arrayList = listA;
                                }
                            }
                            list = arrayList;
                            if ((list instanceof Collection) && list.isEmpty()) {
                                nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                break;
                            }
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                    break;
                                }
                                if (!typeSystemContextA.k0((KotlinTypeMarker) it.next())) {
                                    nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                    break;
                                }
                            }
                            if (arrayList != listA) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            return new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, z6);
                        }
                    }
                    if (!z7 || !list2.isEmpty()) {
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            if (v((KotlinTypeMarker) it4.next()) != null) {
                                arrayList = new ArrayList();
                                Iterator it5 = list2.iterator();
                                while (it5.hasNext()) {
                                    KotlinTypeMarker kotlinTypeMarkerV = v((KotlinTypeMarker) it5.next());
                                    if (kotlinTypeMarkerV != null) {
                                        arrayList.add(kotlinTypeMarkerV);
                                    }
                                }
                                list = arrayList;
                                if (list instanceof Collection) {
                                    it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                            break;
                                        }
                                        if (!typeSystemContextA.k0((KotlinTypeMarker) it.next())) {
                                            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                            break;
                                        }
                                    }
                                } else {
                                    it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                            break;
                                        }
                                        if (!typeSystemContextA.k0((KotlinTypeMarker) it.next())) {
                                            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                            break;
                                        }
                                    }
                                }
                                if (arrayList != listA) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                return new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, z6);
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        return null;
    }

    private final NullabilityQualifier y(KotlinTypeMarker kotlinTypeMarker) {
        TypeSystemContext typeSystemContextA = A();
        if (typeSystemContextA.r(typeSystemContextA.Q(kotlinTypeMarker))) {
            return NullabilityQualifier.NULLABLE;
        }
        if (typeSystemContextA.r(typeSystemContextA.q(kotlinTypeMarker))) {
            return null;
        }
        return NullabilityQualifier.NOT_NULL;
    }

    public abstract TypeSystemContext A();

    public abstract boolean B(KotlinTypeMarker kotlinTypeMarker);

    public abstract boolean C();

    public abstract boolean D(KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2);

    public abstract boolean E(TypeParameterMarker typeParameterMarker);

    public boolean F(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.j(kotlinTypeMarker, "<this>");
        return false;
    }

    public final Function1 d(KotlinTypeMarker kotlinTypeMarker, Iterable overrides, TypeEnhancementInfo typeEnhancementInfo, boolean z6) {
        int size;
        KotlinTypeMarker kotlinTypeMarkerB;
        Intrinsics.j(kotlinTypeMarker, "<this>");
        Intrinsics.j(overrides, "overrides");
        List listH = H(kotlinTypeMarker);
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(overrides, 10));
        Iterator it = overrides.iterator();
        while (it.hasNext()) {
            arrayList.add(H((KotlinTypeMarker) it.next()));
        }
        if (w()) {
            size = 1;
        } else {
            if (C() && (!(overrides instanceof Collection) || !((Collection) overrides).isEmpty())) {
                Iterator it2 = overrides.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!D(kotlinTypeMarker, (KotlinTypeMarker) it2.next())) {
                            size = 1;
                        }
                    }
                }
            }
            size = listH.size();
        }
        JavaTypeQualifiers[] javaTypeQualifiersArr = new JavaTypeQualifiers[size];
        int i7 = 0;
        while (i7 < size) {
            JavaTypeQualifiers javaTypeQualifiersH = h((a) listH.get(i7));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                a aVar = (a) CollectionsKt___CollectionsKt.j0((List) it3.next(), i7);
                JavaTypeQualifiers javaTypeQualifiersG = (aVar == null || (kotlinTypeMarkerB = aVar.b()) == null) ? null : g(kotlinTypeMarkerB);
                if (javaTypeQualifiersG != null) {
                    arrayList2.add(javaTypeQualifiersG);
                }
            }
            javaTypeQualifiersArr[i7] = TypeEnhancementUtilsKt.a(javaTypeQualifiersH, arrayList2, i7 == 0 && C(), i7 == 0 && s(), z6);
            i7++;
        }
        return new b(typeEnhancementInfo, javaTypeQualifiersArr);
    }

    public abstract boolean l(Object obj, KotlinTypeMarker kotlinTypeMarker);

    public abstract AbstractAnnotationTypeQualifierResolver m();

    public abstract Iterable n(KotlinTypeMarker kotlinTypeMarker);

    public abstract Iterable p();

    public abstract AnnotationQualifierApplicabilityType q();

    public abstract JavaTypeQualifiersByElementType r();

    public abstract boolean s();

    protected abstract NullabilityQualifierWithMigrationStatus t(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, JavaDefaultQualifiers javaDefaultQualifiers);

    public abstract boolean u();

    public abstract KotlinTypeMarker v(KotlinTypeMarker kotlinTypeMarker);

    public boolean w() {
        return false;
    }

    public abstract FqNameUnsafe x(KotlinTypeMarker kotlinTypeMarker);

    public abstract boolean z();
}
