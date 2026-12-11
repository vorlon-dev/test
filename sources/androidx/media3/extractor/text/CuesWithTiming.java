package androidx.media3.extractor.text;

import androidx.media3.common.C0104C;
import androidx.media3.common.text.Cue;
import java.util.List;
import p000.ir1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class CuesWithTiming {
    public final ir1 cues;
    public final long durationUs;
    public final long endTimeUs;
    public final long startTimeUs;

    public CuesWithTiming(List<Cue> list, long j, long j2) {
        this.cues = ir1.m5735l(list);
        this.startTimeUs = j;
        this.durationUs = j2;
        long j3 = C0104C.TIME_UNSET;
        if (j != C0104C.TIME_UNSET && j2 != C0104C.TIME_UNSET) {
            j3 = j + j2;
        }
        this.endTimeUs = j3;
    }
}
