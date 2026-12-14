package javax.jmdns.impl;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.jmdns.impl.constants.DNSConstants;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class DNSOutgoing extends DNSMessage {
    private static final int HEADER_SIZE = 12;
    public static boolean USE_DOMAIN_NAME_COMPRESSION = true;
    private final MessageOutputStream _additionalsAnswersBytes;
    private final MessageOutputStream _answersBytes;
    private final MessageOutputStream _authoritativeAnswersBytes;
    private InetSocketAddress _destination;
    private int _maxUDPPayload;
    Map<String, Integer> _names;
    private final MessageOutputStream _questionsBytes;

    public static class MessageOutputStream extends ByteArrayOutputStream {
        private final int _offset;
        private final DNSOutgoing _out;

        MessageOutputStream(int i7, DNSOutgoing dNSOutgoing) {
            this(i7, dNSOutgoing, 0);
        }

        private static int indexOfSeparator(String str) {
            int i7 = 0;
            while (true) {
                int iIndexOf = str.indexOf(46, i7);
                if (iIndexOf < 0) {
                    return -1;
                }
                if (iIndexOf == 0 || str.charAt(iIndexOf - 1) != '\\') {
                    return iIndexOf;
                }
                i7 = iIndexOf + 1;
            }
        }

        void writeByte(int i7) {
            write(i7 & 255);
        }

        void writeBytes(String str, int i7, int i8) {
            for (int i9 = 0; i9 < i8; i9++) {
                writeByte(str.charAt(i7 + i9));
            }
        }

        void writeInt(int i7) {
            writeShort(i7 >> 16);
            writeShort(i7);
        }

        void writeName(String str) {
            writeName(str, true);
        }

        void writeQuestion(DNSQuestion dNSQuestion) {
            writeName(dNSQuestion.getName());
            writeShort(dNSQuestion.getRecordType().indexValue());
            writeShort(dNSQuestion.getRecordClass().indexValue());
        }

        void writeRecord(DNSRecord dNSRecord, long j7) throws IOException {
            writeName(dNSRecord.getName());
            writeShort(dNSRecord.getRecordType().indexValue());
            writeShort(dNSRecord.getRecordClass().indexValue() | ((dNSRecord.isUnique() && this._out.isMulticast()) ? 32768 : 0));
            writeInt(j7 == 0 ? dNSRecord.getTTL() : dNSRecord.getRemainingTTL(j7));
            MessageOutputStream messageOutputStream = new MessageOutputStream(512, this._out, this._offset + size() + 2);
            dNSRecord.write(messageOutputStream);
            byte[] byteArray = messageOutputStream.toByteArray();
            writeShort(byteArray.length);
            write(byteArray, 0, byteArray.length);
        }

        void writeShort(int i7) {
            writeByte(i7 >> 8);
            writeByte(i7);
        }

        void writeUTF(String str, int i7, int i8) {
            int i9 = 0;
            for (int i10 = 0; i10 < i8; i10++) {
                char cCharAt = str.charAt(i7 + i10);
                i9 = (cCharAt < 1 || cCharAt > 127) ? cCharAt > 2047 ? i9 + 3 : i9 + 2 : i9 + 1;
            }
            writeByte(i9);
            for (int i11 = 0; i11 < i8; i11++) {
                char cCharAt2 = str.charAt(i7 + i11);
                if (cCharAt2 >= 1 && cCharAt2 <= 127) {
                    writeByte(cCharAt2);
                } else if (cCharAt2 > 2047) {
                    writeByte(((cCharAt2 >> '\f') & 15) | 224);
                    writeByte(((cCharAt2 >> 6) & 63) | 128);
                    writeByte((cCharAt2 & '?') | 128);
                } else {
                    writeByte(((cCharAt2 >> 6) & 31) | PsExtractor.AUDIO_STREAM);
                    writeByte((cCharAt2 & '?') | 128);
                }
            }
        }

        MessageOutputStream(int i7, DNSOutgoing dNSOutgoing, int i8) {
            super(i7);
            this._out = dNSOutgoing;
            this._offset = i8;
        }

        @Override // java.io.ByteArrayOutputStream
        public void writeBytes(byte[] bArr) {
            if (bArr != null) {
                writeBytes(bArr, 0, bArr.length);
            }
        }

        void writeName(String str, boolean z6) {
            while (true) {
                int iIndexOfSeparator = indexOfSeparator(str);
                if (iIndexOfSeparator < 0) {
                    iIndexOfSeparator = str.length();
                }
                if (iIndexOfSeparator <= 0) {
                    writeByte(0);
                    return;
                }
                String strReplace = str.substring(0, iIndexOfSeparator).replace("\\.", FileUtils.FILE_EXTENSION_SEPARATOR);
                if (z6 && DNSOutgoing.USE_DOMAIN_NAME_COMPRESSION) {
                    Integer num = this._out._names.get(str);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        writeByte((iIntValue >> 8) | PsExtractor.AUDIO_STREAM);
                        writeByte(iIntValue & 255);
                        return;
                    }
                    this._out._names.put(str, Integer.valueOf(size() + this._offset));
                    writeUTF(strReplace, 0, strReplace.length());
                } else {
                    writeUTF(strReplace, 0, strReplace.length());
                }
                str = str.substring(iIndexOfSeparator);
                if (str.startsWith(FileUtils.FILE_EXTENSION_SEPARATOR)) {
                    str = str.substring(1);
                }
            }
        }

        void writeBytes(byte[] bArr, int i7, int i8) {
            for (int i9 = 0; i9 < i8; i9++) {
                writeByte(bArr[i7 + i9]);
            }
        }
    }

    public DNSOutgoing(int i7) {
        this(i7, true, DNSConstants.MAX_MSG_TYPICAL);
    }

    public void addAdditionalAnswer(DNSIncoming dNSIncoming, DNSRecord dNSRecord) throws IOException {
        MessageOutputStream messageOutputStream = new MessageOutputStream(512, this);
        messageOutputStream.writeRecord(dNSRecord, 0L);
        byte[] byteArray = messageOutputStream.toByteArray();
        messageOutputStream.close();
        if (byteArray.length >= availableSpace()) {
            throw new IOException("message full");
        }
        this._additionals.add(dNSRecord);
        this._additionalsAnswersBytes.write(byteArray, 0, byteArray.length);
    }

    public void addAnswer(DNSIncoming dNSIncoming, DNSRecord dNSRecord) throws IOException {
        if (dNSIncoming == null || !dNSRecord.suppressedBy(dNSIncoming)) {
            addAnswer(dNSRecord, 0L);
        }
    }

    public void addAuthorativeAnswer(DNSRecord dNSRecord) throws IOException {
        MessageOutputStream messageOutputStream = new MessageOutputStream(512, this);
        messageOutputStream.writeRecord(dNSRecord, 0L);
        byte[] byteArray = messageOutputStream.toByteArray();
        messageOutputStream.close();
        if (byteArray.length >= availableSpace()) {
            throw new IOException("message full");
        }
        this._authoritativeAnswers.add(dNSRecord);
        this._authoritativeAnswersBytes.write(byteArray, 0, byteArray.length);
    }

    public void addQuestion(DNSQuestion dNSQuestion) throws IOException {
        MessageOutputStream messageOutputStream = new MessageOutputStream(512, this);
        messageOutputStream.writeQuestion(dNSQuestion);
        byte[] byteArray = messageOutputStream.toByteArray();
        messageOutputStream.close();
        if (byteArray.length >= availableSpace()) {
            throw new IOException("message full");
        }
        this._questions.add(dNSQuestion);
        this._questionsBytes.write(byteArray, 0, byteArray.length);
    }

    public int availableSpace() {
        return ((((this._maxUDPPayload - 12) - this._questionsBytes.size()) - this._answersBytes.size()) - this._authoritativeAnswersBytes.size()) - this._additionalsAnswersBytes.size();
    }

    public byte[] data() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this._names.clear();
        MessageOutputStream messageOutputStream = new MessageOutputStream(this._maxUDPPayload, this);
        messageOutputStream.writeShort(this._multicast ? 0 : getId());
        messageOutputStream.writeShort(getFlags());
        messageOutputStream.writeShort(getNumberOfQuestions());
        messageOutputStream.writeShort(getNumberOfAnswers());
        messageOutputStream.writeShort(getNumberOfAuthorities());
        messageOutputStream.writeShort(getNumberOfAdditionals());
        Iterator<DNSQuestion> it = this._questions.iterator();
        while (it.hasNext()) {
            messageOutputStream.writeQuestion(it.next());
        }
        Iterator<DNSRecord> it2 = this._answers.iterator();
        while (it2.hasNext()) {
            messageOutputStream.writeRecord(it2.next(), jCurrentTimeMillis);
        }
        Iterator<DNSRecord> it3 = this._authoritativeAnswers.iterator();
        while (it3.hasNext()) {
            messageOutputStream.writeRecord(it3.next(), jCurrentTimeMillis);
        }
        Iterator<DNSRecord> it4 = this._additionals.iterator();
        while (it4.hasNext()) {
            messageOutputStream.writeRecord(it4.next(), jCurrentTimeMillis);
        }
        byte[] byteArray = messageOutputStream.toByteArray();
        try {
            messageOutputStream.close();
        } catch (IOException unused) {
        }
        return byteArray;
    }

    public InetSocketAddress getDestination() {
        return this._destination;
    }

    public int getMaxUDPPayload() {
        return this._maxUDPPayload;
    }

    String print(boolean z6) {
        StringBuilder sb = new StringBuilder();
        sb.append(print());
        if (z6) {
            sb.append(print(data()));
        }
        return sb.toString();
    }

    public void setDestination(InetSocketAddress inetSocketAddress) {
        this._destination = inetSocketAddress;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(isQuery() ? "dns[query:" : "dns[response:");
        sb.append(" id=0x");
        sb.append(Integer.toHexString(getId()));
        if (getFlags() != 0) {
            sb.append(", flags=0x");
            sb.append(Integer.toHexString(getFlags()));
            if (isResponse()) {
                sb.append(":r");
            }
            if (isAuthoritativeAnswer()) {
                sb.append(":aa");
            }
            if (isTruncated()) {
                sb.append(":tc");
            }
        }
        if (getNumberOfQuestions() > 0) {
            sb.append(", questions=");
            sb.append(getNumberOfQuestions());
        }
        if (getNumberOfAnswers() > 0) {
            sb.append(", answers=");
            sb.append(getNumberOfAnswers());
        }
        if (getNumberOfAuthorities() > 0) {
            sb.append(", authorities=");
            sb.append(getNumberOfAuthorities());
        }
        if (getNumberOfAdditionals() > 0) {
            sb.append(", additionals=");
            sb.append(getNumberOfAdditionals());
        }
        if (getNumberOfQuestions() > 0) {
            sb.append("\nquestions:");
            for (DNSQuestion dNSQuestion : this._questions) {
                sb.append("\n\t");
                sb.append(dNSQuestion);
            }
        }
        if (getNumberOfAnswers() > 0) {
            sb.append("\nanswers:");
            for (DNSRecord dNSRecord : this._answers) {
                sb.append("\n\t");
                sb.append(dNSRecord);
            }
        }
        if (getNumberOfAuthorities() > 0) {
            sb.append("\nauthorities:");
            for (DNSRecord dNSRecord2 : this._authoritativeAnswers) {
                sb.append("\n\t");
                sb.append(dNSRecord2);
            }
        }
        if (getNumberOfAdditionals() > 0) {
            sb.append("\nadditionals:");
            for (DNSRecord dNSRecord3 : this._additionals) {
                sb.append("\n\t");
                sb.append(dNSRecord3);
            }
        }
        sb.append("\nnames=");
        sb.append(this._names);
        sb.append("]");
        return sb.toString();
    }

    public DNSOutgoing(int i7, boolean z6) {
        this(i7, z6, DNSConstants.MAX_MSG_TYPICAL);
    }

    public DNSOutgoing(int i7, boolean z6, int i8) {
        super(i7, 0, z6);
        this._names = new HashMap();
        this._maxUDPPayload = i8 > 0 ? i8 : DNSConstants.MAX_MSG_TYPICAL;
        this._questionsBytes = new MessageOutputStream(i8, this);
        this._answersBytes = new MessageOutputStream(i8, this);
        this._authoritativeAnswersBytes = new MessageOutputStream(i8, this);
        this._additionalsAnswersBytes = new MessageOutputStream(i8, this);
    }

    public void addAnswer(DNSRecord dNSRecord, long j7) throws IOException {
        if (dNSRecord != null) {
            if (j7 == 0 || !dNSRecord.isExpired(j7)) {
                MessageOutputStream messageOutputStream = new MessageOutputStream(512, this);
                messageOutputStream.writeRecord(dNSRecord, j7);
                byte[] byteArray = messageOutputStream.toByteArray();
                messageOutputStream.close();
                if (byteArray.length < availableSpace()) {
                    this._answers.add(dNSRecord);
                    this._answersBytes.write(byteArray, 0, byteArray.length);
                    return;
                }
                throw new IOException("message full");
            }
        }
    }
}
