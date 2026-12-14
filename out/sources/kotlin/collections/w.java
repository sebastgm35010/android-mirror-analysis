package kotlin.collections;

import java.util.Collections;
import java.util.Set;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class w {
    public static Set a(Set builder) {
        Intrinsics.j(builder, "builder");
        return ((SetBuilder) builder).n();
    }

    public static Set b() {
        return new SetBuilder();
    }

    public static Set c(int i7) {
        return new SetBuilder(i7);
    }

    public static Set d(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        Intrinsics.i(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
