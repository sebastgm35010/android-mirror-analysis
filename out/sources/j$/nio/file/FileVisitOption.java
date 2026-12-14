package j$.nio.file;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class FileVisitOption {
    public static final FileVisitOption FOLLOW_LINKS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ FileVisitOption[] f48054a;

    static {
        FileVisitOption fileVisitOption = new FileVisitOption("FOLLOW_LINKS", 0);
        FOLLOW_LINKS = fileVisitOption;
        f48054a = new FileVisitOption[]{fileVisitOption};
    }

    public static FileVisitOption valueOf(String str) {
        return (FileVisitOption) Enum.valueOf(FileVisitOption.class, str);
    }

    public static FileVisitOption[] values() {
        return (FileVisitOption[]) f48054a.clone();
    }
}
