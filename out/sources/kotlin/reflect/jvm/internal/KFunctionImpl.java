package kotlin.reflect.jvm.internal;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.calls.CallerKt;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.InlineClassManglingRulesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0005B7\b\u0002\u0012\u0006\u0010'\u001a\u00020\"\u0012\u0006\u0010B\u001a\u00020\u001f\u0012\u0006\u0010*\u001a\u00020\u001f\u0012\b\u0010J\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bK\u0010LB\u0019\b\u0016\u0012\u0006\u0010'\u001a\u00020\"\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bK\u0010MB+\b\u0016\u0012\u0006\u0010'\u001a\u00020\"\u0012\u0006\u0010B\u001a\u00020\u001f\u0012\u0006\u0010*\u001a\u00020\u001f\u0012\b\u0010=\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bK\u0010NJ\u0019\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J5\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u00162\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u001a\u0010'\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u0010\u0007\u001a\u00020\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u00107\u001a\u0006\u0012\u0002\b\u0003028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R!\u0010:\u001a\b\u0012\u0002\b\u0003\u0018\u0001028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u00106R\u0016\u0010=\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010!R\u0014\u0010D\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u001eR\u0014\u0010E\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010?R\u0014\u0010F\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010?R\u0014\u0010G\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010?R\u0014\u0010H\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010?R\u0014\u0010I\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010?¨\u0006O"}, d2 = {"Lkotlin/reflect/jvm/internal/KFunctionImpl;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "", "Lkotlin/reflect/KFunction;", "Lkotlin/jvm/internal/FunctionBase;", "Lkotlin/reflect/jvm/internal/FunctionWithAllInvokes;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "descriptor", "g0", "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "Ljava/lang/reflect/Method;", "member", "", "h0", "(Ljava/lang/reflect/Method;)Z", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "b0", "(Ljava/lang/reflect/Method;)Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "a0", "Z", "Ljava/lang/reflect/Constructor;", "isDefault", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Y", "(Ljava/lang/reflect/Constructor;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Z)Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "k0", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "N", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", TtmlNode.RUBY_CONTAINER, "l0", "Ljava/lang/String;", com.umeng.ccg.a.f46640x, "m0", "Ljava/lang/Object;", "rawBoundReceiver", "n0", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "o0", "Lkotlin/Lazy;", "M", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", "p0", "O", "defaultCaller", "e0", "()Ljava/lang/Object;", "boundReceiver", ExifInterface.LATITUDE_SOUTH, "()Z", "isBound", "getName", "name", "getArity", "arity", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "descriptorInitialValue", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nKFunctionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KFunctionImpl.kt\nkotlin/reflect/jvm/internal/KFunctionImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n2632#2,3:232\n1755#2,3:236\n1557#2:240\n1628#2,3:241\n1557#2:245\n1628#2,3:246\n1557#2:249\n1628#2,3:250\n1557#2:253\n1628#2,3:254\n183#3:235\n184#3:239\n1#4:244\n*S KotlinDebug\n*F\n+ 1 KFunctionImpl.kt\nkotlin/reflect/jvm/internal/KFunctionImpl\n*L\n156#1:232,3\n163#1:236,3\n72#1:240\n72#1:241,3\n87#1:245\n87#1:246,3\n123#1:249\n123#1:250,3\n128#1:253\n128#1:254,3\n163#1:235\n163#1:239\n*E\n"})
public final class KFunctionImpl extends KCallableImpl<Object> implements FunctionBase<Object>, KFunction<Object>, FunctionWithAllInvokes {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f49319q0 = {Reflection.j(new PropertyReference1Impl(Reflection.b(KFunctionImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private final KDeclarationContainerImpl container;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private final String signature;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private final Object rawBoundReceiver;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal descriptor;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private final Lazy caller;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final Lazy defaultCaller;

    /* synthetic */ KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, FunctionDescriptor functionDescriptor, Object obj, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(kDeclarationContainerImpl, str, str2, functionDescriptor, (i7 & 16) != 0 ? CallableReference.NO_RECEIVER : obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Caller X(KFunctionImpl this$0) {
        Object constructor;
        CallerImpl callerImplA0;
        Intrinsics.j(this$0, "this$0");
        JvmFunctionSignature jvmFunctionSignatureG = RuntimeTypeMapper.f49391a.g(this$0.U());
        if (jvmFunctionSignatureG instanceof JvmFunctionSignature.KotlinConstructor) {
            if (this$0.R()) {
                Class jClass = this$0.getContainer().getJClass();
                List parameters = this$0.getParameters();
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(parameters, 10));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((KParameter) it.next()).getName();
                    Intrinsics.g(name);
                    arrayList.add(name);
                }
                return new AnnotationConstructorCaller(jClass, arrayList, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.KOTLIN, null, 16, null);
            }
            constructor = this$0.getContainer().n(((JvmFunctionSignature.KotlinConstructor) jvmFunctionSignatureG).b());
        } else if (jvmFunctionSignatureG instanceof JvmFunctionSignature.KotlinFunction) {
            FunctionDescriptor functionDescriptorU = this$0.U();
            DeclarationDescriptor declarationDescriptorB = functionDescriptorU.b();
            Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
            if (InlineClassesUtilsKt.d(declarationDescriptorB) && (functionDescriptorU instanceof ConstructorDescriptor) && ((ConstructorDescriptor) functionDescriptorU).j0()) {
                FunctionDescriptor functionDescriptorU2 = this$0.U();
                KDeclarationContainerImpl container = this$0.getContainer();
                String strB = ((JvmFunctionSignature.KotlinFunction) jvmFunctionSignatureG).b();
                List listG = this$0.U().g();
                Intrinsics.i(listG, "getValueParameters(...)");
                return new ValueClassAwareCaller.MultiFieldValueClassPrimaryConstructorCaller(functionDescriptorU2, container, strB, listG);
            }
            JvmFunctionSignature.KotlinFunction kotlinFunction = (JvmFunctionSignature.KotlinFunction) jvmFunctionSignatureG;
            constructor = this$0.getContainer().w(kotlinFunction.c(), kotlinFunction.b());
        } else if (jvmFunctionSignatureG instanceof JvmFunctionSignature.JavaMethod) {
            constructor = ((JvmFunctionSignature.JavaMethod) jvmFunctionSignatureG).getMethod();
            Intrinsics.h(constructor, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(jvmFunctionSignatureG instanceof JvmFunctionSignature.JavaConstructor)) {
                if (!(jvmFunctionSignatureG instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor)) {
                    throw new NoWhenBranchMatchedException();
                }
                List methods = ((JvmFunctionSignature.FakeJavaAnnotationConstructor) jvmFunctionSignatureG).getMethods();
                Class jClass2 = this$0.getContainer().getJClass();
                List list = methods;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new AnnotationConstructorCaller(jClass2, arrayList2, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.JAVA, methods);
            }
            constructor = ((JvmFunctionSignature.JavaConstructor) jvmFunctionSignatureG).getConstructor();
            Intrinsics.h(constructor, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (constructor instanceof Constructor) {
            callerImplA0 = this$0.Y((Constructor) constructor, this$0.U(), false);
        } else {
            if (!(constructor instanceof Method)) {
                throw new KotlinReflectionInternalError("Could not compute caller for function: " + this$0.U() + " (member = " + constructor + ')');
            }
            Method method = (Method) constructor;
            if (Modifier.isStatic(method.getModifiers())) {
                callerImplA0 = this$0.U().getAnnotations().a(UtilKt.j()) != null ? this$0.a0(method) : this$0.b0(method);
            } else {
                callerImplA0 = this$0.Z(method);
            }
        }
        return ValueClassAwareCallerKt.j(callerImplA0, this$0.U(), false, 2, null);
    }

    private final CallerImpl Y(Constructor member, FunctionDescriptor descriptor, boolean isDefault) {
        if (isDefault || !InlineClassManglingRulesKt.f(descriptor)) {
            return S() ? new CallerImpl.BoundConstructor(member, e0()) : new CallerImpl.Constructor(member);
        }
        return S() ? new CallerImpl.AccessorForHiddenBoundConstructor(member, e0()) : new CallerImpl.AccessorForHiddenConstructor(member);
    }

    private final CallerImpl.Method Z(Method member) {
        return S() ? new CallerImpl.Method.BoundInstance(member, e0()) : new CallerImpl.Method.Instance(member);
    }

    private final CallerImpl.Method a0(Method member) {
        return S() ? new CallerImpl.Method.BoundJvmStaticInObject(member) : new CallerImpl.Method.JvmStaticInObject(member);
    }

    private final CallerImpl.Method b0(Method member) {
        if (S()) {
            return new CallerImpl.Method.BoundStatic(member, h0(member) ? this.rawBoundReceiver : e0());
        }
        return new CallerImpl.Method.Static(member);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0182  */
    public static final Caller c0(KFunctionImpl this$0) {
        GenericDeclaration genericDeclarationO;
        CallerImpl callerImplB0;
        Intrinsics.j(this$0, "this$0");
        RuntimeTypeMapper runtimeTypeMapper = RuntimeTypeMapper.f49391a;
        JvmFunctionSignature jvmFunctionSignatureG = runtimeTypeMapper.g(this$0.U());
        if (jvmFunctionSignatureG instanceof JvmFunctionSignature.KotlinFunction) {
            FunctionDescriptor functionDescriptorU = this$0.U();
            DeclarationDescriptor declarationDescriptorB = functionDescriptorU.b();
            Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
            if (InlineClassesUtilsKt.d(declarationDescriptorB) && (functionDescriptorU instanceof ConstructorDescriptor) && ((ConstructorDescriptor) functionDescriptorU).j0()) {
                throw new KotlinReflectionInternalError(this$0.U().b() + " cannot have default arguments");
            }
            FunctionDescriptor functionDescriptorG0 = this$0.g0(this$0.U());
            if (functionDescriptorG0 != null) {
                JvmFunctionSignature jvmFunctionSignatureG2 = runtimeTypeMapper.g(functionDescriptorG0);
                Intrinsics.h(jvmFunctionSignatureG2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction");
                JvmFunctionSignature.KotlinFunction kotlinFunction = (JvmFunctionSignature.KotlinFunction) jvmFunctionSignatureG2;
                genericDeclarationO = this$0.getContainer().p(kotlinFunction.c(), kotlinFunction.b(), true);
            } else {
                KDeclarationContainerImpl container = this$0.getContainer();
                JvmFunctionSignature.KotlinFunction kotlinFunction2 = (JvmFunctionSignature.KotlinFunction) jvmFunctionSignatureG;
                String strC = kotlinFunction2.c();
                String strB = kotlinFunction2.b();
                Member member = this$0.M().getMember();
                Intrinsics.g(member);
                genericDeclarationO = container.p(strC, strB, !Modifier.isStatic(member.getModifiers()));
            }
        } else if (jvmFunctionSignatureG instanceof JvmFunctionSignature.KotlinConstructor) {
            if (this$0.R()) {
                Class jClass = this$0.getContainer().getJClass();
                List parameters = this$0.getParameters();
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(parameters, 10));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((KParameter) it.next()).getName();
                    Intrinsics.g(name);
                    arrayList.add(name);
                }
                return new AnnotationConstructorCaller(jClass, arrayList, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.KOTLIN, null, 16, null);
            }
            genericDeclarationO = this$0.getContainer().o(((JvmFunctionSignature.KotlinConstructor) jvmFunctionSignatureG).b());
        } else {
            if (jvmFunctionSignatureG instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor) {
                List methods = ((JvmFunctionSignature.FakeJavaAnnotationConstructor) jvmFunctionSignatureG).getMethods();
                Class jClass2 = this$0.getContainer().getJClass();
                List list = methods;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new AnnotationConstructorCaller(jClass2, arrayList2, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.JAVA, methods);
            }
            genericDeclarationO = null;
        }
        if (genericDeclarationO instanceof Constructor) {
            callerImplB0 = this$0.Y((Constructor) genericDeclarationO, this$0.U(), true);
        } else if (!(genericDeclarationO instanceof Method)) {
            callerImplB0 = null;
        } else if (this$0.U().getAnnotations().a(UtilKt.j()) != null) {
            DeclarationDescriptor declarationDescriptorB2 = this$0.U().b();
            Intrinsics.h(declarationDescriptorB2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (((ClassDescriptor) declarationDescriptorB2).i0()) {
                callerImplB0 = this$0.b0((Method) genericDeclarationO);
            } else {
                callerImplB0 = this$0.a0((Method) genericDeclarationO);
            }
        } else {
            callerImplB0 = this$0.b0((Method) genericDeclarationO);
        }
        if (callerImplB0 != null) {
            return ValueClassAwareCallerKt.i(callerImplB0, this$0.U(), true);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FunctionDescriptor d0(KFunctionImpl this$0, String name) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(name, "$name");
        return this$0.getContainer().q(name, this$0.signature);
    }

    private final Object e0() {
        return ValueClassAwareCallerKt.h(this.rawBoundReceiver, U());
    }

    private final FunctionDescriptor g0(FunctionDescriptor descriptor) {
        Object next;
        List listG = descriptor.g();
        Intrinsics.i(listG, "getValueParameters(...)");
        List list = listG;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ValueParameterDescriptor) it.next()).N()) {
                    return null;
                }
            }
        }
        DeclarationDescriptor declarationDescriptorB = descriptor.b();
        Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
        if (!InlineClassesUtilsKt.g(declarationDescriptorB)) {
            return null;
        }
        Member member = M().getMember();
        Intrinsics.g(member);
        if (!Modifier.isStatic(member.getModifiers())) {
            return null;
        }
        Iterator f52632a = DescriptorUtilsKt.z(descriptor, false).getF52632a();
        loop0: while (true) {
            if (!f52632a.hasNext()) {
                next = null;
                break;
            }
            next = f52632a.next();
            List listG2 = ((CallableMemberDescriptor) next).g();
            Intrinsics.i(listG2, "getValueParameters(...)");
            List list2 = listG2;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((ValueParameterDescriptor) it2.next()).N()) {
                        break loop0;
                    }
                }
            }
        }
        if (next instanceof FunctionDescriptor) {
            return (FunctionDescriptor) next;
        }
        return null;
    }

    private final boolean h0(Method member) {
        KotlinType type;
        ReceiverParameterDescriptor receiverParameterDescriptorZ = U().Z();
        if (receiverParameterDescriptorZ != null && (type = receiverParameterDescriptorZ.getType()) != null && InlineClassesUtilsKt.c(type)) {
            Class<?>[] parameterTypes = member.getParameterTypes();
            Intrinsics.i(parameterTypes, "getParameterTypes(...)");
            Class cls = (Class) ArraysKt___ArraysKt.K(parameterTypes);
            if (cls != null && cls.isInterface()) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    public Caller M() {
        return (Caller) this.caller.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* JADX INFO: renamed from: N, reason: from getter */
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    public Caller O() {
        return (Caller) this.defaultCaller.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    public boolean S() {
        return this.rawBoundReceiver != CallableReference.NO_RECEIVER;
    }

    public boolean equals(Object other) {
        KFunctionImpl kFunctionImplC = UtilKt.c(other);
        return kFunctionImplC != null && Intrinsics.e(getContainer(), kFunctionImplC.getContainer()) && Intrinsics.e(getName(), kFunctionImplC.getName()) && Intrinsics.e(this.signature, kFunctionImplC.signature) && Intrinsics.e(this.rawBoundReceiver, kFunctionImplC.rawBoundReceiver);
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public FunctionDescriptor U() {
        Object objB = this.descriptor.b(this, f49319q0[0]);
        Intrinsics.i(objB, "getValue(...)");
        return (FunctionDescriptor) objB;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return CallerKt.a(M());
    }

    @Override // kotlin.reflect.KCallable
    public String getName() {
        String strF = U().getName().f();
        Intrinsics.i(strF, "asString(...)");
        return strF;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getName().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return FunctionWithAllInvokes.DefaultImpls.a(this);
    }

    @Override // kotlin.reflect.KFunction
    public boolean isExternal() {
        return U().isExternal();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isInfix() {
        return U().isInfix();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isInline() {
        return U().isInline();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isOperator() {
        return U().isOperator();
    }

    @Override // kotlin.reflect.KCallable
    public boolean isSuspend() {
        return U().isSuspend();
    }

    @Override // kotlin.jvm.functions.Function5
    public Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return FunctionWithAllInvokes.DefaultImpls.f(this, obj, obj2, obj3, obj4, obj5);
    }

    @Override // kotlin.jvm.functions.Function6
    public Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return FunctionWithAllInvokes.DefaultImpls.g(this, obj, obj2, obj3, obj4, obj5, obj6);
    }

    @Override // kotlin.jvm.functions.Function7
    public Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return FunctionWithAllInvokes.DefaultImpls.h(this, obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    public String toString() {
        return ReflectionObjectRenderer.f49388a.f(U());
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return FunctionWithAllInvokes.DefaultImpls.b(this, obj);
    }

    private KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, FunctionDescriptor functionDescriptor, Object obj) {
        this.container = kDeclarationContainerImpl;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this.descriptor = ReflectProperties.b(functionDescriptor, new s0(this, str));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.caller = LazyKt__LazyJVMKt.a(lazyThreadSafetyMode, new t0(this));
        this.defaultCaller = LazyKt__LazyJVMKt.a(lazyThreadSafetyMode, new u0(this));
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return FunctionWithAllInvokes.DefaultImpls.c(this, obj, obj2);
    }

    @Override // kotlin.jvm.functions.Function3
    public Object invoke(Object obj, Object obj2, Object obj3) {
        return FunctionWithAllInvokes.DefaultImpls.d(this, obj, obj2, obj3);
    }

    @Override // kotlin.jvm.functions.Function4
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return FunctionWithAllInvokes.DefaultImpls.e(this, obj, obj2, obj3, obj4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KFunctionImpl(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.j(container, "container");
        Intrinsics.j(name, "name");
        Intrinsics.j(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KFunctionImpl(KDeclarationContainerImpl container, FunctionDescriptor descriptor) {
        Intrinsics.j(container, "container");
        Intrinsics.j(descriptor, "descriptor");
        String strF = descriptor.getName().f();
        Intrinsics.i(strF, "asString(...)");
        this(container, strF, RuntimeTypeMapper.f49391a.g(descriptor).get_signature(), descriptor, null, 16, null);
    }
}
