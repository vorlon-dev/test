package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lm2 implements al1, om1 {

    /* JADX INFO: renamed from: a */
    public final String f10079a;

    /* JADX INFO: renamed from: b */
    public final lo1 f10080b;

    /* JADX INFO: renamed from: c */
    public final qt0 f10081c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f10082d;

    /* JADX INFO: renamed from: e */
    public boolean f10083e;

    public lm2(String str, lo1 lo1Var) {
        this.f10079a = str;
        this.f10080b = lo1Var;
        this.f10081c = new qt0();
        this.f10082d = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m7273a(fm2 fm2Var, String str) {
        Object next;
        fm2Var.getClass();
        synchronized (this.f10082d) {
            try {
                Iterator it = this.f10082d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!nz1.m7903b(((fm2) next).getId(), fm2Var.getId()));
                fm2 fm2Var2 = (fm2) next;
                if (fm2Var2 != null) {
                    m7281m(fm2Var2, str);
                }
                m7274b(fm2Var, str, null);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7274b(fm2 fm2Var, String str, Integer num) {
        synchronized (this.f10082d) {
            ArrayList arrayList = this.f10082d;
            try {
                if (num != null) {
                    arrayList.add(num.intValue(), fm2Var);
                } else {
                    arrayList.add(fm2Var);
                }
                fm2Var.getClass();
                fm2Var.f5137d.mo237d(this);
                m7279k();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f10081c.m9398a(new hm2(fm2Var, str));
    }

    /* JADX INFO: renamed from: e */
    public final void m7275e(String str) {
        List<fm2> listM4386b1 = h10.m4386b1(this.f10082d);
        synchronized (this.f10082d) {
            this.f10082d.clear();
            m7279k();
            Unit unit = Unit.INSTANCE;
        }
        for (fm2 fm2Var : listM4386b1) {
            fm2Var.getClass();
            fm2Var.f5137d.m9400e(this);
            this.f10081c.m9398a(new im2(fm2Var, str));
        }
    }

    /* JADX INFO: renamed from: f */
    public final fm2 m7276f(String str) {
        Object next;
        str.getClass();
        Iterator it = this.f10082d.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (nz1.m7903b(((fm2) next).getId(), str)) {
                return (fm2) next;
            }
        }
        next = null;
        return (fm2) next;
    }

    /* JADX INFO: renamed from: i */
    public final List m7277i() {
        List listM4386b1;
        synchronized (this.f10082d) {
            listM4386b1 = h10.m4386b1(this.f10082d);
        }
        return listM4386b1;
    }

    /* JADX INFO: renamed from: j */
    public final void m7278j() {
        lo1 lo1Var;
        if (this.f10079a == null || (lo1Var = this.f10080b) == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray((String) ((jf3) lo1Var).m6470a("OneSignal", "MODEL_STORE_" + this.f10079a, String.class, "[]"));
        synchronized (this.f10082d) {
            try {
                boolean zIsEmpty = this.f10082d.isEmpty();
                for (int length = jSONArray.length() - 1; -1 < length; length--) {
                    fm2 fm2VarMo7073g = mo7073g(jSONArray.getJSONObject(length));
                    if (fm2VarMo7073g != null) {
                        ArrayList arrayList = this.f10082d;
                        if (arrayList == null || !arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (nz1.m7903b(((fm2) it.next()).getId(), fm2VarMo7073g.getId())) {
                                        String str = "ModelStore<" + this.f10079a + ">: load - operation.id: " + fm2VarMo7073g.getId() + " already exists in the store.";
                                        qd2 qd2Var = qd2.f14085a;
                                        qd2.m9188c(gc2.DEBUG, str, null);
                                        break;
                                    }
                                }
                            }
                        }
                        this.f10082d.add(0, fm2VarMo7073g);
                        fm2VarMo7073g.f5137d.mo237d(this);
                        break;
                    }
                }
                this.f10083e = true;
                if (!zIsEmpty) {
                    m7279k();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7279k() {
        if (this.f10079a == null || this.f10080b == null || !this.f10083e) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f10082d) {
            try {
                for (fm2 fm2Var : this.f10082d) {
                    jSONArray.put(mo1878o(fm2Var, fm2Var.m3689F()));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        lo1 lo1Var = this.f10080b;
        String str = "MODEL_STORE_" + this.f10079a;
        String string = jSONArray.toString();
        jf3 jf3Var = (jf3) lo1Var;
        jf3Var.getClass();
        jf3Var.m6472c("OneSignal", str, string);
    }

    /* JADX INFO: renamed from: l */
    public final void m7280l(String str, String str2) {
        Object next;
        str.getClass();
        synchronized (this.f10082d) {
            try {
                Iterator it = this.f10082d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!nz1.m7903b(((fm2) next).getId(), str));
                fm2 fm2Var = (fm2) next;
                if (fm2Var == null) {
                    return;
                }
                m7281m(fm2Var, str2);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m7281m(fm2 fm2Var, String str) {
        synchronized (this.f10082d) {
            this.f10082d.remove(fm2Var);
            fm2Var.f5137d.m9400e(this);
            m7279k();
            Unit unit = Unit.INSTANCE;
        }
        this.f10081c.m9398a(new km2(fm2Var, str));
    }

    /* JADX INFO: renamed from: n */
    public void mo1877n(String str, ArrayList arrayList) {
        synchronized (arrayList) {
            try {
                m7275e(str);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m7273a((fm2) it.next(), str);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public lm2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ lm2(String str, lo1 lo1Var, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : lo1Var);
    }

    /* JADX INFO: renamed from: o */
    public JSONObject mo1878o(fm2 fm2Var, JSONObject jSONObject) {
        return jSONObject;
    }
}
