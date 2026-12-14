package kotlin.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
final class a implements GenericArrayType, Type {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f49246b;

    public a(Type elementType) {
        Intrinsics.j(elementType, "elementType");
        this.f49246b = elementType;
    }

    public boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && Intrinsics.e(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.f49246b;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        return TypesJVMKt.h(this.f49246b) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    public int hashCode() {
        return getGenericComponentType().hashCode();
    }

    public String toString() {
        return getTypeName();
    }
}
