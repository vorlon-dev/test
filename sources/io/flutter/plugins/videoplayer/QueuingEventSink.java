package io.flutter.plugins.videoplayer;

import java.util.ArrayList;
import java.util.Iterator;
import p000.a73;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class QueuingEventSink {
    private PigeonEventSink<PlatformVideoEvent> delegate;
    private boolean done;
    private final ArrayList<Object> eventQueue = new ArrayList<>();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class EndOfStreamEvent {
        public static final EndOfStreamEvent INSTANCE = new EndOfStreamEvent();

        private EndOfStreamEvent() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ErrorEvent {
        private final String code;
        private final Object details;
        private final String message;

        public ErrorEvent(String str, String str2, Object obj) {
            str.getClass();
            this.code = str;
            this.message = str2;
            this.details = obj;
        }

        public final String getCode() {
            return this.code;
        }

        public final Object getDetails() {
            return this.details;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    private final void enqueue(Object obj) {
        if (this.done) {
            return;
        }
        this.eventQueue.add(obj);
    }

    private final void maybeFlush() {
        PigeonEventSink<PlatformVideoEvent> pigeonEventSink = this.delegate;
        if (pigeonEventSink != null) {
            Iterator<Object> it = this.eventQueue.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof EndOfStreamEvent) {
                    pigeonEventSink.endOfStream();
                } else if (next instanceof ErrorEvent) {
                    ErrorEvent errorEvent = (ErrorEvent) next;
                    pigeonEventSink.error(errorEvent.getCode(), errorEvent.getMessage(), errorEvent.getDetails());
                } else {
                    if (!(next instanceof PlatformVideoEvent)) {
                        a73.m192c();
                        return;
                    }
                    pigeonEventSink.success((PlatformVideoEvent) next);
                }
            }
            this.eventQueue.clear();
        }
    }

    public final void endOfStream() {
        enqueue(EndOfStreamEvent.INSTANCE);
        maybeFlush();
        this.done = true;
    }

    public final void error(String str, String str2, Object obj) {
        str.getClass();
        enqueue(new ErrorEvent(str, str2, obj));
        maybeFlush();
    }

    public final void setDelegate(PigeonEventSink<PlatformVideoEvent> pigeonEventSink) {
        this.delegate = pigeonEventSink;
        maybeFlush();
    }

    public final void success(PlatformVideoEvent platformVideoEvent) {
        platformVideoEvent.getClass();
        enqueue(platformVideoEvent);
        maybeFlush();
    }
}
