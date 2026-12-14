package kotlin.reflect.jvm.internal.impl.platform;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SimplePlatform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f51483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TargetPlatformVersion f51484b;

    public String a() {
        return b().getDescription();
    }

    public TargetPlatformVersion b() {
        return this.f51484b;
    }

    public String toString() {
        String strA = a();
        if (strA.length() <= 0) {
            return this.f51483a;
        }
        return this.f51483a + " (" + strA + ')';
    }
}
