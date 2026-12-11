package io.ktor.events;

import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class EventsKt {
    public static final <T> void raiseCatching(Events events, EventDefinition<T> eventDefinition, T t, yc2 yc2Var) {
        events.getClass();
        eventDefinition.getClass();
        try {
            events.raise(eventDefinition, t);
        } catch (Throwable th) {
            if (yc2Var != null) {
                yc2Var.mo4276e("Some handlers have thrown an exception", th);
            }
        }
    }

    public static /* synthetic */ void raiseCatching$default(Events events, EventDefinition eventDefinition, Object obj, yc2 yc2Var, int i, Object obj2) {
        if ((i & 4) != 0) {
            yc2Var = null;
        }
        raiseCatching(events, eventDefinition, obj, yc2Var);
    }
}
