package p000;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class kj2 implements Menu {

    /* JADX INFO: renamed from: z */
    public static final int[] f9268z = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    public final Context f9269a;

    /* JADX INFO: renamed from: b */
    public final Resources f9270b;

    /* JADX INFO: renamed from: c */
    public boolean f9271c;

    /* JADX INFO: renamed from: d */
    public final boolean f9272d;

    /* JADX INFO: renamed from: e */
    public ij2 f9273e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f9274f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f9275g;

    /* JADX INFO: renamed from: h */
    public boolean f9276h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f9277i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f9278j;

    /* JADX INFO: renamed from: k */
    public boolean f9279k;

    /* JADX INFO: renamed from: m */
    public CharSequence f9281m;

    /* JADX INFO: renamed from: n */
    public Drawable f9282n;

    /* JADX INFO: renamed from: o */
    public View f9283o;

    /* JADX INFO: renamed from: w */
    public rj2 f9291w;

    /* JADX INFO: renamed from: y */
    public boolean f9293y;

    /* JADX INFO: renamed from: l */
    public int f9280l = 0;

    /* JADX INFO: renamed from: p */
    public boolean f9284p = false;

    /* JADX INFO: renamed from: q */
    public boolean f9285q = false;

    /* JADX INFO: renamed from: r */
    public boolean f9286r = false;

    /* JADX INFO: renamed from: s */
    public boolean f9287s = false;

    /* JADX INFO: renamed from: t */
    public boolean f9288t = false;

    /* JADX INFO: renamed from: u */
    public final ArrayList f9289u = new ArrayList();

    /* JADX INFO: renamed from: v */
    public final CopyOnWriteArrayList f9290v = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: x */
    public boolean f9292x = false;

    public kj2(Context context) {
        boolean zM8785u;
        boolean z = false;
        this.f9269a = context;
        Resources resources = context.getResources();
        this.f9270b = resources;
        this.f9274f = new ArrayList();
        this.f9275g = new ArrayList();
        this.f9276h = true;
        this.f9277i = new ArrayList();
        this.f9278j = new ArrayList();
        this.f9279k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int i = ds4.f3887a;
            if (Build.VERSION.SDK_INT >= 28) {
                zM8785u = p80.m8785u(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zM8785u = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zM8785u) {
                z = true;
            }
        }
        this.f9272d = z;
    }

    /* JADX INFO: renamed from: a */
    public final rj2 m6829a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            C0522cg.m1952l("order does not contain a valid category.");
            return null;
        }
        int i6 = (f9268z[i5] << 16) | (65535 & i3);
        rj2 rj2Var = new rj2(this, i, i2, i3, i6, charSequence, this.f9280l);
        ArrayList arrayList = this.f9274f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((rj2) arrayList.get(size)).f14802d <= i6) {
                i4 = size + 1;
                arrayList.add(i4, rj2Var);
                m6836p(true);
                return rj2Var;
            }
        }
        i4 = 0;
        arrayList.add(i4, rj2Var);
        m6836p(true);
        return rj2Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return m6829a(0, 0, 0, this.f9270b.getString(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f9269a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            rj2 rj2VarM6829a = m6829a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            rj2VarM6829a.setIcon(resolveInfo.loadIcon(packageManager));
            rj2VarM6829a.f14805g = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = rj2VarM6829a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        rj2 rj2VarM6829a = m6829a(i, i2, i3, charSequence);
        e84 e84Var = new e84(this.f9269a, this, rj2VarM6829a);
        rj2VarM6829a.f14813o = e84Var;
        e84Var.setHeaderTitle(rj2VarM6829a.f14803e);
        return e84Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m6830b(ek2 ek2Var, Context context) {
        this.f9290v.add(new WeakReference(ek2Var));
        ek2Var.mo1502i(context, this);
        this.f9279k = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m6831c(boolean z) {
        if (this.f9288t) {
            return;
        }
        this.f9288t = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f9290v;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ek2 ek2Var = (ek2) weakReference.get();
            if (ek2Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                ek2Var.mo1267c(this, z);
            }
        }
        this.f9288t = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        rj2 rj2Var = this.f9291w;
        if (rj2Var != null) {
            mo3336d(rj2Var);
        }
        this.f9274f.clear();
        m6836p(true);
    }

    public final void clearHeader() {
        this.f9282n = null;
        this.f9281m = null;
        this.f9283o = null;
        m6836p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m6831c(true);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo3336d(rj2 rj2Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f9290v;
        boolean zMo1500d = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f9291w == rj2Var) {
            m6843w();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ek2 ek2Var = (ek2) weakReference.get();
                if (ek2Var != null) {
                    zMo1500d = ek2Var.mo1500d(rj2Var);
                    if (zMo1500d) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            m6842v();
            if (zMo1500d) {
                this.f9291w = null;
            }
        }
        return zMo1500d;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo3337e(kj2 kj2Var, MenuItem menuItem) {
        ij2 ij2Var = this.f9273e;
        return ij2Var != null && ij2Var.mo3961k(kj2Var, menuItem);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo3338f(rj2 rj2Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f9290v;
        boolean zMo1501h = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m6843w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ek2 ek2Var = (ek2) weakReference.get();
            if (ek2Var != null) {
                zMo1501h = ek2Var.mo1501h(rj2Var);
                if (zMo1501h) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        m6842v();
        if (zMo1501h) {
            this.f9291w = rj2Var;
        }
        return zMo1501h;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f9274f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            rj2 rj2Var = (rj2) arrayList.get(i2);
            if (rj2Var.f14799a == i) {
                return rj2Var;
            }
            if (rj2Var.hasSubMenu() && (menuItemFindItem = rj2Var.f14813o.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final rj2 m6832g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.f9289u;
        arrayList.clear();
        m6833h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (rj2) arrayList.get(0);
        }
        boolean zMo3342n = mo3342n();
        for (int i2 = 0; i2 < size; i2++) {
            rj2 rj2Var = (rj2) arrayList.get(i2);
            char c = zMo3342n ? rj2Var.f14808j : rj2Var.f14806h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zMo3342n && c == '\b' && i == 67))) {
                return rj2Var;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f9274f.get(i);
    }

    /* JADX INFO: renamed from: h */
    public final void m6833h(List list, int i, KeyEvent keyEvent) {
        boolean zMo3342n = mo3342n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList = this.f9274f;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                rj2 rj2Var = (rj2) arrayList.get(i2);
                if (rj2Var.hasSubMenu()) {
                    rj2Var.f14813o.m6833h(list, i, keyEvent);
                }
                char c = zMo3342n ? rj2Var.f14808j : rj2Var.f14806h;
                if ((modifiers & 69647) == ((zMo3342n ? rj2Var.f14809k : rj2Var.f14807i) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zMo3342n && c == '\b' && i == 67)) && rj2Var.isEnabled()) {
                        list.add(rj2Var);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f9293y) {
            return true;
        }
        ArrayList arrayList = this.f9274f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((rj2) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m6834i() {
        ArrayList arrayListM6835l = m6835l();
        if (this.f9279k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f9290v;
            boolean zMo1270g = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ek2 ek2Var = (ek2) weakReference.get();
                if (ek2Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zMo1270g |= ek2Var.mo1270g();
                }
            }
            ArrayList arrayList = this.f9277i;
            ArrayList arrayList2 = this.f9278j;
            if (zMo1270g) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM6835l.size();
                for (int i = 0; i < size; i++) {
                    rj2 rj2Var = (rj2) arrayListM6835l.get(i);
                    if ((rj2Var.f14822x & 32) == 32) {
                        arrayList.add(rj2Var);
                    } else {
                        arrayList2.add(rj2Var);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m6835l());
            }
            this.f9279k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m6832g(i, keyEvent) != null;
    }

    /* JADX INFO: renamed from: j */
    public String mo3339j() {
        return "android:menu:actionviewstates";
    }

    /* JADX INFO: renamed from: l */
    public final ArrayList m6835l() {
        boolean z = this.f9276h;
        ArrayList arrayList = this.f9275g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f9274f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            rj2 rj2Var = (rj2) arrayList2.get(i);
            if (rj2Var.isVisible()) {
                arrayList.add(rj2Var);
            }
        }
        this.f9276h = false;
        this.f9279k = true;
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo3341m() {
        return this.f9292x;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo3342n() {
        return this.f9271c;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo3343o() {
        return this.f9272d;
    }

    /* JADX INFO: renamed from: p */
    public final void m6836p(boolean z) {
        if (this.f9284p) {
            this.f9285q = true;
            if (z) {
                this.f9286r = true;
                return;
            }
            return;
        }
        if (z) {
            this.f9276h = true;
            this.f9279k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f9290v;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m6843w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ek2 ek2Var = (ek2) weakReference.get();
            if (ek2Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                ek2Var.mo1269f();
            }
        }
        m6842v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return m6837q(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        rj2 rj2VarM6832g = m6832g(i, keyEvent);
        boolean zM6837q = rj2VarM6832g != null ? m6837q(rj2VarM6832g, null, i2) : false;
        if ((i2 & 2) != 0) {
            m6831c(true);
        }
        return zM6837q;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ac A[SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    public final boolean m6837q(MenuItem menuItem, ek2 ek2Var, int i) {
        sj2 sj2Var;
        boolean zExpandActionView;
        sj2 sj2Var2;
        boolean z;
        e84 e84Var;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        ek2 ek2Var2;
        rj2 rj2Var = (rj2) menuItem;
        boolean zMo1266b = false;
        if (rj2Var == null || !rj2Var.isEnabled()) {
            return false;
        }
        kj2 kj2Var = rj2Var.f14812n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = rj2Var.f14814p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(rj2Var)) && !kj2Var.mo3337e(kj2Var, rj2Var)) {
            Intent intent = rj2Var.f14805g;
            if (intent != null) {
                try {
                    kj2Var.f9269a.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    sj2Var = rj2Var.f14796A;
                    if (sj2Var == null) {
                    }
                    zExpandActionView = false;
                    sj2Var2 = rj2Var.f14796A;
                    if (sj2Var2 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (rj2Var.m9526e()) {
                        zExpandActionView |= rj2Var.expandActionView();
                        if (zExpandActionView) {
                            m6831c(true);
                        }
                    } else if (rj2Var.hasSubMenu()) {
                        if ((i & 4) == 0) {
                            m6831c(false);
                        }
                        if (!rj2Var.hasSubMenu()) {
                            e84 e84Var2 = new e84(this.f9269a, this, rj2Var);
                            rj2Var.f14813o = e84Var2;
                            e84Var2.setHeaderTitle(rj2Var.f14803e);
                        }
                        e84Var = rj2Var.f14813o;
                        if (z) {
                            sj2Var2.f15483b.onPrepareSubMenu(e84Var);
                        }
                        copyOnWriteArrayList = this.f9290v;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (ek2Var != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                ek2Var2 = (ek2) weakReference.get();
                                if (ek2Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zMo1266b) {
                                    zMo1266b = ek2Var2.mo1266b(e84Var);
                                }
                            }
                        }
                        zExpandActionView |= zMo1266b;
                        if (!zExpandActionView) {
                            m6831c(true);
                        }
                    } else {
                        if ((i & 4) == 0) {
                            m6831c(false);
                        }
                        if (!rj2Var.hasSubMenu()) {
                            e84 e84Var3 = new e84(this.f9269a, this, rj2Var);
                            rj2Var.f14813o = e84Var3;
                            e84Var3.setHeaderTitle(rj2Var.f14803e);
                        }
                        e84Var = rj2Var.f14813o;
                        if (z) {
                            sj2Var2.f15483b.onPrepareSubMenu(e84Var);
                        }
                        copyOnWriteArrayList = this.f9290v;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zMo1266b = ek2Var != null ? ek2Var.mo1266b(e84Var) : false;
                            while (r8.hasNext()) {
                                ek2Var2 = (ek2) weakReference.get();
                                if (ek2Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zMo1266b) {
                                    zMo1266b = ek2Var2.mo1266b(e84Var);
                                }
                            }
                        }
                        zExpandActionView |= zMo1266b;
                        if (!zExpandActionView) {
                            m6831c(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                sj2Var = rj2Var.f14796A;
                if (sj2Var == null && sj2Var.f15483b.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        sj2Var2 = rj2Var.f14796A;
        if (sj2Var2 == null && sj2Var2.f15483b.hasSubMenu()) {
            z = true;
        } else {
            z = false;
        }
        if (rj2Var.m9526e()) {
            zExpandActionView |= rj2Var.expandActionView();
            if (zExpandActionView) {
                m6831c(true);
            }
        } else if (rj2Var.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                m6831c(false);
            }
            if (!rj2Var.hasSubMenu()) {
                e84 e84Var4 = new e84(this.f9269a, this, rj2Var);
                rj2Var.f14813o = e84Var4;
                e84Var4.setHeaderTitle(rj2Var.f14803e);
            }
            e84Var = rj2Var.f14813o;
            if (z) {
                sj2Var2.f15483b.onPrepareSubMenu(e84Var);
            }
            copyOnWriteArrayList = this.f9290v;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (ek2Var != null) {
                }
                while (r8.hasNext()) {
                    ek2Var2 = (ek2) weakReference.get();
                    if (ek2Var2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zMo1266b) {
                        zMo1266b = ek2Var2.mo1266b(e84Var);
                    }
                }
            }
            zExpandActionView |= zMo1266b;
            if (!zExpandActionView) {
                m6831c(true);
            }
        } else if ((i & 1) == 0) {
            m6831c(true);
        }
        return zExpandActionView;
    }

    /* JADX INFO: renamed from: r */
    public final void m6838r(ek2 ek2Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f9290v;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ek2 ek2Var2 = (ek2) weakReference.get();
            if (ek2Var2 == null || ek2Var2 == ek2Var) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f9274f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((rj2) arrayList.get(i3)).f14800b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((rj2) arrayList.get(i3)).f14800b != i) {
                    break;
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    arrayList.remove(i3);
                }
                i2 = i4;
            }
            m6836p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f9274f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((rj2) arrayList.get(i2)).f14799a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i2);
        m6836p(true);
    }

    /* JADX INFO: renamed from: s */
    public final void m6839s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo3339j());
        int size = this.f9274f.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((e84) item.getSubMenu()).m6839s(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f9274f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            rj2 rj2Var = (rj2) arrayList.get(i2);
            if (rj2Var.f14800b == i) {
                rj2Var.f14822x = (rj2Var.f14822x & (-5)) | (z2 ? 4 : 0);
                rj2Var.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f9292x = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f9274f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            rj2 rj2Var = (rj2) arrayList.get(i2);
            if (rj2Var.f14800b == i) {
                rj2Var.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f9274f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            rj2 rj2Var = (rj2) arrayList.get(i2);
            if (rj2Var.f14800b == i) {
                int i3 = rj2Var.f14822x;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                rj2Var.f14822x = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            m6836p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f9271c = z;
        m6836p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f9274f.size();
    }

    /* JADX INFO: renamed from: t */
    public final void m6840t(Bundle bundle) {
        int size = this.f9274f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((e84) item.getSubMenu()).m6840t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo3339j(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m6841u(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.f9283o = view;
            this.f9281m = null;
            this.f9282n = null;
        } else {
            if (i > 0) {
                this.f9281m = this.f9270b.getText(i);
            } else if (charSequence != null) {
                this.f9281m = charSequence;
            }
            if (i2 > 0) {
                this.f9282n = this.f9269a.getDrawable(i2);
            } else if (drawable != null) {
                this.f9282n = drawable;
            }
            this.f9283o = null;
        }
        m6836p(false);
    }

    /* JADX INFO: renamed from: v */
    public final void m6842v() {
        this.f9284p = false;
        if (this.f9285q) {
            this.f9285q = false;
            m6836p(this.f9286r);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m6843w() {
        if (this.f9284p) {
            return;
        }
        this.f9284p = true;
        this.f9285q = false;
        this.f9286r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m6829a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m6829a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return m6829a(i, i2, i3, this.f9270b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f9270b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f9270b.getString(i4));
    }

    /* JADX INFO: renamed from: k */
    public kj2 mo3340k() {
        return this;
    }
}
