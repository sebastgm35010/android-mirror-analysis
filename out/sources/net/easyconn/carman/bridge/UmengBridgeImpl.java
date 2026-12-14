package net.easyconn.carman.bridge;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.common.stats.StatsUtils;
import net.easyconn.carman.i1;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public class UmengBridgeImpl implements UmengBridgeInterface {
    private static final String TAG = "UmengBridgeImpl";

    @NonNull
    private final Context mAppContext = net.easyconn.carman.common.base.x.a();
    private final AtomicBoolean initUmeng = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$init$0(Context context) {
        UMConfigure.init(context, Config.get().getUMengAppKey(), ChannelUtil.getBuildChannel(context), 1, null);
        MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.MANUAL);
        MobclickAgent.setCatchUncaughtExceptions(false);
        new MobclickAgentImp();
    }

    @Override // net.easyconn.carman.bridge.UmengBridgeInterface
    public void agree(Context context) {
        String uMengAppKey = Config.get().getUMengAppKey();
        String channelName = StatsUtils.getChannelName(context);
        L.d(TAG, "agree");
        UMConfigure.init(context, uMengAppKey, channelName, 1, "");
    }

    @Override // net.easyconn.carman.bridge.UmengBridgeInterface
    public void init(final Context context) {
        if (this.initUmeng.get()) {
            return;
        }
        this.initUmeng.set(true);
        L.d(TAG, "init");
        net.easyconn.carman.j.r(new Runnable() { // from class: net.easyconn.carman.bridge.w
            @Override // java.lang.Runnable
            public final void run() {
                UmengBridgeImpl.lambda$init$0(context);
            }
        });
    }

    @Override // net.easyconn.carman.bridge.UmengBridgeInterface
    public void preInit(Context context) {
        UMConfigure.setLogEnabled(false);
        UMConfigure.preInit(context, Config.get().getUMengAppKey(), StatsUtils.getChannelName(context));
        L.d(TAG, "preInit");
        if (SpUtil.getBoolean(context, "is_agree_privacy_umeng", false)) {
            agree(context);
        }
    }

    @Override // net.easyconn.carman.bridge.UmengBridgeInterface
    public void release() {
    }

    public static class MobclickAgentImp extends i1 {
        private final Context mAppContext = net.easyconn.carman.common.base.x.a();

        public MobclickAgentImp() {
            i1.mInstance = this;
        }

        @Override // net.easyconn.carman.i1
        protected void onActionImpl(@NonNull String str, String str2) throws JSONException {
            HashMap map = new HashMap();
            map.put(str2, str2);
            map.put("connect-channel", ChannelUtil.getLinkChannel(net.easyconn.carman.common.base.x.a()));
            if (!b0.f0()) {
                map.put("connect-channel-hz", ChannelUtil.getLinkChannel(net.easyconn.carman.common.base.x.a()));
            }
            L.d(UmengBridgeImpl.TAG, String.format("onAction() action:%s, map:%s", str, map));
            if (str2 == null || str2.length() <= 0) {
                MobclickAgent.onEvent(this.mAppContext, str);
            } else {
                MobclickAgent.onEvent(this.mAppContext, str, str2);
            }
        }

        @Override // net.easyconn.carman.i1
        public void onDestroy() {
        }

        @Override // net.easyconn.carman.i1
        public void onKillProcessImpl(Context context) {
            MobclickAgent.onKillProcess(context);
        }

        @Override // net.easyconn.carman.i1
        protected void onPageEndImp(String str) {
            L.d(AnalyticsConstants.LOG_TAG, " onPageEnd --->> " + str);
            MobclickAgent.onPageEnd(str);
        }

        @Override // net.easyconn.carman.i1
        protected void onPageStartImp(String str) {
            L.d(AnalyticsConstants.LOG_TAG, " onPageStart --->> " + str);
            MobclickAgent.onPageStart(str);
        }

        @Override // net.easyconn.carman.i1
        protected void onPauseImp(Activity activity) throws JSONException {
            L.d(AnalyticsConstants.LOG_TAG, " onPause --->> " + activity);
            MobclickAgent.onPause(activity);
        }

        @Override // net.easyconn.carman.i1
        protected void onProfileSignInImp(String str, String str2) throws JSONException {
            MobclickAgent.onProfileSignIn(str, str2);
        }

        @Override // net.easyconn.carman.i1
        protected void onProfileSignOffImp() throws JSONException {
            MobclickAgent.onProfileSignOff();
        }

        @Override // net.easyconn.carman.i1
        protected void onResumeImp(Activity activity) throws JSONException {
            L.d(AnalyticsConstants.LOG_TAG, " onResume --->> " + activity);
            MobclickAgent.onResume(activity);
        }

        @Override // net.easyconn.carman.i1
        protected void onActionImpl(@NonNull String str, String str2, String str3) throws JSONException {
            HashMap map = new HashMap();
            map.put(str2, str3);
            map.put("connect-channel", ChannelUtil.getLinkChannel(net.easyconn.carman.common.base.x.a()));
            if (!b0.f0()) {
                map.put("connect-channel-hz", ChannelUtil.getLinkChannel(net.easyconn.carman.common.base.x.a()));
            }
            L.d(UmengBridgeImpl.TAG, String.format("onAction() action:%s, map:%s", str, map));
            MobclickAgent.onEventValue(this.mAppContext, str, map, 1);
        }

        @Override // net.easyconn.carman.i1
        protected void onActionImpl(@NonNull String str, Map<String, String> map, int i7) throws JSONException {
            map.put("connect-channel", ChannelUtil.getLinkChannel(net.easyconn.carman.common.base.x.a()));
            if (!b0.f0()) {
                map.put("connect-channel-hz", ChannelUtil.getLinkChannel(net.easyconn.carman.common.base.x.a()));
            }
            L.d(UmengBridgeImpl.TAG, String.format("onAction() action:%s, map:%s", str, map));
            MobclickAgent.onEventValue(this.mAppContext, str, map, i7);
        }
    }
}
