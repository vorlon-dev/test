package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.jd1;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class VideoTrackChangedEvent extends PlatformVideoEvent {
    public static final Companion Companion = new Companion(null);
    private final String selectedTrackId;

    public /* synthetic */ VideoTrackChangedEvent(String str, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ VideoTrackChangedEvent copy$default(VideoTrackChangedEvent videoTrackChangedEvent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoTrackChangedEvent.selectedTrackId;
        }
        return videoTrackChangedEvent.copy(str);
    }

    public final String component1() {
        return this.selectedTrackId;
    }

    public final VideoTrackChangedEvent copy(String str) {
        return new VideoTrackChangedEvent(str);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(VideoTrackChangedEvent.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.selectedTrackId, ((VideoTrackChangedEvent) obj).selectedTrackId);
    }

    public final String getSelectedTrackId() {
        return this.selectedTrackId;
    }

    public int hashCode() {
        return (VideoTrackChangedEvent.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.selectedTrackId);
    }

    public final List<Object> toList() {
        return jd1.m6413S(this.selectedTrackId);
    }

    public String toString() {
        return n32.m7633i("VideoTrackChangedEvent(selectedTrackId=", this.selectedTrackId, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final VideoTrackChangedEvent fromList(List<? extends Object> list) {
            list.getClass();
            return new VideoTrackChangedEvent((String) list.get(0));
        }

        private Companion() {
        }
    }

    public VideoTrackChangedEvent(String str) {
        super(null);
        this.selectedTrackId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoTrackChangedEvent() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
