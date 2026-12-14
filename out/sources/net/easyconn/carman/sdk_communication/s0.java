package net.easyconn.carman.sdk_communication;

import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f57066a = "RarpImpl";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f57067b = "/proc/net/arp";

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f57068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f57069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f57070c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f57071d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f57072e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f57073f;

        a(s0 s0Var, String str, String str2, String str3, String str4, String str5, String str6) {
            this.f57068a = str;
            this.f57069b = str2;
            this.f57070c = str3;
            this.f57071d = str4;
            this.f57072e = str5;
            this.f57073f = str6;
        }

        public String toString() {
            return " IP address:" + this.f57068a + "¥n HW type:" + this.f57069b + "¥n Flags:" + this.f57070c + "¥n HW address:" + this.f57071d + "¥n Mask:" + this.f57072e + "¥n Device:" + this.f57073f;
        }
    }

    private ArrayList b(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 1) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVarC = c((String) it.next());
            if (aVarC != null) {
                arrayList2.add(aVarC);
            }
        }
        return arrayList2;
    }

    private a c(String str) {
        if (str == null) {
            Log.e(this.f57066a, "parseArpLine() line is null!");
            return null;
        }
        String[] strArrSplit = str.split(" +");
        if (strArrSplit == null || strArrSplit.length == 0) {
            Log.e(this.f57066a, "parseArpLine() split error!" + str + "]");
            return null;
        }
        if (strArrSplit.length == 6) {
            a aVar = new a(this, strArrSplit[0], strArrSplit[1], strArrSplit[2], strArrSplit[3], strArrSplit[4], strArrSplit[5]);
            Log.d(this.f57066a, "parseArpLine() created arp[" + aVar.toString() + "]");
            return aVar;
        }
        if (strArrSplit.length == 9 && "IP".equals(strArrSplit[0]) && "Device".equals(strArrSplit[8])) {
            Log.i(this.f57066a, "parseArpLine() this is header line. don't create arp[" + str + "]");
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i7 = 0; i7 < strArrSplit.length; i7++) {
                stringBuffer.append(String.format("[%02d](%s)", Integer.valueOf(i7), strArrSplit[i7]));
            }
            Log.e(this.f57066a, "parseArpLine() Unknown Line! Seps[" + stringBuffer.toString() + "]");
        }
        return null;
    }

    private ArrayList d(String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(str)), "UTF-8"), 128);
            ArrayList arrayList = new ArrayList();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return arrayList;
                }
                arrayList.add(line);
            }
        } catch (FileNotFoundException e7) {
            Log.e(this.f57066a, "readFile() " + e7);
            return null;
        } catch (UnsupportedEncodingException e8) {
            Log.e(this.f57066a, "readFile() " + e8);
            return null;
        } catch (IOException e9) {
            Log.e(this.f57066a, "readFile() " + e9);
            return null;
        }
    }

    private a e(ArrayList arrayList, String str) {
        if (arrayList != null && arrayList.size() != 0 && str != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (aVar.f57073f.equals(str) && !"00:00:00:00:00:00".equals(aVar.f57071d)) {
                    return aVar;
                }
            }
        }
        return null;
    }

    public String a(String str) {
        ArrayList<String> arrayListD = d("/proc/net/arp");
        if (arrayListD == null || arrayListD.size() == 0) {
            Log.w(this.f57066a, "execRarp() readFile(/proc/net/arp) returns 0");
            return null;
        }
        int i7 = 0;
        for (String str2 : arrayListD) {
            Log.d(this.f57066a, "execRarp() [" + i7 + "]" + str2);
            i7++;
        }
        ArrayList arrayListB = b(arrayListD);
        if (arrayListB == null || arrayListB.size() == 0) {
            Log.w(this.f57066a, "execRarp() parseArp(" + arrayListD + ") returns 0");
            return null;
        }
        a aVarE = e(arrayListB, str);
        if (aVarE != null) {
            return aVarE.f57068a;
        }
        Log.w(this.f57066a, "execRarp() searchArp() " + str + " Not Found!");
        return null;
    }
}
