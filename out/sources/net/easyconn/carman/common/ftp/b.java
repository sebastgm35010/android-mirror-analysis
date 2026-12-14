package net.easyconn.carman.common.ftp;

import android.os.Handler;
import android.os.HandlerThread;
import com.spotify.android.appremote.api.ContentApi;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Singleton;
import org.apache.ftpserver.DataConnectionConfiguration;
import org.apache.ftpserver.DataConnectionConfigurationFactory;
import org.apache.ftpserver.FtpServer;
import org.apache.ftpserver.FtpServerConfigurationException;
import org.apache.ftpserver.FtpServerFactory;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.DefaultFtpHandler;
import org.apache.ftpserver.impl.FtpHandler;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.ipfilter.MinaSessionFilter;
import org.apache.ftpserver.ipfilter.SessionFilter;
import org.apache.ftpserver.listener.Listener;
import org.apache.ftpserver.listener.ListenerFactory;
import org.apache.ftpserver.listener.nio.AbstractListener;
import org.apache.ftpserver.listener.nio.FtpHandlerAdapter;
import org.apache.ftpserver.listener.nio.FtpLoggingFilter;
import org.apache.ftpserver.listener.nio.FtpServerProtocolCodecFactory;
import org.apache.ftpserver.listener.nio.NioListener;
import org.apache.ftpserver.ssl.ClientAuth;
import org.apache.ftpserver.ssl.SslConfiguration;
import org.apache.ftpserver.usermanager.impl.BaseUser;
import org.apache.ftpserver.usermanager.impl.TransferRatePermission;
import org.apache.ftpserver.usermanager.impl.WritePermission;
import org.apache.mina.core.session.IdleStatus;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolCodecFilter;
import org.apache.mina.filter.executor.ExecutorFilter;
import org.apache.mina.filter.logging.MdcInjectionFilter;
import org.apache.mina.filter.ssl.SslFilter;
import org.apache.mina.transport.socket.SocketAcceptor;
import org.apache.mina.transport.socket.nio.NioSocketAcceptor;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Singleton f54924i = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f54925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FtpServer f54926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Listener f54927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f54928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HandlerThread f54932h;

    class a extends Singleton {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // net.easyconn.carman.utils.Singleton
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            return new b(null);
        }
    }

    /* JADX INFO: renamed from: net.easyconn.carman.common.ftp.b$b, reason: collision with other inner class name */
    public interface InterfaceC0282b {
        void a(String str);

        void b();
    }

    public class c extends DefaultFtpHandler {
        public c() {
        }

        @Override // org.apache.ftpserver.impl.DefaultFtpHandler, org.apache.ftpserver.impl.FtpHandler
        public void messageReceived(FtpIoSession ftpIoSession, FtpRequest ftpRequest) throws Exception {
            if (ftpRequest == null || !"RETR".equalsIgnoreCase(ftpRequest.getCommand())) {
                L.d("FtpManager", "request:" + ftpRequest);
            } else {
                L.d("FtpManager", "request:" + ftpRequest.getArgument());
            }
            super.messageReceived(ftpIoSession, ftpRequest);
        }
    }

    public class d extends AbstractListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i6.a f54934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SocketAcceptor f54935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InetSocketAddress f54936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f54937d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private FtpHandler f54938e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private FtpServerContext f54939f;

        public d(String str, int i7, boolean z6, SslConfiguration sslConfiguration, DataConnectionConfiguration dataConnectionConfiguration, int i8, SessionFilter sessionFilter) {
            super(str, i7, z6, sslConfiguration, dataConnectionConfiguration, i8, sessionFilter);
            this.f54934a = i6.b.i(NioListener.class);
            this.f54937d = false;
            this.f54938e = b.this.new c();
        }

        private void updatePort() {
            setPort(this.f54935b.getLocalAddress().getPort());
        }

        @Override // org.apache.ftpserver.listener.Listener
        public synchronized Set getActiveSessions() {
            HashSet hashSet;
            Map<Long, IoSession> managedSessions = this.f54935b.getManagedSessions();
            hashSet = new HashSet();
            Iterator<IoSession> it = managedSessions.values().iterator();
            while (it.hasNext()) {
                hashSet.add(new FtpIoSession(it.next(), this.f54939f));
            }
            return hashSet;
        }

        @Override // org.apache.ftpserver.listener.Listener
        public boolean isStopped() {
            return this.f54935b == null;
        }

        @Override // org.apache.ftpserver.listener.Listener
        public boolean isSuspended() {
            return this.f54937d;
        }

        @Override // org.apache.ftpserver.listener.Listener
        public synchronized void resume() {
            if (this.f54935b != null && this.f54937d) {
                try {
                    this.f54934a.debug("Resuming listener");
                    this.f54935b.bind(this.f54936c);
                    this.f54934a.debug("Listener resumed");
                    updatePort();
                    this.f54937d = false;
                } catch (IOException e7) {
                    this.f54934a.error("Failed to resume listener", e7);
                }
            }
        }

        @Override // org.apache.ftpserver.listener.Listener
        public synchronized void start(FtpServerContext ftpServerContext) {
            try {
                if (!isStopped()) {
                    throw new IllegalStateException("Listener already started");
                }
                try {
                    this.f54939f = ftpServerContext;
                    this.f54935b = new NioSocketAcceptor(Runtime.getRuntime().availableProcessors());
                    if (getServerAddress() != null) {
                        this.f54936c = new InetSocketAddress(getServerAddress(), getPort());
                    } else {
                        this.f54936c = new InetSocketAddress(getPort());
                    }
                    this.f54935b.setReuseAddress(true);
                    this.f54935b.getSessionConfig().setReadBufferSize(2048);
                    this.f54935b.getSessionConfig().setIdleTime(IdleStatus.BOTH_IDLE, getIdleTimeout());
                    this.f54935b.getSessionConfig().setReceiveBufferSize(512);
                    MdcInjectionFilter mdcInjectionFilter = new MdcInjectionFilter();
                    this.f54935b.getFilterChain().addLast("mdcFilter", mdcInjectionFilter);
                    SessionFilter sessionFilter = getSessionFilter();
                    if (sessionFilter != null) {
                        this.f54935b.getFilterChain().addLast("sessionFilter", new MinaSessionFilter(sessionFilter));
                    }
                    this.f54935b.getFilterChain().addLast("threadPool", new ExecutorFilter(ftpServerContext.getThreadPoolExecutor()));
                    this.f54935b.getFilterChain().addLast("codec", new ProtocolCodecFilter(new FtpServerProtocolCodecFactory()));
                    this.f54935b.getFilterChain().addLast("mdcFilter2", mdcInjectionFilter);
                    this.f54935b.getFilterChain().addLast("logger", new FtpLoggingFilter());
                    if (isImplicitSsl()) {
                        SslConfiguration sslConfiguration = getSslConfiguration();
                        try {
                            SslFilter sslFilter = new SslFilter(sslConfiguration.getSSLContext());
                            if (sslConfiguration.getClientAuth() == ClientAuth.NEED) {
                                sslFilter.setNeedClientAuth(true);
                            } else if (sslConfiguration.getClientAuth() == ClientAuth.WANT) {
                                sslFilter.setWantClientAuth(true);
                            }
                            if (sslConfiguration.getEnabledCipherSuites() != null) {
                                sslFilter.setEnabledCipherSuites(sslConfiguration.getEnabledCipherSuites());
                            }
                            this.f54935b.getFilterChain().addFirst("sslFilter", sslFilter);
                        } catch (GeneralSecurityException unused) {
                            throw new FtpServerConfigurationException("SSL could not be initialized, check configuration");
                        }
                    }
                    this.f54938e.init(ftpServerContext, this);
                    this.f54935b.setHandler(new FtpHandlerAdapter(ftpServerContext, this.f54938e));
                    try {
                        this.f54935b.bind(this.f54936c);
                        updatePort();
                    } catch (IOException e7) {
                        throw new FtpServerConfigurationException("Failed to bind to address " + this.f54936c + ", check configuration", e7);
                    }
                } catch (RuntimeException e8) {
                    stop();
                    throw e8;
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // org.apache.ftpserver.listener.Listener
        public synchronized void stop() {
            try {
                SocketAcceptor socketAcceptor = this.f54935b;
                if (socketAcceptor != null) {
                    socketAcceptor.unbind();
                    this.f54935b.dispose();
                    this.f54935b = null;
                }
                this.f54939f = null;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // org.apache.ftpserver.listener.Listener
        public synchronized void suspend() {
            if (this.f54935b != null && !this.f54937d) {
                this.f54934a.debug("Suspending listener");
                this.f54935b.unbind();
                this.f54937d = true;
                this.f54934a.debug("Listener suspended");
            }
        }
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    private Listener b(DataConnectionConfiguration dataConnectionConfiguration) {
        try {
            InetAddress.getByName(this.f54928d);
            return new d(this.f54928d, this.f54929e, false, null, dataConnectionConfiguration, this.f54931g, null);
        } catch (UnknownHostException e7) {
            throw new FtpServerConfigurationException("Unknown host", e7);
        }
    }

    public static b c() {
        return (b) f54924i.get();
    }

    private void d() {
        HandlerThread handlerThread = new HandlerThread("ftp-server");
        this.f54932h = handlerThread;
        handlerThread.start();
        this.f54925a = new Handler(this.f54932h.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(int i7, int i8, String str, String str2, InterfaceC0282b interfaceC0282b) {
        try {
            this.f54929e = i7;
            this.f54930f = i8;
            FtpServerFactory ftpServerFactory = new FtpServerFactory();
            ListenerFactory listenerFactory = new ListenerFactory();
            listenerFactory.setServerAddress("0.0.0.0");
            listenerFactory.setPort(this.f54929e);
            DataConnectionConfigurationFactory dataConnectionConfigurationFactory = new DataConnectionConfigurationFactory();
            dataConnectionConfigurationFactory.setActiveEnabled(false);
            dataConnectionConfigurationFactory.setPassiveIpCheck(true);
            dataConnectionConfigurationFactory.setPassiveExternalAddress("0.0.0.0");
            dataConnectionConfigurationFactory.setPassivePorts("" + this.f54930f);
            Listener listenerB = b(dataConnectionConfigurationFactory.createDataConnectionConfiguration());
            this.f54927c = listenerB;
            ftpServerFactory.addListener(ContentApi.ContentType.DEFAULT, listenerB);
            String absolutePath = FileStorageManager.getOtaDir().getAbsolutePath();
            L.d("FtpManager", "HomeDirectory: " + absolutePath);
            BaseUser baseUser = new BaseUser();
            baseUser.setHomeDirectory(absolutePath);
            baseUser.setName(str);
            baseUser.setPassword(str2);
            baseUser.setEnabled(true);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new WritePermission());
            arrayList.add(new TransferRatePermission(1024000, 1024000));
            baseUser.setAuthorities(arrayList);
            ftpServerFactory.getUserManager().save(baseUser);
            FtpServer ftpServerCreateServer = ftpServerFactory.createServer();
            this.f54926b = ftpServerCreateServer;
            ftpServerCreateServer.start();
            if (this.f54926b.isStopped() || interfaceC0282b == null) {
                return;
            }
            interfaceC0282b.b();
        } catch (Throwable th) {
            L.e("FtpManager", th);
            if (interfaceC0282b != null) {
                interfaceC0282b.a(th.getMessage());
            }
        }
    }

    public synchronized void f(final int i7, final int i8, final String str, final String str2, final InterfaceC0282b interfaceC0282b) {
        g();
        this.f54925a.post(new Runnable() { // from class: net.easyconn.carman.common.ftp.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f54918b.e(i8, i7, str, str2, interfaceC0282b);
            }
        });
    }

    public synchronized void g() {
        try {
            FtpServer ftpServer = this.f54926b;
            if (ftpServer != null) {
                if (!ftpServer.isStopped()) {
                    this.f54926b.stop();
                }
                this.f54926b = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private b() {
        this.f54928d = "0.0.0.0";
        this.f54929e = 11031;
        this.f54930f = 11032;
        this.f54931g = 300;
        d();
    }
}
