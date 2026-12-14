package org.apache.ftpserver.command.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.StringTokenizer;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;

/* JADX INFO: loaded from: classes8.dex */
public class OPTS_MLST extends AbstractCommand {
    private static final String[] AVAILABLE_TYPES = {"Size", "Modify", "Type", "Perm"};

    private String[] validateSelectedTypes(String[] strArr) {
        if (strArr == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int i7 = 0;
            while (true) {
                String[] strArr2 = AVAILABLE_TYPES;
                if (i7 >= strArr2.length) {
                    break;
                }
                if (strArr2[i7].equalsIgnoreCase(str)) {
                    arrayList.add(strArr2[i7]);
                    break;
                }
                i7++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        String str;
        String[] strArr;
        ftpIoSession.resetState();
        String argument = ftpRequest.getArgument();
        int iIndexOf = argument.indexOf(32);
        if (iIndexOf == -1) {
            strArr = new String[0];
            str = "";
        } else {
            String strSubstring = argument.substring(iIndexOf + 1);
            StringTokenizer stringTokenizer = new StringTokenizer(strSubstring, ";");
            int iCountTokens = stringTokenizer.countTokens();
            String[] strArr2 = new String[iCountTokens];
            for (int i7 = 0; i7 < iCountTokens; i7++) {
                strArr2[i7] = stringTokenizer.nextToken();
            }
            str = strSubstring;
            strArr = strArr2;
        }
        String[] strArrValidateSelectedTypes = validateSelectedTypes(strArr);
        if (strArrValidateSelectedTypes == null) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "OPTS.MLST", str));
        } else {
            ftpIoSession.setAttribute("MLST.types", strArrValidateSelectedTypes);
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 200, "OPTS.MLST", str));
        }
    }
}
