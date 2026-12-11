package io.ktor.util.collections;

import io.ktor.utils.p007io.InternalAPI;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p000.n91;
import p000.nr0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@InternalAPI
public final class CopyOnWriteHashMap<K, V> {
    private static final /* synthetic */ AtomicReferenceFieldUpdater current$FU = AtomicReferenceFieldUpdater.newUpdater(CopyOnWriteHashMap.class, Object.class, "current");
    private volatile /* synthetic */ Object current = nr0.f11321a;

    public final V computeIfAbsent(K k, n91 n91Var) {
        k.getClass();
        n91Var.getClass();
        while (true) {
            Map map = (Map) this.current;
            V v = (V) map.get(k);
            if (v != null) {
                return v;
            }
            HashMap map2 = new HashMap(map);
            V v2 = (V) n91Var.invoke(k);
            map2.put(k, v2);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = current$FU;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, map, map2)) {
                if (atomicReferenceFieldUpdater.get(this) != map) {
                }
            }
            return v2;
        }
    }

    public final V get(K k) {
        k.getClass();
        return (V) ((Map) this.current).get(k);
    }

    public final V put(K k, V v) {
        k.getClass();
        v.getClass();
        while (true) {
            Map map = (Map) this.current;
            if (map.get(k) == v) {
                return v;
            }
            HashMap map2 = new HashMap(map);
            V v2 = (V) map2.put(k, v);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = current$FU;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, map, map2)) {
                if (atomicReferenceFieldUpdater.get(this) != map) {
                }
            }
            return v2;
        }
    }

    public final V remove(K k) {
        k.getClass();
        while (true) {
            Map map = (Map) this.current;
            if (map.get(k) == null) {
                return null;
            }
            HashMap map2 = new HashMap(map);
            V v = (V) map2.remove(k);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = current$FU;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, map, map2)) {
                if (atomicReferenceFieldUpdater.get(this) != map) {
                }
            }
            return v;
        }
    }

    public final void set(K k, V v) {
        k.getClass();
        v.getClass();
        put(k, v);
    }
}
