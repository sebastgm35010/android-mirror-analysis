package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
public final class ReflectJavaClassFinder implements JavaClassFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f50056a;

    public ReflectJavaClassFinder(ClassLoader classLoader) {
        Intrinsics.j(classLoader, "classLoader");
        this.f50056a = classLoader;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    public Set a(FqName packageFqName) {
        Intrinsics.j(packageFqName, "packageFqName");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    public JavaClass b(JavaClassFinder.Request request) {
        Intrinsics.j(request, "request");
        ClassId classIdA = request.a();
        FqName fqNameF = classIdA.f();
        String strB = classIdA.g().b();
        Intrinsics.i(strB, "asString(...)");
        String strD = m.D(strB, '.', '$', false, 4, null);
        if (!fqNameF.d()) {
            strD = fqNameF.b() + '.' + strD;
        }
        Class clsA = ReflectJavaClassFinderKt.a(this.f50056a, strD);
        if (clsA != null) {
            return new ReflectJavaClass(clsA);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    public JavaPackage c(FqName fqName, boolean z6) {
        Intrinsics.j(fqName, "fqName");
        return new ReflectJavaPackage(fqName);
    }
}
