package androidx.constraintlayout.core.parser;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes.dex */
public class CLArray extends CLContainer {
    public CLArray(char[] cArr) {
        super(cArr);
    }

    public static CLElement allocate(char[] cArr) {
        return new CLArray(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toFormattedJSON(int i7, int i8) {
        StringBuilder sb = new StringBuilder();
        String json = toJSON();
        if (i8 > 0 || json.length() + i7 >= CLElement.MAX_LINE) {
            sb.append("[\n");
            boolean z6 = true;
            for (CLElement cLElement : this.mElements) {
                if (z6) {
                    z6 = false;
                } else {
                    sb.append(",\n");
                }
                addIndent(sb, CLElement.BASE_INDENT + i7);
                sb.append(cLElement.toFormattedJSON(CLElement.BASE_INDENT + i7, i8 - 1));
            }
            sb.append("\n");
            addIndent(sb, i7);
            sb.append("]");
        } else {
            sb.append(json);
        }
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toJSON() {
        StringBuilder sb = new StringBuilder(getDebugName() + "[");
        boolean z6 = true;
        for (int i7 = 0; i7 < this.mElements.size(); i7++) {
            if (z6) {
                z6 = false;
            } else {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(this.mElements.get(i7).toJSON());
        }
        return ((Object) sb) + "]";
    }
}
