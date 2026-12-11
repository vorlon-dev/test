package androidx.media3.extractor.text;

import androidx.media3.common.C0104C;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p000.C2715qt;
import p000.fr1;
import p000.ir1;
import p000.jd1;
import p000.rr2;
import p000.um3;
import p000.y63;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class CuesWithTimingSubtitle implements Subtitle {
    private static final y63 CUES_BY_START_TIME_ASCENDING = new C2715qt(new C0400a(), rr2.f14961b);
    private static final String TAG = "CuesWithTimingSubtitle";
    private final ir1 eventCues;
    private final long[] eventTimesUs;

    /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
    public CuesWithTimingSubtitle(List<CuesWithTiming> list) {
        int i = 0;
        if (list.size() == 1) {
            Iterator<T> it = list.iterator();
            Object next = it.next();
            if (it.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i < 4 && it.hasNext()) {
                    sb.append(", ");
                    sb.append(it.next());
                    i++;
                }
                if (it.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            CuesWithTiming cuesWithTiming = (CuesWithTiming) next;
            long jNormalizeUnsetStartTimeToZero = normalizeUnsetStartTimeToZero(cuesWithTiming.startTimeUs);
            long j = cuesWithTiming.durationUs;
            ir1 ir1Var = cuesWithTiming.cues;
            if (j == C0104C.TIME_UNSET) {
                this.eventCues = ir1.m5738p(ir1Var);
                this.eventTimesUs = new long[]{jNormalizeUnsetStartTimeToZero};
                return;
            } else {
                fr1 fr1Var = ir1.f7484b;
                this.eventCues = ir1.m5739q(ir1Var, um3.f17079e);
                this.eventTimesUs = new long[]{jNormalizeUnsetStartTimeToZero, cuesWithTiming.durationUs + jNormalizeUnsetStartTimeToZero};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.eventTimesUs = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        um3 um3VarM5741t = ir1.m5741t(CUES_BY_START_TIME_ASCENDING, list);
        int i2 = 0;
        while (i < um3VarM5741t.f17081d) {
            CuesWithTiming cuesWithTiming2 = (CuesWithTiming) um3VarM5741t.get(i);
            long jNormalizeUnsetStartTimeToZero2 = normalizeUnsetStartTimeToZero(cuesWithTiming2.startTimeUs);
            long j2 = cuesWithTiming2.durationUs + jNormalizeUnsetStartTimeToZero2;
            if (i2 != 0) {
                int i3 = i2 - 1;
                long j3 = this.eventTimesUs[i3];
                if (j3 < jNormalizeUnsetStartTimeToZero2) {
                    this.eventTimesUs[i2] = jNormalizeUnsetStartTimeToZero2;
                    arrayList.add(cuesWithTiming2.cues);
                    i2++;
                } else if (j3 == jNormalizeUnsetStartTimeToZero2 && ((ir1) arrayList.get(i3)).isEmpty()) {
                    arrayList.set(i3, cuesWithTiming2.cues);
                } else {
                    Log.m624w(TAG, "Truncating unsupported overlapping cues.");
                    this.eventTimesUs[i3] = jNormalizeUnsetStartTimeToZero2;
                    arrayList.set(i3, cuesWithTiming2.cues);
                }
            } else {
                this.eventTimesUs[i2] = jNormalizeUnsetStartTimeToZero2;
                arrayList.add(cuesWithTiming2.cues);
                i2++;
            }
            if (cuesWithTiming2.durationUs != C0104C.TIME_UNSET) {
                this.eventTimesUs[i2] = j2;
                arrayList.add(um3.f17079e);
                i2++;
            }
            i++;
        }
        this.eventCues = ir1.m5735l(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Comparable lambda$static$0(CuesWithTiming cuesWithTiming) {
        return Long.valueOf(normalizeUnsetStartTimeToZero(cuesWithTiming.startTimeUs));
    }

    private static long normalizeUnsetStartTimeToZero(long j) {
        if (j == C0104C.TIME_UNSET) {
            return 0L;
        }
        return j;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public ir1 getCues(long j) {
        int iBinarySearchFloor = Util.binarySearchFloor(this.eventTimesUs, j, true, false);
        if (iBinarySearchFloor != -1) {
            return (ir1) this.eventCues.get(iBinarySearchFloor);
        }
        fr1 fr1Var = ir1.f7484b;
        return um3.f17079e;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public long getEventTime(int i) {
        jd1.m6441n(i < this.eventCues.size());
        return this.eventTimesUs[i];
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getEventTimeCount() {
        return this.eventCues.size();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getNextEventTimeIndex(long j) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.eventTimesUs, j, false, false);
        if (iBinarySearchCeil < this.eventCues.size()) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
