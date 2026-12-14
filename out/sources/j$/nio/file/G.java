package j$.nio.file;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class G implements InterfaceC0870d {
    public static final G ATOMIC_MOVE;
    public static final G COPY_ATTRIBUTES;
    public static final G REPLACE_EXISTING;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ G[] f48056a;

    static {
        G g7 = new G("REPLACE_EXISTING", 0);
        REPLACE_EXISTING = g7;
        G g8 = new G("COPY_ATTRIBUTES", 1);
        COPY_ATTRIBUTES = g8;
        G g9 = new G("ATOMIC_MOVE", 2);
        ATOMIC_MOVE = g9;
        f48056a = new G[]{g7, g8, g9};
    }

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) f48056a.clone();
    }
}
