package top.canyie.cloudpine.callback;

import java.lang.reflect.Member;
import top.canyie.cloudpine.Pine;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MethodHook {

    public class Unhook {
        private final Pine.HookRecord hookRecord;

        public Unhook(Pine.HookRecord hookRecord) {
            this.hookRecord = hookRecord;
        }

        public MethodHook getCallback() {
            return MethodHook.this;
        }

        public Member getTarget() {
            return this.hookRecord.target;
        }

        public void unhook() {
            Pine.getHookHandler().handleUnhook(this.hookRecord, MethodHook.this);
        }
    }

    public abstract void afterCall(Pine.CallFrame callFrame);

    public abstract void beforeCall(Pine.CallFrame callFrame);
}
