package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public final class TypeAliasExpansion {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f52249e = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeAliasExpansion f52250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeAliasDescriptor f52251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f52252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f52253d;

    @SourceDebugExtension({"SMAP\nTypeAliasExpansion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasExpansion.kt\norg/jetbrains/kotlin/types/TypeAliasExpansion$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1557#2:44\n1628#2,3:45\n*S KotlinDebug\n*F\n+ 1 TypeAliasExpansion.kt\norg/jetbrains/kotlin/types/TypeAliasExpansion$Companion\n*L\n34#1:44\n34#1:45,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TypeAliasExpansion a(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List arguments) {
            Intrinsics.j(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.j(arguments, "arguments");
            List parameters = typeAliasDescriptor.k().getParameters();
            Intrinsics.i(parameters, "getParameters(...)");
            List list = parameters;
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TypeParameterDescriptor) it.next()).a());
            }
            return new TypeAliasExpansion(typeAliasExpansion, typeAliasDescriptor, arguments, kotlin.collections.t.s(CollectionsKt___CollectionsKt.Z0(arrayList, arguments)), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ TypeAliasExpansion(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeAliasExpansion, typeAliasDescriptor, list, map);
    }

    public final List a() {
        return this.f52252c;
    }

    public final TypeAliasDescriptor b() {
        return this.f52251b;
    }

    public final TypeProjection c(TypeConstructor constructor) {
        Intrinsics.j(constructor, "constructor");
        ClassifierDescriptor classifierDescriptorC = constructor.c();
        if (classifierDescriptorC instanceof TypeParameterDescriptor) {
            return (TypeProjection) this.f52253d.get(classifierDescriptorC);
        }
        return null;
    }

    public final boolean d(TypeAliasDescriptor descriptor) {
        TypeAliasExpansion typeAliasExpansion;
        Intrinsics.j(descriptor, "descriptor");
        return Intrinsics.e(this.f52251b, descriptor) || ((typeAliasExpansion = this.f52250a) != null && typeAliasExpansion.d(descriptor));
    }

    private TypeAliasExpansion(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List list, Map map) {
        this.f52250a = typeAliasExpansion;
        this.f52251b = typeAliasDescriptor;
        this.f52252c = list;
        this.f52253d = map;
    }
}
