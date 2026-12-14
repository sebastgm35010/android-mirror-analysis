package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public interface SignaturePropagator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SignaturePropagator f50300a = new a();

    public static class PropagatedSignature {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KotlinType f50301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final KotlinType f50302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f50303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f50304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f50305e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f50306f;

        public PropagatedSignature(KotlinType kotlinType, KotlinType kotlinType2, List list, List list2, List list3, boolean z6) {
            if (kotlinType == null) {
                a(0);
            }
            if (list == null) {
                a(1);
            }
            if (list2 == null) {
                a(2);
            }
            if (list3 == null) {
                a(3);
            }
            this.f50301a = kotlinType;
            this.f50302b = kotlinType2;
            this.f50303c = list;
            this.f50304d = list2;
            this.f50305e = list3;
            this.f50306f = z6;
        }

        private static /* synthetic */ void a(int i7) {
            String str = (i7 == 4 || i7 == 5 || i7 == 6 || i7 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i7 == 4 || i7 == 5 || i7 == 6 || i7 == 7) ? 2 : 3];
            switch (i7) {
                case 1:
                    objArr[0] = "valueParameters";
                    break;
                case 2:
                    objArr[0] = "typeParameters";
                    break;
                case 3:
                    objArr[0] = "signatureErrors";
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    break;
                default:
                    objArr[0] = "returnType";
                    break;
            }
            if (i7 == 4) {
                objArr[1] = "getReturnType";
            } else if (i7 == 5) {
                objArr[1] = "getValueParameters";
            } else if (i7 == 6) {
                objArr[1] = "getTypeParameters";
            } else if (i7 != 7) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            } else {
                objArr[1] = "getErrors";
            }
            if (i7 != 4 && i7 != 5 && i7 != 6 && i7 != 7) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i7 != 4 && i7 != 5 && i7 != 6 && i7 != 7) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public List b() {
            List list = this.f50305e;
            if (list == null) {
                a(7);
            }
            return list;
        }

        public KotlinType c() {
            return this.f50302b;
        }

        public KotlinType d() {
            KotlinType kotlinType = this.f50301a;
            if (kotlinType == null) {
                a(4);
            }
            return kotlinType;
        }

        public List e() {
            List list = this.f50304d;
            if (list == null) {
                a(6);
            }
            return list;
        }

        public List f() {
            List list = this.f50303c;
            if (list == null) {
                a(5);
            }
            return list;
        }

        public boolean g() {
            return this.f50306f;
        }
    }

    static class a implements SignaturePropagator {
        a() {
        }

        private static /* synthetic */ void c(int i7) {
            Object[] objArr = new Object[3];
            switch (i7) {
                case 1:
                    objArr[0] = "owner";
                    break;
                case 2:
                    objArr[0] = "returnType";
                    break;
                case 3:
                    objArr[0] = "valueParameters";
                    break;
                case 4:
                    objArr[0] = "typeParameters";
                    break;
                case 5:
                    objArr[0] = "descriptor";
                    break;
                case 6:
                    objArr[0] = "signatureErrors";
                    break;
                default:
                    objArr[0] = "method";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
            if (i7 == 5 || i7 == 6) {
                objArr[2] = "reportSignatureErrors";
            } else {
                objArr[2] = "resolvePropagatedSignature";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator
        public PropagatedSignature a(JavaMethod javaMethod, ClassDescriptor classDescriptor, KotlinType kotlinType, KotlinType kotlinType2, List list, List list2) {
            if (javaMethod == null) {
                c(0);
            }
            if (classDescriptor == null) {
                c(1);
            }
            if (kotlinType == null) {
                c(2);
            }
            if (list == null) {
                c(3);
            }
            if (list2 == null) {
                c(4);
            }
            return new PropagatedSignature(kotlinType, kotlinType2, list, list2, Collections.emptyList(), false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator
        public void b(CallableMemberDescriptor callableMemberDescriptor, List list) {
            if (callableMemberDescriptor == null) {
                c(5);
            }
            if (list == null) {
                c(6);
            }
            throw new UnsupportedOperationException("Should not be called");
        }
    }

    PropagatedSignature a(JavaMethod javaMethod, ClassDescriptor classDescriptor, KotlinType kotlinType, KotlinType kotlinType2, List list, List list2);

    void b(CallableMemberDescriptor callableMemberDescriptor, List list);
}
