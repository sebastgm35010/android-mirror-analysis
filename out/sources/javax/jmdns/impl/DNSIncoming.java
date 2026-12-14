package javax.jmdns.impl;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import i6.a;
import i6.b;
import j$.io.ByteArrayInputStreamRetargetInterface;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.impl.constants.DNSLabel;
import javax.jmdns.impl.constants.DNSOptionCode;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;
import javax.jmdns.impl.constants.DNSResultCode;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class DNSIncoming extends DNSMessage {
    private final MessageInputStream _messageInputStream;
    private final DatagramPacket _packet;
    private final long _receivedTime;
    private int _senderUDPPayload;
    private static a logger = b.i(DNSIncoming.class);
    public static boolean USE_DOMAIN_NAME_FORMAT_FOR_SRV_TARGET = true;
    private static final char[] _nibbleToHex = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: javax.jmdns.impl.DNSIncoming$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$javax$jmdns$impl$constants$DNSLabel;
        static final /* synthetic */ int[] $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode;
        static final /* synthetic */ int[] $SwitchMap$javax$jmdns$impl$constants$DNSRecordType;

        static {
            int[] iArr = new int[DNSRecordType.values().length];
            $SwitchMap$javax$jmdns$impl$constants$DNSRecordType = iArr;
            try {
                iArr[DNSRecordType.TYPE_A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_AAAA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_CNAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_PTR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_TXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_SRV.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_HINFO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_OPT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[DNSOptionCode.values().length];
            $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode = iArr2;
            try {
                iArr2[DNSOptionCode.Owner.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode[DNSOptionCode.LLQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode[DNSOptionCode.NSID.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode[DNSOptionCode.UL.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode[DNSOptionCode.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            int[] iArr3 = new int[DNSLabel.values().length];
            $SwitchMap$javax$jmdns$impl$constants$DNSLabel = iArr3;
            try {
                iArr3[DNSLabel.Standard.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSLabel[DNSLabel.Compressed.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSLabel[DNSLabel.Extended.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSLabel[DNSLabel.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public static class MessageInputStream extends ByteArrayInputStream implements InputStreamRetargetInterface, ByteArrayInputStreamRetargetInterface {
        final Map<Integer, String> _names;

        public MessageInputStream(byte[] bArr, int i7) {
            this(bArr, 0, i7);
        }

        protected synchronized int peek() {
            int i7;
            i7 = ((ByteArrayInputStream) this).pos;
            return i7 < ((ByteArrayInputStream) this).count ? ((ByteArrayInputStream) this).buf[i7] & 255 : -1;
        }

        public int readByte() {
            return read();
        }

        public byte[] readBytes(int i7) throws IOException {
            byte[] bArr = new byte[i7];
            read(bArr, 0, i7);
            return bArr;
        }

        public int readInt() {
            return (readUnsignedShort() << 16) | readUnsignedShort();
        }

        public String readName() {
            HashMap map = new HashMap();
            StringBuilder sb = new StringBuilder();
            boolean z6 = false;
            while (!z6) {
                int unsignedByte = readUnsignedByte();
                if (unsignedByte == 0) {
                    break;
                }
                int i7 = AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSLabel[DNSLabel.labelForByte(unsignedByte).ordinal()];
                if (i7 == 1) {
                    int i8 = ((ByteArrayInputStream) this).pos - 1;
                    String str = readUTF(unsignedByte) + FileUtils.FILE_EXTENSION_SEPARATOR;
                    sb.append(str);
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((StringBuilder) it.next()).append(str);
                    }
                    map.put(Integer.valueOf(i8), new StringBuilder(str));
                } else if (i7 == 2) {
                    int iLabelValue = (DNSLabel.labelValue(unsignedByte) << 8) | readUnsignedByte();
                    String str2 = this._names.get(Integer.valueOf(iLabelValue));
                    if (str2 == null) {
                        DNSIncoming.logger.d("Bad domain name: possible circular name detected. Bad offset: 0x{} at 0x{}", Integer.toHexString(iLabelValue), Integer.toHexString(((ByteArrayInputStream) this).pos - 2));
                        str2 = "";
                    }
                    sb.append(str2);
                    Iterator it2 = map.values().iterator();
                    while (it2.hasNext()) {
                        ((StringBuilder) it2.next()).append(str2);
                    }
                    z6 = true;
                } else if (i7 != 3) {
                    DNSIncoming.logger.j("Unsupported DNS label type: '{}'", Integer.toHexString(unsignedByte & PsExtractor.AUDIO_STREAM));
                } else {
                    DNSIncoming.logger.debug("Extended label are not currently supported.");
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                this._names.put((Integer) entry.getKey(), ((StringBuilder) entry.getValue()).toString());
            }
            return sb.toString();
        }

        public String readNonNameString() {
            return readUTF(readUnsignedByte());
        }

        public String readUTF(int i7) {
            int i8;
            int unsignedByte;
            StringBuilder sb = new StringBuilder(i7);
            int i9 = 0;
            while (i9 < i7) {
                int unsignedByte2 = readUnsignedByte();
                switch (unsignedByte2 >> 4) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        continue;
                        sb.append((char) unsignedByte2);
                        i9++;
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    default:
                        i8 = (unsignedByte2 & 63) << 4;
                        unsignedByte = readUnsignedByte() & 15;
                        break;
                    case 12:
                    case 13:
                        i8 = (unsignedByte2 & 31) << 6;
                        unsignedByte = readUnsignedByte() & 63;
                        break;
                    case 14:
                        unsignedByte2 = ((unsignedByte2 & 15) << 12) | ((readUnsignedByte() & 63) << 6) | (readUnsignedByte() & 63);
                        i9 += 2;
                        continue;
                        sb.append((char) unsignedByte2);
                        i9++;
                        break;
                }
                unsignedByte2 = i8 | unsignedByte;
                i9++;
                sb.append((char) unsignedByte2);
                i9++;
            }
            return sb.toString();
        }

        public int readUnsignedByte() {
            return read() & 255;
        }

        public int readUnsignedShort() {
            return (readUnsignedByte() << 8) | readUnsignedByte();
        }

        @Override // java.io.ByteArrayInputStream, java.io.InputStream, j$.io.InputStreamRetargetInterface
        public /* synthetic */ long transferTo(OutputStream outputStream) {
            return DesugarInputStream.transferTo(this, outputStream);
        }

        public MessageInputStream(byte[] bArr, int i7, int i8) {
            super(bArr, i7, i8);
            this._names = new HashMap();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DNSIncoming(DatagramPacket datagramPacket) throws IOException {
        super(0, 0, datagramPacket.getPort() == DNSConstants.MDNS_PORT);
        this._packet = datagramPacket;
        InetAddress address = datagramPacket.getAddress();
        MessageInputStream messageInputStream = new MessageInputStream(datagramPacket.getData(), datagramPacket.getLength());
        this._messageInputStream = messageInputStream;
        this._receivedTime = System.currentTimeMillis();
        this._senderUDPPayload = DNSConstants.MAX_MSG_TYPICAL;
        try {
            try {
                setId(messageInputStream.readUnsignedShort());
                setFlags(messageInputStream.readUnsignedShort());
                if (getOperationCode() > 0) {
                    throw new IOException("Received a message with a non standard operation code. Currently unsupported in the specification.");
                }
                int unsignedShort = messageInputStream.readUnsignedShort();
                int unsignedShort2 = messageInputStream.readUnsignedShort();
                int unsignedShort3 = messageInputStream.readUnsignedShort();
                int unsignedShort4 = messageInputStream.readUnsignedShort();
                logger.t("DNSIncoming() questions:{} answers:{} authorities:{} additionals:{}", Integer.valueOf(unsignedShort), Integer.valueOf(unsignedShort2), Integer.valueOf(unsignedShort3), Integer.valueOf(unsignedShort4));
                if ((unsignedShort * 5) + ((unsignedShort2 + unsignedShort3 + unsignedShort4) * 11) > datagramPacket.getLength()) {
                    throw new IOException("questions:" + unsignedShort + " answers:" + unsignedShort2 + " authorities:" + unsignedShort3 + " additionals:" + unsignedShort4);
                }
                if (unsignedShort > 0) {
                    for (int i7 = 0; i7 < unsignedShort; i7++) {
                        this._questions.add(readQuestion());
                    }
                }
                if (unsignedShort2 > 0) {
                    for (int i8 = 0; i8 < unsignedShort2; i8++) {
                        DNSRecord answer = readAnswer(address);
                        if (answer != null) {
                            this._answers.add(answer);
                        }
                    }
                }
                if (unsignedShort3 > 0) {
                    for (int i9 = 0; i9 < unsignedShort3; i9++) {
                        DNSRecord answer2 = readAnswer(address);
                        if (answer2 != null) {
                            this._authoritativeAnswers.add(answer2);
                        }
                    }
                }
                if (unsignedShort4 > 0) {
                    for (int i10 = 0; i10 < unsignedShort4; i10++) {
                        DNSRecord answer3 = readAnswer(address);
                        if (answer3 != null) {
                            this._additionals.add(answer3);
                        }
                    }
                }
                if (this._messageInputStream.available() > 0) {
                    throw new IOException("Received a message with the wrong length.");
                }
                try {
                    this._messageInputStream.close();
                } catch (Exception unused) {
                    logger.w("MessageInputStream close error");
                }
            } catch (Exception e7) {
                logger.f("DNSIncoming() dump " + print(true) + "\n exception ", e7);
                IOException iOException = new IOException("DNSIncoming corrupted message");
                iOException.initCause(e7);
                throw iOException;
            }
        } catch (Throwable th) {
            try {
                this._messageInputStream.close();
            } catch (Exception unused2) {
                logger.w("MessageInputStream close error");
            }
            throw th;
        }
    }

    private String _hexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b7 : bArr) {
            int i7 = b7 & 255;
            char[] cArr = _nibbleToHex;
            sb.append(cArr[i7 / 16]);
            sb.append(cArr[i7 % 16]);
        }
        return sb.toString();
    }

    private boolean isIPv4MappedIPv6Address(byte[] bArr) {
        return bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 0 && bArr[4] == 0 && bArr[5] == 0 && bArr[6] == 0 && bArr[7] == 0 && bArr[8] == 0 && bArr[9] == 0 && bArr[10] == -1 && bArr[11] == -1;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x0202  */
    /* JADX WARN: Code duplicated, block: B:83:0x0206  */
    /* JADX WARN: Code duplicated, block: B:86:0x020c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0212  */
    private DNSRecord readAnswer(InetAddress inetAddress) throws IOException {
        DNSRecord iPv4Address;
        byte b7;
        byte b8;
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        String str;
        String str_hexString;
        String str2;
        String str_hexString2;
        String name = this._messageInputStream.readName();
        DNSRecordType dNSRecordTypeTypeForIndex = DNSRecordType.typeForIndex(this._messageInputStream.readUnsignedShort());
        if (dNSRecordTypeTypeForIndex == DNSRecordType.TYPE_IGNORE) {
            logger.d("Could not find record type. domain: {}\n{}", name, print(true));
        }
        int unsignedShort = this._messageInputStream.readUnsignedShort();
        DNSRecordType dNSRecordType = DNSRecordType.TYPE_OPT;
        DNSRecordClass dNSRecordClassClassForIndex = dNSRecordTypeTypeForIndex == dNSRecordType ? DNSRecordClass.CLASS_UNKNOWN : DNSRecordClass.classForIndex(unsignedShort);
        if (dNSRecordClassClassForIndex == DNSRecordClass.CLASS_UNKNOWN && dNSRecordTypeTypeForIndex != dNSRecordType) {
            logger.r("Could not find record class. domain: {} type: {}\n{}", name, dNSRecordTypeTypeForIndex, print(true));
        }
        boolean zIsUnique = dNSRecordClassClassForIndex.isUnique(unsignedShort);
        int i7 = this._messageInputStream.readInt();
        int unsignedShort2 = this._messageInputStream.readUnsignedShort();
        switch (AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSRecordType[dNSRecordTypeTypeForIndex.ordinal()]) {
            case 1:
                iPv4Address = new DNSRecord.IPv4Address(name, dNSRecordClassClassForIndex, zIsUnique, i7, this._messageInputStream.readBytes(unsignedShort2));
                break;
            case 2:
                byte[] bytes = this._messageInputStream.readBytes(unsignedShort2);
                if (!isIPv4MappedIPv6Address(bytes)) {
                    iPv4Address = new DNSRecord.IPv6Address(name, dNSRecordClassClassForIndex, zIsUnique, i7, bytes);
                } else {
                    logger.j("AAAA record with IPv4-mapped address for {}", name);
                    iPv4Address = null;
                }
                break;
            case 3:
            case 4:
                String name2 = this._messageInputStream.readName();
                if (name2.length() <= 0) {
                    logger.d("PTR record of class: {}, there was a problem reading the service name of the answer for domain: {}", dNSRecordClassClassForIndex, name);
                    iPv4Address = null;
                } else {
                    iPv4Address = new DNSRecord.Pointer(name, dNSRecordClassClassForIndex, zIsUnique, i7, name2);
                }
                break;
            case 5:
                iPv4Address = new DNSRecord.Text(name, dNSRecordClassClassForIndex, zIsUnique, i7, this._messageInputStream.readBytes(unsignedShort2));
                break;
            case 6:
                iPv4Address = new DNSRecord.Service(name, dNSRecordClassClassForIndex, zIsUnique, i7, this._messageInputStream.readUnsignedShort(), this._messageInputStream.readUnsignedShort(), this._messageInputStream.readUnsignedShort(), USE_DOMAIN_NAME_FORMAT_FOR_SRV_TARGET ? this._messageInputStream.readName() : this._messageInputStream.readNonNameString());
                break;
            case 7:
                StringBuilder sb = new StringBuilder();
                sb.append(this._messageInputStream.readUTF(unsignedShort2));
                int iIndexOf = sb.indexOf(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                iPv4Address = new DNSRecord.HostInformation(name, dNSRecordClassClassForIndex, zIsUnique, i7, (iIndexOf > 0 ? sb.substring(0, iIndexOf) : sb.toString()).trim(), (iIndexOf > 0 ? sb.substring(iIndexOf + 1) : "").trim());
                break;
            case 8:
                DNSResultCode dNSResultCodeResultCodeForFlags = DNSResultCode.resultCodeForFlags(getFlags(), i7);
                int i8 = (16711680 & i7) >> 16;
                if (i8 == 0) {
                    this._senderUDPPayload = unsignedShort;
                    while (this._messageInputStream.available() > 0) {
                        if (this._messageInputStream.available() >= 2) {
                            int unsignedShort3 = this._messageInputStream.readUnsignedShort();
                            DNSOptionCode dNSOptionCodeResultCodeForFlags = DNSOptionCode.resultCodeForFlags(unsignedShort3);
                            if (this._messageInputStream.available() >= 2) {
                                int unsignedShort4 = this._messageInputStream.readUnsignedShort();
                                byte[] bytes2 = new byte[0];
                                if (this._messageInputStream.available() >= unsignedShort4) {
                                    bytes2 = this._messageInputStream.readBytes(unsignedShort4);
                                }
                                int i9 = AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSOptionCode[dNSOptionCodeResultCodeForFlags.ordinal()];
                                if (i9 == 1) {
                                    try {
                                        b7 = bytes2[0];
                                        try {
                                            b8 = bytes2[1];
                                            try {
                                                bArr3 = new byte[]{bytes2[2], bytes2[3], bytes2[4], bytes2[5], bytes2[6], bytes2[7]};
                                                try {
                                                    bArr2 = bytes2.length > 8 ? new byte[]{bytes2[8], bytes2[9], bytes2[10], bytes2[11], bytes2[12], bytes2[13]} : bArr3;
                                                    try {
                                                        bArr = bytes2.length == 18 ? new byte[]{bytes2[14], bytes2[15], bytes2[16], bytes2[17]} : null;
                                                        try {
                                                            if (bytes2.length == 22) {
                                                                bArr = new byte[]{bytes2[14], bytes2[15], bytes2[16], bytes2[17], bytes2[18], bytes2[19], bytes2[20], bytes2[21]};
                                                            }
                                                        } catch (Exception unused) {
                                                            logger.j("Malformed OPT answer. Option code: Owner data: {}", _hexString(bytes2));
                                                        }
                                                        break;
                                                    } catch (Exception unused2) {
                                                        bArr = null;
                                                        logger.j("Malformed OPT answer. Option code: Owner data: {}", _hexString(bytes2));
                                                        if (logger.q()) {
                                                            a aVar = logger;
                                                            Object[] objArr = new Object[7];
                                                            objArr[0] = Integer.valueOf(b7);
                                                            objArr[1] = Integer.valueOf(b8);
                                                            objArr[2] = _hexString(bArr3);
                                                            if (bArr2 != bArr3) {
                                                                str = " wakeup MAC address: ";
                                                            } else {
                                                                str = "";
                                                            }
                                                            objArr[3] = str;
                                                            if (bArr2 != bArr3) {
                                                                str_hexString = _hexString(bArr2);
                                                            } else {
                                                                str_hexString = "";
                                                            }
                                                            objArr[4] = str_hexString;
                                                            if (bArr != null) {
                                                                str2 = " password: ";
                                                            } else {
                                                                str2 = "";
                                                            }
                                                            objArr[5] = str2;
                                                            if (bArr != null) {
                                                                str_hexString2 = _hexString(bArr);
                                                            } else {
                                                                str_hexString2 = "";
                                                            }
                                                            objArr[6] = str_hexString2;
                                                            aVar.t("Unhandled Owner OPT version: {} sequence: {} MAC address: {} {}{} {}{}", objArr);
                                                        }
                                                    }
                                                } catch (Exception unused3) {
                                                    bArr2 = bArr3;
                                                }
                                                break;
                                            } catch (Exception unused4) {
                                                bArr = null;
                                                bArr2 = null;
                                                bArr3 = null;
                                                logger.j("Malformed OPT answer. Option code: Owner data: {}", _hexString(bytes2));
                                                if (logger.q()) {
                                                    a aVar2 = logger;
                                                    Object[] objArr2 = new Object[7];
                                                    objArr2[0] = Integer.valueOf(b7);
                                                    objArr2[1] = Integer.valueOf(b8);
                                                    objArr2[2] = _hexString(bArr3);
                                                    if (bArr2 != bArr3) {
                                                        str = " wakeup MAC address: ";
                                                    } else {
                                                        str = "";
                                                    }
                                                    objArr2[3] = str;
                                                    if (bArr2 != bArr3) {
                                                        str_hexString = _hexString(bArr2);
                                                    } else {
                                                        str_hexString = "";
                                                    }
                                                    objArr2[4] = str_hexString;
                                                    if (bArr != null) {
                                                        str2 = " password: ";
                                                    } else {
                                                        str2 = "";
                                                    }
                                                    objArr2[5] = str2;
                                                    if (bArr != null) {
                                                        str_hexString2 = _hexString(bArr);
                                                    } else {
                                                        str_hexString2 = "";
                                                    }
                                                    objArr2[6] = str_hexString2;
                                                    aVar2.t("Unhandled Owner OPT version: {} sequence: {} MAC address: {} {}{} {}{}", objArr2);
                                                }
                                            }
                                        } catch (Exception unused5) {
                                            b8 = 0;
                                        }
                                    } catch (Exception unused6) {
                                        b7 = 0;
                                        b8 = 0;
                                    }
                                    if (logger.q()) {
                                        a aVar3 = logger;
                                        Object[] objArr3 = new Object[7];
                                        objArr3[0] = Integer.valueOf(b7);
                                        objArr3[1] = Integer.valueOf(b8);
                                        objArr3[2] = _hexString(bArr3);
                                        if (bArr2 != bArr3) {
                                            str = " wakeup MAC address: ";
                                        } else {
                                            str = "";
                                        }
                                        objArr3[3] = str;
                                        if (bArr2 != bArr3) {
                                            str_hexString = _hexString(bArr2);
                                        } else {
                                            str_hexString = "";
                                        }
                                        objArr3[4] = str_hexString;
                                        if (bArr != null) {
                                            str2 = " password: ";
                                        } else {
                                            str2 = "";
                                        }
                                        objArr3[5] = str2;
                                        if (bArr != null) {
                                            str_hexString2 = _hexString(bArr);
                                        } else {
                                            str_hexString2 = "";
                                        }
                                        objArr3[6] = str_hexString2;
                                        aVar3.t("Unhandled Owner OPT version: {} sequence: {} MAC address: {} {}{} {}{}", objArr3);
                                    }
                                } else if (i9 == 2 || i9 == 3 || i9 == 4) {
                                    if (logger.q()) {
                                        logger.a("There was an OPT answer. Option code: {} data: {}", dNSOptionCodeResultCodeForFlags, _hexString(bytes2));
                                    }
                                } else if (i9 == 5) {
                                    if (unsignedShort3 < 65001 || unsignedShort3 > 65534) {
                                        logger.d("There was an OPT answer. Not currently handled. Option code: {} data: {}", Integer.valueOf(unsignedShort3), _hexString(bytes2));
                                    } else {
                                        logger.a("There was an OPT answer using an experimental/local option code: {} data: {}", Integer.valueOf(unsignedShort3), _hexString(bytes2));
                                    }
                                }
                            } else {
                                logger.w("There was a problem reading the OPT record. Ignoring.");
                            }
                        } else {
                            logger.w("There was a problem reading the OPT record. Ignoring.");
                        }
                    }
                } else {
                    logger.d("There was an OPT answer. Wrong version number: {} result code: {}", Integer.valueOf(i8), dNSResultCodeResultCodeForFlags);
                }
                iPv4Address = null;
                break;
            default:
                logger.l("DNSIncoming() unknown type: {}", dNSRecordTypeTypeForIndex);
                this._messageInputStream.skip(unsignedShort2);
                iPv4Address = null;
                break;
        }
        if (iPv4Address != null) {
            iPv4Address.setRecordSource(inetAddress);
        }
        return iPv4Address;
    }

    private DNSQuestion readQuestion() {
        String name = this._messageInputStream.readName();
        DNSRecordType dNSRecordTypeTypeForIndex = DNSRecordType.typeForIndex(this._messageInputStream.readUnsignedShort());
        if (dNSRecordTypeTypeForIndex == DNSRecordType.TYPE_IGNORE) {
            logger.j("Could not find record type: {}", print(true));
        }
        int unsignedShort = this._messageInputStream.readUnsignedShort();
        DNSRecordClass dNSRecordClassClassForIndex = DNSRecordClass.classForIndex(unsignedShort);
        return DNSQuestion.newQuestion(name, dNSRecordTypeTypeForIndex, dNSRecordClassClassForIndex, dNSRecordClassClassForIndex.isUnique(unsignedShort));
    }

    void append(DNSIncoming dNSIncoming) {
        if (!isQuery() || !isTruncated() || !dNSIncoming.isQuery()) {
            throw new IllegalArgumentException();
        }
        this._questions.addAll(dNSIncoming.getQuestions());
        this._answers.addAll(dNSIncoming.getAnswers());
        this._authoritativeAnswers.addAll(dNSIncoming.getAuthorities());
        this._additionals.addAll(dNSIncoming.getAdditionals());
    }

    public int elapseSinceArrival() {
        return (int) (System.currentTimeMillis() - this._receivedTime);
    }

    public int getSenderUDPPayload() {
        return this._senderUDPPayload;
    }

    String print(boolean z6) {
        StringBuilder sb = new StringBuilder();
        sb.append(print());
        if (z6) {
            int length = this._packet.getLength();
            byte[] bArr = new byte[length];
            System.arraycopy(this._packet.getData(), 0, bArr, 0, length);
            sb.append(print(bArr));
        }
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(isQuery() ? "dns[query," : "dns[response,");
        if (this._packet.getAddress() != null) {
            sb.append(this._packet.getAddress().getHostAddress());
        }
        sb.append(':');
        sb.append(this._packet.getPort());
        sb.append(", length=");
        sb.append(this._packet.getLength());
        sb.append(", id=0x");
        sb.append(Integer.toHexString(getId()));
        if (getFlags() != 0) {
            sb.append(", flags=0x");
            sb.append(Integer.toHexString(getFlags()));
            if ((getFlags() & 32768) != 0) {
                sb.append(":r");
            }
            if ((getFlags() & 1024) != 0) {
                sb.append(":aa");
            }
            if ((getFlags() & 512) != 0) {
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
        sb.append(']');
        return sb.toString();
    }

    public DNSIncoming clone() {
        DNSIncoming dNSIncoming = new DNSIncoming(getFlags(), getId(), isMulticast(), this._packet, this._receivedTime);
        dNSIncoming._senderUDPPayload = this._senderUDPPayload;
        dNSIncoming._questions.addAll(this._questions);
        dNSIncoming._answers.addAll(this._answers);
        dNSIncoming._authoritativeAnswers.addAll(this._authoritativeAnswers);
        dNSIncoming._additionals.addAll(this._additionals);
        return dNSIncoming;
    }

    private DNSIncoming(int i7, int i8, boolean z6, DatagramPacket datagramPacket, long j7) {
        super(i7, i8, z6);
        this._packet = datagramPacket;
        this._messageInputStream = new MessageInputStream(datagramPacket.getData(), datagramPacket.getLength());
        this._receivedTime = j7;
    }
}
