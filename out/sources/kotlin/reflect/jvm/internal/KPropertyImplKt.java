package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.calls.InternalUnderlyingValOfInlineClass;
import kotlin.reflect.jvm.internal.calls.ThrowingCaller;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\"\u0010\f\u001a\u0004\u0018\u00010\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "", "isGetter", "Lkotlin/reflect/jvm/internal/calls/Caller;", "b", "(Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;Z)Lkotlin/reflect/jvm/internal/calls/Caller;", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "g", "(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Z", "", "f", "(Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;)Ljava/lang/Object;", "boundReceiver", "kotlin-reflection"}, k = 2, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nKPropertyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPropertyImpl.kt\nkotlin/reflect/jvm/internal/KPropertyImplKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
public final class KPropertyImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    public static final Caller b(KPropertyImpl.Accessor accessor, boolean z6) {
        JvmFunctionSignature.KotlinFunction kotlinFunctionC;
        Method methodC;
        Caller boundInstance;
        JvmProtoBuf.JvmMethodSignature jvmMethodSignatureA;
        Caller boundStatic;
        Method methodM;
        if (KDeclarationContainerImpl.INSTANCE.a().d(accessor.getProperty().getCom.umeng.ccg.a.x java.lang.String())) {
            return ThrowingCaller.f49435a;
        }
        JvmPropertySignature jvmPropertySignatureF = RuntimeTypeMapper.f49391a.f(accessor.getProperty().U());
        if (jvmPropertySignatureF instanceof JvmPropertySignature.KotlinProperty) {
            JvmPropertySignature.KotlinProperty kotlinProperty = (JvmPropertySignature.KotlinProperty) jvmPropertySignatureF;
            JvmProtoBuf.JvmPropertySignature jvmPropertySignatureF2 = kotlinProperty.getSignature();
            if (z6) {
                if (jvmPropertySignatureF2.E()) {
                    jvmMethodSignatureA = jvmPropertySignatureF2.z();
                } else {
                    jvmMethodSignatureA = null;
                }
            } else if (jvmPropertySignatureF2.F()) {
                jvmMethodSignatureA = jvmPropertySignatureF2.A();
            } else {
                jvmMethodSignatureA = null;
            }
            Method methodW = jvmMethodSignatureA != null ? accessor.getProperty().getCom.google.android.exoplayer2.text.ttml.TtmlNode.RUBY_CONTAINER java.lang.String().w(kotlinProperty.getNameResolver().getString(jvmMethodSignatureA.v()), kotlinProperty.getNameResolver().getString(jvmMethodSignatureA.u())) : null;
            if (methodW != null) {
                if (!Modifier.isStatic(methodW.getModifiers())) {
                    boundStatic = accessor.S() ? new CallerImpl.Method.BoundInstance(methodW, f(accessor)) : new CallerImpl.Method.Instance(methodW);
                } else if (d(accessor)) {
                    boundStatic = accessor.S() ? new CallerImpl.Method.BoundJvmStaticInObject(methodW) : new CallerImpl.Method.JvmStaticInObject(methodW);
                } else {
                    boundStatic = accessor.S() ? new CallerImpl.Method.BoundStatic(methodW, f(accessor)) : new CallerImpl.Method.Static(methodW);
                }
                boundInstance = boundStatic;
            } else if (InlineClassesUtilsKt.e(accessor.getProperty().U()) && Intrinsics.e(accessor.getProperty().U().getVisibility(), DescriptorVisibilities.f49726d)) {
                Class clsS = ValueClassAwareCallerKt.s(accessor.getProperty().U().b());
                if (clsS == null || (methodM = ValueClassAwareCallerKt.m(clsS, accessor.getProperty().U())) == null) {
                    throw new KotlinReflectionInternalError("Underlying property of inline class " + accessor.getProperty() + " should have a field");
                }
                boundInstance = accessor.S() ? new InternalUnderlyingValOfInlineClass.Bound(methodM, f(accessor)) : new InternalUnderlyingValOfInlineClass.Unbound(methodM);
            } else {
                Field fieldD0 = accessor.getProperty().d0();
                if (fieldD0 == null) {
                    throw new KotlinReflectionInternalError("No accessors or field is found for property " + accessor.getProperty());
                }
                boundInstance = c(accessor, z6, fieldD0);
            }
        } else if (jvmPropertySignatureF instanceof JvmPropertySignature.JavaField) {
            boundInstance = c(accessor, z6, ((JvmPropertySignature.JavaField) jvmPropertySignatureF).getField());
        } else {
            if (!(jvmPropertySignatureF instanceof JvmPropertySignature.JavaMethodProperty)) {
                if (!(jvmPropertySignatureF instanceof JvmPropertySignature.MappedKotlinProperty)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z6) {
                    kotlinFunctionC = ((JvmPropertySignature.MappedKotlinProperty) jvmPropertySignatureF).getGetterSignature();
                } else {
                    kotlinFunctionC = ((JvmPropertySignature.MappedKotlinProperty) jvmPropertySignatureF).getSetterSignature();
                    if (kotlinFunctionC == null) {
                        throw new KotlinReflectionInternalError("No setter found for property " + accessor.getProperty());
                    }
                }
                Method methodW2 = accessor.getProperty().getCom.google.android.exoplayer2.text.ttml.TtmlNode.RUBY_CONTAINER java.lang.String().w(kotlinFunctionC.c(), kotlinFunctionC.b());
                if (methodW2 != null) {
                    Modifier.isStatic(methodW2.getModifiers());
                    return accessor.S() ? new CallerImpl.Method.BoundInstance(methodW2, f(accessor)) : new CallerImpl.Method.Instance(methodW2);
                }
                throw new KotlinReflectionInternalError("No accessor found for property " + accessor.getProperty());
            }
            if (z6) {
                methodC = ((JvmPropertySignature.JavaMethodProperty) jvmPropertySignatureF).getGetterMethod();
            } else {
                JvmPropertySignature.JavaMethodProperty javaMethodProperty = (JvmPropertySignature.JavaMethodProperty) jvmPropertySignatureF;
                methodC = javaMethodProperty.getSetterMethod();
                if (methodC == null) {
                    throw new KotlinReflectionInternalError("No source found for setter of Java method property: " + javaMethodProperty.getGetterMethod());
                }
            }
            boundInstance = accessor.S() ? new CallerImpl.Method.BoundInstance(methodC, f(accessor)) : new CallerImpl.Method.Instance(methodC);
        }
        return ValueClassAwareCallerKt.j(boundInstance, accessor.U(), false, 2, null);
    }

    private static final CallerImpl c(KPropertyImpl.Accessor accessor, boolean z6, Field field) {
        CallerImpl boundInstance;
        if (g(accessor.getProperty().U()) || !Modifier.isStatic(field.getModifiers())) {
            if (!z6) {
                boundInstance = accessor.S() ? new CallerImpl.FieldSetter.BoundInstance(field, e(accessor), f(accessor)) : new CallerImpl.FieldSetter.Instance(field, e(accessor));
            } else {
                if (!accessor.S()) {
                    return new CallerImpl.FieldGetter.Instance(field);
                }
                boundInstance = new CallerImpl.FieldGetter.BoundInstance(field, f(accessor));
            }
        } else if (d(accessor)) {
            if (z6) {
                return accessor.S() ? new CallerImpl.FieldGetter.BoundJvmStaticInObject(field) : new CallerImpl.FieldGetter.JvmStaticInObject(field);
            }
            boundInstance = accessor.S() ? new CallerImpl.FieldSetter.BoundJvmStaticInObject(field, e(accessor)) : new CallerImpl.FieldSetter.JvmStaticInObject(field, e(accessor));
        } else {
            if (z6) {
                return new CallerImpl.FieldGetter.Static(field);
            }
            boundInstance = new CallerImpl.FieldSetter.Static(field, e(accessor));
        }
        return boundInstance;
    }

    private static final boolean d(KPropertyImpl.Accessor accessor) {
        return accessor.getProperty().U().getAnnotations().j(UtilKt.j());
    }

    private static final boolean e(KPropertyImpl.Accessor accessor) {
        return !TypeUtils.l(accessor.getProperty().U().getType());
    }

    public static final Object f(KPropertyImpl.Accessor accessor) {
        Intrinsics.j(accessor, "<this>");
        return accessor.getProperty().Z();
    }

    private static final boolean g(PropertyDescriptor propertyDescriptor) {
        DeclarationDescriptor declarationDescriptorB = propertyDescriptor.b();
        Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
        if (!DescriptorUtils.x(declarationDescriptorB)) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorB2 = declarationDescriptorB.b();
        return !(DescriptorUtils.C(declarationDescriptorB2) || DescriptorUtils.t(declarationDescriptorB2)) || ((propertyDescriptor instanceof DeserializedPropertyDescriptor) && JvmProtoBufUtil.f(((DeserializedPropertyDescriptor) propertyDescriptor).H()));
    }
}
