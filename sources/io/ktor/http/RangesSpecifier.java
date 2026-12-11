package io.ktor.http;

import java.util.Iterator;
import java.util.List;
import p000.C0522cg;
import p000.ba0;
import p000.h10;
import p000.jd1;
import p000.mr0;
import p000.n91;
import p000.nz1;
import p000.rd2;
import p000.si0;
import p000.ue2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RangesSpecifier {
    private final List<ContentRange> ranges;
    private final String unit;

    /* JADX WARN: Multi-variable type inference failed */
    public RangesSpecifier(String str, List<? extends ContentRange> list) {
        str.getClass();
        list.getClass();
        this.unit = str;
        this.ranges = list;
        if (list.isEmpty()) {
            C0522cg.m1952l("It should be at least one range");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RangesSpecifier copy$default(RangesSpecifier rangesSpecifier, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rangesSpecifier.unit;
        }
        if ((i & 2) != 0) {
            list = rangesSpecifier.ranges;
        }
        return rangesSpecifier.copy(str, list);
    }

    public static /* synthetic */ boolean isValid$default(RangesSpecifier rangesSpecifier, n91 n91Var, int i, Object obj) {
        if ((i & 1) != 0) {
            n91Var = new rd2(10);
        }
        return rangesSpecifier.isValid(n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isValid$lambda$1(String str) {
        str.getClass();
        return str.equals(RangeUnits.Bytes.getUnitToken());
    }

    public static /* synthetic */ List merge$default(RangesSpecifier rangesSpecifier, long j, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 50;
        }
        return rangesSpecifier.merge(j, i);
    }

    private final <T> List<T> toList(T t) {
        return t == null ? mr0.f10746a : jd1.m6413S(t);
    }

    public final String component1() {
        return this.unit;
    }

    public final List<ContentRange> component2() {
        return this.ranges;
    }

    public final RangesSpecifier copy(String str, List<? extends ContentRange> list) {
        str.getClass();
        list.getClass();
        return new RangesSpecifier(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RangesSpecifier)) {
            return false;
        }
        RangesSpecifier rangesSpecifier = (RangesSpecifier) obj;
        return nz1.m7903b(this.unit, rangesSpecifier.unit) && nz1.m7903b(this.ranges, rangesSpecifier.ranges);
    }

    public final List<ContentRange> getRanges() {
        return this.ranges;
    }

    public final String getUnit() {
        return this.unit;
    }

    public int hashCode() {
        return this.ranges.hashCode() + (this.unit.hashCode() * 31);
    }

    public final boolean isValid(n91 n91Var) {
        n91Var.getClass();
        if (((Boolean) n91Var.invoke(this.unit)).booleanValue()) {
            List<ContentRange> list = this.ranges;
            if (list != null && list.isEmpty()) {
                return true;
            }
            for (ContentRange contentRange : list) {
                if (contentRange instanceof ContentRange.Bounded) {
                    ContentRange.Bounded bounded = (ContentRange.Bounded) contentRange;
                    if (bounded.getFrom() < 0 || bounded.getTo() < bounded.getFrom()) {
                    }
                } else if (!(contentRange instanceof ContentRange.TailFrom)) {
                    if (!(contentRange instanceof ContentRange.Suffix)) {
                        C0522cg.m1945e();
                        return false;
                    }
                    if (((ContentRange.Suffix) contentRange).getLastCount() < 0) {
                    }
                } else if (((ContentRange.TailFrom) contentRange).getFrom() < 0) {
                }
            }
            return true;
        }
        return false;
    }

    public final List<ue2> merge(long j, int i) {
        return this.ranges.size() > i ? toList(mergeToSingle(j)) : merge(j);
    }

    public final ue2 mergeToSingle(long j) {
        Object next;
        List<ue2> longRanges = RangesKt.toLongRanges(this.ranges, j);
        Object next2 = null;
        if (longRanges.isEmpty()) {
            return null;
        }
        Iterator<T> it = longRanges.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j2 = ((ue2) next).f14716a;
                do {
                    Object next3 = it.next();
                    long j3 = ((ue2) next3).f14716a;
                    if (j2 > j3) {
                        next = next3;
                        j2 = j3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        next.getClass();
        long j4 = ((ue2) next).f14716a;
        Iterator<T> it2 = longRanges.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                long j5 = ((ue2) next2).f14717b;
                do {
                    Object next4 = it2.next();
                    long j6 = ((ue2) next4).f14717b;
                    if (j5 < j6) {
                        next2 = next4;
                        j5 = j6;
                    }
                } while (it2.hasNext());
            }
        }
        next2.getClass();
        long j7 = ((ue2) next2).f14717b;
        long j8 = j - 1;
        if (j7 > j8) {
            j7 = j8;
        }
        return new ue2(j4, j7);
    }

    public String toString() {
        return h10.m4367I0(this.ranges, ",", ba0.m1379r(new StringBuilder(), this.unit, '='), null, null, 60);
    }

    public final List<ue2> merge(long j) {
        return RangesKt.mergeRangesKeepOrder(RangesKt.toLongRanges(this.ranges, j));
    }

    public /* synthetic */ RangesSpecifier(String str, List list, int i, si0 si0Var) {
        this((i & 1) != 0 ? RangeUnits.Bytes.getUnitToken() : str, (List<? extends ContentRange>) list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangesSpecifier(RangeUnits rangeUnits, List<? extends ContentRange> list) {
        this(rangeUnits.getUnitToken(), list);
        rangeUnits.getClass();
        list.getClass();
    }
}
