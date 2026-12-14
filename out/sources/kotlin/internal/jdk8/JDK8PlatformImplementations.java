package kotlin.internal.jdk8;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.internal.jdk7.JDK7PlatformImplementations;
import kotlin.random.Random;
import kotlin.random.jdk8.PlatformThreadLocalRandom;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lkotlin/internal/jdk8/JDK8PlatformImplementations;", "Lkotlin/internal/jdk7/JDK7PlatformImplementations;", "", WiseOpenHianalyticsData.UNION_VERSION, "", bc.aL, "(I)Z", "Lkotlin/random/Random;", "b", "()Lkotlin/random/Random;", "<init>", "()V", bc.aB, "kotlin-stdlib-jdk8"}, k = 1, mv = {1, 9, 0})
public class JDK8PlatformImplementations extends JDK7PlatformImplementations {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48998a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f48999b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f48999b = num2;
        }

        private a() {
        }
    }

    private final boolean c(int version) {
        Integer num = a.f48999b;
        return num == null || num.intValue() >= version;
    }

    @Override // kotlin.internal.PlatformImplementations
    public Random b() {
        return c(34) ? new PlatformThreadLocalRandom() : super.b();
    }
}
