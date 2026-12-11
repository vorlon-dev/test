package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class il5 extends zj5 {

    /* JADX INFO: renamed from: e */
    public static final il5 f7297e = new il5(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f7298c;

    /* JADX INFO: renamed from: d */
    public final transient int f7299d;

    public il5(int i, Object[] objArr) {
        this.f7298c = objArr;
        this.f7299d = i;
    }

    @Override // p000.zj5, p000.lj5
    /* JADX INFO: renamed from: a */
    public final int mo4962a(Object[] objArr) {
        Object[] objArr2 = this.f7298c;
        int i = this.f7299d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: b */
    public final int mo4963b() {
        return this.f7299d;
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: c */
    public final int mo4964c() {
        return 0;
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: d */
    public final Object[] mo4965d() {
        return this.f7298c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rl5.m9568E(i, this.f7299d);
        Object obj = this.f7298c[i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7299d;
    }
}
