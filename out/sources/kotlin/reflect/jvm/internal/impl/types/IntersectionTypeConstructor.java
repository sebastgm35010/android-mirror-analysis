package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nIntersectionTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 5 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt$transformComponents$1\n*L\n1#1,120:1\n1#2:121\n1053#3:122\n1557#3:129\n1628#3,2:130\n1630#3:139\n98#4,6:123\n104#4:132\n105#4,5:134\n112#4,7:140\n99#5:133\n*S KotlinDebug\n*F\n+ 1 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructor\n*L\n66#1:122\n89#1:129\n89#1:130,2\n89#1:139\n89#1:123,6\n89#1:132\n89#1:134,5\n89#1:140,7\n89#1:133\n*E\n"})
public final class IntersectionTypeConstructor implements TypeConstructor, IntersectionTypeConstructorMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KotlinType f52224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet f52225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f52226c;

    public IntersectionTypeConstructor(Collection typesToIntersect) {
        Intrinsics.j(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(typesToIntersect);
        this.f52225b = linkedHashSet;
        this.f52226c = linkedHashSet.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType k(IntersectionTypeConstructor this$0, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this$0.a(kotlinTypeRefiner).j();
    }

    public static /* synthetic */ String o(IntersectionTypeConstructor intersectionTypeConstructor, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            function1 = l.f52382b;
        }
        return intersectionTypeConstructor.n(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p(KotlinType it) {
        Intrinsics.j(it, "it");
        return it.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence q(Function1 getProperTypeRelatedToStringify, KotlinType kotlinType) {
        Intrinsics.j(getProperTypeRelatedToStringify, "$getProperTypeRelatedToStringify");
        Intrinsics.g(kotlinType);
        return getProperTypeRelatedToStringify.invoke(kotlinType).toString();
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
        return this.f52225b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IntersectionTypeConstructor) {
            return Intrinsics.e(this.f52225b, ((IntersectionTypeConstructor) obj).f52225b);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public List getParameters() {
        return kotlin.collections.f.k();
    }

    public int hashCode() {
        return this.f52226c;
    }

    public final MemberScope i() {
        return TypeIntersectionScope.f51836d.a("member scope for intersection type", this.f52225b);
    }

    public final SimpleType j() {
        return KotlinTypeFactory.n(TypeAttributes.f52255f0.j(), this, kotlin.collections.f.k(), false, i(), new m(this));
    }

    public final KotlinType l() {
        return this.f52224a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public KotlinBuiltIns m() {
        KotlinBuiltIns kotlinBuiltInsM = ((KotlinType) this.f52225b.iterator().next()).H0().m();
        Intrinsics.i(kotlinBuiltInsM, "getBuiltIns(...)");
        return kotlinBuiltInsM;
    }

    public final String n(final Function1 getProperTypeRelatedToStringify) {
        Intrinsics.j(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return CollectionsKt___CollectionsKt.p0(CollectionsKt___CollectionsKt.J0(this.f52225b, new Comparator() { // from class: kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor$makeDebugNameForIntersectionType$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                KotlinType kotlinType = (KotlinType) obj;
                Function1 function1 = getProperTypeRelatedToStringify;
                Intrinsics.g(kotlinType);
                String string = function1.invoke(kotlinType).toString();
                KotlinType kotlinType2 = (KotlinType) obj2;
                Function1 function2 = getProperTypeRelatedToStringify;
                Intrinsics.g(kotlinType2);
                return kotlin.comparisons.b.d(string, function2.invoke(kotlinType2).toString());
            }
        }), " & ", "{", "}", 0, null, new k(getProperTypeRelatedToStringify), 24, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public IntersectionTypeConstructor a(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        Collection collectionE = e();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collectionE, 10));
        Iterator it = collectionE.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            arrayList.add(((KotlinType) it.next()).R0(kotlinTypeRefiner));
            z6 = true;
        }
        IntersectionTypeConstructor intersectionTypeConstructorS = null;
        if (z6) {
            KotlinType kotlinTypeL = l();
            intersectionTypeConstructorS = new IntersectionTypeConstructor(arrayList).s(kotlinTypeL != null ? kotlinTypeL.R0(kotlinTypeRefiner) : null);
        }
        return intersectionTypeConstructorS == null ? this : intersectionTypeConstructorS;
    }

    public final IntersectionTypeConstructor s(KotlinType kotlinType) {
        return new IntersectionTypeConstructor(this.f52225b, kotlinType);
    }

    public String toString() {
        return o(this, null, 1, null);
    }

    private IntersectionTypeConstructor(Collection collection, KotlinType kotlinType) {
        this(collection);
        this.f52224a = kotlinType;
    }
}
