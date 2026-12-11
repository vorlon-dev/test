package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioTrackMessage {
    public static final Companion Companion = new Companion(null);
    private final Long bitrate;
    private final Long channelCount;
    private final String codec;

    /* JADX INFO: renamed from: id */
    private final String f7381id;
    private final boolean isSelected;
    private final String label;
    private final String language;
    private final Long sampleRate;

    public AudioTrackMessage(String str, String str2, String str3, boolean z, Long l, Long l2, Long l3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f7381id = str;
        this.label = str2;
        this.language = str3;
        this.isSelected = z;
        this.bitrate = l;
        this.sampleRate = l2;
        this.channelCount = l3;
        this.codec = str4;
    }

    public static /* synthetic */ AudioTrackMessage copy$default(AudioTrackMessage audioTrackMessage, String str, String str2, String str3, boolean z, Long l, Long l2, Long l3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = audioTrackMessage.f7381id;
        }
        if ((i & 2) != 0) {
            str2 = audioTrackMessage.label;
        }
        if ((i & 4) != 0) {
            str3 = audioTrackMessage.language;
        }
        if ((i & 8) != 0) {
            z = audioTrackMessage.isSelected;
        }
        if ((i & 16) != 0) {
            l = audioTrackMessage.bitrate;
        }
        if ((i & 32) != 0) {
            l2 = audioTrackMessage.sampleRate;
        }
        if ((i & 64) != 0) {
            l3 = audioTrackMessage.channelCount;
        }
        if ((i & 128) != 0) {
            str4 = audioTrackMessage.codec;
        }
        Long l4 = l3;
        String str5 = str4;
        Long l5 = l;
        Long l6 = l2;
        return audioTrackMessage.copy(str, str2, str3, z, l5, l6, l4, str5);
    }

    public final String component1() {
        return this.f7381id;
    }

    public final String component2() {
        return this.label;
    }

    public final String component3() {
        return this.language;
    }

    public final boolean component4() {
        return this.isSelected;
    }

    public final Long component5() {
        return this.bitrate;
    }

    public final Long component6() {
        return this.sampleRate;
    }

    public final Long component7() {
        return this.channelCount;
    }

    public final String component8() {
        return this.codec;
    }

    public final AudioTrackMessage copy(String str, String str2, String str3, boolean z, Long l, Long l2, Long l3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new AudioTrackMessage(str, str2, str3, z, l, l2, l3, str4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(AudioTrackMessage.class)) {
            if (this == obj) {
                return true;
            }
            AudioTrackMessage audioTrackMessage = (AudioTrackMessage) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.f7381id, audioTrackMessage.f7381id) && messagesPigeonUtils.deepEquals(this.label, audioTrackMessage.label) && messagesPigeonUtils.deepEquals(this.language, audioTrackMessage.language) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.isSelected), Boolean.valueOf(audioTrackMessage.isSelected)) && messagesPigeonUtils.deepEquals(this.bitrate, audioTrackMessage.bitrate) && messagesPigeonUtils.deepEquals(this.sampleRate, audioTrackMessage.sampleRate) && messagesPigeonUtils.deepEquals(this.channelCount, audioTrackMessage.channelCount) && messagesPigeonUtils.deepEquals(this.codec, audioTrackMessage.codec)) {
                return true;
            }
        }
        return false;
    }

    public final Long getBitrate() {
        return this.bitrate;
    }

    public final Long getChannelCount() {
        return this.channelCount;
    }

    public final String getCodec() {
        return this.codec;
    }

    public final String getId() {
        return this.f7381id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final Long getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        int iHashCode = AudioTrackMessage.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((iHashCode + messagesPigeonUtils.deepHash(this.f7381id)) * 31) + messagesPigeonUtils.deepHash(this.label)) * 31) + messagesPigeonUtils.deepHash(this.language)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.isSelected))) * 31) + messagesPigeonUtils.deepHash(this.bitrate)) * 31) + messagesPigeonUtils.deepHash(this.sampleRate)) * 31) + messagesPigeonUtils.deepHash(this.channelCount)) * 31) + messagesPigeonUtils.deepHash(this.codec);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.f7381id, this.label, this.language, Boolean.valueOf(this.isSelected), this.bitrate, this.sampleRate, this.channelCount, this.codec);
    }

    public String toString() {
        String str = this.f7381id;
        String str2 = this.label;
        String str3 = this.language;
        boolean z = this.isSelected;
        Long l = this.bitrate;
        Long l2 = this.sampleRate;
        Long l3 = this.channelCount;
        String str4 = this.codec;
        StringBuilder sbM10666s = vc4.m10666s("AudioTrackMessage(id=", str, ", label=", str2, ", language=");
        sbM10666s.append(str3);
        sbM10666s.append(", isSelected=");
        sbM10666s.append(z);
        sbM10666s.append(", bitrate=");
        sbM10666s.append(l);
        sbM10666s.append(", sampleRate=");
        sbM10666s.append(l2);
        sbM10666s.append(", channelCount=");
        sbM10666s.append(l3);
        sbM10666s.append(", codec=");
        sbM10666s.append(str4);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final AudioTrackMessage fromList(List<? extends Object> list) {
            String str = (String) ba0.m1368g(0, list);
            Object obj = list.get(1);
            obj.getClass();
            String str2 = (String) obj;
            Object obj2 = list.get(2);
            obj2.getClass();
            String str3 = (String) obj2;
            Object obj3 = list.get(3);
            obj3.getClass();
            return new AudioTrackMessage(str, str2, str3, ((Boolean) obj3).booleanValue(), (Long) list.get(4), (Long) list.get(5), (Long) list.get(6), (String) list.get(7));
        }

        private Companion() {
        }
    }

    public /* synthetic */ AudioTrackMessage(String str, String str2, String str3, boolean z, Long l, Long l2, Long l3, String str4, int i, si0 si0Var) {
        this(str, str2, str3, z, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : l2, (i & 64) != 0 ? null : l3, (i & 128) != 0 ? null : str4);
    }
}
