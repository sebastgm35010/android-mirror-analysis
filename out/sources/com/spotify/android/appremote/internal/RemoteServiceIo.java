package com.spotify.android.appremote.internal;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.spotify.android.appremote.api.error.SpotifyConnectionTerminatedException;
import com.spotify.android.appremote.api.error.SpotifyDisconnectedException;
import com.spotify.android.appremote.api.error.SpotifyRemoteServiceException;
import com.spotify.protocol.client.AppProtocolIo;
import com.spotify.protocol.client.Debug;
import com.spotify.protocol.client.OnConnectionTerminatedListener;
import com.spotify.protocol.client.PendingResult;
import com.spotify.protocol.error.SpotifyAppRemoteException;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public class RemoteServiceIo implements RemoteService {
    private static final int HANDSHAKE = 1;
    private static final int MESSAGE = 2;
    private static final String MESSAGE_BODY_KEY = "MESSAGE_BODY";
    private final Context mContext;
    private AppProtocolIo.DataInput mDataInput;
    private OnConnectionTerminatedListener mOnConnectionTerminatedListener;
    private Messenger mOutgoingMessenger;
    private PendingServiceConnectionResult mPendingServiceConnectionResult;
    private final String mSpotifyPackageName;
    private final Messenger mIncomingMessenger = new Messenger(new IncomingHandler(this));
    private State mState = State.DISCONNECTED;

    private static class IncomingHandler extends Handler {
        private final WeakReference<RemoteServiceIo> mContext;

        public IncomingHandler(RemoteServiceIo remoteServiceIo) {
            this.mContext = new WeakReference<>(remoteServiceIo);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            RemoteServiceIo remoteServiceIo = this.mContext.get();
            if (remoteServiceIo != null) {
                remoteServiceIo.handleMessage(message);
            }
        }
    }

    private enum State {
        DISCONNECTED,
        CONNECTING,
        CONNECTED,
        TERMINATED
    }

    public RemoteServiceIo(String str, Context context) {
        this.mSpotifyPackageName = str;
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessage(Message message) {
        int i7 = message.what;
        if (i7 != 1) {
            if (i7 != 2) {
                Debug.e("Unknown message: %d", Integer.valueOf(i7));
                return;
            }
            byte[] byteArray = message.getData().getByteArray(MESSAGE_BODY_KEY);
            Debug.d("Message from Spotify: %s", new String(byteArray, Charset.forName("UTF-8")));
            this.mDataInput.onData(byteArray, byteArray.length);
            return;
        }
        Messenger messenger = message.replyTo;
        if (messenger == null) {
            this.mPendingServiceConnectionResult.deliverFailure(new SpotifyAppRemoteException("Can't connect to Spotify service"));
        } else {
            this.mOutgoingMessenger = messenger;
            this.mPendingServiceConnectionResult.deliverSuccess();
        }
    }

    @Override // com.spotify.protocol.client.AppProtocolIo
    public PendingResult<Void> connect() {
        Debug.d("Start remote client", new Object[0]);
        this.mPendingServiceConnectionResult = new PendingServiceConnectionResult();
        try {
            if (SpotifyServiceBinder.bindService(this.mContext, this, this.mSpotifyPackageName).booleanValue()) {
                Debug.d("Connecting to Spotify service", new Object[0]);
                this.mState = State.CONNECTING;
                return this.mPendingServiceConnectionResult;
            }
            throw new IllegalStateException("Can't connect to Spotify service with package " + this.mSpotifyPackageName);
        } catch (Exception e7) {
            Debug.e("Can't connect to Spotify service", new Object[0]);
            this.mPendingServiceConnectionResult.deliverFailure(new SpotifyRemoteServiceException("Unable to connect to Spotify service", e7));
            return this.mPendingServiceConnectionResult;
        }
    }

    @Override // com.spotify.protocol.client.AppProtocolIo
    public void disconnect() {
        Debug.d("Stop remote client", new Object[0]);
        try {
            this.mContext.getApplicationContext().unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.mState = State.TERMINATED;
        this.mOutgoingMessenger = null;
    }

    @Override // com.spotify.protocol.client.AppProtocolIo
    public boolean isConnected() {
        return this.mState == State.CONNECTED;
    }

    @Override // com.spotify.protocol.client.AppProtocolIo
    public boolean isConnecting() {
        return this.mState == State.CONNECTING;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Debug.d("Spotify service connected", new Object[0]);
        Messenger messenger = new Messenger(iBinder);
        Message messageObtain = Message.obtain();
        messageObtain.replyTo = this.mIncomingMessenger;
        try {
            messenger.send(messageObtain);
        } catch (RemoteException unused) {
            Debug.e("Could not send message to Spotify", new Object[0]);
        }
        this.mState = State.CONNECTED;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Debug.e("Spotify service disconnected", new Object[0]);
        this.mOutgoingMessenger = null;
        this.mState = State.TERMINATED;
        OnConnectionTerminatedListener onConnectionTerminatedListener = this.mOnConnectionTerminatedListener;
        if (onConnectionTerminatedListener != null) {
            onConnectionTerminatedListener.onConnectionTerminated();
        }
    }

    @Override // com.spotify.protocol.client.AppProtocolIo
    public void setDataInput(AppProtocolIo.DataInput dataInput) {
        this.mDataInput = dataInput;
    }

    @Override // com.spotify.android.appremote.internal.RemoteService
    public void setOnConnectionTerminatedListener(OnConnectionTerminatedListener onConnectionTerminatedListener) {
        this.mOnConnectionTerminatedListener = onConnectionTerminatedListener;
    }

    @Override // com.spotify.protocol.client.AppProtocolIo
    public void writeData(byte[] bArr, int i7) throws SpotifyAppRemoteException {
        State state = this.mState;
        if (state == State.TERMINATED) {
            throw new SpotifyConnectionTerminatedException();
        }
        if (state == State.DISCONNECTED) {
            throw new SpotifyDisconnectedException();
        }
        if (this.mOutgoingMessenger == null) {
            Debug.e("No outgoing messenger", new Object[0]);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray(MESSAGE_BODY_KEY, bArr);
        Message messageObtain = Message.obtain();
        messageObtain.setData(bundle);
        try {
            this.mOutgoingMessenger.send(messageObtain);
        } catch (RemoteException e7) {
            Debug.e("Couldn't send message to Spotify App: %s", e7.getMessage());
        }
    }
}
