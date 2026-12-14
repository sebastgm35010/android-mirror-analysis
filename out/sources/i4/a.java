package i4;

/* JADX INFO: loaded from: classes8.dex */
public enum a {
    UNKNOWN(-1),
    MI_PROJECT_TYPE_MOTOR(0),
    MI_PROJECT_TYPE_MOTOR_ELEC(1),
    MI_PROJECT_TYPE_AUTO(2),
    MI_PROJECT_TYPE_AUTO_ELEC(3);

    private final int type;

    a(int i7) {
        this.type = i7;
    }

    public static a a(int i7) {
        a aVar = MI_PROJECT_TYPE_MOTOR;
        if (i7 == aVar.type) {
            return aVar;
        }
        a aVar2 = MI_PROJECT_TYPE_MOTOR_ELEC;
        if (i7 == aVar2.type) {
            return aVar2;
        }
        a aVar3 = MI_PROJECT_TYPE_AUTO;
        if (i7 == aVar3.type) {
            return aVar3;
        }
        a aVar4 = MI_PROJECT_TYPE_AUTO_ELEC;
        if (i7 == aVar4.type) {
            return aVar4;
        }
        throw new IllegalArgumentException(" not valid project_type:" + i7);
    }
}
