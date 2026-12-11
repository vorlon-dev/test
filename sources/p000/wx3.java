package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wx3 implements zo1 {
    public static final C2979a Companion = new C2979a(null);

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f18592a;

    public wx3(List<? extends yx3> list) {
        list.getClass();
        this.f18592a = new LinkedHashMap();
        for (yx3 yx3Var : list) {
            for (Class cls : yx3Var.f20108a) {
                boolean zContainsKey = this.f18592a.containsKey(cls);
                LinkedHashMap linkedHashMap = this.f18592a;
                if (zContainsKey) {
                    Object obj = linkedHashMap.get(cls);
                    obj.getClass();
                    ((List) obj).add(yx3Var);
                } else {
                    linkedHashMap.put(cls, i10.m4764q0(yx3Var));
                }
            }
        }
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: a */
    public final Object mo3527a(Class cls) throws Exception {
        Object objM11108c = m11108c(cls);
        if (objM11108c != null) {
            return objM11108c;
        }
        throw new Exception("Service " + cls + " could not be instantiated");
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m11107b(Class cls) {
        ArrayList arrayList;
        synchronized (this.f18592a) {
            try {
                arrayList = new ArrayList();
                if (this.f18592a.containsKey(cls)) {
                    LinkedHashMap linkedHashMap = this.f18592a;
                    linkedHashMap.getClass();
                    Object obj = linkedHashMap.get(cls);
                    obj.getClass();
                    for (yx3 yx3Var : (List) obj) {
                        Object objMo1291a = yx3Var.mo1291a(this);
                        if (objMo1291a == null) {
                            throw new Exception("Could not instantiate service: " + yx3Var);
                        }
                        arrayList.add(objMo1291a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final Object m11108c(Class cls) {
        Object objMo1291a;
        yx3 yx3Var;
        synchronized (this.f18592a) {
            List list = (List) this.f18592a.get(cls);
            objMo1291a = (list == null || (yx3Var = (yx3) h10.m4368J0(list)) == null) ? null : yx3Var.mo1291a(this);
        }
        return objMo1291a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11109d(Class cls) {
        boolean zContainsKey;
        synchronized (this.f18592a) {
            zContainsKey = this.f18592a.containsKey(cls);
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: wx3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2979a {
        public /* synthetic */ C2979a(si0 si0Var) {
            this();
        }

        private C2979a() {
        }
    }
}
