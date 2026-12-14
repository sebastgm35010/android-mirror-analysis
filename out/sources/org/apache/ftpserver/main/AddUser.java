package org.apache.ftpserver.main;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import org.apache.ftpserver.FtpServer;
import org.apache.ftpserver.ftplet.UserManager;
import org.apache.ftpserver.impl.DefaultFtpServer;
import org.apache.ftpserver.usermanager.impl.BaseUser;
import org.apache.ftpserver.usermanager.impl.ConcurrentLoginPermission;
import org.apache.ftpserver.usermanager.impl.PropertiesUserManager;
import org.apache.ftpserver.usermanager.impl.TransferRatePermission;
import org.apache.ftpserver.usermanager.impl.WritePermission;

/* JADX INFO: loaded from: classes8.dex */
public class AddUser extends CommandLine {
    protected AddUser() {
    }

    private static boolean askForBoolean(BufferedReader bufferedReader, String str) throws IOException {
        System.out.println(str);
        return "Y".equalsIgnoreCase(bufferedReader.readLine());
    }

    private static int askForInt(BufferedReader bufferedReader, String str) throws IOException {
        System.out.println(str);
        return Integer.parseInt(bufferedReader.readLine());
    }

    private static String askForString(BufferedReader bufferedReader, String str) throws IOException {
        System.out.println(str);
        return bufferedReader.readLine();
    }

    private static boolean isEmpty(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static void main(String[] strArr) {
        try {
            FtpServer configuration = new AddUser().getConfiguration(strArr);
            if (configuration == null) {
                return;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
            UserManager userManager = ((DefaultFtpServer) configuration).getUserManager();
            BaseUser baseUser = new BaseUser();
            PrintStream printStream = System.out;
            printStream.println("Asking for details of the new user");
            printStream.println();
            String strAskForString = askForString(bufferedReader, "User name:", "User name is mandatory");
            if (strAskForString == null) {
                return;
            }
            baseUser.setName(strAskForString);
            baseUser.setPassword(askForString(bufferedReader, "Password:"));
            String strAskForString2 = askForString(bufferedReader, "Home directory:", "Home directory is mandatory");
            if (strAskForString2 == null) {
                return;
            }
            baseUser.setHomeDirectory(strAskForString2);
            baseUser.setEnabled(askForBoolean(bufferedReader, "Enabled (Y/N):"));
            baseUser.setMaxIdleTime(askForInt(bufferedReader, "Max idle time in seconds (0 for none):"));
            ArrayList arrayList = new ArrayList();
            if (askForBoolean(bufferedReader, "Write permission (Y/N):")) {
                arrayList.add(new WritePermission());
            }
            arrayList.add(new ConcurrentLoginPermission(askForInt(bufferedReader, "Maximum number of concurrent logins (0 for no restriction)"), askForInt(bufferedReader, "Maximum number of concurrent logins per IP (0 for no restriction)")));
            arrayList.add(new TransferRatePermission(askForInt(bufferedReader, "Maximum download rate (0 for no restriction)"), askForInt(bufferedReader, "Maximum upload rate (0 for no restriction)")));
            baseUser.setAuthorities(arrayList);
            userManager.save(baseUser);
            if (!(userManager instanceof PropertiesUserManager)) {
                printStream.println("User saved");
                return;
            }
            File file = ((PropertiesUserManager) userManager).getFile();
            if (file == null) {
                System.err.println("User manager does not have a file configured, will not save user to file");
                return;
            }
            printStream.println("User saved to file: " + file.getAbsolutePath());
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    @Override // org.apache.ftpserver.main.CommandLine
    protected void usage() {
        PrintStream printStream = System.err;
        printStream.println("Usage: java " + AddUser.class.getName() + " [OPTION] [CONFIGFILE]");
        printStream.println("Starts the user management application, asking for user settings");
        printStream.println("");
        printStream.println("      --default              use the default configuration, ");
        printStream.println("                             also used if no command line argument is given ");
        printStream.println("  -?, --help                 print this message");
    }

    private static String askForString(BufferedReader bufferedReader, String str, String str2) throws IOException {
        String strAskForString = askForString(bufferedReader, str);
        if (!isEmpty(strAskForString)) {
            return strAskForString;
        }
        System.err.println(str2);
        return null;
    }
}
