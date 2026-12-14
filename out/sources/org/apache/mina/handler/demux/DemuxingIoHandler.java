package org.apache.mina.handler.demux;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.mina.core.service.IoHandlerAdapter;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.session.UnknownMessageTypeException;
import org.apache.mina.util.IdentityHashSet;

/* JADX INFO: loaded from: classes8.dex */
public class DemuxingIoHandler extends IoHandlerAdapter {
    private final Map<Class<?>, MessageHandler<?>> receivedMessageHandlerCache = new ConcurrentHashMap();
    private final Map<Class<?>, MessageHandler<?>> receivedMessageHandlers = new ConcurrentHashMap();
    private final Map<Class<?>, MessageHandler<?>> sentMessageHandlerCache = new ConcurrentHashMap();
    private final Map<Class<?>, MessageHandler<?>> sentMessageHandlers = new ConcurrentHashMap();
    private final Map<Class<?>, ExceptionHandler<?>> exceptionHandlerCache = new ConcurrentHashMap();
    private final Map<Class<?>, ExceptionHandler<?>> exceptionHandlers = new ConcurrentHashMap();

    private Object findHandler(Map<Class<?>, ?> map, Map map2, Class<?> cls, Set<Class<?>> set) {
        Class<? super Object> superclass;
        if (set != null && set.contains(cls)) {
            return null;
        }
        Object obj = map2.get(cls);
        if (obj != null) {
            return obj;
        }
        Object objFindHandler = map.get(cls);
        if (objFindHandler == null) {
            if (set == null) {
                set = new IdentityHashSet<>();
            }
            set.add(cls);
            for (Class<?> cls2 : cls.getInterfaces()) {
                objFindHandler = findHandler(map, map2, cls2, set);
                if (objFindHandler != null) {
                    break;
                }
            }
        }
        if (objFindHandler == null && (superclass = cls.getSuperclass()) != null) {
            objFindHandler = findHandler(map, map2, superclass, null);
        }
        if (objFindHandler != null) {
            map2.put(cls, objFindHandler);
        }
        return objFindHandler;
    }

    public <E extends Throwable> ExceptionHandler<? super E> addExceptionHandler(Class<E> cls, ExceptionHandler<? super E> exceptionHandler) {
        this.exceptionHandlerCache.clear();
        return (ExceptionHandler) this.exceptionHandlers.put(cls, exceptionHandler);
    }

    public <E> MessageHandler<? super E> addReceivedMessageHandler(Class<E> cls, MessageHandler<? super E> messageHandler) {
        this.receivedMessageHandlerCache.clear();
        return (MessageHandler) this.receivedMessageHandlers.put(cls, messageHandler);
    }

    public <E> MessageHandler<? super E> addSentMessageHandler(Class<E> cls, MessageHandler<? super E> messageHandler) {
        this.sentMessageHandlerCache.clear();
        return (MessageHandler) this.sentMessageHandlers.put(cls, messageHandler);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.mina.core.service.IoHandlerAdapter, org.apache.mina.core.service.IoHandler
    public void exceptionCaught(IoSession ioSession, Throwable th) throws Exception {
        ExceptionHandler<Throwable> exceptionHandlerFindExceptionHandler = findExceptionHandler(th.getClass());
        if (exceptionHandlerFindExceptionHandler != null) {
            exceptionHandlerFindExceptionHandler.exceptionCaught(ioSession, th);
            return;
        }
        throw new UnknownMessageTypeException("No handler found for exception type: " + th.getClass().getSimpleName());
    }

    protected ExceptionHandler<Throwable> findExceptionHandler(Class<? extends Throwable> cls) {
        return findExceptionHandler(cls, null);
    }

    protected MessageHandler<Object> findReceivedMessageHandler(Class<?> cls) {
        return findReceivedMessageHandler(cls, null);
    }

    protected MessageHandler<Object> findSentMessageHandler(Class<?> cls) {
        return findSentMessageHandler(cls, null);
    }

    public Map<Class<?>, ExceptionHandler<?>> getExceptionHandlerMap() {
        return Collections.unmodifiableMap(this.exceptionHandlers);
    }

    public <E> MessageHandler<? super E> getMessageHandler(Class<E> cls) {
        return (MessageHandler) this.receivedMessageHandlers.get(cls);
    }

    public Map<Class<?>, MessageHandler<?>> getReceivedMessageHandlerMap() {
        return Collections.unmodifiableMap(this.receivedMessageHandlers);
    }

    public Map<Class<?>, MessageHandler<?>> getSentMessageHandlerMap() {
        return Collections.unmodifiableMap(this.sentMessageHandlers);
    }

    @Override // org.apache.mina.core.service.IoHandlerAdapter, org.apache.mina.core.service.IoHandler
    public void messageReceived(IoSession ioSession, Object obj) throws Exception {
        MessageHandler<Object> messageHandlerFindReceivedMessageHandler = findReceivedMessageHandler(obj.getClass());
        if (messageHandlerFindReceivedMessageHandler != null) {
            messageHandlerFindReceivedMessageHandler.handleMessage(ioSession, obj);
            return;
        }
        throw new UnknownMessageTypeException("No message handler found for message type: " + obj.getClass().getSimpleName());
    }

    @Override // org.apache.mina.core.service.IoHandlerAdapter, org.apache.mina.core.service.IoHandler
    public void messageSent(IoSession ioSession, Object obj) throws Exception {
        MessageHandler<Object> messageHandlerFindSentMessageHandler = findSentMessageHandler(obj.getClass());
        if (messageHandlerFindSentMessageHandler != null) {
            messageHandlerFindSentMessageHandler.handleMessage(ioSession, obj);
            return;
        }
        throw new UnknownMessageTypeException("No handler found for message type: " + obj.getClass().getSimpleName());
    }

    public <E extends Throwable> ExceptionHandler<? super E> removeExceptionHandler(Class<E> cls) {
        this.exceptionHandlerCache.clear();
        return (ExceptionHandler) this.exceptionHandlers.remove(cls);
    }

    public <E> MessageHandler<? super E> removeReceivedMessageHandler(Class<E> cls) {
        this.receivedMessageHandlerCache.clear();
        return (MessageHandler) this.receivedMessageHandlers.remove(cls);
    }

    public <E> MessageHandler<? super E> removeSentMessageHandler(Class<E> cls) {
        this.sentMessageHandlerCache.clear();
        return (MessageHandler) this.sentMessageHandlers.remove(cls);
    }

    private ExceptionHandler<Throwable> findExceptionHandler(Class<?> cls, Set<Class<?>> set) {
        return (ExceptionHandler) findHandler(this.exceptionHandlers, this.exceptionHandlerCache, cls, set);
    }

    private MessageHandler<Object> findReceivedMessageHandler(Class<?> cls, Set<Class<?>> set) {
        return (MessageHandler) findHandler(this.receivedMessageHandlers, this.receivedMessageHandlerCache, cls, set);
    }

    private MessageHandler<Object> findSentMessageHandler(Class<?> cls, Set<Class<?>> set) {
        return (MessageHandler) findHandler(this.sentMessageHandlers, this.sentMessageHandlerCache, cls, set);
    }
}
