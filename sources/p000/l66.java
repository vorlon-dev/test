package p000;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l66 {

    /* JADX INFO: renamed from: a */
    public final HashMap f9699a;

    /* JADX INFO: renamed from: b */
    public final HashMap f9700b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f9701c;

    public l66(ArrayList arrayList) {
        List list = Collections.EMPTY_LIST;
        this.f9699a = new HashMap();
        this.f9700b = new HashMap();
        this.f9701c = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g76 g76Var = (g76) it.next();
            if (TextUtils.isEmpty(g76Var.zzc())) {
                Log.w("MobStore.FileStorage", "Cannot register backend, name empty");
            } else {
                g76 g76Var2 = (g76) this.f9699a.put(g76Var.zzc(), g76Var);
                if (g76Var2 != null) {
                    String canonicalName = g76Var2.getClass().getCanonicalName();
                    String canonicalName2 = g76Var.getClass().getCanonicalName();
                    C0522cg.m1952l(ba0.m1380s(new StringBuilder(String.valueOf(canonicalName).length() + 30 + String.valueOf(canonicalName2).length()), "Cannot override Backend ", canonicalName, " with ", canonicalName2));
                    throw null;
                }
            }
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            this.f9701c.addAll(list);
        } else {
            it2.next().getClass();
            xh2.m11303i();
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m7105a(Uri uri, j66 j66Var) {
        return j66Var.mo2925d(m7106b(uri));
    }

    /* JADX INFO: renamed from: b */
    public final lb4 m7106b(Uri uri) {
        List listM5734k;
        er1 er1VarM5732i = ir1.m5732i();
        er1 er1VarM5732i2 = ir1.m5732i();
        String encodedFragment = uri.getEncodedFragment();
        if (TextUtils.isEmpty(encodedFragment) || !encodedFragment.startsWith("transform=")) {
            listM5734k = um3.f17079e;
        } else {
            String strSubstring = encodedFragment.substring(10);
            a54 a54VarM173a = a54.m173a("+".charAt(0));
            listM5734k = ir1.m5734k(new z44(new a54(a54VarM173a.f97c, true, a54VarM173a.f95a, Integer.MAX_VALUE), strSubstring));
        }
        int size = listM5734k.size();
        for (int i = 0; i < size; i++) {
            String str = (String) listM5734k.get(i);
            Matcher matcher = b76.f1375a.matcher(str);
            if (!matcher.matches()) {
                C0522cg.m1952l("Invalid fragment spec: ".concat(String.valueOf(str)));
                return null;
            }
            er1VarM5732i2.m12027c(matcher.group(1));
        }
        um3 um3VarM3438g = er1VarM5732i2.m3438g();
        if (um3VarM3438g.f17081d > 0) {
            String str2 = (String) um3VarM3438g.get(0);
            if (this.f9700b.get(str2) != null) {
                xh2.m11303i();
                return null;
            }
            String strValueOf = String.valueOf(uri);
            throw new b10(ba0.m1380s(new StringBuilder(str2.length() + 40 + strValueOf.length()), "Requested transform isn't registered: ", str2, ": ", strValueOf));
        }
        ir1 ir1VarMo4270s = er1VarM5732i.m3438g().mo4270s();
        by3 by3Var = new by3();
        String scheme = uri.getScheme();
        g76 g76Var = (g76) this.f9699a.get(scheme);
        if (g76Var == null) {
            throw new b10(n32.m7632h("Requested backend isn't registered: ", scheme));
        }
        by3Var.f1863a = g76Var;
        by3Var.f1865c = this.f9701c;
        by3Var.f1864b = ir1VarMo4270s;
        if (!ir1VarMo4270s.isEmpty()) {
            ArrayList arrayList = new ArrayList(uri.getPathSegments());
            if (!arrayList.isEmpty() && !uri.getPath().endsWith("/")) {
                String str3 = (String) arrayList.get(arrayList.size() - 1);
                ListIterator listIterator = ir1VarMo4270s.listIterator(ir1VarMo4270s.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous() != null) {
                        xh2.m11303i();
                        return null;
                    }
                }
                arrayList.set(arrayList.size() - 1, str3);
                uri = uri.buildUpon().path(TextUtils.join("/", arrayList)).encodedFragment(null).build();
            }
        }
        by3Var.f1866d = uri;
        return new lb4(by3Var);
    }
}
