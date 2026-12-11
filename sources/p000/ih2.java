package p000;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ih2 extends AbstractMap {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7215a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f7216b;

    /* JADX INFO: renamed from: c */
    public final Object f7217c;

    public ih2(Map map, hh2 hh2Var) {
        map.getClass();
        this.f7216b = map;
        this.f7217c = hh2Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4941a() {
        w95.m10936c(m4942b());
    }

    /* JADX INFO: renamed from: b */
    public final Iterator m4942b() {
        int i = this.f7215a;
        Object obj = this.f7216b;
        switch (i) {
            case 0:
                Iterator it = ((Map) obj).entrySet().iterator();
                hh2 hh2Var = (hh2) this.f7217c;
                hh2Var.getClass();
                return new o02(it, new eh2(hh2Var, 1));
            default:
                return ((Iterable) obj).iterator();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        switch (this.f7215a) {
            case 0:
                ((Map) this.f7216b).clear();
                break;
            default:
                m4941a();
                break;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.f7215a) {
            case 0:
                return ((Map) this.f7216b).containsKey(obj);
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C1504h1(this, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        int i = this.f7215a;
        Object obj2 = this.f7217c;
        switch (i) {
            case 0:
                Map map = (Map) this.f7216b;
                Object obj3 = map.get(obj);
                if (obj3 != null || map.containsKey(obj)) {
                    return ((hh2) obj2).mo3407e(obj, obj3);
                }
                return null;
            default:
                if (!(obj instanceof sk3)) {
                    return null;
                }
                sk3 sk3Var = (sk3) obj;
                el4 el4Var = (el4) ((fl4) obj2).f5125a.get(sk3Var.f15505a);
                if (el4Var == null || !el4Var.f4461a.equals(sk3Var)) {
                    return null;
                }
                return el4Var.f4462b;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        switch (this.f7215a) {
            case 0:
                return ((Map) this.f7216b).keySet();
            default:
                return super.keySet();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        switch (this.f7215a) {
            case 0:
                Map map = (Map) this.f7216b;
                if (map.containsKey(obj)) {
                    return ((hh2) this.f7217c).mo3407e(obj, map.remove(obj));
                }
                return null;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        switch (this.f7215a) {
            case 0:
                return ((Map) this.f7216b).size();
            default:
                return ((fl4) this.f7217c).f5125a.size();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        switch (this.f7215a) {
            case 0:
                return new C2857u1(this);
            default:
                return super.values();
        }
    }

    public ih2(fl4 fl4Var, Collection collection) {
        this.f7217c = fl4Var;
        this.f7216b = collection;
    }
}
