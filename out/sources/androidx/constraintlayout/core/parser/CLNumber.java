package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLNumber extends CLElement {
    float value;

    public CLNumber(char[] cArr) {
        super(cArr);
        this.value = Float.NaN;
    }

    public static CLElement allocate(char[] cArr) {
        return new CLNumber(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public float getFloat() {
        if (Float.isNaN(this.value)) {
            this.value = Float.parseFloat(content());
        }
        return this.value;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public int getInt() {
        if (Float.isNaN(this.value)) {
            this.value = Integer.parseInt(content());
        }
        return (int) this.value;
    }

    public boolean isInt() {
        float f7 = getFloat();
        return ((float) ((int) f7)) == f7;
    }

    public void putValue(float f7) {
        this.value = f7;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toFormattedJSON(int i7, int i8) {
        StringBuilder sb = new StringBuilder();
        addIndent(sb, i7);
        float f7 = getFloat();
        int i9 = (int) f7;
        if (i9 == f7) {
            sb.append(i9);
        } else {
            sb.append(f7);
        }
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toJSON() {
        float f7 = getFloat();
        int i7 = (int) f7;
        if (i7 == f7) {
            return "" + i7;
        }
        return "" + f7;
    }

    public CLNumber(float f7) {
        super(null);
        this.value = f7;
    }
}
