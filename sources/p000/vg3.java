package p000;

import java.math.BigDecimal;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vg3 {

    /* JADX INFO: renamed from: a */
    public final Long f17672a;

    /* JADX INFO: renamed from: b */
    public final Integer f17673b;

    /* JADX INFO: renamed from: c */
    public final BigDecimal f17674c;

    /* JADX INFO: renamed from: d */
    public final List f17675d;

    public /* synthetic */ vg3(Long l, Integer num, BigDecimal bigDecimal, List list, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : bigDecimal, (i & 8) != 0 ? null : list);
    }

    public vg3(Long l, Integer num, BigDecimal bigDecimal, List<ii3> list) {
        this.f17672a = l;
        this.f17673b = num;
        this.f17674c = bigDecimal;
        this.f17675d = list;
    }

    public vg3() {
        this(null, null, null, null, 15, null);
    }
}
