package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\ntypeEnhancementUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeEnhancementUtils.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/TypeEnhancementUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1#2:62\n1#2:73\n1#2:86\n1#2:99\n1611#3,9:63\n1863#3:72\n1864#3:74\n1620#3:75\n1611#3,9:76\n1863#3:85\n1864#3:87\n1620#3:88\n1611#3,9:89\n1863#3:98\n1864#3:100\n1620#3:101\n1755#3,3:102\n*S KotlinDebug\n*F\n+ 1 typeEnhancementUtils.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/TypeEnhancementUtilsKt\n*L\n41#1:73\n43#1:86\n45#1:99\n41#1:63,9\n41#1:72\n41#1:74\n41#1:75\n43#1:76,9\n43#1:85\n43#1:87\n43#1:88\n45#1:89,9\n45#1:98\n45#1:100\n45#1:101\n54#1:102,3\n*E\n"})
public final class TypeEnhancementUtilsKt {
    public static final JavaTypeQualifiers a(JavaTypeQualifiers javaTypeQualifiers, Collection superQualifiers, boolean z6, boolean z7, boolean z8) {
        NullabilityQualifier nullabilityQualifierE;
        boolean z9;
        Intrinsics.j(javaTypeQualifiers, "<this>");
        Intrinsics.j(superQualifiers, "superQualifiers");
        Collection collection = superQualifiers;
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            NullabilityQualifier nullabilityQualifierB = b((JavaTypeQualifiers) it.next());
            if (nullabilityQualifierB != null) {
                arrayList.add(nullabilityQualifierB);
            }
        }
        NullabilityQualifier nullabilityQualifierE2 = e(CollectionsKt___CollectionsKt.W0(arrayList), b(javaTypeQualifiers), z6);
        if (nullabilityQualifierE2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                NullabilityQualifier nullabilityQualifierD = ((JavaTypeQualifiers) it2.next()).d();
                if (nullabilityQualifierD != null) {
                    arrayList2.add(nullabilityQualifierD);
                }
            }
            nullabilityQualifierE = e(CollectionsKt___CollectionsKt.W0(arrayList2), javaTypeQualifiers.d(), z6);
        } else {
            nullabilityQualifierE = nullabilityQualifierE2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = collection.iterator();
        while (it3.hasNext()) {
            MutabilityQualifier mutabilityQualifierC = ((JavaTypeQualifiers) it3.next()).c();
            if (mutabilityQualifierC != null) {
                arrayList3.add(mutabilityQualifierC);
            }
        }
        MutabilityQualifier mutabilityQualifier = (MutabilityQualifier) d(CollectionsKt___CollectionsKt.W0(arrayList3), MutabilityQualifier.MUTABLE, MutabilityQualifier.READ_ONLY, javaTypeQualifiers.c(), z6);
        NullabilityQualifier nullabilityQualifier = null;
        if (nullabilityQualifierE != null && !z8 && (!z7 || nullabilityQualifierE != NullabilityQualifier.NULLABLE)) {
            nullabilityQualifier = nullabilityQualifierE;
        }
        boolean z10 = false;
        if (nullabilityQualifier != NullabilityQualifier.NOT_NULL) {
            z9 = false;
        } else {
            if (!javaTypeQualifiers.b()) {
                if (!collection.isEmpty()) {
                    Iterator it4 = collection.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (((JavaTypeQualifiers) it4.next()).b()) {
                            }
                        }
                    }
                }
                z9 = false;
            }
            z9 = true;
        }
        if (nullabilityQualifier != null && nullabilityQualifierE2 != nullabilityQualifierE) {
            z10 = true;
        }
        return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, z9, z10);
    }

    private static final NullabilityQualifier b(JavaTypeQualifiers javaTypeQualifiers) {
        if (javaTypeQualifiers.e()) {
            return null;
        }
        return javaTypeQualifiers.d();
    }

    public static final boolean c(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker type) {
        Intrinsics.j(typeSystemCommonBackendContext, "<this>");
        Intrinsics.j(type, "type");
        FqName ENHANCED_NULLABILITY_ANNOTATION = JvmAnnotationNames.f50225v;
        Intrinsics.i(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return typeSystemCommonBackendContext.S(type, ENHANCED_NULLABILITY_ANNOTATION);
    }

    private static final Object d(Set set, Object obj, Object obj2, Object obj3, boolean z6) {
        Set setW0;
        Object obj4;
        if (!z6) {
            if (obj3 != null && (setW0 = CollectionsKt___CollectionsKt.W0(kotlin.collections.y.l(set, obj3))) != null) {
                set = setW0;
            }
            return CollectionsKt___CollectionsKt.F0(set);
        }
        if (set.contains(obj)) {
            obj4 = obj;
        } else {
            obj4 = set.contains(obj2) ? obj2 : null;
        }
        if (Intrinsics.e(obj4, obj) && Intrinsics.e(obj3, obj2)) {
            return null;
        }
        return obj3 == null ? obj4 : obj3;
    }

    private static final NullabilityQualifier e(Set set, NullabilityQualifier nullabilityQualifier, boolean z6) {
        NullabilityQualifier nullabilityQualifier2 = NullabilityQualifier.FORCE_FLEXIBILITY;
        return nullabilityQualifier == nullabilityQualifier2 ? nullabilityQualifier2 : (NullabilityQualifier) d(set, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, nullabilityQualifier, z6);
    }
}
