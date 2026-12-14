package org.apache.ftpserver.main;

import java.io.PrintStream;
import org.apache.ftpserver.FtpServer;
import org.apache.ftpserver.FtpServerFactory;
import org.springframework.context.support.FileSystemXmlApplicationContext;

/* JADX INFO: loaded from: classes8.dex */
public class CommandLine {
    protected CommandLine() {
    }

    private void addShutdownHook(final FtpServer ftpServer) {
        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() { // from class: org.apache.ftpserver.main.CommandLine.1
            @Override // java.lang.Runnable
            public void run() {
                System.out.println("Stopping server...");
                ftpServer.stop();
            }
        }));
    }

    public static void main(String[] strArr) {
        CommandLine commandLine = new CommandLine();
        try {
            FtpServer configuration = commandLine.getConfiguration(strArr);
            if (configuration == null) {
                return;
            }
            configuration.start();
            System.out.println("FtpServer started");
            commandLine.addShutdownHook(configuration);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    protected FtpServer getConfiguration(String[] strArr) throws Exception {
        if (strArr.length == 0) {
            System.out.println("Using default configuration");
            return new FtpServerFactory().createServer();
        }
        if (strArr.length == 1 && strArr[0].equals("-default")) {
            PrintStream printStream = System.out;
            printStream.println("The -default switch is deprecated, please use --default instead");
            printStream.println("Using default configuration");
            return new FtpServerFactory().createServer();
        }
        if (strArr.length == 1 && strArr[0].equals("--default")) {
            System.out.println("Using default configuration");
            return new FtpServerFactory().createServer();
        }
        if (strArr.length == 1 && strArr[0].equals("--help")) {
            usage();
        } else if (!(strArr.length == 1 && strArr[0].equals("-?")) && strArr.length == 1) {
            PrintStream printStream2 = System.out;
            printStream2.println("Using XML configuration file " + strArr[0] + "...");
            FileSystemXmlApplicationContext fileSystemXmlApplicationContext = new FileSystemXmlApplicationContext(strArr[0]);
            if (fileSystemXmlApplicationContext.containsBean("server")) {
                return (FtpServer) fileSystemXmlApplicationContext.getBean("server");
            }
            String[] beanNamesForType = fileSystemXmlApplicationContext.getBeanNamesForType(FtpServer.class);
            if (beanNamesForType.length == 1) {
                return (FtpServer) fileSystemXmlApplicationContext.getBean(beanNamesForType[0]);
            }
            if (beanNamesForType.length > 1) {
                printStream2.println("Using the first server defined in the configuration, named " + beanNamesForType[0]);
                return (FtpServer) fileSystemXmlApplicationContext.getBean(beanNamesForType[0]);
            }
            System.err.println("XML configuration does not contain a server configuration");
        } else {
            usage();
        }
        return null;
    }

    protected void usage() {
        PrintStream printStream = System.err;
        printStream.println("Usage: java org.apache.ftpserver.main.CommandLine [OPTION] [CONFIGFILE]");
        printStream.println("Starts FtpServer using the default configuration of the ");
        printStream.println("configuration file if provided.");
        printStream.println("");
        printStream.println("      --default              use the default configuration, ");
        printStream.println("                             also used if no command line argument is given ");
        printStream.println("  -?, --help                 print this message");
    }
}
