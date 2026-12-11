package p000;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zc2 {

    /* JADX INFO: renamed from: a */
    public final String f20429a;

    /* JADX INFO: renamed from: b */
    public final String f20430b;

    /* JADX INFO: renamed from: c */
    public final int f20431c;

    public zc2(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str2 : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            sb.append("] ");
            string = sb.toString();
        }
        this.f20430b = string;
        this.f20429a = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (!(length <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        int i = 2;
        while (i <= 7 && !Log.isLoggable(this.f20429a, i)) {
            i++;
        }
        this.f20431c = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m11949a(String str, Object... objArr) {
        if (this.f20431c <= 3) {
            Log.d(this.f20429a, m11952d(str, objArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11950b(Exception exc, String str, Object... objArr) {
        Log.e(this.f20429a, m11952d(str, objArr), exc);
    }

    /* JADX INFO: renamed from: c */
    public final void m11951c(String str, Object... objArr) {
        Log.e(this.f20429a, m11952d(str, objArr));
    }

    /* JADX INFO: renamed from: d */
    public final String m11952d(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f20430b.concat(str);
    }

    /* JADX INFO: renamed from: e */
    public final void m11953e(String str, Object... objArr) {
        if (this.f20431c <= 2) {
            Log.v(this.f20429a, m11952d(str, objArr));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11954f(String str, Object... objArr) {
        Log.w(this.f20429a, m11952d(str, objArr));
    }
}
