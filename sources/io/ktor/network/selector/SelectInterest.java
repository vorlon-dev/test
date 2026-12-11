package io.ktor.network.selector;

import java.util.ArrayList;
import java.util.List;
import p000.AbstractC1340e1;
import p000.AbstractC2606oe;
import p000.AbstractC2815t;
import p000.C0455b1;
import p000.gs0;
import p000.h10;
import p000.j10;
import p000.si0;
import p000.t93;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public enum SelectInterest {
    READ(1),
    WRITE(4),
    ACCEPT(16),
    CONNECT(8);

    private static final SelectInterest[] AllInterests;
    private static final int[] flags;
    private static final int size;
    private final int flag;
    private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
    public static final Companion Companion = new Companion(null);

    static {
        AbstractC2815t abstractC2815t = (AbstractC2815t) getEntries();
        abstractC2815t.getClass();
        AllInterests = (SelectInterest[]) t93.m9958B(abstractC2815t, new SelectInterest[0]);
        List entries = getEntries();
        ArrayList arrayList = new ArrayList(j10.m6215t0(entries, 10));
        C0455b1 c0455b1 = new C0455b1((AbstractC1340e1) entries, 0);
        while (c0455b1.hasNext()) {
            arrayList.add(Integer.valueOf(((SelectInterest) c0455b1.next()).flag));
        }
        flags = h10.m4385a1(arrayList);
        size = ((AbstractC2815t) getEntries()).mo2843a();
    }

    SelectInterest(int i) {
        this.flag = i;
    }

    public static gs0 getEntries() {
        return $ENTRIES;
    }

    public final int getFlag() {
        return this.flag;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final SelectInterest[] getAllInterests() {
            return SelectInterest.AllInterests;
        }

        public final int[] getFlags() {
            return SelectInterest.flags;
        }

        public final int getSize() {
            return SelectInterest.size;
        }

        private Companion() {
        }
    }
}
