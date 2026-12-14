package org.apache.ftpserver.main;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import i6.a;
import i6.b;
import org.apache.ftpserver.FtpServer;
import org.apache.ftpserver.FtpServerFactory;
import org.apache.ftpserver.ftplet.FtpException;
import org.springframework.context.support.FileSystemXmlApplicationContext;

/* JADX INFO: loaded from: classes8.dex */
public class Daemon {
    private static final a LOG = b.i(Daemon.class);
    private static Object lock = new Object();
    private static FtpServer server;

    private static FtpServer getConfiguration(String[] strArr) throws Exception {
        if (strArr == null || strArr.length < 2) {
            LOG.n("Using default configuration....");
            return new FtpServerFactory().createServer();
        }
        if (strArr.length == 2 && strArr[1].equals("-default")) {
            System.out.println("The -default switch is deprecated, please use --default instead");
            LOG.n("Using default configuration....");
            return new FtpServerFactory().createServer();
        }
        if (strArr.length == 2 && strArr[1].equals("--default")) {
            LOG.n("Using default configuration....");
            return new FtpServerFactory().createServer();
        }
        if (strArr.length != 2) {
            throw new FtpException("Invalid configuration option");
        }
        LOG.n("Using xml configuration file " + strArr[1] + "...");
        FileSystemXmlApplicationContext fileSystemXmlApplicationContext = new FileSystemXmlApplicationContext(strArr[1]);
        if (fileSystemXmlApplicationContext.containsBean("server")) {
            return (FtpServer) fileSystemXmlApplicationContext.getBean("server");
        }
        String[] beanNamesForType = fileSystemXmlApplicationContext.getBeanNamesForType(FtpServer.class);
        if (beanNamesForType.length == 1) {
            return (FtpServer) fileSystemXmlApplicationContext.getBean(beanNamesForType[0]);
        }
        if (beanNamesForType.length <= 1) {
            System.err.println("XML configuration does not contain a server configuration");
            return null;
        }
        System.out.println("Using the first server defined in the configuration, named " + beanNamesForType[0]);
        return (FtpServer) fileSystemXmlApplicationContext.getBean(beanNamesForType[0]);
    }

    public static void main(String[] strArr) throws Exception {
        try {
            if (server == null) {
                FtpServer configuration = getConfiguration(strArr);
                server = configuration;
                if (configuration == null) {
                    LOG.b("No configuration provided");
                    throw new FtpException("No configuration provided");
                }
            }
            String str = TtmlNode.START;
            if (strArr != null && strArr.length > 0) {
                str = strArr[0];
            }
            if (str.equals(TtmlNode.START)) {
                LOG.n("Starting FTP server daemon");
                server.start();
                synchronized (lock) {
                    lock.wait();
                }
                return;
            }
            if (str.equals("stop")) {
                synchronized (lock) {
                    lock.notify();
                }
                LOG.n("Stopping FTP server daemon");
                server.stop();
                return;
            }
            return;
        } catch (Throwable th) {
            LOG.error("Daemon error", th);
        }
        LOG.error("Daemon error", th);
    }
}
