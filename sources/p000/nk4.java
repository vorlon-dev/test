package p000;

import android.animation.Animator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nk4 implements Cloneable {

    /* JADX INFO: renamed from: H */
    public static final int[] f11213H = {2, 1, 3, 4};

    /* JADX INFO: renamed from: I */
    public static final jk4 f11214I = new jk4(0);

    /* JADX INFO: renamed from: J */
    public static final ThreadLocal f11215J = new ThreadLocal();

    /* JADX INFO: renamed from: F */
    public rl5 f11221F;

    /* JADX INFO: renamed from: x */
    public ArrayList f11231x;

    /* JADX INFO: renamed from: y */
    public ArrayList f11232y;

    /* JADX INFO: renamed from: a */
    public final String f11223a = getClass().getName();

    /* JADX INFO: renamed from: b */
    public long f11224b = -1;

    /* JADX INFO: renamed from: c */
    public final ArrayList f11225c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f11226d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public lb4 f11227e = new lb4(9);

    /* JADX INFO: renamed from: f */
    public lb4 f11228f = new lb4(9);

    /* JADX INFO: renamed from: v */
    public sk4 f11229v = null;

    /* JADX INFO: renamed from: w */
    public final int[] f11230w = f11213H;

    /* JADX INFO: renamed from: z */
    public final ArrayList f11233z = new ArrayList();

    /* JADX INFO: renamed from: A */
    public int f11216A = 0;

    /* JADX INFO: renamed from: B */
    public boolean f11217B = false;

    /* JADX INFO: renamed from: C */
    public boolean f11218C = false;

    /* JADX INFO: renamed from: D */
    public ArrayList f11219D = null;

    /* JADX INFO: renamed from: E */
    public ArrayList f11220E = new ArrayList();

    /* JADX INFO: renamed from: G */
    public jk4 f11222G = f11214I;

    /* JADX INFO: renamed from: d */
    public static void m7763d(lb4 lb4Var, View view, uk4 uk4Var) {
        C1478ge c1478ge = (C1478ge) lb4Var.f9770b;
        C1478ge c1478ge2 = (C1478ge) lb4Var.f9773e;
        SparseArray sparseArray = (SparseArray) lb4Var.f9771c;
        we2 we2Var = (we2) lb4Var.f9772d;
        c1478ge.put(view, uk4Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = cs4.f3237a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (c1478ge2.containsKey(transitionName)) {
                c1478ge2.put(transitionName, null);
            } else {
                c1478ge2.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (we2Var.f18271a) {
                    int i = we2Var.f18274d;
                    long[] jArr = we2Var.f18272b;
                    Object[] objArr = we2Var.f18273c;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        Object obj = objArr[i3];
                        if (obj != lh0.f9938e) {
                            if (i3 != i2) {
                                jArr[i2] = jArr[i3];
                                objArr[i2] = obj;
                                objArr[i3] = null;
                            }
                            i2++;
                        }
                    }
                    we2Var.f18271a = false;
                    we2Var.f18274d = i2;
                }
                if (im4.m4990i(we2Var.f18272b, we2Var.f18274d, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    we2Var.m11003e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) we2Var.m11001c(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    we2Var.m11003e(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static C1478ge m7764p() {
        ThreadLocal threadLocal = f11215J;
        C1478ge c1478ge = (C1478ge) threadLocal.get();
        if (c1478ge != null) {
            return c1478ge;
        }
        C1478ge c1478ge2 = new C1478ge(0);
        threadLocal.set(c1478ge2);
        return c1478ge2;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m7765u(uk4 uk4Var, uk4 uk4Var2, String str) {
        Object obj = uk4Var.f17060a.get(str);
        Object obj2 = uk4Var2.f17060a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: A */
    public void mo7766A(rl5 rl5Var) {
        this.f11221F = rl5Var;
    }

    /* JADX INFO: renamed from: C */
    public void mo7768C(jk4 jk4Var) {
        if (jk4Var == null) {
            this.f11222G = f11214I;
        } else {
            this.f11222G = jk4Var;
        }
    }

    /* JADX INFO: renamed from: E */
    public void mo7770E(long j) {
        this.f11224b = j;
    }

    /* JADX INFO: renamed from: F */
    public final void m7771F() {
        if (this.f11216A == 0) {
            ArrayList arrayList = this.f11219D;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f11219D.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((mk4) arrayList2.get(i)).mo4343a(this);
                }
            }
            this.f11218C = false;
        }
        this.f11216A++;
    }

    /* JADX INFO: renamed from: G */
    public String mo7772G(String str) {
        StringBuilder sbM1381t = ba0.m1381t(str);
        sbM1381t.append(getClass().getSimpleName());
        sbM1381t.append("@");
        sbM1381t.append(Integer.toHexString(hashCode()));
        sbM1381t.append(": ");
        String string = sbM1381t.toString();
        if (this.f11224b != -1) {
            string = n32.m7635k(n32.m7641q(string, "dly("), this.f11224b, ") ");
        }
        ArrayList arrayList = this.f11225c;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f11226d;
        if (size <= 0 && arrayList2.size() <= 0) {
            return string;
        }
        String strConcat = string.concat("tgts(");
        if (arrayList.size() > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (i > 0) {
                    strConcat = strConcat.concat(", ");
                }
                StringBuilder sbM1381t2 = ba0.m1381t(strConcat);
                sbM1381t2.append(arrayList.get(i));
                strConcat = sbM1381t2.toString();
            }
        }
        if (arrayList2.size() > 0) {
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                if (i2 > 0) {
                    strConcat = strConcat.concat(", ");
                }
                StringBuilder sbM1381t3 = ba0.m1381t(strConcat);
                sbM1381t3.append(arrayList2.get(i2));
                strConcat = sbM1381t3.toString();
            }
        }
        return strConcat.concat(")");
    }

    /* JADX INFO: renamed from: a */
    public void m7773a(mk4 mk4Var) {
        if (this.f11219D == null) {
            this.f11219D = new ArrayList();
        }
        this.f11219D.add(mk4Var);
    }

    /* JADX INFO: renamed from: c */
    public void mo7774c(View view) {
        this.f11226d.add(view);
    }

    public void cancel() {
        ArrayList arrayList = this.f11233z;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).cancel();
        }
        ArrayList arrayList2 = this.f11219D;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) this.f11219D.clone();
        int size2 = arrayList3.size();
        for (int i = 0; i < size2; i++) {
            ((mk4) arrayList3.get(i)).mo4341d();
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo5782e(uk4 uk4Var);

    /* JADX INFO: renamed from: f */
    public final void m7775f(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            uk4 uk4Var = new uk4(view);
            if (z) {
                mo5783h(uk4Var);
            } else {
                mo5782e(uk4Var);
            }
            uk4Var.f17062c.add(this);
            mo7776g(uk4Var);
            if (z) {
                m7763d(this.f11227e, view, uk4Var);
            } else {
                m7763d(this.f11228f, view, uk4Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m7775f(viewGroup.getChildAt(i), z);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo5783h(uk4 uk4Var);

    /* JADX INFO: renamed from: i */
    public final void m7777i(ViewGroup viewGroup, boolean z) {
        m7778j(z);
        ArrayList arrayList = this.f11225c;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f11226d;
        if (size <= 0 && arrayList2.size() <= 0) {
            m7775f(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                uk4 uk4Var = new uk4(viewFindViewById);
                if (z) {
                    mo5783h(uk4Var);
                } else {
                    mo5782e(uk4Var);
                }
                uk4Var.f17062c.add(this);
                mo7776g(uk4Var);
                if (z) {
                    m7763d(this.f11227e, viewFindViewById, uk4Var);
                } else {
                    m7763d(this.f11228f, viewFindViewById, uk4Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            uk4 uk4Var2 = new uk4(view);
            if (z) {
                mo5783h(uk4Var2);
            } else {
                mo5782e(uk4Var2);
            }
            uk4Var2.f17062c.add(this);
            mo7776g(uk4Var2);
            if (z) {
                m7763d(this.f11227e, view, uk4Var2);
            } else {
                m7763d(this.f11228f, view, uk4Var2);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m7778j(boolean z) {
        if (z) {
            ((C1478ge) this.f11227e.f9770b).clear();
            ((SparseArray) this.f11227e.f9771c).clear();
            ((we2) this.f11227e.f9772d).m11000a();
        } else {
            ((C1478ge) this.f11228f.f9770b).clear();
            ((SparseArray) this.f11228f.f9771c).clear();
            ((we2) this.f11228f.f9772d).m11000a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public nk4 clone() {
        try {
            nk4 nk4Var = (nk4) super.clone();
            nk4Var.f11220E = new ArrayList();
            nk4Var.f11227e = new lb4(9);
            nk4Var.f11228f = new lb4(9);
            nk4Var.f11231x = null;
            nk4Var.f11232y = null;
            return nk4Var;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public Animator mo5784l(ViewGroup viewGroup, uk4 uk4Var, uk4 uk4Var2) {
        return null;
    }

    /* JADX INFO: renamed from: m */
    public void mo7780m(ViewGroup viewGroup, lb4 lb4Var, lb4 lb4Var2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorMo5784l;
        int i;
        int i2;
        View view;
        uk4 uk4Var;
        Animator animator;
        uk4 uk4Var2;
        C1478ge c1478geM7764p = m7764p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            uk4 uk4Var3 = (uk4) arrayList.get(i3);
            uk4 uk4Var4 = (uk4) arrayList2.get(i3);
            if (uk4Var3 != null && !uk4Var3.f17062c.contains(this)) {
                uk4Var3 = null;
            }
            if (uk4Var4 != null && !uk4Var4.f17062c.contains(this)) {
                uk4Var4 = null;
            }
            if (!(uk4Var3 == null && uk4Var4 == null) && ((uk4Var3 == null || uk4Var4 == null || mo5789s(uk4Var3, uk4Var4)) && (animatorMo5784l = mo5784l(viewGroup, uk4Var3, uk4Var4)) != null)) {
                String str = this.f11223a;
                if (uk4Var4 != null) {
                    view = uk4Var4.f17061b;
                    String[] strArrMo5785q = mo5785q();
                    if (strArrMo5785q != null && strArrMo5785q.length > 0) {
                        uk4Var2 = new uk4(view);
                        uk4 uk4Var5 = (uk4) ((C1478ge) lb4Var2.f9770b).get(view);
                        i = size;
                        if (uk4Var5 != null) {
                            int i4 = 0;
                            while (i4 < strArrMo5785q.length) {
                                String str2 = strArrMo5785q[i4];
                                uk4Var2.f17060a.put(str2, uk4Var5.f17060a.get(str2));
                                i4++;
                                i3 = i3;
                                uk4Var5 = uk4Var5;
                            }
                        }
                        i2 = i3;
                        int i5 = c1478geM7764p.f18035c;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                animator = animatorMo5784l;
                                break;
                            }
                            lk4 lk4Var = (lk4) c1478geM7764p.get((Animator) c1478geM7764p.m10832f(i6));
                            if (lk4Var.f10028c != null && lk4Var.f10026a == view && lk4Var.f10027b.equals(str) && lk4Var.f10028c.equals(uk4Var2)) {
                                animator = null;
                                break;
                            }
                            i6++;
                        }
                    } else {
                        i = size;
                        i2 = i3;
                        animator = animatorMo5784l;
                        uk4Var2 = null;
                    }
                    animatorMo5784l = animator;
                    uk4Var = uk4Var2;
                } else {
                    i = size;
                    i2 = i3;
                    view = uk4Var3.f17061b;
                    uk4Var = null;
                }
                if (animatorMo5784l != null) {
                    ft4 ft4Var = bt4.f1727a;
                    hv4 hv4Var = new hv4(viewGroup);
                    lk4 lk4Var2 = new lk4();
                    lk4Var2.f10026a = view;
                    lk4Var2.f10027b = str;
                    lk4Var2.f10028c = uk4Var;
                    lk4Var2.f10029d = hv4Var;
                    lk4Var2.f10030e = this;
                    c1478geM7764p.put(animatorMo5784l, lk4Var2);
                    this.f11220E.add(animatorMo5784l);
                }
            } else {
                i = size;
                i2 = i3;
            }
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                Animator animator2 = (Animator) this.f11220E.get(sparseIntArray.keyAt(i7));
                animator2.setStartDelay(animator2.getStartDelay() + (((long) sparseIntArray.valueAt(i7)) - Long.MAX_VALUE));
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m7781n() {
        int i = this.f11216A - 1;
        this.f11216A = i;
        if (i == 0) {
            ArrayList arrayList = this.f11219D;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f11219D.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((mk4) arrayList2.get(i2)).mo4340c(this);
                }
            }
            for (int i3 = 0; i3 < ((we2) this.f11227e.f9772d).m11004f(); i3++) {
                View view = (View) ((we2) this.f11227e.f9772d).m11005g(i3);
                if (view != null) {
                    WeakHashMap weakHashMap = cs4.f3237a;
                    view.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < ((we2) this.f11228f.f9772d).m11004f(); i4++) {
                View view2 = (View) ((we2) this.f11228f.f9772d).m11005g(i4);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = cs4.f3237a;
                    view2.setHasTransientState(false);
                }
            }
            this.f11218C = true;
        }
    }

    /* JADX INFO: renamed from: o */
    public final uk4 m7782o(View view, boolean z) {
        sk4 sk4Var = this.f11229v;
        if (sk4Var != null) {
            return sk4Var.m7782o(view, z);
        }
        ArrayList arrayList = z ? this.f11231x : this.f11232y;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            uk4 uk4Var = (uk4) arrayList.get(i);
            if (uk4Var == null) {
                return null;
            }
            if (uk4Var.f17061b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (uk4) (z ? this.f11232y : this.f11231x).get(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public String[] mo5785q() {
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final uk4 m7783r(View view, boolean z) {
        sk4 sk4Var = this.f11229v;
        if (sk4Var != null) {
            return sk4Var.m7783r(view, z);
        }
        return (uk4) ((C1478ge) (z ? this.f11227e : this.f11228f).f9770b).get(view);
    }

    /* JADX INFO: renamed from: s */
    public boolean mo5789s(uk4 uk4Var, uk4 uk4Var2) {
        if (uk4Var != null && uk4Var2 != null) {
            String[] strArrMo5785q = mo5785q();
            if (strArrMo5785q != null) {
                for (String str : strArrMo5785q) {
                    if (m7765u(uk4Var, uk4Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = uk4Var.f17060a.keySet().iterator();
                while (it.hasNext()) {
                    if (m7765u(uk4Var, uk4Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m7784t(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f11225c;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f11226d;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return mo7772G("");
    }

    /* JADX INFO: renamed from: v */
    public void mo7785v(View view) {
        if (this.f11218C) {
            return;
        }
        ArrayList arrayList = this.f11233z;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).pause();
        }
        ArrayList arrayList2 = this.f11219D;
        if (arrayList2 != null && arrayList2.size() > 0) {
            ArrayList arrayList3 = (ArrayList) this.f11219D.clone();
            int size2 = arrayList3.size();
            for (int i = 0; i < size2; i++) {
                ((mk4) arrayList3.get(i)).mo4339b();
            }
        }
        this.f11217B = true;
    }

    /* JADX INFO: renamed from: w */
    public void m7786w(mk4 mk4Var) {
        ArrayList arrayList = this.f11219D;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(mk4Var);
        if (this.f11219D.size() == 0) {
            this.f11219D = null;
        }
    }

    /* JADX INFO: renamed from: x */
    public void mo7787x(View view) {
        this.f11226d.remove(view);
    }

    /* JADX INFO: renamed from: y */
    public void mo7788y(View view) {
        if (this.f11217B) {
            if (!this.f11218C) {
                ArrayList arrayList = this.f11233z;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((Animator) arrayList.get(size)).resume();
                }
                ArrayList arrayList2 = this.f11219D;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = (ArrayList) this.f11219D.clone();
                    int size2 = arrayList3.size();
                    for (int i = 0; i < size2; i++) {
                        ((mk4) arrayList3.get(i)).mo4342e();
                    }
                }
            }
            this.f11217B = false;
        }
    }

    /* JADX INFO: renamed from: z */
    public void mo7789z() {
        m7771F();
        C1478ge c1478geM7764p = m7764p();
        for (Animator animator : this.f11220E) {
            if (c1478geM7764p.containsKey(animator)) {
                m7771F();
                if (animator != null) {
                    animator.addListener(new kk4(this, c1478geM7764p));
                    long j = this.f11224b;
                    if (j >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j);
                    }
                    animator.addListener(new C3073z4(this, 2));
                    animator.start();
                }
            }
        }
        this.f11220E.clear();
        m7781n();
    }

    /* JADX INFO: renamed from: B */
    public void mo7767B() {
    }

    /* JADX INFO: renamed from: D */
    public void mo7769D() {
    }

    /* JADX INFO: renamed from: g */
    public void mo7776g(uk4 uk4Var) {
    }
}
