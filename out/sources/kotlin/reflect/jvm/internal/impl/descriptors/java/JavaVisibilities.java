package kotlin.reflect.jvm.internal.impl.descriptors.java;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaVisibilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JavaVisibilities f50047a = new JavaVisibilities();

    public static final class PackageVisibility extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final PackageVisibility f50048c = new PackageVisibility();

        private PackageVisibility() {
            super(WiseOpenHianalyticsData.UNION_PACKAGE, false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public Integer a(Visibility visibility) {
            Intrinsics.j(visibility, "visibility");
            if (this == visibility) {
                return 0;
            }
            return Visibilities.f49770a.b(visibility) ? 1 : -1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public String b() {
            return "public/*package*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public Visibility d() {
            return Visibilities.Protected.f49779c;
        }
    }

    public static final class ProtectedAndPackage extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ProtectedAndPackage f50049c = new ProtectedAndPackage();

        private ProtectedAndPackage() {
            super("protected_and_package", true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public Integer a(Visibility visibility) {
            Intrinsics.j(visibility, "visibility");
            if (Intrinsics.e(this, visibility)) {
                return 0;
            }
            if (visibility == Visibilities.Internal.f49774c) {
                return null;
            }
            return Integer.valueOf(Visibilities.f49770a.b(visibility) ? 1 : -1);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public String b() {
            return "protected/*protected and package*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public Visibility d() {
            return Visibilities.Protected.f49779c;
        }
    }

    public static final class ProtectedStaticVisibility extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ProtectedStaticVisibility f50050c = new ProtectedStaticVisibility();

        private ProtectedStaticVisibility() {
            super("protected_static", true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public String b() {
            return "protected/*protected static*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public Visibility d() {
            return Visibilities.Protected.f49779c;
        }
    }

    private JavaVisibilities() {
    }
}
