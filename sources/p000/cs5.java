package p000;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cs5 extends lv5 {

    /* JADX INFO: renamed from: A */
    public final zr5 f3242A;

    /* JADX INFO: renamed from: B */
    public final zr5 f3243B;

    /* JADX INFO: renamed from: C */
    public final zr5 f3244C;

    /* JADX INFO: renamed from: c */
    public char f3245c;

    /* JADX INFO: renamed from: d */
    public long f3246d;

    /* JADX INFO: renamed from: e */
    public String f3247e;

    /* JADX INFO: renamed from: f */
    public final zr5 f3248f;

    /* JADX INFO: renamed from: v */
    public final zr5 f3249v;

    /* JADX INFO: renamed from: w */
    public final zr5 f3250w;

    /* JADX INFO: renamed from: x */
    public final zr5 f3251x;

    /* JADX INFO: renamed from: y */
    public final zr5 f3252y;

    /* JADX INFO: renamed from: z */
    public final zr5 f3253z;

    public cs5(gu5 gu5Var) {
        super(gu5Var);
        this.f3245c = (char) 0;
        this.f3246d = -1L;
        this.f3248f = new zr5(this, 6, false, false);
        this.f3249v = new zr5(this, 6, true, false);
        this.f3250w = new zr5(this, 6, false, true);
        this.f3251x = new zr5(this, 5, false, false);
        this.f3252y = new zr5(this, 5, true, false);
        this.f3253z = new zr5(this, 5, false, true);
        this.f3242A = new zr5(this, 4, false, false);
        this.f3243B = new zr5(this, 3, false, false);
        this.f3244C = new zr5(this, 2, false, false);
    }

    /* JADX INFO: renamed from: W */
    public static bs5 m2778W(String str) {
        if (str == null) {
            return null;
        }
        return new bs5(str);
    }

    /* JADX INFO: renamed from: Z */
    public static String m2779Z(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String strM2780a0 = m2780a0(obj, z);
        String strM2780a1 = m2780a0(obj2, z);
        String strM2780a2 = m2780a0(obj3, z);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strM2780a0)) {
            sb.append(str2);
            sb.append(strM2780a0);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strM2780a1)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strM2780a1);
        }
        if (!TextUtils.isEmpty(strM2780a2)) {
            sb.append(str3);
            sb.append(strM2780a2);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a0 */
    public static String m2780a0(Object obj, boolean z) {
        int iLastIndexOf;
        String className;
        int iLastIndexOf2;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return obj.toString();
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            String str = cCharAt == '-' ? "-" : "";
            StringBuilder sb = new StringBuilder(str.length() + str.length() + length + 3 + String.valueOf(jRound2).length());
            sb.append(str);
            sb.append(jRound);
            sb.append("...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof bs5) {
                return ((bs5) obj).f1724a;
            }
            return z ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String canonicalName = gu5.class.getCanonicalName();
        String strSubstring = (TextUtils.isEmpty(canonicalName) || (iLastIndexOf = canonicalName.lastIndexOf(46)) == -1) ? "" : canonicalName.substring(0, iLastIndexOf);
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (iLastIndexOf2 = className.lastIndexOf(46)) == -1) ? "" : className.substring(0, iLastIndexOf2)).equals(strSubstring)) {
                    sb2.append(": ");
                    sb2.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb2.toString();
    }

    @Override // p000.lv5
    /* JADX INFO: renamed from: P */
    public final boolean mo1243P() {
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final zr5 m2781S() {
        return this.f3248f;
    }

    /* JADX INFO: renamed from: T */
    public final zr5 m2782T() {
        return this.f3251x;
    }

    /* JADX INFO: renamed from: U */
    public final zr5 m2783U() {
        return this.f3243B;
    }

    /* JADX INFO: renamed from: V */
    public final zr5 m2784V() {
        return this.f3244C;
    }

    /* JADX INFO: renamed from: X */
    public final void m2785X(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(m2786Y(), i)) {
            Log.println(i, m2786Y(), m2779Z(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        lh0.m7228k(str);
        au5 au5Var = ((gu5) this.f19021a).f6171v;
        if (au5Var == null) {
            Log.println(6, m2786Y(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!au5Var.f10211b) {
                Log.println(6, m2786Y(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i >= 9) {
                i = 8;
            }
            au5Var.m1249X(new yr5(this, i, str, obj, obj2, obj3));
        }
    }

    /* JADX INFO: renamed from: Y */
    public final String m2786Y() {
        String str;
        synchronized (this) {
            try {
                if (this.f3247e == null) {
                    ((gu5) ((gu5) this.f19021a).f6168d.f19021a).getClass();
                    this.f3247e = "FA";
                }
                lh0.m7228k(this.f3247e);
                str = this.f3247e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
