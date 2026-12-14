package kotlin.reflect.jvm.internal;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.analytics.pro.bc;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\b \u0018\u0000 K2\u00020\u0001:\u0004LMNOB\u0007¢\u0006\u0004\bI\u0010JJG\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00052\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\r\u001a\u0004\u0018\u00010\n*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00052\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010*\u0006\u0012\u0002\b\u00030\u00022\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0018\u001a\u00020\u00172\u0010\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00132\u0010\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\u0004\u001a\u00020$H&¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020)0%2\u0006\u0010\u0004\u001a\u00020$H&¢\u0006\u0004\b*\u0010(J\u0019\u0010,\u001a\u0004\u0018\u00010&2\u0006\u0010+\u001a\u00020\u001fH&¢\u0006\u0004\b,\u0010-J)\u00103\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003020%2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0004¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\u00020&2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u0003¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020)2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u0003¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b:\u0010;J'\u0010=\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\b¢\u0006\u0004\b=\u0010>J\u001b\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b?\u0010@J\u001b\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\bA\u0010@R\u0018\u0010D\u001a\u0006\u0012\u0002\b\u00030\u00028TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020E0%8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006P"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "Ljava/lang/Class;", "", "name", "", "parameterTypes", "returnType", "", "isStaticDefault", "Ljava/lang/reflect/Method;", "H", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", "L", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "", "Ljava/lang/reflect/Constructor;", "K", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;", "", "result", "valueParameters", "isConstructor", "", "m", "(Ljava/util/List;Ljava/util/List;Z)V", "desc", "parseReturnType", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$a;", "I", "(Ljava/lang/String;Z)Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$a;", "", "begin", TtmlNode.END, "J", "(Ljava/lang/String;II)Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "G", "(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "C", "index", "D", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "scope", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "belonginess", "Lkotlin/reflect/jvm/internal/KCallableImpl;", ExifInterface.LONGITUDE_EAST, "(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;)Ljava/util/Collection;", com.umeng.ccg.a.f46640x, "x", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "q", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "w", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;", "isMember", "p", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;", "n", "(Ljava/lang/String;)Ljava/lang/reflect/Constructor;", "o", "F", "()Ljava/lang/Class;", "methodOwner", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "B", "()Ljava/util/Collection;", "constructorDescriptors", "<init>", "()V", "b", "Data", "MemberBelonginess", bc.aB, "Companion", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nKDeclarationContainerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KDeclarationContainerImpl.kt\nkotlin/reflect/jvm/internal/KDeclarationContainerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,316:1\n1611#2,9:317\n1863#2:326\n1864#2:328\n1620#2:329\n774#2:330\n865#2,2:331\n1485#2:333\n1510#2,3:334\n1513#2,3:344\n774#2:347\n865#2,2:348\n774#2:350\n865#2,2:351\n1#3:327\n1#3:353\n381#4,7:337\n1310#5,2:354\n37#6,2:356\n37#6,2:358\n37#6,2:360\n*S KotlinDebug\n*F\n+ 1 KDeclarationContainerImpl.kt\nkotlin/reflect/jvm/internal/KDeclarationContainerImpl\n*L\n58#1:317,9\n58#1:326\n58#1:328\n58#1:329\n83#1:330\n83#1:331,2\n103#1:333\n103#1:334,3\n103#1:344,3\n128#1:347\n128#1:348,2\n142#1:350\n142#1:351,2\n58#1:327\n103#1:337,7\n197#1:354,2\n207#1:356,2\n216#1:358,2\n241#1:360,2\n*E\n"})
public abstract class KDeclarationContainerImpl implements ClassBasedDeclarationContainer {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final Class f49312f0 = DefaultConstructorMarker.class;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final Regex f49313g0 = new Regex("<v#(\\d+)>");

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\t\u001a\u0012\u0012\u0002\b\u0003 \b*\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Companion;", "", "Lkotlin/text/Regex;", "LOCAL_PROPERTY_SIGNATURE", "Lkotlin/text/Regex;", bc.aB, "()Lkotlin/text/Regex;", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Regex a() {
            return KDeclarationContainerImpl.f49313g0;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b¦\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", bc.aB, "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getModuleData", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", "moduleData", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
    public abstract class Data {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ KProperty[] f49314c = {Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal moduleData;

        public Data() {
            this.moduleData = ReflectProperties.c(new r0(KDeclarationContainerImpl.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final RuntimeModuleData c(KDeclarationContainerImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            return ModuleByClassLoaderKt.a(this$0.getJClass());
        }

        public final RuntimeModuleData b() {
            Object objB = this.moduleData.b(this, f49314c[0]);
            Intrinsics.i(objB, "getValue(...)");
            return (RuntimeModuleData) objB;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "member", "", "g", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z", "<init>", "(Ljava/lang/String;I)V", "DECLARED", "INHERITED", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
    protected enum MemberBelonginess {
        DECLARED,
        INHERITED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());

        public final boolean g(CallableMemberDescriptor member) {
            Intrinsics.j(member, "member");
            return member.getKind().f() == (this == DECLARED);
        }
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f49317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f49318b;

        public a(List parameters, Class cls) {
            Intrinsics.j(parameters, "parameters");
            this.f49317a = parameters;
            this.f49318b = cls;
        }

        public final List a() {
            return this.f49317a;
        }

        public final Class b() {
            return this.f49318b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence A(PropertyDescriptor descriptor) {
        Intrinsics.j(descriptor, "descriptor");
        return DescriptorRenderer.f51626k.O(descriptor) + " | " + RuntimeTypeMapper.f49391a.f(descriptor).getString();
    }

    private final Method H(Class cls, String str, Class[] clsArr, Class cls2, boolean z6) {
        Method methodH;
        if (z6) {
            clsArr[0] = cls;
        }
        Method methodL = L(cls, str, clsArr, cls2);
        if (methodL != null) {
            return methodL;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodH = H(superclass, str, clsArr, cls2, z6)) != null) {
            return methodH;
        }
        Iterator itA = ArrayIteratorKt.a(cls.getInterfaces());
        while (itA.hasNext()) {
            Class cls3 = (Class) itA.next();
            Intrinsics.g(cls3);
            Method methodH2 = H(cls3, str, clsArr, cls2, z6);
            if (methodH2 != null) {
                return methodH2;
            }
            if (z6) {
                Class clsA = ReflectJavaClassFinderKt.a(ReflectClassUtilKt.j(cls3), cls3.getName() + "$DefaultImpls");
                if (clsA != null) {
                    clsArr[0] = cls3;
                    Method methodL2 = L(clsA, str, clsArr, cls2);
                    if (methodL2 != null) {
                        return methodL2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private final a I(String desc, boolean parseReturnType) {
        int iZ;
        ArrayList arrayList = new ArrayList();
        int i7 = 1;
        while (true) {
            if (desc.charAt(i7) == ')') {
                return new a(arrayList, parseReturnType ? J(desc, i7 + 1, desc.length()) : null);
            }
            int i8 = i7;
            while (desc.charAt(i8) == '[') {
                i8++;
            }
            char cCharAt = desc.charAt(i8);
            if (StringsKt__StringsKt.M("VZCBSIFJD", cCharAt, false, 2, null)) {
                iZ = i8 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
                }
                iZ = StringsKt__StringsKt.Z(desc, ';', i7, false, 4, null) + 1;
            }
            arrayList.add(J(desc, i7, iZ));
            i7 = iZ;
        }
    }

    private final Class J(String desc, int begin, int end) throws ClassNotFoundException {
        char cCharAt = desc.charAt(begin);
        if (cCharAt == 'L') {
            ClassLoader classLoaderJ = ReflectClassUtilKt.j(getJClass());
            String strSubstring = desc.substring(begin + 1, end - 1);
            Intrinsics.i(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderJ.loadClass(kotlin.text.m.D(strSubstring, '/', '.', false, 4, null));
            Intrinsics.i(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == '[') {
            return UtilKt.f(J(desc, begin + 1, end));
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            Intrinsics.i(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == 'C') {
            return Character.TYPE;
        }
        if (cCharAt == 'B') {
            return Byte.TYPE;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'D') {
            return Double.TYPE;
        }
        throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
    }

    private final Constructor K(Class cls, List list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private final Method L(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (Intrinsics.e(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.i(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (Intrinsics.e(method.getName(), str) && Intrinsics.e(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private final void m(List result, List valueParameters, boolean isConstructor) {
        if (Intrinsics.e(CollectionsKt___CollectionsKt.t0(valueParameters), f49312f0)) {
            valueParameters = valueParameters.subList(0, valueParameters.size() - 1);
        }
        result.addAll(valueParameters);
        int size = (valueParameters.size() + 31) / 32;
        for (int i7 = 0; i7 < size; i7++) {
            Class TYPE = Integer.TYPE;
            Intrinsics.i(TYPE, "TYPE");
            result.add(TYPE);
        }
        Class<Object> cls = isConstructor ? f49312f0 : Object.class;
        Intrinsics.g(cls);
        result.add(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence v(FunctionDescriptor descriptor) {
        Intrinsics.j(descriptor, "descriptor");
        return DescriptorRenderer.f51626k.O(descriptor) + " | " + RuntimeTypeMapper.f49391a.g(descriptor).get_signature();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int y(DescriptorVisibility descriptorVisibility, DescriptorVisibility descriptorVisibility2) {
        Integer numD = DescriptorVisibilities.d(descriptorVisibility, descriptorVisibility2);
        if (numD != null) {
            return numD.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int z(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.j(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    public abstract Collection B();

    public abstract Collection C(Name name);

    public abstract PropertyDescriptor D(int index);

    /* JADX WARN: Code duplicated, block: B:12:0x004e  */
    protected final Collection E(MemberScope scope, MemberBelonginess belonginess) {
        KCallableImpl kCallableImpl;
        Intrinsics.j(scope, "scope");
        Intrinsics.j(belonginess, "belonginess");
        CreateKCallableVisitor createKCallableVisitor = new CreateKCallableVisitor(this) { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$getMembers$visitor$1
            {
                super(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorVisitorEmptyBodies, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public KCallableImpl f(ConstructorDescriptor descriptor, Unit data) {
                Intrinsics.j(descriptor, "descriptor");
                Intrinsics.j(data, "data");
                throw new IllegalStateException("No constructors should appear here: " + descriptor);
            }
        };
        Collection<DeclarationDescriptor> collectionA = ResolutionScope.DefaultImpls.a(scope, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (DeclarationDescriptor declarationDescriptor : collectionA) {
            if (declarationDescriptor instanceof CallableMemberDescriptor) {
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) declarationDescriptor;
                if (Intrinsics.e(callableMemberDescriptor.getVisibility(), DescriptorVisibilities.f49730h) || !belonginess.g(callableMemberDescriptor)) {
                    kCallableImpl = null;
                } else {
                    kCallableImpl = (KCallableImpl) declarationDescriptor.T(createKCallableVisitor, Unit.f48771a);
                }
            } else {
                kCallableImpl = null;
            }
            if (kCallableImpl != null) {
                arrayList.add(kCallableImpl);
            }
        }
        return CollectionsKt___CollectionsKt.S0(arrayList);
    }

    protected Class F() {
        Class clsK = ReflectClassUtilKt.k(getJClass());
        return clsK == null ? getJClass() : clsK;
    }

    public abstract Collection G(Name name);

    public final Constructor n(String desc) {
        Intrinsics.j(desc, "desc");
        return K(getJClass(), I(desc, false).a());
    }

    public final Constructor o(String desc) {
        Intrinsics.j(desc, "desc");
        Class clsA = getJClass();
        ArrayList arrayList = new ArrayList();
        m(arrayList, I(desc, false).a(), true);
        Unit unit = Unit.f48771a;
        return K(clsA, arrayList);
    }

    public final Method p(String name, String desc, boolean isMember) {
        Intrinsics.j(name, "name");
        Intrinsics.j(desc, "desc");
        if (Intrinsics.e(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (isMember) {
            arrayList.add(getJClass());
        }
        a aVarI = I(desc, true);
        m(arrayList, aVarI.a(), false);
        Class clsF = F();
        String str = name + "$default";
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class clsB = aVarI.b();
        Intrinsics.g(clsB);
        return H(clsF, str, clsArr, clsB, isMember);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00ad  */
    public final FunctionDescriptor q(String name, String signature) {
        List listC;
        ArrayList arrayList;
        String strA;
        Intrinsics.j(name, "name");
        Intrinsics.j(signature, "signature");
        if (Intrinsics.e(name, "<init>")) {
            listC = CollectionsKt___CollectionsKt.S0(B());
            arrayList = new ArrayList();
            for (Object obj : listC) {
                ConstructorDescriptor constructorDescriptor = (ConstructorDescriptor) obj;
                if (constructorDescriptor.j0()) {
                    ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersB = constructorDescriptor.b();
                    Intrinsics.i(classifierDescriptorWithTypeParametersB, "getContainingDeclaration(...)");
                    if (InlineClassesUtilsKt.d(classifierDescriptorWithTypeParametersB)) {
                        String strA2 = RuntimeTypeMapper.f49391a.g(constructorDescriptor).get_signature();
                        if (!kotlin.text.m.I(strA2, "constructor-impl", false, 2, null) || !kotlin.text.m.u(strA2, ")V", false, 2, null)) {
                            throw new IllegalArgumentException(("Invalid signature of " + constructorDescriptor + ": " + strA2).toString());
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(StringsKt__StringsKt.v0(strA2, ExifInterface.GPS_MEASUREMENT_INTERRUPTED));
                        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersB2 = constructorDescriptor.b();
                        Intrinsics.i(classifierDescriptorWithTypeParametersB2, "getContainingDeclaration(...)");
                        sb.append(ValueClassAwareCallerKt.u(classifierDescriptorWithTypeParametersB2));
                        strA = sb.toString();
                    } else {
                        strA = RuntimeTypeMapper.f49391a.g(constructorDescriptor).get_signature();
                    }
                } else {
                    strA = RuntimeTypeMapper.f49391a.g(constructorDescriptor).get_signature();
                }
                if (Intrinsics.e(strA, signature)) {
                    arrayList.add(obj);
                }
            }
        } else {
            Name nameM = Name.m(name);
            Intrinsics.i(nameM, "identifier(...)");
            listC = C(nameM);
            arrayList = new ArrayList();
            for (Object obj2 : listC) {
                if (Intrinsics.e(RuntimeTypeMapper.f49391a.g((FunctionDescriptor) obj2).get_signature(), signature)) {
                    arrayList.add(obj2);
                }
            }
        }
        if (arrayList.size() == 1) {
            return (FunctionDescriptor) CollectionsKt___CollectionsKt.E0(arrayList);
        }
        String strP0 = CollectionsKt___CollectionsKt.p0(listC, "\n", null, null, 0, null, q0.f52555b, 30, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Function '");
        sb2.append(name);
        sb2.append("' (JVM signature: ");
        sb2.append(signature);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(':');
        sb2.append(strP0.length() == 0 ? " no members found" : '\n' + strP0);
        throw new KotlinReflectionInternalError(sb2.toString());
    }

    public final Method w(String name, String desc) {
        Method methodH;
        Intrinsics.j(name, "name");
        Intrinsics.j(desc, "desc");
        if (Intrinsics.e(name, "<init>")) {
            return null;
        }
        a aVarI = I(desc, true);
        Class[] clsArr = (Class[]) aVarI.a().toArray(new Class[0]);
        Class clsB = aVarI.b();
        Intrinsics.g(clsB);
        Method methodH2 = H(F(), name, clsArr, clsB, false);
        if (methodH2 != null) {
            return methodH2;
        }
        if (!F().isInterface() || (methodH = H(Object.class, name, clsArr, clsB, false)) == null) {
            return null;
        }
        return methodH;
    }

    public final PropertyDescriptor x(String name, String signature) {
        Intrinsics.j(name, "name");
        Intrinsics.j(signature, "signature");
        MatchResult matchResultC = f49313g0.c(signature);
        if (matchResultC != null) {
            String str = (String) matchResultC.a().getMatch().b().get(1);
            PropertyDescriptor propertyDescriptorD = D(Integer.parseInt(str));
            if (propertyDescriptorD != null) {
                return propertyDescriptorD;
            }
            throw new KotlinReflectionInternalError("Local property #" + str + " not found in " + getJClass());
        }
        Name nameM = Name.m(name);
        Intrinsics.i(nameM, "identifier(...)");
        Collection collectionG = G(nameM);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionG) {
            if (Intrinsics.e(RuntimeTypeMapper.f49391a.f((PropertyDescriptor) obj).getString(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new KotlinReflectionInternalError("Property '" + name + "' (JVM signature: " + signature + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (PropertyDescriptor) CollectionsKt___CollectionsKt.E0(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            DescriptorVisibility visibility = ((PropertyDescriptor) obj2).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        Collection collectionValues = kotlin.collections.s.h(linkedHashMap, new o0(n0.f52545b)).values();
        Intrinsics.i(collectionValues, "<get-values>(...)");
        List list = (List) CollectionsKt___CollectionsKt.q0(collectionValues);
        if (list.size() == 1) {
            Intrinsics.g(list);
            return (PropertyDescriptor) CollectionsKt___CollectionsKt.g0(list);
        }
        Name nameM2 = Name.m(name);
        Intrinsics.i(nameM2, "identifier(...)");
        String strP0 = CollectionsKt___CollectionsKt.p0(G(nameM2), "\n", null, null, 0, null, p0.f52551b, 30, null);
        StringBuilder sb = new StringBuilder();
        sb.append("Property '");
        sb.append(name);
        sb.append("' (JVM signature: ");
        sb.append(signature);
        sb.append(") not resolved in ");
        sb.append(this);
        sb.append(':');
        sb.append(strP0.length() == 0 ? " no members found" : '\n' + strP0);
        throw new KotlinReflectionInternalError(sb.toString());
    }
}
