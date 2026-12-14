package kotlin.reflect.jvm.internal;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KCallable;
import kotlin.reflect.KParameter;
import kotlin.reflect.KType;
import kotlin.reflect.KVisibility;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.ReflectJvmMapping;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\bZ\u0010[J\u0017\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u00028\u00002\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00028\u00002\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\"\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00028\u00002\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0010J3\u0010\u001d\u001a\u00028\u00002\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\r2\f\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eR.\u0010%\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020! \"*\n\u0012\u0004\u0012\u00020!\u0018\u00010 0 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R.\u0010(\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b \"*\n\u0012\u0004\u0012\u00020\b\u0018\u00010&0&0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010$R\"\u0010+\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010)0)0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010$R.\u0010.\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020, \"*\n\u0012\u0004\u0012\u00020,\u0018\u00010 0 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010$R2\u00100\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \"*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00040\u00040\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010$R\u001a\u00105\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0006\u0012\u0002\b\u0003068&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u001a\u0010;\u001a\b\u0012\u0002\b\u0003\u0018\u0001068&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u00108R\u0014\u0010?\u001a\u00020<8&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010B\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020!0 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\b0 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010DR\u0014\u0010J\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020K0 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010DR\u0016\u0010Q\u001a\u0004\u0018\u00010N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010R\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010AR\u0014\u0010S\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010AR\u0014\u0010T\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010AR\u0014\u0010U\u001a\u0002028DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010AR\u0014\u0010Y\u001a\u00020V8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006\\"}, d2 = {"Lkotlin/reflect/jvm/internal/KCallableImpl;", "R", "Lkotlin/reflect/KCallable;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "", "", "L", "()[Ljava/lang/Object;", "Lkotlin/reflect/KParameter;", "parameter", "", "Q", "(Lkotlin/reflect/KParameter;)I", "", "args", "H", "(Ljava/util/Map;)Ljava/lang/Object;", "Lkotlin/reflect/KType;", "type", "J", "(Lkotlin/reflect/KType;)Ljava/lang/Object;", "Ljava/lang/reflect/Type;", "K", "()Ljava/lang/reflect/Type;", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "callBy", "Lkotlin/coroutines/Continuation;", "continuationArgument", "I", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "", "", "kotlin.jvm.PlatformType", "b", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "_annotations", "Ljava/util/ArrayList;", "f0", "_parameters", "Lkotlin/reflect/jvm/internal/KTypeImpl;", "g0", "_returnType", "Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "h0", "_typeParameters", "i0", "_absentArguments", "Lkotlin/Lazy;", "", "j0", "Lkotlin/Lazy;", "parametersNeedMFVCFlattening", "Lkotlin/reflect/jvm/internal/calls/Caller;", "M", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", "O", "defaultCaller", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "N", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", TtmlNode.RUBY_CONTAINER, ExifInterface.LATITUDE_SOUTH, "()Z", "isBound", "getAnnotations", "()Ljava/util/List;", "annotations", "getParameters", "parameters", "getReturnType", "()Lkotlin/reflect/KType;", "returnType", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "typeParameters", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "visibility", "isFinal", "isOpen", "isAbstract", "isAnnotationConstructor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "descriptor", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nKCallableImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n+ 2 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,276:1\n227#2,5:277\n227#2,5:282\n227#2,5:287\n227#2,5:292\n227#2,2:302\n229#2,3:306\n1#3:297\n1557#4:298\n1628#4,3:299\n1010#4,2:309\n1557#4:311\n1628#4,3:312\n1782#4,4:315\n1863#4,2:319\n1755#4,3:321\n37#5,2:304\n*S KotlinDebug\n*F\n+ 1 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n*L\n107#1:277,5\n158#1:282,5\n206#1:287,5\n214#1:292,5\n248#1:302,2\n248#1:306,3\n234#1:298\n234#1:299,3\n65#1:309,2\n85#1:311\n85#1:312,3\n124#1:315,4\n132#1:319,2\n220#1:321,3\n249#1:304,2\n*E\n"})
public abstract class KCallableImpl<R> implements KCallable<R>, KTypeParameterOwnerImpl {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal _annotations;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal _parameters;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal _returnType;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal _typeParameters;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal _absentArguments;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private final Lazy parametersNeedMFVCFlattening;

    public KCallableImpl() {
        ReflectProperties.LazySoftVal lazySoftValC = ReflectProperties.c(new i(this));
        Intrinsics.i(lazySoftValC, "lazySoft(...)");
        this._annotations = lazySoftValC;
        ReflectProperties.LazySoftVal lazySoftValC2 = ReflectProperties.c(new j(this));
        Intrinsics.i(lazySoftValC2, "lazySoft(...)");
        this._parameters = lazySoftValC2;
        ReflectProperties.LazySoftVal lazySoftValC3 = ReflectProperties.c(new k(this));
        Intrinsics.i(lazySoftValC3, "lazySoft(...)");
        this._returnType = lazySoftValC3;
        ReflectProperties.LazySoftVal lazySoftValC4 = ReflectProperties.c(new l(this));
        Intrinsics.i(lazySoftValC4, "lazySoft(...)");
        this._typeParameters = lazySoftValC4;
        ReflectProperties.LazySoftVal lazySoftValC5 = ReflectProperties.c(new m(this));
        Intrinsics.i(lazySoftValC5, "lazySoft(...)");
        this._absentArguments = lazySoftValC5;
        this.parametersNeedMFVCFlattening = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new n(this));
    }

    private final Object H(Map args) throws IllegalCallableAccessException {
        Object objJ;
        List<KParameter> parameters = getParameters();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(parameters, 10));
        for (KParameter kParameter : parameters) {
            if (args.containsKey(kParameter)) {
                objJ = args.get(kParameter);
                if (objJ == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + kParameter + ')');
                }
            } else if (kParameter.l()) {
                objJ = null;
            } else {
                if (!kParameter.f()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
                }
                objJ = J(kParameter.getType());
            }
            arrayList.add(objJ);
        }
        Caller callerO = O();
        if (callerO != null) {
            try {
                return callerO.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e7) {
                throw new IllegalCallableAccessException(e7);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + U());
    }

    private final Object J(KType type) {
        Class clsB = JvmClassMappingKt.b(KTypesJvm.b(type));
        if (clsB.isArray()) {
            Object objNewInstance = Array.newInstance(clsB.getComponentType(), 0);
            Intrinsics.i(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + clsB.getSimpleName() + ", because it is not an array type");
    }

    private final Type K() {
        Type[] lowerBounds;
        if (!isSuspend()) {
            return null;
        }
        Object objT0 = CollectionsKt___CollectionsKt.t0(M().getParameterTypes());
        ParameterizedType parameterizedType = objT0 instanceof ParameterizedType ? (ParameterizedType) objT0 : null;
        if (!Intrinsics.e(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.i(actualTypeArguments, "getActualTypeArguments(...)");
        Object objM0 = ArraysKt___ArraysKt.m0(actualTypeArguments);
        WildcardType wildcardType = objM0 instanceof WildcardType ? (WildcardType) objM0 : null;
        if (wildcardType == null || (lowerBounds = wildcardType.getLowerBounds()) == null) {
            return null;
        }
        return (Type) ArraysKt___ArraysKt.J(lowerBounds);
    }

    private final Object[] L() {
        return (Object[]) ((Object[]) this._absentArguments.invoke()).clone();
    }

    private final int Q(KParameter parameter) {
        if (!((Boolean) this.parametersNeedMFVCFlattening.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before".toString());
        }
        if (!UtilKt.k(parameter.getType())) {
            return 1;
        }
        KType type = parameter.getType();
        Intrinsics.h(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        List listN = ValueClassAwareCallerKt.n(TypeSubstitutionKt.a(((KTypeImpl) type).getType()));
        Intrinsics.g(listN);
        return listN.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T(KCallableImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        List parameters = this$0.getParameters();
        if ((parameters instanceof Collection) && parameters.isEmpty()) {
            return false;
        }
        Iterator it = parameters.iterator();
        while (it.hasNext()) {
            if (UtilKt.k(((KParameter) it.next()).getType())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] b(KCallableImpl this$0) {
        int iQ;
        Intrinsics.j(this$0, "this$0");
        List<KParameter> parameters = this$0.getParameters();
        int size = parameters.size() + (this$0.isSuspend() ? 1 : 0);
        if (((Boolean) this$0.parametersNeedMFVCFlattening.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).booleanValue()) {
            iQ = 0;
            for (KParameter kParameter : parameters) {
                iQ += kParameter.getKind() == KParameter.Kind.VALUE ? this$0.Q(kParameter) : 0;
            }
        } else {
            List list = parameters;
            if ((list instanceof Collection) && list.isEmpty()) {
                iQ = 0;
            } else {
                Iterator it = list.iterator();
                iQ = 0;
                while (it.hasNext()) {
                    if (((KParameter) it.next()).getKind() == KParameter.Kind.VALUE && (iQ = iQ + 1) < 0) {
                        kotlin.collections.f.t();
                    }
                }
            }
        }
        int i7 = (iQ + 31) / 32;
        Object[] objArr = new Object[size + i7 + 1];
        for (KParameter kParameter2 : parameters) {
            if (kParameter2.l() && !UtilKt.l(kParameter2.getType())) {
                objArr[kParameter2.getIndex()] = UtilKt.g(ReflectJvmMapping.f(kParameter2.getType()));
            } else if (kParameter2.f()) {
                objArr[kParameter2.getIndex()] = this$0.J(kParameter2.getType());
            }
        }
        for (int i8 = 0; i8 < i7; i8++) {
            objArr[size + i8] = 0;
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(KCallableImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        return UtilKt.e(this$0.U());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList d(KCallableImpl this$0) {
        int i7;
        Intrinsics.j(this$0, "this$0");
        CallableMemberDescriptor callableMemberDescriptorP = this$0.U();
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        if (this$0.S()) {
            i7 = 0;
        } else {
            ReceiverParameterDescriptor receiverParameterDescriptorI = UtilKt.i(callableMemberDescriptorP);
            if (receiverParameterDescriptorI != null) {
                arrayList.add(new KParameterImpl(this$0, 0, KParameter.Kind.INSTANCE, new o(receiverParameterDescriptorI)));
                i7 = 1;
            } else {
                i7 = 0;
            }
            ReceiverParameterDescriptor receiverParameterDescriptorC0 = callableMemberDescriptorP.c0();
            if (receiverParameterDescriptorC0 != null) {
                arrayList.add(new KParameterImpl(this$0, i7, KParameter.Kind.EXTENSION_RECEIVER, new p(receiverParameterDescriptorC0)));
                i7++;
            }
        }
        int size = callableMemberDescriptorP.g().size();
        while (i8 < size) {
            arrayList.add(new KParameterImpl(this$0, i7, KParameter.Kind.VALUE, new q(callableMemberDescriptorP, i8)));
            i8++;
            i7++;
        }
        if (this$0.R() && (callableMemberDescriptorP instanceof JavaCallableMemberDescriptor) && arrayList.size() > 1) {
            kotlin.collections.j.z(arrayList, new Comparator() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$lambda$5$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return kotlin.comparisons.b.d(((KParameter) obj).getName(), ((KParameter) obj2).getName());
                }
            });
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterDescriptor e(ReceiverParameterDescriptor receiverParameterDescriptor) {
        return receiverParameterDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterDescriptor o(ReceiverParameterDescriptor receiverParameterDescriptor) {
        return receiverParameterDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterDescriptor p(CallableMemberDescriptor descriptor, int i7) {
        Intrinsics.j(descriptor, "$descriptor");
        Object obj = descriptor.g().get(i7);
        Intrinsics.i(obj, "get(...)");
        return (ParameterDescriptor) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KTypeImpl q(KCallableImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        KotlinType returnType = this$0.U().getReturnType();
        Intrinsics.g(returnType);
        return new KTypeImpl(returnType, new r(this$0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type v(KCallableImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        Type typeK = this$0.K();
        return typeK == null ? this$0.M().getReturnType() : typeK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w(KCallableImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        List typeParameters = this$0.U().getTypeParameters();
        Intrinsics.i(typeParameters, "getTypeParameters(...)");
        List<TypeParameterDescriptor> list = typeParameters;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            Intrinsics.g(typeParameterDescriptor);
            arrayList.add(new KTypeParameterImpl(this$0, typeParameterDescriptor));
        }
        return arrayList;
    }

    public final Object I(Map args, Continuation continuationArgument) throws IllegalCallableAccessException {
        Intrinsics.j(args, "args");
        List<KParameter> parameters = getParameters();
        boolean z6 = false;
        if (parameters.isEmpty()) {
            try {
                return M().call(isSuspend() ? new Continuation[]{continuationArgument} : new Continuation[0]);
            } catch (IllegalAccessException e7) {
                throw new IllegalCallableAccessException(e7);
            }
        }
        int size = parameters.size() + (isSuspend() ? 1 : 0);
        Object[] objArrL = L();
        if (isSuspend()) {
            objArrL[parameters.size()] = continuationArgument;
        }
        boolean zBooleanValue = ((Boolean) this.parametersNeedMFVCFlattening.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).booleanValue();
        int i7 = 0;
        for (KParameter kParameter : parameters) {
            int iQ = zBooleanValue ? Q(kParameter) : 1;
            if (args.containsKey(kParameter)) {
                objArrL[kParameter.getIndex()] = args.get(kParameter);
            } else if (kParameter.l()) {
                if (zBooleanValue) {
                    int i8 = i7 + iQ;
                    for (int i9 = i7; i9 < i8; i9++) {
                        int i10 = (i9 / 32) + size;
                        Object obj = objArrL[i10];
                        Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArrL[i10] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i9 % 32)));
                    }
                } else {
                    int i11 = (i7 / 32) + size;
                    Object obj2 = objArrL[i11];
                    Intrinsics.h(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArrL[i11] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i7 % 32)));
                }
                z6 = true;
            } else if (!kParameter.f()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
            }
            if (kParameter.getKind() == KParameter.Kind.VALUE) {
                i7 += iQ;
            }
        }
        if (!z6) {
            try {
                Caller callerM = M();
                Object[] objArrCopyOf = Arrays.copyOf(objArrL, size);
                Intrinsics.i(objArrCopyOf, "copyOf(...)");
                return callerM.call(objArrCopyOf);
            } catch (IllegalAccessException e8) {
                throw new IllegalCallableAccessException(e8);
            }
        }
        Caller callerO = O();
        if (callerO != null) {
            try {
                return callerO.call(objArrL);
            } catch (IllegalAccessException e9) {
                throw new IllegalCallableAccessException(e9);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + U());
    }

    public abstract Caller M();

    /* JADX INFO: renamed from: N */
    public abstract KDeclarationContainerImpl getContainer();

    public abstract Caller O();

    /* JADX INFO: renamed from: P */
    public abstract CallableMemberDescriptor U();

    protected final boolean R() {
        return Intrinsics.e(getName(), "<init>") && getContainer().getJClass().isAnnotation();
    }

    public abstract boolean S();

    @Override // kotlin.reflect.KCallable
    public Object call(Object... args) throws IllegalCallableAccessException {
        Intrinsics.j(args, "args");
        try {
            return M().call(args);
        } catch (IllegalAccessException e7) {
            throw new IllegalCallableAccessException(e7);
        }
    }

    @Override // kotlin.reflect.KCallable
    public Object callBy(Map args) {
        Intrinsics.j(args, "args");
        return R() ? H(args) : I(args, null);
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
        Object objInvoke = this._annotations.invoke();
        Intrinsics.i(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.KCallable
    public List getParameters() {
        Object objInvoke = this._parameters.invoke();
        Intrinsics.i(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.KCallable
    public KType getReturnType() {
        Object objInvoke = this._returnType.invoke();
        Intrinsics.i(objInvoke, "invoke(...)");
        return (KType) objInvoke;
    }

    @Override // kotlin.reflect.KCallable
    public List getTypeParameters() {
        Object objInvoke = this._typeParameters.invoke();
        Intrinsics.i(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.KCallable
    public KVisibility getVisibility() {
        DescriptorVisibility visibility = U().getVisibility();
        Intrinsics.i(visibility, "getVisibility(...)");
        return UtilKt.r(visibility);
    }

    @Override // kotlin.reflect.KCallable
    public boolean isAbstract() {
        return U().f() == Modality.ABSTRACT;
    }

    @Override // kotlin.reflect.KCallable
    public boolean isFinal() {
        return U().f() == Modality.FINAL;
    }

    @Override // kotlin.reflect.KCallable
    public boolean isOpen() {
        return U().f() == Modality.OPEN;
    }
}
