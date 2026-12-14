package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes7.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f50069a = new a();

    private a() {
    }

    private final ClassLiteralValue a(Class cls) {
        int i7 = 0;
        while (cls.isArray()) {
            i7++;
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            ClassId classIdE = ReflectClassUtilKt.e(cls);
            ClassId classIdM = JavaToKotlinClassMap.f49643a.m(classIdE.a());
            if (classIdM != null) {
                classIdE = classIdM;
            }
            return new ClassLiteralValue(classIdE, i7);
        }
        if (!Intrinsics.e(cls, Void.TYPE)) {
            PrimitiveType primitiveTypeK = JvmPrimitiveType.b(cls.getName()).k();
            Intrinsics.i(primitiveTypeK, "getPrimitiveType(...)");
            return i7 > 0 ? new ClassLiteralValue(ClassId.f51393d.c(primitiveTypeK.k()), i7 - 1) : new ClassLiteralValue(ClassId.f51393d.c(primitiveTypeK.n()), i7);
        }
        ClassId.Companion companion = ClassId.f51393d;
        FqName fqNameL = StandardNames.FqNames.f49556f.l();
        Intrinsics.i(fqNameL, "toSafe(...)");
        return new ClassLiteralValue(companion.c(fqNameL), i7);
    }

    private final void c(Class cls, KotlinJvmBinaryClass.MemberVisitor memberVisitor) throws InvocationTargetException {
        Iterator itA = ArrayIteratorKt.a(cls.getDeclaredConstructors());
        while (itA.hasNext()) {
            Constructor constructor = (Constructor) itA.next();
            Name name = SpecialNames.f51422j;
            b bVar = b.f50070a;
            Intrinsics.g(constructor);
            KotlinJvmBinaryClass.MethodAnnotationVisitor methodAnnotationVisitorA = memberVisitor.a(name, bVar.a(constructor));
            if (methodAnnotationVisitorA != null) {
                Iterator itA2 = ArrayIteratorKt.a(constructor.getDeclaredAnnotations());
                while (itA2.hasNext()) {
                    Annotation annotation = (Annotation) itA2.next();
                    Intrinsics.g(annotation);
                    f(methodAnnotationVisitorA, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                Intrinsics.g(parameterAnnotations);
                if (!(parameterAnnotations.length == 0)) {
                    int length = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length2 = parameterAnnotations.length;
                    for (int i7 = 0; i7 < length2; i7++) {
                        Iterator itA3 = ArrayIteratorKt.a(parameterAnnotations[i7]);
                        while (itA3.hasNext()) {
                            Annotation annotation2 = (Annotation) itA3.next();
                            Class clsB = JvmClassMappingKt.b(JvmClassMappingKt.a(annotation2));
                            ClassId classIdE = ReflectClassUtilKt.e(clsB);
                            Intrinsics.g(annotation2);
                            KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorB = methodAnnotationVisitorA.b(i7 + length, classIdE, new ReflectAnnotationSource(annotation2));
                            if (annotationArgumentVisitorB != null) {
                                f50069a.h(annotationArgumentVisitorB, annotation2, clsB);
                            }
                        }
                    }
                }
                methodAnnotationVisitorA.a();
            }
        }
    }

    private final void d(Class cls, KotlinJvmBinaryClass.MemberVisitor memberVisitor) throws InvocationTargetException {
        Iterator itA = ArrayIteratorKt.a(cls.getDeclaredFields());
        while (itA.hasNext()) {
            Field field = (Field) itA.next();
            Name nameM = Name.m(field.getName());
            Intrinsics.i(nameM, "identifier(...)");
            b bVar = b.f50070a;
            Intrinsics.g(field);
            KotlinJvmBinaryClass.AnnotationVisitor annotationVisitorB = memberVisitor.b(nameM, bVar.b(field), null);
            if (annotationVisitorB != null) {
                Iterator itA2 = ArrayIteratorKt.a(field.getDeclaredAnnotations());
                while (itA2.hasNext()) {
                    Annotation annotation = (Annotation) itA2.next();
                    Intrinsics.g(annotation);
                    f(annotationVisitorB, annotation);
                }
                annotationVisitorB.a();
            }
        }
    }

    private final void e(Class cls, KotlinJvmBinaryClass.MemberVisitor memberVisitor) throws InvocationTargetException {
        Iterator itA = ArrayIteratorKt.a(cls.getDeclaredMethods());
        while (itA.hasNext()) {
            Method method = (Method) itA.next();
            Name nameM = Name.m(method.getName());
            Intrinsics.i(nameM, "identifier(...)");
            b bVar = b.f50070a;
            Intrinsics.g(method);
            KotlinJvmBinaryClass.MethodAnnotationVisitor methodAnnotationVisitorA = memberVisitor.a(nameM, bVar.c(method));
            if (methodAnnotationVisitorA != null) {
                Iterator itA2 = ArrayIteratorKt.a(method.getDeclaredAnnotations());
                while (itA2.hasNext()) {
                    Annotation annotation = (Annotation) itA2.next();
                    Intrinsics.g(annotation);
                    f(methodAnnotationVisitorA, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                Intrinsics.i(parameterAnnotations, "getParameterAnnotations(...)");
                Annotation[][] annotationArr = parameterAnnotations;
                int length = annotationArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    Iterator itA3 = ArrayIteratorKt.a(annotationArr[i7]);
                    while (itA3.hasNext()) {
                        Annotation annotation2 = (Annotation) itA3.next();
                        Class clsB = JvmClassMappingKt.b(JvmClassMappingKt.a(annotation2));
                        ClassId classIdE = ReflectClassUtilKt.e(clsB);
                        Intrinsics.g(annotation2);
                        KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorB = methodAnnotationVisitorA.b(i7, classIdE, new ReflectAnnotationSource(annotation2));
                        if (annotationArgumentVisitorB != null) {
                            f50069a.h(annotationArgumentVisitorB, annotation2, clsB);
                        }
                    }
                }
                methodAnnotationVisitorA.a();
            }
        }
    }

    private final void f(KotlinJvmBinaryClass.AnnotationVisitor annotationVisitor, Annotation annotation) throws InvocationTargetException {
        Class clsB = JvmClassMappingKt.b(JvmClassMappingKt.a(annotation));
        KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorC = annotationVisitor.c(ReflectClassUtilKt.e(clsB), new ReflectAnnotationSource(annotation));
        if (annotationArgumentVisitorC != null) {
            f50069a.h(annotationArgumentVisitorC, annotation, clsB);
        }
    }

    private final void g(KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitor, Name name, Object obj) throws InvocationTargetException {
        Class<?> enclosingClass = obj.getClass();
        if (Intrinsics.e(enclosingClass, Class.class)) {
            Intrinsics.h(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            annotationArgumentVisitor.d(name, a((Class) obj));
            return;
        }
        if (ReflectKotlinClassKt.f50062a.contains(enclosingClass)) {
            annotationArgumentVisitor.e(name, obj);
            return;
        }
        if (ReflectClassUtilKt.l(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            Intrinsics.g(enclosingClass);
            ClassId classIdE = ReflectClassUtilKt.e(enclosingClass);
            Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            Name nameM = Name.m(((Enum) obj).name());
            Intrinsics.i(nameM, "identifier(...)");
            annotationArgumentVisitor.b(name, classIdE, nameM);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            Intrinsics.i(interfaces, "getInterfaces(...)");
            Class cls = (Class) ArraysKt___ArraysKt.m0(interfaces);
            Intrinsics.g(cls);
            KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorC = annotationArgumentVisitor.c(name, ReflectClassUtilKt.e(cls));
            if (annotationArgumentVisitorC == null) {
                return;
            }
            Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.Annotation");
            h(annotationArgumentVisitorC, (Annotation) obj, cls);
            return;
        }
        if (!enclosingClass.isArray()) {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
        }
        KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor annotationArrayArgumentVisitorF = annotationArgumentVisitor.f(name);
        if (annotationArrayArgumentVisitorF == null) {
            return;
        }
        Class<?> componentType = enclosingClass.getComponentType();
        int i7 = 0;
        if (componentType.isEnum()) {
            Intrinsics.g(componentType);
            ClassId classIdE2 = ReflectClassUtilKt.e(componentType);
            Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i7 < length) {
                Object obj2 = objArr[i7];
                Intrinsics.h(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                Name nameM2 = Name.m(((Enum) obj2).name());
                Intrinsics.i(nameM2, "identifier(...)");
                annotationArrayArgumentVisitorF.d(classIdE2, nameM2);
                i7++;
            }
        } else if (Intrinsics.e(componentType, Class.class)) {
            Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj;
            int length2 = objArr2.length;
            while (i7 < length2) {
                Object obj3 = objArr2[i7];
                Intrinsics.h(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                annotationArrayArgumentVisitorF.e(a((Class) obj3));
                i7++;
            }
        } else if (Annotation.class.isAssignableFrom(componentType)) {
            Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj;
            int length3 = objArr3.length;
            while (i7 < length3) {
                Object obj4 = objArr3[i7];
                Intrinsics.g(componentType);
                KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorC2 = annotationArrayArgumentVisitorF.c(ReflectClassUtilKt.e(componentType));
                if (annotationArgumentVisitorC2 != null) {
                    Intrinsics.h(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                    h(annotationArgumentVisitorC2, (Annotation) obj4, componentType);
                }
                i7++;
            }
        } else {
            Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr4 = (Object[]) obj;
            int length4 = objArr4.length;
            while (i7 < length4) {
                annotationArrayArgumentVisitorF.b(objArr4[i7]);
                i7++;
            }
        }
        annotationArrayArgumentVisitorF.a();
    }

    private final void h(KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitor, Annotation annotation, Class cls) throws InvocationTargetException {
        Iterator itA = ArrayIteratorKt.a(cls.getDeclaredMethods());
        while (itA.hasNext()) {
            Method method = (Method) itA.next();
            try {
                Object objInvoke = method.invoke(annotation, new Object[0]);
                Intrinsics.g(objInvoke);
                Name nameM = Name.m(method.getName());
                Intrinsics.i(nameM, "identifier(...)");
                g(annotationArgumentVisitor, nameM, objInvoke);
            } catch (IllegalAccessException unused) {
            }
        }
        annotationArgumentVisitor.a();
    }

    public final void b(Class klass, KotlinJvmBinaryClass.AnnotationVisitor visitor) {
        Intrinsics.j(klass, "klass");
        Intrinsics.j(visitor, "visitor");
        Iterator itA = ArrayIteratorKt.a(klass.getDeclaredAnnotations());
        while (itA.hasNext()) {
            Annotation annotation = (Annotation) itA.next();
            Intrinsics.g(annotation);
            f(visitor, annotation);
        }
        visitor.a();
    }

    public final void i(Class klass, KotlinJvmBinaryClass.MemberVisitor memberVisitor) {
        Intrinsics.j(klass, "klass");
        Intrinsics.j(memberVisitor, "memberVisitor");
        e(klass, memberVisitor);
        c(klass, memberVisitor);
        d(klass, memberVisitor);
    }
}
