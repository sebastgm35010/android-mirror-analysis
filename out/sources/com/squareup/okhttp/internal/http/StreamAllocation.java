package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.Address;
import com.squareup.okhttp.ConnectionPool;
import com.squareup.okhttp.internal.Internal;
import com.squareup.okhttp.internal.RouteDatabase;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.io.RealConnection;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.b0;
import okio.e0;

/* JADX INFO: loaded from: classes7.dex */
public final class StreamAllocation {
    public final Address address;
    private boolean canceled;
    private RealConnection connection;
    private final ConnectionPool connectionPool;
    private boolean released;
    private RouteSelector routeSelector;
    private HttpStream stream;

    public StreamAllocation(ConnectionPool connectionPool, Address address) {
        this.connectionPool = connectionPool;
        this.address = address;
    }

    private void connectionFailed(IOException iOException) {
        synchronized (this.connectionPool) {
            try {
                if (this.routeSelector != null) {
                    RealConnection realConnection = this.connection;
                    if (realConnection.streamCount == 0) {
                        this.routeSelector.connectFailed(realConnection.getRoute(), iOException);
                    } else {
                        this.routeSelector = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        connectionFailed();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    private void deallocate(boolean z6, boolean z7, boolean z8) {
        RealConnection realConnection;
        RealConnection realConnection2;
        synchronized (this.connectionPool) {
            realConnection = null;
            if (z8) {
                try {
                    this.stream = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z7) {
                this.released = true;
            }
            RealConnection realConnection3 = this.connection;
            if (realConnection3 != null) {
                if (z6) {
                    realConnection3.noNewStreams = true;
                }
                if (this.stream == null && (this.released || realConnection3.noNewStreams)) {
                    release(realConnection3);
                    RealConnection realConnection4 = this.connection;
                    if (realConnection4.streamCount > 0) {
                        this.routeSelector = null;
                    }
                    if (realConnection4.allocations.isEmpty()) {
                        this.connection.idleAtNanos = System.nanoTime();
                        if (Internal.instance.connectionBecameIdle(this.connectionPool, this.connection)) {
                            realConnection2 = this.connection;
                        } else {
                            realConnection2 = null;
                        }
                    } else {
                        realConnection2 = null;
                    }
                    this.connection = null;
                    realConnection = realConnection2;
                }
            }
        }
        if (realConnection != null) {
            Util.closeQuietly(realConnection.getSocket());
        }
    }

    private RealConnection findConnection(int i7, int i8, int i9, boolean z6) throws RouteException, IOException {
        synchronized (this.connectionPool) {
            try {
                if (this.released) {
                    throw new IllegalStateException("released");
                }
                if (this.stream != null) {
                    throw new IllegalStateException("stream != null");
                }
                if (this.canceled) {
                    throw new IOException("Canceled");
                }
                RealConnection realConnection = this.connection;
                if (realConnection != null && !realConnection.noNewStreams) {
                    return realConnection;
                }
                RealConnection realConnection2 = Internal.instance.get(this.connectionPool, this.address, this);
                if (realConnection2 != null) {
                    this.connection = realConnection2;
                    return realConnection2;
                }
                if (this.routeSelector == null) {
                    this.routeSelector = new RouteSelector(this.address, routeDatabase());
                }
                RealConnection realConnection3 = new RealConnection(this.routeSelector.next());
                acquire(realConnection3);
                synchronized (this.connectionPool) {
                    Internal.instance.put(this.connectionPool, realConnection3);
                    this.connection = realConnection3;
                    if (this.canceled) {
                        throw new IOException("Canceled");
                    }
                }
                realConnection3.connect(i7, i8, i9, this.address.getConnectionSpecs(), z6);
                routeDatabase().connected(realConnection3.getRoute());
                return realConnection3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private RealConnection findHealthyConnection(int i7, int i8, int i9, boolean z6, boolean z7) throws RouteException, IOException {
        while (true) {
            RealConnection realConnectionFindConnection = findConnection(i7, i8, i9, z6);
            synchronized (this.connectionPool) {
                try {
                    if (realConnectionFindConnection.streamCount == 0) {
                        return realConnectionFindConnection;
                    }
                    if (realConnectionFindConnection.isHealthy(z7)) {
                        return realConnectionFindConnection;
                    }
                    connectionFailed();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private boolean isRecoverable(IOException iOException) {
        return ((iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) ? false : true;
    }

    private RouteDatabase routeDatabase() {
        return Internal.instance.routeDatabase(this.connectionPool);
    }

    public void acquire(RealConnection realConnection) {
        realConnection.allocations.add(new WeakReference(this));
    }

    public void cancel() {
        HttpStream httpStream;
        RealConnection realConnection;
        synchronized (this.connectionPool) {
            this.canceled = true;
            httpStream = this.stream;
            realConnection = this.connection;
        }
        if (httpStream != null) {
            httpStream.cancel();
        } else if (realConnection != null) {
            realConnection.cancel();
        }
    }

    public synchronized RealConnection connection() {
        return this.connection;
    }

    public HttpStream newStream(int i7, int i8, int i9, boolean z6, boolean z7) throws RouteException, IOException {
        HttpStream http1xStream;
        try {
            RealConnection realConnectionFindHealthyConnection = findHealthyConnection(i7, i8, i9, z6, z7);
            if (realConnectionFindHealthyConnection.framedConnection != null) {
                http1xStream = new Http2xStream(this, realConnectionFindHealthyConnection.framedConnection);
            } else {
                realConnectionFindHealthyConnection.getSocket().setSoTimeout(i8);
                e0 e0VarTimeout = realConnectionFindHealthyConnection.source.timeout();
                long j7 = i8;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                e0VarTimeout.timeout(j7, timeUnit);
                realConnectionFindHealthyConnection.sink.timeout().timeout(i9, timeUnit);
                http1xStream = new Http1xStream(this, realConnectionFindHealthyConnection.source, realConnectionFindHealthyConnection.sink);
            }
            synchronized (this.connectionPool) {
                realConnectionFindHealthyConnection.streamCount++;
                this.stream = http1xStream;
            }
            return http1xStream;
        } catch (IOException e7) {
            throw new RouteException(e7);
        }
    }

    public void noNewStreams() {
        deallocate(true, false, false);
    }

    public boolean recover(RouteException routeException) {
        if (this.connection != null) {
            connectionFailed(routeException.getLastConnectException());
        }
        RouteSelector routeSelector = this.routeSelector;
        return (routeSelector == null || routeSelector.hasNext()) && isRecoverable(routeException);
    }

    public void release() {
        deallocate(false, true, false);
    }

    public HttpStream stream() {
        HttpStream httpStream;
        synchronized (this.connectionPool) {
            httpStream = this.stream;
        }
        return httpStream;
    }

    public void streamFinished(HttpStream httpStream) {
        synchronized (this.connectionPool) {
            if (httpStream != null) {
                if (httpStream == this.stream) {
                }
            }
            throw new IllegalStateException("expected " + this.stream + " but was " + httpStream);
        }
        deallocate(false, false, true);
    }

    public String toString() {
        return this.address.toString();
    }

    private void release(RealConnection realConnection) {
        int size = realConnection.allocations.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (realConnection.allocations.get(i7).get() == this) {
                realConnection.allocations.remove(i7);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private boolean isRecoverable(RouteException routeException) {
        IOException lastConnectException = routeException.getLastConnectException();
        if (lastConnectException instanceof ProtocolException) {
            return false;
        }
        if (lastConnectException instanceof InterruptedIOException) {
            return lastConnectException instanceof SocketTimeoutException;
        }
        return (((lastConnectException instanceof SSLHandshakeException) && (lastConnectException.getCause() instanceof CertificateException)) || (lastConnectException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    public boolean recover(IOException iOException, b0 b0Var) {
        RealConnection realConnection = this.connection;
        if (realConnection != null) {
            int i7 = realConnection.streamCount;
            connectionFailed(iOException);
            if (i7 == 1) {
                return false;
            }
        }
        boolean z6 = b0Var == null || (b0Var instanceof RetryableSink);
        RouteSelector routeSelector = this.routeSelector;
        return (routeSelector == null || routeSelector.hasNext()) && isRecoverable(iOException) && z6;
    }

    public void connectionFailed() {
        deallocate(true, false, true);
    }
}
