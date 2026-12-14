package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.Set;
import kotlin.collections.w;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaTypeAttributes extends ErasureTypeAttributes {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TypeUsage f50515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JavaTypeFlexibility f50516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f50517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f50518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f50519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SimpleType f50520i;

    public /* synthetic */ JavaTypeAttributes(TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z6, boolean z7, Set set, SimpleType simpleType, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeUsage, (i7 & 2) != 0 ? JavaTypeFlexibility.INFLEXIBLE : javaTypeFlexibility, (i7 & 4) != 0 ? false : z6, (i7 & 8) != 0 ? false : z7, (i7 & 16) != 0 ? null : set, (i7 & 32) != 0 ? null : simpleType);
    }

    public static /* synthetic */ JavaTypeAttributes f(JavaTypeAttributes javaTypeAttributes, TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z6, boolean z7, Set set, SimpleType simpleType, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            typeUsage = javaTypeAttributes.f50515d;
        }
        if ((i7 & 2) != 0) {
            javaTypeFlexibility = javaTypeAttributes.f50516e;
        }
        JavaTypeFlexibility javaTypeFlexibility2 = javaTypeFlexibility;
        if ((i7 & 4) != 0) {
            z6 = javaTypeAttributes.f50517f;
        }
        boolean z8 = z6;
        if ((i7 & 8) != 0) {
            z7 = javaTypeAttributes.f50518g;
        }
        boolean z9 = z7;
        if ((i7 & 16) != 0) {
            set = javaTypeAttributes.f50519h;
        }
        Set set2 = set;
        if ((i7 & 32) != 0) {
            simpleType = javaTypeAttributes.f50520i;
        }
        return javaTypeAttributes.e(typeUsage, javaTypeFlexibility2, z8, z9, set2, simpleType);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    public SimpleType a() {
        return this.f50520i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    public TypeUsage b() {
        return this.f50515d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    public Set c() {
        return this.f50519h;
    }

    public final JavaTypeAttributes e(TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean z6, boolean z7, Set set, SimpleType simpleType) {
        Intrinsics.j(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.j(flexibility, "flexibility");
        return new JavaTypeAttributes(howThisTypeIsUsed, flexibility, z6, z7, set, simpleType);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    public boolean equals(Object obj) {
        if (!(obj instanceof JavaTypeAttributes)) {
            return false;
        }
        JavaTypeAttributes javaTypeAttributes = (JavaTypeAttributes) obj;
        return Intrinsics.e(javaTypeAttributes.a(), a()) && javaTypeAttributes.b() == b() && javaTypeAttributes.f50516e == this.f50516e && javaTypeAttributes.f50517f == this.f50517f && javaTypeAttributes.f50518g == this.f50518g;
    }

    public final JavaTypeFlexibility g() {
        return this.f50516e;
    }

    public final boolean h() {
        return this.f50518g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    public int hashCode() {
        SimpleType simpleTypeA = a();
        int iHashCode = simpleTypeA != null ? simpleTypeA.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f50516e.hashCode();
        int i7 = iHashCode3 + (iHashCode3 * 31) + (this.f50517f ? 1 : 0);
        return i7 + (i7 * 31) + (this.f50518g ? 1 : 0);
    }

    public final boolean i() {
        return this.f50517f;
    }

    public final JavaTypeAttributes j(boolean z6) {
        return f(this, null, null, z6, false, null, null, 59, null);
    }

    public JavaTypeAttributes k(SimpleType simpleType) {
        return f(this, null, null, false, false, null, simpleType, 31, null);
    }

    public final JavaTypeAttributes l(JavaTypeFlexibility flexibility) {
        Intrinsics.j(flexibility, "flexibility");
        return f(this, null, flexibility, false, false, null, null, 61, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public JavaTypeAttributes d(TypeParameterDescriptor typeParameter) {
        Intrinsics.j(typeParameter, "typeParameter");
        return f(this, null, null, false, false, c() != null ? y.l(c(), typeParameter) : w.d(typeParameter), null, 47, null);
    }

    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f50515d + ", flexibility=" + this.f50516e + ", isRaw=" + this.f50517f + ", isForAnnotationParameter=" + this.f50518g + ", visitedTypeParameters=" + this.f50519h + ", defaultType=" + this.f50520i + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaTypeAttributes(TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean z6, boolean z7, Set set, SimpleType simpleType) {
        super(howThisTypeIsUsed, set, simpleType);
        Intrinsics.j(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.j(flexibility, "flexibility");
        this.f50515d = howThisTypeIsUsed;
        this.f50516e = flexibility;
        this.f50517f = z6;
        this.f50518g = z7;
        this.f50519h = set;
        this.f50520i = simpleType;
    }
}
