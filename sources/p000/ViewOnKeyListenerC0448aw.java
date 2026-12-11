package p000;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.zen.music.zenmusic.C1261R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: aw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC0448aw extends wj2 implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: C */
    public View f1129C;

    /* JADX INFO: renamed from: D */
    public View f1130D;

    /* JADX INFO: renamed from: E */
    public int f1131E;

    /* JADX INFO: renamed from: F */
    public boolean f1132F;

    /* JADX INFO: renamed from: G */
    public boolean f1133G;

    /* JADX INFO: renamed from: H */
    public int f1134H;

    /* JADX INFO: renamed from: I */
    public int f1135I;

    /* JADX INFO: renamed from: K */
    public boolean f1137K;

    /* JADX INFO: renamed from: L */
    public dk2 f1138L;

    /* JADX INFO: renamed from: M */
    public ViewTreeObserver f1139M;

    /* JADX INFO: renamed from: N */
    public PopupWindow.OnDismissListener f1140N;

    /* JADX INFO: renamed from: O */
    public boolean f1141O;

    /* JADX INFO: renamed from: b */
    public final Context f1142b;

    /* JADX INFO: renamed from: c */
    public final int f1143c;

    /* JADX INFO: renamed from: d */
    public final int f1144d;

    /* JADX INFO: renamed from: e */
    public final boolean f1145e;

    /* JADX INFO: renamed from: f */
    public final Handler f1146f;

    /* JADX INFO: renamed from: v */
    public final ArrayList f1147v = new ArrayList();

    /* JADX INFO: renamed from: w */
    public final ArrayList f1148w = new ArrayList();

    /* JADX INFO: renamed from: x */
    public final ViewTreeObserverOnGlobalLayoutListenerC2696qb f1149x = new ViewTreeObserverOnGlobalLayoutListenerC2696qb(this, 2);

    /* JADX INFO: renamed from: y */
    public final ViewOnAttachStateChangeListenerC3061yv f1150y = new ViewOnAttachStateChangeListenerC3061yv(this, 0);

    /* JADX INFO: renamed from: z */
    public final kd1 f1151z = new kd1(this, 6);

    /* JADX INFO: renamed from: A */
    public int f1127A = 0;

    /* JADX INFO: renamed from: B */
    public int f1128B = 0;

    /* JADX INFO: renamed from: J */
    public boolean f1136J = false;

    public ViewOnKeyListenerC0448aw(Context context, View view, int i, boolean z) {
        this.f1142b = context;
        this.f1129C = view;
        this.f1144d = i;
        this.f1145e = z;
        this.f1131E = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f1143c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C1261R.dimen.abc_config_prefDialogWidth));
        this.f1146f = new Handler();
    }

    @Override // p000.h24
    /* JADX INFO: renamed from: a */
    public final boolean mo1265a() {
        ArrayList arrayList = this.f1148w;
        return arrayList.size() > 0 && ((C3109zv) arrayList.get(0)).f20759a.f13237O.isShowing();
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: b */
    public final boolean mo1266b(e84 e84Var) {
        for (C3109zv c3109zv : this.f1148w) {
            if (e84Var == c3109zv.f20760b) {
                c3109zv.f20759a.f13240c.requestFocus();
                return true;
            }
        }
        if (!e84Var.hasVisibleItems()) {
            return false;
        }
        mo1271j(e84Var);
        dk2 dk2Var = this.f1138L;
        if (dk2Var != null) {
            dk2Var.mo3128g(e84Var);
        }
        return true;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: c */
    public final void mo1267c(kj2 kj2Var, boolean z) {
        ArrayList arrayList = this.f1148w;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (kj2Var == ((C3109zv) arrayList.get(i)).f20760b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((C3109zv) arrayList.get(i2)).f20760b.m6831c(false);
        }
        C3109zv c3109zv = (C3109zv) arrayList.remove(i);
        kj2 kj2Var2 = c3109zv.f20760b;
        ck2 ck2Var = c3109zv.f20759a;
        C2359jb c2359jb = ck2Var.f13237O;
        kj2Var2.m6838r(this);
        if (this.f1141O) {
            zj2.m11998b(c2359jb, null);
            c2359jb.setAnimationStyle(0);
        }
        ck2Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f1131E = ((C3109zv) arrayList.get(size2 - 1)).f20761c;
        } else {
            this.f1131E = this.f1129C.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((C3109zv) arrayList.get(0)).f20760b.m6831c(false);
                return;
            }
            return;
        }
        dismiss();
        dk2 dk2Var = this.f1138L;
        if (dk2Var != null) {
            dk2Var.mo3127c(kj2Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.f1139M;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f1139M.removeGlobalOnLayoutListener(this.f1149x);
            }
            this.f1139M = null;
        }
        this.f1130D.removeOnAttachStateChangeListener(this.f1150y);
        this.f1140N.onDismiss();
    }

    @Override // p000.h24
    public final void dismiss() {
        ArrayList arrayList = this.f1148w;
        int size = arrayList.size();
        if (size > 0) {
            C3109zv[] c3109zvArr = (C3109zv[]) arrayList.toArray(new C3109zv[size]);
            for (int i = size - 1; i >= 0; i--) {
                C3109zv c3109zv = c3109zvArr[i];
                if (c3109zv.f20759a.f13237O.isShowing()) {
                    c3109zv.f20759a.dismiss();
                }
            }
        }
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: e */
    public final void mo1268e(dk2 dk2Var) {
        this.f1138L = dk2Var;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: f */
    public final void mo1269f() {
        Iterator it = this.f1148w.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C3109zv) it.next()).f20759a.f13240c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((hj2) adapter).notifyDataSetChanged();
        }
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: g */
    public final boolean mo1270g() {
        return false;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: j */
    public final void mo1271j(kj2 kj2Var) {
        kj2Var.m6830b(this, this.f1142b);
        if (mo1265a()) {
            m1280t(kj2Var);
        } else {
            this.f1147v.add(kj2Var);
        }
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: l */
    public final void mo1272l(View view) {
        if (this.f1129C != view) {
            this.f1129C = view;
            this.f1128B = Gravity.getAbsoluteGravity(this.f1127A, view.getLayoutDirection());
        }
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: m */
    public final void mo1273m(boolean z) {
        this.f1136J = z;
    }

    @Override // p000.h24
    /* JADX INFO: renamed from: n */
    public final vo0 mo1274n() {
        ArrayList arrayList = this.f1148w;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C3109zv) arrayList.get(arrayList.size() - 1)).f20759a.f13240c;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: o */
    public final void mo1275o(int i) {
        if (this.f1127A != i) {
            this.f1127A = i;
            this.f1128B = Gravity.getAbsoluteGravity(i, this.f1129C.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C3109zv c3109zv;
        ArrayList arrayList = this.f1148w;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c3109zv = null;
                break;
            }
            c3109zv = (C3109zv) arrayList.get(i);
            if (!c3109zv.f20759a.f13237O.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (c3109zv != null) {
            c3109zv.f20760b.m6831c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: p */
    public final void mo1276p(int i) {
        this.f1132F = true;
        this.f1134H = i;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: q */
    public final void mo1277q(PopupWindow.OnDismissListener onDismissListener) {
        this.f1140N = onDismissListener;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: r */
    public final void mo1278r(boolean z) {
        this.f1137K = z;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: s */
    public final void mo1279s(int i) {
        this.f1133G = true;
        this.f1135I = i;
    }

    @Override // p000.h24
    public final void show() {
        if (mo1265a()) {
            return;
        }
        ArrayList arrayList = this.f1147v;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m1280t((kj2) it.next());
        }
        arrayList.clear();
        View view = this.f1129C;
        this.f1130D = view;
        if (view != null) {
            boolean z = this.f1139M == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f1139M = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f1149x);
            }
            this.f1130D.addOnAttachStateChangeListener(this.f1150y);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0168  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m1280t(kj2 kj2Var) {
        boolean z;
        char c;
        View childAt;
        C3109zv c3109zv;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem item;
        hj2 hj2Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f1142b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        hj2 hj2Var2 = new hj2(kj2Var, layoutInflaterFrom, this.f1145e, C1261R.layout.abc_cascading_menu_item_layout);
        if (!mo1265a() && this.f1136J) {
            hj2Var2.f6638c = true;
        } else if (mo1265a()) {
            int size = kj2Var.f9274f.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = kj2Var.getItem(i4);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i4++;
            }
            hj2Var2.f6638c = z;
        }
        int iM11029k = wj2.m11029k(hj2Var2, context, this.f1143c);
        ck2 ck2Var = new ck2(context, null, this.f1144d, 0);
        ck2Var.f2320R = this.f1151z;
        ck2Var.f13227E = this;
        C2359jb c2359jb = ck2Var.f13237O;
        c2359jb.setOnDismissListener(this);
        ck2Var.f13226D = this.f1129C;
        ck2Var.f13223A = this.f1128B;
        ck2Var.f13236N = true;
        c2359jb.setFocusable(true);
        c2359jb.setInputMethodMode(2);
        ck2Var.mo8794m(hj2Var2);
        ck2Var.m8796q(iM11029k);
        ck2Var.f13223A = this.f1128B;
        ArrayList arrayList = this.f1148w;
        if (arrayList.size() > 0) {
            c3109zv = (C3109zv) arrayList.get(arrayList.size() - 1);
            kj2 kj2Var2 = c3109zv.f20760b;
            int size2 = kj2Var2.f9274f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size2) {
                    item = null;
                    break;
                }
                item = kj2Var2.getItem(i5);
                if (item.hasSubMenu() && kj2Var == item.getSubMenu()) {
                    break;
                } else {
                    i5++;
                }
            }
            if (item == null) {
                c = 0;
                childAt = null;
            } else {
                vo0 vo0Var = c3109zv.f20759a.f13240c;
                ListAdapter adapter = vo0Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    hj2Var = (hj2) headerViewListAdapter.getWrappedAdapter();
                } else {
                    hj2Var = (hj2) adapter;
                    headersCount = 0;
                }
                int count = hj2Var.getCount();
                int i6 = 0;
                c = 0;
                while (true) {
                    if (i6 >= count) {
                        i6 = -1;
                        break;
                    } else if (item == hj2Var.getItem(i6)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                childAt = (i6 != -1 && (firstVisiblePosition = (i6 + headersCount) - vo0Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < vo0Var.getChildCount()) ? vo0Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            c = 0;
            childAt = null;
            c3109zv = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = ck2.f2319S;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[c] = Boolean.FALSE;
                        method.invoke(c2359jb, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                ak2.m396a(c2359jb, c);
            }
            zj2.m11997a(c2359jb, null);
            vo0 vo0Var2 = ((C3109zv) arrayList.get(arrayList.size() - 1)).f20759a.f13240c;
            int[] iArr = new int[2];
            vo0Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.f1130D.getWindowVisibleDisplayFrame(rect);
            if (this.f1131E == 1) {
                if (vo0Var2.getWidth() + iArr[0] + iM11029k > rect.right) {
                    i = 0;
                } else {
                    i = 1;
                }
            } else if (iArr[0] - iM11029k < 0) {
                i = 1;
            } else {
                i = 0;
            }
            boolean z2 = i == 1;
            this.f1131E = i;
            if (Build.VERSION.SDK_INT >= 26) {
                ck2Var.f13226D = childAt;
                i2 = 0;
                i3 = 0;
            } else {
                int[] iArr2 = new int[2];
                this.f1129C.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.f1128B & 7) == 5) {
                    iArr2[0] = this.f1129C.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                }
                int i7 = iArr3[0] - iArr2[0];
                i2 = iArr3[1] - iArr2[1];
                i3 = i7;
            }
            if ((this.f1128B & 5) != 5) {
                width = z2 ? i3 + childAt.getWidth() : i3 - iM11029k;
            } else if (z2) {
                width = i3 + iM11029k;
            } else {
                iM11029k = childAt.getWidth();
            }
            ck2Var.f13243f = width;
            ck2Var.f13248z = true;
            ck2Var.f13247y = true;
            ck2Var.m8792i(i2);
        } else {
            if (this.f1132F) {
                ck2Var.f13243f = this.f1134H;
            }
            if (this.f1133G) {
                ck2Var.m8792i(this.f1135I);
            }
            Rect rect2 = this.f18388a;
            ck2Var.f13235M = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new C3109zv(ck2Var, kj2Var, this.f1131E));
        ck2Var.show();
        vo0 vo0Var3 = ck2Var.f13240c;
        vo0Var3.setOnKeyListener(this);
        if (c3109zv == null && this.f1137K && kj2Var.f9281m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(C1261R.layout.abc_popup_menu_header_item_layout, (ViewGroup) vo0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(kj2Var.f9281m);
            vo0Var3.addHeaderView(frameLayout, null, false);
            ck2Var.show();
        }
    }
}
