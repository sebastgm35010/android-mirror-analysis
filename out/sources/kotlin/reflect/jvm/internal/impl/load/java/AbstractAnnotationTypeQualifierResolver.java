package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAbstractAnnotationTypeQualifierResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractAnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AbstractAnnotationTypeQualifierResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,214:1\n1#2:215\n1#2:221\n1#2:226\n1#2:248\n1755#3,3:216\n295#3,2:222\n1619#3:224\n1863#3:225\n1864#3:227\n1620#3:228\n1755#3,3:229\n1797#3,3:232\n1797#3,3:235\n1611#3,9:238\n1863#3:247\n1864#3:249\n1620#3:250\n72#4,2:219\n381#5,7:251\n*S KotlinDebug\n*F\n+ 1 AbstractAnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AbstractAnnotationTypeQualifierResolver\n*L\n40#1:221\n81#1:226\n162#1:248\n30#1:216,3\n79#1:222,2\n81#1:224\n81#1:225\n81#1:227\n81#1:228\n88#1:229,3\n124#1:232,3\n136#1:235,3\n162#1:238,9\n162#1:247\n162#1:249\n162#1:250\n40#1:219,2\n209#1:251,7\n*E\n"})
public abstract class AbstractAnnotationTypeQualifierResolver<TAnnotation> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f50136c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f50137d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JavaTypeEnhancementState f50138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f50139b;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType : AnnotationQualifierApplicabilityType.values()) {
            String strG = annotationQualifierApplicabilityType.g();
            if (linkedHashMap.get(strG) == null) {
                linkedHashMap.put(strG, annotationQualifierApplicabilityType);
            }
        }
        f50137d = linkedHashMap;
    }

    public AbstractAnnotationTypeQualifierResolver(JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics.j(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f50138a = javaTypeEnhancementState;
        this.f50139b = new ConcurrentHashMap();
    }

    private final Set b(Set set) {
        return set.contains(AnnotationQualifierApplicabilityType.TYPE_USE) ? y.k(y.j(ArraysKt___ArraysKt.L0(AnnotationQualifierApplicabilityType.values()), AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS), set) : set;
    }

    private final JavaDefaultQualifiers e(Object obj) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusI;
        JavaDefaultQualifiers javaDefaultQualifiersT = t(obj);
        if (javaDefaultQualifiersT != null) {
            return javaDefaultQualifiersT;
        }
        Pair pairV = v(obj);
        if (pairV == null) {
            return null;
        }
        Object obj2 = pairV.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        Set set = (Set) pairV.getSecond();
        ReportLevel reportLevelS = s(obj);
        if (reportLevelS == null) {
            reportLevelS = r(obj2);
        }
        if (reportLevelS.k() || (nullabilityQualifierWithMigrationStatusI = i(obj2, kotlin.reflect.jvm.internal.impl.load.java.a.f50271b)) == null) {
            return null;
        }
        return new JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus.b(nullabilityQualifierWithMigrationStatusI, null, reportLevelS.l(), 1, null), set, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Object extractNullability) {
        Intrinsics.j(extractNullability, "$this$extractNullability");
        return false;
    }

    private final NullabilityQualifierWithMigrationStatus i(Object obj, Function1 function1) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusP;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusP2 = p(obj, ((Boolean) function1.invoke(obj)).booleanValue());
        if (nullabilityQualifierWithMigrationStatusP2 != null) {
            return nullabilityQualifierWithMigrationStatusP2;
        }
        Object objU = u(obj);
        if (objU == null) {
            return null;
        }
        ReportLevel reportLevelR = r(obj);
        if (reportLevelR.k() || (nullabilityQualifierWithMigrationStatusP = p(objU, ((Boolean) function1.invoke(objU)).booleanValue())) == null) {
            return null;
        }
        return NullabilityQualifierWithMigrationStatus.b(nullabilityQualifierWithMigrationStatusP, null, reportLevelR.l(), 1, null);
    }

    private final Object j(Object obj, FqName fqName) {
        for (Object obj2 : m(obj)) {
            if (Intrinsics.e(k(obj2), fqName)) {
                return obj2;
            }
        }
        return null;
    }

    private final boolean n(Object obj, FqName fqName) {
        Iterable iterableM = m(obj);
        if ((iterableM instanceof Collection) && ((Collection) iterableM).isEmpty()) {
            return false;
        }
        Iterator it = iterableM.iterator();
        while (it.hasNext()) {
            if (Intrinsics.e(k(it.next()), fqName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        if (r6.equals("ALWAYS") != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ab, code lost:
    
        if (r6.equals("NEVER") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b4, code lost:
    
        if (r6.equals("MAYBE") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b7, code lost:
    
        r6 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus p(java.lang.Object r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver.p(java.lang.Object, boolean):kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus");
    }

    private final ReportLevel q(Object obj) {
        FqName fqNameK = k(obj);
        return (fqNameK == null || !AnnotationQualifiersFqNamesKt.c().containsKey(fqNameK)) ? r(obj) : (ReportLevel) this.f50138a.c().invoke(fqNameK);
    }

    private final ReportLevel r(Object obj) {
        ReportLevel reportLevelS = s(obj);
        return reportLevelS != null ? reportLevelS : this.f50138a.d().c();
    }

    private final ReportLevel s(Object obj) {
        Iterable iterableC;
        String str;
        ReportLevel reportLevel = (ReportLevel) this.f50138a.d().e().get(k(obj));
        if (reportLevel != null) {
            return reportLevel;
        }
        Object objJ = j(obj, AnnotationQualifiersFqNamesKt.d());
        if (objJ == null || (iterableC = c(objJ, false)) == null || (str = (String) CollectionsKt___CollectionsKt.h0(iterableC)) == null) {
            return null;
        }
        ReportLevel reportLevelD = this.f50138a.d().d();
        if (reportLevelD != null) {
            return reportLevelD;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return ReportLevel.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return ReportLevel.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return ReportLevel.WARN;
        }
        return null;
    }

    private final JavaDefaultQualifiers t(Object obj) {
        JavaDefaultQualifiers javaDefaultQualifiers;
        if (this.f50138a.b() || (javaDefaultQualifiers = (JavaDefaultQualifiers) AnnotationQualifiersFqNamesKt.a().get(k(obj))) == null) {
            return null;
        }
        ReportLevel reportLevelQ = q(obj);
        if (reportLevelQ == ReportLevel.IGNORE) {
            reportLevelQ = null;
        }
        if (reportLevelQ == null) {
            return null;
        }
        return JavaDefaultQualifiers.b(javaDefaultQualifiers, NullabilityQualifierWithMigrationStatus.b(javaDefaultQualifiers.d(), null, reportLevelQ.l(), 1, null), null, false, 6, null);
    }

    private final Pair v(Object obj) {
        Object objJ;
        Object next;
        if (this.f50138a.d().f() || (objJ = j(obj, AnnotationQualifiersFqNamesKt.e())) == null) {
            return null;
        }
        Iterator it = m(obj).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (u(next) == null);
        if (next == null) {
            return null;
        }
        Iterable iterableC = c(objJ, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = iterableC.iterator();
        while (it2.hasNext()) {
            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = (AnnotationQualifierApplicabilityType) f50137d.get((String) it2.next());
            if (annotationQualifierApplicabilityType != null) {
                linkedHashSet.add(annotationQualifierApplicabilityType);
            }
        }
        return new Pair(next, b(linkedHashSet));
    }

    protected abstract Iterable c(Object obj, boolean z6);

    public final JavaTypeQualifiersByElementType d(JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, Iterable annotations) {
        EnumMap enumMapB;
        Intrinsics.j(annotations, "annotations");
        if (this.f50138a.b()) {
            return javaTypeQualifiersByElementType;
        }
        ArrayList<JavaDefaultQualifiers> arrayList = new ArrayList();
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            JavaDefaultQualifiers javaDefaultQualifiersE = e(it.next());
            if (javaDefaultQualifiersE != null) {
                arrayList.add(javaDefaultQualifiersE);
            }
        }
        if (arrayList.isEmpty()) {
            return javaTypeQualifiersByElementType;
        }
        EnumMap enumMap = (javaTypeQualifiersByElementType == null || (enumMapB = javaTypeQualifiersByElementType.b()) == null) ? new EnumMap(AnnotationQualifierApplicabilityType.class) : new EnumMap(enumMapB);
        boolean z6 = false;
        for (JavaDefaultQualifiers javaDefaultQualifiers : arrayList) {
            Iterator it2 = javaDefaultQualifiers.e().iterator();
            while (it2.hasNext()) {
                enumMap.put((AnnotationQualifierApplicabilityType) it2.next(), javaDefaultQualifiers);
                z6 = true;
            }
        }
        return !z6 ? javaTypeQualifiersByElementType : new JavaTypeQualifiersByElementType(enumMap);
    }

    public final MutabilityQualifier g(Iterable annotations) {
        MutabilityQualifier mutabilityQualifier;
        Intrinsics.j(annotations, "annotations");
        Iterator it = annotations.iterator();
        MutabilityQualifier mutabilityQualifier2 = null;
        while (it.hasNext()) {
            FqName fqNameK = k(it.next());
            if (JvmAnnotationNamesKt.q().contains(fqNameK)) {
                mutabilityQualifier = MutabilityQualifier.READ_ONLY;
            } else if (JvmAnnotationNamesKt.n().contains(fqNameK)) {
                mutabilityQualifier = MutabilityQualifier.MUTABLE;
            } else {
                continue;
            }
            if (mutabilityQualifier2 != null && mutabilityQualifier2 != mutabilityQualifier) {
                return null;
            }
            mutabilityQualifier2 = mutabilityQualifier;
        }
        return mutabilityQualifier2;
    }

    public final NullabilityQualifierWithMigrationStatus h(Iterable annotations, Function1 forceWarning) {
        Intrinsics.j(annotations, "annotations");
        Intrinsics.j(forceWarning, "forceWarning");
        Iterator it = annotations.iterator();
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = null;
        while (it.hasNext()) {
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusI = i(it.next(), forceWarning);
            if (nullabilityQualifierWithMigrationStatus != null) {
                if (nullabilityQualifierWithMigrationStatusI != null && !Intrinsics.e(nullabilityQualifierWithMigrationStatusI, nullabilityQualifierWithMigrationStatus) && (!nullabilityQualifierWithMigrationStatusI.d() || nullabilityQualifierWithMigrationStatus.d())) {
                    if (nullabilityQualifierWithMigrationStatusI.d() || !nullabilityQualifierWithMigrationStatus.d()) {
                        return null;
                    }
                }
            }
            nullabilityQualifierWithMigrationStatus = nullabilityQualifierWithMigrationStatusI;
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    protected abstract FqName k(Object obj);

    protected abstract Object l(Object obj);

    protected abstract Iterable m(Object obj);

    public final boolean o(Object annotation) {
        Intrinsics.j(annotation, "annotation");
        Object objJ = j(annotation, StandardNames.FqNames.H);
        if (objJ == null) {
            return false;
        }
        Iterable iterableC = c(objJ, false);
        if ((iterableC instanceof Collection) && ((Collection) iterableC).isEmpty()) {
            return false;
        }
        Iterator it = iterableC.iterator();
        while (it.hasNext()) {
            if (Intrinsics.e((String) it.next(), "TYPE")) {
                return true;
            }
        }
        return false;
    }

    public final Object u(Object annotation) {
        Object objU;
        Intrinsics.j(annotation, "annotation");
        if (this.f50138a.d().f()) {
            return null;
        }
        if (CollectionsKt___CollectionsKt.Y(AnnotationQualifiersFqNamesKt.b(), k(annotation)) || n(annotation, AnnotationQualifiersFqNamesKt.f())) {
            return annotation;
        }
        if (!n(annotation, AnnotationQualifiersFqNamesKt.g())) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f50139b;
        Object objL = l(annotation);
        Object obj = concurrentHashMap.get(objL);
        if (obj != null) {
            return obj;
        }
        Iterator it = m(annotation).iterator();
        do {
            if (!it.hasNext()) {
                objU = null;
                break;
            }
            objU = u(it.next());
        } while (objU == null);
        if (objU == null) {
            return null;
        }
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(objL, objU);
        return objPutIfAbsent == null ? objU : objPutIfAbsent;
    }
}
