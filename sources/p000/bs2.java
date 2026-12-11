package p000;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bs2 {

    /* JADX INFO: renamed from: a */
    public ViewParent f1710a;

    /* JADX INFO: renamed from: b */
    public ViewParent f1711b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f1712c;

    /* JADX INFO: renamed from: d */
    public boolean f1713d;

    /* JADX INFO: renamed from: e */
    public int[] f1714e;

    public bs2(ViewGroup viewGroup) {
        this.f1712c = viewGroup;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1627a(float f, float f2, boolean z) {
        ViewParent viewParentM1631e;
        if (this.f1713d && (viewParentM1631e = m1631e(0)) != null) {
            try {
                return viewParentM1631e.onNestedFling(this.f1712c, f, f2, z);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM1631e + " does not implement interface method onNestedFling", e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1628b(float f, float f2) {
        ViewParent viewParentM1631e;
        if (this.f1713d && (viewParentM1631e = m1631e(0)) != null) {
            try {
                return viewParentM1631e.onNestedPreFling(this.f1712c, f, f2);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM1631e + " does not implement interface method onNestedPreFling", e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1629c(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParentM1631e;
        int i4;
        int i5;
        int[] iArr3;
        if (!this.f1713d || (viewParentM1631e = m1631e(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f1712c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (this.f1714e == null) {
                this.f1714e = new int[2];
            }
            iArr3 = this.f1714e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (viewParentM1631e instanceof cs2) {
            ((cs2) viewParentM1631e).onNestedPreScroll(viewGroup, i, i2, iArr3, i3);
        } else if (i3 == 0) {
            try {
                viewParentM1631e.onNestedPreScroll(viewGroup, i, i2, iArr3);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM1631e + " does not implement interface method onNestedPreScroll", e);
            }
        }
        if (iArr2 != null) {
            viewGroup = viewGroup;
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        viewGroup = viewGroup;
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1630d(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentM1631e;
        int i6;
        int i7;
        int[] iArr3;
        if (this.f1713d && (viewParentM1631e = m1631e(i5)) != null) {
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                ViewGroup viewGroup = this.f1712c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    if (this.f1714e == null) {
                        this.f1714e = new int[2];
                    }
                    int[] iArr4 = this.f1714e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentM1631e instanceof ds2) {
                    ((ds2) viewParentM1631e).onNestedScroll(viewGroup, i, i2, i3, i4, i5, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i3;
                    iArr3[1] = iArr3[1] + i4;
                    if (viewParentM1631e instanceof cs2) {
                        ((cs2) viewParentM1631e).onNestedScroll(viewGroup, i, i2, i3, i4, i5);
                    } else if (i5 == 0) {
                        try {
                            viewParentM1631e.onNestedScroll(viewGroup, i, i2, i3, i4);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentM1631e + " does not implement interface method onNestedScroll", e);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i6;
                    iArr[1] = iArr[1] - i7;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final ViewParent m1631e(int i) {
        if (i == 0) {
            return this.f1710a;
        }
        if (i != 1) {
            return null;
        }
        return this.f1711b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1632f(int i) {
        return m1631e(i) != null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1633g(int i, int i2) {
        boolean zOnStartNestedScroll;
        if (!m1632f(i2)) {
            if (this.f1713d) {
                View view = this.f1712c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z = parent instanceof cs2;
                    if (z) {
                        zOnStartNestedScroll = ((cs2) parent).onStartNestedScroll(view2, view, i, i2);
                    } else if (i2 == 0) {
                        try {
                            zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e);
                            zOnStartNestedScroll = false;
                        }
                    } else {
                        zOnStartNestedScroll = false;
                    }
                    if (zOnStartNestedScroll) {
                        if (i2 == 0) {
                            this.f1710a = parent;
                        } else if (i2 == 1) {
                            this.f1711b = parent;
                        }
                        if (z) {
                            ((cs2) parent).onNestedScrollAccepted(view2, view, i, i2);
                        } else if (i2 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i);
                            } catch (AbstractMethodError e2) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e2);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m1634h(int i) {
        ViewParent viewParentM1631e = m1631e(i);
        if (viewParentM1631e != null) {
            boolean z = viewParentM1631e instanceof cs2;
            ViewGroup viewGroup = this.f1712c;
            if (z) {
                ((cs2) viewParentM1631e).onStopNestedScroll(viewGroup, i);
            } else if (i == 0) {
                try {
                    viewParentM1631e.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentM1631e + " does not implement interface method onStopNestedScroll", e);
                }
            }
            if (i == 0) {
                this.f1710a = null;
            } else {
                if (i != 1) {
                    return;
                }
                this.f1711b = null;
            }
        }
    }
}
