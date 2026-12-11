package p000;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class af2 {

    /* JADX INFO: renamed from: a */
    public final int f260a;

    /* JADX INFO: renamed from: b */
    public final kd1 f261b;

    /* JADX INFO: renamed from: c */
    public final jg1 f262c;

    /* JADX INFO: renamed from: d */
    public int f263d;

    /* JADX INFO: renamed from: e */
    public int f264e;

    /* JADX INFO: renamed from: f */
    public int f265f;

    public af2(int i) {
        this.f260a = i;
        if (i <= 0) {
            C0522cg.m1952l("maxSize <= 0");
            throw null;
        }
        this.f261b = new kd1(14);
        this.f262c = new jg1(20);
    }

    /* JADX INFO: renamed from: a */
    public Object mo345a(Object obj) {
        obj.getClass();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final Object m346b(Object obj) {
        Object objPut;
        obj.getClass();
        synchronized (this.f262c) {
            kd1 kd1Var = this.f261b;
            kd1Var.getClass();
            Object obj2 = ((LinkedHashMap) kd1Var.f9110b).get(obj);
            if (obj2 != null) {
                this.f264e++;
                return obj2;
            }
            this.f265f++;
            Object objMo345a = mo345a(obj);
            if (objMo345a == null) {
                return null;
            }
            synchronized (this.f262c) {
                try {
                    kd1 kd1Var2 = this.f261b;
                    kd1Var2.getClass();
                    objPut = ((LinkedHashMap) kd1Var2.f9110b).put(obj, objMo345a);
                    if (objPut != null) {
                        kd1 kd1Var3 = this.f261b;
                        kd1Var3.getClass();
                        ((LinkedHashMap) kd1Var3.f9110b).put(obj, objPut);
                    } else {
                        this.f263d++;
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objPut != null) {
                return objPut;
            }
            m348d(this.f260a);
            return objMo345a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m347c(Object obj, Object obj2) {
        Object objPut;
        obj.getClass();
        synchronized (this.f262c) {
            try {
                this.f263d++;
                kd1 kd1Var = this.f261b;
                kd1Var.getClass();
                objPut = ((LinkedHashMap) kd1Var.f9110b).put(obj, obj2);
                if (objPut != null) {
                    this.f263d--;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        m348d(this.f260a);
        return objPut;
    }

    /* JADX INFO: renamed from: d */
    public final void m348d(int i) {
        while (true) {
            synchronized (this.f262c) {
                try {
                    if (this.f263d < 0 || (((LinkedHashMap) this.f261b.f9110b).isEmpty() && this.f263d != 0)) {
                        break;
                    }
                    if (this.f263d > i && !((LinkedHashMap) this.f261b.f9110b).isEmpty()) {
                        Set setEntrySet = ((LinkedHashMap) this.f261b.f9110b).entrySet();
                        setEntrySet.getClass();
                        Map.Entry entry = (Map.Entry) h10.m4363E0(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        kd1 kd1Var = this.f261b;
                        kd1Var.getClass();
                        key.getClass();
                        ((LinkedHashMap) kd1Var.f9110b).remove(key);
                        int i2 = this.f263d;
                        value.getClass();
                        this.f263d = i2 - 1;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public final String toString() {
        String str;
        synchronized (this.f262c) {
            try {
                int i = this.f264e;
                int i2 = this.f265f + i;
                str = "LruCache[maxSize=" + this.f260a + ",hits=" + this.f264e + ",misses=" + this.f265f + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
