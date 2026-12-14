package org.apache.ftpserver.impl;

import com.spotify.android.appremote.api.ContentApi;
import i6.a;
import i6.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.ftpserver.ConnectionConfig;
import org.apache.ftpserver.ConnectionConfigFactory;
import org.apache.ftpserver.command.CommandFactory;
import org.apache.ftpserver.command.CommandFactoryFactory;
import org.apache.ftpserver.filesystem.nativefs.NativeFileSystemFactory;
import org.apache.ftpserver.ftplet.Authority;
import org.apache.ftpserver.ftplet.FileSystemFactory;
import org.apache.ftpserver.ftplet.FtpStatistics;
import org.apache.ftpserver.ftplet.Ftplet;
import org.apache.ftpserver.ftplet.UserManager;
import org.apache.ftpserver.ftpletcontainer.FtpletContainer;
import org.apache.ftpserver.ftpletcontainer.impl.DefaultFtpletContainer;
import org.apache.ftpserver.listener.Listener;
import org.apache.ftpserver.listener.ListenerFactory;
import org.apache.ftpserver.message.MessageResource;
import org.apache.ftpserver.message.MessageResourceFactory;
import org.apache.ftpserver.usermanager.PropertiesUserManagerFactory;
import org.apache.ftpserver.usermanager.impl.BaseUser;
import org.apache.ftpserver.usermanager.impl.ConcurrentLoginPermission;
import org.apache.ftpserver.usermanager.impl.TransferRatePermission;
import org.apache.ftpserver.usermanager.impl.WritePermission;
import org.apache.mina.filter.executor.OrderedThreadPoolExecutor;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultFtpServerContext implements FtpServerContext {
    private static final List<Authority> ADMIN_AUTHORITIES;
    private static final List<Authority> ANON_AUTHORITIES;
    private Map<String, Listener> listeners;
    private ThreadPoolExecutor threadPoolExecutor;
    private final a LOG = b.i(DefaultFtpServerContext.class);
    private MessageResource messageResource = new MessageResourceFactory().createMessageResource();
    private UserManager userManager = new PropertiesUserManagerFactory().createUserManager();
    private FileSystemFactory fileSystemManager = new NativeFileSystemFactory();
    private FtpletContainer ftpletContainer = new DefaultFtpletContainer();
    private FtpStatistics statistics = new DefaultFtpStatistics();
    private CommandFactory commandFactory = new CommandFactoryFactory().createCommandFactory();
    private ConnectionConfig connectionConfig = new ConnectionConfigFactory().createConnectionConfig();

    static {
        ArrayList arrayList = new ArrayList();
        ADMIN_AUTHORITIES = arrayList;
        ArrayList arrayList2 = new ArrayList();
        ANON_AUTHORITIES = arrayList2;
        arrayList.add(new WritePermission());
        arrayList2.add(new ConcurrentLoginPermission(20, 2));
        arrayList2.add(new TransferRatePermission(4800, 4800));
    }

    public DefaultFtpServerContext() {
        HashMap map = new HashMap();
        this.listeners = map;
        this.threadPoolExecutor = null;
        map.put(ContentApi.ContentType.DEFAULT, new ListenerFactory().createListener());
    }

    public void addListener(String str, Listener listener) {
        this.listeners.put(str, listener);
    }

    public void createDefaultUsers() throws Exception {
        UserManager userManager = getUserManager();
        String adminName = userManager.getAdminName();
        if (!userManager.doesExist(adminName)) {
            this.LOG.n("Creating user : " + adminName);
            BaseUser baseUser = new BaseUser();
            baseUser.setName(adminName);
            baseUser.setPassword(adminName);
            baseUser.setEnabled(true);
            baseUser.setAuthorities(ADMIN_AUTHORITIES);
            baseUser.setHomeDirectory("./res/home");
            baseUser.setMaxIdleTime(0);
            userManager.save(baseUser);
        }
        if (userManager.doesExist("anonymous")) {
            return;
        }
        this.LOG.n("Creating user : anonymous");
        BaseUser baseUser2 = new BaseUser();
        baseUser2.setName("anonymous");
        baseUser2.setPassword("");
        baseUser2.setAuthorities(ANON_AUTHORITIES);
        baseUser2.setEnabled(true);
        baseUser2.setHomeDirectory("./res/home");
        baseUser2.setMaxIdleTime(300);
        userManager.save(baseUser2);
    }

    @Override // org.apache.ftpserver.impl.FtpServerContext
    public void dispose() {
        this.listeners.clear();
        this.ftpletContainer.getFtplets().clear();
        if (this.threadPoolExecutor != null) {
            this.LOG.debug("Shutting down the thread pool executor");
            this.threadPoolExecutor.shutdown();
            try {
                this.threadPoolExecutor.awaitTermination(5000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // org.apache.ftpserver.impl.FtpServerContext
    public CommandFactory getCommandFactory() {
        return this.commandFactory;
    }

    @Override // org.apache.ftpserver.impl.FtpServerContext
    public ConnectionConfig getConnectionConfig() {
        return this.connectionConfig;
    }

    @Override // org.apache.ftpserver.ftplet.FtpletContext
    public FileSystemFactory getFileSystemManager() {
        return this.fileSystemManager;
    }

    @Override // org.apache.ftpserver.ftplet.FtpletContext
    public FtpStatistics getFtpStatistics() {
        return this.statistics;
    }

    @Override // org.apache.ftpserver.ftplet.FtpletContext
    public Ftplet getFtplet(String str) {
        return this.ftpletContainer.getFtplet(str);
    }

    @Override // org.apache.ftpserver.impl.FtpServerContext
    public FtpletContainer getFtpletContainer() {
        return this.ftpletContainer;
    }

    @Override // org.apache.ftpserver.impl.FtpServerContext
    public Listener getListener(String str) {
        return this.listeners.get(str);
    }

    @Override // org.apache.ftpserver.impl.FtpServerContext
    public Map<String, Listener> getListeners() {
        return this.listeners;
    }

    @Override // org.apache.ftpserver.impl.FtpServerContext
    public MessageResource getMessageResource() {
        return this.messageResource;
    }

    @Override // org.apache.ftpserver.impl.FtpServerContext
    public synchronized ThreadPoolExecutor getThreadPoolExecutor() {
        try {
            if (this.threadPoolExecutor == null) {
                int maxThreads = this.connectionConfig.getMaxThreads();
                if (maxThreads < 1 && (maxThreads = this.connectionConfig.getMaxLogins()) <= 0) {
                    maxThreads = 16;
                }
                this.LOG.l("Intializing shared thread pool executor with max threads of {}", Integer.valueOf(maxThreads));
                this.threadPoolExecutor = new OrderedThreadPoolExecutor(maxThreads);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.threadPoolExecutor;
    }

    @Override // org.apache.ftpserver.ftplet.FtpletContext
    public UserManager getUserManager() {
        return this.userManager;
    }

    public Listener removeListener(String str) {
        return this.listeners.remove(str);
    }

    public void setCommandFactory(CommandFactory commandFactory) {
        this.commandFactory = commandFactory;
    }

    public void setConnectionConfig(ConnectionConfig connectionConfig) {
        this.connectionConfig = connectionConfig;
    }

    public void setFileSystemManager(FileSystemFactory fileSystemFactory) {
        this.fileSystemManager = fileSystemFactory;
    }

    public void setFtpStatistics(FtpStatistics ftpStatistics) {
        this.statistics = ftpStatistics;
    }

    public void setFtpletContainer(FtpletContainer ftpletContainer) {
        this.ftpletContainer = ftpletContainer;
    }

    public void setListener(String str, Listener listener) {
        this.listeners.put(str, listener);
    }

    public void setListeners(Map<String, Listener> map) {
        this.listeners = map;
    }

    public void setMessageResource(MessageResource messageResource) {
        this.messageResource = messageResource;
    }

    public void setUserManager(UserManager userManager) {
        this.userManager = userManager;
    }
}
