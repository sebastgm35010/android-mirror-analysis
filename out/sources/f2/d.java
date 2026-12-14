package f2;

/* JADX INFO: loaded from: classes7.dex */
public enum d {
    ONLINE(0, "生产环境"),
    PRE_ONLINE(1, "预发布环境"),
    SANDBOX(2, "沙盒环境");

    private final String description;
    private final int value;

    d(int i7, String str) {
        this.value = i7;
        this.description = str;
    }

    public static d a(int i7) {
        d dVar = PRE_ONLINE;
        if (dVar.value == i7) {
            return dVar;
        }
        d dVar2 = SANDBOX;
        return dVar2.value == i7 ? dVar2 : ONLINE;
    }

    public String f() {
        return this.description;
    }

    public int g() {
        return this.value;
    }
}
