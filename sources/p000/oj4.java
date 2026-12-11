package p000;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class oj4 {

    /* JADX INFO: renamed from: c */
    public static WeakReference f11874c;

    /* JADX INFO: renamed from: a */
    public w92 f11875a;

    /* JADX INFO: renamed from: b */
    public final ScheduledThreadPoolExecutor f11876b;

    public oj4(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f11876b = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized nj4 m8150a() {
        String str;
        nj4 nj4Var;
        w92 w92Var = this.f11875a;
        synchronized (((ArrayDeque) w92Var.f18168e)) {
            str = (String) ((ArrayDeque) w92Var.f18168e).peek();
        }
        Pattern pattern = nj4.f11198d;
        nj4Var = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                nj4Var = new nj4(strArrSplit[0], strArrSplit[1]);
            }
        }
        return nj4Var;
    }
}
