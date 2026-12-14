package kotlin.reflect.jvm.internal.impl.descriptors;

import com.google.android.gms.common.internal.ImagesContract;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.Map;
import kotlin.collections.s;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class Visibilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Visibilities f49770a = new Visibilities();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f49771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Public f49772c;

    public static final class Inherited extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Inherited f49773c = new Inherited();

        private Inherited() {
            super("inherited", false);
        }
    }

    public static final class Internal extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Internal f49774c = new Internal();

        private Internal() {
            super(UMModuleRegister.INNER, false);
        }
    }

    public static final class InvisibleFake extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final InvisibleFake f49775c = new InvisibleFake();

        private InvisibleFake() {
            super("invisible_fake", false);
        }
    }

    public static final class Local extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Local f49776c = new Local();

        private Local() {
            super(ImagesContract.LOCAL, false);
        }
    }

    public static final class Private extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Private f49777c = new Private();

        private Private() {
            super("private", false);
        }
    }

    public static final class PrivateToThis extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final PrivateToThis f49778c = new PrivateToThis();

        private PrivateToThis() {
            super("private_to_this", false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public String b() {
            return "private/*private to this*/";
        }
    }

    public static final class Protected extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Protected f49779c = new Protected();

        private Protected() {
            super("protected", true);
        }
    }

    public static final class Public extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Public f49780c = new Public();

        private Public() {
            super("public", true);
        }
    }

    public static final class Unknown extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Unknown f49781c = new Unknown();

        private Unknown() {
            super("unknown", false);
        }
    }

    static {
        Map mapC = s.c();
        mapC.put(PrivateToThis.f49778c, 0);
        mapC.put(Private.f49777c, 0);
        mapC.put(Internal.f49774c, 1);
        mapC.put(Protected.f49779c, 1);
        Public r6 = Public.f49780c;
        mapC.put(r6, 2);
        f49771b = s.b(mapC);
        f49772c = r6;
    }

    private Visibilities() {
    }

    public final Integer a(Visibility first, Visibility second) {
        Intrinsics.j(first, "first");
        Intrinsics.j(second, "second");
        if (first == second) {
            return 0;
        }
        Map map = f49771b;
        Integer num = (Integer) map.get(first);
        Integer num2 = (Integer) map.get(second);
        if (num == null || num2 == null || Intrinsics.e(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public final boolean b(Visibility visibility) {
        Intrinsics.j(visibility, "visibility");
        return visibility == Private.f49777c || visibility == PrivateToThis.f49778c;
    }
}
