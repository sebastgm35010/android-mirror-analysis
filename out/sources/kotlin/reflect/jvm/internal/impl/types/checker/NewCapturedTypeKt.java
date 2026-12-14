package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nNewCapturedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedTypeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1#2:291\n1#2:310\n1663#3,8:292\n1611#3,9:300\n1863#3:309\n1864#3:311\n1620#3:312\n1734#3,3:313\n1557#3:316\n1628#3,3:317\n1628#3,3:320\n1557#3:323\n1628#3,3:324\n*S KotlinDebug\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedTypeKt\n*L\n122#1:310\n117#1:292,8\n122#1:300,9\n122#1:309\n122#1:311\n122#1:312\n154#1:313,3\n156#1:316\n156#1:317,3\n176#1:320,3\n81#1:323\n81#1:324,3\n*E\n"})
public final class NewCapturedTypeKt {
    private static final List a(UnwrappedType unwrappedType, CaptureStatus captureStatus) {
        if (unwrappedType.F0().size() != unwrappedType.H0().getParameters().size()) {
            return null;
        }
        List listF0 = unwrappedType.F0();
        List list = listF0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((TypeProjection) it.next()).c() != Variance.INVARIANT) {
                    List parameters = unwrappedType.H0().getParameters();
                    Intrinsics.i(parameters, "getParameters(...)");
                    List<Pair> listZ0 = CollectionsKt___CollectionsKt.Z0(list, parameters);
                    ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listZ0, 10));
                    for (Pair pair : listZ0) {
                        TypeProjection typeProjectionD = (TypeProjection) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) pair.getSecond();
                        if (typeProjectionD.c() != Variance.INVARIANT) {
                            UnwrappedType unwrappedTypeK0 = (typeProjectionD.b() || typeProjectionD.c() != Variance.IN_VARIANCE) ? null : typeProjectionD.getType().K0();
                            Intrinsics.g(typeParameterDescriptor);
                            typeProjectionD = TypeUtilsKt.d(new NewCapturedType(captureStatus, unwrappedTypeK0, typeProjectionD, typeParameterDescriptor));
                        }
                        arrayList.add(typeProjectionD);
                    }
                    TypeSubstitutor typeSubstitutorC = TypeConstructorSubstitution.f52271c.b(unwrappedType.H0(), arrayList).c();
                    int size = listF0.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        TypeProjection typeProjection = (TypeProjection) listF0.get(i7);
                        TypeProjection typeProjection2 = (TypeProjection) arrayList.get(i7);
                        if (typeProjection.c() != Variance.INVARIANT) {
                            List upperBounds = ((TypeParameterDescriptor) unwrappedType.H0().getParameters().get(i7)).getUpperBounds();
                            Intrinsics.i(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(KotlinTypePreparator.Default.f52309a.a(typeSubstitutorC.n((KotlinType) it2.next(), Variance.INVARIANT).K0()));
                            }
                            if (!typeProjection.b() && typeProjection.c() == Variance.OUT_VARIANCE) {
                                arrayList2.add(KotlinTypePreparator.Default.f52309a.a(typeProjection.getType().K0()));
                            }
                            KotlinType type = typeProjection2.getType();
                            Intrinsics.h(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((NewCapturedType) type).H0().o(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    public static final SimpleType b(SimpleType type, CaptureStatus status) {
        Intrinsics.j(type, "type");
        Intrinsics.j(status, "status");
        List listA = a(type, status);
        if (listA != null) {
            return c(type, listA);
        }
        return null;
    }

    private static final SimpleType c(UnwrappedType unwrappedType, List list) {
        return KotlinTypeFactory.k(unwrappedType.G0(), unwrappedType.H0(), list, unwrappedType.I0(), null, 16, null);
    }
}
