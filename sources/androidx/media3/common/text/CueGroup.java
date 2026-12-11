package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.List;
import p000.C2486lt;
import p000.C2715qt;
import p000.er1;
import p000.fr1;
import p000.ir1;
import p000.rr2;
import p000.um3;
import p000.y63;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class CueGroup {
    private static final y63 CUES_PRIORITY_COMPARATOR = new C2715qt(new C2486lt(2), rr2.f14961b);
    public static final CueGroup EMPTY_TIME_ZERO;
    private static final String FIELD_CUES;
    private static final String FIELD_PRESENTATION_TIME_US;
    public final ir1 cues;
    public final long presentationTimeUs;

    static {
        fr1 fr1Var = ir1.f7484b;
        EMPTY_TIME_ZERO = new CueGroup(um3.f17079e, 0L);
        FIELD_CUES = Util.intToStringMaxRadix(0);
        FIELD_PRESENTATION_TIME_US = Util.intToStringMaxRadix(1);
    }

    public CueGroup(List<Cue> list, long j) {
        this.cues = ir1.m5741t(CUES_PRIORITY_COMPARATOR, list);
        this.presentationTimeUs = j;
    }

    private static ir1 filterOutBitmapCues(List<Cue> list) {
        er1 er1VarM5732i = ir1.m5732i();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).bitmap == null) {
                er1VarM5732i.m12027c(list.get(i));
            }
        }
        return er1VarM5732i.m3438g();
    }

    public static CueGroup fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_CUES);
        return new CueGroup(parcelableArrayList == null ? um3.f17079e : BundleCollectionUtil.fromBundleList(new C2486lt(3), parcelableArrayList), bundle.getLong(FIELD_PRESENTATION_TIME_US));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$static$0(Cue cue) {
        return Integer.valueOf(cue.zIndex);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(FIELD_CUES, BundleCollectionUtil.toBundleArrayList(filterOutBitmapCues(this.cues), new C2486lt(4)));
        bundle.putLong(FIELD_PRESENTATION_TIME_US, this.presentationTimeUs);
        return bundle;
    }
}
