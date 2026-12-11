package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.jd1;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioTrackChangedEvent extends PlatformVideoEvent {
    public static final Companion Companion = new Companion(null);
    private final String selectedTrackId;

    public /* synthetic */ AudioTrackChangedEvent(String str, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ AudioTrackChangedEvent copy$default(AudioTrackChangedEvent audioTrackChangedEvent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = audioTrackChangedEvent.selectedTrackId;
        }
        return audioTrackChangedEvent.copy(str);
    }

    public final String component1() {
        return this.selectedTrackId;
    }

    public final AudioTrackChangedEvent copy(String str) {
        return new AudioTrackChangedEvent(str);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(AudioTrackChangedEvent.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.selectedTrackId, ((AudioTrackChangedEvent) obj).selectedTrackId);
    }

    public final String getSelectedTrackId() {
        return this.selectedTrackId;
    }

    public int hashCode() {
        return (AudioTrackChangedEvent.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.selectedTrackId);
    }

    public final List<Object> toList() {
        return jd1.m6413S(this.selectedTrackId);
    }

    public String toString() {
        return n32.m7633i("AudioTrackChangedEvent(selectedTrackId=", this.selectedTrackId, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final AudioTrackChangedEvent fromList(List<? extends Object> list) {
            list.getClass();
            return new AudioTrackChangedEvent((String) list.get(0));
        }

        private Companion() {
        }
    }

    public AudioTrackChangedEvent(String str) {
        super(null);
        this.selectedTrackId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AudioTrackChangedEvent() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
