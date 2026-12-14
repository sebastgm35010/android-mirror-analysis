package f6;

import net.easyconn.carman.utils.FileUtils;
import org.joda.time.format.i;
import org.joda.time.o;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b implements o {
    protected b() {
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(o oVar) {
        long jG = G();
        long jG2 = oVar.G();
        if (jG < jG2) {
            return -1;
        }
        return jG > jG2 ? 1 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && G() == ((o) obj).G();
    }

    public int hashCode() {
        long jG = G();
        return (int) (jG ^ (jG >>> 32));
    }

    public String toString() {
        long jG = G();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("PT");
        boolean z6 = jG < 0;
        i.e(stringBuffer, jG);
        while (true) {
            int i7 = 3;
            if (stringBuffer.length() >= (z6 ? 7 : 6)) {
                break;
            }
            if (!z6) {
                i7 = 2;
            }
            stringBuffer.insert(i7, "0");
        }
        if ((jG / 1000) * 1000 == jG) {
            stringBuffer.setLength(stringBuffer.length() - 3);
        } else {
            stringBuffer.insert(stringBuffer.length() - 3, FileUtils.FILE_EXTENSION_SEPARATOR);
        }
        stringBuffer.append('S');
        return stringBuffer.toString();
    }
}
