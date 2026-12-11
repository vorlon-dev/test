package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mr3 extends m92 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f10755a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f10756b;

    /* JADX INFO: renamed from: c */
    public final int f10757c;

    public mr3(ArrayList arrayList, AtomicInteger atomicInteger) {
        jd1.m6443o(!arrayList.isEmpty(), "empty list");
        this.f10755a = arrayList;
        jd1.m6448t(atomicInteger, "index");
        this.f10756b = atomicInteger;
        Iterator it = arrayList.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((m92) it.next()).hashCode();
        }
        this.f10757c = iHashCode;
    }

    @Override // p000.m92
    /* JADX INFO: renamed from: a */
    public final k92 mo3351a(mb3 mb3Var) {
        int andIncrement = this.f10756b.getAndIncrement() & Integer.MAX_VALUE;
        ArrayList arrayList = this.f10755a;
        return ((m92) arrayList.get(andIncrement % arrayList.size())).mo3351a(mb3Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mr3)) {
            return false;
        }
        mr3 mr3Var = (mr3) obj;
        ArrayList arrayList = mr3Var.f10755a;
        if (mr3Var == this) {
            return true;
        }
        if (this.f10757c != mr3Var.f10757c || this.f10756b != mr3Var.f10756b) {
            return false;
        }
        ArrayList arrayList2 = this.f10755a;
        return arrayList2.size() == arrayList.size() && new HashSet(arrayList2).containsAll(arrayList);
    }

    public final int hashCode() {
        return this.f10757c;
    }

    public final String toString() {
        u11 u11Var = new u11(mr3.class.getSimpleName());
        u11Var.m10230b(this.f10755a, "subchannelPickers");
        return u11Var.toString();
    }
}
