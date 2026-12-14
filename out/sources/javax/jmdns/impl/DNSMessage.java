package javax.jmdns.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DNSMessage {
    public static final boolean MULTICAST = true;
    public static final boolean UNICAST = false;
    private int _flags;
    private int _id;
    boolean _multicast;
    protected final List<DNSQuestion> _questions = Collections.synchronizedList(new LinkedList());
    protected final List<DNSRecord> _answers = Collections.synchronizedList(new LinkedList());
    protected final List<DNSRecord> _authoritativeAnswers = Collections.synchronizedList(new LinkedList());
    protected final List<DNSRecord> _additionals = Collections.synchronizedList(new LinkedList());

    protected DNSMessage(int i7, int i8, boolean z6) {
        this._flags = i7;
        this._id = i8;
        this._multicast = z6;
    }

    public Collection<? extends DNSRecord> getAdditionals() {
        return this._additionals;
    }

    public List<DNSRecord> getAllAnswers() {
        ArrayList arrayList = new ArrayList(this._answers.size() + this._authoritativeAnswers.size() + this._additionals.size());
        arrayList.addAll(this._answers);
        arrayList.addAll(this._authoritativeAnswers);
        arrayList.addAll(this._additionals);
        return arrayList;
    }

    public Collection<? extends DNSRecord> getAnswers() {
        return this._answers;
    }

    public Collection<? extends DNSRecord> getAuthorities() {
        return this._authoritativeAnswers;
    }

    public int getFlags() {
        return this._flags;
    }

    public int getId() {
        if (this._multicast) {
            return 0;
        }
        return this._id;
    }

    public int getNumberOfAdditionals() {
        return getAdditionals().size();
    }

    public int getNumberOfAnswers() {
        return getAnswers().size();
    }

    public int getNumberOfAuthorities() {
        return getAuthorities().size();
    }

    public int getNumberOfQuestions() {
        return getQuestions().size();
    }

    public int getOperationCode() {
        return (this._flags & 30720) >> 11;
    }

    public Collection<? extends DNSQuestion> getQuestions() {
        return this._questions;
    }

    public boolean isAuthoritativeAnswer() {
        return (this._flags & 1024) != 0;
    }

    public boolean isEmpty() {
        return ((getNumberOfQuestions() + getNumberOfAnswers()) + getNumberOfAuthorities()) + getNumberOfAdditionals() == 0;
    }

    public boolean isMulticast() {
        return this._multicast;
    }

    public boolean isQuery() {
        return (this._flags & 32768) == 0;
    }

    public boolean isResponse() {
        return (this._flags & 32768) == 32768;
    }

    public boolean isTruncated() {
        return (this._flags & 512) != 0;
    }

    public boolean isValidResponseCode() {
        return (this._flags & 15) == 0;
    }

    String print() {
        StringBuilder sb = new StringBuilder(200);
        sb.append(toString());
        sb.append("\n");
        for (DNSQuestion dNSQuestion : this._questions) {
            sb.append("\tquestion:      ");
            sb.append(dNSQuestion);
            sb.append("\n");
        }
        for (DNSRecord dNSRecord : this._answers) {
            sb.append("\tanswer:        ");
            sb.append(dNSRecord);
            sb.append("\n");
        }
        for (DNSRecord dNSRecord2 : this._authoritativeAnswers) {
            sb.append("\tauthoritative: ");
            sb.append(dNSRecord2);
            sb.append("\n");
        }
        for (DNSRecord dNSRecord3 : this._additionals) {
            sb.append("\tadditional:    ");
            sb.append(dNSRecord3);
            sb.append("\n");
        }
        return sb.toString();
    }

    public void setFlags(int i7) {
        this._flags = i7;
    }

    public void setId(int i7) {
        this._id = i7;
    }

    protected String print(byte[] bArr) {
        StringBuilder sb = new StringBuilder(4000);
        int length = bArr.length;
        int i7 = 0;
        while (i7 < length) {
            int iMin = Math.min(32, length - i7);
            if (i7 < 16) {
                sb.append(' ');
            }
            if (i7 < 256) {
                sb.append(' ');
            }
            if (i7 < 4096) {
                sb.append(' ');
            }
            sb.append(Integer.toHexString(i7));
            sb.append(':');
            int i8 = 0;
            while (i8 < iMin) {
                if (i8 % 8 == 0) {
                    sb.append(' ');
                }
                int i9 = i7 + i8;
                sb.append(Integer.toHexString((bArr[i9] & 240) >> 4));
                sb.append(Integer.toHexString(bArr[i9] & 15));
                i8++;
            }
            if (i8 < 32) {
                while (i8 < 32) {
                    if (i8 % 8 == 0) {
                        sb.append(' ');
                    }
                    sb.append("  ");
                    i8++;
                }
            }
            sb.append("    ");
            for (int i10 = 0; i10 < iMin; i10++) {
                if (i10 % 8 == 0) {
                    sb.append(' ');
                }
                int i11 = bArr[i7 + i10] & 255;
                sb.append((i11 <= 32 || i11 >= 127) ? '.' : (char) i11);
            }
            sb.append("\n");
            i7 += 32;
            if (i7 >= 2048) {
                sb.append("....\n");
                break;
            }
        }
        return sb.toString();
    }
}
