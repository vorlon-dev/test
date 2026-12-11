package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dj5 extends id5 {

    /* JADX INFO: renamed from: v */
    public static final dj5 f3742v = new dj5(0, new Object[0]);

    /* JADX INFO: renamed from: e */
    public final transient Object[] f3743e;

    /* JADX INFO: renamed from: f */
    public final transient int f3744f;

    public dj5(int i, Object[] objArr) {
        super(1);
        this.f3743e = objArr;
        this.f3744f = i;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: a */
    public final int mo3122a() {
        return this.f3744f;
    }

    @Override // p000.id5, p000.m85
    /* JADX INFO: renamed from: b */
    public final int mo3123b(Object[] objArr) {
        Object[] objArr2 = this.f3743e;
        int i = this.f3744f;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: c */
    public final int mo3124c() {
        return 0;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: g */
    public final Object[] mo3125g() {
        return this.f3743e;
    }

    @Override // java.util.List
    public final Object get(int i) {
        oq4.m8588a0(i, this.f3744f);
        Object obj = this.f3743e[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3744f;
    }
}
