package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0602kc extends C0562ac {
    C0602kc() {
    }

    @Override // com.huawei.hms.scankit.p.C0562ac
    public int a() {
        return 2;
    }

    @Override // com.huawei.hms.scankit.p.C0562ac
    int a(char c7, StringBuilder sb) {
        if (c7 == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c7 >= '0' && c7 <= '9') {
            sb.append((char) (c7 - ','));
            return 1;
        }
        if (c7 >= 'a' && c7 <= 'z') {
            sb.append((char) (c7 - 'S'));
            return 1;
        }
        if (c7 < ' ') {
            sb.append((char) 0);
            sb.append(c7);
            return 2;
        }
        if (c7 >= '!' && c7 <= '/') {
            sb.append((char) 1);
            sb.append((char) (c7 - '!'));
            return 2;
        }
        if (c7 >= ':' && c7 <= '@') {
            sb.append((char) 1);
            sb.append((char) (c7 - '+'));
            return 2;
        }
        if (c7 >= '[' && c7 <= '_') {
            sb.append((char) 1);
            sb.append((char) (c7 - 'E'));
            return 2;
        }
        if (c7 == '`') {
            sb.append((char) 2);
            sb.append((char) (c7 - '`'));
            return 2;
        }
        if (c7 >= 'A' && c7 <= 'Z') {
            sb.append((char) 2);
            sb.append((char) (c7 - '@'));
            return 2;
        }
        if (c7 < '{' || c7 > 127) {
            sb.append("\u0001\u001e");
            return a((char) (c7 - 128), sb) + 2;
        }
        sb.append((char) 2);
        sb.append((char) (c7 - '`'));
        return 2;
    }
}
