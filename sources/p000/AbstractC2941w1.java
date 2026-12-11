package p000;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: w1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2941w1 extends AbstractList implements List, i42 {
    /* JADX INFO: renamed from: a */
    public abstract int mo213a();

    /* JADX INFO: renamed from: b */
    public abstract Object mo214b(int i);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return mo214b(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo213a();
    }
}
