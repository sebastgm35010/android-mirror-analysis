package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nutil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 util.kt\norg/jetbrains/kotlin/load/java/descriptors/UtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1557#2:69\n1628#2,3:70\n*S KotlinDebug\n*F\n+ 1 util.kt\norg/jetbrains/kotlin/load/java/descriptors/UtilKt\n*L\n40#1:69\n40#1:70,3\n*E\n"})
public final class UtilKt {
    public static final List a(Collection newValueParameterTypes, Collection oldValueParameters, CallableDescriptor newOwner) {
        Intrinsics.j(newValueParameterTypes, "newValueParameterTypes");
        Intrinsics.j(oldValueParameters, "oldValueParameters");
        Intrinsics.j(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        List listZ0 = CollectionsKt___CollectionsKt.Z0(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(g.v(listZ0, 10));
        for (Iterator it = listZ0.iterator(); it.hasNext(); it = it) {
            Pair pair = (Pair) it.next();
            KotlinType kotlinType = (KotlinType) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) pair.getSecond();
            int index = valueParameterDescriptor.getIndex();
            Annotations annotations = valueParameterDescriptor.getAnnotations();
            Name name = valueParameterDescriptor.getName();
            Intrinsics.i(name, "getName(...)");
            boolean zN = valueParameterDescriptor.N();
            boolean zU0 = valueParameterDescriptor.u0();
            boolean zS0 = valueParameterDescriptor.s0();
            KotlinType kotlinTypeK = valueParameterDescriptor.x0() != null ? DescriptorUtilsKt.s(newOwner).m().k(kotlinType) : null;
            SourceElement source = valueParameterDescriptor.getSource();
            Intrinsics.i(source, "getSource(...)");
            arrayList.add(new ValueParameterDescriptorImpl(newOwner, null, index, annotations, name, kotlinType, zN, zU0, zS0, kotlinTypeK, source));
        }
        return arrayList;
    }

    public static final LazyJavaStaticClassScope b(ClassDescriptor classDescriptor) {
        Intrinsics.j(classDescriptor, "<this>");
        ClassDescriptor classDescriptorX = DescriptorUtilsKt.x(classDescriptor);
        if (classDescriptorX == null) {
            return null;
        }
        MemberScope memberScopeP0 = classDescriptorX.p0();
        LazyJavaStaticClassScope lazyJavaStaticClassScope = memberScopeP0 instanceof LazyJavaStaticClassScope ? (LazyJavaStaticClassScope) memberScopeP0 : null;
        return lazyJavaStaticClassScope == null ? b(classDescriptorX) : lazyJavaStaticClassScope;
    }
}
