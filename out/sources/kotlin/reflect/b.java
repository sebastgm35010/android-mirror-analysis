package kotlin.reflect;

import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class b implements ParameterizedType, Type {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f49247b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Type f49248f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Type[] f49249g0;

    /* synthetic */ class a extends FunctionReferenceImpl implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f49250b = new a();

        a() {
            super(1, TypesJVMKt.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Type p6) {
            Intrinsics.j(p6, "p0");
            return TypesJVMKt.h(p6);
        }
    }

    public b(Class rawType, Type type, List typeArguments) {
        Intrinsics.j(rawType, "rawType");
        Intrinsics.j(typeArguments, "typeArguments");
        this.f49247b = rawType;
        this.f49248f0 = type;
        this.f49249g0 = (Type[]) typeArguments.toArray(new Type[0]);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            if (Intrinsics.e(this.f49247b, parameterizedType.getRawType()) && Intrinsics.e(this.f49248f0, parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f49249g0;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f49248f0;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f49247b;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() throws IOException {
        StringBuilder sb = new StringBuilder();
        Type type = this.f49248f0;
        if (type != null) {
            sb.append(TypesJVMKt.h(type));
            sb.append("$");
            sb.append(this.f49247b.getSimpleName());
        } else {
            sb.append(TypesJVMKt.h(this.f49247b));
        }
        Type[] typeArr = this.f49249g0;
        if (!(typeArr.length == 0)) {
            ArraysKt___ArraysKt.X(typeArr, sb, (null & 2) != 0 ? SearchAddress.SEPARATOR : null, (null & 4) != 0 ? "" : "<", (null & 8) == 0 ? ">" : "", (null & 16) != 0 ? -1 : 0, (null & 32) != 0 ? "..." : null, (null & 64) != 0 ? null : a.f49250b);
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public int hashCode() {
        int iHashCode = this.f49247b.hashCode();
        Type type = this.f49248f0;
        return (iHashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(getActualTypeArguments());
    }

    public String toString() {
        return getTypeName();
    }
}
