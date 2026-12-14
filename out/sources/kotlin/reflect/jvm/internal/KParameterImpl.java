package kotlin.reflect.jvm.internal;

import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bc;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001=B1\u0012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0012\u0012\u0006\u0010\u001b\u001a\u00020\f\u0012\u0006\u0010!\u001a\u00020\u001c\u0012\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\"09¢\u0006\u0004\b;\u0010<J#\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R!\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010,R\u0016\u0010/\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0011R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00105¨\u0006>"}, d2 = {"Lkotlin/reflect/jvm/internal/KParameterImpl;", "Lkotlin/reflect/KParameter;", "", "Ljava/lang/reflect/Type;", "types", "e", "([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "b", "Lkotlin/reflect/jvm/internal/KCallableImpl;", bc.aM, "()Lkotlin/reflect/jvm/internal/KCallableImpl;", "callable", "f0", "I", "getIndex", "index", "Lkotlin/reflect/KParameter$Kind;", "g0", "Lkotlin/reflect/KParameter$Kind;", "getKind", "()Lkotlin/reflect/KParameter$Kind;", "kind", "Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "h0", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", "descriptor", "", "", "i0", "getAnnotations", "()Ljava/util/List;", "annotations", "getName", "name", "Lkotlin/reflect/KType;", "getType", "()Lkotlin/reflect/KType;", "type", "l", "()Z", "isOptional", "f", "isVararg", "Lkotlin/Function0;", "computeDescriptor", "<init>", "(Lkotlin/reflect/jvm/internal/KCallableImpl;ILkotlin/reflect/KParameter$Kind;Lkotlin/jvm/functions/Function0;)V", bc.aB, "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nKParameterImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KParameterImpl.kt\nkotlin/reflect/jvm/internal/KParameterImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,113:1\n1#2:114\n37#3,2:115\n37#3,2:117\n*S KotlinDebug\n*F\n+ 1 KParameterImpl.kt\nkotlin/reflect/jvm/internal/KParameterImpl\n*L\n89#1:115,2\n92#1:117,2\n*E\n"})
public final class KParameterImpl implements KParameter {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f49342j0 = {Reflection.j(new PropertyReference1Impl(Reflection.b(KParameterImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), Reflection.j(new PropertyReference1Impl(Reflection.b(KParameterImpl.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final KCallableImpl callable;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private final KParameter.Kind kind;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal descriptor;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal annotations;

    private static final class a implements Type {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Type[] f49348b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final int f49349f0;

        public a(Type[] types) {
            Intrinsics.j(types, "types");
            this.f49348b = types;
            this.f49349f0 = Arrays.hashCode(types);
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Arrays.equals(this.f49348b, ((a) obj).f49348b);
        }

        @Override // java.lang.reflect.Type
        public String getTypeName() {
            return ArraysKt___ArraysKt.a0(this.f49348b, SearchAddress.SEPARATOR, "[", "]", 0, null, null, 56, null);
        }

        public int hashCode() {
            return this.f49349f0;
        }

        public String toString() {
            return getTypeName();
        }
    }

    public KParameterImpl(KCallableImpl callable, int i7, KParameter.Kind kind, Function0 computeDescriptor) {
        Intrinsics.j(callable, "callable");
        Intrinsics.j(kind, "kind");
        Intrinsics.j(computeDescriptor, "computeDescriptor");
        this.callable = callable;
        this.index = i7;
        this.kind = kind;
        this.descriptor = ReflectProperties.c(computeDescriptor);
        this.annotations = ReflectProperties.c(new e1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type a(KParameterImpl this$0) {
        List listH0;
        Intrinsics.j(this$0, "this$0");
        ParameterDescriptor parameterDescriptorJ = this$0.j();
        if ((parameterDescriptorJ instanceof ReceiverParameterDescriptor) && Intrinsics.e(UtilKt.i(this$0.callable.U()), parameterDescriptorJ) && this$0.callable.U().getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            DeclarationDescriptor declarationDescriptorB = this$0.callable.U().b();
            Intrinsics.h(declarationDescriptorB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class clsQ = UtilKt.q((ClassDescriptor) declarationDescriptorB);
            if (clsQ != null) {
                return clsQ;
            }
            throw new KotlinReflectionInternalError("Cannot determine receiver Java type of inherited declaration: " + parameterDescriptorJ);
        }
        Caller callerM = this$0.callable.M();
        if (!(callerM instanceof ValueClassAwareCaller)) {
            if (!(callerM instanceof ValueClassAwareCaller.MultiFieldValueClassPrimaryConstructorCaller)) {
                return (Type) callerM.getParameterTypes().get(this$0.getIndex());
            }
            Class[] clsArr = (Class[]) ((Collection) ((ValueClassAwareCaller.MultiFieldValueClassPrimaryConstructorCaller) callerM).getOriginalParametersGroups().get(this$0.getIndex())).toArray(new Class[0]);
            return this$0.e((Type[]) Arrays.copyOf(clsArr, clsArr.length));
        }
        if (this$0.callable.S()) {
            ValueClassAwareCaller valueClassAwareCaller = (ValueClassAwareCaller) callerM;
            IntRange intRangeF = valueClassAwareCaller.f(this$0.getIndex() + 1);
            int i7 = valueClassAwareCaller.f(0).getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() + 1;
            listH0 = CollectionsKt___CollectionsKt.H0(valueClassAwareCaller.getParameterTypes(), new IntRange(intRangeF.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() - i7, intRangeF.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() - i7));
        } else {
            ValueClassAwareCaller valueClassAwareCaller2 = (ValueClassAwareCaller) callerM;
            listH0 = CollectionsKt___CollectionsKt.H0(valueClassAwareCaller2.getParameterTypes(), valueClassAwareCaller2.f(this$0.getIndex()));
        }
        Type[] typeArr = (Type[]) listH0.toArray(new Type[0]);
        return this$0.e((Type[]) Arrays.copyOf(typeArr, typeArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(KParameterImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        return UtilKt.e(this$0.j());
    }

    private final Type e(Type... types) {
        int length = types.length;
        if (length != 0) {
            return length != 1 ? new a(types) : (Type) ArraysKt___ArraysKt.m0(types);
        }
        throw new KotlinReflectionNotSupportedError("Expected at least 1 type for compound type");
    }

    private final ParameterDescriptor j() {
        Object objB = this.descriptor.b(this, f49342j0[0]);
        Intrinsics.i(objB, "getValue(...)");
        return (ParameterDescriptor) objB;
    }

    public boolean equals(Object other) {
        if (other instanceof KParameterImpl) {
            KParameterImpl kParameterImpl = (KParameterImpl) other;
            if (Intrinsics.e(this.callable, kParameterImpl.callable) && getIndex() == kParameterImpl.getIndex()) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KParameter
    public boolean f() {
        ParameterDescriptor parameterDescriptorJ = j();
        return (parameterDescriptorJ instanceof ValueParameterDescriptor) && ((ValueParameterDescriptor) parameterDescriptorJ).x0() != null;
    }

    @Override // kotlin.reflect.KParameter
    public int getIndex() {
        return this.index;
    }

    @Override // kotlin.reflect.KParameter
    public KParameter.Kind getKind() {
        return this.kind;
    }

    @Override // kotlin.reflect.KParameter
    public String getName() {
        ParameterDescriptor parameterDescriptorJ = j();
        ValueParameterDescriptor valueParameterDescriptor = parameterDescriptorJ instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) parameterDescriptorJ : null;
        if (valueParameterDescriptor == null || valueParameterDescriptor.b().l0()) {
            return null;
        }
        Name name = valueParameterDescriptor.getName();
        Intrinsics.i(name, "getName(...)");
        if (name.n()) {
            return null;
        }
        return name.f();
    }

    @Override // kotlin.reflect.KParameter
    public KType getType() {
        KotlinType type = j().getType();
        Intrinsics.i(type, "getType(...)");
        return new KTypeImpl(type, new f1(this));
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final KCallableImpl getCallable() {
        return this.callable;
    }

    public int hashCode() {
        return (this.callable.hashCode() * 31) + Integer.hashCode(getIndex());
    }

    @Override // kotlin.reflect.KParameter
    public boolean l() {
        ParameterDescriptor parameterDescriptorJ = j();
        ValueParameterDescriptor valueParameterDescriptor = parameterDescriptorJ instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) parameterDescriptorJ : null;
        if (valueParameterDescriptor != null) {
            return DescriptorUtilsKt.f(valueParameterDescriptor);
        }
        return false;
    }

    public String toString() {
        return ReflectionObjectRenderer.f49388a.j(this);
    }
}
