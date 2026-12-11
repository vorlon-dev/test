package p000;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t95 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f15980c = 0;

    /* JADX INFO: renamed from: a */
    public final ac5 f15981a = new ac5();

    /* JADX INFO: renamed from: b */
    public boolean f15982b;

    static {
        new t95(0);
    }

    public t95(int i) {
        m9993a();
        m9993a();
    }

    /* JADX INFO: renamed from: b */
    public static void m9992b(j95 j95Var, sc5 sc5Var, int i, Object obj) {
        if (sc5Var == sc5.f15360d) {
            j95Var.mo247d(i, 3);
            ((aa5) ((o85) obj)).m277f(j95Var);
            j95Var.mo247d(i, 4);
            return;
        }
        j95Var.mo247d(i, sc5Var.f15364b);
        uc5 uc5Var = uc5.f16895a;
        switch (sc5Var.ordinal()) {
            case 0:
                j95Var.mo264u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                j95Var.mo262s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                j95Var.mo263t(((Long) obj).longValue());
                break;
            case 3:
                j95Var.mo263t(((Long) obj).longValue());
                break;
            case 4:
                j95Var.mo260q(((Integer) obj).intValue());
                break;
            case 5:
                j95Var.mo264u(((Long) obj).longValue());
                break;
            case 6:
                j95Var.mo262s(((Integer) obj).intValue());
                break;
            case 7:
                j95Var.mo259p(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof v85)) {
                    j95Var.mo265v((String) obj);
                } else {
                    j95Var.mo256m((v85) obj);
                }
                break;
            case 9:
                ((aa5) ((o85) obj)).m277f(j95Var);
                break;
            case 10:
                j95Var.mo258o((o85) obj);
                break;
            case 11:
                if (!(obj instanceof v85)) {
                    byte[] bArr = (byte[]) obj;
                    j95Var.mo257n(bArr.length, bArr);
                } else {
                    j95Var.mo256m((v85) obj);
                }
                break;
            case 12:
                j95Var.mo261r(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof ea5)) {
                    j95Var.mo260q(((Integer) obj).intValue());
                } else {
                    j95Var.mo260q(((ea5) obj).zza());
                }
                break;
            case 14:
                j95Var.mo262s(((Integer) obj).intValue());
                break;
            case 15:
                j95Var.mo264u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                j95Var.mo261r((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                j95Var.mo263t((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m9993a() {
        if (this.f15982b) {
            return;
        }
        ac5 ac5Var = this.f15981a;
        int i = ac5Var.f197b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ac5Var.m317a(i2).f1443b;
            if (obj instanceof aa5) {
                aa5 aa5Var = (aa5) obj;
                tb5.f16027c.m10008a(aa5Var.getClass()).mo7166h(aa5Var);
                aa5Var.m279h();
            }
        }
        Iterator it = ac5Var.m318b().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof aa5) {
                aa5 aa5Var2 = (aa5) value;
                tb5.f16027c.m10008a(aa5Var2.getClass()).mo7166h(aa5Var2);
                aa5Var2.m279h();
            }
        }
        if (!ac5Var.f199d) {
            if (ac5Var.f197b > 0) {
                ac5Var.m317a(0).f1442a.getClass();
                xh2.m11303i();
                return;
            } else {
                Iterator it2 = ac5Var.m318b().iterator();
                if (it2.hasNext()) {
                    ((Map.Entry) it2.next()).getKey().getClass();
                    xh2.m11303i();
                    return;
                }
            }
        }
        if (!ac5Var.f199d) {
            ac5Var.f198c = ac5Var.f198c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(ac5Var.f198c);
            ac5Var.f201f = ac5Var.f201f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(ac5Var.f201f);
            ac5Var.f199d = true;
        }
        this.f15982b = true;
    }

    public final Object clone() {
        t95 t95Var = new t95();
        ac5 ac5Var = this.f15981a;
        if (ac5Var.f197b > 0) {
            ac5Var.m317a(0).f1442a.getClass();
            xh2.m11303i();
            return null;
        }
        Iterator it = ac5Var.m318b().iterator();
        if (!it.hasNext()) {
            return t95Var;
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
        if (obj instanceof t95) {
            return this.f15981a.equals(((t95) obj).f15981a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15981a.hashCode();
    }

    public t95() {
    }
}
