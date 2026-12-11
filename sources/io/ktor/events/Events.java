package io.ktor.events;

import io.ktor.util.collections.CopyOnWriteHashMap;
import io.ktor.util.internal.LockFreeLinkedListHead;
import io.ktor.util.internal.LockFreeLinkedListNode;
import p000.C2440ky;
import p000.dc0;
import p000.im4;
import p000.n91;
import p000.nz1;
import p000.on0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Events {
    private final CopyOnWriteHashMap<EventDefinition<?>, LockFreeLinkedListHead> handlers = new CopyOnWriteHashMap<>();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class HandlerRegistration extends LockFreeLinkedListNode implements on0 {
        private final n91 handler;

        public HandlerRegistration(n91 n91Var) {
            n91Var.getClass();
            this.handler = n91Var;
        }

        @Override // p000.on0
        public void dispose() {
            remove();
        }

        public final n91 getHandler() {
            return this.handler;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LockFreeLinkedListHead subscribe$lambda$0(EventDefinition eventDefinition) {
        eventDefinition.getClass();
        return new LockFreeLinkedListHead();
    }

    public final <T> void raise(EventDefinition<T> eventDefinition, T t) {
        eventDefinition.getClass();
        LockFreeLinkedListHead lockFreeLinkedListHead = this.handlers.get(eventDefinition);
        Throwable th = null;
        if (lockFreeLinkedListHead != null) {
            Object next = lockFreeLinkedListHead.getNext();
            next.getClass();
            for (LockFreeLinkedListNode nextNode = (LockFreeLinkedListNode) next; !nz1.m7903b(nextNode, lockFreeLinkedListHead); nextNode = nextNode.getNextNode()) {
                if (nextNode instanceof HandlerRegistration) {
                    try {
                        n91 handler = ((HandlerRegistration) nextNode).getHandler();
                        handler.getClass();
                        im4.m4988g(1, handler);
                        handler.invoke(t);
                    } catch (Throwable th2) {
                        if (th != null) {
                            dc0.m2966G(th, th2);
                        } else {
                            th = th2;
                        }
                    }
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public final <T> on0 subscribe(EventDefinition<T> eventDefinition, n91 n91Var) {
        eventDefinition.getClass();
        n91Var.getClass();
        HandlerRegistration handlerRegistration = new HandlerRegistration(n91Var);
        this.handlers.computeIfAbsent(eventDefinition, new C2440ky(21)).addLast(handlerRegistration);
        return handlerRegistration;
    }

    public final <T> void unsubscribe(EventDefinition<T> eventDefinition, n91 n91Var) {
        eventDefinition.getClass();
        n91Var.getClass();
        LockFreeLinkedListHead lockFreeLinkedListHead = this.handlers.get(eventDefinition);
        if (lockFreeLinkedListHead != null) {
            Object next = lockFreeLinkedListHead.getNext();
            next.getClass();
            for (LockFreeLinkedListNode nextNode = (LockFreeLinkedListNode) next; !nz1.m7903b(nextNode, lockFreeLinkedListHead); nextNode = nextNode.getNextNode()) {
                if (nextNode instanceof HandlerRegistration) {
                    HandlerRegistration handlerRegistration = (HandlerRegistration) nextNode;
                    if (nz1.m7903b(handlerRegistration.getHandler(), n91Var)) {
                        handlerRegistration.remove();
                    }
                }
            }
        }
    }
}
