package kotlin.reflect.jvm.internal.calls;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.analytics.pro.bc;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002 \u0001*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002\u000f-B%\u0012\u0006\u0010)\u001a\u00020(\u0012\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b+\u0010,J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020!0%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010&¨\u0006."}, d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller;", "Ljava/lang/reflect/Member;", "M", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "index", "Lkotlin/ranges/IntRange;", "f", "(I)Lkotlin/ranges/IntRange;", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "", bc.aB, "Z", "isDefault", "b", "Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", bc.aL, "Ljava/lang/reflect/Member;", "()Ljava/lang/reflect/Member;", "member", "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$a;", "d", "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$a;", "data", "e", "[Lkotlin/ranges/IntRange;", "slices", "hasMfvcParameters", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "", "()Ljava/util/List;", "parameterTypes", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "descriptor", "oldCaller", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller;Z)V", "MultiFieldValueClassPrimaryConstructorCaller", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n1755#2,3:388\n1557#2:391\n1628#2,3:392\n1755#2,3:400\n1628#2,3:403\n37#3,2:395\n37#3,2:398\n37#3,2:406\n1#4:397\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller\n*L\n45#1:388,3\n48#1:391\n48#1:392,3\n161#1:400,3\n179#1:403,3\n48#1:395,2\n150#1:398,2\n187#1:406,2\n*E\n"})
public final class ValueClassAwareCaller<M extends Member> implements Caller<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isDefault;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Caller caller;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Member member;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final a data;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final IntRange[] slices;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean hasMfvcParameters;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u000e¢\u0006\u0004\b&\u0010'J\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\"\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R'\u0010\u0015\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u000e0\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\t\u0010\u0014R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006("}, d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/lang/reflect/Method;", bc.aB, "Ljava/lang/reflect/Method;", "constructorImpl", "b", "boxMethod", "", bc.aL, "Ljava/util/List;", "parameterUnboxMethods", "Ljava/lang/Class;", "d", "()Ljava/util/List;", "originalParametersGroups", "Ljava/lang/reflect/Type;", "e", "parameterTypes", "()Ljava/lang/Void;", "member", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "descriptor", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", TtmlNode.RUBY_CONTAINER, "", "constructorDesc", "Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "originalParameters", "<init>", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List;)V", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,387:1\n1557#2:388\n1628#2,3:389\n1567#2:392\n1598#2,3:393\n1557#2:396\n1628#2,3:397\n1601#2:400\n1368#2:401\n1454#2,2:402\n1557#2:404\n1628#2,3:405\n1456#2,3:408\n37#3,2:411\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller\n*L\n219#1:388\n219#1:389,3\n227#1:392\n227#1:393,3\n229#1:396\n229#1:397,3\n227#1:400\n236#1:401\n236#1:402,2\n236#1:404\n236#1:405,3\n236#1:408,3\n236#1:411,2\n*E\n"})
    public static final class MultiFieldValueClassPrimaryConstructorCaller implements Caller {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Method constructorImpl;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Method boxMethod;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List parameterUnboxMethods;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List originalParametersGroups;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final List parameterTypes;

        public MultiFieldValueClassPrimaryConstructorCaller(FunctionDescriptor descriptor, KDeclarationContainerImpl container, String constructorDesc, List originalParameters) {
            Collection collectionE;
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(container, "container");
            Intrinsics.j(constructorDesc, "constructorDesc");
            Intrinsics.j(originalParameters, "originalParameters");
            Method methodW = container.w("constructor-impl", constructorDesc);
            Intrinsics.g(methodW);
            this.constructorImpl = methodW;
            Method methodW2 = container.w("box-impl", StringsKt__StringsKt.v0(constructorDesc, ExifInterface.GPS_MEASUREMENT_INTERRUPTED) + ReflectClassUtilKt.f(container.getJClass()));
            Intrinsics.g(methodW2);
            this.boxMethod = methodW2;
            List list = originalParameters;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                KotlinType type = ((ParameterDescriptor) it.next()).getType();
                Intrinsics.i(type, "getType(...)");
                arrayList.add(ValueClassAwareCallerKt.p(TypeSubstitutionKt.a(type), descriptor));
            }
            this.parameterUnboxMethods = arrayList;
            ArrayList arrayList2 = new ArrayList(g.v(list, 10));
            int i7 = 0;
            for (Object obj : list) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    f.u();
                }
                ClassifierDescriptor classifierDescriptorC = ((ParameterDescriptor) obj).getType().H0().c();
                Intrinsics.h(classifierDescriptorC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorC;
                List list2 = (List) this.parameterUnboxMethods.get(i7);
                if (list2 != null) {
                    List list3 = list2;
                    collectionE = new ArrayList(g.v(list3, 10));
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        collectionE.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class clsQ = UtilKt.q(classDescriptor);
                    Intrinsics.g(clsQ);
                    collectionE = kotlin.collections.e.e(clsQ);
                }
                arrayList2.add(collectionE);
                i7 = i8;
            }
            this.originalParametersGroups = arrayList2;
            this.parameterTypes = g.x(arrayList2);
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        /* JADX INFO: renamed from: a, reason: from getter */
        public List getParameterTypes() {
            return this.parameterTypes;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ Member getMember() {
            return (Member) c();
        }

        public Void c() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
            Collection collectionE;
            Intrinsics.j(args, "args");
            List<Pair> listN0 = ArraysKt___ArraysKt.N0(args, this.parameterUnboxMethods);
            ArrayList arrayList = new ArrayList();
            for (Pair pair : listN0) {
                Object obj = pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                List list = (List) pair.getSecond();
                if (list != null) {
                    List list2 = list;
                    collectionE = new ArrayList(g.v(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        collectionE.add(((Method) it.next()).invoke(obj, new Object[0]));
                    }
                } else {
                    collectionE = kotlin.collections.e.e(obj);
                }
                k.A(arrayList, collectionE);
            }
            Object[] array = arrayList.toArray(new Object[0]);
            this.constructorImpl.invoke(null, Arrays.copyOf(array, array.length));
            return this.boxMethod.invoke(null, Arrays.copyOf(array, array.length));
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final List getOriginalParametersGroups() {
            return this.originalParametersGroups;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public Type getReturnType() {
            Class<?> returnType = this.boxMethod.getReturnType();
            Intrinsics.i(returnType, "getReturnType(...)");
            return returnType;
        }
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IntRange f49447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List[] f49448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f49449c;

        public a(IntRange argumentRange, List[] unboxParameters, Method method) {
            Intrinsics.j(argumentRange, "argumentRange");
            Intrinsics.j(unboxParameters, "unboxParameters");
            this.f49447a = argumentRange;
            this.f49448b = unboxParameters;
            this.f49449c = method;
        }

        public final IntRange a() {
            return this.f49447a;
        }

        public final Method b() {
            return this.f49449c;
        }

        public final List[] c() {
            return this.f49448b;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082 A[LOOP:1: B:25:0x007c->B:27:0x0082, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x010a  */
    public ValueClassAwareCaller(CallableMemberDescriptor descriptor, Caller oldCaller, boolean z6) {
        Class clsT;
        int i7;
        a aVar;
        KotlinType kotlinTypeJ;
        ArrayList arrayList;
        Iterator it;
        Intrinsics.j(descriptor, "descriptor");
        Intrinsics.j(oldCaller, "oldCaller");
        this.isDefault = z6;
        boolean z7 = false;
        if (oldCaller instanceof CallerImpl.Method.BoundStatic) {
            ReceiverParameterDescriptor receiverParameterDescriptorC0 = descriptor.c0();
            receiverParameterDescriptorC0 = receiverParameterDescriptorC0 == null ? descriptor.Z() : receiverParameterDescriptorC0;
            KotlinType type = receiverParameterDescriptorC0 != null ? receiverParameterDescriptorC0.getType() : null;
            if (type != null && InlineClassesUtilsKt.i(type)) {
                if (z6) {
                    List listG = descriptor.g();
                    Intrinsics.i(listG, "getValueParameters(...)");
                    List list = listG;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((ValueParameterDescriptor) it2.next()).N()) {
                                    List listN = ValueClassAwareCallerKt.n(TypeSubstitutionKt.a(type));
                                    Intrinsics.g(listN);
                                    List list2 = listN;
                                    arrayList = new ArrayList(g.v(list2, 10));
                                    it = list2.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((CallerImpl.Method.BoundStatic) oldCaller).getBoundReceiver(), new Object[0]));
                                    }
                                    oldCaller = new CallerImpl.Method.BoundStaticMultiFieldValueClass((Method) ((CallerImpl.Method) oldCaller).getMember(), arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    List listN2 = ValueClassAwareCallerKt.n(TypeSubstitutionKt.a(type));
                    Intrinsics.g(listN2);
                    List list3 = listN2;
                    arrayList = new ArrayList(g.v(list3, 10));
                    it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((CallerImpl.Method.BoundStatic) oldCaller).getBoundReceiver(), new Object[0]));
                    }
                    oldCaller = new CallerImpl.Method.BoundStaticMultiFieldValueClass((Method) ((CallerImpl.Method) oldCaller).getMember(), arrayList.toArray(new Object[0]));
                }
            }
        }
        this.caller = oldCaller;
        this.member = oldCaller.getMember();
        KotlinType returnType = descriptor.getReturnType();
        Intrinsics.g(returnType);
        boolean z8 = descriptor instanceof FunctionDescriptor;
        Method methodK = ((z8 && ((FunctionDescriptor) descriptor).isSuspend() && (kotlinTypeJ = InlineClassesUtilsKt.j(returnType)) != null && KotlinBuiltIns.s0(kotlinTypeJ)) || (clsT = ValueClassAwareCallerKt.t(returnType)) == null) ? null : ValueClassAwareCallerKt.k(clsT, descriptor);
        if (InlineClassesUtilsKt.a(descriptor)) {
            aVar = new a(IntRange.INSTANCE.a(), new List[0], methodK);
        } else {
            int i8 = -1;
            if (!(oldCaller instanceof CallerImpl.Method.BoundStatic) && !(oldCaller instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass)) {
                if (descriptor instanceof ConstructorDescriptor) {
                    if (!(oldCaller instanceof BoundCaller)) {
                        i8 = 0;
                    }
                } else if (descriptor.Z() == null || (oldCaller instanceof BoundCaller)) {
                    i8 = 0;
                } else {
                    DeclarationDescriptor declarationDescriptorB = descriptor.b();
                    Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
                    if (InlineClassesUtilsKt.g(declarationDescriptorB)) {
                        i8 = 0;
                    } else {
                        i8 = 1;
                    }
                }
            }
            int i9 = oldCaller instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass ? -((CallerImpl.Method.BoundStaticMultiFieldValueClass) oldCaller).h() : i8;
            List listR = ValueClassAwareCallerKt.r(descriptor, oldCaller.getMember(), e.f49459b);
            if (this.isDefault) {
                Iterator it3 = listR.iterator();
                int iE = 0;
                while (it3.hasNext()) {
                    iE += e((KotlinType) it3.next());
                }
                i7 = ((iE + 31) / 32) + 1;
            } else {
                i7 = 0;
            }
            int i10 = i7 + ((z8 && ((FunctionDescriptor) descriptor).isSuspend()) ? 1 : 0);
            Iterator it4 = listR.iterator();
            int iE2 = 0;
            while (it4.hasNext()) {
                iE2 += e((KotlinType) it4.next());
            }
            int i11 = iE2 + i9 + i10;
            ValueClassAwareCallerKt.g(this, i11, descriptor, this.isDefault);
            IntRange intRangeT = kotlin.ranges.d.t(Math.max(i8, 0), listR.size() + i8);
            List[] listArr = new List[i11];
            int i12 = 0;
            while (i12 < i11) {
                listArr[i12] = (i12 > intRangeT.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() || intRangeT.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() > i12) ? null : ValueClassAwareCallerKt.p(TypeSubstitutionKt.a((KotlinType) listR.get(i12 - i8)), descriptor);
                i12++;
            }
            aVar = new a(intRangeT, listArr, methodK);
        }
        this.data = aVar;
        List listC = kotlin.collections.e.c();
        Caller caller = this.caller;
        int length = caller instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass ? ((CallerImpl.Method.BoundStaticMultiFieldValueClass) caller).getBoundReceiverComponents().length : caller instanceof CallerImpl.Method.BoundStatic ? 1 : 0;
        if (length > 0) {
            listC.add(kotlin.ranges.d.t(0, length));
        }
        List[] listArrC = aVar.c();
        int length2 = listArrC.length;
        int i13 = 0;
        while (i13 < length2) {
            List list4 = listArrC[i13];
            int size = (list4 != null ? list4.size() : 1) + length;
            listC.add(kotlin.ranges.d.t(length, size));
            i13++;
            length = size;
        }
        this.slices = (IntRange[]) kotlin.collections.e.a(listC).toArray(new IntRange[0]);
        Iterable iterableA = this.data.a();
        if (!(iterableA instanceof Collection) || !((Collection) iterableA).isEmpty()) {
            Iterator it5 = iterableA.iterator();
            while (it5.hasNext()) {
                List list5 = this.data.c()[((IntIterator) it5).nextInt()];
                if (list5 != null && list5.size() > 1) {
                    z7 = true;
                    break;
                }
            }
        }
        this.hasMfvcParameters = z7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(ClassDescriptor makeKotlinParameterTypes) {
        Intrinsics.j(makeKotlinParameterTypes, "$this$makeKotlinParameterTypes");
        return InlineClassesUtilsKt.g(makeKotlinParameterTypes);
    }

    private static final int e(KotlinType kotlinType) {
        List listN = ValueClassAwareCallerKt.n(TypeSubstitutionKt.a(kotlinType));
        if (listN != null) {
            return listN.size();
        }
        return 1;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    /* JADX INFO: renamed from: a */
    public List getParameterTypes() {
        return this.caller.getParameterTypes();
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    /* JADX INFO: renamed from: b, reason: from getter */
    public Member getMember() {
        return this.member;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Object objG;
        Object objG2;
        Intrinsics.j(args, "args");
        IntRange intRangeA = this.data.a();
        List[] listArrC = this.data.c();
        Method methodB = this.data.b();
        if (!intRangeA.isEmpty()) {
            if (this.hasMfvcParameters) {
                List listD = kotlin.collections.e.d(args.length);
                int i7 = intRangeA.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                for (int i8 = 0; i8 < i7; i8++) {
                    listD.add(args[i8]);
                }
                int i9 = intRangeA.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                int i10 = intRangeA.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String();
                if (i9 <= i10) {
                    while (true) {
                        List<Method> list = listArrC[i9];
                        Object obj = args[i9];
                        if (list != null) {
                            for (Method method : list) {
                                List list2 = listD;
                                if (obj != null) {
                                    objG2 = method.invoke(obj, new Object[0]);
                                } else {
                                    Class<?> returnType = method.getReturnType();
                                    Intrinsics.i(returnType, "getReturnType(...)");
                                    objG2 = UtilKt.g(returnType);
                                }
                                list2.add(objG2);
                            }
                        } else {
                            listD.add(obj);
                        }
                        if (i9 == i10) {
                            break;
                        }
                        i9++;
                    }
                }
                int i11 = intRangeA.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() + 1;
                int iN = ArraysKt___ArraysKt.N(args);
                if (i11 <= iN) {
                    while (true) {
                        listD.add(args[i11]);
                        if (i11 == iN) {
                            break;
                        }
                        i11++;
                    }
                }
                args = kotlin.collections.e.a(listD).toArray(new Object[0]);
            } else {
                int length = args.length;
                Object[] objArr = new Object[length];
                for (int i12 = 0; i12 < length; i12++) {
                    int i13 = intRangeA.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                    if (i12 > intRangeA.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() || i13 > i12) {
                        objG = args[i12];
                    } else {
                        List list3 = listArrC[i12];
                        Method method2 = list3 != null ? (Method) CollectionsKt___CollectionsKt.E0(list3) : null;
                        objG = args[i12];
                        if (method2 != null) {
                            if (objG != null) {
                                objG = method2.invoke(objG, new Object[0]);
                            } else {
                                Class<?> returnType2 = method2.getReturnType();
                                Intrinsics.i(returnType2, "getReturnType(...)");
                                objG = UtilKt.g(returnType2);
                            }
                        }
                    }
                    objArr[i12] = objG;
                }
                args = objArr;
            }
        }
        Object objCall = this.caller.call(args);
        return (objCall == kotlin.coroutines.intrinsics.a.c() || methodB == null || (objInvoke = methodB.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    public final IntRange f(int index) {
        IntRange intRange;
        if (index >= 0) {
            IntRange[] intRangeArr = this.slices;
            if (index < intRangeArr.length) {
                return intRangeArr[index];
            }
        }
        IntRange[] intRangeArr2 = this.slices;
        if (intRangeArr2.length == 0) {
            intRange = new IntRange(index, index);
        } else {
            int length = (index - intRangeArr2.length) + ((IntRange) ArraysKt___ArraysKt.c0(intRangeArr2)).getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() + 1;
            intRange = new IntRange(length, length);
        }
        return intRange;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public Type getReturnType() {
        return this.caller.getReturnType();
    }
}
