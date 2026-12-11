package p000;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nh2 extends AbstractC1340e1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11157a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f11158b;

    public nh2(List list) {
        list.getClass();
        this.f11158b = list;
    }

    @Override // p000.AbstractC2815t
    /* JADX INFO: renamed from: a */
    public final int mo2843a() {
        int i = this.f11157a;
        Object obj = this.f11158b;
        switch (i) {
            case 0:
                return ((ph2) obj).f13441a.groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // p000.AbstractC2815t, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f11157a) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f11157a;
        Object obj = this.f11158b;
        switch (i2) {
            case 0:
                String strGroup = ((ph2) obj).f13441a.group(i);
                return strGroup == null ? "" : strGroup;
            default:
                List list = (List) obj;
                if (i >= 0 && i <= i10.m4762o0(this)) {
                    return list.get(i10.m4762o0(this) - i);
                }
                StringBuilder sbM7639o = n32.m7639o(i, "Element index ", " must be in range [");
                sbM7639o.append(new ey1(0, i10.m4762o0(this), 1));
                sbM7639o.append("].");
                throw new IndexOutOfBoundsException(sbM7639o.toString());
        }
    }

    @Override // p000.AbstractC1340e1, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f11157a) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // p000.AbstractC1340e1, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f11157a) {
            case 1:
                return new tq3(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // p000.AbstractC1340e1, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f11157a) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // p000.AbstractC1340e1, java.util.List
    public ListIterator listIterator() {
        switch (this.f11157a) {
            case 1:
                return new tq3(this, 0);
            default:
                return super.listIterator();
        }
    }

    public nh2(ph2 ph2Var) {
        this.f11158b = ph2Var;
    }

    @Override // p000.AbstractC1340e1, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.f11157a) {
            case 1:
                return new tq3(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
