package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.IndexedParametersSubstitution;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nCapturedTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapturedTypeConstructor.kt\norg/jetbrains/kotlin/resolve/calls/inference/CapturedTypeConstructorKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,153:1\n1557#2:154\n1628#2,3:155\n37#3,2:158\n*S KotlinDebug\n*F\n+ 1 CapturedTypeConstructor.kt\norg/jetbrains/kotlin/resolve/calls/inference/CapturedTypeConstructorKt\n*L\n125#1:154\n125#1:155,3\n127#1:158,2\n*E\n"})
public final class CapturedTypeConstructorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final TypeProjection c(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null || typeProjection.c() == Variance.INVARIANT) {
            return typeProjection;
        }
        if (typeParameterDescriptor.h() != typeProjection.c()) {
            return new TypeProjectionImpl(e(typeProjection));
        }
        if (!typeProjection.b()) {
            return new TypeProjectionImpl(typeProjection.getType());
        }
        StorageManager NO_LOCKS = LockBasedStorageManager.f52150e;
        Intrinsics.i(NO_LOCKS, "NO_LOCKS");
        return new TypeProjectionImpl(new LazyWrappedType(NO_LOCKS, new a(typeProjection)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType d(TypeProjection this_createCapturedIfNeeded) {
        Intrinsics.j(this_createCapturedIfNeeded, "$this_createCapturedIfNeeded");
        KotlinType type = this_createCapturedIfNeeded.getType();
        Intrinsics.i(type, "getType(...)");
        return type;
    }

    public static final KotlinType e(TypeProjection typeProjection) {
        Intrinsics.j(typeProjection, "typeProjection");
        return new CapturedType(typeProjection, null, false, null, 14, null);
    }

    public static final boolean f(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return kotlinType.H0() instanceof CapturedTypeConstructor;
    }

    public static final TypeSubstitution g(final TypeSubstitution typeSubstitution, final boolean z6) {
        Intrinsics.j(typeSubstitution, "<this>");
        if (!(typeSubstitution instanceof IndexedParametersSubstitution)) {
            return new DelegatedTypeSubstitution(typeSubstitution) { // from class: kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt$wrapWithCapturingSubstitution$2
                @Override // kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution, kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                public boolean b() {
                    return z6;
                }

                @Override // kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution, kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                public TypeProjection e(KotlinType key) {
                    Intrinsics.j(key, "key");
                    TypeProjection typeProjectionE = super.e(key);
                    if (typeProjectionE == null) {
                        return null;
                    }
                    ClassifierDescriptor classifierDescriptorC = key.H0().c();
                    return CapturedTypeConstructorKt.c(typeProjectionE, classifierDescriptorC instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorC : null);
                }
            };
        }
        IndexedParametersSubstitution indexedParametersSubstitution = (IndexedParametersSubstitution) typeSubstitution;
        TypeParameterDescriptor[] typeParameterDescriptorArrJ = indexedParametersSubstitution.j();
        List<Pair> listO0 = ArraysKt___ArraysKt.O0(indexedParametersSubstitution.i(), indexedParametersSubstitution.j());
        ArrayList arrayList = new ArrayList(g.v(listO0, 10));
        for (Pair pair : listO0) {
            arrayList.add(c((TypeProjection) pair.h(), (TypeParameterDescriptor) pair.i()));
        }
        return new IndexedParametersSubstitution(typeParameterDescriptorArrJ, (TypeProjection[]) arrayList.toArray(new TypeProjection[0]), z6);
    }

    public static /* synthetic */ TypeSubstitution h(TypeSubstitution typeSubstitution, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        return g(typeSubstitution, z6);
    }
}
