package j$.nio.file.attribute;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class z {
    public static final z GROUP_EXECUTE;
    public static final z GROUP_READ;
    public static final z GROUP_WRITE;
    public static final z OTHERS_EXECUTE;
    public static final z OTHERS_READ;
    public static final z OTHERS_WRITE;
    public static final z OWNER_EXECUTE;
    public static final z OWNER_READ;
    public static final z OWNER_WRITE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ z[] f48096a;

    static {
        z zVar = new z("OWNER_READ", 0);
        OWNER_READ = zVar;
        z zVar2 = new z("OWNER_WRITE", 1);
        OWNER_WRITE = zVar2;
        z zVar3 = new z("OWNER_EXECUTE", 2);
        OWNER_EXECUTE = zVar3;
        z zVar4 = new z("GROUP_READ", 3);
        GROUP_READ = zVar4;
        z zVar5 = new z("GROUP_WRITE", 4);
        GROUP_WRITE = zVar5;
        z zVar6 = new z("GROUP_EXECUTE", 5);
        GROUP_EXECUTE = zVar6;
        z zVar7 = new z("OTHERS_READ", 6);
        OTHERS_READ = zVar7;
        z zVar8 = new z("OTHERS_WRITE", 7);
        OTHERS_WRITE = zVar8;
        z zVar9 = new z("OTHERS_EXECUTE", 8);
        OTHERS_EXECUTE = zVar9;
        f48096a = new z[]{zVar, zVar2, zVar3, zVar4, zVar5, zVar6, zVar7, zVar8, zVar9};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f48096a.clone();
    }
}
