package p000;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AbstractC0073a;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.media3.extractor.metadata.dvbsi.AppInfoTableDecoder;
import com.zen.music.zenmusic.C1261R;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: ya */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutInflaterFactory2C3039ya extends AbstractC2557na implements ij2, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: w0 */
    public static final w24 f19494w0 = new w24(0);

    /* JADX INFO: renamed from: x0 */
    public static final int[] f19495x0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: y0 */
    public static final boolean f19496y0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A */
    public Window f19497A;

    /* JADX INFO: renamed from: B */
    public WindowCallbackC2866ua f19498B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC1432fa f19499C;

    /* JADX INFO: renamed from: D */
    public AbstractC2902v4 f19500D;

    /* JADX INFO: renamed from: E */
    public fa4 f19501E;

    /* JADX INFO: renamed from: F */
    public CharSequence f19502F;

    /* JADX INFO: renamed from: G */
    public ActionBarOverlayLayout f19503G;

    /* JADX INFO: renamed from: H */
    public kd1 f19504H;

    /* JADX INFO: renamed from: I */
    public r55 f19505I;

    /* JADX INFO: renamed from: J */
    public AbstractC2861u5 f19506J;

    /* JADX INFO: renamed from: K */
    public ActionBarContextView f19507K;

    /* JADX INFO: renamed from: L */
    public PopupWindow f19508L;

    /* JADX INFO: renamed from: M */
    public RunnableC2598oa f19509M;

    /* JADX INFO: renamed from: O */
    public boolean f19511O;

    /* JADX INFO: renamed from: P */
    public ViewGroup f19512P;

    /* JADX INFO: renamed from: Q */
    public TextView f19513Q;

    /* JADX INFO: renamed from: R */
    public View f19514R;

    /* JADX INFO: renamed from: S */
    public boolean f19515S;

    /* JADX INFO: renamed from: T */
    public boolean f19516T;

    /* JADX INFO: renamed from: U */
    public boolean f19517U;

    /* JADX INFO: renamed from: V */
    public boolean f19518V;

    /* JADX INFO: renamed from: W */
    public boolean f19519W;

    /* JADX INFO: renamed from: X */
    public boolean f19520X;

    /* JADX INFO: renamed from: Y */
    public boolean f19521Y;

    /* JADX INFO: renamed from: Z */
    public boolean f19522Z;

    /* JADX INFO: renamed from: a0 */
    public C2993xa[] f19523a0;

    /* JADX INFO: renamed from: b0 */
    public C2993xa f19524b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f19525c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f19526d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f19527e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f19528f0;

    /* JADX INFO: renamed from: g0 */
    public Configuration f19529g0;

    /* JADX INFO: renamed from: h0 */
    public final int f19530h0;

    /* JADX INFO: renamed from: i0 */
    public int f19531i0;

    /* JADX INFO: renamed from: j0 */
    public int f19532j0;

    /* JADX INFO: renamed from: k0 */
    public boolean f19533k0;

    /* JADX INFO: renamed from: l0 */
    public C2911va f19534l0;

    /* JADX INFO: renamed from: m0 */
    public C2911va f19535m0;

    /* JADX INFO: renamed from: n0 */
    public boolean f19536n0;

    /* JADX INFO: renamed from: o0 */
    public int f19537o0;

    /* JADX INFO: renamed from: q0 */
    public boolean f19539q0;

    /* JADX INFO: renamed from: r0 */
    public Rect f19540r0;

    /* JADX INFO: renamed from: s0 */
    public Rect f19541s0;

    /* JADX INFO: renamed from: t0 */
    public C2786sc f19542t0;

    /* JADX INFO: renamed from: u0 */
    public OnBackInvokedDispatcher f19543u0;

    /* JADX INFO: renamed from: v0 */
    public OnBackInvokedCallback f19544v0;

    /* JADX INFO: renamed from: y */
    public final Object f19545y;

    /* JADX INFO: renamed from: z */
    public final Context f19546z;

    /* JADX INFO: renamed from: N */
    public ws4 f19510N = null;

    /* JADX INFO: renamed from: p0 */
    public final RunnableC2598oa f19538p0 = new RunnableC2598oa(this, 0);

    public LayoutInflaterFactory2C3039ya(Context context, Window window, InterfaceC1432fa interfaceC1432fa, Object obj) {
        AbstractActivityC0470ba abstractActivityC0470ba = null;
        this.f19530h0 = -100;
        this.f19546z = context;
        this.f19499C = interfaceC1432fa;
        this.f19545y = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof AbstractActivityC0470ba)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    abstractActivityC0470ba = (AbstractActivityC0470ba) context;
                    break;
                }
            }
            if (abstractActivityC0470ba != null) {
                this.f19530h0 = ((LayoutInflaterFactory2C3039ya) abstractActivityC0470ba.getDelegate()).f19530h0;
            }
        }
        if (this.f19530h0 == -100) {
            String name = this.f19545y.getClass().getName();
            w24 w24Var = f19494w0;
            Integer num = (Integer) w24Var.get(name);
            if (num != null) {
                this.f19530h0 = num.intValue();
                w24Var.remove(this.f19545y.getClass().getName());
            }
        }
        if (window != null) {
            m11560p(window);
        }
        C0471bb.m1389c();
    }

    /* JADX INFO: renamed from: q */
    public static da2 m11547q(Context context) {
        da2 da2Var;
        da2 da2Var2;
        if (Build.VERSION.SDK_INT >= 33 || (da2Var = AbstractC2557na.f11052c) == null) {
            return null;
        }
        ea2 ea2Var = da2Var.f3546a;
        da2 da2VarM9483b = AbstractC2735ra.m9483b(context.getApplicationContext().getResources().getConfiguration());
        if (ea2Var.f4176a.isEmpty()) {
            da2Var2 = da2.f3545b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < da2VarM9483b.f3546a.f4176a.size() + ea2Var.f4176a.size()) {
                Locale locale = i < ea2Var.f4176a.size() ? ea2Var.f4176a.get(i) : da2VarM9483b.f3546a.f4176a.get(i - ea2Var.f4176a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            da2Var2 = new da2(new ea2(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return da2Var2.f3546a.f4176a.isEmpty() ? da2VarM9483b : da2Var2;
    }

    /* JADX INFO: renamed from: u */
    public static Configuration m11548u(Context context, int i, da2 da2Var, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (da2Var != null) {
            AbstractC2735ra.m9485d(configuration2, da2Var);
        }
        return configuration2;
    }

    /* JADX INFO: renamed from: A */
    public final C2993xa m11549A(int i) {
        C2993xa[] c2993xaArr = this.f19523a0;
        if (c2993xaArr == null || c2993xaArr.length <= i) {
            C2993xa[] c2993xaArr2 = new C2993xa[i + 1];
            if (c2993xaArr != null) {
                System.arraycopy(c2993xaArr, 0, c2993xaArr2, 0, c2993xaArr.length);
            }
            this.f19523a0 = c2993xaArr2;
            c2993xaArr = c2993xaArr2;
        }
        C2993xa c2993xa = c2993xaArr[i];
        if (c2993xa != null) {
            return c2993xa;
        }
        C2993xa c2993xa2 = new C2993xa();
        c2993xa2.f18813a = i;
        c2993xa2.f18826n = false;
        c2993xaArr[i] = c2993xa2;
        return c2993xa2;
    }

    /* JADX INFO: renamed from: B */
    public final void m11550B() {
        m11566x();
        if (this.f19517U && this.f19500D == null) {
            Object obj = this.f19545y;
            if (obj instanceof Activity) {
                this.f19500D = new gv4((Activity) obj, this.f19518V);
            } else if (obj instanceof Dialog) {
                this.f19500D = new gv4((Dialog) obj);
            }
            AbstractC2902v4 abstractC2902v4 = this.f19500D;
            if (abstractC2902v4 != null) {
                abstractC2902v4.mo3651o(this.f19539q0);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m11551C(int i) {
        this.f19537o0 = (1 << i) | this.f19537o0;
        if (this.f19536n0) {
            return;
        }
        View decorView = this.f19497A.getDecorView();
        WeakHashMap weakHashMap = cs4.f3237a;
        decorView.postOnAnimation(this.f19538p0);
        this.f19536n0 = true;
    }

    /* JADX INFO: renamed from: D */
    public final int m11552D(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            C0522cg.m1953m("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.f19535m0 == null) {
                            this.f19535m0 = new C2911va(this, context);
                        }
                        return this.f19535m0.mo430c();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return m11568z(context).mo430c();
                }
            }
            return i;
        }
        return -1;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m11553E() {
        boolean z = this.f19525c0;
        this.f19525c0 = false;
        C2993xa c2993xaM11549A = m11549A(0);
        if (!c2993xaM11549A.f18825m) {
            AbstractC2861u5 abstractC2861u5 = this.f19506J;
            if (abstractC2861u5 != null) {
                abstractC2861u5.mo3951a();
                return true;
            }
            m11550B();
            AbstractC2902v4 abstractC2902v4 = this.f19500D;
            if (abstractC2902v4 == null || !abstractC2902v4.mo3638b()) {
                return false;
            }
        } else if (!z) {
            m11563t(c2993xaM11549A, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0176, code lost:
    
        if (r2.f5691f.getCount() > 0) goto L88;
     */
    /* JADX INFO: renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11554F(p000.C2993xa r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LayoutInflaterFactory2C3039ya.m11554F(xa, android.view.KeyEvent):void");
    }

    /* JADX INFO: renamed from: G */
    public final boolean m11555G(C2993xa c2993xa, int i, KeyEvent keyEvent) {
        kj2 kj2Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c2993xa.f18823k || m11556H(c2993xa, keyEvent)) && (kj2Var = c2993xa.f18820h) != null) {
            return kj2Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0103  */
    /* JADX WARN: Code duplicated, block: B:82:0x0116  */
    /* JADX INFO: renamed from: H */
    public final boolean m11556H(C2993xa c2993xa, KeyEvent keyEvent) {
        kj2 kj2Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.f19528f0) {
            boolean z = c2993xa.f18823k;
            int i = c2993xa.f18813a;
            if (z) {
                return true;
            }
            C2993xa c2993xa2 = this.f19524b0;
            if (c2993xa2 != null && c2993xa2 != c2993xa) {
                m11563t(c2993xa2, false);
            }
            Window.Callback callback = this.f19497A.getCallback();
            if (callback != null) {
                c2993xa.f18819g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.f19503G) != null) {
                actionBarOverlayLayout4.m453e();
                ((ij4) actionBarOverlayLayout4.f538e).f7259l = true;
            }
            if (c2993xa.f18819g == null && (!z2 || !(this.f19500D instanceof fj4))) {
                kj2 kj2Var2 = c2993xa.f18820h;
                if (kj2Var2 == null || c2993xa.f18827o) {
                    if (kj2Var2 == null) {
                        Context context = this.f19546z;
                        if ((i == 0 || i == 108) && this.f19503G != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(C1261R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(C1261R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(C1261R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                t80 t80Var = new t80(context, 0);
                                t80Var.getTheme().setTo(themeNewTheme);
                                context = t80Var;
                            }
                        }
                        kj2 kj2Var3 = new kj2(context);
                        kj2Var3.f9273e = this;
                        kj2 kj2Var4 = c2993xa.f18820h;
                        if (kj2Var3 != kj2Var4) {
                            if (kj2Var4 != null) {
                                kj2Var4.m6838r(c2993xa.f18821i);
                            }
                            c2993xa.f18820h = kj2Var3;
                            g82 g82Var = c2993xa.f18821i;
                            if (g82Var != null) {
                                kj2Var3.m6830b(g82Var, kj2Var3.f9269a);
                            }
                        }
                        if (c2993xa.f18820h != null) {
                            if (z2 && (actionBarOverlayLayout2 = this.f19503G) != null) {
                                if (this.f19504H == null) {
                                    this.f19504H = new kd1(this, 4);
                                }
                                actionBarOverlayLayout2.m454f(c2993xa.f18820h, this.f19504H);
                            }
                            c2993xa.f18820h.m6843w();
                            if (callback.onCreatePanelMenu(i, c2993xa.f18820h)) {
                                c2993xa.f18827o = false;
                            } else {
                                kj2Var = c2993xa.f18820h;
                                if (kj2Var != null) {
                                    if (kj2Var != null) {
                                        kj2Var.m6838r(c2993xa.f18821i);
                                    }
                                    c2993xa.f18820h = null;
                                }
                                if (z2 && (actionBarOverlayLayout = this.f19503G) != null) {
                                    actionBarOverlayLayout.m454f(null, this.f19504H);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            if (this.f19504H == null) {
                                this.f19504H = new kd1(this, 4);
                            }
                            actionBarOverlayLayout2.m454f(c2993xa.f18820h, this.f19504H);
                        }
                        c2993xa.f18820h.m6843w();
                        if (callback.onCreatePanelMenu(i, c2993xa.f18820h)) {
                            kj2Var = c2993xa.f18820h;
                            if (kj2Var != null) {
                                if (kj2Var != null) {
                                    kj2Var.m6838r(c2993xa.f18821i);
                                }
                                c2993xa.f18820h = null;
                            }
                            if (z2) {
                                actionBarOverlayLayout.m454f(null, this.f19504H);
                            }
                        } else {
                            c2993xa.f18827o = false;
                        }
                    }
                }
                c2993xa.f18820h.m6843w();
                Bundle bundle = c2993xa.f18828p;
                if (bundle != null) {
                    c2993xa.f18820h.m6839s(bundle);
                    c2993xa.f18828p = null;
                }
                if (!callback.onPreparePanel(0, c2993xa.f18819g, c2993xa.f18820h)) {
                    if (z2 && (actionBarOverlayLayout3 = this.f19503G) != null) {
                        actionBarOverlayLayout3.m454f(null, this.f19504H);
                    }
                    c2993xa.f18820h.m6842v();
                    return false;
                }
                c2993xa.f18820h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                c2993xa.f18820h.m6842v();
            }
            c2993xa.f18823k = true;
            c2993xa.f18824l = false;
            this.f19524b0 = c2993xa;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public final void m11557I() {
        if (this.f19511O) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m11558J() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.f19543u0 != null && (m11549A(0).f18825m || this.f19506J != null)) {
                z = true;
            }
            if (z && this.f19544v0 == null) {
                this.f19544v0 = AbstractC2827ta.m9995b(this.f19543u0, this);
            } else {
                if (z || (onBackInvokedCallback = this.f19544v0) == null) {
                    return;
                }
                AbstractC2827ta.m9996c(this.f19543u0, onBackInvokedCallback);
                this.f19544v0 = null;
            }
        }
    }

    @Override // p000.AbstractC2557na
    /* JADX INFO: renamed from: a */
    public final void mo7689a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f19546z);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof LayoutInflaterFactory2C3039ya) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // p000.AbstractC2557na
    /* JADX INFO: renamed from: b */
    public final void mo7690b() {
        if (this.f19500D != null) {
            m11550B();
            if (this.f19500D.mo3643g()) {
                return;
            }
            m11551C(0);
        }
    }

    @Override // p000.AbstractC2557na
    /* JADX INFO: renamed from: d */
    public final void mo7691d() throws IllegalAccessException {
        String strM8051F;
        this.f19526d0 = true;
        m11559o(false, true);
        m11567y();
        Object obj = this.f19545y;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strM8051F = AbstractC2606oe.m8051F(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strM8051F = null;
            }
            if (strM8051F != null) {
                AbstractC2902v4 abstractC2902v4 = this.f19500D;
                if (abstractC2902v4 == null) {
                    this.f19539q0 = true;
                } else {
                    abstractC2902v4.mo3651o(true);
                }
            }
            synchronized (AbstractC2557na.f11057w) {
                AbstractC2557na.m7688g(this);
                AbstractC2557na.f11056v.add(new WeakReference(this));
            }
        }
        this.f19529g0 = new Configuration(this.f19546z.getResources().getConfiguration());
        this.f19527e0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // p000.AbstractC2557na
    /* JADX INFO: renamed from: e */
    public final void mo7692e() {
        if (this.f19545y instanceof Activity) {
            synchronized (AbstractC2557na.f11057w) {
                AbstractC2557na.m7688g(this);
            }
        }
        if (this.f19536n0) {
            this.f19497A.getDecorView().removeCallbacks(this.f19538p0);
        }
        this.f19528f0 = true;
        if (this.f19530h0 != -100) {
            Object obj = this.f19545y;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f19494w0.put(this.f19545y.getClass().getName(), Integer.valueOf(this.f19530h0));
            } else {
                f19494w0.remove(this.f19545y.getClass().getName());
            }
        } else {
            f19494w0.remove(this.f19545y.getClass().getName());
        }
        AbstractC2902v4 abstractC2902v4 = this.f19500D;
        if (abstractC2902v4 != null) {
            abstractC2902v4.mo3646j();
        }
        C2911va c2911va = this.f19534l0;
        if (c2911va != null) {
            c2911va.m428a();
        }
        C2911va c2911va2 = this.f19535m0;
        if (c2911va2 != null) {
            c2911va2.m428a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.m8738k() != false) goto L20;
     */
    @Override // p000.ij2
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo3956f(p000.kj2 r6) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LayoutInflaterFactory2C3039ya.mo3956f(kj2):void");
    }

    @Override // p000.AbstractC2557na
    /* JADX INFO: renamed from: h */
    public final boolean mo7693h(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.f19521Y && i == 108) {
            return false;
        }
        if (this.f19517U && i == 1) {
            this.f19517U = false;
        }
        if (i == 1) {
            m11557I();
            this.f19521Y = true;
            return true;
        }
        if (i == 2) {
            m11557I();
            this.f19515S = true;
            return true;
        }
        if (i == 5) {
            m11557I();
            this.f19516T = true;
            return true;
        }
        if (i == 10) {
            m11557I();
            this.f19519W = true;
            return true;
        }
        if (i == 108) {
            m11557I();
            this.f19517U = true;
            return true;
        }
        if (i != 109) {
            return this.f19497A.requestFeature(i);
        }
        m11557I();
        this.f19518V = true;
        return true;
    }

    @Override // p000.AbstractC2557na
    /* JADX INFO: renamed from: i */
    public final void mo7694i(int i) {
        m11566x();
        ViewGroup viewGroup = (ViewGroup) this.f19512P.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f19546z).inflate(i, viewGroup);
        this.f19498B.m10347a(this.f19497A.getCallback());
    }

    @Override // p000.AbstractC2557na
    /* JADX INFO: renamed from: j */
    public final void mo7695j(View view) {
        m11566x();
        ViewGroup viewGroup = (ViewGroup) this.f19512P.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f19498B.m10347a(this.f19497A.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // p000.ij2
    /* JADX INFO: renamed from: k */
    public final boolean mo3961k(kj2 kj2Var, MenuItem menuItem) {
        C2993xa c2993xa;
        Window.Callback callback = this.f19497A.getCallback();
        if (callback != null && !this.f19528f0) {
            kj2 kj2VarMo3340k = kj2Var.mo3340k();
            C2993xa[] c2993xaArr = this.f19523a0;
            int length = c2993xaArr != null ? c2993xaArr.length : 0;
            for (int i = 0; i < length; i++) {
                c2993xa = c2993xaArr[i];
                if (c2993xa != null && c2993xa.f18820h == kj2VarMo3340k) {
                    if (c2993xa != null) {
                        return callback.onMenuItemSelected(c2993xa.f18813a, menuItem);
                    }
                }
            }
            c2993xa = null;
            if (c2993xa != null) {
                return callback.onMenuItemSelected(c2993xa.f18813a, menuItem);
            }
        }
        return false;
    }

    @Override // p000.AbstractC2557na
    /* JADX INFO: renamed from: l */
    public final void mo7696l(View view, ViewGroup.LayoutParams layoutParams) {
        m11566x();
        ViewGroup viewGroup = (ViewGroup) this.f19512P.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f19498B.m10347a(this.f19497A.getCallback());
    }

    @Override // p000.AbstractC2557na
    /* JADX INFO: renamed from: m */
    public final void mo7697m(CharSequence charSequence) {
        this.f19502F = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f19503G;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        AbstractC2902v4 abstractC2902v4 = this.f19500D;
        if (abstractC2902v4 != null) {
            abstractC2902v4.mo3655s(charSequence);
            return;
        }
        TextView textView = this.f19513Q;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // p000.AbstractC2557na
    /* JADX INFO: renamed from: n */
    public final AbstractC2861u5 mo7698n(InterfaceC2822t5 interfaceC2822t5) {
        AbstractC2861u5 abstractC2861u5OnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        if (interfaceC2822t5 == null) {
            C0522cg.m1952l("ActionMode callback can not be null.");
            return null;
        }
        AbstractC2861u5 abstractC2861u5 = this.f19506J;
        if (abstractC2861u5 != null) {
            abstractC2861u5.mo3951a();
        }
        kx4 kx4Var = new kx4(this, interfaceC2822t5);
        m11550B();
        AbstractC2902v4 abstractC2902v4 = this.f19500D;
        InterfaceC1432fa interfaceC1432fa = this.f19499C;
        if (abstractC2902v4 != null) {
            AbstractC2861u5 abstractC2861u5Mo4334u = abstractC2902v4.mo4334u(kx4Var);
            this.f19506J = abstractC2861u5Mo4334u;
            if (abstractC2861u5Mo4334u != null) {
                interfaceC1432fa.onSupportActionModeStarted(abstractC2861u5Mo4334u);
            }
        }
        if (this.f19506J == null) {
            ws4 ws4Var = this.f19510N;
            if (ws4Var != null) {
                ws4Var.m11086b();
            }
            AbstractC2861u5 abstractC2861u6 = this.f19506J;
            if (abstractC2861u6 != null) {
                abstractC2861u6.mo3951a();
            }
            if (this.f19528f0) {
                abstractC2861u5OnWindowStartingSupportActionMode = null;
            } else {
                try {
                    abstractC2861u5OnWindowStartingSupportActionMode = interfaceC1432fa.onWindowStartingSupportActionMode(kx4Var);
                } catch (AbstractMethodError unused) {
                    abstractC2861u5OnWindowStartingSupportActionMode = null;
                }
            }
            if (abstractC2861u5OnWindowStartingSupportActionMode != null) {
                this.f19506J = abstractC2861u5OnWindowStartingSupportActionMode;
            } else {
                int i = 1;
                if (this.f19507K == null) {
                    boolean z = this.f19520X;
                    Context context = this.f19546z;
                    if (z) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(C1261R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            t80 t80Var = new t80(context, 0);
                            t80Var.getTheme().setTo(themeNewTheme);
                            context = t80Var;
                        }
                        this.f19507K = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, C1261R.attr.actionModePopupWindowStyle);
                        this.f19508L = popupWindow;
                        popupWindow.setWindowLayoutType(2);
                        this.f19508L.setContentView(this.f19507K);
                        this.f19508L.setWidth(-1);
                        context.getTheme().resolveAttribute(C1261R.attr.actionBarSize, typedValue, true);
                        this.f19507K.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.f19508L.setHeight(-2);
                        this.f19509M = new RunnableC2598oa(this, i);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.f19512P.findViewById(C1261R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            m11550B();
                            AbstractC2902v4 abstractC2902v5 = this.f19500D;
                            Context contextMo3641e = abstractC2902v5 != null ? abstractC2902v5.mo3641e() : null;
                            if (contextMo3641e != null) {
                                context = contextMo3641e;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            this.f19507K = (ActionBarContextView) viewStubCompat.m484a();
                        }
                    }
                }
                if (this.f19507K != null) {
                    ws4 ws4Var2 = this.f19510N;
                    if (ws4Var2 != null) {
                        ws4Var2.m11086b();
                    }
                    this.f19507K.m446e();
                    Context context2 = this.f19507K.getContext();
                    ActionBarContextView actionBarContextView = this.f19507K;
                    m54 m54Var = new m54();
                    m54Var.f10351c = context2;
                    m54Var.f10352d = actionBarContextView;
                    m54Var.f10353e = kx4Var;
                    kj2 kj2Var = new kj2(actionBarContextView.getContext());
                    kj2Var.f9280l = 1;
                    m54Var.f10356w = kj2Var;
                    kj2Var.f9273e = m54Var;
                    if (((InterfaceC2822t5) kx4Var.f9527a).mo6989f(m54Var, kj2Var)) {
                        m54Var.mo3958h();
                        this.f19507K.m444c(m54Var);
                        this.f19506J = m54Var;
                        boolean z2 = this.f19511O && (viewGroup = this.f19512P) != null && viewGroup.isLaidOut();
                        ActionBarContextView actionBarContextView2 = this.f19507K;
                        if (z2) {
                            actionBarContextView2.setAlpha(0.0f);
                            ws4 ws4VarM2768a = cs4.m2768a(this.f19507K);
                            ws4VarM2768a.m11085a(1.0f);
                            this.f19510N = ws4VarM2768a;
                            ws4VarM2768a.m11088d(new C2648pa(this, i));
                        } else {
                            actionBarContextView2.setAlpha(1.0f);
                            this.f19507K.setVisibility(0);
                            if (this.f19507K.getParent() instanceof View) {
                                View view = (View) this.f19507K.getParent();
                                WeakHashMap weakHashMap = cs4.f3237a;
                                view.requestApplyInsets();
                            }
                        }
                        if (this.f19508L != null) {
                            this.f19497A.getDecorView().post(this.f19509M);
                        }
                    } else {
                        this.f19506J = null;
                    }
                }
            }
            AbstractC2861u5 abstractC2861u7 = this.f19506J;
            if (abstractC2861u7 != null) {
                interfaceC1432fa.onSupportActionModeStarted(abstractC2861u7);
            }
            m11558J();
            this.f19506J = this.f19506J;
        }
        m11558J();
        return this.f19506J;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00f9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public final boolean m11559o(boolean z, boolean z2) throws IllegalAccessException {
        int i;
        boolean z3;
        Object obj;
        Object obj2;
        LongSparseArray longSparseArray;
        if (this.f19528f0) {
            return false;
        }
        int i2 = this.f19530h0;
        if (i2 == -100) {
            i2 = AbstractC2557na.f11051b;
        }
        Context context = this.f19546z;
        int iM11552D = m11552D(context, i2);
        int i3 = Build.VERSION.SDK_INT;
        da2 da2VarM11547q = i3 < 33 ? m11547q(context) : null;
        if (!z2 && da2VarM11547q != null) {
            da2VarM11547q = AbstractC2735ra.m9483b(context.getResources().getConfiguration());
        }
        Configuration configurationM11548u = m11548u(context, iM11552D, da2VarM11547q, null, false);
        boolean z4 = this.f19533k0;
        boolean z5 = true;
        z5 = true;
        z5 = true;
        z5 = true;
        z5 = true;
        z5 = true;
        z5 = true;
        Object obj3 = this.f19545y;
        if (z4 || !(obj3 instanceof Activity)) {
            this.f19533k0 = true;
            i = this.f19532j0;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj3.getClass()), i3 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.f19532j0 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    this.f19532j0 = 0;
                }
                this.f19533k0 = true;
                i = this.f19532j0;
            }
        }
        Configuration configuration = this.f19529g0;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i4 = configuration.uiMode & 48;
        int i5 = configurationM11548u.uiMode & 48;
        da2 da2VarM9483b = AbstractC2735ra.m9483b(configuration);
        da2 da2VarM9483b2 = da2VarM11547q == null ? null : AbstractC2735ra.m9483b(configurationM11548u);
        int i6 = i4 != i5 ? 512 : 0;
        if (da2VarM9483b2 != null && !da2VarM9483b.equals(da2VarM9483b2)) {
            i6 |= 8196;
        }
        if (((~i) & i6) != 0 && z && this.f19526d0 && ((f19496y0 || this.f19527e0) && (obj3 instanceof Activity))) {
            Activity activity = (Activity) obj3;
            if (activity.isChild()) {
                z3 = false;
            } else {
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 31 && (i6 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationM11548u.getLayoutDirection());
                }
                if (i7 >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new k61(activity, z5 ? 1 : 0));
                }
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i6 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i & i6) == i6;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i5;
            if (da2VarM9483b2 != null) {
                AbstractC2735ra.m9485d(configuration2, da2VarM9483b2);
            }
            resources.updateConfiguration(configuration2, null);
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 26 && i8 < 28) {
                if (!g36.f5598r) {
                    try {
                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                        g36.f5597q = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException e2) {
                        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e2);
                    }
                    g36.f5598r = true;
                }
                Field field = g36.f5597q;
                if (field != null) {
                    try {
                        obj = field.get(resources);
                    } catch (IllegalAccessException e3) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e3);
                        obj = null;
                    }
                    if (obj != null) {
                        if (!g36.f5592l) {
                            try {
                                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                g36.f5591k = declaredField2;
                                declaredField2.setAccessible(true);
                            } catch (NoSuchFieldException e4) {
                                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e4);
                            }
                            g36.f5592l = true;
                        }
                        Field field2 = g36.f5591k;
                        if (field2 != null) {
                            try {
                                obj2 = field2.get(obj);
                            } catch (IllegalAccessException e5) {
                                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e5);
                                obj2 = null;
                            }
                        } else {
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!g36.f5594n) {
                                try {
                                    g36.f5593m = Class.forName("android.content.res.ThemedResourceCache");
                                } catch (ClassNotFoundException e6) {
                                    Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e6);
                                }
                                g36.f5594n = true;
                            }
                            Class cls = g36.f5593m;
                            if (cls != null) {
                                if (!g36.f5596p) {
                                    try {
                                        Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                        g36.f5595o = declaredField3;
                                        declaredField3.setAccessible(true);
                                    } catch (NoSuchFieldException e7) {
                                        Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e7);
                                    }
                                    g36.f5596p = true;
                                }
                                Field field3 = g36.f5595o;
                                if (field3 != null) {
                                    try {
                                        longSparseArray = (LongSparseArray) field3.get(obj2);
                                    } catch (IllegalAccessException e8) {
                                        Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e8);
                                        longSparseArray = null;
                                    }
                                    if (longSparseArray != null) {
                                        longSparseArray.clear();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i9 = this.f19531i0;
            if (i9 != 0) {
                context.setTheme(i9);
                context.getTheme().applyStyle(this.f19531i0, true);
            }
            if (z6 && (obj3 instanceof Activity)) {
                Activity activity2 = (Activity) obj3;
                if (activity2 instanceof f72) {
                    if (((i72) ((f72) activity2).getLifecycle()).f7024d.compareTo(v62.f17491c) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.f19527e0 && !this.f19528f0) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z5 && (obj3 instanceof AbstractActivityC0470ba)) {
            if ((i6 & 512) != 0) {
                ((AbstractActivityC0470ba) obj3).onNightModeChanged(iM11552D);
            }
            if ((i6 & 4) != 0) {
                ((AbstractActivityC0470ba) obj3).onLocalesChanged(da2VarM11547q);
            }
        }
        if (da2VarM9483b2 != null) {
            AbstractC2735ra.m9484c(AbstractC2735ra.m9483b(context.getResources().getConfiguration()));
        }
        if (i2 == 0) {
            m11568z(context).m432e();
        } else {
            C2911va c2911va = this.f19534l0;
            if (c2911va != null) {
                c2911va.m428a();
            }
        }
        C2911va c2911va2 = this.f19535m0;
        if (i2 == 3) {
            if (c2911va2 == null) {
                this.f19535m0 = new C2911va(this, context);
            }
            this.f19535m0.m432e();
        } else if (c2911va2 != null) {
            c2911va2.m428a();
        }
        return z5;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c2454lb;
        View view2 = null;
        if (this.f19542t0 == null) {
            int[] iArr = hk3.f6667j;
            Context context2 = this.f19546z;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f19542t0 = new C2786sc();
            } else {
                try {
                    this.f19542t0 = (C2786sc) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f19542t0 = new C2786sc();
                }
            }
        }
        C2786sc c2786sc = this.f19542t0;
        int i = cr4.f3219a;
        c2786sc.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, hk3.f6681x, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context t80Var = (resourceId == 0 || ((context instanceof t80) && ((t80) context).f15940a == resourceId)) ? context : new t80(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                c2454lb = new C2454lb(t80Var, attributeSet);
                break;
            case 1:
                c2454lb = new C1515ha(t80Var, attributeSet);
                break;
            case 2:
                c2454lb = new C1563ib(t80Var, attributeSet);
                break;
            case 3:
                c2454lb = c2786sc.mo2130e(t80Var, attributeSet);
                break;
            case 4:
                c2454lb = new C1433fb(t80Var, attributeSet, C1261R.attr.imageButtonStyle);
                break;
            case 5:
                c2454lb = new C2558nb(t80Var, attributeSet);
                break;
            case 6:
                c2454lb = new C3085zb(t80Var, attributeSet);
                break;
            case 7:
                c2454lb = c2786sc.mo2129d(t80Var, attributeSet);
                break;
            case 8:
                c2454lb = new C2697qc(t80Var, attributeSet);
                break;
            case 9:
                c2454lb = new C1516hb(t80Var, attributeSet, 0);
                break;
            case 10:
                c2454lb = c2786sc.mo2126a(t80Var, attributeSet);
                break;
            case 11:
                c2454lb = c2786sc.mo2128c(t80Var, attributeSet);
                break;
            case 12:
                c2454lb = new C1308db(t80Var, attributeSet);
                break;
            case 13:
                c2454lb = c2786sc.mo2127b(t80Var, attributeSet);
                break;
            default:
                c2454lb = null;
                break;
        }
        if (c2454lb == null && context != t80Var) {
            Object[] objArr = c2786sc.f15348a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, Constants.CLASS);
            }
            try {
                objArr[0] = t80Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = C2786sc.f15346g;
                        if (i2 < 3) {
                            View viewM9810f = c2786sc.m9810f(t80Var, str, strArr[i2]);
                            if (viewM9810f != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewM9810f;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewM9810f2 = c2786sc.m9810f(t80Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewM9810f2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            c2454lb = view2;
        }
        if (c2454lb != null) {
            Context context3 = c2454lb.getContext();
            if ((context3 instanceof ContextWrapper) && c2454lb.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, C2786sc.f15342c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c2454lb.setOnClickListener(new ViewOnClickListenerC2740rc(c2454lb, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = t80Var.obtainStyledAttributes(attributeSet, C2786sc.f15343d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = cs4.f3237a;
                    new rr4(C1261R.id.tag_accessibility_heading, Boolean.class, 0, 28, 2).m9839f(c2454lb, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = t80Var.obtainStyledAttributes(attributeSet, C2786sc.f15344e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    cs4.m2777j(c2454lb, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = t80Var.obtainStyledAttributes(attributeSet, C2786sc.f15345f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = cs4.f3237a;
                    new rr4(C1261R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).m9839f(c2454lb, Boolean.valueOf(z2));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return c2454lb;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    /* JADX INFO: renamed from: p */
    public final void m11560p(Window window) {
        Drawable drawableM11729e;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f19497A != null) {
            C0522cg.m1953m("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof WindowCallbackC2866ua) {
            C0522cg.m1953m("AppCompat has already installed itself into the Window");
            return;
        }
        WindowCallbackC2866ua windowCallbackC2866ua = new WindowCallbackC2866ua(this, callback);
        this.f19498B = windowCallbackC2866ua;
        window.setCallback(windowCallbackC2866ua);
        Context context = this.f19546z;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, f19495x0);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableM11729e = null;
        } else {
            C0471bb c0471bbM1388a = C0471bb.m1388a();
            synchronized (c0471bbM1388a) {
                drawableM11729e = c0471bbM1388a.f1417a.m11729e(context, resourceId, true);
            }
        }
        if (drawableM11729e != null) {
            window.setBackgroundDrawable(drawableM11729e);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f19497A = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f19543u0) != null) {
            return;
        }
        Object obj = this.f19545y;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f19544v0) != null) {
            AbstractC2827ta.m9996c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f19544v0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f19543u0 = AbstractC2827ta.m9994a(activity);
            } else {
                this.f19543u0 = null;
            }
        } else {
            this.f19543u0 = null;
        }
        m11558J();
    }

    /* JADX INFO: renamed from: r */
    public final void m11561r(int i, C2993xa c2993xa, kj2 kj2Var) {
        if (kj2Var == null) {
            if (c2993xa == null && i >= 0) {
                C2993xa[] c2993xaArr = this.f19523a0;
                if (i < c2993xaArr.length) {
                    c2993xa = c2993xaArr[i];
                }
            }
            if (c2993xa != null) {
                kj2Var = c2993xa.f18820h;
            }
        }
        if ((c2993xa == null || c2993xa.f18825m) && !this.f19528f0) {
            WindowCallbackC2866ua windowCallbackC2866ua = this.f19498B;
            Window.Callback callback = this.f19497A.getCallback();
            windowCallbackC2866ua.getClass();
            try {
                windowCallbackC2866ua.f16856e = true;
                callback.onPanelClosed(i, kj2Var);
            } finally {
                windowCallbackC2866ua.f16856e = false;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m11562s(kj2 kj2Var) {
        C2643p5 c2643p5;
        if (this.f19522Z) {
            return;
        }
        this.f19522Z = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f19503G;
        actionBarOverlayLayout.m453e();
        ActionMenuView actionMenuView = ((ij4) actionBarOverlayLayout.f538e).f7248a.f594a;
        if (actionMenuView != null && (c2643p5 = actionMenuView.f549I) != null) {
            c2643p5.m8737j();
            C2509m5 c2509m5 = c2643p5.f13148I;
            if (c2509m5 != null && c2509m5.m11633b()) {
                c2509m5.f19796i.dismiss();
            }
        }
        Window.Callback callback = this.f19497A.getCallback();
        if (callback != null && !this.f19528f0) {
            callback.onPanelClosed(108, kj2Var);
        }
        this.f19522Z = false;
    }

    /* JADX INFO: renamed from: t */
    public final void m11563t(C2993xa c2993xa, boolean z) {
        C2951wa c2951wa;
        ActionBarOverlayLayout actionBarOverlayLayout;
        if (z && c2993xa.f18813a == 0 && (actionBarOverlayLayout = this.f19503G) != null) {
            actionBarOverlayLayout.m453e();
            if (((ij4) actionBarOverlayLayout.f538e).f7248a.m476o()) {
                m11562s(c2993xa.f18820h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f19546z.getSystemService("window");
        if (windowManager != null && c2993xa.f18825m && (c2951wa = c2993xa.f18817e) != null) {
            windowManager.removeView(c2951wa);
            if (z) {
                m11561r(c2993xa.f18813a, c2993xa, null);
            }
        }
        c2993xa.f18823k = false;
        c2993xa.f18824l = false;
        c2993xa.f18825m = false;
        c2993xa.f18818f = null;
        c2993xa.f18826n = true;
        if (this.f19524b0 == c2993xa) {
            this.f19524b0 = null;
        }
        if (c2993xa.f18813a == 0) {
            m11558J();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x0121  */
    /* JADX WARN: Code duplicated, block: B:89:0x0125  */
    /* JADX WARN: Code duplicated, block: B:91:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0134 A[RETURN] */
    /* JADX INFO: renamed from: v */
    public final boolean m11564v(KeyEvent keyEvent) {
        View decorView;
        int keyCode;
        C2993xa c2993xaM11549A;
        ActionBarOverlayLayout actionBarOverlayLayout;
        Context context;
        boolean z;
        boolean zM482u;
        boolean zM11556H;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        C2643p5 c2643p5;
        C2993xa c2993xaM11549A2;
        Object obj = this.f19545y;
        if ((!(obj instanceof e52) && !(obj instanceof DialogInterfaceC3036y7)) || (decorView = this.f19497A.getDecorView()) == null || !nz1.m7915o(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                WindowCallbackC2866ua windowCallbackC2866ua = this.f19498B;
                Window.Callback callback = this.f19497A.getCallback();
                windowCallbackC2866ua.getClass();
                try {
                    windowCallbackC2866ua.f16855d = true;
                    boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                    windowCallbackC2866ua.f16855d = false;
                    if (!zDispatchKeyEvent) {
                        keyCode = keyEvent.getKeyCode();
                        if (keyEvent.getAction() == 0) {
                            if (keyCode != 4) {
                                this.f19525c0 = (keyEvent.getFlags() & 128) != 0;
                                return false;
                            }
                            if (keyCode == 82) {
                                if (keyEvent.getRepeatCount() == 0) {
                                    c2993xaM11549A2 = m11549A(0);
                                    if (!c2993xaM11549A2.f18825m) {
                                        m11556H(c2993xaM11549A2, keyEvent);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (keyCode != 4) {
                            if (keyCode == 82) {
                                if (this.f19506J == null) {
                                    c2993xaM11549A = m11549A(0);
                                    actionBarOverlayLayout = this.f19503G;
                                    context = this.f19546z;
                                    if (actionBarOverlayLayout != null) {
                                        actionBarOverlayLayout.m453e();
                                        toolbar = ((ij4) actionBarOverlayLayout.f538e).f7248a;
                                        if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.f594a) == null || !actionMenuView.f548H || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                            z = c2993xaM11549A.f18825m;
                                            if (!z || c2993xaM11549A.f18824l) {
                                                m11563t(c2993xaM11549A, true);
                                                zM482u = z;
                                            } else {
                                                if (c2993xaM11549A.f18823k) {
                                                    if (c2993xaM11549A.f18827o) {
                                                        c2993xaM11549A.f18823k = false;
                                                        zM11556H = m11556H(c2993xaM11549A, keyEvent);
                                                    } else {
                                                        zM11556H = true;
                                                    }
                                                    if (zM11556H) {
                                                        m11554F(c2993xaM11549A, keyEvent);
                                                        zM482u = true;
                                                    }
                                                }
                                                zM482u = false;
                                            }
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f19503G;
                                            actionBarOverlayLayout2.m453e();
                                            if (((ij4) actionBarOverlayLayout2.f538e).f7248a.m476o()) {
                                                ActionBarOverlayLayout actionBarOverlayLayout3 = this.f19503G;
                                                actionBarOverlayLayout3.m453e();
                                                ActionMenuView actionMenuView2 = ((ij4) actionBarOverlayLayout3.f538e).f7248a.f594a;
                                                if (actionMenuView2 != null && (c2643p5 = actionMenuView2.f549I) != null && c2643p5.m8737j()) {
                                                    zM482u = true;
                                                }
                                            } else if (!this.f19528f0 && m11556H(c2993xaM11549A, keyEvent)) {
                                                ActionBarOverlayLayout actionBarOverlayLayout4 = this.f19503G;
                                                actionBarOverlayLayout4.m453e();
                                                zM482u = ((ij4) actionBarOverlayLayout4.f538e).f7248a.m482u();
                                            }
                                            zM482u = false;
                                        }
                                    } else {
                                        z = c2993xaM11549A.f18825m;
                                        if (z) {
                                        }
                                        m11563t(c2993xaM11549A, true);
                                        zM482u = z;
                                    }
                                    if (zM482u) {
                                        audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                        if (audioManager != null) {
                                            audioManager.playSoundEffect(0);
                                            return true;
                                        }
                                        Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (m11553E()) {
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    windowCallbackC2866ua.f16855d = false;
                    throw th;
                }
            } else {
                keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0) {
                    if (keyCode != 4) {
                        this.f19525c0 = (keyEvent.getFlags() & 128) != 0;
                        return false;
                    }
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            c2993xaM11549A2 = m11549A(0);
                            if (!c2993xaM11549A2.f18825m) {
                                m11556H(c2993xaM11549A2, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (this.f19506J == null) {
                            c2993xaM11549A = m11549A(0);
                            actionBarOverlayLayout = this.f19503G;
                            context = this.f19546z;
                            if (actionBarOverlayLayout != null) {
                                actionBarOverlayLayout.m453e();
                                toolbar = ((ij4) actionBarOverlayLayout.f538e).f7248a;
                                if (toolbar.getVisibility() == 0) {
                                    z = c2993xaM11549A.f18825m;
                                    if (z) {
                                    }
                                    m11563t(c2993xaM11549A, true);
                                    zM482u = z;
                                } else {
                                    z = c2993xaM11549A.f18825m;
                                    if (z) {
                                    }
                                    m11563t(c2993xaM11549A, true);
                                    zM482u = z;
                                }
                            } else {
                                z = c2993xaM11549A.f18825m;
                                if (z) {
                                }
                                m11563t(c2993xaM11549A, true);
                                zM482u = z;
                            }
                            if (zM482u) {
                                audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                if (audioManager != null) {
                                    audioManager.playSoundEffect(0);
                                    return true;
                                }
                                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (m11553E()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final void m11565w(int i) {
        C2993xa c2993xaM11549A = m11549A(i);
        if (c2993xaM11549A.f18820h != null) {
            Bundle bundle = new Bundle();
            c2993xaM11549A.f18820h.m6840t(bundle);
            if (bundle.size() > 0) {
                c2993xaM11549A.f18828p = bundle;
            }
            c2993xaM11549A.f18820h.m6843w();
            c2993xaM11549A.f18820h.clear();
        }
        c2993xaM11549A.f18827o = true;
        c2993xaM11549A.f18826n = true;
        if ((i == 108 || i == 0) && this.f19503G != null) {
            C2993xa c2993xaM11549A2 = m11549A(0);
            c2993xaM11549A2.f18823k = false;
            m11556H(c2993xaM11549A2, null);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m11566x() {
        ViewGroup viewGroup;
        if (this.f19511O) {
            return;
        }
        Context context = this.f19546z;
        int[] iArr = hk3.f6667j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            C0522cg.m1953m("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            mo7693h(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            mo7693h(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            mo7693h(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            mo7693h(10);
        }
        this.f19520X = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        m11567y();
        this.f19497A.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f19521Y) {
            viewGroup = this.f19519W ? (ViewGroup) layoutInflaterFrom.inflate(C1261R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(C1261R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f19520X) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(C1261R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f19518V = false;
            this.f19517U = false;
        } else if (this.f19517U) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(C1261R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new t80(context, typedValue.resourceId) : context).inflate(C1261R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(C1261R.id.decor_content_parent);
            this.f19503G = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f19497A.getCallback());
            if (this.f19518V) {
                this.f19503G.m452d(109);
            }
            if (this.f19515S) {
                this.f19503G.m452d(2);
            }
            if (this.f19516T) {
                this.f19503G.m452d(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f19517U + ", windowActionBarOverlay: " + this.f19518V + ", android:windowIsFloating: " + this.f19520X + ", windowActionModeOverlay: " + this.f19519W + ", windowNoTitle: " + this.f19521Y + " }");
        }
        kl5 kl5Var = new kl5(this, 3);
        WeakHashMap weakHashMap = cs4.f3237a;
        vr4.m10716c(viewGroup, kl5Var);
        if (this.f19503G == null) {
            this.f19513Q = (TextView) viewGroup.findViewById(C1261R.id.title);
        }
        boolean z = dt4.f3901a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C1261R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f19497A.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f19497A.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new gr3(this, 4));
        this.f19512P = viewGroup;
        Object obj = this.f19545y;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f19502F;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f19503G;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                AbstractC2902v4 abstractC2902v4 = this.f19500D;
                if (abstractC2902v4 != null) {
                    abstractC2902v4.mo3655s(title);
                } else {
                    TextView textView = this.f19513Q;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f19512P.findViewById(R.id.content);
        View decorView = this.f19497A.getDecorView();
        contentFrameLayout2.f566v.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f19511O = true;
        C2993xa c2993xaM11549A = m11549A(0);
        if (this.f19528f0 || c2993xaM11549A.f18820h != null) {
            return;
        }
        m11551C(108);
    }

    /* JADX INFO: renamed from: y */
    public final void m11567y() {
        if (this.f19497A == null) {
            Object obj = this.f19545y;
            if (obj instanceof Activity) {
                m11560p(((Activity) obj).getWindow());
            }
        }
        if (this.f19497A != null) {
            return;
        }
        C0522cg.m1953m("We have not been given a Window");
    }

    /* JADX INFO: renamed from: z */
    public final AbstractC0073a m11568z(Context context) {
        if (this.f19534l0 == null) {
            if (jf4.f8400e == null) {
                Context applicationContext = context.getApplicationContext();
                jf4.f8400e = new jf4(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f19534l0 = new C2911va(this, jf4.f8400e);
        }
        return this.f19534l0;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
