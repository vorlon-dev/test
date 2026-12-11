package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ik2 extends AbstractC0438ao implements Menu {

    /* JADX INFO: renamed from: c */
    public final kj2 f7276c;

    public ik2(Context context, kj2 kj2Var) {
        super(context);
        if (kj2Var != null) {
            this.f7276c = kj2Var;
        } else {
            C0522cg.m1952l("Wrapped Object can not be null.");
            throw null;
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m1190c(this.f7276c.m6829a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f7276c.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = m1190c(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f7276c.addSubMenu(charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        w24 w24Var = (w24) this.f1023b;
        if (w24Var != null) {
            w24Var.clear();
        }
        this.f7276c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f7276c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        return m1190c(this.f7276c.findItem(i));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return m1190c(this.f7276c.getItem(i));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f7276c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.f7276c.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return this.f7276c.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.f7276c.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        if (((w24) this.f1023b) != null) {
            int i2 = 0;
            while (true) {
                w24 w24Var = (w24) this.f1023b;
                if (i2 >= w24Var.f18035c) {
                    break;
                }
                if (((ga4) w24Var.m10832f(i2)).getGroupId() == i) {
                    ((w24) this.f1023b).m10833g(i2);
                    i2--;
                }
                i2++;
            }
        }
        this.f7276c.removeGroup(i);
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        if (((w24) this.f1023b) != null) {
            int i2 = 0;
            while (true) {
                w24 w24Var = (w24) this.f1023b;
                if (i2 >= w24Var.f18035c) {
                    break;
                }
                if (((ga4) w24Var.m10832f(i2)).getItemId() == i) {
                    ((w24) this.f1023b).m10833g(i2);
                    break;
                }
                i2++;
            }
        }
        this.f7276c.removeItem(i);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        this.f7276c.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        this.f7276c.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        this.f7276c.setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f7276c.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f7276c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return this.f7276c.addSubMenu(i);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return this.f7276c.addSubMenu(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return this.f7276c.addSubMenu(i, i2, i3, i4);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return m1190c(this.f7276c.add(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m1190c(this.f7276c.m6829a(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return m1190c(this.f7276c.add(i, i2, i3, i4));
    }
}
