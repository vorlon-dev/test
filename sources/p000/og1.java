package p000;

import android.content.Context;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p008j$.time.ZoneOffset;
import p008j$.time.format.DateTimeFormatter;
import p008j$.util.DateRetargetClass;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class og1 {

    /* JADX INFO: renamed from: b */
    public static final xe3 f11805b = new xe3("fire-global");

    /* JADX INFO: renamed from: c */
    public static final xe3 f11806c = new xe3("fire-count");

    /* JADX INFO: renamed from: d */
    public static final xe3 f11807d = new xe3("last-used-date");

    /* JADX INFO: renamed from: a */
    public final c12 f11808a;

    public og1(Context context, String str) {
        this.f11808a = new c12(context, "FirebaseHeartBeat".concat(str));
    }

    /* JADX INFO: renamed from: b */
    public static String m8124b(long j) {
        return Build.VERSION.SDK_INT >= 26 ? DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE) : new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    /* JADX INFO: renamed from: c */
    public static xe3 m8125c(xq2 xq2Var, String str) {
        for (Map.Entry entry : xq2Var.m11367a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((xe3) entry.getKey()).f18921a;
                        str2.getClass();
                        return new xe3(str2);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static void m8126d(xq2 xq2Var, String str) {
        xe3 xe3VarM8125c = m8125c(xq2Var, str);
        if (xe3VarM8125c == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) rl5.m9596p(xq2Var, xe3VarM8125c, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            xq2Var.m11370d(xe3VarM8125c);
        } else {
            xq2Var.m11372f(xe3VarM8125c, hashSet);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ArrayList m8127a() {
        try {
            ArrayList arrayList = new ArrayList();
            String strM8124b = m8124b(System.currentTimeMillis());
            c12 c12Var = this.f11808a;
            c12Var.getClass();
            for (Map.Entry entry : ((Map) ym4.m11671D(jr0.f8629a, new ta0(c12Var, null, 1))).entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strM8124b);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new C1534hl(((xe3) entry.getKey()).f18921a, new ArrayList(hashSet)));
                    }
                }
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                this.f11808a.m1767a(new n91() { // from class: ng1
                    @Override // p000.n91
                    public final Object invoke(Object obj) {
                        ((xq2) obj).m11371e(og1.f11805b, Long.valueOf(jCurrentTimeMillis));
                        return null;
                    }
                });
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m8128e(xe3 xe3Var, long j) {
        if (m8124b(((Long) this.f11808a.m1768b(xe3Var, -1L)).longValue()).equals(m8124b(j))) {
            return false;
        }
        c12 c12Var = this.f11808a;
        Long lValueOf = Long.valueOf(j);
        c12Var.getClass();
        return true;
    }
}
