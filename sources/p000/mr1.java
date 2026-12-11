package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mr1 {

    /* JADX INFO: renamed from: a */
    public Object[] f10747a;

    /* JADX INFO: renamed from: b */
    public int f10748b = 0;

    /* JADX INFO: renamed from: c */
    public lr1 f10749c;

    public mr1(int i) {
        this.f10747a = new Object[i * 2];
    }

    /* JADX INFO: renamed from: a */
    public final zm3 m7545a(boolean z) {
        lr1 lr1Var;
        lr1 lr1Var2;
        if (z && (lr1Var2 = this.f10749c) != null) {
            throw lr1Var2.m7294a();
        }
        zm3 zm3VarM12015f = zm3.m12015f(this.f10748b, this.f10747a, this);
        if (!z || (lr1Var = this.f10749c) == null) {
            return zm3VarM12015f;
        }
        throw lr1Var.m7294a();
    }

    /* JADX INFO: renamed from: b */
    public final void m7546b(Object obj, Object obj2) {
        int i = (this.f10748b + 1) * 2;
        Object[] objArr = this.f10747a;
        if (i > objArr.length) {
            this.f10747a = Arrays.copyOf(objArr, ar1.m1210b(objArr.length, i));
        }
        dc0.m2969J(obj, obj2);
        Object[] objArr2 = this.f10747a;
        int i2 = this.f10748b;
        int i3 = i2 * 2;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.f10748b = i2 + 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m7547c(Set set) {
        if (set != null) {
            int size = (set.size() + this.f10748b) * 2;
            Object[] objArr = this.f10747a;
            if (size > objArr.length) {
                this.f10747a = Arrays.copyOf(objArr, ar1.m1210b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            m7546b(entry.getKey(), entry.getValue());
        }
    }
}
