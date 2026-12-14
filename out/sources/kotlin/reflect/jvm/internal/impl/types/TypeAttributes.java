package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.jvm.internal.impl.util.ArrayMap;
import kotlin.reflect.jvm.internal.impl.util.AttributeArrayOwner;
import kotlin.reflect.jvm.internal.impl.util.TypeRegistry;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n105#1,9:134\n105#1,9:143\n105#1,9:152\n774#2:161\n865#2,2:162\n*S KotlinDebug\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes\n*L\n74#1:134,9\n78#1:143,9\n82#1:152,9\n99#1:161\n99#1:162,2\n*E\n"})
public final class TypeAttributes extends AttributeArrayOwner<TypeAttribute<?>, TypeAttribute<?>> implements Iterable<TypeAttribute<?>>, KMappedMarker {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Companion f52255f0 = new Companion(null);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final TypeAttributes f52256g0 = new TypeAttributes(kotlin.collections.f.k());

    @SourceDebugExtension({"SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
    public static final class Companion extends TypeRegistry<TypeAttribute<?>, TypeAttribute<?>> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.TypeRegistry
        public int b(ConcurrentHashMap concurrentHashMap, String key, Function1 compute) {
            int iIntValue;
            Intrinsics.j(concurrentHashMap, "<this>");
            Intrinsics.j(key, "key");
            Intrinsics.j(compute, "compute");
            Integer num = (Integer) concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = (Integer) concurrentHashMap.get(key);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        Object objInvoke = compute.invoke(key);
                        concurrentHashMap.putIfAbsent(key, Integer.valueOf(((Number) objInvoke).intValue()));
                        iIntValue = ((Number) objInvoke).intValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iIntValue;
        }

        public final TypeAttributes i(List attributes) {
            Intrinsics.j(attributes, "attributes");
            return attributes.isEmpty() ? j() : new TypeAttributes(attributes, null);
        }

        public final TypeAttributes j() {
            return TypeAttributes.f52256g0;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TypeAttributes(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    protected TypeRegistry g() {
        return f52255f0;
    }

    public final TypeAttributes o(TypeAttributes other) {
        TypeAttribute typeAttributeA;
        Intrinsics.j(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f52255f0.g().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TypeAttribute typeAttribute = (TypeAttribute) e().get(iIntValue);
            TypeAttribute typeAttribute2 = (TypeAttribute) other.e().get(iIntValue);
            if (typeAttribute == null) {
                typeAttributeA = typeAttribute2 != null ? typeAttribute2.a(typeAttribute) : null;
            } else {
                typeAttributeA = typeAttribute.a(typeAttribute2);
            }
            CollectionsKt.a(arrayList, typeAttributeA);
        }
        return f52255f0.i(arrayList);
    }

    public final boolean p(TypeAttribute attribute) {
        Intrinsics.j(attribute, "attribute");
        return e().get(f52255f0.e(attribute.b())) != null;
    }

    public final TypeAttributes q(TypeAttributes other) {
        TypeAttribute typeAttributeC;
        Intrinsics.j(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f52255f0.g().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TypeAttribute typeAttribute = (TypeAttribute) e().get(iIntValue);
            TypeAttribute typeAttribute2 = (TypeAttribute) other.e().get(iIntValue);
            if (typeAttribute == null) {
                typeAttributeC = typeAttribute2 != null ? typeAttribute2.c(typeAttribute) : null;
            } else {
                typeAttributeC = typeAttribute.c(typeAttribute2);
            }
            CollectionsKt.a(arrayList, typeAttributeC);
        }
        return f52255f0.i(arrayList);
    }

    public final TypeAttributes r(TypeAttribute attribute) {
        Intrinsics.j(attribute, "attribute");
        if (p(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new TypeAttributes(attribute);
        }
        return f52255f0.i(CollectionsKt___CollectionsKt.B0(CollectionsKt___CollectionsKt.S0(this), attribute));
    }

    public final TypeAttributes s(TypeAttribute attribute) {
        Intrinsics.j(attribute, "attribute");
        if (isEmpty()) {
            return this;
        }
        ArrayMap arrayMapE = e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayMapE) {
            if (!Intrinsics.e((TypeAttribute) obj, attribute)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() == e().e() ? this : f52255f0.i(arrayList);
    }

    private TypeAttributes(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TypeAttribute typeAttribute = (TypeAttribute) it.next();
            k(typeAttribute.b(), typeAttribute);
        }
    }

    private TypeAttributes(TypeAttribute typeAttribute) {
        this(kotlin.collections.e.e(typeAttribute));
    }
}
