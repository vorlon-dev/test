package p008j$.nio.file;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: j$.nio.file.n */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2210n implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f7777a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Path f7778b;

    public C2210n(Path path) {
        this.f7778b = path;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7777a < this.f7778b.getNameCount();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f7777a >= this.f7778b.getNameCount()) {
            throw new NoSuchElementException();
        }
        Path name = this.f7778b.getName(this.f7777a);
        this.f7777a++;
        return name;
    }
}
