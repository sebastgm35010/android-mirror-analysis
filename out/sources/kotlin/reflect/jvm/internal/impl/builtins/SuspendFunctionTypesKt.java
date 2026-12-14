package kotlin.reflect.jvm.internal.impl.builtins;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.MutableClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nsuspendFunctionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 suspendFunctionTypes.kt\norg/jetbrains/kotlin/builtins/SuspendFunctionTypesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1557#2:66\n1628#2,3:67\n1#3:70\n*S KotlinDebug\n*F\n+ 1 suspendFunctionTypes.kt\norg/jetbrains/kotlin/builtins/SuspendFunctionTypesKt\n*L\n54#1:66\n54#1:67,3\n*E\n"})
public final class SuspendFunctionTypesKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final MutableClassDescriptor f49598a;

    static {
        EmptyPackageFragmentDescriptor emptyPackageFragmentDescriptor = new EmptyPackageFragmentDescriptor(ErrorUtils.f52366a.i(), StandardNames.f49538s);
        ClassKind classKind = ClassKind.INTERFACE;
        Name nameG = StandardNames.f49541v.g();
        SourceElement sourceElement = SourceElement.f49767a;
        StorageManager storageManager = LockBasedStorageManager.f52150e;
        MutableClassDescriptor mutableClassDescriptor = new MutableClassDescriptor(emptyPackageFragmentDescriptor, classKind, false, false, nameG, sourceElement, storageManager);
        mutableClassDescriptor.H0(Modality.ABSTRACT);
        mutableClassDescriptor.J0(DescriptorVisibilities.f49727e);
        mutableClassDescriptor.I0(kotlin.collections.e.e(TypeParameterDescriptorImpl.M0(mutableClassDescriptor, Annotations.f49796c0.b(), false, Variance.IN_VARIANCE, Name.m(ExifInterface.GPS_DIRECTION_TRUE), 0, storageManager)));
        mutableClassDescriptor.F0();
        f49598a = mutableClassDescriptor;
    }

    public static final SimpleType a(KotlinType suspendFunType) {
        Intrinsics.j(suspendFunType, "suspendFunType");
        FunctionTypesKt.r(suspendFunType);
        KotlinBuiltIns kotlinBuiltInsN = TypeUtilsKt.n(suspendFunType);
        Annotations annotations = suspendFunType.getAnnotations();
        KotlinType kotlinTypeK = FunctionTypesKt.k(suspendFunType);
        List listE = FunctionTypesKt.e(suspendFunType);
        List listM = FunctionTypesKt.m(suspendFunType);
        ArrayList arrayList = new ArrayList(g.v(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        TypeAttributes typeAttributesJ = TypeAttributes.f52255f0.j();
        TypeConstructor typeConstructorK = f49598a.k();
        Intrinsics.i(typeConstructorK, "getTypeConstructor(...)");
        List listB0 = CollectionsKt___CollectionsKt.B0(arrayList, KotlinTypeFactory.k(typeAttributesJ, typeConstructorK, kotlin.collections.e.e(TypeUtilsKt.d(FunctionTypesKt.l(suspendFunType))), false, null, 16, null));
        SimpleType simpleTypeI = TypeUtilsKt.n(suspendFunType).I();
        Intrinsics.i(simpleTypeI, "getNullableAnyType(...)");
        return FunctionTypesKt.b(kotlinBuiltInsN, annotations, kotlinTypeK, listE, listB0, null, simpleTypeI, (128 & 128) != 0 ? false : false).L0(suspendFunType.I0());
    }
}
