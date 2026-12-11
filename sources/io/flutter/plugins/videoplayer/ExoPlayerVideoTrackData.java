package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ExoPlayerVideoTrackData {
    public static final Companion Companion = new Companion(null);
    private final Long bitrate;
    private final String codec;
    private final Double frameRate;
    private final long groupIndex;
    private final Long height;
    private final boolean isSelected;
    private final String label;
    private final long trackIndex;
    private final Long width;

    public /* synthetic */ ExoPlayerVideoTrackData(long j, long j2, String str, boolean z, Long l, Long l2, Long l3, Double d, String str2, int i, si0 si0Var) {
        this(j, j2, (i & 4) != 0 ? null : str, z, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : l2, (i & 64) != 0 ? null : l3, (i & 128) != 0 ? null : d, (i & 256) != 0 ? null : str2);
    }

    public static /* synthetic */ ExoPlayerVideoTrackData copy$default(ExoPlayerVideoTrackData exoPlayerVideoTrackData, long j, long j2, String str, boolean z, Long l, Long l2, Long l3, Double d, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = exoPlayerVideoTrackData.groupIndex;
        }
        return exoPlayerVideoTrackData.copy(j, (i & 2) != 0 ? exoPlayerVideoTrackData.trackIndex : j2, (i & 4) != 0 ? exoPlayerVideoTrackData.label : str, (i & 8) != 0 ? exoPlayerVideoTrackData.isSelected : z, (i & 16) != 0 ? exoPlayerVideoTrackData.bitrate : l, (i & 32) != 0 ? exoPlayerVideoTrackData.width : l2, (i & 64) != 0 ? exoPlayerVideoTrackData.height : l3, (i & 128) != 0 ? exoPlayerVideoTrackData.frameRate : d, (i & 256) != 0 ? exoPlayerVideoTrackData.codec : str2);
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

    public final boolean component4() {
        return this.isSelected;
    }

    public final Long component5() {
        return this.bitrate;
    }

    public final Long component6() {
        return this.width;
    }

    public final Long component7() {
        return this.height;
    }

    public final Double component8() {
        return this.frameRate;
    }

    public final String component9() {
        return this.codec;
    }

    public final ExoPlayerVideoTrackData copy(long j, long j2, String str, boolean z, Long l, Long l2, Long l3, Double d, String str2) {
        return new ExoPlayerVideoTrackData(j, j2, str, z, l, l2, l3, d, str2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(ExoPlayerVideoTrackData.class)) {
            if (this == obj) {
                return true;
            }
            ExoPlayerVideoTrackData exoPlayerVideoTrackData = (ExoPlayerVideoTrackData) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Long.valueOf(this.groupIndex), Long.valueOf(exoPlayerVideoTrackData.groupIndex)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.trackIndex), Long.valueOf(exoPlayerVideoTrackData.trackIndex)) && messagesPigeonUtils.deepEquals(this.label, exoPlayerVideoTrackData.label) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.isSelected), Boolean.valueOf(exoPlayerVideoTrackData.isSelected)) && messagesPigeonUtils.deepEquals(this.bitrate, exoPlayerVideoTrackData.bitrate) && messagesPigeonUtils.deepEquals(this.width, exoPlayerVideoTrackData.width) && messagesPigeonUtils.deepEquals(this.height, exoPlayerVideoTrackData.height) && messagesPigeonUtils.deepEquals(this.frameRate, exoPlayerVideoTrackData.frameRate) && messagesPigeonUtils.deepEquals(this.codec, exoPlayerVideoTrackData.codec)) {
                return true;
            }
        }
        return false;
    }

    public final Long getBitrate() {
        return this.bitrate;
    }

    public final String getCodec() {
        return this.codec;
    }

    public final Double getFrameRate() {
        return this.frameRate;
    }

    public final long getGroupIndex() {
        return this.groupIndex;
    }

    public final Long getHeight() {
        return this.height;
    }

    public final String getLabel() {
        return this.label;
    }

    public final long getTrackIndex() {
        return this.trackIndex;
    }

    public final Long getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = ExoPlayerVideoTrackData.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((iHashCode + messagesPigeonUtils.deepHash(Long.valueOf(this.groupIndex))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.trackIndex))) * 31) + messagesPigeonUtils.deepHash(this.label)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.isSelected))) * 31) + messagesPigeonUtils.deepHash(this.bitrate)) * 31) + messagesPigeonUtils.deepHash(this.width)) * 31) + messagesPigeonUtils.deepHash(this.height)) * 31) + messagesPigeonUtils.deepHash(this.frameRate)) * 31) + messagesPigeonUtils.deepHash(this.codec);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final List<Object> toList() {
        return i10.m4763p0(Long.valueOf(this.groupIndex), Long.valueOf(this.trackIndex), this.label, Boolean.valueOf(this.isSelected), this.bitrate, this.width, this.height, this.frameRate, this.codec);
    }

    public String toString() {
        long j = this.groupIndex;
        long j2 = this.trackIndex;
        String str = this.label;
        boolean z = this.isSelected;
        Long l = this.bitrate;
        Long l2 = this.width;
        Long l3 = this.height;
        Double d = this.frameRate;
        String str2 = this.codec;
        StringBuilder sbM7640p = n32.m7640p(j, "ExoPlayerVideoTrackData(groupIndex=", ", trackIndex=");
        sbM7640p.append(j2);
        sbM7640p.append(", label=");
        sbM7640p.append(str);
        sbM7640p.append(", isSelected=");
        sbM7640p.append(z);
        sbM7640p.append(", bitrate=");
        sbM7640p.append(l);
        sbM7640p.append(", width=");
        sbM7640p.append(l2);
        sbM7640p.append(", height=");
        sbM7640p.append(l3);
        sbM7640p.append(", frameRate=");
        sbM7640p.append(d);
        sbM7640p.append(", codec=");
        sbM7640p.append(str2);
        sbM7640p.append(")");
        return sbM7640p.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final ExoPlayerVideoTrackData fromList(List<? extends Object> list) {
            long jLongValue = ((Long) ba0.m1368g(0, list)).longValue();
            Object obj = list.get(1);
            obj.getClass();
            long jLongValue2 = ((Long) obj).longValue();
            String str = (String) list.get(2);
            Object obj2 = list.get(3);
            obj2.getClass();
            return new ExoPlayerVideoTrackData(jLongValue, jLongValue2, str, ((Boolean) obj2).booleanValue(), (Long) list.get(4), (Long) list.get(5), (Long) list.get(6), (Double) list.get(7), (String) list.get(8));
        }

        private Companion() {
        }
    }

    public ExoPlayerVideoTrackData(long j, long j2, String str, boolean z, Long l, Long l2, Long l3, Double d, String str2) {
        this.groupIndex = j;
        this.trackIndex = j2;
        this.label = str;
        this.isSelected = z;
        this.bitrate = l;
        this.width = l2;
        this.height = l3;
        this.frameRate = d;
        this.codec = str2;
    }
}
