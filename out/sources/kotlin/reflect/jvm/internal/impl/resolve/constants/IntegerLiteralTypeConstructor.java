package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nIntegerLiteralTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n1734#2,3:182\n1755#2,3:185\n*S KotlinDebug\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor\n*L\n132#1:182,3\n176#1:185,3\n*E\n"})
public final class IntegerLiteralTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f51738f = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f51739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ModuleDescriptor f51740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f51741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SimpleType f51742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f51743e;

    @SourceDebugExtension({"SMAP\nIntegerLiteralTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n2669#2,7:182\n*S KotlinDebug\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor$Companion\n*L\n40#1:182,7\n*E\n"})
    public static final class Companion {

        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f51744a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f51744a = iArr;
            }
        }

        private enum a {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final SimpleType a(Collection collection, a aVar) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator it = collection.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                SimpleType simpleType = (SimpleType) it.next();
                next = IntegerLiteralTypeConstructor.f51738f.e((SimpleType) next, simpleType, aVar);
            }
            return (SimpleType) next;
        }

        private final SimpleType c(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, IntegerLiteralTypeConstructor integerLiteralTypeConstructor2, a aVar) {
            Set setL0;
            int i7 = WhenMappings.f51744a[aVar.ordinal()];
            if (i7 == 1) {
                setL0 = CollectionsKt___CollectionsKt.l0(integerLiteralTypeConstructor.j(), integerLiteralTypeConstructor2.j());
            } else {
                if (i7 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                setL0 = CollectionsKt___CollectionsKt.X0(integerLiteralTypeConstructor.j(), integerLiteralTypeConstructor2.j());
            }
            return KotlinTypeFactory.f(TypeAttributes.f52255f0.j(), new IntegerLiteralTypeConstructor(integerLiteralTypeConstructor.f51739a, integerLiteralTypeConstructor.f51740b, setL0, null), false);
        }

        private final SimpleType d(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, SimpleType simpleType) {
            if (integerLiteralTypeConstructor.j().contains(simpleType)) {
                return simpleType;
            }
            return null;
        }

        private final SimpleType e(SimpleType simpleType, SimpleType simpleType2, a aVar) {
            if (simpleType == null || simpleType2 == null) {
                return null;
            }
            TypeConstructor typeConstructorH0 = simpleType.H0();
            TypeConstructor typeConstructorH1 = simpleType2.H0();
            boolean z6 = typeConstructorH0 instanceof IntegerLiteralTypeConstructor;
            if (z6 && (typeConstructorH1 instanceof IntegerLiteralTypeConstructor)) {
                return c((IntegerLiteralTypeConstructor) typeConstructorH0, (IntegerLiteralTypeConstructor) typeConstructorH1, aVar);
            }
            if (z6) {
                return d((IntegerLiteralTypeConstructor) typeConstructorH0, simpleType2);
            }
            if (typeConstructorH1 instanceof IntegerLiteralTypeConstructor) {
                return d((IntegerLiteralTypeConstructor) typeConstructorH1, simpleType);
            }
            return null;
        }

        public final SimpleType b(Collection types) {
            Intrinsics.j(types, "types");
            return a(types, a.INTERSECTION_TYPE);
        }

        private Companion() {
        }
    }

    public /* synthetic */ IntegerLiteralTypeConstructor(long j7, ModuleDescriptor moduleDescriptor, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j7, moduleDescriptor, set);
    }

    private final List k() {
        return (List) this.f51743e.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final boolean l() {
        Collection collectionA = PrimitiveTypeUtilKt.a(this.f51740b);
        if ((collectionA instanceof Collection) && collectionA.isEmpty()) {
            return true;
        }
        Iterator it = collectionA.iterator();
        while (it.hasNext()) {
            if (!(!this.f51741c.contains((KotlinType) it.next()))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(IntegerLiteralTypeConstructor this$0) {
        Intrinsics.j(this$0, "this$0");
        SimpleType simpleTypeP = this$0.m().x().p();
        Intrinsics.i(simpleTypeP, "getDefaultType(...)");
        List listQ = f.q(TypeSubstitutionKt.f(simpleTypeP, e.e(new TypeProjectionImpl(Variance.IN_VARIANCE, this$0.f51742d)), null, 2, null));
        if (!this$0.l()) {
            listQ.add(this$0.m().L());
        }
        return listQ;
    }

    private final String o() {
        return '[' + CollectionsKt___CollectionsKt.p0(this.f51741c, ",", null, null, 0, null, c.f51754b, 30, null) + ']';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence p(KotlinType it) {
        Intrinsics.j(it, "it");
        return it.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public TypeConstructor a(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public ClassifierDescriptor c() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public boolean d() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public Collection e() {
        return k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public List getParameters() {
        return f.k();
    }

    public final Set j() {
        return this.f51741c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public KotlinBuiltIns m() {
        return this.f51740b.m();
    }

    public String toString() {
        return "IntegerLiteralType" + o();
    }

    private IntegerLiteralTypeConstructor(long j7, ModuleDescriptor moduleDescriptor, Set set) {
        this.f51742d = KotlinTypeFactory.f(TypeAttributes.f52255f0.j(), this, false);
        this.f51743e = LazyKt__LazyJVMKt.b(new b(this));
        this.f51739a = j7;
        this.f51740b = moduleDescriptor;
        this.f51741c = set;
    }
}
