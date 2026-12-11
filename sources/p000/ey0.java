package p000;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ey0 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f4662c = 0;

    /* JADX INFO: renamed from: a */
    public final a44 f4663a = a44.m161f();

    /* JADX INFO: renamed from: b */
    public boolean f4664b;

    static {
        new ey0(0);
    }

    public ey0(int i) {
        m3481a();
        m3481a();
    }

    /* JADX INFO: renamed from: b */
    public static void m3480b(c10 c10Var, uw4 uw4Var, int i, Object obj) {
        if (uw4Var == uw4.f17316d) {
            c10Var.m1741B(i, 3);
            ((AbstractC2817t1) obj).mo6712b(c10Var);
            c10Var.m1741B(i, 4);
        }
        c10Var.m1741B(i, uw4Var.f17320b);
        switch (uw4Var.ordinal()) {
            case 0:
                c10Var.m1761u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c10Var.m1759s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c10Var.m1745F(((Long) obj).longValue());
                break;
            case 3:
                c10Var.m1745F(((Long) obj).longValue());
                break;
            case 4:
                c10Var.m1763w(((Integer) obj).intValue());
                break;
            case 5:
                c10Var.m1761u(((Long) obj).longValue());
                break;
            case 6:
                c10Var.m1759s(((Integer) obj).intValue());
                break;
            case 7:
                c10Var.m1753m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof C1454fu)) {
                    c10Var.m1740A((String) obj);
                } else {
                    c10Var.m1757q((C1454fu) obj);
                }
                break;
            case 9:
                ((AbstractC2817t1) obj).mo6712b(c10Var);
                break;
            case 10:
                AbstractC2817t1 abstractC2817t1 = (AbstractC2817t1) obj;
                c10Var.m1743D(((kb1) abstractC2817t1).mo6711a(null));
                abstractC2817t1.mo6712b(c10Var);
                break;
            case 11:
                if (!(obj instanceof C1454fu)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c10Var.m1743D(length);
                    c10Var.m1754n(bArr, 0, length);
                } else {
                    c10Var.m1757q((C1454fu) obj);
                }
                break;
            case 12:
                c10Var.m1743D(((Integer) obj).intValue());
                break;
            case 13:
                c10Var.m1763w(((Integer) obj).intValue());
                break;
            case 14:
                c10Var.m1759s(((Integer) obj).intValue());
                break;
            case 15:
                c10Var.m1761u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c10Var.m1743D((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c10Var.m1745F((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3481a() {
        if (this.f4664b) {
            return;
        }
        a44 a44Var = this.f4663a;
        int size = a44Var.f77a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryM164c = a44Var.m164c(i);
            if (entryM164c.getValue() instanceof kb1) {
                kb1 kb1Var = (kb1) entryM164c.getValue();
                kb1Var.getClass();
                nh3 nh3Var = nh3.f11159c;
                nh3Var.getClass();
                nh3Var.m7734a(kb1Var.getClass()).makeImmutable(kb1Var);
                kb1Var.m6714h();
            }
        }
        if (!a44Var.f79c) {
            if (a44Var.f77a.size() > 0) {
                a44Var.m164c(0).getKey().getClass();
                xh2.m11303i();
                return;
            } else {
                Iterator it = a44Var.m165d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    xh2.m11303i();
                    return;
                }
            }
        }
        if (!a44Var.f79c) {
            a44Var.f78b = a44Var.f78b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(a44Var.f78b);
            a44Var.f81e = a44Var.f81e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(a44Var.f81e);
            a44Var.f79c = true;
        }
        this.f4664b = true;
    }

    public final Object clone() {
        ey0 ey0Var = new ey0();
        a44 a44Var = this.f4663a;
        if (a44Var.f77a.size() > 0) {
            Map.Entry entryM164c = a44Var.m164c(0);
            if (entryM164c.getKey() != null) {
                xh2.m11303i();
                return null;
            }
            entryM164c.getValue();
            throw null;
        }
        Iterator it = a44Var.m165d().iterator();
        if (!it.hasNext()) {
            return ey0Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            xh2.m11303i();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ey0) {
            return this.f4663a.equals(((ey0) obj).f4663a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4663a.hashCode();
    }

    public ey0() {
    }
}
