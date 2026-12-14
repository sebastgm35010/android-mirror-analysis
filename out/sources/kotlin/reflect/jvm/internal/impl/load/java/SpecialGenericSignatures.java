package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.x;
import kotlin.collections.y;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nSpecialGenericSignatures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialGenericSignatures.kt\norg/jetbrains/kotlin/load/java/SpecialGenericSignatures\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,155:1\n1557#2:156\n1628#2,3:157\n1557#2:160\n1628#2,3:161\n1557#2:164\n1628#2,3:165\n1246#2,4:171\n1557#2:175\n1628#2,3:176\n1557#2:179\n1628#2,3:180\n1246#2,4:186\n1628#2,3:193\n1557#2:196\n1628#2,3:197\n1216#2,2:200\n1246#2,4:202\n13#3:168\n13#3:183\n477#4:169\n423#4:170\n477#4:184\n423#4:185\n153#5,3:190\n*S KotlinDebug\n*F\n+ 1 SpecialGenericSignatures.kt\norg/jetbrains/kotlin/load/java/SpecialGenericSignatures\n*L\n57#1:156\n57#1:157,3\n59#1:160\n59#1:161,3\n60#1:164\n60#1:165,3\n98#1:171,4\n104#1:175\n104#1:176,3\n105#1:179\n105#1:180,3\n129#1:186,4\n137#1:193,3\n141#1:196\n141#1:197,3\n142#1:200,2\n142#1:202,4\n63#1:168\n114#1:183\n98#1:169\n98#1:170\n129#1:184\n129#1:185\n133#1:190,3\n*E\n"})
public class SpecialGenericSignatures {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f50252a = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f50253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f50254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f50255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f50256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f50257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set f50258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set f50259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Companion.NameAndSignature f50260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map f50261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map f50262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Set f50263l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set f50264m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f50265n;

    public static final class Companion {

        public static final class NameAndSignature {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f50266a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Name f50267b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f50268c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f50269d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final String f50270e;

            public NameAndSignature(String classInternalName, Name name, String parameters, String returnType) {
                Intrinsics.j(classInternalName, "classInternalName");
                Intrinsics.j(name, "name");
                Intrinsics.j(parameters, "parameters");
                Intrinsics.j(returnType, "returnType");
                this.f50266a = classInternalName;
                this.f50267b = name;
                this.f50268c = parameters;
                this.f50269d = returnType;
                this.f50270e = SignatureBuildingComponents.f50721a.l(classInternalName, name + '(' + parameters + ')' + returnType);
            }

            public static /* synthetic */ NameAndSignature b(NameAndSignature nameAndSignature, String str, Name name, String str2, String str3, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    str = nameAndSignature.f50266a;
                }
                if ((i7 & 2) != 0) {
                    name = nameAndSignature.f50267b;
                }
                if ((i7 & 4) != 0) {
                    str2 = nameAndSignature.f50268c;
                }
                if ((i7 & 8) != 0) {
                    str3 = nameAndSignature.f50269d;
                }
                return nameAndSignature.a(str, name, str2, str3);
            }

            public final NameAndSignature a(String classInternalName, Name name, String parameters, String returnType) {
                Intrinsics.j(classInternalName, "classInternalName");
                Intrinsics.j(name, "name");
                Intrinsics.j(parameters, "parameters");
                Intrinsics.j(returnType, "returnType");
                return new NameAndSignature(classInternalName, name, parameters, returnType);
            }

            public final Name c() {
                return this.f50267b;
            }

            public final String d() {
                return this.f50270e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof NameAndSignature)) {
                    return false;
                }
                NameAndSignature nameAndSignature = (NameAndSignature) obj;
                return Intrinsics.e(this.f50266a, nameAndSignature.f50266a) && Intrinsics.e(this.f50267b, nameAndSignature.f50267b) && Intrinsics.e(this.f50268c, nameAndSignature.f50268c) && Intrinsics.e(this.f50269d, nameAndSignature.f50269d);
            }

            public int hashCode() {
                return (((((this.f50266a.hashCode() * 31) + this.f50267b.hashCode()) * 31) + this.f50268c.hashCode()) * 31) + this.f50269d.hashCode();
            }

            public String toString() {
                return "NameAndSignature(classInternalName=" + this.f50266a + ", name=" + this.f50267b + ", parameters=" + this.f50268c + ", returnType=" + this.f50269d + ')';
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final NameAndSignature m(String str, String str2, String str3, String str4) {
            Name nameM = Name.m(str2);
            Intrinsics.i(nameM, "identifier(...)");
            return new NameAndSignature(str, nameM, str3, str4);
        }

        public final Name b(Name name) {
            Intrinsics.j(name, "name");
            return (Name) f().get(name);
        }

        public final List c() {
            return SpecialGenericSignatures.f50254c;
        }

        public final Set d() {
            return SpecialGenericSignatures.f50258g;
        }

        public final Set e() {
            return SpecialGenericSignatures.f50259h;
        }

        public final Map f() {
            return SpecialGenericSignatures.f50265n;
        }

        public final Set g() {
            return SpecialGenericSignatures.f50264m;
        }

        public final NameAndSignature h() {
            return SpecialGenericSignatures.f50260i;
        }

        public final Map i() {
            return SpecialGenericSignatures.f50257f;
        }

        public final Map j() {
            return SpecialGenericSignatures.f50262k;
        }

        public final boolean k(Name name) {
            Intrinsics.j(name, "<this>");
            return g().contains(name);
        }

        public final SpecialSignatureInfo l(String builtinSignature) {
            Intrinsics.j(builtinSignature, "builtinSignature");
            if (c().contains(builtinSignature)) {
                return SpecialSignatureInfo.ONE_COLLECTION_PARAMETER;
            }
            return ((TypeSafeBarrierDescription) t.j(i(), builtinSignature)) == TypeSafeBarrierDescription.NULL ? SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC : SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
        }

        private Companion() {
        }
    }

    public enum SpecialSignatureInfo {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());
        private final boolean isObjectReplacedWithTypeParameter;

        @Nullable
        private final String valueParametersSignature;

        SpecialSignatureInfo(String str, boolean z6) {
            this.valueParametersSignature = str;
            this.isObjectReplacedWithTypeParameter = z6;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TypeSafeBarrierDescription {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TypeSafeBarrierDescription[] $VALUES;

        @Nullable
        private final Object defaultValue;
        public static final TypeSafeBarrierDescription NULL = new TypeSafeBarrierDescription("NULL", 0, null);
        public static final TypeSafeBarrierDescription INDEX = new TypeSafeBarrierDescription("INDEX", 1, -1);
        public static final TypeSafeBarrierDescription FALSE = new TypeSafeBarrierDescription("FALSE", 2, Boolean.FALSE);
        public static final TypeSafeBarrierDescription MAP_GET_OR_DEFAULT = new a("MAP_GET_OR_DEFAULT", 3);

        static final class a extends TypeSafeBarrierDescription {
            /* JADX WARN: Illegal instructions before constructor call */
            a(String str, int i7) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i7, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        static {
            TypeSafeBarrierDescription[] typeSafeBarrierDescriptionArrF = f();
            $VALUES = typeSafeBarrierDescriptionArrF;
            $ENTRIES = EnumEntriesKt.a(typeSafeBarrierDescriptionArrF);
        }

        public /* synthetic */ TypeSafeBarrierDescription(String str, int i7, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i7, obj);
        }

        private static final /* synthetic */ TypeSafeBarrierDescription[] f() {
            return new TypeSafeBarrierDescription[]{NULL, INDEX, FALSE, MAP_GET_OR_DEFAULT};
        }

        public static TypeSafeBarrierDescription valueOf(String str) {
            return (TypeSafeBarrierDescription) Enum.valueOf(TypeSafeBarrierDescription.class, str);
        }

        public static TypeSafeBarrierDescription[] values() {
            return (TypeSafeBarrierDescription[]) $VALUES.clone();
        }

        private TypeSafeBarrierDescription(String str, int i7, Object obj) {
            super(str, i7);
            this.defaultValue = obj;
        }
    }

    static {
        Set<String> setH = x.h("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(setH, 10));
        for (String str : setH) {
            Companion companion = f50252a;
            String strF = JvmPrimitiveType.BOOLEAN.f();
            Intrinsics.i(strF, "getDesc(...)");
            arrayList.add(companion.m("java/util/Collection", str, "Ljava/util/Collection;", strF));
        }
        f50253b = arrayList;
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Companion.NameAndSignature) it.next()).d());
        }
        f50254c = arrayList3;
        List list = f50253b;
        ArrayList arrayList4 = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Companion.NameAndSignature) it2.next()).c().f());
        }
        f50255d = arrayList4;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f50721a;
        Companion companion2 = f50252a;
        String strI = signatureBuildingComponents.i("Collection");
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        String strF2 = jvmPrimitiveType.f();
        Intrinsics.i(strF2, "getDesc(...)");
        Companion.NameAndSignature nameAndSignatureM = companion2.m(strI, "contains", "Ljava/lang/Object;", strF2);
        TypeSafeBarrierDescription typeSafeBarrierDescription = TypeSafeBarrierDescription.FALSE;
        Pair pairA = TuplesKt.a(nameAndSignatureM, typeSafeBarrierDescription);
        String strI2 = signatureBuildingComponents.i("Collection");
        String strF3 = jvmPrimitiveType.f();
        Intrinsics.i(strF3, "getDesc(...)");
        Pair pairA2 = TuplesKt.a(companion2.m(strI2, "remove", "Ljava/lang/Object;", strF3), typeSafeBarrierDescription);
        String strI3 = signatureBuildingComponents.i("Map");
        String strF4 = jvmPrimitiveType.f();
        Intrinsics.i(strF4, "getDesc(...)");
        Pair pairA3 = TuplesKt.a(companion2.m(strI3, "containsKey", "Ljava/lang/Object;", strF4), typeSafeBarrierDescription);
        String strI4 = signatureBuildingComponents.i("Map");
        String strF5 = jvmPrimitiveType.f();
        Intrinsics.i(strF5, "getDesc(...)");
        Pair pairA4 = TuplesKt.a(companion2.m(strI4, "containsValue", "Ljava/lang/Object;", strF5), typeSafeBarrierDescription);
        String strI5 = signatureBuildingComponents.i("Map");
        String strF6 = jvmPrimitiveType.f();
        Intrinsics.i(strF6, "getDesc(...)");
        Pair pairA5 = TuplesKt.a(companion2.m(strI5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strF6), typeSafeBarrierDescription);
        Pair pairA6 = TuplesKt.a(companion2.m(signatureBuildingComponents.i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT);
        Companion.NameAndSignature nameAndSignatureM2 = companion2.m(signatureBuildingComponents.i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        TypeSafeBarrierDescription typeSafeBarrierDescription2 = TypeSafeBarrierDescription.NULL;
        Pair pairA7 = TuplesKt.a(nameAndSignatureM2, typeSafeBarrierDescription2);
        Pair pairA8 = TuplesKt.a(companion2.m(signatureBuildingComponents.i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), typeSafeBarrierDescription2);
        String strI6 = signatureBuildingComponents.i("List");
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.INT;
        String strF7 = jvmPrimitiveType2.f();
        Intrinsics.i(strF7, "getDesc(...)");
        Companion.NameAndSignature nameAndSignatureM3 = companion2.m(strI6, "indexOf", "Ljava/lang/Object;", strF7);
        TypeSafeBarrierDescription typeSafeBarrierDescription3 = TypeSafeBarrierDescription.INDEX;
        Pair pairA9 = TuplesKt.a(nameAndSignatureM3, typeSafeBarrierDescription3);
        String strI7 = signatureBuildingComponents.i("List");
        String strF8 = jvmPrimitiveType2.f();
        Intrinsics.i(strF8, "getDesc(...)");
        Map mapL = t.l(pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, TuplesKt.a(companion2.m(strI7, "lastIndexOf", "Ljava/lang/Object;", strF8), typeSafeBarrierDescription3));
        f50256e = mapL;
        LinkedHashMap linkedHashMap = new LinkedHashMap(s.e(mapL.size()));
        for (Map.Entry entry : mapL.entrySet()) {
            linkedHashMap.put(((Companion.NameAndSignature) entry.getKey()).d(), entry.getValue());
        }
        f50257f = linkedHashMap;
        Set setK = y.k(f50256e.keySet(), f50253b);
        ArrayList arrayList5 = new ArrayList(kotlin.collections.g.v(setK, 10));
        Iterator it3 = setK.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((Companion.NameAndSignature) it3.next()).c());
        }
        f50258g = CollectionsKt___CollectionsKt.W0(arrayList5);
        ArrayList arrayList6 = new ArrayList(kotlin.collections.g.v(setK, 10));
        Iterator it4 = setK.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((Companion.NameAndSignature) it4.next()).d());
        }
        f50259h = CollectionsKt___CollectionsKt.W0(arrayList6);
        Companion companion3 = f50252a;
        JvmPrimitiveType jvmPrimitiveType3 = JvmPrimitiveType.INT;
        String strF9 = jvmPrimitiveType3.f();
        Intrinsics.i(strF9, "getDesc(...)");
        Companion.NameAndSignature nameAndSignatureM4 = companion3.m("java/util/List", "removeAt", strF9, "Ljava/lang/Object;");
        f50260i = nameAndSignatureM4;
        SignatureBuildingComponents signatureBuildingComponents2 = SignatureBuildingComponents.f50721a;
        String strH = signatureBuildingComponents2.h("Number");
        String strF10 = JvmPrimitiveType.BYTE.f();
        Intrinsics.i(strF10, "getDesc(...)");
        Pair pairA10 = TuplesKt.a(companion3.m(strH, "toByte", "", strF10), Name.m("byteValue"));
        String strH2 = signatureBuildingComponents2.h("Number");
        String strF11 = JvmPrimitiveType.SHORT.f();
        Intrinsics.i(strF11, "getDesc(...)");
        Pair pairA11 = TuplesKt.a(companion3.m(strH2, "toShort", "", strF11), Name.m("shortValue"));
        String strH3 = signatureBuildingComponents2.h("Number");
        String strF12 = jvmPrimitiveType3.f();
        Intrinsics.i(strF12, "getDesc(...)");
        Pair pairA12 = TuplesKt.a(companion3.m(strH3, "toInt", "", strF12), Name.m("intValue"));
        String strH4 = signatureBuildingComponents2.h("Number");
        String strF13 = JvmPrimitiveType.LONG.f();
        Intrinsics.i(strF13, "getDesc(...)");
        Pair pairA13 = TuplesKt.a(companion3.m(strH4, "toLong", "", strF13), Name.m("longValue"));
        String strH5 = signatureBuildingComponents2.h("Number");
        String strF14 = JvmPrimitiveType.FLOAT.f();
        Intrinsics.i(strF14, "getDesc(...)");
        Pair pairA14 = TuplesKt.a(companion3.m(strH5, "toFloat", "", strF14), Name.m("floatValue"));
        String strH6 = signatureBuildingComponents2.h("Number");
        String strF15 = JvmPrimitiveType.DOUBLE.f();
        Intrinsics.i(strF15, "getDesc(...)");
        Pair pairA15 = TuplesKt.a(companion3.m(strH6, "toDouble", "", strF15), Name.m("doubleValue"));
        Pair pairA16 = TuplesKt.a(nameAndSignatureM4, Name.m("remove"));
        String strH7 = signatureBuildingComponents2.h("CharSequence");
        String strF16 = jvmPrimitiveType3.f();
        Intrinsics.i(strF16, "getDesc(...)");
        String strF17 = JvmPrimitiveType.CHAR.f();
        Intrinsics.i(strF17, "getDesc(...)");
        Map mapL2 = t.l(pairA10, pairA11, pairA12, pairA13, pairA14, pairA15, pairA16, TuplesKt.a(companion3.m(strH7, "get", strF16, strF17), Name.m("charAt")));
        f50261j = mapL2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(s.e(mapL2.size()));
        for (Map.Entry entry2 : mapL2.entrySet()) {
            linkedHashMap2.put(((Companion.NameAndSignature) entry2.getKey()).d(), entry2.getValue());
        }
        f50262k = linkedHashMap2;
        Map map = f50261j;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            linkedHashSet.add(Companion.NameAndSignature.b((Companion.NameAndSignature) entry3.getKey(), null, (Name) entry3.getValue(), null, null, 13, null).d());
        }
        f50263l = linkedHashSet;
        Set setKeySet = f50261j.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((Companion.NameAndSignature) it5.next()).c());
        }
        f50264m = hashSet;
        Set<Map.Entry> setEntrySet = f50261j.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList(kotlin.collections.g.v(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new Pair(((Companion.NameAndSignature) entry4.getKey()).c(), entry4.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(kotlin.ranges.d.f(s.e(kotlin.collections.g.v(arrayList7, 10)), 16));
        for (Pair pair : arrayList7) {
            linkedHashMap3.put((Name) pair.i(), (Name) pair.h());
        }
        f50265n = linkedHashMap3;
    }
}
