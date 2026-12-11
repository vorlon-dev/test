package io.ktor.util;

import io.ktor.utils.p007io.InternalAPI;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p000.h10;
import p000.i42;
import p000.nz1;
import p000.t93;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@InternalAPI
public final class CaseInsensitiveSet implements Set<String>, i42 {
    private final CaseInsensitiveMap<Boolean> backingMap;

    public CaseInsensitiveSet() {
        this.backingMap = new CaseInsensitiveMap<>();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(String str) {
        str.getClass();
        if (this.backingMap.containsKey((Object) str)) {
            return false;
        }
        this.backingMap.put(str, Boolean.TRUE);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection<? extends String> collection) {
        collection.getClass();
        Iterator<? extends String> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.backingMap.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return contains((String) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        collection.getClass();
        return this.backingMap.keySet().containsAll(collection);
    }

    public int getSize() {
        return this.backingMap.size();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator<String> iterator() {
        return this.backingMap.keySet().iterator();
    }

    public boolean remove(String str) {
        str.getClass();
        return nz1.m7903b(this.backingMap.remove((Object) str), Boolean.TRUE);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        collection.getClass();
        return this.backingMap.keySet().removeAll(h10.m4391g1(collection));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        collection.getClass();
        return this.backingMap.keySet().retainAll(h10.m4391g1(collection));
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        return (T[]) t93.m9958B(this, tArr);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return t93.m9957A(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CaseInsensitiveSet(Iterable<String> iterable) {
        this();
        iterable.getClass();
        h10.m4392v0(iterable, this);
    }

    public boolean contains(String str) {
        str.getClass();
        return this.backingMap.containsKey((Object) str);
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof String) {
            return remove((String) obj);
        }
        return false;
    }
}
