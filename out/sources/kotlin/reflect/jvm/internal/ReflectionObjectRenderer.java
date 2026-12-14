package kotlin.reflect.jvm.internal;

import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bc;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001c\u001a\u00020\u001b*\u00060\u0017j\u0002`\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u001b*\u00060\u0017j\u0002`\u00182\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lkotlin/reflect/jvm/internal/ReflectionObjectRenderer;", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "descriptor", "", "e", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "k", "(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "f", "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Ljava/lang/String;", "invoke", bc.aM, "Lkotlin/reflect/jvm/internal/KParameterImpl;", "parameter", "j", "(Lkotlin/reflect/jvm/internal/KParameterImpl;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "type", "l", "(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "receiver", "", "appendReceiverType", "(Ljava/lang/StringBuilder;Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;)V", "callable", "appendReceivers", "(Ljava/lang/StringBuilder;Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)V", "Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;", "b", "Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;", "renderer", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
public final class ReflectionObjectRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReflectionObjectRenderer f49388a = new ReflectionObjectRenderer();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final DescriptorRenderer renderer = DescriptorRenderer.f51623h;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49390a;

        static {
            int[] iArr = new int[KParameter.Kind.values().length];
            try {
                iArr[KParameter.Kind.EXTENSION_RECEIVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KParameter.Kind.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KParameter.Kind.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49390a = iArr;
        }
    }

    private ReflectionObjectRenderer() {
    }

    private final void c(StringBuilder sb, ReceiverParameterDescriptor receiverParameterDescriptor) {
        if (receiverParameterDescriptor != null) {
            KotlinType type = receiverParameterDescriptor.getType();
            Intrinsics.i(type, "getType(...)");
            sb.append(l(type));
            sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
        }
    }

    private final void d(StringBuilder sb, CallableDescriptor callableDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorI = UtilKt.i(callableDescriptor);
        ReceiverParameterDescriptor receiverParameterDescriptorC0 = callableDescriptor.c0();
        c(sb, receiverParameterDescriptorI);
        boolean z6 = (receiverParameterDescriptorI == null || receiverParameterDescriptorC0 == null) ? false : true;
        if (z6) {
            sb.append("(");
        }
        c(sb, receiverParameterDescriptorC0);
        if (z6) {
            sb.append(")");
        }
    }

    private final String e(CallableDescriptor descriptor) {
        if (descriptor instanceof PropertyDescriptor) {
            return k((PropertyDescriptor) descriptor);
        }
        if (descriptor instanceof FunctionDescriptor) {
            return f((FunctionDescriptor) descriptor);
        }
        throw new IllegalStateException(("Illegal callable: " + descriptor).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence g(ValueParameterDescriptor valueParameterDescriptor) {
        ReflectionObjectRenderer reflectionObjectRenderer = f49388a;
        KotlinType type = valueParameterDescriptor.getType();
        Intrinsics.i(type, "getType(...)");
        return reflectionObjectRenderer.l(type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i(ValueParameterDescriptor valueParameterDescriptor) {
        ReflectionObjectRenderer reflectionObjectRenderer = f49388a;
        KotlinType type = valueParameterDescriptor.getType();
        Intrinsics.i(type, "getType(...)");
        return reflectionObjectRenderer.l(type);
    }

    public final String f(FunctionDescriptor descriptor) {
        Intrinsics.j(descriptor, "descriptor");
        StringBuilder sb = new StringBuilder();
        sb.append("fun ");
        ReflectionObjectRenderer reflectionObjectRenderer = f49388a;
        reflectionObjectRenderer.d(sb, descriptor);
        DescriptorRenderer descriptorRenderer = renderer;
        Name name = descriptor.getName();
        Intrinsics.i(name, "getName(...)");
        sb.append(descriptorRenderer.T(name, true));
        List listG = descriptor.g();
        Intrinsics.i(listG, "getValueParameters(...)");
        CollectionsKt___CollectionsKt.n0(listG, sb, SearchAddress.SEPARATOR, "(", ")", 0, null, x1.f52581b, 48, null);
        sb.append(": ");
        KotlinType returnType = descriptor.getReturnType();
        Intrinsics.g(returnType);
        sb.append(reflectionObjectRenderer.l(returnType));
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final String h(FunctionDescriptor invoke) {
        Intrinsics.j(invoke, "invoke");
        StringBuilder sb = new StringBuilder();
        ReflectionObjectRenderer reflectionObjectRenderer = f49388a;
        reflectionObjectRenderer.d(sb, invoke);
        List listG = invoke.g();
        Intrinsics.i(listG, "getValueParameters(...)");
        CollectionsKt___CollectionsKt.n0(listG, sb, SearchAddress.SEPARATOR, "(", ")", 0, null, y1.f52584b, 48, null);
        sb.append(" -> ");
        KotlinType returnType = invoke.getReturnType();
        Intrinsics.g(returnType);
        sb.append(reflectionObjectRenderer.l(returnType));
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final String j(KParameterImpl parameter) {
        Intrinsics.j(parameter, "parameter");
        StringBuilder sb = new StringBuilder();
        int i7 = WhenMappings.f49390a[parameter.getKind().ordinal()];
        if (i7 == 1) {
            sb.append("extension receiver parameter");
        } else if (i7 == 2) {
            sb.append("instance parameter");
        } else {
            if (i7 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            sb.append("parameter #" + parameter.getIndex() + ' ' + parameter.getName());
        }
        sb.append(" of ");
        sb.append(f49388a.e(parameter.getCallable().U()));
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final String k(PropertyDescriptor descriptor) {
        Intrinsics.j(descriptor, "descriptor");
        StringBuilder sb = new StringBuilder();
        sb.append(descriptor.z() ? "var " : "val ");
        ReflectionObjectRenderer reflectionObjectRenderer = f49388a;
        reflectionObjectRenderer.d(sb, descriptor);
        DescriptorRenderer descriptorRenderer = renderer;
        Name name = descriptor.getName();
        Intrinsics.i(name, "getName(...)");
        sb.append(descriptorRenderer.T(name, true));
        sb.append(": ");
        KotlinType type = descriptor.getType();
        Intrinsics.i(type, "getType(...)");
        sb.append(reflectionObjectRenderer.l(type));
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final String l(KotlinType type) {
        Intrinsics.j(type, "type");
        return renderer.U(type);
    }
}
