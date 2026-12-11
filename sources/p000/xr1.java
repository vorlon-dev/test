package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xr1 extends br1 implements Set {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f19133c = 0;

    /* JADX INFO: renamed from: b */
    public transient ir1 f19134b;

    /* JADX INFO: renamed from: h */
    public static int m11374h(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            jd1.m6443o(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: i */
    public static xr1 m11375i(int i, Object... objArr) {
        if (i == 0) {
            return bn3.f1643y;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new s34(obj);
        }
        int iM11374h = m11374h(i);
        Object[] objArr2 = new Object[iM11374h];
        int i2 = iM11374h - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                C0522cg.m1954n(n32.m7629e(i5, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iM10775p = vx5.m10775p(iHashCode);
            while (true) {
                int i6 = iM10775p & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM10775p++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new s34(obj4);
        }
        if (m11374h(i4) < iM11374h / 2) {
            return m11375i(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new bn3(i3, i2, i4, objArr, objArr2);
    }

    /* JADX INFO: renamed from: j */
    public static xr1 m11376j(Collection collection) {
        if ((collection instanceof xr1) && !(collection instanceof SortedSet)) {
            xr1 xr1Var = (xr1) collection;
            if (!xr1Var.mo425f()) {
                return xr1Var;
            }
        }
        Object[] array = collection.toArray();
        return m11375i(array.length, array);
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: a */
    public ir1 mo1612a() {
        ir1 ir1Var = this.f19134b;
        if (ir1Var != null) {
            return ir1Var;
        }
        ir1 ir1VarMo1584k = mo1584k();
        this.f19134b = ir1VarMo1584k;
        return ir1VarMo1584k;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof xr1) && (this instanceof bn3) && (((xr1) obj) instanceof bn3) && ((bn3) this).f1645e != obj.hashCode()) {
            return false;
        }
        return oq4.m8598h(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return oq4.m8610t(this);
    }

    /* JADX INFO: renamed from: k */
    public ir1 mo1584k() {
        Object[] array = toArray(br1.f1686a);
        fr1 fr1Var = ir1.f7484b;
        return ir1.m5731h(array.length, array);
    }
}
