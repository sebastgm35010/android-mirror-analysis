package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.t;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nreflectClassUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 reflectClassUtil.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectClassUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1557#2:100\n1628#2,3:101\n1557#2:104\n1628#2,3:105\n1567#2:108\n1598#2,4:109\n*S KotlinDebug\n*F\n+ 1 reflectClassUtil.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectClassUtilKt\n*L\n34#1:100\n34#1:101,3\n35#1:104\n35#1:105,3\n50#1:108\n50#1:109,4\n*E\n"})
public final class ReflectClassUtilKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f50085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f50086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f50087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f50088d;

    static {
        int i7 = 0;
        List listN = f.n(Reflection.b(Boolean.TYPE), Reflection.b(Byte.TYPE), Reflection.b(Character.TYPE), Reflection.b(Double.TYPE), Reflection.b(Float.TYPE), Reflection.b(Integer.TYPE), Reflection.b(Long.TYPE), Reflection.b(Short.TYPE));
        f50085a = listN;
        List<KClass> list = listN;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        for (KClass kClass : list) {
            arrayList.add(TuplesKt.a(JvmClassMappingKt.c(kClass), JvmClassMappingKt.d(kClass)));
        }
        f50086b = t.s(arrayList);
        List<KClass> list2 = f50085a;
        ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
        for (KClass kClass2 : list2) {
            arrayList2.add(TuplesKt.a(JvmClassMappingKt.d(kClass2), JvmClassMappingKt.c(kClass2)));
        }
        f50087c = t.s(arrayList2);
        List listN2 = f.n(Function0.class, Function1.class, Function2.class, Function3.class, Function4.class, Function5.class, Function6.class, Function7.class, Function8.class, Function9.class, Function10.class, Function11.class, Function12.class, Function13.class, Function14.class, Function15.class, Function16.class, Function17.class, Function18.class, Function19.class, Function20.class, Function21.class, Function22.class);
        ArrayList arrayList3 = new ArrayList(g.v(listN2, 10));
        for (Object obj : listN2) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            arrayList3.add(TuplesKt.a((Class) obj, Integer.valueOf(i7)));
            i7 = i8;
        }
        f50088d = t.s(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterizedType a(ParameterizedType it) {
        Intrinsics.j(it, "it");
        Type ownerType = it.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Sequence b(ParameterizedType it) {
        Intrinsics.j(it, "it");
        Type[] actualTypeArguments = it.getActualTypeArguments();
        Intrinsics.i(actualTypeArguments, "getActualTypeArguments(...)");
        return ArraysKt___ArraysKt.y(actualTypeArguments);
    }

    public static final ClassId e(Class cls) {
        ClassId classIdE;
        Intrinsics.j(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            Intrinsics.i(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass != null && (classIdE = e(declaringClass)) != null) {
                    Name nameM = Name.m(cls.getSimpleName());
                    Intrinsics.i(nameM, "identifier(...)");
                    ClassId classIdD = classIdE.d(nameM);
                    if (classIdD != null) {
                        return classIdD;
                    }
                }
                return ClassId.f51393d.c(new FqName(cls.getName()));
            }
        }
        FqName fqName = new FqName(cls.getName());
        FqName fqNameE = fqName.e();
        Intrinsics.i(fqNameE, "parent(...)");
        FqName fqNameK = FqName.k(fqName.g());
        Intrinsics.i(fqNameK, "topLevel(...)");
        return new ClassId(fqNameE, fqNameK, true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String f(Class cls) {
        Intrinsics.j(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                Intrinsics.i(name, "getName(...)");
                return m.D(name, '.', '/', false, 4, null);
            }
            StringBuilder sb = new StringBuilder();
            sb.append('L');
            String name2 = cls.getName();
            Intrinsics.i(name2, "getName(...)");
            sb.append(m.D(name2, '.', '/', false, 4, null));
            sb.append(';');
            return sb.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
                }
                break;
            case 64711720:
                if (name3.equals(TypedValues.Custom.S_BOOLEAN)) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals(TypedValues.Custom.S_FLOAT)) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return ExifInterface.LATITUDE_SOUTH;
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    public static final Integer g(Class cls) {
        Intrinsics.j(cls, "<this>");
        return (Integer) f50088d.get(cls);
    }

    public static final List h(Type type) {
        Intrinsics.j(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return f.k();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return SequencesKt___SequencesKt.H(SequencesKt___SequencesKt.t(SequencesKt__SequencesKt.h(type, a.f50126b), b.f50127b));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.i(actualTypeArguments, "getActualTypeArguments(...)");
        return ArraysKt___ArraysKt.z0(actualTypeArguments);
    }

    public static final Class i(Class cls) {
        Intrinsics.j(cls, "<this>");
        return (Class) f50086b.get(cls);
    }

    public static final ClassLoader j(Class cls) {
        Intrinsics.j(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        Intrinsics.i(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    public static final Class k(Class cls) {
        Intrinsics.j(cls, "<this>");
        return (Class) f50087c.get(cls);
    }

    public static final boolean l(Class cls) {
        Intrinsics.j(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
