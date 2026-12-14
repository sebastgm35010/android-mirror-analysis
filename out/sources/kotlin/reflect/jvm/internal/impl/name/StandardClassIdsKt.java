package kotlin.reflect.jvm.internal.impl.name;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.g;
import kotlin.collections.s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.d;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nStandardClassIds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIdsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1187#2,2:280\n1261#2,4:282\n*S KotlinDebug\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIdsKt\n*L\n278#1:280,2\n278#1:282,4\n*E\n"})
public final class StandardClassIdsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassId k(String str) {
        FqName fqNameB = StandardClassIds.f51431a.b();
        Name nameM = Name.m(str);
        Intrinsics.i(nameM, "identifier(...)");
        return new ClassId(fqNameB, nameM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassId l(String str) {
        FqName fqNameF = StandardClassIds.f51431a.f();
        Name nameM = Name.m(str);
        Intrinsics.i(nameM, "identifier(...)");
        return new ClassId(fqNameF, nameM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassId m(String str) {
        FqName fqNameC = StandardClassIds.f51431a.c();
        Name nameM = Name.m(str);
        Intrinsics.i(nameM, "identifier(...)");
        return new ClassId(fqNameC, nameM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassId n(String str) {
        FqName fqNameD = StandardClassIds.f51431a.d();
        Name nameM = Name.m(str);
        Intrinsics.i(nameM, "identifier(...)");
        return new ClassId(fqNameD, nameM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassId o(String str) {
        FqName fqNameE = StandardClassIds.f51431a.e();
        Name nameM = Name.m(str);
        Intrinsics.i(nameM, "identifier(...)");
        return new ClassId(fqNameE, nameM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map p(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(d.f(s.e(g.v(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Pair pairA = TuplesKt.a(entry.getValue(), entry.getKey());
            linkedHashMap.put(pairA.h(), pairA.i());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassId q(Name name) {
        StandardClassIds standardClassIds = StandardClassIds.f51431a;
        FqName fqNameF = standardClassIds.a().f();
        Name nameM = Name.m(name.k() + standardClassIds.a().h().k());
        Intrinsics.i(nameM, "identifier(...)");
        return new ClassId(fqNameF, nameM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassId r(String str) {
        FqName fqNameG = StandardClassIds.f51431a.g();
        Name nameM = Name.m(str);
        Intrinsics.i(nameM, "identifier(...)");
        return new ClassId(fqNameG, nameM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassId s(String str) {
        FqName fqNameH = StandardClassIds.f51431a.h();
        Name nameM = Name.m(str);
        Intrinsics.i(nameM, "identifier(...)");
        return new ClassId(fqNameH, nameM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassId t(ClassId classId) {
        FqName fqNameF = StandardClassIds.f51431a.f();
        Name nameM = Name.m('U' + classId.h().k());
        Intrinsics.i(nameM, "identifier(...)");
        return new ClassId(fqNameF, nameM);
    }
}
