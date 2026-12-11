package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l51 {

    /* JADX INFO: renamed from: a */
    public static final af2 f9680a = new af2(16);

    /* JADX INFO: renamed from: b */
    public static final ThreadPoolExecutor f9681b;

    /* JADX INFO: renamed from: c */
    public static final Object f9682c;

    /* JADX INFO: renamed from: d */
    public static final w24 f9683d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new do3(0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f9681b = threadPoolExecutor;
        f9682c = new Object();
        f9683d = new w24(0);
    }

    /* JADX INFO: renamed from: a */
    public static String m7102a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((f51) list.get(i2)).f4831g);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static k51 m7103b(String str, Context context, List list, int i) {
        int i2;
        Typeface typefaceMo8549s;
        af2 af2Var = f9680a;
        Trace.beginSection(gk5.m4194H("getFontSync"));
        try {
            Typeface typeface = (Typeface) af2Var.m346b(str);
            if (typeface != null) {
                k51 k51Var = new k51(typeface);
                Trace.endSection();
                return k51Var;
            }
            try {
                C2990x7 c2990x7M3315a = e51.m3315a(context, list);
                List list2 = (List) c2990x7M3315a.f18755c;
                int i3 = c2990x7M3315a.f18754b;
                if (i3 == 0) {
                    q51[] q51VarArr = (q51[]) list2.get(0);
                    if (q51VarArr == null || q51VarArr.length == 0) {
                        i2 = 1;
                    } else {
                        int length = q51VarArr.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                i2 = 0;
                                break;
                            }
                            int i5 = q51VarArr[i4].f13856f;
                            if (i5 != 0) {
                                if (i5 >= 0) {
                                    i2 = i5;
                                    break;
                                }
                                i2 = -3;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        i2 = -3;
                        break;
                    }
                    i2 = -2;
                }
                if (i2 != 0) {
                    k51 k51Var2 = new k51(i2);
                    Trace.endSection();
                    return k51Var2;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    q51[] q51VarArr2 = (q51[]) list2.get(0);
                    u30 u30Var = nm4.f11270a;
                    Trace.beginSection(gk5.m4194H("TypefaceCompat.createFromFontInfo"));
                    try {
                        typefaceMo8549s = nm4.f11270a.mo8549s(context, q51VarArr2, i);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    u30 u30Var2 = nm4.f11270a;
                    Trace.beginSection(gk5.m4194H("TypefaceCompat.createFromFontInfoWithFallback"));
                    try {
                        typefaceMo8549s = nm4.f11270a.mo9881t(context, list2, i);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (typefaceMo8549s == null) {
                    k51 k51Var3 = new k51(-3);
                    Trace.endSection();
                    return k51Var3;
                }
                af2Var.m347c(str, typefaceMo8549s);
                k51 k51Var4 = new k51(typefaceMo8549s);
                Trace.endSection();
                return k51Var4;
            } catch (PackageManager.NameNotFoundException unused) {
                k51 k51Var5 = new k51(-1);
                Trace.endSection();
                return k51Var5;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
