package v1;

/* JADX INFO: loaded from: classes7.dex */
public enum c {
    BAR((byte) 0, "Bar"),
    PSI((byte) 1, "Psi"),
    KPA((byte) 2, "Kpa");

    public String text;
    public byte value;

    c(byte b7, String str) {
        this.value = b7;
        this.text = str;
    }
}
