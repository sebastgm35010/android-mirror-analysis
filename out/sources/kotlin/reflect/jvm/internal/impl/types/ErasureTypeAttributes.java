package kotlin.reflect.jvm.internal.impl.types;

import java.util.Set;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nErasureTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErasureTypeAttributes.kt\norg/jetbrains/kotlin/types/ErasureTypeAttributes\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
public class ErasureTypeAttributes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeUsage f52211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f52212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SimpleType f52213c;

    public ErasureTypeAttributes(TypeUsage howThisTypeIsUsed, Set set, SimpleType simpleType) {
        Intrinsics.j(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f52211a = howThisTypeIsUsed;
        this.f52212b = set;
        this.f52213c = simpleType;
    }

    public SimpleType a() {
        return this.f52213c;
    }

    public TypeUsage b() {
        return this.f52211a;
    }

    public Set c() {
        return this.f52212b;
    }

    public ErasureTypeAttributes d(TypeParameterDescriptor typeParameter) {
        Set setD;
        Intrinsics.j(typeParameter, "typeParameter");
        TypeUsage typeUsageB = b();
        Set setC = c();
        if (setC == null || (setD = y.l(setC, typeParameter)) == null) {
            setD = kotlin.collections.w.d(typeParameter);
        }
        return new ErasureTypeAttributes(typeUsageB, setD, a());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ErasureTypeAttributes)) {
            return false;
        }
        ErasureTypeAttributes erasureTypeAttributes = (ErasureTypeAttributes) obj;
        return Intrinsics.e(erasureTypeAttributes.a(), a()) && erasureTypeAttributes.b() == b();
    }

    public int hashCode() {
        SimpleType simpleTypeA = a();
        int iHashCode = simpleTypeA != null ? simpleTypeA.hashCode() : 0;
        return iHashCode + (iHashCode * 31) + b().hashCode();
    }
}
