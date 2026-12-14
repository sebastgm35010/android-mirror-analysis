package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ExtensionRegistryLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExtensionRegistryLite f51514b = new ExtensionRegistryLite(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f51515a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f51516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f51517b;

        a(Object obj, int i7) {
            this.f51516a = obj;
            this.f51517b = i7;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f51516a == aVar.f51516a && this.f51517b == aVar.f51517b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f51516a) * 65535) + this.f51517b;
        }
    }

    ExtensionRegistryLite() {
        this.f51515a = new HashMap();
    }

    public static ExtensionRegistryLite c() {
        return f51514b;
    }

    public static ExtensionRegistryLite d() {
        return new ExtensionRegistryLite();
    }

    public final void a(GeneratedMessageLite.GeneratedExtension generatedExtension) {
        this.f51515a.put(new a(generatedExtension.b(), generatedExtension.d()), generatedExtension);
    }

    public GeneratedMessageLite.GeneratedExtension b(MessageLite messageLite, int i7) {
        return (GeneratedMessageLite.GeneratedExtension) this.f51515a.get(new a(messageLite, i7));
    }

    private ExtensionRegistryLite(boolean z6) {
        this.f51515a = Collections.emptyMap();
    }
}
