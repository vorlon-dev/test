package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yw3 implements ww3, InterfaceC2716qu {

    /* JADX INFO: renamed from: a */
    public final String f20082a;

    /* JADX INFO: renamed from: b */
    public final yk3 f20083b;

    /* JADX INFO: renamed from: c */
    public final int f20084c;

    /* JADX INFO: renamed from: d */
    public final List f20085d;

    /* JADX INFO: renamed from: e */
    public final HashSet f20086e;

    /* JADX INFO: renamed from: f */
    public final String[] f20087f;

    /* JADX INFO: renamed from: g */
    public final ww3[] f20088g;

    /* JADX INFO: renamed from: h */
    public final List[] f20089h;

    /* JADX INFO: renamed from: i */
    public final boolean[] f20090i;

    /* JADX INFO: renamed from: j */
    public final Map f20091j;

    /* JADX INFO: renamed from: k */
    public final ww3[] f20092k;

    /* JADX INFO: renamed from: l */
    public final bb4 f20093l;

    public yw3(String str, yk3 yk3Var, int i, List list, C1408ez c1408ez) {
        this.f20082a = str;
        this.f20083b = yk3Var;
        this.f20084c = i;
        this.f20085d = c1408ez.f4682b;
        ArrayList arrayList = c1408ez.f4683c;
        arrayList.getClass();
        HashSet hashSet = new HashSet(jh2.m6505K(j10.m6215t0(arrayList, 12)));
        h10.m4384Z0(arrayList, hashSet);
        this.f20086e = hashSet;
        int i2 = 0;
        this.f20087f = (String[]) arrayList.toArray(new String[0]);
        this.f20088g = tx3.m10182j(c1408ez.f4685e);
        this.f20089h = (List[]) c1408ez.f4686f.toArray(new List[0]);
        ArrayList arrayList2 = c1408ez.f4687g;
        arrayList2.getClass();
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            zArr[i3] = ((Boolean) it.next()).booleanValue();
            i3++;
        }
        this.f20090i = zArr;
        String[] strArr = this.f20087f;
        strArr.getClass();
        C2518me c2518me = new C2518me(new C2465le(strArr, i2), 1);
        ArrayList arrayList3 = new ArrayList(j10.m6215t0(c2518me, 10));
        Iterator it2 = c2518me.iterator();
        while (true) {
            wo0 wo0Var = (wo0) it2;
            if (!wo0Var.f18481b.hasNext()) {
                this.f20091j = jh2.m6513S(arrayList3);
                this.f20092k = tx3.m10182j(list);
                this.f20093l = new bb4(new C2465le(this, 23));
                return;
            }
            hw1 hw1Var = (hw1) wo0Var.next();
            arrayList3.add(new c93(hw1Var.f6828b, Integer.valueOf(hw1Var.f6827a)));
        }
    }

    @Override // p000.InterfaceC2716qu
    /* JADX INFO: renamed from: a */
    public final Set mo9407a() {
        return this.f20086e;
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
        Integer num = (Integer) this.f20091j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: d */
    public final int mo352d() {
        return this.f20084c;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: e */
    public final String mo353e(int i) {
        return this.f20087f[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yw3) {
            ww3 ww3Var = (ww3) obj;
            if (this.f20082a.equals(ww3Var.mo356h()) && Arrays.equals(this.f20092k, ((yw3) obj).f20092k)) {
                int iMo352d = ww3Var.mo352d();
                int i = this.f20084c;
                if (i == iMo352d) {
                    for (int i2 = 0; i2 < i; i2++) {
                        ww3[] ww3VarArr = this.f20088g;
                        if (nz1.m7903b(ww3VarArr[i2].mo356h(), ww3Var.mo355g(i2).mo356h()) && nz1.m7903b(ww3VarArr[i2].getKind(), ww3Var.mo355g(i2).getKind())) {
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
        return this.f20089h[i];
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: g */
    public final ww3 mo355g(int i) {
        return this.f20088g[i];
    }

    @Override // p000.ww3
    public final List getAnnotations() {
        return this.f20085d;
    }

    @Override // p000.ww3
    public final yk3 getKind() {
        return this.f20083b;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: h */
    public final String mo356h() {
        return this.f20082a;
    }

    public final int hashCode() {
        return ((Number) this.f20093l.getValue()).intValue();
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: i */
    public final boolean mo357i(int i) {
        return this.f20090i[i];
    }

    @Override // p000.ww3
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return AbstractC2606oe.m8079d0(this);
    }
}
