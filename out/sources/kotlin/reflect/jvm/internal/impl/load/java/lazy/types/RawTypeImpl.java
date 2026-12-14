package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nRawType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RawType.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawTypeImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1734#2,3:99\n1557#2:102\n1628#2,3:103\n*S KotlinDebug\n*F\n+ 1 RawType.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawTypeImpl\n*L\n80#1:99,3\n61#1:102\n61#1:103,3\n*E\n"})
public final class RawTypeImpl extends FlexibleType implements RawType {
    private RawTypeImpl(SimpleType simpleType, SimpleType simpleType2, boolean z6) {
        super(simpleType, simpleType2);
        if (z6) {
            return;
        }
        KotlinTypeChecker.f52308a.d(simpleType, simpleType2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence V0(String it) {
        Intrinsics.j(it, "it");
        return "(raw) " + it;
    }

    private static final boolean W0(String str, String str2) {
        return Intrinsics.e(str, StringsKt__StringsKt.u0(str2, "out ")) || Intrinsics.e(str2, "*");
    }

    private static final List X0(DescriptorRenderer descriptorRenderer, KotlinType kotlinType) {
        List listF0 = kotlinType.F0();
        ArrayList arrayList = new ArrayList(g.v(listF0, 10));
        Iterator it = listF0.iterator();
        while (it.hasNext()) {
            arrayList.add(descriptorRenderer.V((TypeProjection) it.next()));
        }
        return arrayList;
    }

    private static final String Y0(String str, String str2) {
        if (!StringsKt__StringsKt.M(str, '<', false, 2, null)) {
            return str;
        }
        return StringsKt__StringsKt.V0(str, '<', null, 2, null) + '<' + str2 + '>' + StringsKt__StringsKt.R0(str, '>', null, 2, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    public SimpleType O0() {
        return P0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    public String R0(DescriptorRenderer renderer, DescriptorRendererOptions options) {
        Pair pair;
        Intrinsics.j(renderer, "renderer");
        Intrinsics.j(options, "options");
        String strU = renderer.U(P0());
        String strU2 = renderer.U(Q0());
        if (options.getDebugMode()) {
            return "raw (" + strU + ".." + strU2 + ')';
        }
        if (Q0().F0().isEmpty()) {
            return renderer.R(strU, strU2, TypeUtilsKt.n(this));
        }
        List listX0 = X0(renderer, P0());
        List listX1 = X0(renderer, Q0());
        List list = listX0;
        String strP0 = CollectionsKt___CollectionsKt.p0(list, SearchAddress.SEPARATOR, null, null, 0, null, c.f50541b, 30, null);
        List listZ0 = CollectionsKt___CollectionsKt.Z0(list, listX1);
        if (!(listZ0 instanceof Collection) || !listZ0.isEmpty()) {
            Iterator it = listZ0.iterator();
            do {
                if (!it.hasNext()) {
                    strU2 = Y0(strU2, strP0);
                    break;
                }
                pair = (Pair) it.next();
            } while (W0((String) pair.h(), (String) pair.i()));
        } else {
            strU2 = Y0(strU2, strP0);
            break;
        }
        String strY0 = Y0(strU, strP0);
        return Intrinsics.e(strY0, strU2) ? strY0 : renderer.R(strY0, strU2, TypeUtilsKt.n(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public RawTypeImpl L0(boolean z6) {
        return new RawTypeImpl(P0().L0(z6), Q0().L0(z6));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public FlexibleType R0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeA = kotlinTypeRefiner.a(P0());
        Intrinsics.h(kotlinTypeA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType kotlinTypeA2 = kotlinTypeRefiner.a(Q0());
        Intrinsics.h(kotlinTypeA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new RawTypeImpl((SimpleType) kotlinTypeA, (SimpleType) kotlinTypeA2, true);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public RawTypeImpl N0(TypeAttributes newAttributes) {
        Intrinsics.j(newAttributes, "newAttributes");
        return new RawTypeImpl(P0().N0(newAttributes), Q0().N0(newAttributes));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    public MemberScope o() {
        ClassifierDescriptor classifierDescriptorC = H0().c();
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = null;
        Object[] objArr = 0;
        ClassDescriptor classDescriptor = classifierDescriptorC instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorC : null;
        if (classDescriptor != null) {
            MemberScope memberScopeT0 = classDescriptor.t0(new RawSubstitution(typeParameterUpperBoundEraser, 1, objArr == true ? 1 : 0));
            Intrinsics.i(memberScopeT0, "getMemberScope(...)");
            return memberScopeT0;
        }
        throw new IllegalStateException(("Incorrect classifier: " + H0().c()).toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RawTypeImpl(SimpleType lowerBound, SimpleType upperBound) {
        this(lowerBound, upperBound, false);
        Intrinsics.j(lowerBound, "lowerBound");
        Intrinsics.j(upperBound, "upperBound");
    }
}
