package p000;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v44 {
    public static final r44 Companion = new r44();

    /* JADX INFO: renamed from: a */
    public final ViewGroup f17459a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f17460b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f17461c;

    /* JADX INFO: renamed from: d */
    public boolean f17462d;

    /* JADX INFO: renamed from: e */
    public boolean f17463e;

    public v44(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.f17459a = viewGroup;
        this.f17460b = new ArrayList();
        this.f17461c = new ArrayList();
    }

    /* JADX INFO: renamed from: i */
    public static final v44 m10562i(ViewGroup viewGroup, q71 q71Var) {
        Companion.getClass();
        viewGroup.getClass();
        q71Var.getClass();
        q71Var.m9111H().getClass();
        Object tag = viewGroup.getTag(C1261R.id.special_effects_controller_view_tag);
        if (tag instanceof v44) {
            return (v44) tag;
        }
        ck0 ck0Var = new ck0(viewGroup);
        viewGroup.setTag(C1261R.id.special_effects_controller_view_tag, ck0Var);
        return ck0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m10563a(t44 t44Var) {
        t44Var.getClass();
        if (t44Var.f15859i) {
            int i = t44Var.f15851a;
            View viewRequireView = t44Var.f15853c.requireView();
            viewRequireView.getClass();
            ba0.m1362a(i, viewRequireView, this.f17459a);
            t44Var.f15859i = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1987b(ArrayList arrayList, boolean z);

    /* JADX INFO: renamed from: c */
    public final void m10564c(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h10.m4392v0(((t44) it.next()).f15861k, arrayList);
        }
        List listM4386b1 = h10.m4386b1(h10.m4391g1(arrayList));
        int size = listM4386b1.size();
        for (int i = 0; i < size; i++) {
            ((s44) listM4386b1.get(i)).mo9523c(this.f17459a);
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            m10563a((t44) list.get(i2));
        }
        List listM4386b2 = h10.m4386b1(list);
        int size3 = listM4386b2.size();
        for (int i3 = 0; i3 < size3; i3++) {
            t44 t44Var = (t44) listM4386b2.get(i3);
            if (t44Var.f15861k.isEmpty()) {
                t44Var.m9941b();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10565d(int i, int i2, y71 y71Var) {
        synchronized (this.f17460b) {
            try {
                t61 t61Var = y71Var.f19461c;
                t61Var.getClass();
                t44 t44VarM10567f = m10567f(t61Var);
                if (t44VarM10567f == null) {
                    t61 t61Var2 = y71Var.f19461c;
                    t44VarM10567f = t61Var2.mTransitioning ? m10568g(t61Var2) : null;
                }
                if (t44VarM10567f != null) {
                    t44VarM10567f.m9943d(i, i2);
                    return;
                }
                final t44 t44Var = new t44(i, i2, y71Var);
                this.f17460b.add(t44Var);
                final int i3 = 0;
                t44Var.f15854d.add(new Runnable(this) { // from class: q44

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ v44 f13838b;

                    {
                        this.f13838b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i3;
                        t44 t44Var2 = t44Var;
                        v44 v44Var = this.f13838b;
                        switch (i4) {
                            case 0:
                                if (v44Var.f17460b.contains(t44Var2)) {
                                    int i5 = t44Var2.f15851a;
                                    View view = t44Var2.f15853c.mView;
                                    view.getClass();
                                    ba0.m1362a(i5, view, v44Var.f17459a);
                                }
                                break;
                            default:
                                v44Var.f17460b.remove(t44Var2);
                                v44Var.f17461c.remove(t44Var2);
                                break;
                        }
                    }
                });
                final int i4 = 1;
                t44Var.f15854d.add(new Runnable(this) { // from class: q44

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ v44 f13838b;

                    {
                        this.f13838b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5 = i4;
                        t44 t44Var2 = t44Var;
                        v44 v44Var = this.f13838b;
                        switch (i5) {
                            case 0:
                                if (v44Var.f17460b.contains(t44Var2)) {
                                    int i6 = t44Var2.f15851a;
                                    View view = t44Var2.f15853c.mView;
                                    view.getClass();
                                    ba0.m1362a(i6, view, v44Var.f17459a);
                                }
                                break;
                            default:
                                v44Var.f17460b.remove(t44Var2);
                                v44Var.f17461c.remove(t44Var2);
                                break;
                        }
                    }
                });
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0168  */
    /* JADX INFO: renamed from: e */
    public final void m10566e() {
        boolean z;
        boolean z2;
        if (this.f17463e) {
            return;
        }
        if (!this.f17459a.isAttachedToWindow()) {
            m10569h();
            this.f17462d = false;
            return;
        }
        synchronized (this.f17460b) {
            try {
                boolean zIsEmpty = this.f17460b.isEmpty();
                ArrayList arrayList = this.f17461c;
                if (zIsEmpty) {
                    ArrayList<t44> arrayListM4388d1 = h10.m4388d1(arrayList);
                    this.f17461c.clear();
                    for (t44 t44Var : arrayListM4388d1) {
                        if (q71.m9101J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + t44Var + " with no incoming pendingOperations");
                        }
                        ViewGroup viewGroup = this.f17459a;
                        t44Var.getClass();
                        viewGroup.getClass();
                        if (!t44Var.f15855e) {
                            t44Var.m9940a(viewGroup);
                        }
                        if (!t44Var.f15856f) {
                            this.f17461c.add(t44Var);
                        }
                    }
                } else {
                    ArrayList arrayListM4388d2 = h10.m4388d1(arrayList);
                    this.f17461c.clear();
                    Iterator it = arrayListM4388d2.iterator();
                    while (true) {
                        z = true;
                        if (!it.hasNext()) {
                            break;
                        }
                        t44 t44Var2 = (t44) it.next();
                        if (q71.m9101J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + t44Var2);
                        }
                        ViewGroup viewGroup2 = this.f17459a;
                        boolean z3 = t44Var2.f15853c.mTransitioning;
                        viewGroup2.getClass();
                        if (!t44Var2.f15855e) {
                            if (z3) {
                                t44Var2.f15857g = true;
                            }
                            t44Var2.m9940a(viewGroup2);
                        }
                        if (!t44Var2.f15856f) {
                            this.f17461c.add(t44Var2);
                        }
                    }
                    m10572l();
                    ArrayList<t44> arrayListM4388d3 = h10.m4388d1(this.f17460b);
                    if (arrayListM4388d3.isEmpty()) {
                        return;
                    }
                    this.f17460b.clear();
                    this.f17461c.addAll(arrayListM4388d3);
                    if (q71.m9101J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    mo1987b(arrayListM4388d3, this.f17462d);
                    boolean z4 = true;
                    boolean z5 = true;
                    for (t44 t44Var3 : arrayListM4388d3) {
                        if (t44Var3.f15861k.isEmpty()) {
                            z2 = false;
                        } else {
                            ArrayList arrayList2 = t44Var3.f15861k;
                            if (arrayList2 == null || !arrayList2.isEmpty()) {
                                Iterator it2 = arrayList2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (!((s44) it2.next()).mo9746a()) {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                            z2 = true;
                        }
                        if (!t44Var3.f15853c.mTransitioning) {
                            z4 = false;
                        }
                        z5 = z2;
                    }
                    if (z5) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = arrayListM4388d3.iterator();
                        while (it3.hasNext()) {
                            h10.m4392v0(((t44) it3.next()).f15861k, arrayList3);
                        }
                        if (arrayList3.isEmpty()) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (!z4) {
                        m10571k(arrayListM4388d3);
                        m10564c(arrayListM4388d3);
                    } else if (z) {
                        m10571k(arrayListM4388d3);
                        int size = arrayListM4388d3.size();
                        for (int i = 0; i < size; i++) {
                            m10563a((t44) arrayListM4388d3.get(i));
                        }
                    }
                    this.f17462d = false;
                    if (q71.m9101J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final t44 m10567f(t61 t61Var) {
        Object next;
        Iterator it = this.f17460b.iterator();
        while (it.hasNext()) {
            next = it.next();
            t44 t44Var = (t44) next;
            if (nz1.m7903b(t44Var.f15853c, t61Var) && !t44Var.f15855e) {
                return (t44) next;
            }
        }
        next = null;
        return (t44) next;
    }

    /* JADX INFO: renamed from: g */
    public final t44 m10568g(t61 t61Var) {
        Object next;
        Iterator it = this.f17461c.iterator();
        while (it.hasNext()) {
            next = it.next();
            t44 t44Var = (t44) next;
            if (nz1.m7903b(t44Var.f15853c, t61Var) && !t44Var.f15855e) {
                return (t44) next;
            }
        }
        next = null;
        return (t44) next;
    }

    /* JADX INFO: renamed from: h */
    public final void m10569h() {
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.f17459a.isAttachedToWindow();
        synchronized (this.f17460b) {
            try {
                m10572l();
                m10571k(this.f17460b);
                for (t44 t44Var : h10.m4388d1(this.f17461c)) {
                    if (q71.m9101J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f17459a + " is not attached to window. ") + "Cancelling running operation " + t44Var);
                    }
                    t44Var.m9940a(this.f17459a);
                }
                for (t44 t44Var2 : h10.m4388d1(this.f17460b)) {
                    if (q71.m9101J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f17459a + " is not attached to window. ") + "Cancelling pending operation " + t44Var2);
                    }
                    t44Var2.m9940a(this.f17459a);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m10570j() {
        Object objPrevious;
        synchronized (this.f17460b) {
            try {
                m10572l();
                ArrayList arrayList = this.f17460b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    t44 t44Var = (t44) objPrevious;
                    jg1 jg1Var = ba0.f1401b;
                    View view = t44Var.f15853c.mView;
                    view.getClass();
                    jg1Var.getClass();
                    int iM6495h = jg1.m6495h(view);
                    if (t44Var.f15851a == 2 && iM6495h != 2) {
                        break;
                    }
                }
                t44 t44Var2 = (t44) objPrevious;
                t61 t61Var = t44Var2 != null ? t44Var2.f15853c : null;
                this.f17463e = t61Var != null ? t61Var.isPostponed() : false;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m10571k(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            t44 t44Var = (t44) list.get(i);
            y71 y71Var = t44Var.f15862l;
            if (!t44Var.f15858h) {
                t44Var.f15858h = true;
                int i2 = t44Var.f15852b;
                if (i2 == 2) {
                    t61 t61Var = y71Var.f19461c;
                    t61Var.getClass();
                    View viewFindFocus = t61Var.mView.findFocus();
                    if (viewFindFocus != null) {
                        t61Var.setFocusedView(viewFindFocus);
                        if (q71.m9101J(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + t61Var);
                        }
                    }
                    View viewRequireView = t44Var.f15853c.requireView();
                    viewRequireView.getClass();
                    if (viewRequireView.getParent() == null) {
                        y71Var.m11509b();
                        viewRequireView.setAlpha(0.0f);
                    }
                    if (viewRequireView.getAlpha() == 0.0f && viewRequireView.getVisibility() == 0) {
                        viewRequireView.setVisibility(4);
                    }
                    viewRequireView.setAlpha(t61Var.getPostOnViewCreatedAlpha());
                } else if (i2 == 3) {
                    t61 t61Var2 = y71Var.f19461c;
                    t61Var2.getClass();
                    View viewRequireView2 = t61Var2.requireView();
                    viewRequireView2.getClass();
                    if (q71.m9101J(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView2.findFocus() + " on view " + viewRequireView2 + " for Fragment " + t61Var2);
                    }
                    viewRequireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h10.m4392v0(((t44) it.next()).f15861k, arrayList);
        }
        List listM4386b1 = h10.m4386b1(h10.m4391g1(arrayList));
        int size2 = listM4386b1.size();
        for (int i3 = 0; i3 < size2; i3++) {
            s44 s44Var = (s44) listM4386b1.get(i3);
            s44Var.getClass();
            ViewGroup viewGroup = this.f17459a;
            viewGroup.getClass();
            if (!s44Var.f15190a) {
                s44Var.mo9748e(viewGroup);
            }
            s44Var.f15190a = true;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m10572l() {
        for (t44 t44Var : this.f17460b) {
            if (t44Var.f15852b == 2) {
                View viewRequireView = t44Var.f15853c.requireView();
                viewRequireView.getClass();
                jg1 jg1Var = ba0.f1401b;
                int visibility = viewRequireView.getVisibility();
                jg1Var.getClass();
                t44Var.m9943d(jg1.m6496i(visibility), 1);
            }
        }
    }
}
