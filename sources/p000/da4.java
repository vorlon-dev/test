package p000;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class da4 implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: d */
    public static final Class[] f3549d = {MenuItem.class};

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3550a = 0;

    /* JADX INFO: renamed from: b */
    public Object f3551b;

    /* JADX INFO: renamed from: c */
    public Object f3552c;

    public da4(vj2 vj2Var, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f3552c = vj2Var;
        this.f3551b = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        boolean zBooleanValue;
        switch (this.f3550a) {
            case 0:
                Object obj = this.f3551b;
                Method method = (Method) this.f3552c;
                try {
                    if (method.getReturnType() == Boolean.TYPE) {
                        zBooleanValue = ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                    } else {
                        method.invoke(obj, menuItem);
                        zBooleanValue = true;
                    }
                    return zBooleanValue;
                } catch (Exception e) {
                    qg1.m9205m(e);
                    return false;
                }
            default:
                return ((MenuItem.OnMenuItemClickListener) this.f3551b).onMenuItemClick(((vj2) this.f3552c).m1190c(menuItem));
        }
    }

    public /* synthetic */ da4() {
    }
}
