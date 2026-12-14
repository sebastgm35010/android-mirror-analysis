package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Collection;
import kotlin.collections.w;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJavaToKotlinClassMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaToKotlinClassMapper.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMapper\n*L\n1#1,80:1\n75#1,3:81\n75#1,3:84\n*S KotlinDebug\n*F\n+ 1 JavaToKotlinClassMapper.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMapper\n*L\n59#1:81,3\n65#1:84,3\n*E\n"})
public final class JavaToKotlinClassMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JavaToKotlinClassMapper f49663a = new JavaToKotlinClassMapper();

    private JavaToKotlinClassMapper() {
    }

    public static /* synthetic */ ClassDescriptor f(JavaToKotlinClassMapper javaToKotlinClassMapper, FqName fqName, KotlinBuiltIns kotlinBuiltIns, Integer num, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            num = null;
        }
        return javaToKotlinClassMapper.e(fqName, kotlinBuiltIns, num);
    }

    public final ClassDescriptor a(ClassDescriptor mutable) {
        Intrinsics.j(mutable, "mutable");
        FqName fqNameO = JavaToKotlinClassMap.f49643a.o(DescriptorUtils.m(mutable));
        if (fqNameO != null) {
            ClassDescriptor classDescriptorO = DescriptorUtilsKt.m(mutable).o(fqNameO);
            Intrinsics.i(classDescriptorO, "getBuiltInClassByFqName(...)");
            return classDescriptorO;
        }
        throw new IllegalArgumentException("Given class " + mutable + " is not a mutable collection");
    }

    public final ClassDescriptor b(ClassDescriptor readOnly) {
        Intrinsics.j(readOnly, "readOnly");
        FqName fqNameP = JavaToKotlinClassMap.f49643a.p(DescriptorUtils.m(readOnly));
        if (fqNameP != null) {
            ClassDescriptor classDescriptorO = DescriptorUtilsKt.m(readOnly).o(fqNameP);
            Intrinsics.i(classDescriptorO, "getBuiltInClassByFqName(...)");
            return classDescriptorO;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    public final boolean c(ClassDescriptor mutable) {
        Intrinsics.j(mutable, "mutable");
        return JavaToKotlinClassMap.f49643a.k(DescriptorUtils.m(mutable));
    }

    public final boolean d(ClassDescriptor readOnly) {
        Intrinsics.j(readOnly, "readOnly");
        return JavaToKotlinClassMap.f49643a.l(DescriptorUtils.m(readOnly));
    }

    public final ClassDescriptor e(FqName fqName, KotlinBuiltIns builtIns, Integer num) {
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(builtIns, "builtIns");
        ClassId classIdM = (num == null || !Intrinsics.e(fqName, JavaToKotlinClassMap.f49643a.h())) ? JavaToKotlinClassMap.f49643a.m(fqName) : StandardNames.a(num.intValue());
        if (classIdM != null) {
            return builtIns.o(classIdM.a());
        }
        return null;
    }

    public final Collection g(FqName fqName, KotlinBuiltIns builtIns) {
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(builtIns, "builtIns");
        ClassDescriptor classDescriptorF = f(this, fqName, builtIns, null, 4, null);
        if (classDescriptorF == null) {
            return x.e();
        }
        FqName fqNameP = JavaToKotlinClassMap.f49643a.p(DescriptorUtilsKt.p(classDescriptorF));
        return fqNameP == null ? w.d(classDescriptorF) : kotlin.collections.f.n(classDescriptorF, builtIns.o(fqNameP));
    }
}
