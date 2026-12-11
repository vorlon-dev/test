package p000;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.work.impl.WorkDatabase;
import com.zen.music.zenmusic.C1261R;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class kl5 implements t23, InterfaceC1517hc, fw0, ka1, ew0, hh2, qg3, wa0, dj4, f35, InterfaceC2879un, q35 {

    /* JADX INFO: renamed from: c */
    public static volatile kl5 f9337c;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9338a;

    /* JADX INFO: renamed from: b */
    public Object f9339b;

    public kl5(int i) {
        this.f9338a = i;
        switch (i) {
            case 5:
                this.f9339b = new AtomicReference(null);
                break;
            case 9:
                this.f9339b = new ConcurrentHashMap(16);
                break;
            case 17:
                this.f9339b = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 19:
                break;
            default:
                this.f9339b = new CopyOnWriteArrayList();
                break;
        }
    }

    /* JADX INFO: renamed from: t */
    public static kl5 m6870t(Object obj) {
        if (obj != null) {
            return new kl5(obj, 15);
        }
        C0522cg.m1954n("instance cannot be null");
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static final kl5 m6871x(Activity activity) {
        o25 o25Var;
        synchronized (activity) {
            try {
                d72 fragment = y62.getFragment(activity);
                o25Var = (o25) fragment.mo2917b(o25.class, "LifecycleObserverOnStop");
                if (o25Var == null) {
                    o25Var = new o25(fragment);
                    o25Var.f11558a = new ArrayList();
                    o25Var.mLifecycleFragment.mo2916a("LifecycleObserverOnStop", o25Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new kl5(o25Var);
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: a */
    public void mo3519a() {
        h35 h35Var = (h35) this.f9339b;
        Lock lock = h35Var.f6322a;
        lock.lock();
        try {
            h35Var.f6332v = new z25(h35Var, h35Var.f6329s, h35Var.f6330t, h35Var.f6325d, h35Var.f6331u, lock, h35Var.f6324c);
            h35Var.f6332v.mo3523l();
            h35Var.f6323b.signalAll();
        } finally {
            h35Var.f6322a.unlock();
        }
    }

    @Override // p000.ka1
    public Object apply() {
        return (AbstractC2691q6) this.f9339b;
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: b */
    public o55 mo3520b(o55 o55Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // p000.InterfaceC2879un
    /* JADX INFO: renamed from: c */
    public void mo6872c(int i) {
        ((ee1) this.f9339b).mo3371c(i);
    }

    @Override // p000.hh2
    /* JADX INFO: renamed from: e */
    public Object mo3407e(Object obj, Object obj2) {
        return ((x91) this.f9339b).apply(obj2);
    }

    @Override // p000.qg3
    /* JADX INFO: renamed from: f */
    public void mo6385f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p000.qg3
    /* JADX INFO: renamed from: g */
    public void mo6386g(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f9339b).setResultCode(i);
    }

    @Override // p000.th3
    public Object get() {
        switch (this.f9338a) {
            case 7:
                return new lx4((Context) ((gr3) this.f9339b).f6099b, new dl4(2), new dl4(1), 9);
            case 15:
                return this.f9339b;
            default:
                return new nz3((u14) ((sh3) this.f9339b).get());
        }
    }

    @Override // p000.wa0
    /* JADX INFO: renamed from: h */
    public Object mo6873h(va0 va0Var) {
        return ((n91) this.f9339b).invoke(va0Var);
    }

    @Override // p000.q35
    /* JADX INFO: renamed from: j */
    public void mo1823j(Bundle bundle) {
        z45 z45Var = (z45) this.f9339b;
        z45Var.f20314x.lock();
        try {
            Bundle bundle2 = z45Var.f20310t;
            if (bundle2 == null) {
                z45Var.f20310t = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            z45Var.f20311u = n60.f10986f;
            z45Var.m11881j();
        } finally {
            z45Var.f20314x.unlock();
        }
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: k */
    public boolean mo3522k() {
        return true;
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: l */
    public void mo3523l() {
        h35 h35Var = (h35) this.f9339b;
        Iterator it = h35Var.f6327f.values().iterator();
        while (it.hasNext()) {
            ((od1) it.next()).m11714d();
        }
        h35Var.f6335y.f2010E = Collections.EMPTY_SET;
    }

    @Override // p000.q35
    /* JADX INFO: renamed from: n */
    public void mo1825n(n60 n60Var) {
        z45 z45Var = (z45) this.f9339b;
        z45Var.f20314x.lock();
        try {
            z45Var.f20311u = n60Var;
            z45Var.m11881j();
        } finally {
            z45Var.f20314x.unlock();
        }
    }

    @Override // p000.q35
    /* JADX INFO: renamed from: o */
    public void mo1826o(int i) {
        n60 n60Var;
        z45 z45Var = (z45) this.f9339b;
        Lock lock = z45Var.f20314x;
        Lock lock2 = z45Var.f20314x;
        lock.lock();
        try {
            if (!z45Var.f20313w && (n60Var = z45Var.f20312v) != null && n60Var.m7672j()) {
                z45Var.f20313w = true;
                z45Var.f20306e.mo3371c(i);
                return;
            }
            z45Var.f20313w = false;
            z45Var.f20303b.mo1826o(i);
            z45Var.f20312v = null;
            z45Var.f20311u = null;
        } finally {
            lock2.unlock();
        }
    }

    @Override // p000.InterfaceC2879un
    public void onConnected() {
        ((ee1) this.f9339b).mo3372u(null);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p000.t23
    /* JADX INFO: renamed from: r */
    public fw4 mo6874r(View view, fw4 fw4Var) {
        int i;
        boolean z;
        fw4 fw4VarMo7583b;
        tv4 nv4Var;
        boolean z2;
        boolean z3;
        cw4 cw4Var = fw4Var.f5432a;
        int i2 = cw4Var.mo2812l().f8771b;
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) this.f9339b;
        Context context = layoutInflaterFactory2C3039ya.f19546z;
        int i3 = cw4Var.mo2812l().f8771b;
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C3039ya.f19507K;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            i = 0;
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C3039ya.f19507K.getLayoutParams();
            if (layoutInflaterFactory2C3039ya.f19507K.isShown()) {
                if (layoutInflaterFactory2C3039ya.f19540r0 == null) {
                    layoutInflaterFactory2C3039ya.f19540r0 = new Rect();
                    layoutInflaterFactory2C3039ya.f19541s0 = new Rect();
                }
                Rect rect = layoutInflaterFactory2C3039ya.f19540r0;
                Rect rect2 = layoutInflaterFactory2C3039ya.f19541s0;
                rect.set(cw4Var.mo2812l().f8770a, cw4Var.mo2812l().f8771b, cw4Var.mo2812l().f8772c, cw4Var.mo2812l().f8773d);
                ViewGroup viewGroup = layoutInflaterFactory2C3039ya.f19512P;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z4 = dt4.f3901a;
                    at4.m1233a(viewGroup, rect, rect2);
                    z3 = true;
                } else {
                    if (dt4.f3901a) {
                        z3 = true;
                    } else {
                        dt4.f3901a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            dt4.f3902b = declaredMethod;
                            if (declaredMethod.isAccessible()) {
                                z3 = true;
                            } else {
                                z3 = true;
                                try {
                                    dt4.f3902b.setAccessible(true);
                                } catch (NoSuchMethodException unused) {
                                    Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                                }
                            }
                        } catch (NoSuchMethodException unused2) {
                            z3 = true;
                        }
                    }
                    Method method = dt4.f3902b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception e) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                        }
                    }
                }
                int i4 = rect.top;
                int i5 = rect.left;
                int i6 = rect.right;
                ViewGroup viewGroup2 = layoutInflaterFactory2C3039ya.f19512P;
                WeakHashMap weakHashMap = cs4.f3237a;
                fw4 fw4VarM11060a = wr4.m11060a(viewGroup2);
                int i7 = fw4VarM11060a == null ? 0 : fw4VarM11060a.f5432a.mo2812l().f8770a;
                int i8 = fw4VarM11060a == null ? 0 : fw4VarM11060a.f5432a.mo2812l().f8772c;
                if (marginLayoutParams.topMargin == i4 && marginLayoutParams.leftMargin == i5 && marginLayoutParams.rightMargin == i6) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i4;
                    marginLayoutParams.leftMargin = i5;
                    marginLayoutParams.rightMargin = i6;
                    z2 = z3;
                }
                if (i4 <= 0 || layoutInflaterFactory2C3039ya.f19514R != null) {
                    View view2 = layoutInflaterFactory2C3039ya.f19514R;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i9 = marginLayoutParams2.height;
                        int i10 = marginLayoutParams.topMargin;
                        if (i9 != i10 || marginLayoutParams2.leftMargin != i7 || marginLayoutParams2.rightMargin != i8) {
                            marginLayoutParams2.height = i10;
                            marginLayoutParams2.leftMargin = i7;
                            marginLayoutParams2.rightMargin = i8;
                            layoutInflaterFactory2C3039ya.f19514R.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    layoutInflaterFactory2C3039ya.f19514R = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i7;
                    layoutParams.rightMargin = i8;
                    layoutInflaterFactory2C3039ya.f19512P.addView(layoutInflaterFactory2C3039ya.f19514R, -1, layoutParams);
                }
                View view4 = layoutInflaterFactory2C3039ya.f19514R;
                boolean z5 = view4 != null ? z3 : false;
                if (z5 && view4.getVisibility() != 0) {
                    View view5 = layoutInflaterFactory2C3039ya.f19514R;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(C1261R.color.abc_decor_view_status_guard_light) : context.getColor(C1261R.color.abc_decor_view_status_guard));
                }
                if (!layoutInflaterFactory2C3039ya.f19519W && z5) {
                    i3 = 0;
                }
                z = z5;
                i = 0;
            } else {
                i = 0;
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    z2 = true;
                    z = false;
                } else {
                    z = false;
                    z2 = false;
                }
            }
            if (z2) {
                layoutInflaterFactory2C3039ya.f19507K.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = layoutInflaterFactory2C3039ya.f19514R;
        if (view6 != null) {
            view6.setVisibility(z ? i : 8);
        }
        if (i2 != i3) {
            int i11 = cw4Var.mo2812l().f8770a;
            int i12 = cw4Var.mo2812l().f8772c;
            int i13 = cw4Var.mo2812l().f8773d;
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 36) {
                nv4Var = new sv4(fw4Var);
            } else if (i14 >= 35) {
                nv4Var = new rv4(fw4Var);
            } else if (i14 >= 34) {
                nv4Var = new qv4(fw4Var);
            } else if (i14 >= 31) {
                nv4Var = new pv4(fw4Var);
            } else if (i14 >= 30) {
                nv4Var = new ov4(fw4Var);
            } else {
                nv4Var = i14 >= 29 ? new nv4(fw4Var) : new mv4(fw4Var);
            }
            nv4Var.mo7585e(jx1.m6611a(i11, i3, i12, i13));
            fw4VarMo7583b = nv4Var.mo7583b();
        } else {
            fw4VarMo7583b = fw4Var;
        }
        WeakHashMap weakHashMap2 = cs4.f3237a;
        WindowInsets windowInsetsM3970b = fw4VarMo7583b.m3970b();
        if (windowInsetsM3970b == null) {
            return fw4VarMo7583b;
        }
        WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsM3970b);
        return !windowInsetsOnApplyWindowInsets.equals(windowInsetsM3970b) ? fw4.m3969c(windowInsetsOnApplyWindowInsets, view) : fw4VarMo7583b;
    }

    /* JADX INFO: renamed from: u */
    public String m6875u(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            o22 o22Var = (o22) this.f9339b;
            t32 t32Var = new t32(stringWriter, o22Var.f11551a, o22Var.f11552b, o22Var.f11553c, o22Var.f11554d);
            t32Var.m9934h(obj);
            t32Var.m9936j();
            t32Var.f15830b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: v */
    public Iterator m6876v(a54 a54Var, CharSequence charSequence) {
        return new y44(this, a54Var, charSequence);
    }

    /* JADX INFO: renamed from: w */
    public InputStream m6877w() {
        InputStream inputStream = (InputStream) this.f9339b;
        this.f9339b = null;
        return inputStream;
    }

    /* JADX INFO: renamed from: y */
    public JSONObject m6878y() throws Throwable {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.f9339b;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(u30.m10258S(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        u30.m10294o(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    u30.m10294o(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            u30.m10294o(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            u30.m10294o(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: d */
    public void mo3521d(Bundle bundle) {
    }

    /* JADX INFO: renamed from: i */
    public void mo4473i(int i) {
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: p */
    public void mo3524p(int i) {
    }

    /* JADX INFO: renamed from: s */
    public void mo4475s(int i) {
    }

    /* JADX INFO: renamed from: m */
    public void mo4474m(int i, float f) {
    }

    public kl5(o25 o25Var) {
        this.f9338a = 1;
        this.f9339b = new WeakReference(o25Var);
    }

    public /* synthetic */ kl5(Object obj, int i) {
        this.f9338a = i;
        this.f9339b = obj;
    }

    public kl5(WorkDatabase workDatabase) {
        this.f9338a = 14;
        workDatabase.getClass();
        this.f9339b = workDatabase;
    }

    public kl5(kz0 kz0Var) {
        this.f9338a = 6;
        this.f9339b = new File((File) kz0Var.f9546c, "com.crashlytics.settings.json");
    }

    public kl5(EditText editText) {
        this.f9338a = 10;
        this.f9339b = new se3(editText);
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: q */
    public void mo3525q(n60 n60Var, C2826t9 c2826t9, boolean z) {
    }
}
