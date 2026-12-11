package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.media3.common.util.Log;
import com.google.android.gms.tasks.Task;
import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthPluginException;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpStatement;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ba0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f1400a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97};

    /* JADX INFO: renamed from: b */
    public static final jg1 f1401b = new jg1(28);

    /* JADX INFO: renamed from: A */
    public static void m1355A(String str, String str2, String str3) {
        Log.m624w(str3, str + str2);
    }

    /* JADX INFO: renamed from: B */
    public static void m1356B(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ int m1357C(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ String m1358D(int i) {
        if (i == 1) {
            return "REMOVED";
        }
        if (i == 2) {
            return "VISIBLE";
        }
        if (i != 3) {
            return i != 4 ? "null" : "INVISIBLE";
        }
        return "GONE";
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ String m1359E(int i) {
        if (i == 1) {
            return "OK";
        }
        if (i == 2) {
            return "TRANSIENT_ERROR";
        }
        if (i != 3) {
            return i != 4 ? "null" : "INVALID_PAYLOAD";
        }
        return "FATAL_ERROR";
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ String m1360F(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "BAD_CONFIG";
        }
        return "OK";
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ int[] m1361G(int i) {
        int[] iArr = new int[i];
        System.arraycopy(f1400a, 0, iArr, 0, i);
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public static final void m1362a(int i, View view, ViewGroup viewGroup) {
        view.getClass();
        viewGroup.getClass();
        int iM1357C = m1357C(i);
        if (iM1357C == 0) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                if (q71.m9101J(2)) {
                    android.util.Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup2);
                }
                viewGroup2.removeView(view);
                return;
            }
            return;
        }
        if (iM1357C == 1) {
            if (q71.m9101J(2)) {
                android.util.Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                if (q71.m9101J(2)) {
                    android.util.Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + viewGroup);
                }
                viewGroup.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        if (iM1357C == 2) {
            if (q71.m9101J(2)) {
                android.util.Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (iM1357C != 3) {
            return;
        }
        if (q71.m9101J(2)) {
            android.util.Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m1363b(int i, int i2) {
        if (i == 0 || i2 == 0) {
            throw null;
        }
        return i - i2;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m1364c(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m1365d(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    if (i == 4) {
                        return 4;
                    }
                    throw null;
                }
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ long m1366e(int i) {
        if (i == 1) {
            return 0L;
        }
        if (i == 2) {
            return 1L;
        }
        if (i == 3) {
            return 2L;
        }
        if (i == 4) {
            return 3L;
        }
        if (i == 5) {
            return 4L;
        }
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static int m1367f(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    /* JADX INFO: renamed from: g */
    public static Object m1368g(int i, List list) {
        list.getClass();
        Object obj = list.get(i);
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: h */
    public static Object m1369h(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation continuation) {
        return new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
    }

    /* JADX INFO: renamed from: i */
    public static Object m1370i(Throwable th) {
        return Result.m12273constructorimpl(new Result.Failure(th));
    }

    /* JADX INFO: renamed from: j */
    public static String m1371j(char c, String str, String str2) {
        return str + str2 + c;
    }

    /* JADX INFO: renamed from: k */
    public static String m1372k(long j, String str) {
        return str + j;
    }

    /* JADX INFO: renamed from: l */
    public static String m1373l(String str, t61 t61Var, String str2) {
        return str + t61Var + str2;
    }

    /* JADX INFO: renamed from: m */
    public static String m1374m(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: n */
    public static String m1375n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: o */
    public static String m1376o(String str, String str2, List list) {
        return str + list + str2;
    }

    /* JADX INFO: renamed from: p */
    public static String m1377p(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    /* JADX INFO: renamed from: q */
    public static String m1378q(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    /* JADX INFO: renamed from: r */
    public static String m1379r(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    /* JADX INFO: renamed from: s */
    public static String m1380s(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    /* JADX INFO: renamed from: t */
    public static StringBuilder m1381t(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    /* JADX INFO: renamed from: u */
    public static HashMap m1382u(Class cls, C2519mf c2519mf) {
        HashMap map = new HashMap();
        map.put(cls, c2519mf);
        return map;
    }

    /* JADX INFO: renamed from: v */
    public static Map m1383v(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    /* JADX INFO: renamed from: w */
    public static void m1384w(int i, String str, String str2) {
        Log.m624w(str2, str + i);
    }

    /* JADX INFO: renamed from: x */
    public static void m1385x(int i, HashMap map, String str, int i2, String str2) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
    }

    /* JADX INFO: renamed from: y */
    public static void m1386y(Task task, FlutterFirebaseAuthPluginException flutterFirebaseAuthPluginException, n91 n91Var) {
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(flutterFirebaseAuthPluginException.parserExceptionToFlutter(task.getException())))));
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m1387z(Object obj) {
        if (obj == null) {
            return;
        }
        xh2.m11303i();
    }
}
