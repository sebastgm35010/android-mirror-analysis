package n2;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("key")
    @NotNull
    private final String f53576a;

    public c(String key) {
        Intrinsics.j(key, "key");
        this.f53576a = key;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f53576a, ((c) obj).f53576a);
    }

    public int hashCode() {
        return this.f53576a.hashCode();
    }

    public String toString() {
        return "SdkDispatcherRequest(key=" + this.f53576a + ')';
    }
}
