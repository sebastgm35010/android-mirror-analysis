package javax.jmdns.impl.constants;

import com.mapbox.api.geocoding.v6.models.V6Worldview;
import i6.a;
import i6.b;

/* JADX INFO: loaded from: classes7.dex */
public enum DNSRecordClass {
    CLASS_UNKNOWN("?", 0),
    CLASS_IN(V6Worldview.INDIA, 1),
    CLASS_CS("cs", 2),
    CLASS_CH("ch", 3),
    CLASS_HS("hs", 4),
    CLASS_NONE("none", 254),
    CLASS_ANY("any", 255);

    public static final int CLASS_MASK = 32767;
    public static final int CLASS_UNIQUE = 32768;
    public static final boolean NOT_UNIQUE = false;
    public static final boolean UNIQUE = true;
    private static a logger = b.i(DNSRecordClass.class);
    private final String _externalName;
    private final int _index;

    DNSRecordClass(String str, int i7) {
        this._externalName = str;
        this._index = i7;
    }

    public static DNSRecordClass classForIndex(int i7) {
        int i8 = i7 & CLASS_MASK;
        for (DNSRecordClass dNSRecordClass : values()) {
            if (dNSRecordClass._index == i8) {
                return dNSRecordClass;
            }
        }
        logger.j("Could not find record class for index: {}", Integer.valueOf(i7));
        return CLASS_UNKNOWN;
    }

    public static DNSRecordClass classForName(String str) {
        if (str != null) {
            String lowerCase = str.toLowerCase();
            for (DNSRecordClass dNSRecordClass : values()) {
                if (dNSRecordClass._externalName.equals(lowerCase)) {
                    return dNSRecordClass;
                }
            }
        }
        logger.j("Could not find record class for name: {}", str);
        return CLASS_UNKNOWN;
    }

    public String externalName() {
        return this._externalName;
    }

    public int indexValue() {
        return this._index;
    }

    public boolean isUnique(int i7) {
        return (this == CLASS_UNKNOWN || (i7 & 32768) == 0) ? false : true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return name() + " index " + indexValue();
    }
}
