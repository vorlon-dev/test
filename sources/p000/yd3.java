package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class yd3 implements ww3, InterfaceC2716qu {

    /* JADX INFO: renamed from: a */
    public final String f19603a;

    /* JADX INFO: renamed from: b */
    public final lb1 f19604b;

    /* JADX INFO: renamed from: c */
    public final int f19605c;

    /* JADX INFO: renamed from: d */
    public int f19606d = -1;

    /* JADX INFO: renamed from: e */
    public final String[] f19607e;

    /* JADX INFO: renamed from: f */
    public final List[] f19608f;

    /* JADX INFO: renamed from: g */
    public final boolean[] f19609g;

    /* JADX INFO: renamed from: h */
    public Map f19610h;

    /* JADX INFO: renamed from: i */
    public final w52 f19611i;

    /* JADX INFO: renamed from: j */
    public final w52 f19612j;

    /* JADX INFO: renamed from: k */
    public final w52 f19613k;

    public yd3(String str, lb1 lb1Var, int i) {
        this.f19603a = str;
        this.f19604b = lb1Var;
        this.f19605c = i;
        String[] strArr = new String[i];
        final int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            strArr[i3] = "[UNINITIALIZED]";
        }
        this.f19607e = strArr;
        int i4 = this.f19605c;
        this.f19608f = new List[i4];
        this.f19609g = new boolean[i4];
        this.f19610h = nr0.f11321a;
        l91 l91Var = new l91(this) { // from class: xd3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ yd3 f18915b;

            {
                this.f18915b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                r42[] r42VarArrChildSerializers;
                ArrayList arrayList;
                r42[] r42VarArrTypeParametersSerializers;
                int i5 = i2;
                yd3 yd3Var = this.f18915b;
                switch (i5) {
                    case 0:
                        lb1 lb1Var2 = yd3Var.f19604b;
                        return (lb1Var2 == null || (r42VarArrChildSerializers = lb1Var2.childSerializers()) == null) ? im4.f7312c : r42VarArrChildSerializers;
                    case 1:
                        lb1 lb1Var3 = yd3Var.f19604b;
                        if (lb1Var3 == null || (r42VarArrTypeParametersSerializers = lb1Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(r42VarArrTypeParametersSerializers.length);
                            for (r42 r42Var : r42VarArrTypeParametersSerializers) {
                                arrayList.add(r42Var.getDescriptor());
                            }
                        }
                        return tx3.m10182j(arrayList);
                    default:
                        return Integer.valueOf(AbstractC2606oe.m8053H(yd3Var, (ww3[]) yd3Var.f19612j.getValue()));
                }
            }
        };
        i62 i62Var = i62.f6985a;
        this.f19611i = tx3.m10190r(i62Var, l91Var);
        final int i5 = 1;
        this.f19612j = tx3.m10190r(i62Var, new l91(this) { // from class: xd3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ yd3 f18915b;

            {
                this.f18915b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                r42[] r42VarArrChildSerializers;
                ArrayList arrayList;
                r42[] r42VarArrTypeParametersSerializers;
                int i6 = i5;
                yd3 yd3Var = this.f18915b;
                switch (i6) {
                    case 0:
                        lb1 lb1Var2 = yd3Var.f19604b;
                        return (lb1Var2 == null || (r42VarArrChildSerializers = lb1Var2.childSerializers()) == null) ? im4.f7312c : r42VarArrChildSerializers;
                    case 1:
                        lb1 lb1Var3 = yd3Var.f19604b;
                        if (lb1Var3 == null || (r42VarArrTypeParametersSerializers = lb1Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(r42VarArrTypeParametersSerializers.length);
                            for (r42 r42Var : r42VarArrTypeParametersSerializers) {
                                arrayList.add(r42Var.getDescriptor());
                            }
                        }
                        return tx3.m10182j(arrayList);
                    default:
                        return Integer.valueOf(AbstractC2606oe.m8053H(yd3Var, (ww3[]) yd3Var.f19612j.getValue()));
                }
            }
        });
        final int i6 = 2;
        this.f19613k = tx3.m10190r(i62Var, new l91(this) { // from class: xd3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ yd3 f18915b;

            {
                this.f18915b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                r42[] r42VarArrChildSerializers;
                ArrayList arrayList;
                r42[] r42VarArrTypeParametersSerializers;
                int i7 = i6;
                yd3 yd3Var = this.f18915b;
                switch (i7) {
                    case 0:
                        lb1 lb1Var2 = yd3Var.f19604b;
                        return (lb1Var2 == null || (r42VarArrChildSerializers = lb1Var2.childSerializers()) == null) ? im4.f7312c : r42VarArrChildSerializers;
                    case 1:
                        lb1 lb1Var3 = yd3Var.f19604b;
                        if (lb1Var3 == null || (r42VarArrTypeParametersSerializers = lb1Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(r42VarArrTypeParametersSerializers.length);
                            for (r42 r42Var : r42VarArrTypeParametersSerializers) {
                                arrayList.add(r42Var.getDescriptor());
                            }
                        }
                        return tx3.m10182j(arrayList);
                    default:
                        return Integer.valueOf(AbstractC2606oe.m8053H(yd3Var, (ww3[]) yd3Var.f19612j.getValue()));
                }
            }
        });
    }

    @Override // p000.InterfaceC2716qu
    /* JADX INFO: renamed from: a */
    public final Set mo9407a() {
        return this.f19610h.keySet();
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: b */
    public final boolean mo350b() {
        return false;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: c */
    public final int mo351c(String str) {
        str.getClass();
        Integer num = (Integer) this.f19610h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: d */
    public final int mo352d() {
        return this.f19605c;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: e */
    public final String mo353e(int i) {
        return this.f19607e[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yd3) {
            ww3 ww3Var = (ww3) obj;
            if (this.f19603a.equals(ww3Var.mo356h()) && Arrays.equals((ww3[]) this.f19612j.getValue(), (ww3[]) ((yd3) obj).f19612j.getValue())) {
                int iMo352d = ww3Var.mo352d();
                int i = this.f19605c;
                if (i == iMo352d) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (nz1.m7903b(mo355g(i2).mo356h(), ww3Var.mo355g(i2).mo356h()) && nz1.m7903b(mo355g(i2).getKind(), ww3Var.mo355g(i2).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: f */
    public final List mo354f(int i) {
        List list = this.f19608f[i];
        return list == null ? mr0.f10746a : list;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: g */
    public ww3 mo355g(int i) {
        return ((r42[]) this.f19611i.getValue())[i].getDescriptor();
    }

    @Override // p000.ww3
    public final List getAnnotations() {
        return mr0.f10746a;
    }

    @Override // p000.ww3
    public yk3 getKind() {
        return d84.f3509o;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: h */
    public final String mo356h() {
        return this.f19603a;
    }

    public int hashCode() {
        return ((Number) this.f19613k.getValue()).intValue();
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: i */
    public final boolean mo357i(int i) {
        return this.f19609g[i];
    }

    @Override // p000.ww3
    public boolean isInline() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m11591j(String str, boolean z) {
        str.getClass();
        int i = this.f19606d + 1;
        this.f19606d = i;
        String[] strArr = this.f19607e;
        strArr[i] = str;
        this.f19609g[i] = z;
        this.f19608f[i] = null;
        if (i == this.f19605c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.f19610h = map;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m11592k(e32 e32Var) {
        int i = this.f19606d;
        List[] listArr = this.f19608f;
        List arrayList = listArr[i];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            listArr[this.f19606d] = arrayList;
        }
        arrayList.add(e32Var);
    }

    public String toString() {
        return AbstractC2606oe.m8079d0(this);
    }
}
