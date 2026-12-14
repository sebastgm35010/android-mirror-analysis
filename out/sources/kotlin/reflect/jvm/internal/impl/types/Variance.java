package kotlin.reflect.jvm.internal.impl.types;

import com.mapbox.api.geocoding.v6.models.V6Worldview;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public enum Variance {
    INVARIANT("", true, true, 0),
    IN_VARIANCE(V6Worldview.INDIA, true, false, -1),
    OUT_VARIANCE("out", false, true, 1);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());
    private final boolean allowsInPosition;
    private final boolean allowsOutPosition;

    @NotNull
    private final String label;
    private final int superpositionFactor;

    Variance(String str, boolean z6, boolean z7, int i7) {
        this.label = str;
        this.allowsInPosition = z6;
        this.allowsOutPosition = z7;
        this.superpositionFactor = i7;
    }

    public final boolean g() {
        return this.allowsOutPosition;
    }

    public final String k() {
        return this.label;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.label;
    }
}
