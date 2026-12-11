package p000;

import android.os.Build;
import android.util.Log;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ne4 extends pe4 {
    public static final me4 Companion = new me4();

    /* JADX INFO: renamed from: c */
    public static final Pattern f11118c = Pattern.compile("(\\$\\d+)+$");

    /* JADX INFO: renamed from: b */
    public final List f11119b = i10.m4763p0(qe4.class.getName(), oe4.class.getName(), pe4.class.getName(), ne4.class.getName());

    @Override // p000.pe4
    /* JADX INFO: renamed from: c */
    public final String mo7723c() {
        String strMo7723c = super.mo7723c();
        if (strMo7723c != null) {
            return strMo7723c;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        stackTrace.getClass();
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (!this.f11119b.contains(stackTraceElement.getClassName())) {
                String className = stackTraceElement.getClassName();
                className.getClass();
                String strM7969B1 = o74.m7969B1('.', className, className);
                Matcher matcher = f11118c.matcher(strM7969B1);
                if (matcher.find()) {
                    strM7969B1 = matcher.replaceAll("");
                    strM7969B1.getClass();
                }
                return (strM7969B1.length() <= 23 || Build.VERSION.SDK_INT >= 26) ? strM7969B1 : strM7969B1.substring(0, 23);
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @Override // p000.pe4
    /* JADX INFO: renamed from: d */
    public final void mo7724d(int i, String str, String str2) {
        int iMin;
        if (str2.length() < 4000) {
            if (i == 7) {
                Log.wtf(str, str2);
                return;
            } else {
                Log.println(i, str, str2);
                return;
            }
        }
        int length = str2.length();
        int i2 = 0;
        while (i2 < length) {
            int iM7983d1 = o74.m7983d1(str2, '\n', i2, 4);
            if (iM7983d1 == -1) {
                iM7983d1 = length;
            }
            while (true) {
                iMin = Math.min(iM7983d1, i2 + 4000);
                String strSubstring = str2.substring(i2, iMin);
                if (i == 7) {
                    Log.wtf(str, strSubstring);
                } else {
                    Log.println(i, str, strSubstring);
                }
                if (iMin >= iM7983d1) {
                    break;
                } else {
                    i2 = iMin;
                }
            }
            i2 = iMin + 1;
        }
    }
}
