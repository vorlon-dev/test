package p000;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yr5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19956a = 0;

    /* JADX INFO: renamed from: b */
    public final int f19957b;

    /* JADX INFO: renamed from: c */
    public final String f19958c;

    /* JADX INFO: renamed from: d */
    public final Object f19959d;

    /* JADX INFO: renamed from: e */
    public final Object f19960e;

    /* JADX INFO: renamed from: f */
    public final Object f19961f;

    /* JADX INFO: renamed from: v */
    public final Object f19962v;

    public /* synthetic */ yr5(String str, gs5 gs5Var, int i, IOException iOException, byte[] bArr, Map map) {
        lh0.m7228k(gs5Var);
        this.f19959d = gs5Var;
        this.f19957b = i;
        this.f19960e = iOException;
        this.f19961f = bArr;
        this.f19958c = str;
        this.f19962v = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19956a) {
            case 0:
                cs5 cs5Var = (cs5) this.f19962v;
                bt5 bt5Var = ((gu5) cs5Var.f19021a).f6169e;
                gu5.m4321k(bt5Var);
                if (!bt5Var.f10211b) {
                    Log.println(6, cs5Var.m2786Y(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (cs5Var.f3245c == 0) {
                    fh5 fh5Var = ((gu5) cs5Var.f19021a).f6168d;
                    if (fh5Var.f5059e == null) {
                        synchronized (fh5Var) {
                            try {
                                if (fh5Var.f5059e == null) {
                                    gu5 gu5Var = (gu5) fh5Var.f19021a;
                                    ApplicationInfo applicationInfo = gu5Var.f6165a.getApplicationInfo();
                                    String strM8772h = p80.m8772h();
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        fh5Var.f5059e = Boolean.valueOf(str != null && str.equals(strM8772h));
                                    }
                                    if (fh5Var.f5059e == null) {
                                        fh5Var.f5059e = Boolean.TRUE;
                                        cs5 cs5Var2 = gu5Var.f6170f;
                                        gu5.m4323m(cs5Var2);
                                        cs5Var2.f3248f.m12035a("My process not in the list of running processes");
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (fh5Var.f5059e.booleanValue()) {
                        cs5Var.f3245c = 'C';
                    } else {
                        cs5Var.f3245c = 'c';
                    }
                    break;
                }
                if (cs5Var.f3246d < 0) {
                    ((gu5) cs5Var.f19021a).f6168d.m3625U();
                    cs5Var.f3246d = 161000L;
                }
                int i = this.f19957b;
                char c = cs5Var.f3245c;
                long j = cs5Var.f3246d;
                String str2 = this.f19958c;
                Object obj = this.f19959d;
                Object obj2 = this.f19960e;
                Object obj3 = this.f19961f;
                char cCharAt = "01VDIWEA?".charAt(i);
                String strM2779Z = cs5.m2779Z(true, str2, obj, obj2, obj3);
                StringBuilder sb = new StringBuilder(String.valueOf(cCharAt).length() + 1 + String.valueOf(c).length() + String.valueOf(j).length() + 1 + strM2779Z.length());
                sb.append("2");
                sb.append(cCharAt);
                sb.append(c);
                sb.append(j);
                sb.append(ServerSentEventKt.COLON);
                sb.append(strM2779Z);
                String string = sb.toString();
                if (string.length() > 1024) {
                    string = str2.substring(0, 1024);
                }
                ys5 ys5Var = bt5Var.f1746e;
                if (ys5Var != null) {
                    String str3 = (String) ys5Var.f19992d;
                    bt5 bt5Var2 = (bt5) ys5Var.f19993e;
                    bt5Var2.mo1242N();
                    if (((bt5) ys5Var.f19993e).m1640S().getLong((String) ys5Var.f19990b, 0L) == 0) {
                        ys5Var.m11741b();
                    }
                    SharedPreferences sharedPreferencesM1640S = bt5Var2.m1640S();
                    String str4 = (String) ys5Var.f19991c;
                    long j2 = sharedPreferencesM1640S.getLong(str4, 0L);
                    if (j2 <= 0) {
                        SharedPreferences.Editor editorEdit = bt5Var2.m1640S().edit();
                        editorEdit.putString(str3, string);
                        editorEdit.putLong(str4, 1L);
                        editorEdit.apply();
                        return;
                    }
                    j46 j46Var = ((gu5) bt5Var2.f19021a).f6173x;
                    gu5.m4321k(j46Var);
                    long jNextLong = j46Var.m6275O0().nextLong() & Long.MAX_VALUE;
                    long j3 = j2 + 1;
                    long j4 = Long.MAX_VALUE / j3;
                    SharedPreferences.Editor editorEdit2 = bt5Var2.m1640S().edit();
                    if (jNextLong < j4) {
                        editorEdit2.putString(str3, string);
                    }
                    editorEdit2.putLong(str4, j3);
                    editorEdit2.apply();
                    return;
                }
                return;
            default:
                ((gs5) this.f19959d).mo3552b(this.f19958c, this.f19957b, (Throwable) this.f19960e, (byte[]) this.f19961f, (Map) this.f19962v);
                return;
        }
    }

    public yr5(cs5 cs5Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f19957b = i;
        this.f19958c = str;
        this.f19959d = obj;
        this.f19960e = obj2;
        this.f19961f = obj3;
        this.f19962v = cs5Var;
    }
}
