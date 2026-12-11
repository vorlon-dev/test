package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;

/* JADX INFO: renamed from: p5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2643p5 implements ek2 {

    /* JADX INFO: renamed from: A */
    public boolean f13140A;

    /* JADX INFO: renamed from: B */
    public boolean f13141B;

    /* JADX INFO: renamed from: C */
    public int f13142C;

    /* JADX INFO: renamed from: D */
    public int f13143D;

    /* JADX INFO: renamed from: E */
    public int f13144E;

    /* JADX INFO: renamed from: F */
    public boolean f13145F;

    /* JADX INFO: renamed from: H */
    public C2509m5 f13147H;

    /* JADX INFO: renamed from: I */
    public C2509m5 f13148I;

    /* JADX INFO: renamed from: J */
    public t45 f13149J;

    /* JADX INFO: renamed from: K */
    public C2550n5 f13150K;

    /* JADX INFO: renamed from: a */
    public final Context f13152a;

    /* JADX INFO: renamed from: b */
    public Context f13153b;

    /* JADX INFO: renamed from: c */
    public kj2 f13154c;

    /* JADX INFO: renamed from: d */
    public final LayoutInflater f13155d;

    /* JADX INFO: renamed from: e */
    public dk2 f13156e;

    /* JADX INFO: renamed from: w */
    public hk2 f13159w;

    /* JADX INFO: renamed from: x */
    public C2591o5 f13160x;

    /* JADX INFO: renamed from: y */
    public Drawable f13161y;

    /* JADX INFO: renamed from: z */
    public boolean f13162z;

    /* JADX INFO: renamed from: f */
    public final int f13157f = C1261R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: v */
    public final int f13158v = C1261R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: G */
    public final SparseBooleanArray f13146G = new SparseBooleanArray();

    /* JADX INFO: renamed from: L */
    public final gr3 f13151L = new gr3(this, 3);

    public C2643p5(Context context) {
        this.f13152a = context;
        this.f13155d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final View m8736a(rj2 rj2Var, View view, ViewGroup viewGroup) {
        View actionView = rj2Var.getActionView();
        if (actionView == null || rj2Var.m9526e()) {
            gk2 gk2Var = view instanceof gk2 ? (gk2) view : (gk2) this.f13155d.inflate(this.f13158v, viewGroup, false);
            gk2Var.mo433a(rj2Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) gk2Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f13159w);
            if (this.f13150K == null) {
                this.f13150K = new C2550n5(this);
            }
            actionMenuItemView.setPopupCallback(this.f13150K);
            actionView = (View) gk2Var;
        }
        actionView.setVisibility(rj2Var.f14798C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C2730r5)) {
            actionView.setLayoutParams(ActionMenuView.m456j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.ek2
    /* JADX INFO: renamed from: b */
    public final boolean mo1266b(e84 e84Var) {
        boolean z;
        if (e84Var.hasVisibleItems()) {
            e84 e84Var2 = e84Var;
            while (true) {
                kj2 kj2Var = e84Var2.f4148A;
                if (kj2Var == this.f13154c) {
                    break;
                }
                e84Var2 = (e84) kj2Var;
            }
            rj2 rj2Var = e84Var2.f4149B;
            ViewGroup viewGroup = (ViewGroup) this.f13159w;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof gk2) && ((gk2) childAt).getItemData() == rj2Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                e84Var.f4149B.getClass();
                int size = e84Var.f9274f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = e84Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                C2509m5 c2509m5 = new C2509m5(this, this.f13153b, e84Var, view);
                this.f13148I = c2509m5;
                c2509m5.f19794g = z;
                wj2 wj2Var = c2509m5.f19796i;
                if (wj2Var != null) {
                    wj2Var.mo1273m(z);
                }
                C2509m5 c2509m6 = this.f13148I;
                if (!c2509m6.m11633b()) {
                    if (c2509m6.f19792e == null) {
                        C0522cg.m1953m("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    c2509m6.m11634d(0, 0, false, false);
                }
                dk2 dk2Var = this.f13156e;
                if (dk2Var != null) {
                    dk2Var.mo3128g(e84Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: c */
    public final void mo1267c(kj2 kj2Var, boolean z) {
        m8737j();
        C2509m5 c2509m5 = this.f13148I;
        if (c2509m5 != null && c2509m5.m11633b()) {
            c2509m5.f19796i.dismiss();
        }
        dk2 dk2Var = this.f13156e;
        if (dk2Var != null) {
            dk2Var.mo3127c(kj2Var, z);
        }
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: d */
    public final boolean mo1500d(rj2 rj2Var) {
        return false;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: e */
    public final void mo1268e(dk2 dk2Var) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.ek2
    /* JADX INFO: renamed from: f */
    public final void mo1269f() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.f13159w;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            kj2 kj2Var = this.f13154c;
            if (kj2Var != null) {
                kj2Var.m6834i();
                ArrayList arrayListM6835l = this.f13154c.m6835l();
                int size = arrayListM6835l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    rj2 rj2Var = (rj2) arrayListM6835l.get(i2);
                    if ((rj2Var.f14822x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        rj2 itemData = childAt instanceof gk2 ? ((gk2) childAt).getItemData() : null;
                        View viewM8736a = m8736a(rj2Var, childAt, viewGroup);
                        if (rj2Var != itemData) {
                            viewM8736a.setPressed(false);
                            viewM8736a.jumpDrawablesToCurrentState();
                        }
                        if (viewM8736a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewM8736a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewM8736a);
                            }
                            ((ViewGroup) this.f13159w).addView(viewM8736a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.f13160x) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.f13159w).requestLayout();
        kj2 kj2Var2 = this.f13154c;
        if (kj2Var2 != null) {
            kj2Var2.m6834i();
            ArrayList arrayList2 = kj2Var2.f9277i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                sj2 sj2Var = ((rj2) arrayList2.get(i3)).f14796A;
            }
        }
        kj2 kj2Var3 = this.f13154c;
        if (kj2Var3 != null) {
            kj2Var3.m6834i();
            arrayList = kj2Var3.f9278j;
        }
        if (this.f13140A && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((rj2) arrayList.get(0)).f14798C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        C2591o5 c2591o5 = this.f13160x;
        if (z) {
            if (c2591o5 == null) {
                this.f13160x = new C2591o5(this, this.f13152a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f13160x.getParent();
            if (viewGroup3 != this.f13159w) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f13160x);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f13159w;
                C2591o5 c2591o6 = this.f13160x;
                actionMenuView.getClass();
                C2730r5 c2730r5M455i = ActionMenuView.m455i();
                c2730r5M455i.f14579a = true;
                actionMenuView.addView(c2591o6, c2730r5M455i);
            }
        } else if (c2591o5 != null) {
            Object parent = c2591o5.getParent();
            Object obj = this.f13159w;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.f13160x);
            }
        }
        ((ActionMenuView) this.f13159w).setOverflowReserved(this.f13140A);
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: g */
    public final boolean mo1270g() {
        int size;
        ArrayList arrayListM6835l;
        int i;
        boolean z;
        C2643p5 c2643p5 = this;
        kj2 kj2Var = c2643p5.f13154c;
        if (kj2Var != null) {
            arrayListM6835l = kj2Var.m6835l();
            size = arrayListM6835l.size();
        } else {
            size = 0;
            arrayListM6835l = null;
        }
        int i2 = c2643p5.f13144E;
        int i3 = c2643p5.f13143D;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c2643p5.f13159w;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            rj2 rj2Var = (rj2) arrayListM6835l.get(i4);
            int i7 = rj2Var.f14823y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (c2643p5.f13145F && rj2Var.f14798C) {
                i2 = 0;
            }
            i4++;
        }
        if (c2643p5.f13140A && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = c2643p5.f13146G;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            rj2 rj2Var2 = (rj2) arrayListM6835l.get(i9);
            int i11 = rj2Var2.f14823y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = rj2Var2.f14800b;
            if (z3) {
                View viewM8736a = c2643p5.m8736a(rj2Var2, null, viewGroup);
                viewM8736a.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewM8736a.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                rj2Var2.m9527f(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewM8736a2 = c2643p5.m8736a(rj2Var2, null, viewGroup);
                        viewM8736a2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewM8736a2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            rj2 rj2Var3 = (rj2) arrayListM6835l.get(i13);
                            if (rj2Var3.f14800b == i12) {
                                if ((rj2Var3.f14822x & 32) == 32) {
                                    i8++;
                                }
                                rj2Var3.m9527f(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    rj2Var2.m9527f(z5);
                } else {
                    rj2Var2.m9527f(false);
                }
                i9++;
                i = 2;
                c2643p5 = this;
                z = true;
            }
            i9++;
            i = 2;
            c2643p5 = this;
            z = true;
        }
        return z;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: h */
    public final boolean mo1501h(rj2 rj2Var) {
        return false;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: i */
    public final void mo1502i(Context context, kj2 kj2Var) {
        this.f13153b = context;
        LayoutInflater.from(context);
        this.f13154c = kj2Var;
        Resources resources = context.getResources();
        if (!this.f13141B) {
            this.f13140A = true;
        }
        int i = 2;
        this.f13142C = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.f13144E = i;
        int measuredWidth = this.f13142C;
        if (this.f13140A) {
            if (this.f13160x == null) {
                C2591o5 c2591o5 = new C2591o5(this, this.f13152a);
                this.f13160x = c2591o5;
                if (this.f13162z) {
                    c2591o5.setImageDrawable(this.f13161y);
                    this.f13161y = null;
                    this.f13162z = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f13160x.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f13160x.getMeasuredWidth();
        } else {
            this.f13160x = null;
        }
        this.f13143D = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m8737j() {
        Object obj;
        t45 t45Var = this.f13149J;
        if (t45Var != null && (obj = this.f13159w) != null) {
            ((View) obj).removeCallbacks(t45Var);
            this.f13149J = null;
            return true;
        }
        C2509m5 c2509m5 = this.f13147H;
        if (c2509m5 == null) {
            return false;
        }
        if (c2509m5.m11633b()) {
            c2509m5.f19796i.dismiss();
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m8738k() {
        C2509m5 c2509m5 = this.f13147H;
        return c2509m5 != null && c2509m5.m11633b();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m8739l() {
        kj2 kj2Var;
        if (!this.f13140A || m8738k() || (kj2Var = this.f13154c) == null || this.f13159w == null || this.f13149J != null) {
            return false;
        }
        kj2Var.m6834i();
        if (kj2Var.f9278j.isEmpty()) {
            return false;
        }
        t45 t45Var = new t45(1, this, new C2509m5(this, this.f13153b, this.f13154c, this.f13160x));
        this.f13149J = t45Var;
        ((View) this.f13159w).post(t45Var);
        return true;
    }
}
