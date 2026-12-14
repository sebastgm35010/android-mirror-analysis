package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.AnnotationArgumentsRenderingPolicy;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererModifier;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public class MemberComparator implements Comparator<DeclarationDescriptor> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MemberComparator f51690b = new MemberComparator();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final DescriptorRenderer f51691f0 = DescriptorRenderer.f51616a.b(new a());

    public static class NameAndTypeMemberComparator implements Comparator<DeclarationDescriptor> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final NameAndTypeMemberComparator f51692b = new NameAndTypeMemberComparator();

        private NameAndTypeMemberComparator() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Integer c(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            int iD = d(declarationDescriptor2) - d(declarationDescriptor);
            if (iD != 0) {
                return Integer.valueOf(iD);
            }
            if (DescriptorUtils.B(declarationDescriptor) && DescriptorUtils.B(declarationDescriptor2)) {
                return 0;
            }
            int iCompareTo = declarationDescriptor.getName().compareTo(declarationDescriptor2.getName());
            if (iCompareTo != 0) {
                return Integer.valueOf(iCompareTo);
            }
            return null;
        }

        private static int d(DeclarationDescriptor declarationDescriptor) {
            if (DescriptorUtils.B(declarationDescriptor)) {
                return 8;
            }
            if (declarationDescriptor instanceof ConstructorDescriptor) {
                return 7;
            }
            if (declarationDescriptor instanceof PropertyDescriptor) {
                return ((PropertyDescriptor) declarationDescriptor).c0() == null ? 6 : 5;
            }
            if (declarationDescriptor instanceof FunctionDescriptor) {
                return ((FunctionDescriptor) declarationDescriptor).c0() == null ? 4 : 3;
            }
            if (declarationDescriptor instanceof ClassDescriptor) {
                return 2;
            }
            return declarationDescriptor instanceof TypeAliasDescriptor ? 1 : 0;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            Integer numC = c(declarationDescriptor, declarationDescriptor2);
            if (numC != null) {
                return numC.intValue();
            }
            return 0;
        }
    }

    static class a implements Function1 {
        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(DescriptorRendererOptions descriptorRendererOptions) {
            descriptorRendererOptions.l(false);
            descriptorRendererOptions.g(true);
            descriptorRendererOptions.p(AnnotationArgumentsRenderingPolicy.UNLESS_EMPTY);
            descriptorRendererOptions.f(DescriptorRendererModifier.ALL);
            return Unit.f48771a;
        }
    }

    private MemberComparator() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        Integer numC = NameAndTypeMemberComparator.c(declarationDescriptor, declarationDescriptor2);
        if (numC != null) {
            return numC.intValue();
        }
        if ((declarationDescriptor instanceof TypeAliasDescriptor) && (declarationDescriptor2 instanceof TypeAliasDescriptor)) {
            DescriptorRenderer descriptorRenderer = f51691f0;
            int iCompareTo = descriptorRenderer.U(((TypeAliasDescriptor) declarationDescriptor).w0()).compareTo(descriptorRenderer.U(((TypeAliasDescriptor) declarationDescriptor2).w0()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        } else if ((declarationDescriptor instanceof CallableDescriptor) && (declarationDescriptor2 instanceof CallableDescriptor)) {
            CallableDescriptor callableDescriptor = (CallableDescriptor) declarationDescriptor;
            CallableDescriptor callableDescriptor2 = (CallableDescriptor) declarationDescriptor2;
            ReceiverParameterDescriptor receiverParameterDescriptorC0 = callableDescriptor.c0();
            ReceiverParameterDescriptor receiverParameterDescriptorC1 = callableDescriptor2.c0();
            if (receiverParameterDescriptorC0 != null) {
                DescriptorRenderer descriptorRenderer2 = f51691f0;
                int iCompareTo2 = descriptorRenderer2.U(receiverParameterDescriptorC0.getType()).compareTo(descriptorRenderer2.U(receiverParameterDescriptorC1.getType()));
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
            }
            List listG = callableDescriptor.g();
            List listG2 = callableDescriptor2.g();
            for (int i7 = 0; i7 < Math.min(listG.size(), listG2.size()); i7++) {
                DescriptorRenderer descriptorRenderer3 = f51691f0;
                int iCompareTo3 = descriptorRenderer3.U(((ValueParameterDescriptor) listG.get(i7)).getType()).compareTo(descriptorRenderer3.U(((ValueParameterDescriptor) listG2.get(i7)).getType()));
                if (iCompareTo3 != 0) {
                    return iCompareTo3;
                }
            }
            int size = listG.size() - listG2.size();
            if (size != 0) {
                return size;
            }
            List typeParameters = callableDescriptor.getTypeParameters();
            List typeParameters2 = callableDescriptor2.getTypeParameters();
            for (int i8 = 0; i8 < Math.min(typeParameters.size(), typeParameters2.size()); i8++) {
                List upperBounds = ((TypeParameterDescriptor) typeParameters.get(i8)).getUpperBounds();
                List upperBounds2 = ((TypeParameterDescriptor) typeParameters2.get(i8)).getUpperBounds();
                int size2 = upperBounds.size() - upperBounds2.size();
                if (size2 != 0) {
                    return size2;
                }
                for (int i9 = 0; i9 < upperBounds.size(); i9++) {
                    DescriptorRenderer descriptorRenderer4 = f51691f0;
                    int iCompareTo4 = descriptorRenderer4.U((KotlinType) upperBounds.get(i9)).compareTo(descriptorRenderer4.U((KotlinType) upperBounds2.get(i9)));
                    if (iCompareTo4 != 0) {
                        return iCompareTo4;
                    }
                }
            }
            int size3 = typeParameters.size() - typeParameters2.size();
            if (size3 != 0) {
                return size3;
            }
            if ((callableDescriptor instanceof CallableMemberDescriptor) && (callableDescriptor2 instanceof CallableMemberDescriptor)) {
                int iOrdinal = ((CallableMemberDescriptor) callableDescriptor).getKind().ordinal() - ((CallableMemberDescriptor) callableDescriptor2).getKind().ordinal();
                if (iOrdinal != 0) {
                    return iOrdinal;
                }
            }
        } else {
            if (!(declarationDescriptor instanceof ClassDescriptor) || !(declarationDescriptor2 instanceof ClassDescriptor)) {
                throw new AssertionError(String.format("Unsupported pair of descriptors:\n'%s' Class: %s\n%s' Class: %s", declarationDescriptor, declarationDescriptor.getClass(), declarationDescriptor2, declarationDescriptor2.getClass()));
            }
            ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
            ClassDescriptor classDescriptor2 = (ClassDescriptor) declarationDescriptor2;
            if (classDescriptor.getKind().ordinal() != classDescriptor2.getKind().ordinal()) {
                return classDescriptor.getKind().ordinal() - classDescriptor2.getKind().ordinal();
            }
            if (classDescriptor.i0() != classDescriptor2.i0()) {
                return classDescriptor.i0() ? 1 : -1;
            }
        }
        DescriptorRenderer descriptorRenderer5 = f51691f0;
        int iCompareTo5 = descriptorRenderer5.O(declarationDescriptor).compareTo(descriptorRenderer5.O(declarationDescriptor2));
        return iCompareTo5 != 0 ? iCompareTo5 : DescriptorUtils.g(declarationDescriptor).getName().compareTo(DescriptorUtils.g(declarationDescriptor2).getName());
    }
}
