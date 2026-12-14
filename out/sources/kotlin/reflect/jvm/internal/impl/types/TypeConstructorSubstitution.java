package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TypeConstructorSubstitution extends TypeSubstitution {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f52271c = new Companion(null);

    @SourceDebugExtension({"SMAP\nTypeSubstitution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/TypeConstructorSubstitution$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1557#2:208\n1628#2,3:209\n*S KotlinDebug\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/TypeConstructorSubstitution$Companion\n*L\n96#1:208\n96#1:209,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ TypeConstructorSubstitution e(Companion companion, Map map, boolean z6, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                z6 = false;
            }
            return companion.d(map, z6);
        }

        public final TypeSubstitution a(KotlinType kotlinType) {
            Intrinsics.j(kotlinType, "kotlinType");
            return b(kotlinType.H0(), kotlinType.F0());
        }

        public final TypeSubstitution b(TypeConstructor typeConstructor, List arguments) {
            Intrinsics.j(typeConstructor, "typeConstructor");
            Intrinsics.j(arguments, "arguments");
            List parameters = typeConstructor.getParameters();
            Intrinsics.i(parameters, "getParameters(...)");
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) CollectionsKt___CollectionsKt.t0(parameters);
            if (typeParameterDescriptor == null || !typeParameterDescriptor.B()) {
                return new IndexedParametersSubstitution(parameters, arguments);
            }
            List parameters2 = typeConstructor.getParameters();
            Intrinsics.i(parameters2, "getParameters(...)");
            List list = parameters2;
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TypeParameterDescriptor) it.next()).k());
            }
            return e(this, kotlin.collections.t.s(CollectionsKt___CollectionsKt.Z0(arrayList, arguments)), false, 2, null);
        }

        public final TypeConstructorSubstitution c(Map map) {
            Intrinsics.j(map, "map");
            return e(this, map, false, 2, null);
        }

        public final TypeConstructorSubstitution d(final Map map, final boolean z6) {
            Intrinsics.j(map, "map");
            return new TypeConstructorSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution$Companion$createByConstructorsMap$1
                @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                public boolean a() {
                    return z6;
                }

                @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                public boolean f() {
                    return map.isEmpty();
                }

                @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution
                public TypeProjection k(TypeConstructor key) {
                    Intrinsics.j(key, "key");
                    return (TypeProjection) map.get(key);
                }
            };
        }

        private Companion() {
        }
    }

    public static final TypeSubstitution i(TypeConstructor typeConstructor, List list) {
        return f52271c.b(typeConstructor, list);
    }

    public static final TypeConstructorSubstitution j(Map map) {
        return f52271c.c(map);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    public TypeProjection e(KotlinType key) {
        Intrinsics.j(key, "key");
        return k(key.H0());
    }

    public abstract TypeProjection k(TypeConstructor typeConstructor);
}
