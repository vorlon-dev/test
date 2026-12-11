package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bn3 extends xr1 {

    /* JADX INFO: renamed from: x */
    public static final Object[] f1642x;

    /* JADX INFO: renamed from: y */
    public static final bn3 f1643y;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f1644d;

    /* JADX INFO: renamed from: e */
    public final transient int f1645e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f1646f;

    /* JADX INFO: renamed from: v */
    public final transient int f1647v;

    /* JADX INFO: renamed from: w */
    public final transient int f1648w;

    static {
        Object[] objArr = new Object[0];
        f1642x = objArr;
        f1643y = new bn3(0, 0, 0, objArr, objArr);
    }

    public bn3(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.f1644d = objArr;
        this.f1645e = i;
        this.f1646f = objArr2;
        this.f1647v = i2;
        this.f1648w = i3;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: b */
    public final int mo1579b(int i, Object[] objArr) {
        Object[] objArr2 = this.f1644d;
        int i2 = this.f1648w;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: c */
    public final Object[] mo1580c() {
        return this.f1644d;
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f1646f;
            if (objArr.length != 0) {
                int iM10776q = vx5.m10776q(obj);
                while (true) {
                    int i = iM10776q & this.f1647v;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM10776q = i + 1;
                }
            }
        }
        return false;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: d */
    public final int mo1581d() {
        return this.f1648w;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: e */
    public final int mo1582e() {
        return 0;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        return false;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: g */
    public final mo4 iterator() {
        return mo1612a().listIterator(0);
    }

    @Override // p000.xr1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f1645e;
    }

    @Override // p000.xr1
    /* JADX INFO: renamed from: k */
    public final ir1 mo1584k() {
        return ir1.m5731h(this.f1648w, this.f1644d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f1648w;
    }
}
