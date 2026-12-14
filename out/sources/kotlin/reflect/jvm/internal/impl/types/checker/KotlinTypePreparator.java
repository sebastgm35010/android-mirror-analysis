package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerValueTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nKotlinTypePreparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypePreparator.kt\norg/jetbrains/kotlin/types/checker/KotlinTypePreparator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 5 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt$transformComponents$1\n*L\n1#1,76:1\n1#2:77\n1557#3:78\n1628#3,3:79\n1557#3:82\n1628#3,3:83\n1557#3:92\n1628#3,2:93\n1630#3:102\n98#4,6:86\n104#4:95\n105#4,5:97\n112#4,7:103\n99#5:96\n*S KotlinDebug\n*F\n+ 1 KotlinTypePreparator.kt\norg/jetbrains/kotlin/types/checker/KotlinTypePreparator\n*L\n27#1:78\n27#1:79,3\n37#1:82\n37#1:83,3\n48#1:92\n48#1:93,2\n48#1:102\n48#1:86,6\n48#1:95\n48#1:97,5\n48#1:103,7\n48#1:96\n*E\n"})
public abstract class KotlinTypePreparator extends AbstractTypePreparator {

    public static final class Default extends KotlinTypePreparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Default f52309a = new Default();

        private Default() {
        }
    }

    /* synthetic */ class a extends FunctionReference implements Function1 {
        a(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UnwrappedType invoke(KotlinTypeMarker p6) {
            Intrinsics.j(p6, "p0");
            return ((KotlinTypePreparator) this.receiver).a(p6);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "prepareType";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.b(KotlinTypePreparator.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
        }
    }

    private final SimpleType c(SimpleType simpleType) {
        KotlinType type;
        TypeConstructor typeConstructorH0 = simpleType.H0();
        IntersectionTypeConstructor intersectionTypeConstructorS = null;
        unwrappedTypeK0 = null;
        UnwrappedType unwrappedTypeK0 = null;
        if (typeConstructorH0 instanceof CapturedTypeConstructorImpl) {
            CapturedTypeConstructorImpl capturedTypeConstructorImpl = (CapturedTypeConstructorImpl) typeConstructorH0;
            TypeProjection projection = capturedTypeConstructorImpl.getProjection();
            if (projection.c() != Variance.IN_VARIANCE) {
                projection = null;
            }
            if (projection != null && (type = projection.getType()) != null) {
                unwrappedTypeK0 = type.K0();
            }
            UnwrappedType unwrappedType = unwrappedTypeK0;
            if (capturedTypeConstructorImpl.g() == null) {
                TypeProjection projection2 = capturedTypeConstructorImpl.getProjection();
                Collection collectionE = capturedTypeConstructorImpl.e();
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collectionE, 10));
                Iterator it = collectionE.iterator();
                while (it.hasNext()) {
                    arrayList.add(((KotlinType) it.next()).K0());
                }
                capturedTypeConstructorImpl.i(new NewCapturedTypeConstructor(projection2, arrayList, null, 4, null));
            }
            CaptureStatus captureStatus = CaptureStatus.FOR_SUBTYPING;
            NewCapturedTypeConstructor newCapturedTypeConstructorG = capturedTypeConstructorImpl.g();
            Intrinsics.g(newCapturedTypeConstructorG);
            return new NewCapturedType(captureStatus, newCapturedTypeConstructorG, unwrappedType, simpleType.G0(), simpleType.I0(), false, 32, null);
        }
        boolean z6 = false;
        if (typeConstructorH0 instanceof IntegerValueTypeConstructor) {
            Collection collectionE2 = ((IntegerValueTypeConstructor) typeConstructorH0).e();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(collectionE2, 10));
            Iterator it2 = collectionE2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(TypeUtils.p((KotlinType) it2.next(), simpleType.I0()));
            }
            return KotlinTypeFactory.m(simpleType.G0(), new IntersectionTypeConstructor(arrayList2), kotlin.collections.f.k(), false, simpleType.o());
        }
        if (!(typeConstructorH0 instanceof IntersectionTypeConstructor) || !simpleType.I0()) {
            return simpleType;
        }
        IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) typeConstructorH0;
        Collection collectionE3 = intersectionTypeConstructor.e();
        ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(collectionE3, 10));
        Iterator it3 = collectionE3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(TypeUtilsKt.B((KotlinType) it3.next()));
            z6 = true;
        }
        if (z6) {
            KotlinType kotlinTypeL = intersectionTypeConstructor.l();
            intersectionTypeConstructorS = new IntersectionTypeConstructor(arrayList3).s(kotlinTypeL != null ? TypeUtilsKt.B(kotlinTypeL) : null);
        }
        if (intersectionTypeConstructorS != null) {
            intersectionTypeConstructor = intersectionTypeConstructorS;
        }
        return intersectionTypeConstructor.j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnwrappedType a(KotlinTypeMarker type) {
        UnwrappedType unwrappedTypeE;
        Intrinsics.j(type, "type");
        if (!(type instanceof KotlinType)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        UnwrappedType unwrappedTypeK0 = ((KotlinType) type).K0();
        if (unwrappedTypeK0 instanceof SimpleType) {
            unwrappedTypeE = c((SimpleType) unwrappedTypeK0);
        } else {
            if (!(unwrappedTypeK0 instanceof FlexibleType)) {
                throw new NoWhenBranchMatchedException();
            }
            FlexibleType flexibleType = (FlexibleType) unwrappedTypeK0;
            SimpleType simpleTypeC = c(flexibleType.P0());
            SimpleType simpleTypeC2 = c(flexibleType.Q0());
            unwrappedTypeE = (simpleTypeC == flexibleType.P0() && simpleTypeC2 == flexibleType.Q0()) ? unwrappedTypeK0 : KotlinTypeFactory.e(simpleTypeC, simpleTypeC2);
        }
        return TypeWithEnhancementKt.c(unwrappedTypeE, unwrappedTypeK0, new a(this));
    }
}
