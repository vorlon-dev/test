package p000;

import android.app.Application;
import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.icu.text.DecimalFormatSymbols;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.text.PrecomputedText;
import android.view.DisplayCutout;
import android.view.ViewConfiguration;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p80 {

    /* JADX INFO: renamed from: a */
    public static String f13218a;

    /* JADX INFO: renamed from: b */
    public static int f13219b;

    /* JADX INFO: renamed from: c */
    public static Boolean f13220c;

    /* JADX INFO: renamed from: a */
    public static void m8765a(Notification.Builder builder, Person person) {
        builder.addPerson(person);
    }

    /* JADX INFO: renamed from: b */
    public static Handler m8766b(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* JADX INFO: renamed from: c */
    public static Handler m8767c(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* JADX INFO: renamed from: d */
    public static Handler m8768d(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* JADX INFO: renamed from: e */
    public static va3 m8769e(Person person) {
        CharSequence name = person.getName();
        IconCompat iconCompatM500b = person.getIcon() != null ? IconCompat.m500b(person.getIcon()) : null;
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        va3 va3Var = new va3();
        va3Var.f17559a = name;
        va3Var.f17560b = iconCompatM500b;
        va3Var.f17561c = uri;
        va3Var.f17562d = key;
        va3Var.f17563e = zIsBot;
        va3Var.f17564f = zIsImportant;
        return va3Var;
    }

    /* JADX INFO: renamed from: f */
    public static String[] m8770f(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    /* JADX INFO: renamed from: g */
    public static Executor m8771g(Context context) {
        return context.getMainExecutor();
    }

    /* JADX INFO: renamed from: h */
    public static String m8772h() throws Throwable {
        BufferedReader bufferedReader;
        if (f13218a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f13218a = Application.getProcessName();
            } else {
                int iMyPid = f13219b;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f13219b = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                strTrim = null;
                try {
                    if (iMyPid > 0) {
                        try {
                            StringBuilder sb = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                            sb.append("/proc/");
                            sb.append(iMyPid);
                            sb.append("/cmdline");
                            String string = sb.toString();
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                bufferedReader = new BufferedReader(new FileReader(string));
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                try {
                                    String line = bufferedReader.readLine();
                                    lh0.m7228k(line);
                                    strTrim = line.trim();
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    f13218a = strTrim;
                                    return f13218a;
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedReader2 = bufferedReader;
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                throw th2;
                            }
                        } catch (IOException unused3) {
                            bufferedReader = null;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (IOException unused4) {
                }
                f13218a = strTrim;
            }
        }
        return f13218a;
    }

    /* JADX INFO: renamed from: i */
    public static int m8773i(Object obj) {
        return ((Icon) obj).getResId();
    }

    /* JADX INFO: renamed from: j */
    public static String m8774j(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    /* JADX INFO: renamed from: k */
    public static int m8775k(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    /* JADX INFO: renamed from: l */
    public static int m8776l(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    /* JADX INFO: renamed from: m */
    public static int m8777m(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    /* JADX INFO: renamed from: n */
    public static int m8778n(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    /* JADX INFO: renamed from: o */
    public static int m8779o(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    /* JADX INFO: renamed from: p */
    public static PrecomputedText.Params m8780p(C2408kc c2408kc) {
        return c2408kc.getTextMetricsParams();
    }

    /* JADX INFO: renamed from: q */
    public static int m8781q(Object obj) {
        return ((Icon) obj).getType();
    }

    /* JADX INFO: renamed from: r */
    public static Uri m8782r(Object obj) {
        return ((Icon) obj).getUri();
    }

    /* JADX INFO: renamed from: s */
    public static void m8783s(TextView textView, int i) {
        textView.setFirstBaselineToTopHeight(i);
    }

    /* JADX INFO: renamed from: t */
    public static void m8784t(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m8785u(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    /* JADX INFO: renamed from: v */
    public static Person m8786v(va3 va3Var) {
        Person.Builder name = new Person.Builder().setName(va3Var.f17559a);
        IconCompat iconCompat = va3Var.f17560b;
        return name.setIcon(iconCompat != null ? iconCompat.m506h(null) : null).setUri(va3Var.f17561c).setKey(va3Var.f17562d).setBot(va3Var.f17563e).setImportant(va3Var.f17564f).build();
    }

    /* JADX INFO: renamed from: w */
    public static boolean m8787w() {
        Boolean boolValueOf = f13220c;
        if (boolValueOf == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objM4772F = i15.m4772F(Process.class, "isIsolated", new kx4[0]);
                    Object[] objArr = new Object[0];
                    if (objM4772F == null) {
                        throw new j40(w95.m10908C("expected a non-null reference", objArr), 14);
                    }
                    boolValueOf = (Boolean) objM4772F;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            f13220c = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
