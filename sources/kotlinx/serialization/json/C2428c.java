package kotlinx.serialization.json;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import p000.dx3;
import p000.h10;
import p000.h32;
import p000.h42;
import p000.nz1;
import p000.ui1;

/* JADX INFO: renamed from: kotlinx.serialization.json.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3(with = h32.class)
public final class C2428c extends AbstractC2427b implements Map<String, AbstractC2427b>, h42 {
    public static final JsonObject$Companion Companion = new JsonObject$Companion();

    /* JADX INFO: renamed from: a */
    public final Map f9378a;

    public C2428c(Map map) {
        map.getClass();
        this.f9378a = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC2427b compute(String str, BiFunction<? super String, ? super AbstractC2427b, ? extends AbstractC2427b> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC2427b computeIfAbsent(String str, Function<? super String, ? extends AbstractC2427b> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC2427b computeIfPresent(String str, BiFunction<? super String, ? super AbstractC2427b, ? extends AbstractC2427b> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.f9378a.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof AbstractC2427b)) {
            return false;
        }
        return this.f9378a.containsValue((AbstractC2427b) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, AbstractC2427b>> entrySet() {
        return this.f9378a.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return nz1.m7903b(this.f9378a, obj);
    }

    @Override // java.util.Map
    public final AbstractC2427b get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (AbstractC2427b) this.f9378a.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f9378a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f9378a.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.f9378a.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC2427b merge(String str, AbstractC2427b abstractC2427b, BiFunction<? super AbstractC2427b, ? super AbstractC2427b, ? extends AbstractC2427b> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC2427b put(String str, AbstractC2427b abstractC2427b) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends AbstractC2427b> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC2427b putIfAbsent(String str, AbstractC2427b abstractC2427b) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final AbstractC2427b remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC2427b replace(String str, AbstractC2427b abstractC2427b) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super AbstractC2427b, ? extends AbstractC2427b> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f9378a.size();
    }

    public final String toString() {
        return h10.m4367I0(this.f9378a.entrySet(), ",", "{", "}", new ui1(28), 24);
    }

    @Override // java.util.Map
    public final Collection<AbstractC2427b> values() {
        return this.f9378a.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, AbstractC2427b abstractC2427b, AbstractC2427b abstractC2427b2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
