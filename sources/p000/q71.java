package p000;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.zen.music.zenmusic.C1261R;
import io.ktor.sse.ServerSentEventKt;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q71 {

    /* JADX INFO: renamed from: A */
    public final sn5 f13913A;

    /* JADX INFO: renamed from: B */
    public C2644p6 f13914B;

    /* JADX INFO: renamed from: C */
    public C2644p6 f13915C;

    /* JADX INFO: renamed from: D */
    public C2644p6 f13916D;

    /* JADX INFO: renamed from: E */
    public ArrayDeque f13917E;

    /* JADX INFO: renamed from: F */
    public boolean f13918F;

    /* JADX INFO: renamed from: G */
    public boolean f13919G;

    /* JADX INFO: renamed from: H */
    public boolean f13920H;

    /* JADX INFO: renamed from: I */
    public boolean f13921I;

    /* JADX INFO: renamed from: J */
    public boolean f13922J;

    /* JADX INFO: renamed from: K */
    public ArrayList f13923K;

    /* JADX INFO: renamed from: L */
    public ArrayList f13924L;

    /* JADX INFO: renamed from: M */
    public ArrayList f13925M;

    /* JADX INFO: renamed from: N */
    public u71 f13926N;

    /* JADX INFO: renamed from: O */
    public final RunnableC0022af f13927O;

    /* JADX INFO: renamed from: b */
    public boolean f13929b;

    /* JADX INFO: renamed from: e */
    public ArrayList f13932e;

    /* JADX INFO: renamed from: g */
    public c33 f13934g;

    /* JADX INFO: renamed from: m */
    public final ArrayList f13940m;

    /* JADX INFO: renamed from: n */
    public final wx4 f13941n;

    /* JADX INFO: renamed from: o */
    public final CopyOnWriteArrayList f13942o;

    /* JADX INFO: renamed from: p */
    public final h71 f13943p;

    /* JADX INFO: renamed from: q */
    public final h71 f13944q;

    /* JADX INFO: renamed from: r */
    public final h71 f13945r;

    /* JADX INFO: renamed from: s */
    public final h71 f13946s;

    /* JADX INFO: renamed from: t */
    public final j71 f13947t;

    /* JADX INFO: renamed from: u */
    public int f13948u;

    /* JADX INFO: renamed from: v */
    public d71 f13949v;

    /* JADX INFO: renamed from: w */
    public a71 f13950w;

    /* JADX INFO: renamed from: x */
    public t61 f13951x;

    /* JADX INFO: renamed from: y */
    public t61 f13952y;

    /* JADX INFO: renamed from: z */
    public final k71 f13953z;

    /* JADX INFO: renamed from: a */
    public final ArrayList f13928a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final by3 f13930c = new by3(1);

    /* JADX INFO: renamed from: d */
    public ArrayList f13931d = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final f71 f13933f = new f71(this);

    /* JADX INFO: renamed from: h */
    public C2799sm f13935h = null;

    /* JADX INFO: renamed from: i */
    public final i71 f13936i = new i71(this);

    /* JADX INFO: renamed from: j */
    public final AtomicInteger f13937j = new AtomicInteger();

    /* JADX INFO: renamed from: k */
    public final Map f13938k = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: l */
    public final Map f13939l = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v15, types: [h71] */
    /* JADX WARN: Type inference failed for: r0v16, types: [h71] */
    /* JADX WARN: Type inference failed for: r0v17, types: [h71] */
    /* JADX WARN: Type inference failed for: r0v18, types: [h71] */
    public q71() {
        Collections.synchronizedMap(new HashMap());
        this.f13940m = new ArrayList();
        this.f13941n = new wx4(this);
        this.f13942o = new CopyOnWriteArrayList();
        final int i = 0;
        this.f13943p = new n70(this) { // from class: h71

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ q71 f6404b;

            {
                this.f6404b = this;
            }

            @Override // p000.n70
            public final void accept(Object obj) {
                int i2 = i;
                q71 q71Var = this.f6404b;
                switch (i2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9137i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (q71Var.m9113L() && num.intValue() == 80) {
                            q71Var.m9141m(false);
                            break;
                        }
                        break;
                    case 2:
                        pn2 pn2Var = (pn2) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9142n(pn2Var.f13548a, false);
                        }
                        break;
                    default:
                        nb3 nb3Var = (nb3) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9147s(nb3Var.f11085a, false);
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.f13944q = new n70(this) { // from class: h71

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ q71 f6404b;

            {
                this.f6404b = this;
            }

            @Override // p000.n70
            public final void accept(Object obj) {
                int i3 = i2;
                q71 q71Var = this.f6404b;
                switch (i3) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9137i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (q71Var.m9113L() && num.intValue() == 80) {
                            q71Var.m9141m(false);
                            break;
                        }
                        break;
                    case 2:
                        pn2 pn2Var = (pn2) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9142n(pn2Var.f13548a, false);
                        }
                        break;
                    default:
                        nb3 nb3Var = (nb3) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9147s(nb3Var.f11085a, false);
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.f13945r = new n70(this) { // from class: h71

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ q71 f6404b;

            {
                this.f6404b = this;
            }

            @Override // p000.n70
            public final void accept(Object obj) {
                int i4 = i3;
                q71 q71Var = this.f6404b;
                switch (i4) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9137i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (q71Var.m9113L() && num.intValue() == 80) {
                            q71Var.m9141m(false);
                            break;
                        }
                        break;
                    case 2:
                        pn2 pn2Var = (pn2) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9142n(pn2Var.f13548a, false);
                        }
                        break;
                    default:
                        nb3 nb3Var = (nb3) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9147s(nb3Var.f11085a, false);
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.f13946s = new n70(this) { // from class: h71

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ q71 f6404b;

            {
                this.f6404b = this;
            }

            @Override // p000.n70
            public final void accept(Object obj) {
                int i5 = i4;
                q71 q71Var = this.f6404b;
                switch (i5) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9137i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (q71Var.m9113L() && num.intValue() == 80) {
                            q71Var.m9141m(false);
                            break;
                        }
                        break;
                    case 2:
                        pn2 pn2Var = (pn2) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9142n(pn2Var.f13548a, false);
                        }
                        break;
                    default:
                        nb3 nb3Var = (nb3) obj;
                        if (q71Var.m9113L()) {
                            q71Var.m9147s(nb3Var.f11085a, false);
                        }
                        break;
                }
            }
        };
        this.f13947t = new j71(this);
        this.f13948u = -1;
        this.f13953z = new k71(this);
        this.f13913A = new sn5(16);
        this.f13917E = new ArrayDeque();
        this.f13927O = new RunnableC0022af(this, 8);
    }

    /* JADX INFO: renamed from: E */
    public static HashSet m9100E(C2799sm c2799sm) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < c2799sm.f15556a.size(); i++) {
            t61 t61Var = ((c81) c2799sm.f15556a.get(i)).f2104b;
            if (t61Var != null && c2799sm.f15562g) {
                hashSet.add(t61Var);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m9101J(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m9102K(t61 t61Var) {
        if (t61Var.mHasMenu && t61Var.mMenuVisible) {
            return true;
        }
        boolean zM9102K = false;
        for (t61 t61Var2 : t61Var.mChildFragmentManager.f13930c.m1694i()) {
            if (t61Var2 != null) {
                zM9102K = m9102K(t61Var2);
            }
            if (zM9102K) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m9103M(t61 t61Var) {
        if (t61Var == null) {
            return true;
        }
        q71 q71Var = t61Var.mFragmentManager;
        return t61Var.equals(q71Var.f13952y) && m9103M(q71Var.f13951x);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m9104a0(t61 t61Var) {
        if (m9101J(2)) {
            Log.v("FragmentManager", "show: " + t61Var);
        }
        if (t61Var.mHidden) {
            t61Var.mHidden = false;
            t61Var.mHiddenChanged = !t61Var.mHiddenChanged;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x021b A[PHI: r15
  0x021b: PHI (r15v14 int) = (r15v13 int), (r15v16 int) binds: [B:101:0x0208, B:105:0x0212] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x016c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0172  */
    /* JADX INFO: renamed from: A */
    public final void m9105A(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7 = i;
        boolean z3 = ((C2799sm) arrayList.get(i7)).f15570o;
        ArrayList arrayList3 = this.f13925M;
        if (arrayList3 == null) {
            this.f13925M = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.f13925M;
        by3 by3Var = this.f13930c;
        arrayList4.addAll(by3Var.m1695j());
        t61 t61Var = this.f13952y;
        int i8 = i7;
        boolean z4 = false;
        while (true) {
            int i9 = 1;
            if (i8 >= i2) {
                boolean z5 = z3;
                boolean z6 = z4;
                this.f13925M.clear();
                if (!z5 && this.f13948u >= 1) {
                    for (int i10 = i7; i10 < i2; i10++) {
                        Iterator it = ((C2799sm) arrayList.get(i10)).f15556a.iterator();
                        while (it.hasNext()) {
                            t61 t61Var2 = ((c81) it.next()).f2104b;
                            if (t61Var2 != null && t61Var2.mFragmentManager != null) {
                                by3Var.m1698o(m9135g(t61Var2));
                            }
                        }
                    }
                }
                int i11 = i7;
                while (i11 < i2) {
                    C2799sm c2799sm = (C2799sm) arrayList.get(i11);
                    if (((Boolean) arrayList2.get(i11)).booleanValue()) {
                        c2799sm.m9870c(-1);
                        q71 q71Var = c2799sm.f15571p;
                        ArrayList arrayList5 = c2799sm.f15556a;
                        boolean z7 = true;
                        for (int size = arrayList5.size() - 1; size >= 0; size--) {
                            c81 c81Var = (c81) arrayList5.get(size);
                            t61 t61Var3 = c81Var.f2104b;
                            if (t61Var3 != null) {
                                t61Var3.mBeingSaved = false;
                                t61Var3.setPopDirection(z7);
                                int i12 = c2799sm.f15561f;
                                int i13 = 8194;
                                int i14 = 4097;
                                if (i12 != 4097) {
                                    if (i12 != 8194) {
                                        i13 = 4100;
                                        if (i12 != 8197) {
                                            i14 = 4099;
                                            if (i12 != 4099) {
                                                i13 = i12 != 4100 ? 0 : 8197;
                                            } else {
                                                i13 = i14;
                                            }
                                        }
                                    } else {
                                        i13 = i14;
                                    }
                                }
                                t61Var3.setNextTransition(i13);
                                t61Var3.setSharedElementNames(c2799sm.f15569n, c2799sm.f15568m);
                            }
                            switch (c81Var.f2103a) {
                                case 1:
                                    t61Var3.setAnimations(c81Var.f2106d, c81Var.f2107e, c81Var.f2108f, c81Var.f2109g);
                                    z7 = true;
                                    q71Var.m9123W(t61Var3, true);
                                    q71Var.m9118R(t61Var3);
                                    break;
                                case 2:
                                default:
                                    gu0.m4313d(c81Var.f2103a, "Unknown cmd: ");
                                    return;
                                case 3:
                                    t61Var3.setAnimations(c81Var.f2106d, c81Var.f2107e, c81Var.f2108f, c81Var.f2109g);
                                    q71Var.m9127a(t61Var3);
                                    z7 = true;
                                    break;
                                case 4:
                                    t61Var3.setAnimations(c81Var.f2106d, c81Var.f2107e, c81Var.f2108f, c81Var.f2109g);
                                    q71Var.getClass();
                                    m9104a0(t61Var3);
                                    z7 = true;
                                    break;
                                case 5:
                                    t61Var3.setAnimations(c81Var.f2106d, c81Var.f2107e, c81Var.f2108f, c81Var.f2109g);
                                    q71Var.m9123W(t61Var3, true);
                                    q71Var.m9112I(t61Var3);
                                    z7 = true;
                                    break;
                                case 6:
                                    t61Var3.setAnimations(c81Var.f2106d, c81Var.f2107e, c81Var.f2108f, c81Var.f2109g);
                                    q71Var.m9130c(t61Var3);
                                    z7 = true;
                                    break;
                                case 7:
                                    t61Var3.setAnimations(c81Var.f2106d, c81Var.f2107e, c81Var.f2108f, c81Var.f2109g);
                                    q71Var.m9123W(t61Var3, true);
                                    q71Var.m9136h(t61Var3);
                                    z7 = true;
                                    break;
                                case 8:
                                    q71Var.m9125Y(null);
                                    z7 = true;
                                    break;
                                case 9:
                                    q71Var.m9125Y(t61Var3);
                                    z7 = true;
                                    break;
                                case 10:
                                    q71Var.m9124X(t61Var3, c81Var.f2110h);
                                    z7 = true;
                                    break;
                            }
                        }
                    } else {
                        c2799sm.m9870c(1);
                        q71 q71Var2 = c2799sm.f15571p;
                        ArrayList arrayList6 = c2799sm.f15556a;
                        int size2 = arrayList6.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            c81 c81Var2 = (c81) arrayList6.get(i15);
                            t61 t61Var4 = c81Var2.f2104b;
                            if (t61Var4 != null) {
                                t61Var4.mBeingSaved = false;
                                t61Var4.setPopDirection(false);
                                t61Var4.setNextTransition(c2799sm.f15561f);
                                t61Var4.setSharedElementNames(c2799sm.f15568m, c2799sm.f15569n);
                            }
                            switch (c81Var2.f2103a) {
                                case 1:
                                    t61Var4.setAnimations(c81Var2.f2106d, c81Var2.f2107e, c81Var2.f2108f, c81Var2.f2109g);
                                    q71Var2.m9123W(t61Var4, false);
                                    q71Var2.m9127a(t61Var4);
                                    i15++;
                                    i11 = i11;
                                    break;
                                case 2:
                                default:
                                    gu0.m4313d(c81Var2.f2103a, "Unknown cmd: ");
                                    return;
                                case 3:
                                    t61Var4.setAnimations(c81Var2.f2106d, c81Var2.f2107e, c81Var2.f2108f, c81Var2.f2109g);
                                    q71Var2.m9118R(t61Var4);
                                    i15++;
                                    i11 = i11;
                                    break;
                                case 4:
                                    t61Var4.setAnimations(c81Var2.f2106d, c81Var2.f2107e, c81Var2.f2108f, c81Var2.f2109g);
                                    q71Var2.m9112I(t61Var4);
                                    i15++;
                                    i11 = i11;
                                    break;
                                case 5:
                                    t61Var4.setAnimations(c81Var2.f2106d, c81Var2.f2107e, c81Var2.f2108f, c81Var2.f2109g);
                                    q71Var2.m9123W(t61Var4, false);
                                    m9104a0(t61Var4);
                                    i15++;
                                    i11 = i11;
                                    break;
                                case 6:
                                    t61Var4.setAnimations(c81Var2.f2106d, c81Var2.f2107e, c81Var2.f2108f, c81Var2.f2109g);
                                    q71Var2.m9136h(t61Var4);
                                    i15++;
                                    i11 = i11;
                                    break;
                                case 7:
                                    t61Var4.setAnimations(c81Var2.f2106d, c81Var2.f2107e, c81Var2.f2108f, c81Var2.f2109g);
                                    q71Var2.m9123W(t61Var4, false);
                                    q71Var2.m9130c(t61Var4);
                                    i15++;
                                    i11 = i11;
                                    break;
                                case 8:
                                    q71Var2.m9125Y(t61Var4);
                                    i15++;
                                    i11 = i11;
                                    break;
                                case 9:
                                    q71Var2.m9125Y(null);
                                    i15++;
                                    i11 = i11;
                                    break;
                                case 10:
                                    q71Var2.m9124X(t61Var4, c81Var2.f2111i);
                                    i15++;
                                    i11 = i11;
                                    break;
                            }
                        }
                    }
                    i11++;
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                ArrayList arrayList7 = this.f13940m;
                if (z6 && !arrayList7.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(m9100E((C2799sm) it2.next()));
                    }
                    if (this.f13935h == null) {
                        Iterator it3 = arrayList7.iterator();
                        while (it3.hasNext()) {
                            if (it3.next() != null) {
                                xh2.m11303i();
                                return;
                            }
                            Iterator it4 = linkedHashSet.iterator();
                            if (it4.hasNext()) {
                                throw null;
                            }
                        }
                        Iterator it5 = arrayList7.iterator();
                        while (it5.hasNext()) {
                            if (it5.next() != null) {
                                xh2.m11303i();
                                return;
                            }
                            Iterator it6 = linkedHashSet.iterator();
                            if (it6.hasNext()) {
                                throw null;
                            }
                        }
                    }
                }
                for (int i16 = i7; i16 < i2; i16++) {
                    C2799sm c2799sm2 = (C2799sm) arrayList.get(i16);
                    if (zBooleanValue) {
                        for (int size3 = c2799sm2.f15556a.size() - 1; size3 >= 0; size3--) {
                            t61 t61Var5 = ((c81) c2799sm2.f15556a.get(size3)).f2104b;
                            if (t61Var5 != null) {
                                m9135g(t61Var5).m11518k();
                            }
                        }
                    } else {
                        Iterator it7 = c2799sm2.f15556a.iterator();
                        while (it7.hasNext()) {
                            t61 t61Var6 = ((c81) it7.next()).f2104b;
                            if (t61Var6 != null) {
                                m9135g(t61Var6).m11518k();
                            }
                        }
                    }
                }
                m9114N(this.f13948u, true);
                for (v44 v44Var : m9134f(arrayList, i7, i2)) {
                    v44Var.f17462d = zBooleanValue;
                    v44Var.m10570j();
                    v44Var.m10566e();
                }
                while (i7 < i2) {
                    C2799sm c2799sm3 = (C2799sm) arrayList.get(i7);
                    if (((Boolean) arrayList2.get(i7)).booleanValue() && c2799sm3.f15573r >= 0) {
                        c2799sm3.f15573r = -1;
                    }
                    c2799sm3.getClass();
                    i7++;
                }
                if (!z6 || arrayList7.size() <= 0) {
                    return;
                }
                arrayList7.get(0).getClass();
                xh2.m11303i();
                return;
            }
            C2799sm c2799sm4 = (C2799sm) arrayList.get(i8);
            boolean zBooleanValue2 = ((Boolean) arrayList2.get(i8)).booleanValue();
            ArrayList arrayList8 = this.f13925M;
            if (zBooleanValue2) {
                z = z3;
                i3 = i8;
                z2 = z4;
                int i17 = 1;
                ArrayList arrayList9 = c2799sm4.f15556a;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    c81 c81Var3 = (c81) arrayList9.get(size4);
                    int i18 = c81Var3.f2103a;
                    if (i18 == i17) {
                        arrayList8.remove(c81Var3.f2104b);
                    } else if (i18 != 3) {
                        switch (i18) {
                            case 6:
                                arrayList8.add(c81Var3.f2104b);
                                break;
                            case 7:
                                arrayList8.remove(c81Var3.f2104b);
                                break;
                            case 8:
                                t61Var = null;
                                break;
                            case 9:
                                t61Var = c81Var3.f2104b;
                                break;
                            case 10:
                                c81Var3.f2111i = c81Var3.f2110h;
                                break;
                        }
                    } else {
                        arrayList8.add(c81Var3.f2104b);
                    }
                    size4--;
                    i17 = 1;
                }
            } else {
                ArrayList arrayList10 = c2799sm4.f15556a;
                int i19 = 0;
                while (i19 < arrayList10.size()) {
                    c81 c81Var4 = (c81) arrayList10.get(i19);
                    boolean z8 = z3;
                    int i20 = c81Var4.f2103a;
                    if (i20 != i9) {
                        i4 = i8;
                        if (i20 != 2) {
                            if (i20 == 3 || i20 == 6) {
                                arrayList8.remove(c81Var4.f2104b);
                                t61 t61Var7 = c81Var4.f2104b;
                                if (t61Var7 == t61Var) {
                                    arrayList10.add(i19, new c81(t61Var7, 9));
                                    i19++;
                                    t61Var = null;
                                }
                                i5 = 1;
                            } else if (i20 == 7) {
                                i5 = 1;
                            } else if (i20 == 8) {
                                arrayList10.add(i19, new c81(9, t61Var, 0));
                                c81Var4.f2105c = true;
                                i19++;
                                t61Var = c81Var4.f2104b;
                            }
                            i5 = 1;
                        } else {
                            t61 t61Var8 = c81Var4.f2104b;
                            int i21 = t61Var8.mContainerId;
                            int size5 = arrayList8.size() - 1;
                            boolean z9 = false;
                            while (size5 >= 0) {
                                int i22 = size5;
                                t61 t61Var9 = (t61) arrayList8.get(size5);
                                boolean z10 = z4;
                                if (t61Var9.mContainerId != i21) {
                                    i21 = i21;
                                } else if (t61Var9 == t61Var8) {
                                    i21 = i21;
                                    z9 = true;
                                } else {
                                    if (t61Var9 == t61Var) {
                                        i6 = 0;
                                        arrayList10.add(i19, new c81(9, t61Var9, 0));
                                        i19++;
                                        t61Var = null;
                                    } else {
                                        i6 = 0;
                                    }
                                    c81 c81Var5 = new c81(3, t61Var9, i6);
                                    c81Var5.f2106d = c81Var4.f2106d;
                                    c81Var5.f2108f = c81Var4.f2108f;
                                    c81Var5.f2107e = c81Var4.f2107e;
                                    c81Var5.f2109g = c81Var4.f2109g;
                                    arrayList10.add(i19, c81Var5);
                                    arrayList8.remove(t61Var9);
                                    i19++;
                                    t61Var = t61Var;
                                }
                                size5 = i22 - 1;
                                i21 = i21;
                                z4 = z10;
                            }
                            z4 = z4;
                            i5 = 1;
                            if (z9) {
                                arrayList10.remove(i19);
                                i19--;
                            } else {
                                c81Var4.f2103a = 1;
                                c81Var4.f2105c = true;
                                arrayList8.add(t61Var8);
                            }
                        }
                        i19 += i5;
                        i9 = i5;
                        z3 = z8;
                        i8 = i4;
                        z4 = z4;
                    } else {
                        i4 = i8;
                        i5 = i9;
                    }
                    z4 = z4;
                    arrayList8.add(c81Var4.f2104b);
                    i19 += i5;
                    i9 = i5;
                    z3 = z8;
                    i8 = i4;
                    z4 = z4;
                }
                z = z3;
                i3 = i8;
                z2 = z4;
            }
            z4 = z2 || c2799sm4.f15562g;
            i8 = i3 + 1;
            z3 = z;
        }
    }

    /* JADX INFO: renamed from: B */
    public final t61 m9106B(int i) {
        by3 by3Var = this.f13930c;
        ArrayList arrayList = (ArrayList) by3Var.f1863a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            t61 t61Var = (t61) arrayList.get(size);
            if (t61Var != null && t61Var.mFragmentId == i) {
                return t61Var;
            }
        }
        for (y71 y71Var : ((HashMap) by3Var.f1864b).values()) {
            if (y71Var != null) {
                t61 t61Var2 = y71Var.f19461c;
                if (t61Var2.mFragmentId == i) {
                    return t61Var2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public final t61 m9107C(String str) {
        by3 by3Var = this.f13930c;
        ArrayList arrayList = (ArrayList) by3Var.f1863a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            t61 t61Var = (t61) arrayList.get(size);
            if (t61Var != null && str.equals(t61Var.mTag)) {
                return t61Var;
            }
        }
        for (y71 y71Var : ((HashMap) by3Var.f1864b).values()) {
            if (y71Var != null) {
                t61 t61Var2 = y71Var.f19461c;
                if (str.equals(t61Var2.mTag)) {
                    return t61Var2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public final void m9108D() {
        for (v44 v44Var : m9133e()) {
            if (v44Var.f17463e) {
                if (m9101J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                v44Var.f17463e = false;
                v44Var.m10566e();
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final ViewGroup m9109F(t61 t61Var) {
        ViewGroup viewGroup = t61Var.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (t61Var.mContainerId <= 0 || !this.f13950w.mo190c()) {
            return null;
        }
        View viewMo189b = this.f13950w.mo189b(t61Var.mContainerId);
        if (viewMo189b instanceof ViewGroup) {
            return (ViewGroup) viewMo189b;
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public final k71 m9110G() {
        t61 t61Var = this.f13951x;
        return t61Var != null ? t61Var.mFragmentManager.m9110G() : this.f13953z;
    }

    /* JADX INFO: renamed from: H */
    public final sn5 m9111H() {
        t61 t61Var = this.f13951x;
        return t61Var != null ? t61Var.mFragmentManager.m9111H() : this.f13913A;
    }

    /* JADX INFO: renamed from: I */
    public final void m9112I(t61 t61Var) {
        if (m9101J(2)) {
            Log.v("FragmentManager", "hide: " + t61Var);
        }
        if (t61Var.mHidden) {
            return;
        }
        t61Var.mHidden = true;
        t61Var.mHiddenChanged = true ^ t61Var.mHiddenChanged;
        m9126Z(t61Var);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m9113L() {
        t61 t61Var = this.f13951x;
        if (t61Var == null) {
            return true;
        }
        return t61Var.isAdded() && this.f13951x.getParentFragmentManager().m9113L();
    }

    /* JADX INFO: renamed from: N */
    public final void m9114N(int i, boolean z) {
        d71 d71Var;
        if (this.f13949v == null && i != -1) {
            C0522cg.m1953m("No activity");
            return;
        }
        if (z || i != this.f13948u) {
            this.f13948u = i;
            by3 by3Var = this.f13930c;
            HashMap map = (HashMap) by3Var.f1864b;
            Iterator it = ((ArrayList) by3Var.f1863a).iterator();
            while (it.hasNext()) {
                y71 y71Var = (y71) map.get(((t61) it.next()).mWho);
                if (y71Var != null) {
                    y71Var.m11518k();
                }
            }
            for (y71 y71Var2 : map.values()) {
                if (y71Var2 != null) {
                    y71Var2.m11518k();
                    t61 t61Var = y71Var2.f19461c;
                    if (t61Var.mRemoving && !t61Var.isInBackStack()) {
                        if (t61Var.mBeingSaved && !((HashMap) by3Var.f1865c).containsKey(t61Var.mWho)) {
                            by3Var.m1702s(y71Var2.m11521n(), t61Var.mWho);
                        }
                        by3Var.m1699p(y71Var2);
                    }
                }
            }
            for (y71 y71Var3 : by3Var.m1693h()) {
                t61 t61Var2 = y71Var3.f19461c;
                if (t61Var2.mDeferStart) {
                    if (this.f13929b) {
                        this.f13922J = true;
                    } else {
                        t61Var2.mDeferStart = false;
                        y71Var3.m11518k();
                    }
                }
            }
            if (this.f13918F && (d71Var = this.f13949v) != null && this.f13948u == 7) {
                ((x61) d71Var).f18739e.invalidateMenu();
                this.f13918F = false;
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m9115O() {
        if (this.f13949v == null) {
            return;
        }
        this.f13919G = false;
        this.f13920H = false;
        this.f13926N.f16807g = false;
        for (t61 t61Var : this.f13930c.m1695j()) {
            if (t61Var != null) {
                t61Var.noteStateNotSaved();
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m9116P() {
        m9154z(false);
        m9153y(true);
        t61 t61Var = this.f13952y;
        if (t61Var != null && t61Var.getChildFragmentManager().m9116P()) {
            return true;
        }
        boolean zM9117Q = m9117Q(this.f13923K, this.f13924L, -1, 0);
        if (zM9117Q) {
            this.f13929b = true;
            try {
                m9119S(this.f13923K, this.f13924L);
                m9132d();
            } catch (Throwable th) {
                m9132d();
                throw th;
            }
        }
        m9131c0();
        boolean z = this.f13922J;
        by3 by3Var = this.f13930c;
        if (z) {
            this.f13922J = false;
            for (y71 y71Var : by3Var.m1693h()) {
                t61 t61Var2 = y71Var.f19461c;
                if (t61Var2.mDeferStart) {
                    if (this.f13929b) {
                        this.f13922J = true;
                    } else {
                        t61Var2.mDeferStart = false;
                        y71Var.m11518k();
                    }
                }
            }
        }
        ((HashMap) by3Var.f1864b).values().removeAll(Collections.singleton(null));
        return zM9117Q;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m9117Q(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int size = -1;
        if (!this.f13931d.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.f13931d.size() - 1;
            } else {
                int size2 = this.f13931d.size() - 1;
                while (size2 >= 0) {
                    C2799sm c2799sm = (C2799sm) this.f13931d.get(size2);
                    if (i >= 0 && i == c2799sm.f15573r) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        C2799sm c2799sm2 = (C2799sm) this.f13931d.get(size - 1);
                        if (i < 0 || i != c2799sm2.f15573r) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.f13931d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.f13931d.size() - 1; size3 >= size; size3--) {
            arrayList.add((C2799sm) this.f13931d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: R */
    public final void m9118R(t61 t61Var) {
        if (m9101J(2)) {
            Log.v("FragmentManager", "remove: " + t61Var + " nesting=" + t61Var.mBackStackNesting);
        }
        boolean zIsInBackStack = t61Var.isInBackStack();
        if (t61Var.mDetached && zIsInBackStack) {
            return;
        }
        by3 by3Var = this.f13930c;
        synchronized (((ArrayList) by3Var.f1863a)) {
            ((ArrayList) by3Var.f1863a).remove(t61Var);
        }
        t61Var.mAdded = false;
        if (m9102K(t61Var)) {
            this.f13918F = true;
        }
        t61Var.mRemoving = true;
        m9126Z(t61Var);
    }

    /* JADX INFO: renamed from: S */
    public final void m9119S(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            C0522cg.m1953m("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((C2799sm) arrayList.get(i)).f15570o) {
                if (i2 != i) {
                    m9105A(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((C2799sm) arrayList.get(i2)).f15570o) {
                        i2++;
                    }
                }
                m9105A(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            m9105A(arrayList, arrayList2, i2, size);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m9120T(Bundle bundle) {
        wx4 wx4Var;
        int i;
        boolean z;
        int i2;
        y71 y71Var;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f13949v.f3494b.getClassLoader());
                this.f13939l.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f13949v.f3494b.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        by3 by3Var = this.f13930c;
        HashMap map2 = (HashMap) by3Var.f1865c;
        HashMap map3 = (HashMap) by3Var.f1864b;
        map2.clear();
        map2.putAll(map);
        s71 s71Var = (s71) bundle.getParcelable("state");
        if (s71Var == null) {
            return;
        }
        map3.clear();
        Iterator it = s71Var.f15221a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            wx4Var = this.f13941n;
            i = 2;
            if (!zHasNext) {
                break;
            }
            Bundle bundleM1702s = by3Var.m1702s(null, (String) it.next());
            if (bundleM1702s != null) {
                t61 t61Var = (t61) this.f13926N.f16802b.get(((x71) bundleM1702s.getParcelable("state")).f18766b);
                if (t61Var != null) {
                    if (m9101J(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + t61Var);
                    }
                    y71Var = new y71(wx4Var, by3Var, t61Var, bundleM1702s);
                } else {
                    y71Var = new y71(this.f13941n, this.f13930c, this.f13949v.f3494b.getClassLoader(), m9110G(), bundleM1702s);
                }
                t61 t61Var2 = y71Var.f19461c;
                t61Var2.mSavedFragmentState = bundleM1702s;
                t61Var2.mFragmentManager = this;
                if (m9101J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + t61Var2.mWho + "): " + t61Var2);
                }
                y71Var.m11519l(this.f13949v.f3494b.getClassLoader());
                by3Var.m1698o(y71Var);
                y71Var.f19463e = this.f13948u;
            }
        }
        u71 u71Var = this.f13926N;
        u71Var.getClass();
        Iterator it2 = new ArrayList(u71Var.f16802b.values()).iterator();
        while (true) {
            z = true;
            if (!it2.hasNext()) {
                break;
            }
            t61 t61Var3 = (t61) it2.next();
            if (map3.get(t61Var3.mWho) == null) {
                if (m9101J(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + t61Var3 + " that was not found in the set of active Fragments " + s71Var.f15221a);
                }
                this.f13926N.m10328i(t61Var3);
                t61Var3.mFragmentManager = this;
                y71 y71Var2 = new y71(wx4Var, by3Var, t61Var3);
                y71Var2.f19463e = 1;
                y71Var2.m11518k();
                t61Var3.mRemoving = true;
                y71Var2.m11518k();
            }
        }
        ArrayList<String> arrayList = s71Var.f15222b;
        ((ArrayList) by3Var.f1863a).clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                t61 t61VarM1691f = by3Var.m1691f(str3);
                if (t61VarM1691f == null) {
                    C0522cg.m1953m(n32.m7633i("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (m9101J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + t61VarM1691f);
                }
                by3Var.m1687a(t61VarM1691f);
            }
        }
        if (s71Var.f15223c != null) {
            this.f13931d = new ArrayList(s71Var.f15223c.length);
            int i3 = 0;
            while (true) {
                C2839tm[] c2839tmArr = s71Var.f15223c;
                if (i3 >= c2839tmArr.length) {
                    break;
                }
                C2839tm c2839tm = c2839tmArr[i3];
                ArrayList arrayList2 = c2839tm.f16266b;
                C2799sm c2799sm = new C2799sm(this);
                int[] iArr = c2839tm.f16265a;
                int i4 = 0;
                int i5 = 0;
                while (i4 < iArr.length) {
                    c81 c81Var = new c81();
                    int i6 = i4 + 1;
                    int i7 = i;
                    c81Var.f2103a = iArr[i4];
                    if (m9101J(i7)) {
                        Log.v("FragmentManager", "Instantiate " + c2799sm + " op #" + i5 + " base fragment #" + iArr[i6]);
                    }
                    c81Var.f2110h = v62.values()[c2839tm.f16267c[i5]];
                    c81Var.f2111i = v62.values()[c2839tm.f16268d[i5]];
                    int i8 = i4 + 2;
                    c81Var.f2105c = iArr[i6] != 0 ? z : false;
                    int i9 = iArr[i8];
                    c81Var.f2106d = i9;
                    int i10 = iArr[i4 + 3];
                    c81Var.f2107e = i10;
                    int i11 = i4 + 5;
                    int i12 = iArr[i4 + 4];
                    c81Var.f2108f = i12;
                    i4 += 6;
                    int[] iArr2 = iArr;
                    int i13 = iArr2[i11];
                    c81Var.f2109g = i13;
                    c2799sm.f15557b = i9;
                    c2799sm.f15558c = i10;
                    c2799sm.f15559d = i12;
                    c2799sm.f15560e = i13;
                    c2799sm.m9869b(c81Var);
                    i5++;
                    i = i7;
                    iArr = iArr2;
                    z = true;
                }
                int i14 = i;
                c2799sm.f15561f = c2839tm.f16269e;
                c2799sm.f15563h = c2839tm.f16270f;
                c2799sm.f15562g = true;
                c2799sm.f15564i = c2839tm.f16272w;
                c2799sm.f15565j = c2839tm.f16273x;
                c2799sm.f15566k = c2839tm.f16274y;
                c2799sm.f15567l = c2839tm.f16275z;
                c2799sm.f15568m = c2839tm.f16262A;
                c2799sm.f15569n = c2839tm.f16263B;
                c2799sm.f15570o = c2839tm.f16264C;
                c2799sm.f15573r = c2839tm.f16271v;
                for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                    String str4 = (String) arrayList2.get(i15);
                    if (str4 != null) {
                        ((c81) c2799sm.f15556a.get(i15)).f2104b = by3Var.m1691f(str4);
                    }
                }
                c2799sm.m9870c(1);
                if (m9101J(i14)) {
                    StringBuilder sbM7639o = n32.m7639o(i3, "restoreAllState: back stack #", " (index ");
                    sbM7639o.append(c2799sm.f15573r);
                    sbM7639o.append("): ");
                    sbM7639o.append(c2799sm);
                    Log.v("FragmentManager", sbM7639o.toString());
                    PrintWriter printWriter = new PrintWriter(new wc2());
                    c2799sm.m9873f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f13931d.add(c2799sm);
                i3++;
                i = i14;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.f13931d = new ArrayList();
        }
        this.f13937j.set(s71Var.f15224d);
        String str5 = s71Var.f15225e;
        if (str5 != null) {
            t61 t61VarM1691f2 = by3Var.m1691f(str5);
            this.f13952y = t61VarM1691f2;
            m9146r(t61VarM1691f2);
        }
        ArrayList arrayList3 = s71Var.f15226f;
        if (arrayList3 != null) {
            for (int i16 = i2; i16 < arrayList3.size(); i16++) {
                this.f13938k.put((String) arrayList3.get(i16), (C2878um) s71Var.f15227v.get(i16));
            }
        }
        this.f13917E = new ArrayDeque(s71Var.f15228w);
    }

    /* JADX INFO: renamed from: U */
    public final Bundle m9121U() {
        ArrayList arrayList;
        C2839tm[] c2839tmArr;
        Bundle bundle = new Bundle();
        m9108D();
        m9151w();
        m9154z(true);
        this.f13919G = true;
        this.f13926N.f16807g = true;
        by3 by3Var = this.f13930c;
        by3Var.getClass();
        HashMap map = (HashMap) by3Var.f1864b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (y71 y71Var : map.values()) {
            if (y71Var != null) {
                t61 t61Var = y71Var.f19461c;
                by3Var.m1702s(y71Var.m11521n(), t61Var.mWho);
                arrayList2.add(t61Var.mWho);
                if (m9101J(2)) {
                    Log.v("FragmentManager", "Saved state of " + t61Var + ": " + t61Var.mSavedFragmentState);
                }
            }
        }
        HashMap map2 = (HashMap) this.f13930c.f1865c;
        if (!map2.isEmpty()) {
            by3 by3Var2 = this.f13930c;
            synchronized (((ArrayList) by3Var2.f1863a)) {
                try {
                    if (((ArrayList) by3Var2.f1863a).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) by3Var2.f1863a).size());
                        for (t61 t61Var2 : (ArrayList) by3Var2.f1863a) {
                            arrayList.add(t61Var2.mWho);
                            if (m9101J(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + t61Var2.mWho + "): " + t61Var2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = this.f13931d.size();
            if (size > 0) {
                c2839tmArr = new C2839tm[size];
                for (int i = 0; i < size; i++) {
                    c2839tmArr[i] = new C2839tm((C2799sm) this.f13931d.get(i));
                    if (m9101J(2)) {
                        StringBuilder sbM7639o = n32.m7639o(i, "saveAllState: adding back stack #", ": ");
                        sbM7639o.append(this.f13931d.get(i));
                        Log.v("FragmentManager", sbM7639o.toString());
                    }
                }
            } else {
                c2839tmArr = null;
            }
            s71 s71Var = new s71();
            s71Var.f15225e = null;
            ArrayList arrayList3 = new ArrayList();
            s71Var.f15226f = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            s71Var.f15227v = arrayList4;
            s71Var.f15221a = arrayList2;
            s71Var.f15222b = arrayList;
            s71Var.f15223c = c2839tmArr;
            s71Var.f15224d = this.f13937j.get();
            t61 t61Var3 = this.f13952y;
            if (t61Var3 != null) {
                s71Var.f15225e = t61Var3.mWho;
            }
            arrayList3.addAll(this.f13938k.keySet());
            arrayList4.addAll(this.f13938k.values());
            s71Var.f15228w = new ArrayList(this.f13917E);
            bundle.putParcelable("state", s71Var);
            for (String str : this.f13939l.keySet()) {
                bundle.putBundle(n32.m7632h("result_", str), (Bundle) this.f13939l.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(n32.m7632h("fragment_", str2), (Bundle) map2.get(str2));
            }
        } else if (m9101J(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: V */
    public final void m9122V() {
        synchronized (this.f13928a) {
            try {
                if (this.f13928a.size() == 1) {
                    this.f13949v.f3495c.removeCallbacks(this.f13927O);
                    this.f13949v.f3495c.post(this.f13927O);
                    m9131c0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m9123W(t61 t61Var, boolean z) {
        ViewGroup viewGroupM9109F = m9109F(t61Var);
        if (viewGroupM9109F == null || !(viewGroupM9109F instanceof b71)) {
            return;
        }
        ((b71) viewGroupM9109F).setDrawDisappearingViewsLast(!z);
    }

    /* JADX INFO: renamed from: X */
    public final void m9124X(t61 t61Var, v62 v62Var) {
        if (t61Var.equals(this.f13930c.m1691f(t61Var.mWho)) && (t61Var.mHost == null || t61Var.mFragmentManager == this)) {
            t61Var.mMaxState = v62Var;
        } else {
            ff0.m3610e("Fragment ", t61Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m9125Y(t61 t61Var) {
        if (t61Var != null) {
            if (!t61Var.equals(this.f13930c.m1691f(t61Var.mWho)) || (t61Var.mHost != null && t61Var.mFragmentManager != this)) {
                ff0.m3610e("Fragment ", t61Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        t61 t61Var2 = this.f13952y;
        this.f13952y = t61Var;
        m9146r(t61Var2);
        m9146r(this.f13952y);
    }

    /* JADX INFO: renamed from: Z */
    public final void m9126Z(t61 t61Var) {
        ViewGroup viewGroupM9109F = m9109F(t61Var);
        if (viewGroupM9109F != null) {
            if (t61Var.getPopExitAnim() + t61Var.getPopEnterAnim() + t61Var.getExitAnim() + t61Var.getEnterAnim() > 0) {
                if (viewGroupM9109F.getTag(C1261R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupM9109F.setTag(C1261R.id.visible_removing_fragment_view_tag, t61Var);
                }
                ((t61) viewGroupM9109F.getTag(C1261R.id.visible_removing_fragment_view_tag)).setPopDirection(t61Var.getPopDirection());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final y71 m9127a(t61 t61Var) {
        String str = t61Var.mPreviousWho;
        if (str != null) {
            b81.m1345c(t61Var, str);
        }
        if (m9101J(2)) {
            Log.v("FragmentManager", "add: " + t61Var);
        }
        y71 y71VarM9135g = m9135g(t61Var);
        t61Var.mFragmentManager = this;
        by3 by3Var = this.f13930c;
        by3Var.m1698o(y71VarM9135g);
        if (!t61Var.mDetached) {
            by3Var.m1687a(t61Var);
            t61Var.mRemoving = false;
            if (t61Var.mView == null) {
                t61Var.mHiddenChanged = false;
            }
            if (m9102K(t61Var)) {
                this.f13918F = true;
            }
        }
        return y71VarM9135g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m9128b(d71 d71Var, a71 a71Var, t61 t61Var) {
        f72 f72Var;
        if (this.f13949v != null) {
            C0522cg.m1953m("Already attached");
            return;
        }
        this.f13949v = d71Var;
        this.f13950w = a71Var;
        this.f13951x = t61Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f13942o;
        if (t61Var != null) {
            copyOnWriteArrayList.add(new l71(t61Var));
        } else if (d71Var instanceof v71) {
            copyOnWriteArrayList.add((v71) d71Var);
        }
        if (this.f13951x != null) {
            m9131c0();
        }
        if (d71Var instanceof d33) {
            d33 d33Var = (d33) d71Var;
            c33 onBackPressedDispatcher = d33Var.getOnBackPressedDispatcher();
            this.f13934g = onBackPressedDispatcher;
            if (t61Var != null) {
                f72Var = d33Var;
                f72Var = t61Var;
            }
            f72Var = d33Var;
            onBackPressedDispatcher.m1809a(f72Var, this.f13936i);
        }
        if (t61Var != null) {
            u71 u71Var = t61Var.mFragmentManager.f13926N;
            HashMap map = u71Var.f16803c;
            u71 u71Var2 = (u71) map.get(t61Var.mWho);
            if (u71Var2 == null) {
                u71Var2 = new u71(u71Var.f16805e);
                map.put(t61Var.mWho, u71Var2);
            }
            this.f13926N = u71Var2;
        } else if (d71Var instanceof ts4) {
            ss4 viewModelStore = ((ts4) d71Var).getViewModelStore();
            t71 t71Var = u71.f16801h;
            viewModelStore.getClass();
            t71Var.getClass();
            pd0 pd0Var = pd0.f13341b;
            pd0Var.getClass();
            lb4 lb4Var = new lb4(viewModelStore, t71Var, pd0Var);
            C1337dz c1337dzM3701a = fm3.m3701a(u71.class);
            String strM3238e = c1337dzM3701a.m3238e();
            if (strM3238e == null) {
                C0522cg.m1952l("Local and anonymous classes can not be ViewModels");
                return;
            }
            this.f13926N = (u71) lb4Var.m7123h(c1337dzM3701a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM3238e));
        } else {
            this.f13926N = new u71(false);
        }
        u71 u71Var3 = this.f13926N;
        int i = 1;
        u71Var3.f16807g = this.f13919G || this.f13920H;
        this.f13930c.f1866d = u71Var3;
        Object obj = this.f13949v;
        if ((obj instanceof pt3) && t61Var == null) {
            kt3 savedStateRegistry = ((pt3) obj).getSavedStateRegistry();
            savedStateRegistry.m6923c("android:support:fragments", new u61(this, 2));
            Bundle bundleM6921a = savedStateRegistry.m6921a("android:support:fragments");
            if (bundleM6921a != null) {
                m9120T(bundleM6921a);
            }
        }
        Object obj2 = this.f13949v;
        if (obj2 instanceof InterfaceC2731r6) {
            AbstractC2691q6 activityResultRegistry = ((InterfaceC2731r6) obj2).getActivityResultRegistry();
            String strConcat = "FragmentManager:".concat(t61Var != null ? vc4.m10665r(new StringBuilder(), t61Var.mWho, ServerSentEventKt.COLON) : "");
            int i2 = 11;
            this.f13914B = activityResultRegistry.m9052d(strConcat.concat("StartActivityForResult"), new C1509h6(), new kd1(this, i2));
            this.f13915C = activityResultRegistry.m9052d(strConcat.concat("StartIntentSenderForResult"), new C1427f6(i), new r55(this, 14));
            this.f13916D = activityResultRegistry.m9052d(strConcat.concat("RequestPermissions"), new C1345e6(), new gr3(this, i2));
        }
        Object obj3 = this.f13949v;
        if (obj3 instanceof e33) {
            ((e33) obj3).addOnConfigurationChangedListener(this.f13943p);
        }
        Object obj4 = this.f13949v;
        if (obj4 instanceof k33) {
            ((k33) obj4).addOnTrimMemoryListener(this.f13944q);
        }
        Object obj5 = this.f13949v;
        if (obj5 instanceof h33) {
            ((h33) obj5).addOnMultiWindowModeChangedListener(this.f13945r);
        }
        Object obj6 = this.f13949v;
        if (obj6 instanceof i33) {
            ((i33) obj6).addOnPictureInPictureModeChangedListener(this.f13946s);
        }
        Object obj7 = this.f13949v;
        if ((obj7 instanceof mj2) && t61Var == null) {
            ((mj2) obj7).addMenuProvider(this.f13947t);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m9129b0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new wc2());
        d71 d71Var = this.f13949v;
        if (d71Var == null) {
            try {
                m9150v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            ((x61) d71Var).f18739e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m9130c(t61 t61Var) {
        if (m9101J(2)) {
            Log.v("FragmentManager", "attach: " + t61Var);
        }
        if (t61Var.mDetached) {
            t61Var.mDetached = false;
            if (t61Var.mAdded) {
                return;
            }
            this.f13930c.m1687a(t61Var);
            if (m9101J(2)) {
                Log.v("FragmentManager", "add from attach: " + t61Var);
            }
            if (m9102K(t61Var)) {
                this.f13918F = true;
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m9131c0() {
        synchronized (this.f13928a) {
            try {
                if (!this.f13928a.isEmpty()) {
                    this.f13936i.setEnabled(true);
                    if (m9101J(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = this.f13931d.size() + (this.f13935h != null ? 1 : 0) > 0 && m9103M(this.f13951x);
                if (m9101J(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                this.f13936i.setEnabled(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9132d() {
        this.f13929b = false;
        this.f13924L.clear();
        this.f13923K.clear();
    }

    /* JADX INFO: renamed from: e */
    public final HashSet m9133e() {
        Object ck0Var;
        HashSet hashSet = new HashSet();
        Iterator it = this.f13930c.m1693h().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((y71) it.next()).f19461c.mContainer;
            if (viewGroup != null) {
                sn5 sn5VarM9111H = m9111H();
                v44.Companion.getClass();
                sn5VarM9111H.getClass();
                Object tag = viewGroup.getTag(C1261R.id.special_effects_controller_view_tag);
                if (tag instanceof v44) {
                    ck0Var = (v44) tag;
                } else {
                    ck0Var = new ck0(viewGroup);
                    viewGroup.setTag(C1261R.id.special_effects_controller_view_tag, ck0Var);
                }
                hashSet.add(ck0Var);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: f */
    public final HashSet m9134f(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator it = ((C2799sm) arrayList.get(i)).f15556a.iterator();
            while (it.hasNext()) {
                t61 t61Var = ((c81) it.next()).f2104b;
                if (t61Var != null && (viewGroup = t61Var.mContainer) != null) {
                    hashSet.add(v44.m10562i(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: g */
    public final y71 m9135g(t61 t61Var) {
        String str = t61Var.mWho;
        by3 by3Var = this.f13930c;
        y71 y71Var = (y71) ((HashMap) by3Var.f1864b).get(str);
        if (y71Var != null) {
            return y71Var;
        }
        y71 y71Var2 = new y71(this.f13941n, by3Var, t61Var);
        y71Var2.m11519l(this.f13949v.f3494b.getClassLoader());
        y71Var2.f19463e = this.f13948u;
        return y71Var2;
    }

    /* JADX INFO: renamed from: h */
    public final void m9136h(t61 t61Var) {
        if (m9101J(2)) {
            Log.v("FragmentManager", "detach: " + t61Var);
        }
        if (t61Var.mDetached) {
            return;
        }
        t61Var.mDetached = true;
        if (t61Var.mAdded) {
            if (m9101J(2)) {
                Log.v("FragmentManager", "remove from detach: " + t61Var);
            }
            by3 by3Var = this.f13930c;
            synchronized (((ArrayList) by3Var.f1863a)) {
                ((ArrayList) by3Var.f1863a).remove(t61Var);
            }
            t61Var.mAdded = false;
            if (m9102K(t61Var)) {
                this.f13918F = true;
            }
            m9126Z(t61Var);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m9137i(boolean z, Configuration configuration) {
        if (z && (this.f13949v instanceof e33)) {
            m9129b0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (t61 t61Var : this.f13930c.m1695j()) {
            if (t61Var != null) {
                t61Var.performConfigurationChanged(configuration);
                if (z) {
                    t61Var.mChildFragmentManager.m9137i(true, configuration);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9138j(MenuItem menuItem) {
        if (this.f13948u < 1) {
            return false;
        }
        for (t61 t61Var : this.f13930c.m1695j()) {
            if (t61Var != null && t61Var.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m9139k(Menu menu, MenuInflater menuInflater) {
        if (this.f13948u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (t61 t61Var : this.f13930c.m1695j()) {
            if (t61Var != null && t61Var.isMenuVisible() && t61Var.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(t61Var);
                z = true;
            }
        }
        if (this.f13932e != null) {
            for (int i = 0; i < this.f13932e.size(); i++) {
                t61 t61Var2 = (t61) this.f13932e.get(i);
                if (arrayList == null || !arrayList.contains(t61Var2)) {
                    t61Var2.onDestroyOptionsMenu();
                }
            }
        }
        this.f13932e = arrayList;
        return z;
    }

    /* JADX INFO: renamed from: l */
    public final void m9140l() {
        boolean zIsChangingConfigurations = true;
        this.f13921I = true;
        m9154z(true);
        m9151w();
        d71 d71Var = this.f13949v;
        boolean z = d71Var instanceof ts4;
        by3 by3Var = this.f13930c;
        if (z) {
            zIsChangingConfigurations = ((u71) by3Var.f1866d).f16806f;
        } else {
            y61 y61Var = d71Var.f3494b;
            if (y61Var != null) {
                zIsChangingConfigurations = true ^ y61Var.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.f13938k.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C2878um) it.next()).f17074a.iterator();
                while (it2.hasNext()) {
                    ((u71) by3Var.f1866d).m10326g((String) it2.next(), false);
                }
            }
        }
        m9149u(-1);
        Object obj = this.f13949v;
        if (obj instanceof k33) {
            ((k33) obj).removeOnTrimMemoryListener(this.f13944q);
        }
        Object obj2 = this.f13949v;
        if (obj2 instanceof e33) {
            ((e33) obj2).removeOnConfigurationChangedListener(this.f13943p);
        }
        Object obj3 = this.f13949v;
        if (obj3 instanceof h33) {
            ((h33) obj3).removeOnMultiWindowModeChangedListener(this.f13945r);
        }
        Object obj4 = this.f13949v;
        if (obj4 instanceof i33) {
            ((i33) obj4).removeOnPictureInPictureModeChangedListener(this.f13946s);
        }
        Object obj5 = this.f13949v;
        if ((obj5 instanceof mj2) && this.f13951x == null) {
            ((mj2) obj5).removeMenuProvider(this.f13947t);
        }
        this.f13949v = null;
        this.f13950w = null;
        this.f13951x = null;
        if (this.f13934g != null) {
            this.f13936i.remove();
            this.f13934g = null;
        }
        C2644p6 c2644p6 = this.f13914B;
        if (c2644p6 != null) {
            c2644p6.m8755b();
            this.f13915C.m8755b();
            this.f13916D.m8755b();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m9141m(boolean z) {
        if (z && (this.f13949v instanceof k33)) {
            m9129b0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (t61 t61Var : this.f13930c.m1695j()) {
            if (t61Var != null) {
                t61Var.performLowMemory();
                if (z) {
                    t61Var.mChildFragmentManager.m9141m(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m9142n(boolean z, boolean z2) {
        if (z2 && (this.f13949v instanceof h33)) {
            m9129b0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (t61 t61Var : this.f13930c.m1695j()) {
            if (t61Var != null) {
                t61Var.performMultiWindowModeChanged(z);
                if (z2) {
                    t61Var.mChildFragmentManager.m9142n(z, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m9143o() {
        for (t61 t61Var : this.f13930c.m1694i()) {
            if (t61Var != null) {
                t61Var.onHiddenChanged(t61Var.isHidden());
                t61Var.mChildFragmentManager.m9143o();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m9144p(MenuItem menuItem) {
        if (this.f13948u < 1) {
            return false;
        }
        for (t61 t61Var : this.f13930c.m1695j()) {
            if (t61Var != null && t61Var.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final void m9145q(Menu menu) {
        if (this.f13948u < 1) {
            return;
        }
        for (t61 t61Var : this.f13930c.m1695j()) {
            if (t61Var != null) {
                t61Var.performOptionsMenuClosed(menu);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m9146r(t61 t61Var) {
        if (t61Var != null) {
            if (t61Var.equals(this.f13930c.m1691f(t61Var.mWho))) {
                t61Var.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m9147s(boolean z, boolean z2) {
        if (z2 && (this.f13949v instanceof i33)) {
            m9129b0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (t61 t61Var : this.f13930c.m1695j()) {
            if (t61Var != null) {
                t61Var.performPictureInPictureModeChanged(z);
                if (z2) {
                    t61Var.mChildFragmentManager.m9147s(z, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m9148t(Menu menu) {
        boolean z = false;
        if (this.f13948u < 1) {
            return false;
        }
        for (t61 t61Var : this.f13930c.m1695j()) {
            if (t61Var != null && t61Var.isMenuVisible() && t61Var.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        t61 t61Var = this.f13951x;
        if (t61Var != null) {
            sb.append(t61Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f13951x)));
            sb.append("}");
        } else {
            d71 d71Var = this.f13949v;
            if (d71Var != null) {
                sb.append(d71Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f13949v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m9149u(int i) {
        try {
            this.f13929b = true;
            for (y71 y71Var : ((HashMap) this.f13930c.f1864b).values()) {
                if (y71Var != null) {
                    y71Var.f19463e = i;
                }
            }
            m9114N(i, false);
            Iterator it = m9133e().iterator();
            while (it.hasNext()) {
                ((v44) it.next()).m10569h();
            }
            this.f13929b = false;
            m9154z(true);
        } catch (Throwable th) {
            this.f13929b = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m9150v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strM1374m = ba0.m1374m(str, "    ");
        by3 by3Var = this.f13930c;
        ArrayList arrayList = (ArrayList) by3Var.f1863a;
        String strM1374m2 = ba0.m1374m(str, "    ");
        HashMap map = (HashMap) by3Var.f1864b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (y71 y71Var : map.values()) {
                printWriter.print(str);
                if (y71Var != null) {
                    t61 t61Var = y71Var.f19461c;
                    printWriter.println(t61Var);
                    t61Var.dump(strM1374m2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                t61 t61Var2 = (t61) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(t61Var2.toString());
            }
        }
        ArrayList arrayList2 = this.f13932e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                t61 t61Var3 = (t61) this.f13932e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(t61Var3.toString());
            }
        }
        int size3 = this.f13931d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                C2799sm c2799sm = (C2799sm) this.f13931d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(c2799sm.toString());
                c2799sm.m9873f(strM1374m, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f13937j.get());
        synchronized (this.f13928a) {
            try {
                int size4 = this.f13928a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (n71) this.f13928a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f13949v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f13950w);
        if (this.f13951x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f13951x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f13948u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f13919G);
        printWriter.print(" mStopped=");
        printWriter.print(this.f13920H);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f13921I);
        if (this.f13918F) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f13918F);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m9151w() {
        Iterator it = m9133e().iterator();
        while (it.hasNext()) {
            ((v44) it.next()).m10569h();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m9152x(n71 n71Var, boolean z) {
        if (!z) {
            if (this.f13949v == null) {
                if (this.f13921I) {
                    C0522cg.m1953m("FragmentManager has been destroyed");
                    return;
                } else {
                    C0522cg.m1953m("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (this.f13919G || this.f13920H) {
                C0522cg.m1953m("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.f13928a) {
            try {
                if (this.f13949v == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f13928a.add(n71Var);
                    m9122V();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m9153y(boolean z) {
        if (this.f13929b) {
            C0522cg.m1953m("FragmentManager is already executing transactions");
            return;
        }
        if (this.f13949v == null) {
            if (this.f13921I) {
                C0522cg.m1953m("FragmentManager has been destroyed");
                return;
            } else {
                C0522cg.m1953m("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.f13949v.f3495c.getLooper()) {
            C0522cg.m1953m("Must be called from main thread of fragment host");
            return;
        }
        if (!z && (this.f13919G || this.f13920H)) {
            C0522cg.m1953m("Can not perform this action after onSaveInstanceState");
        } else if (this.f13923K == null) {
            this.f13923K = new ArrayList();
            this.f13924L = new ArrayList();
        }
    }

    /* JADX INFO: renamed from: z */
    public final boolean m9154z(boolean z) {
        boolean zMo7677a;
        ArrayList arrayList;
        m9153y(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.f13923K;
            ArrayList arrayList3 = this.f13924L;
            synchronized (this.f13928a) {
                if (this.f13928a.isEmpty()) {
                    zMo7677a = false;
                } else {
                    try {
                        int size = this.f13928a.size();
                        int i = 0;
                        zMo7677a = false;
                        while (true) {
                            arrayList = this.f13928a;
                            if (i >= size) {
                                break;
                            }
                            zMo7677a |= ((n71) arrayList.get(i)).mo7677a(arrayList2, arrayList3);
                            i++;
                            throw th;
                        }
                        arrayList.clear();
                        this.f13949v.f3495c.removeCallbacks(this.f13927O);
                    } catch (Throwable th) {
                        this.f13928a.clear();
                        this.f13949v.f3495c.removeCallbacks(this.f13927O);
                        throw th;
                    }
                }
            }
            if (!zMo7677a) {
                break;
            }
            this.f13929b = true;
            try {
                m9119S(this.f13923K, this.f13924L);
                m9132d();
                z2 = true;
            } catch (Throwable th2) {
                m9132d();
                throw th2;
            }
        }
        m9131c0();
        if (this.f13922J) {
            this.f13922J = false;
            for (y71 y71Var : this.f13930c.m1693h()) {
                t61 t61Var = y71Var.f19461c;
                if (t61Var.mDeferStart) {
                    if (this.f13929b) {
                        this.f13922J = true;
                    } else {
                        t61Var.mDeferStart = false;
                        y71Var.m11518k();
                    }
                }
            }
        }
        ((HashMap) this.f13930c.f1864b).values().removeAll(Collections.singleton(null));
        return z2;
    }
}
