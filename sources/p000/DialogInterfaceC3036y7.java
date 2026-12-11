package p000;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.zen.music.zenmusic.C1261R;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: y7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceC3036y7 extends f50 implements DialogInterface, InterfaceC1432fa {

    /* JADX INFO: renamed from: d */
    public LayoutInflaterFactory2C3039ya f19456d;

    /* JADX INFO: renamed from: e */
    public final C3084za f19457e;

    /* JADX INFO: renamed from: f */
    public final C2948w7 f19458f;

    /* JADX WARN: Type inference failed for: r2v2, types: [za] */
    public DialogInterfaceC3036y7(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        int iM11503e = m11503e(contextThemeWrapper, i);
        if (iM11503e == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(C1261R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = iM11503e;
        }
        super(contextThemeWrapper, i2);
        this.f19457e = new e52() { // from class: za
            @Override // p000.e52
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f20396a.m11507g(keyEvent);
            }
        };
        AbstractC2557na abstractC2557naM11504c = m11504c();
        if (iM11503e == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(C1261R.attr.dialogTheme, typedValue2, true);
            iM11503e = typedValue2.resourceId;
        }
        ((LayoutInflaterFactory2C3039ya) abstractC2557naM11504c).f19531i0 = iM11503e;
        abstractC2557naM11504c.mo7691d();
        this.f19458f = new C2948w7(getContext(), this, getWindow());
    }

    /* JADX INFO: renamed from: e */
    public static int m11503e(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C1261R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p000.f50, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m3544b();
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) m11504c();
        layoutInflaterFactory2C3039ya.m11566x();
        ((ViewGroup) layoutInflaterFactory2C3039ya.f19512P.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C3039ya.f19498B.m10347a(layoutInflaterFactory2C3039ya.f19497A.getCallback());
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC2557na m11504c() {
        if (this.f19456d == null) {
            ExecutorC2514ma executorC2514ma = AbstractC2557na.f11050a;
            this.f19456d = new LayoutInflaterFactory2C3039ya(getContext(), getWindow(), this, this);
        }
        return this.f19456d;
    }

    /* JADX INFO: renamed from: d */
    public final void m11505d(Bundle bundle) {
        m11504c().mo7689a();
        super.onCreate(bundle);
        m11504c().mo7691d();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        m11504c().mo7692e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return nz1.m7916p(this.f19457e, getWindow().getDecorView(), this, keyEvent);
    }

    /* JADX INFO: renamed from: f */
    public final void m11506f(CharSequence charSequence) {
        super.setTitle(charSequence);
        m11504c().mo7697m(charSequence);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) m11504c();
        layoutInflaterFactory2C3039ya.m11566x();
        return layoutInflaterFactory2C3039ya.f19497A.findViewById(i);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m11507g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        m11504c().mo7690b();
    }

    @Override // p000.f50, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View viewFindViewById;
        m11505d(bundle);
        C2948w7 c2948w7 = this.f19458f;
        c2948w7.f18101b.setContentView(c2948w7.f18125z);
        Context context = c2948w7.f18100a;
        Window window = c2948w7.f18102c;
        View viewFindViewById2 = window.findViewById(C1261R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(C1261R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(C1261R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(C1261R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(C1261R.id.customPanel);
        FrameLayout frameLayout = c2948w7.f18106g;
        if (frameLayout == null) {
            frameLayout = null;
        }
        boolean z = frameLayout != null;
        if (!z || !C2948w7.m10849a(frameLayout)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout2 = (FrameLayout) window.findViewById(C1261R.id.custom);
            frameLayout2.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            if (c2948w7.f18107h) {
                frameLayout2.setPadding(0, 0, 0, 0);
            }
            if (c2948w7.f18105f != null) {
                ((LinearLayout.LayoutParams) ((t72) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(C1261R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(C1261R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(C1261R.id.buttonPanel);
        ViewGroup viewGroupM10850b = C2948w7.m10850b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupM10850b2 = C2948w7.m10850b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM10850b3 = C2948w7.m10850b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(C1261R.id.scrollView);
        c2948w7.f18117r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c2948w7.f18117r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupM10850b2.findViewById(R.id.message);
        c2948w7.f18121v = textView;
        if (textView != null) {
            String str = c2948w7.f18104e;
            if (str != null) {
                textView.setText(str);
            } else {
                textView.setVisibility(8);
                c2948w7.f18117r.removeView(c2948w7.f18121v);
                if (c2948w7.f18105f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) c2948w7.f18117r.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(c2948w7.f18117r);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(c2948w7.f18105f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupM10850b2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupM10850b3.findViewById(R.id.button1);
        c2948w7.f18108i = button;
        ViewOnClickListenerC2987x4 viewOnClickListenerC2987x4 = c2948w7.f18099F;
        button.setOnClickListener(viewOnClickListenerC2987x4);
        boolean zIsEmpty = TextUtils.isEmpty(c2948w7.f18109j);
        Button button2 = c2948w7.f18108i;
        if (zIsEmpty) {
            button2.setVisibility(8);
            i = 0;
        } else {
            button2.setText(c2948w7.f18109j);
            c2948w7.f18108i.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) viewGroupM10850b3.findViewById(R.id.button2);
        c2948w7.f18111l = button3;
        button3.setOnClickListener(viewOnClickListenerC2987x4);
        boolean zIsEmpty2 = TextUtils.isEmpty(c2948w7.f18112m);
        Button button4 = c2948w7.f18111l;
        if (zIsEmpty2) {
            button4.setVisibility(8);
        } else {
            button4.setText(c2948w7.f18112m);
            c2948w7.f18111l.setVisibility(0);
            i |= 2;
        }
        Button button5 = (Button) viewGroupM10850b3.findViewById(R.id.button3);
        c2948w7.f18114o = button5;
        button5.setOnClickListener(viewOnClickListenerC2987x4);
        boolean zIsEmpty3 = TextUtils.isEmpty(c2948w7.f18115p);
        Button button6 = c2948w7.f18114o;
        if (zIsEmpty3) {
            button6.setVisibility(8);
        } else {
            button6.setText(c2948w7.f18115p);
            c2948w7.f18114o.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C1261R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button7 = c2948w7.f18108i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button8 = c2948w7.f18111l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button8.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button9 = c2948w7.f18114o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button9.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button9.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            viewGroupM10850b3.setVisibility(8);
        }
        if (c2948w7.f18122w != null) {
            viewGroupM10850b.addView(c2948w7.f18122w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(C1261R.id.title_template).setVisibility(8);
        } else {
            c2948w7.f18119t = (ImageView) window.findViewById(R.id.icon);
            if (TextUtils.isEmpty(c2948w7.f18103d) || !c2948w7.f18097D) {
                window.findViewById(C1261R.id.title_template).setVisibility(8);
                c2948w7.f18119t.setVisibility(8);
                viewGroupM10850b.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(C1261R.id.alertTitle);
                c2948w7.f18120u = textView2;
                textView2.setText(c2948w7.f18103d);
                Drawable drawable = c2948w7.f18118s;
                if (drawable != null) {
                    c2948w7.f18119t.setImageDrawable(drawable);
                } else {
                    c2948w7.f18120u.setPadding(c2948w7.f18119t.getPaddingLeft(), c2948w7.f18119t.getPaddingTop(), c2948w7.f18119t.getPaddingRight(), c2948w7.f18119t.getPaddingBottom());
                    c2948w7.f18119t.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i2 = (viewGroupM10850b == null || viewGroupM10850b.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupM10850b3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupM10850b2.findViewById(C1261R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = c2948w7.f18117r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (c2948w7.f18104e == null && c2948w7.f18105f == null) ? null : viewGroupM10850b.findViewById(C1261R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupM10850b2.findViewById(C1261R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c2948w7.f18105f;
        if (alertController$RecycleListView != null && (!z3 || i2 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f451a, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f452b);
        }
        if (!z2) {
            View view = c2948w7.f18105f;
            if (view == null) {
                view = c2948w7.f18117r;
            }
            if (view != null) {
                int i3 = z3 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(C1261R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(C1261R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = cs4.f3237a;
                view.setScrollIndicators(i2 | i3, 3);
                if (viewFindViewById11 != null) {
                    viewGroupM10850b2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupM10850b2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = c2948w7.f18105f;
        if (alertController$RecycleListView2 == null || (listAdapter = c2948w7.f18123x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = c2948w7.f18124y;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f19458f.f18117r;
        if (nestedScrollView == null || !nestedScrollView.m511d(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f19458f.f18117r;
        if (nestedScrollView == null || !nestedScrollView.m511d(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // p000.f50, android.app.Dialog
    public final void onStop() {
        super.onStop();
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) m11504c();
        layoutInflaterFactory2C3039ya.m11550B();
        AbstractC2902v4 abstractC2902v4 = layoutInflaterFactory2C3039ya.f19500D;
        if (abstractC2902v4 != null) {
            abstractC2902v4.mo3653q(false);
        }
    }

    @Override // p000.InterfaceC1432fa
    public final AbstractC2861u5 onWindowStartingSupportActionMode(InterfaceC2822t5 interfaceC2822t5) {
        return null;
    }

    @Override // p000.f50, android.app.Dialog
    public final void setContentView(int i) {
        m3544b();
        m11504c().mo7694i(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        m11504c().mo7697m(getContext().getString(i));
    }

    @Override // p000.f50, android.app.Dialog
    public final void setContentView(View view) {
        m3544b();
        m11504c().mo7695j(view);
    }

    @Override // p000.f50, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m3544b();
        m11504c().mo7696l(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        m11506f(charSequence);
        C2948w7 c2948w7 = this.f19458f;
        c2948w7.f18103d = charSequence;
        TextView textView = c2948w7.f18120u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // p000.InterfaceC1432fa
    public final void onSupportActionModeFinished(AbstractC2861u5 abstractC2861u5) {
    }

    @Override // p000.InterfaceC1432fa
    public final void onSupportActionModeStarted(AbstractC2861u5 abstractC2861u5) {
    }
}
