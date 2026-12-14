package kotlin.reflect.jvm.internal.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nSpecialJvmAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialJvmAnnotations.kt\norg/jetbrains/kotlin/SpecialJvmAnnotations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1628#2,3:43\n*S KotlinDebug\n*F\n+ 1 SpecialJvmAnnotations.kt\norg/jetbrains/kotlin/SpecialJvmAnnotations\n*L\n22#1:43,3\n*E\n"})
public final class SpecialJvmAnnotations {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SpecialJvmAnnotations f49481a = new SpecialJvmAnnotations();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f49482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ClassId f49483c;

    static {
        List listN = f.n(JvmAnnotationNames.f50204a, JvmAnnotationNames.f50215l, JvmAnnotationNames.f50216m, JvmAnnotationNames.f50207d, JvmAnnotationNames.f50209f, JvmAnnotationNames.f50212i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ClassId.Companion companion = ClassId.f51393d;
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(companion.c((FqName) it.next()));
        }
        f49482b = linkedHashSet;
        ClassId.Companion companion2 = ClassId.f51393d;
        FqName REPEATABLE_ANNOTATION = JvmAnnotationNames.f50213j;
        Intrinsics.i(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        f49483c = companion2.c(REPEATABLE_ANNOTATION);
    }

    private SpecialJvmAnnotations() {
    }

    public final ClassId a() {
        return f49483c;
    }

    public final Set b() {
        return f49482b;
    }

    public final boolean c(KotlinJvmBinaryClass klass) {
        Intrinsics.j(klass, "klass");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        klass.d(new KotlinJvmBinaryClass.AnnotationVisitor() { // from class: kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations$isAnnotatedWithContainerMetaAnnotation$1
            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
            public void a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
            public KotlinJvmBinaryClass.AnnotationArgumentVisitor c(ClassId classId, SourceElement source) {
                Intrinsics.j(classId, "classId");
                Intrinsics.j(source, "source");
                if (!Intrinsics.e(classId, JvmAbi.f50199a.a())) {
                    return null;
                }
                booleanRef.f49112b = true;
                return null;
            }
        }, null);
        return booleanRef.f49112b;
    }
}
