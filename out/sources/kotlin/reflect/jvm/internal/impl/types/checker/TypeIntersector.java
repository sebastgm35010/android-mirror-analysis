package kotlin.reflect.jvm.internal.impl.types.checker;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nIntersectionType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/TypeIntersector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1557#2:184\n1628#2,2:185\n1630#2:188\n1797#2,3:189\n1628#2,3:192\n1557#2:195\n1628#2,3:196\n2669#2,7:199\n1755#2,3:206\n1#3:187\n*S KotlinDebug\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/TypeIntersector\n*L\n80#1:184\n80#1:185,2\n80#1:188\n87#1:189,3\n98#1:192,3\n104#1:195\n104#1:196,3\n104#1:199,7\n137#1:206,3\n*E\n"})
public final class TypeIntersector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TypeIntersector f52333a = new TypeIntersector();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    private static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a START = new c("START", 0);
        public static final a ACCEPT_NULL = new C0240a("ACCEPT_NULL", 1);
        public static final a UNKNOWN = new d(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
        public static final a NOT_NULL = new b("NOT_NULL", 3);

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$a$a, reason: collision with other inner class name */
        static final class C0240a extends a {
            C0240a(String str, int i7) {
                super(str, i7, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.a
            public a g(UnwrappedType nextType) {
                Intrinsics.j(nextType, "nextType");
                return i(nextType);
            }
        }

        static final class b extends a {
            b(String str, int i7) {
                super(str, i7, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.a
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public b g(UnwrappedType nextType) {
                Intrinsics.j(nextType, "nextType");
                return this;
            }
        }

        static final class c extends a {
            c(String str, int i7) {
                super(str, i7, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.a
            public a g(UnwrappedType nextType) {
                Intrinsics.j(nextType, "nextType");
                return i(nextType);
            }
        }

        static final class d extends a {
            d(String str, int i7) {
                super(str, i7, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.a
            public a g(UnwrappedType nextType) {
                Intrinsics.j(nextType, "nextType");
                a aVarI = i(nextType);
                return aVarI == a.ACCEPT_NULL ? this : aVarI;
            }
        }

        static {
            a[] aVarArrF = f();
            $VALUES = aVarArrF;
            $ENTRIES = EnumEntriesKt.a(aVarArrF);
        }

        public /* synthetic */ a(String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i7);
        }

        private static final /* synthetic */ a[] f() {
            return new a[]{START, ACCEPT_NULL, UNKNOWN, NOT_NULL};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public abstract a g(UnwrappedType unwrappedType);

        protected final a i(UnwrappedType unwrappedType) {
            Intrinsics.j(unwrappedType, "<this>");
            if (unwrappedType.I0()) {
                return ACCEPT_NULL;
            }
            if ((unwrappedType instanceof DefinitelyNotNullType) && (((DefinitelyNotNullType) unwrappedType).T0() instanceof StubTypeForBuilderInference)) {
                return NOT_NULL;
            }
            if (unwrappedType instanceof StubTypeForBuilderInference) {
                return UNKNOWN;
            }
            return NullabilityChecker.f52329a.a(unwrappedType) ? NOT_NULL : UNKNOWN;
        }

        private a(String str, int i7) {
            super(str, i7);
        }
    }

    /* synthetic */ class b extends FunctionReference implements Function2 {
        b(Object obj) {
            super(2, obj);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType p6, KotlinType p7) {
            Intrinsics.j(p6, "p0");
            Intrinsics.j(p7, "p1");
            return Boolean.valueOf(((TypeIntersector) this.receiver).g(p6, p7));
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "isStrictSupertype";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.b(TypeIntersector.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }
    }

    /* synthetic */ class c extends FunctionReference implements Function2 {
        c(Object obj) {
            super(2, obj);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType p6, KotlinType p7) {
            Intrinsics.j(p6, "p0");
            Intrinsics.j(p7, "p1");
            return Boolean.valueOf(((NewKotlinTypeCheckerImpl) this.receiver).a(p6, p7));
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "equalTypes";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.b(NewKotlinTypeCheckerImpl.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }
    }

    private TypeIntersector() {
    }

    private final Collection c(Collection collection, Function2 function2) {
        ArrayList<SimpleType> arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        Intrinsics.i(it, "iterator(...)");
        while (it.hasNext()) {
            SimpleType simpleType = (SimpleType) it.next();
            if (!arrayList.isEmpty()) {
                for (SimpleType simpleType2 : arrayList) {
                    if (simpleType2 != simpleType) {
                        Intrinsics.g(simpleType2);
                        Intrinsics.g(simpleType);
                        if (((Boolean) function2.invoke(simpleType2, simpleType)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final SimpleType e(Set set) {
        if (set.size() == 1) {
            return (SimpleType) CollectionsKt___CollectionsKt.D0(set);
        }
        new g(set);
        Collection collectionC = c(set, new b(this));
        collectionC.isEmpty();
        SimpleType simpleTypeB = IntegerLiteralTypeConstructor.f51738f.b(collectionC);
        if (simpleTypeB != null) {
            return simpleTypeB;
        }
        Collection collectionC2 = c(collectionC, new c(NewKotlinTypeChecker.f52323b.a()));
        collectionC2.isEmpty();
        return collectionC2.size() < 2 ? (SimpleType) CollectionsKt___CollectionsKt.D0(collectionC2) : new IntersectionTypeConstructor(set).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(Set inputTypes) {
        Intrinsics.j(inputTypes, "$inputTypes");
        return "This collections cannot be empty! input types: " + CollectionsKt___CollectionsKt.p0(inputTypes, null, null, null, 0, null, null, 63, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g(KotlinType kotlinType, KotlinType kotlinType2) {
        NewKotlinTypeCheckerImpl newKotlinTypeCheckerImplA = NewKotlinTypeChecker.f52323b.a();
        return newKotlinTypeCheckerImplA.d(kotlinType, kotlinType2) && !newKotlinTypeCheckerImplA.d(kotlinType2, kotlinType);
    }

    public final SimpleType d(List types) {
        Intrinsics.j(types, "types");
        types.size();
        ArrayList<SimpleType> arrayList = new ArrayList();
        Iterator it = types.iterator();
        while (it.hasNext()) {
            SimpleType simpleType = (SimpleType) it.next();
            if (simpleType.H0() instanceof IntersectionTypeConstructor) {
                Collection collectionE = simpleType.H0().e();
                Intrinsics.i(collectionE, "getSupertypes(...)");
                Collection<KotlinType> collection = collectionE;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(collection, 10));
                for (KotlinType kotlinType : collection) {
                    Intrinsics.g(kotlinType);
                    SimpleType simpleTypeD = FlexibleTypesKt.d(kotlinType);
                    if (simpleType.I0()) {
                        simpleTypeD = simpleTypeD.L0(true);
                    }
                    arrayList2.add(simpleTypeD);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(simpleType);
            }
        }
        a aVarG = a.START;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            aVarG = aVarG.g((UnwrappedType) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (SimpleType simpleTypeI : arrayList) {
            if (aVarG == a.NOT_NULL) {
                if (simpleTypeI instanceof NewCapturedType) {
                    simpleTypeI = SpecialTypesKt.k((NewCapturedType) simpleTypeI);
                }
                simpleTypeI = SpecialTypesKt.i(simpleTypeI, false, 1, null);
            }
            linkedHashSet.add(simpleTypeI);
        }
        List list = types;
        ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((SimpleType) it3.next()).G0());
        }
        Iterator it4 = arrayList3.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it4.next();
        while (it4.hasNext()) {
            next = ((TypeAttributes) next).q((TypeAttributes) it4.next());
        }
        return e(linkedHashSet).N0((TypeAttributes) next);
    }
}
