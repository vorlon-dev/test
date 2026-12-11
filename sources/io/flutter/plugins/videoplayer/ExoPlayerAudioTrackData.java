package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ExoPlayerAudioTrackData {
    public static final Companion Companion = new Companion(null);
    private final Long bitrate;
    private final Long channelCount;
    private final String codec;
    private final long groupIndex;
    private final boolean isSelected;
    private final String label;
    private final String language;
    private final Long sampleRate;
    private final long trackIndex;

    public /* synthetic */ ExoPlayerAudioTrackData(long j, long j2, String str, String str2, boolean z, Long l, Long l2, Long l3, String str3, int i, si0 si0Var) {
        this(j, j2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, z, (i & 32) != 0 ? null : l, (i & 64) != 0 ? null : l2, (i & 128) != 0 ? null : l3, (i & 256) != 0 ? null : str3);
    }

    public static /* synthetic */ ExoPlayerAudioTrackData copy$default(ExoPlayerAudioTrackData exoPlayerAudioTrackData, long j, long j2, String str, String str2, boolean z, Long l, Long l2, Long l3, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = exoPlayerAudioTrackData.groupIndex;
        }
        return exoPlayerAudioTrackData.copy(j, (i & 2) != 0 ? exoPlayerAudioTrackData.trackIndex : j2, (i & 4) != 0 ? exoPlayerAudioTrackData.label : str, (i & 8) != 0 ? exoPlayerAudioTrackData.language : str2, (i & 16) != 0 ? exoPlayerAudioTrackData.isSelected : z, (i & 32) != 0 ? exoPlayerAudioTrackData.bitrate : l, (i & 64) != 0 ? exoPlayerAudioTrackData.sampleRate : l2, (i & 128) != 0 ? exoPlayerAudioTrackData.channelCount : l3, (i & 256) != 0 ? exoPlayerAudioTrackData.codec : str3);
    }

    public final long component1() {
        return this.groupIndex;
    }

    public final long component2() {
        return this.trackIndex;
    }

    public final String component3() {
        return this.label;
    }

    public final String component4() {
        return this.language;
    }

    public final boolean component5() {
        return this.isSelected;
    }

    public final Long component6() {
        return this.bitrate;
    }

    public final Long component7() {
        return this.sampleRate;
    }

    public final Long component8() {
        return this.channelCount;
    }

    public final String component9() {
        return this.codec;
    }

    public final ExoPlayerAudioTrackData copy(long j, long j2, String str, String str2, boolean z, Long l, Long l2, Long l3, String str3) {
        return new ExoPlayerAudioTrackData(j, j2, str, str2, z, l, l2, l3, str3);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(ExoPlayerAudioTrackData.class)) {
            if (this == obj) {
                return true;
            }
            ExoPlayerAudioTrackData exoPlayerAudioTrackData = (ExoPlayerAudioTrackData) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Long.valueOf(this.groupIndex), Long.valueOf(exoPlayerAudioTrackData.groupIndex)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.trackIndex), Long.valueOf(exoPlayerAudioTrackData.trackIndex)) && messagesPigeonUtils.deepEquals(this.label, exoPlayerAudioTrackData.label) && messagesPigeonUtils.deepEquals(this.language, exoPlayerAudioTrackData.language) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.isSelected), Boolean.valueOf(exoPlayerAudioTrackData.isSelected)) && messagesPigeonUtils.deepEquals(this.bitrate, exoPlayerAudioTrackData.bitrate) && messagesPigeonUtils.deepEquals(this.sampleRate, exoPlayerAudioTrackData.sampleRate) && messagesPigeonUtils.deepEquals(this.channelCount, exoPlayerAudioTrackData.channelCount) && messagesPigeonUtils.deepEquals(this.codec, exoPlayerAudioTrackData.codec)) {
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

    public final long getGroupIndex() {
        return this.groupIndex;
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

    public final long getTrackIndex() {
        return this.trackIndex;
    }

    public int hashCode() {
        int iHashCode = ExoPlayerAudioTrackData.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((iHashCode + messagesPigeonUtils.deepHash(Long.valueOf(this.groupIndex))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.trackIndex))) * 31) + messagesPigeonUtils.deepHash(this.label)) * 31) + messagesPigeonUtils.deepHash(this.language)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.isSelected))) * 31) + messagesPigeonUtils.deepHash(this.bitrate)) * 31) + messagesPigeonUtils.deepHash(this.sampleRate)) * 31) + messagesPigeonUtils.deepHash(this.channelCount)) * 31) + messagesPigeonUtils.deepHash(this.codec);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final List<Object> toList() {
        return i10.m4763p0(Long.valueOf(this.groupIndex), Long.valueOf(this.trackIndex), this.label, this.language, Boolean.valueOf(this.isSelected), this.bitrate, this.sampleRate, this.channelCount, this.codec);
    }

    public String toString() {
        long j = this.groupIndex;
        long j2 = this.trackIndex;
        String str = this.label;
        String str2 = this.language;
        boolean z = this.isSelected;
        Long l = this.bitrate;
        Long l2 = this.sampleRate;
        Long l3 = this.channelCount;
        String str3 = this.codec;
        StringBuilder sbM7640p = n32.m7640p(j, "ExoPlayerAudioTrackData(groupIndex=", ", trackIndex=");
        sbM7640p.append(j2);
        sbM7640p.append(", label=");
        sbM7640p.append(str);
        sbM7640p.append(", language=");
        sbM7640p.append(str2);
        sbM7640p.append(", isSelected=");
        sbM7640p.append(z);
        sbM7640p.append(", bitrate=");
        sbM7640p.append(l);
        sbM7640p.append(", sampleRate=");
        sbM7640p.append(l2);
        sbM7640p.append(", channelCount=");
        sbM7640p.append(l3);
        sbM7640p.append(", codec=");
        sbM7640p.append(str3);
        sbM7640p.append(")");
        return sbM7640p.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final ExoPlayerAudioTrackData fromList(List<? extends Object> list) {
            long jLongValue = ((Long) ba0.m1368g(0, list)).longValue();
            Object obj = list.get(1);
            obj.getClass();
            long jLongValue2 = ((Long) obj).longValue();
            String str = (String) list.get(2);
            String str2 = (String) list.get(3);
            Object obj2 = list.get(4);
            obj2.getClass();
            return new ExoPlayerAudioTrackData(jLongValue, jLongValue2, str, str2, ((Boolean) obj2).booleanValue(), (Long) list.get(5), (Long) list.get(6), (Long) list.get(7), (String) list.get(8));
        }

        private Companion() {
        }
    }

    public ExoPlayerAudioTrackData(long j, long j2, String str, String str2, boolean z, Long l, Long l2, Long l3, String str3) {
        this.groupIndex = j;
        this.trackIndex = j2;
        this.label = str;
        this.language = str2;
        this.isSelected = z;
        this.bitrate = l;
        this.sampleRate = l2;
        this.channelCount = l3;
        this.codec = str3;
    }
}
