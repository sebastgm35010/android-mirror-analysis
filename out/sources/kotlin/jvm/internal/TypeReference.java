package kotlin.jvm.internal;

import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bc;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.4")
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B1\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010)\u001a\u00020\u000e¢\u0006\u0004\b1\u00102B'\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018\u0012\u0006\u00100\u001a\u00020\u0002¢\u0006\u0004\b1\u00103J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u0004\u0018\u00010\u00018\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R \u0010)\u001a\u00020\u000e8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b(\u0010#\u001a\u0004\b'\u0010\u0010R\u001c\u0010-\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00100\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00066"}, d2 = {"Lkotlin/jvm/internal/TypeReference;", "Lkotlin/reflect/KType;", "", "convertPrimitiveToWrapper", "", bc.aL, "(Z)Ljava/lang/String;", "Lkotlin/reflect/KTypeProjection;", "b", "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lkotlin/reflect/KClassifier;", "Lkotlin/reflect/KClassifier;", bc.aI, "()Lkotlin/reflect/KClassifier;", "classifier", "", "f0", "Ljava/util/List;", "getArguments", "()Ljava/util/List;", "arguments", "g0", "Lkotlin/reflect/KType;", "getPlatformTypeUpperBound$kotlin_stdlib", "()Lkotlin/reflect/KType;", "getPlatformTypeUpperBound$kotlin_stdlib$annotations", "()V", "platformTypeUpperBound", "h0", "I", "getFlags$kotlin_stdlib", "getFlags$kotlin_stdlib$annotations", "flags", "Ljava/lang/Class;", "d", "(Ljava/lang/Class;)Ljava/lang/String;", "arrayClassName", "e", "()Z", "isMarkedNullable", "<init>", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Lkotlin/reflect/KType;I)V", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Z)V", "i0", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
public final class TypeReference implements KType {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final KClassifier classifier;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private final List arguments;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private final KType platformTypeUpperBound;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private final int flags;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49137a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49137a = iArr;
        }
    }

    static final class a extends Lambda implements Function1 {
        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(KTypeProjection it) {
            Intrinsics.j(it, "it");
            return TypeReference.this.b(it);
        }
    }

    public TypeReference(KClassifier classifier, List arguments, KType kType, int i7) {
        Intrinsics.j(classifier, "classifier");
        Intrinsics.j(arguments, "arguments");
        this.classifier = classifier;
        this.arguments = arguments;
        this.platformTypeUpperBound = kType;
        this.flags = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String b(KTypeProjection kTypeProjection) {
        String strValueOf;
        if (kTypeProjection.d() == null) {
            return "*";
        }
        KType kTypeC = kTypeProjection.c();
        TypeReference typeReference = kTypeC instanceof TypeReference ? (TypeReference) kTypeC : null;
        if (typeReference == null || (strValueOf = typeReference.c(true)) == null) {
            strValueOf = String.valueOf(kTypeProjection.c());
        }
        int i7 = WhenMappings.f49137a[kTypeProjection.d().ordinal()];
        if (i7 == 1) {
            return strValueOf;
        }
        if (i7 == 2) {
            return "in " + strValueOf;
        }
        if (i7 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + strValueOf;
    }

    private final String c(boolean convertPrimitiveToWrapper) {
        String name;
        KClassifier classifier = getClassifier();
        KClass kClass = classifier instanceof KClass ? (KClass) classifier : null;
        Class clsB = kClass != null ? JvmClassMappingKt.b(kClass) : null;
        if (clsB == null) {
            name = getClassifier().toString();
        } else if ((this.flags & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsB.isArray()) {
            name = d(clsB);
        } else if (convertPrimitiveToWrapper && clsB.isPrimitive()) {
            KClassifier classifier2 = getClassifier();
            Intrinsics.h(classifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = JvmClassMappingKt.c((KClass) classifier2).getName();
        } else {
            name = clsB.getName();
        }
        String str = name + (getArguments().isEmpty() ? "" : CollectionsKt___CollectionsKt.p0(getArguments(), SearchAddress.SEPARATOR, "<", ">", 0, null, new a(), 24, null)) + (e() ? "?" : "");
        KType kType = this.platformTypeUpperBound;
        if (!(kType instanceof TypeReference)) {
            return str;
        }
        String strC = ((TypeReference) kType).c(true);
        if (Intrinsics.e(strC, str)) {
            return str;
        }
        if (Intrinsics.e(strC, str + '?')) {
            return str + '!';
        }
        return '(' + str + ".." + strC + ')';
    }

    private final String d(Class cls) {
        if (Intrinsics.e(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (Intrinsics.e(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (Intrinsics.e(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (Intrinsics.e(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (Intrinsics.e(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (Intrinsics.e(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (Intrinsics.e(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return Intrinsics.e(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    public boolean e() {
        return (this.flags & 1) != 0;
    }

    public boolean equals(Object other) {
        if (other instanceof TypeReference) {
            TypeReference typeReference = (TypeReference) other;
            if (Intrinsics.e(getClassifier(), typeReference.getClassifier()) && Intrinsics.e(getArguments(), typeReference.getArguments()) && Intrinsics.e(this.platformTypeUpperBound, typeReference.platformTypeUpperBound) && this.flags == typeReference.flags) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KType
    public List getArguments() {
        return this.arguments;
    }

    public int hashCode() {
        return (((getClassifier().hashCode() * 31) + getArguments().hashCode()) * 31) + Integer.hashCode(this.flags);
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: i, reason: from getter */
    public KClassifier getClassifier() {
        return this.classifier;
    }

    public String toString() {
        return c(false) + " (Kotlin reflection is not available)";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeReference(KClassifier classifier, List arguments, boolean z6) {
        this(classifier, arguments, null, z6 ? 1 : 0);
        Intrinsics.j(classifier, "classifier");
        Intrinsics.j(arguments, "arguments");
    }
}
