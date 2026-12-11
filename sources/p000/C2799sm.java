package p000;

import android.util.Log;
import io.ktor.sse.ServerSentEventKt;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: renamed from: sm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2799sm implements n71 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f15556a;

    /* JADX INFO: renamed from: b */
    public int f15557b;

    /* JADX INFO: renamed from: c */
    public int f15558c;

    /* JADX INFO: renamed from: d */
    public int f15559d;

    /* JADX INFO: renamed from: e */
    public int f15560e;

    /* JADX INFO: renamed from: f */
    public int f15561f;

    /* JADX INFO: renamed from: g */
    public boolean f15562g;

    /* JADX INFO: renamed from: h */
    public String f15563h;

    /* JADX INFO: renamed from: i */
    public int f15564i;

    /* JADX INFO: renamed from: j */
    public CharSequence f15565j;

    /* JADX INFO: renamed from: k */
    public int f15566k;

    /* JADX INFO: renamed from: l */
    public CharSequence f15567l;

    /* JADX INFO: renamed from: m */
    public ArrayList f15568m;

    /* JADX INFO: renamed from: n */
    public ArrayList f15569n;

    /* JADX INFO: renamed from: o */
    public boolean f15570o;

    /* JADX INFO: renamed from: p */
    public final q71 f15571p;

    /* JADX INFO: renamed from: q */
    public boolean f15572q;

    /* JADX INFO: renamed from: r */
    public int f15573r;

    public C2799sm(q71 q71Var) {
        q71Var.m9110G();
        d71 d71Var = q71Var.f13949v;
        if (d71Var != null) {
            d71Var.f3494b.getClassLoader();
        }
        this.f15556a = new ArrayList();
        this.f15570o = false;
        this.f15573r = -1;
        this.f15571p = q71Var;
    }

    @Override // p000.n71
    /* JADX INFO: renamed from: a */
    public final boolean mo7677a(ArrayList arrayList, ArrayList arrayList2) {
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f15562g) {
            return true;
        }
        this.f15571p.f13931d.add(this);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m9869b(c81 c81Var) {
        this.f15556a.add(c81Var);
        c81Var.f2106d = this.f15557b;
        c81Var.f2107e = this.f15558c;
        c81Var.f2108f = this.f15559d;
        c81Var.f2109g = this.f15560e;
    }

    /* JADX INFO: renamed from: c */
    public final void m9870c(int i) {
        if (this.f15562g) {
            if (q71.m9101J(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.f15556a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                c81 c81Var = (c81) arrayList.get(i2);
                t61 t61Var = c81Var.f2104b;
                if (t61Var != null) {
                    t61Var.mBackStackNesting += i;
                    if (q71.m9101J(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + c81Var.f2104b + " to " + c81Var.f2104b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m9871d(boolean z) {
        if (this.f15572q) {
            C0522cg.m1953m("commit already called");
            return 0;
        }
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new wc2());
            m9873f("  ", printWriter, true);
            printWriter.close();
        }
        this.f15572q = true;
        boolean z2 = this.f15562g;
        q71 q71Var = this.f15571p;
        if (z2) {
            this.f15573r = q71Var.f13937j.getAndIncrement();
        } else {
            this.f15573r = -1;
        }
        q71Var.m9152x(this, z);
        return this.f15573r;
    }

    /* JADX INFO: renamed from: e */
    public final void m9872e(int i, t61 t61Var, String str) {
        String str2 = t61Var.mPreviousWho;
        if (str2 != null) {
            b81.m1345c(t61Var, str2);
        }
        Class<?> cls = t61Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            qg1.m9199g(cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state.", "Fragment ");
            return;
        }
        if (str != null) {
            String str3 = t61Var.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(t61Var);
                sb.append(": was ");
                C0522cg.m1953m(n32.m7636l(sb, t61Var.mTag, " now ", str));
                return;
            }
            t61Var.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                gu0.m4316g("Can't add fragment ", t61Var, " with tag ", str, " to container view with no id");
                return;
            }
            int i2 = t61Var.mFragmentId;
            if (i2 != 0 && i2 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(t61Var);
                int i3 = t61Var.mFragmentId;
                sb2.append(": was ");
                sb2.append(i3);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            t61Var.mFragmentId = i;
            t61Var.mContainerId = i;
        }
        m9869b(new c81(t61Var, 1));
        t61Var.mFragmentManager = this.f15571p;
    }

    /* JADX INFO: renamed from: f */
    public final void m9873f(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f15563h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f15573r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f15572q);
            if (this.f15561f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f15561f));
            }
            if (this.f15557b != 0 || this.f15558c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f15557b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f15558c));
            }
            if (this.f15559d != 0 || this.f15560e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f15559d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f15560e));
            }
            if (this.f15564i != 0 || this.f15565j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f15564i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f15565j);
            }
            if (this.f15566k != 0 || this.f15567l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f15566k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f15567l);
            }
        }
        ArrayList arrayList = this.f15556a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            c81 c81Var = (c81) arrayList.get(i);
            switch (c81Var.f2103a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + c81Var.f2103a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(ServerSentEventKt.SPACE);
            printWriter.println(c81Var.f2104b);
            if (z) {
                if (c81Var.f2106d != 0 || c81Var.f2107e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c81Var.f2106d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c81Var.f2107e));
                }
                if (c81Var.f2108f != 0 || c81Var.f2109g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c81Var.f2108f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c81Var.f2109g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f15573r >= 0) {
            sb.append(" #");
            sb.append(this.f15573r);
        }
        if (this.f15563h != null) {
            sb.append(ServerSentEventKt.SPACE);
            sb.append(this.f15563h);
        }
        sb.append("}");
        return sb.toString();
    }
}
