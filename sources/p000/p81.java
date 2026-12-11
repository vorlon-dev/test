package p000;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class p81 extends k81 {
    @Override // p000.k81
    /* JADX INFO: renamed from: a */
    public final void mo4839a(View view, Object obj) {
        ((nk4) obj).mo7774c(view);
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: b */
    public final void mo4840b(Object obj, ArrayList arrayList) {
        nk4 nk4Var = (nk4) obj;
        if (nk4Var == null) {
            return;
        }
        int i = 0;
        if (nk4Var instanceof sk4) {
            sk4 sk4Var = (sk4) nk4Var;
            int size = sk4Var.f15507K.size();
            while (i < size) {
                mo4840b((i < 0 || i >= sk4Var.f15507K.size()) ? null : (nk4) sk4Var.f15507K.get(i), arrayList);
                i++;
            }
            return;
        }
        if (k81.m6697h(nk4Var.f11225c) && k81.m6697h(nk4Var.f11226d)) {
            int size2 = arrayList.size();
            while (i < size2) {
                nk4Var.mo7774c((View) arrayList.get(i));
                i++;
            }
        }
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: c */
    public final void mo4841c(ViewGroup viewGroup, Object obj) {
        nk4 nk4Var = (nk4) obj;
        ArrayList arrayList = rk4.f14852c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap weakHashMap = cs4.f3237a;
        if (viewGroup.isLaidOut()) {
            arrayList.add(viewGroup);
            if (nk4Var == null) {
                nk4Var = rk4.f14850a;
            }
            nk4 nk4VarClone = nk4Var.clone();
            ArrayList arrayList2 = (ArrayList) rk4.m9563a().get(viewGroup);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((nk4) it.next()).mo7785v(viewGroup);
                }
            }
            if (nk4VarClone != null) {
                nk4VarClone.m7777i(viewGroup, true);
            }
            if (viewGroup.getTag(C1261R.id.transition_current_scene) != null) {
                xh2.m11303i();
                return;
            }
            viewGroup.setTag(C1261R.id.transition_current_scene, null);
            if (nk4VarClone != null) {
                qk4 qk4Var = new qk4();
                qk4Var.f14228a = nk4VarClone;
                qk4Var.f14229b = viewGroup;
                viewGroup.addOnAttachStateChangeListener(qk4Var);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(qk4Var);
            }
        }
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: e */
    public final boolean mo4842e(Object obj) {
        return obj instanceof nk4;
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: f */
    public final Object mo4843f(Object obj) {
        if (obj != null) {
            return ((nk4) obj).clone();
        }
        return null;
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: j */
    public final Object mo4845j(Object obj, Object obj2, Object obj3) {
        nk4 nk4Var = (nk4) obj;
        nk4 nk4Var2 = (nk4) obj2;
        nk4 nk4Var3 = (nk4) obj3;
        if (nk4Var != null && nk4Var2 != null) {
            sk4 sk4Var = new sk4();
            sk4Var.m9853H(nk4Var);
            sk4Var.m9853H(nk4Var2);
            sk4Var.f15508L = false;
            nk4Var = sk4Var;
        } else if (nk4Var == null) {
            nk4Var = nk4Var2 != null ? nk4Var2 : null;
        }
        if (nk4Var3 == null) {
            return nk4Var;
        }
        sk4 sk4Var2 = new sk4();
        if (nk4Var != null) {
            sk4Var2.m9853H(nk4Var);
        }
        sk4Var2.m9853H(nk4Var3);
        return sk4Var2;
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: k */
    public final Object mo4846k(Object obj, Object obj2) {
        sk4 sk4Var = new sk4();
        if (obj != null) {
            sk4Var.m9853H((nk4) obj);
        }
        sk4Var.m9853H((nk4) obj2);
        return sk4Var;
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: l */
    public final void mo4847l(Object obj, View view, ArrayList arrayList) {
        ((nk4) obj).m7773a(new m81(view, arrayList));
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: m */
    public final void mo4848m(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((nk4) obj).m7773a(new n81(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: n */
    public final void mo4849n(View view, Object obj) {
        if (view != null) {
            k81.m6696g(view, new Rect());
            ((nk4) obj).mo7766A(new l81());
        }
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: o */
    public final void mo4850o(Object obj, Rect rect) {
        ((nk4) obj).mo7766A(new l81());
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: p */
    public final void mo4851p(Object obj, C2933vv c2933vv, RunnableC2780s6 runnableC2780s6) {
        nk4 nk4Var = (nk4) obj;
        kl5 kl5Var = new kl5(nk4Var, 13);
        synchronized (c2933vv) {
            while (c2933vv.f17879c) {
                try {
                    try {
                        c2933vv.wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (c2933vv.f17878b != kl5Var) {
                c2933vv.f17878b = kl5Var;
                if (c2933vv.f17877a) {
                    ((nk4) kl5Var.f9339b).cancel();
                }
            }
        }
        nk4Var.m7773a(new o81(runnableC2780s6));
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: q */
    public final void mo4852q(Object obj, View view, ArrayList arrayList) {
        sk4 sk4Var = (sk4) obj;
        ArrayList arrayList2 = sk4Var.f11226d;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k81.m6695d(arrayList2, (View) arrayList.get(i));
        }
        arrayList2.add(view);
        arrayList.add(view);
        mo4840b(sk4Var, arrayList);
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: r */
    public final void mo4853r(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        sk4 sk4Var = (sk4) obj;
        if (sk4Var != null) {
            ArrayList arrayList3 = sk4Var.f11226d;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            m8788t(sk4Var, arrayList, arrayList2);
        }
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: s */
    public final Object mo4854s(Object obj) {
        if (obj == null) {
            return null;
        }
        sk4 sk4Var = new sk4();
        sk4Var.m9853H((nk4) obj);
        return sk4Var;
    }

    /* JADX INFO: renamed from: t */
    public final void m8788t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        nk4 nk4Var = (nk4) obj;
        int i = 0;
        if (nk4Var instanceof sk4) {
            sk4 sk4Var = (sk4) nk4Var;
            int size = sk4Var.f15507K.size();
            while (i < size) {
                m8788t((i < 0 || i >= sk4Var.f15507K.size()) ? null : (nk4) sk4Var.f15507K.get(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (k81.m6697h(nk4Var.f11225c)) {
            ArrayList arrayList3 = nk4Var.f11226d;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    nk4Var.mo7774c((View) arrayList2.get(i));
                    i++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    nk4Var.mo7787x((View) arrayList.get(size3));
                }
            }
        }
    }
}
