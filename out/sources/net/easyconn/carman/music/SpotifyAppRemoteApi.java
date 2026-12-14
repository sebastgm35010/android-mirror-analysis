package net.easyconn.carman.music;

import com.spotify.android.appremote.api.SpotifyAppRemote;
import com.spotify.protocol.client.CallResult;
import com.spotify.protocol.client.ErrorCallback;
import com.spotify.protocol.types.ListItem;
import com.spotify.protocol.types.ListItems;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class SpotifyAppRemoteApi {
    private static final String TAG = "SpotifyAppRemoteApi";
    private static final int TIME_OUT = 15000;

    public interface ResultCallback<Result> {
        void onError(Throwable th);

        void onResult(Result result);

        void onTimeout();
    }

    private static class SpotifyAppRemoteApiHolder {
        private static final SpotifyAppRemoteApi INSTANCE = new SpotifyAppRemoteApi();

        private SpotifyAppRemoteApiHolder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class TimeOutRunnable<Result> implements Runnable {
        private final ResultCallback<Result> resultCallback;

        public TimeOutRunnable(ResultCallback<Result> resultCallback) {
            this.resultCallback = resultCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0() {
            L.d(SpotifyAppRemoteApi.TAG, "onTimeout:");
            ResultCallback<Result> resultCallback = this.resultCallback;
            if (resultCallback != null) {
                resultCallback.onTimeout();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.music.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56258b.lambda$run$0();
                }
            });
        }
    }

    public static SpotifyAppRemoteApi getInstance() {
        return SpotifyAppRemoteApiHolder.INSTANCE;
    }

    public void getChildrenOfItem(SpotifyAppRemote spotifyAppRemote, ListItem listItem, int i7, int i8, final ResultCallback<ListItems> resultCallback) {
        if (spotifyAppRemote == null || listItem == null) {
            L.e(TAG, "getChildrenOfItem SpotifyAppRemote is null or ListItem is null");
            if (resultCallback != null) {
                resultCallback.onError(new NullPointerException("SpotifyAppRemote is null or ListItem is null"));
                return;
            }
            return;
        }
        final TimeOutRunnable timeOutRunnable = new TimeOutRunnable(resultCallback);
        net.easyconn.carman.j.i().g(timeOutRunnable, 15000);
        L.d(TAG, "getChildrenOfItem item:" + listItem);
        spotifyAppRemote.getContentApi().getChildrenOfItem(listItem, i7, i8).setResultCallback(new CallResult.ResultCallback<ListItems>() { // from class: net.easyconn.carman.music.SpotifyAppRemoteApi.2
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public void onResult(ListItems listItems) {
                L.d(SpotifyAppRemoteApi.TAG, "getChildrenOfItem onResult:" + listItems);
                net.easyconn.carman.j.i().n(timeOutRunnable);
                ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onResult(listItems);
                }
            }
        }).setErrorCallback(new ErrorCallback() { // from class: net.easyconn.carman.music.SpotifyAppRemoteApi.1
            @Override // com.spotify.protocol.client.ErrorCallback
            public void onError(Throwable th) {
                L.d(SpotifyAppRemoteApi.TAG, "getChildrenOfItem onError:" + th.toString());
                net.easyconn.carman.j.i().n(timeOutRunnable);
                ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onError(th);
                }
            }
        });
    }

    public void getRecommendedContentItems(SpotifyAppRemote spotifyAppRemote, String str, final ResultCallback<ListItems> resultCallback) {
        if (spotifyAppRemote == null) {
            L.e(TAG, "getRecommendedContentItems SpotifyAppRemote is null");
            if (resultCallback != null) {
                resultCallback.onError(new NullPointerException("SpotifyAppRemote is null"));
                return;
            }
            return;
        }
        final TimeOutRunnable timeOutRunnable = new TimeOutRunnable(resultCallback);
        net.easyconn.carman.j.i().g(timeOutRunnable, 15000);
        L.d(TAG, "getRecommendedContentItems type:" + str);
        spotifyAppRemote.getContentApi().getRecommendedContentItems(str).setResultCallback(new CallResult.ResultCallback<ListItems>() { // from class: net.easyconn.carman.music.SpotifyAppRemoteApi.4
            @Override // com.spotify.protocol.client.CallResult.ResultCallback
            public void onResult(ListItems listItems) {
                L.d(SpotifyAppRemoteApi.TAG, "getRecommendedContentItems onResult:" + listItems);
                net.easyconn.carman.j.i().n(timeOutRunnable);
                ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onResult(listItems);
                }
            }
        }).setErrorCallback(new ErrorCallback() { // from class: net.easyconn.carman.music.SpotifyAppRemoteApi.3
            @Override // com.spotify.protocol.client.ErrorCallback
            public void onError(Throwable th) {
                L.d(SpotifyAppRemoteApi.TAG, "getRecommendedContentItems onError:" + th.toString());
                net.easyconn.carman.j.i().n(timeOutRunnable);
                ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onError(th);
                }
            }
        });
    }

    private SpotifyAppRemoteApi() {
    }
}
