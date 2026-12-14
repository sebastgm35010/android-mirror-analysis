package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nUnsignedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnsignedType.kt\norg/jetbrains/kotlin/builtins/UnsignedTypes\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,122:1\n11102#2:123\n11437#2,3:124\n11102#2:127\n11437#2,3:128\n11437#2,3:131\n*S KotlinDebug\n*F\n+ 1 UnsignedType.kt\norg/jetbrains/kotlin/builtins/UnsignedTypes\n*L\n36#1:123\n36#1:124,3\n37#1:127\n37#1:128,3\n47#1:131,3\n*E\n"})
public final class UnsignedTypes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UnsignedTypes f49599a = new UnsignedTypes();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f49600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f49601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HashMap f49602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap f49603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap f49604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set f49605g;

    static {
        UnsignedType[] unsignedTypeArrValues = UnsignedType.values();
        ArrayList arrayList = new ArrayList(unsignedTypeArrValues.length);
        for (UnsignedType unsignedType : unsignedTypeArrValues) {
            arrayList.add(unsignedType.l());
        }
        f49600b = CollectionsKt___CollectionsKt.W0(arrayList);
        UnsignedArrayType[] unsignedArrayTypeArrValues = UnsignedArrayType.values();
        ArrayList arrayList2 = new ArrayList(unsignedArrayTypeArrValues.length);
        for (UnsignedArrayType unsignedArrayType : unsignedArrayTypeArrValues) {
            arrayList2.add(unsignedArrayType.g());
        }
        f49601c = CollectionsKt___CollectionsKt.W0(arrayList2);
        f49602d = new HashMap();
        f49603e = new HashMap();
        f49604f = t.k(TuplesKt.a(UnsignedArrayType.UBYTEARRAY, Name.m("ubyteArrayOf")), TuplesKt.a(UnsignedArrayType.USHORTARRAY, Name.m("ushortArrayOf")), TuplesKt.a(UnsignedArrayType.UINTARRAY, Name.m("uintArrayOf")), TuplesKt.a(UnsignedArrayType.ULONGARRAY, Name.m("ulongArrayOf")));
        UnsignedType[] unsignedTypeArrValues2 = UnsignedType.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (UnsignedType unsignedType2 : unsignedTypeArrValues2) {
            linkedHashSet.add(unsignedType2.g().h());
        }
        f49605g = linkedHashSet;
        for (UnsignedType unsignedType3 : UnsignedType.values()) {
            f49602d.put(unsignedType3.g(), unsignedType3.k());
            f49603e.put(unsignedType3.k(), unsignedType3.g());
        }
    }

    private UnsignedTypes() {
    }

    public static final boolean d(KotlinType type) {
        ClassifierDescriptor classifierDescriptorC;
        Intrinsics.j(type, "type");
        if (TypeUtils.w(type) || (classifierDescriptorC = type.H0().c()) == null) {
            return false;
        }
        return f49599a.c(classifierDescriptorC);
    }

    public final ClassId a(ClassId arrayClassId) {
        Intrinsics.j(arrayClassId, "arrayClassId");
        return (ClassId) f49602d.get(arrayClassId);
    }

    public final boolean b(Name name) {
        Intrinsics.j(name, "name");
        return f49605g.contains(name);
    }

    public final boolean c(DeclarationDescriptor descriptor) {
        Intrinsics.j(descriptor, "descriptor");
        DeclarationDescriptor declarationDescriptorB = descriptor.b();
        return (declarationDescriptorB instanceof PackageFragmentDescriptor) && Intrinsics.e(((PackageFragmentDescriptor) declarationDescriptorB).d(), StandardNames.A) && f49600b.contains(descriptor.getName());
    }
}
