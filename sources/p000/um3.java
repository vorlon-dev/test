package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class um3 extends ir1 {

    /* JADX INFO: renamed from: e */
    public static final um3 f17079e = new um3(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f17080c;

    /* JADX INFO: renamed from: d */
    public final transient int f17081d;

    public um3(int i, Object[] objArr) {
        this.f17080c = objArr;
        this.f17081d = i;
    }

    @Override // p000.ir1, p000.br1
    /* JADX INFO: renamed from: b */
    public final int mo1579b(int i, Object[] objArr) {
        Object[] objArr2 = this.f17080c;
        int i2 = this.f17081d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: c */
    public final Object[] mo1580c() {
        return this.f17080c;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: d */
    public final int mo1581d() {
        return this.f17081d;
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

    @Override // java.util.List
    public final Object get(int i) {
        jd1.m6446r(i, this.f17081d);
        Object obj = this.f17080c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17081d;
    }
}
