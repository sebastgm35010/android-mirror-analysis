package org.apache.mina.proxy.handlers.http.ntlm;

import com.google.android.exoplayer2.C;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.StringTokenizer;
import net.easyconn.carman.utils.FileUtils;
import org.apache.mina.proxy.utils.ByteUtilities;

/* JADX INFO: loaded from: classes8.dex */
public class NTLMUtilities implements NTLMConstants {
    public static final byte[] createType1Message(String str, String str2, Integer num, byte[] bArr) {
        if (bArr != null && bArr.length != 8) {
            throw new IllegalArgumentException("osVersion parameter should be a 8 byte wide array");
        }
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("workStation and domain must be non null");
        }
        int iIntValue = num != null ? num.intValue() | 12288 : NTLMConstants.DEFAULT_FLAGS;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(NTLMConstants.NTLM_SIGNATURE);
            byteArrayOutputStream.write(ByteUtilities.writeInt(1));
            byteArrayOutputStream.write(ByteUtilities.writeInt(iIntValue));
            byte[] oEMStringAsByteArray = ByteUtilities.getOEMStringAsByteArray(str2);
            byte[] oEMStringAsByteArray2 = ByteUtilities.getOEMStringAsByteArray(str);
            int i7 = bArr != null ? 40 : 32;
            byteArrayOutputStream.write(writeSecurityBuffer((short) oEMStringAsByteArray.length, oEMStringAsByteArray2.length + i7));
            byteArrayOutputStream.write(writeSecurityBuffer((short) oEMStringAsByteArray2.length, i7));
            if (bArr != null) {
                byteArrayOutputStream.write(bArr);
            }
            byteArrayOutputStream.write(oEMStringAsByteArray2);
            byteArrayOutputStream.write(oEMStringAsByteArray);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException unused) {
            return null;
        }
    }

    public static final byte[] createType3Message(String str, String str2, byte[] bArr, String str3, String str4, Integer num, byte[] bArr2) {
        if (bArr == null || bArr.length != 8) {
            throw new IllegalArgumentException("challenge[] should be a 8 byte wide array");
        }
        if (bArr2 != null && bArr2.length != 8) {
            throw new IllegalArgumentException("osVersion should be a 8 byte wide array");
        }
        int iIntValue = num != null ? num.intValue() : NTLMConstants.DEFAULT_FLAGS;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(NTLMConstants.NTLM_SIGNATURE);
            byteArrayOutputStream.write(ByteUtilities.writeInt(3));
            byte[] lMResponse = NTLMResponses.getLMResponse(str2, bArr);
            byte[] nTLMResponse = NTLMResponses.getNTLMResponse(str2, bArr);
            boolean zIsFlagSet = ByteUtilities.isFlagSet(iIntValue, 1);
            byte[] bArrEncodeString = ByteUtilities.encodeString(str3, zIsFlagSet);
            byte[] bArrEncodeString2 = ByteUtilities.encodeString(str, zIsFlagSet);
            byte[] bArrEncodeString3 = ByteUtilities.encodeString(str4, zIsFlagSet);
            int i7 = bArr2 != null ? 72 : 64;
            writeSecurityBufferAndUpdatePointer(byteArrayOutputStream, (short) nTLMResponse.length, writeSecurityBufferAndUpdatePointer(byteArrayOutputStream, (short) lMResponse.length, bArrEncodeString.length + i7 + bArrEncodeString2.length + bArrEncodeString3.length));
            writeSecurityBufferAndUpdatePointer(byteArrayOutputStream, (short) bArrEncodeString3.length, writeSecurityBufferAndUpdatePointer(byteArrayOutputStream, (short) bArrEncodeString2.length, writeSecurityBufferAndUpdatePointer(byteArrayOutputStream, (short) bArrEncodeString.length, i7)));
            byteArrayOutputStream.write(new byte[]{0, 0, 0, 0, -102, 0, 0, 0});
            byteArrayOutputStream.write(ByteUtilities.writeInt(iIntValue));
            if (bArr2 != null) {
                byteArrayOutputStream.write(bArr2);
            }
            byteArrayOutputStream.write(bArrEncodeString);
            byteArrayOutputStream.write(bArrEncodeString2);
            byteArrayOutputStream.write(bArrEncodeString3);
            byteArrayOutputStream.write(lMResponse);
            byteArrayOutputStream.write(nTLMResponse);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public static final byte[] extractChallengeFromType2Message(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArr, 24, bArr2, 0, 8);
        return bArr2;
    }

    public static final int extractFlagsFromType2Message(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 20, bArr2, 0, 4);
        ByteUtilities.changeWordEndianess(bArr2, 0, 4);
        return ByteUtilities.makeIntFromByte4(bArr2);
    }

    public static final byte[] extractTargetInfoFromType2Message(byte[] bArr, Integer num) {
        if (ByteUtilities.isFlagSet(num == null ? extractFlagsFromType2Message(bArr) : num.intValue(), 8388608)) {
            return readSecurityBufferTarget(bArr, 40);
        }
        return null;
    }

    public static final String extractTargetNameFromType2Message(byte[] bArr, Integer num) throws UnsupportedEncodingException {
        byte[] securityBufferTarget = readSecurityBufferTarget(bArr, 12);
        return ByteUtilities.isFlagSet(num == null ? extractFlagsFromType2Message(bArr) : num.intValue(), 1) ? new String(securityBufferTarget, C.UTF16LE_NAME) : new String(securityBufferTarget, "ASCII");
    }

    public static final byte[] getOsVersion() {
        String line;
        String property = System.getProperty("os.name");
        if (property == null || !property.toUpperCase().contains("WINDOWS")) {
            return NTLMConstants.DEFAULT_OS_VERSION;
        }
        byte[] bArr = new byte[8];
        try {
            try {
                Process processExec = Runtime.getRuntime().exec("cmd /C ver");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                processExec.waitFor();
                do {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                } while (line.length() != 0);
                bufferedReader.close();
                if (line == null) {
                    throw new Exception();
                }
                int iIndexOf = line.toLowerCase().indexOf(WiseOpenHianalyticsData.UNION_VERSION);
                if (iIndexOf == -1) {
                    throw new Exception();
                }
                StringTokenizer stringTokenizer = new StringTokenizer(line.substring(iIndexOf + 8, line.indexOf(93)), FileUtils.FILE_EXTENSION_SEPARATOR);
                if (stringTokenizer.countTokens() != 3) {
                    throw new Exception();
                }
                writeOSVersion(Byte.parseByte(stringTokenizer.nextToken()), Byte.parseByte(stringTokenizer.nextToken()), Short.parseShort(stringTokenizer.nextToken()), bArr, 0);
                return bArr;
            } catch (Exception unused) {
                String property2 = System.getProperty("os.version");
                writeOSVersion(Byte.parseByte(property2.substring(0, 1)), Byte.parseByte(property2.substring(2, 3)), (short) 0, bArr, 0);
            }
        } catch (Exception unused2) {
            return NTLMConstants.DEFAULT_OS_VERSION;
        }
    }

    public static final void printTargetInformationBlockFromType2Message(byte[] bArr, Integer num, PrintWriter printWriter) throws UnsupportedEncodingException {
        int iExtractFlagsFromType2Message = num == null ? extractFlagsFromType2Message(bArr) : num.intValue();
        byte[] bArrExtractTargetInfoFromType2Message = extractTargetInfoFromType2Message(bArr, Integer.valueOf(iExtractFlagsFromType2Message));
        if (bArrExtractTargetInfoFromType2Message == null) {
            printWriter.println("No target information block found !");
            return;
        }
        int i7 = 0;
        while (bArrExtractTargetInfoFromType2Message[i7] != 0) {
            printWriter.print("---\nType " + ((int) bArrExtractTargetInfoFromType2Message[i7]) + ": ");
            byte b7 = bArrExtractTargetInfoFromType2Message[i7];
            if (b7 == 1) {
                printWriter.println("Server name");
            } else if (b7 == 2) {
                printWriter.println("Domain name");
            } else if (b7 == 3) {
                printWriter.println("Fully qualified DNS hostname");
            } else if (b7 == 4) {
                printWriter.println("DNS domain name");
            } else if (b7 == 5) {
                printWriter.println("Parent DNS domain name");
            }
            byte[] bArr2 = new byte[2];
            System.arraycopy(bArrExtractTargetInfoFromType2Message, i7 + 2, bArr2, 0, 2);
            ByteUtilities.changeByteEndianess(bArr2, 0, 2);
            int iMakeIntFromByte2 = ByteUtilities.makeIntFromByte2(bArr2, 0);
            printWriter.println("Length: " + iMakeIntFromByte2 + " bytes");
            printWriter.print("Data: ");
            if (ByteUtilities.isFlagSet(iExtractFlagsFromType2Message, 1)) {
                printWriter.println(new String(bArrExtractTargetInfoFromType2Message, i7 + 4, iMakeIntFromByte2, C.UTF16LE_NAME));
            } else {
                printWriter.println(new String(bArrExtractTargetInfoFromType2Message, i7 + 4, iMakeIntFromByte2, "ASCII"));
            }
            i7 += iMakeIntFromByte2 + 4;
            printWriter.flush();
        }
    }

    public static final byte[] readSecurityBufferTarget(byte[] bArr, int i7) {
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArr, i7, bArr2, 0, 8);
        ByteUtilities.changeWordEndianess(bArr2, 0, 8);
        int iMakeIntFromByte2 = ByteUtilities.makeIntFromByte2(bArr2);
        int iMakeIntFromByte4 = ByteUtilities.makeIntFromByte4(bArr2, 4);
        byte[] bArr3 = new byte[iMakeIntFromByte2];
        System.arraycopy(bArr, iMakeIntFromByte4, bArr3, 0, iMakeIntFromByte2);
        return bArr3;
    }

    public static final void writeOSVersion(byte b7, byte b8, short s6, byte[] bArr, int i7) {
        bArr[i7] = b7;
        bArr[i7 + 1] = b8;
        bArr[i7 + 2] = (byte) s6;
        bArr[i7 + 3] = (byte) (s6 >> 8);
        bArr[i7 + 4] = 0;
        bArr[i7 + 5] = 0;
        bArr[i7 + 6] = 0;
        bArr[i7 + 7] = 15;
    }

    public static final byte[] writeSecurityBuffer(short s6, int i7) {
        byte[] bArr = new byte[8];
        writeSecurityBuffer(s6, s6, i7, bArr, 0);
        return bArr;
    }

    public static final int writeSecurityBufferAndUpdatePointer(ByteArrayOutputStream byteArrayOutputStream, short s6, int i7) throws IOException {
        byteArrayOutputStream.write(writeSecurityBuffer(s6, i7));
        return i7 + s6;
    }

    public static final void writeSecurityBuffer(short s6, short s7, int i7, byte[] bArr, int i8) {
        ByteUtilities.writeShort(s6, bArr, i8);
        ByteUtilities.writeShort(s7, bArr, i8 + 2);
        ByteUtilities.writeInt(i7, bArr, i8 + 4);
    }
}
