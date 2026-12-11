package p000;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bg1 extends AbstractC2855u {

    /* JADX INFO: renamed from: a */
    public final r42 f1512a;

    /* JADX INFO: renamed from: b */
    public final r42 f1513b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f1514c;

    /* JADX INFO: renamed from: d */
    public final ag1 f1515d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bg1(r42 r42Var, r42 r42Var2, int i) {
        this(r42Var, r42Var2, (byte) 0);
        this.f1514c = i;
        r42Var.getClass();
        r42Var2.getClass();
        switch (i) {
            case 1:
                this(r42Var, r42Var2, (byte) 0);
                ww3 descriptor = r42Var.getDescriptor();
                ww3 descriptor2 = r42Var2.getDescriptor();
                descriptor.getClass();
                descriptor2.getClass();
                this.f1515d = new ag1("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
                break;
            default:
                ww3 descriptor3 = r42Var.getDescriptor();
                ww3 descriptor4 = r42Var2.getDescriptor();
                descriptor3.getClass();
                descriptor4.getClass();
                this.f1515d = new ag1("kotlin.collections.HashMap", descriptor3, descriptor4);
                break;
        }
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: a */
    public final Object mo334a() {
        switch (this.f1514c) {
            case 0:
                return new HashMap();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: b */
    public final int mo335b(Object obj) {
        int size;
        switch (this.f1514c) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                size = map.size();
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                size = linkedHashMap.size();
                break;
        }
        return size * 2;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: c */
    public final Iterator mo336c(Object obj) {
        switch (this.f1514c) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.entrySet().iterator();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.entrySet().iterator();
        }
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        switch (this.f1514c) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.size();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.size();
        }
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        ww3 descriptor = getDescriptor();
        r42 r42Var = this.f1512a;
        o50 o50Var = p50.Companion;
        Object objMo3035x = p50Var.mo3035x(descriptor, i, r42Var, null);
        int iMo6241v = p50Var.mo6241v(getDescriptor());
        if (iMo6241v != i + 1) {
            C0522cg.m1951k(n32.m7628d(i, iMo6241v, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objMo3035x);
        r42 r42Var2 = this.f1513b;
        map.put(objMo3035x, (!zContainsKey || (r42Var2.getDescriptor().getKind() instanceof sf3)) ? p50Var.mo3035x(getDescriptor(), iMo6241v, r42Var2, null) : p50Var.mo3035x(getDescriptor(), iMo6241v, r42Var2, jh2.m6504J(map, objMo3035x)));
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        switch (this.f1514c) {
            case 0:
                throw null;
            default:
                throw null;
        }
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        switch (this.f1514c) {
            case 0:
                break;
        }
        return this.f1515d;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: h */
    public final Object mo339h(Object obj) {
        switch (this.f1514c) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                return map;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                return linkedHashMap;
        }
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        mo337d(obj);
        ww3 descriptor = getDescriptor();
        descriptor.getClass();
        q50 q50VarMo10107c = ((y64) tr0Var).mo10107c(descriptor);
        Iterator itMo336c = mo336c(obj);
        int i = 0;
        while (itMo336c.hasNext()) {
            Map.Entry entry = (Map.Entry) itMo336c.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            y64 y64Var = (y64) q50VarMo10107c;
            y64Var.m11501y(getDescriptor(), i, this.f1512a, key);
            i += 2;
            y64Var.m11501y(getDescriptor(), i2, this.f1513b, value);
        }
        q50VarMo10107c.mo9036b(descriptor);
    }

    public bg1(r42 r42Var, r42 r42Var2, byte b) {
        this.f1512a = r42Var;
        this.f1513b = r42Var2;
    }
}
