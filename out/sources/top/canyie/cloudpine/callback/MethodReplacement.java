package top.canyie.cloudpine.callback;

import top.canyie.cloudpine.Pine;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MethodReplacement extends MethodHook {
    public static final MethodReplacement DO_NOTHING = new MethodReplacement() { // from class: top.canyie.cloudpine.callback.MethodReplacement.1
        @Override // top.canyie.cloudpine.callback.MethodReplacement
        protected Object replaceCall(Pine.CallFrame callFrame) {
            return null;
        }
    };

    public static MethodReplacement returnConstant(final Object obj) {
        return new MethodReplacement() { // from class: top.canyie.cloudpine.callback.MethodReplacement.2
            @Override // top.canyie.cloudpine.callback.MethodReplacement
            protected Object replaceCall(Pine.CallFrame callFrame) {
                return obj;
            }
        };
    }

    @Override // top.canyie.cloudpine.callback.MethodHook
    public final void afterCall(Pine.CallFrame callFrame) {
    }

    @Override // top.canyie.cloudpine.callback.MethodHook
    public final void beforeCall(Pine.CallFrame callFrame) {
        try {
            callFrame.setResult(replaceCall(callFrame));
        } catch (Throwable th) {
            callFrame.setThrowable(th);
        }
    }

    protected abstract Object replaceCall(Pine.CallFrame callFrame);
}
