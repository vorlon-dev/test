package p000;

import android.app.Notification;
import android.app.Person;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mv2 {

    /* JADX INFO: renamed from: a */
    public final CharSequence f10825a;

    /* JADX INFO: renamed from: b */
    public final long f10826b;

    /* JADX INFO: renamed from: c */
    public final va3 f10827c;

    /* JADX INFO: renamed from: d */
    public final Bundle f10828d = new Bundle();

    /* JADX INFO: renamed from: e */
    public String f10829e;

    /* JADX INFO: renamed from: f */
    public Uri f10830f;

    public mv2(CharSequence charSequence, long j, va3 va3Var) {
        this.f10825a = charSequence;
        this.f10826b = j;
        this.f10827c = va3Var;
    }

    /* JADX INFO: renamed from: a */
    public static Bundle[] m7579a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mv2 mv2Var = (mv2) arrayList.get(i);
            va3 va3Var = mv2Var.f10827c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = mv2Var.f10825a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", mv2Var.f10826b);
            if (va3Var != null) {
                bundle.putCharSequence("sender", va3Var.f17559a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", lv2.m7306a(p80.m8786v(va3Var)));
                } else {
                    bundle.putBundle("person", va3Var.m10631b());
                }
            }
            String str = mv2Var.f10829e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = mv2Var.f10830f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = mv2Var.f10828d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m7580b(Parcelable[] parcelableArr) {
        va3 va3VarM8769e;
        ArrayList arrayList = new ArrayList(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                mv2 mv2Var = null;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            va3VarM8769e = va3.m10630a(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            va3VarM8769e = p80.m8769e((Person) bundle.getParcelable("sender_person"));
                        } else if (bundle.containsKey("sender")) {
                            CharSequence charSequence = bundle.getCharSequence("sender");
                            va3 va3Var = new va3();
                            va3Var.f17559a = charSequence;
                            va3Var.f17560b = null;
                            va3Var.f17561c = null;
                            va3Var.f17562d = null;
                            va3Var.f17563e = false;
                            va3Var.f17564f = false;
                            va3VarM8769e = va3Var;
                        } else {
                            va3VarM8769e = null;
                        }
                        mv2 mv2Var2 = new mv2(bundle.getCharSequence("text"), bundle.getLong("time"), va3VarM8769e);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            mv2Var2.f10829e = string;
                            mv2Var2.f10830f = uri;
                        }
                        if (bundle.containsKey("extras")) {
                            mv2Var2.f10828d.putAll(bundle.getBundle("extras"));
                        }
                        mv2Var = mv2Var2;
                    }
                } catch (ClassCastException unused) {
                }
                if (mv2Var != null) {
                    arrayList.add(mv2Var);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final Notification.MessagingStyle.Message m7581c() {
        Notification.MessagingStyle.Message messageM6927a;
        int i = Build.VERSION.SDK_INT;
        long j = this.f10826b;
        va3 va3Var = this.f10827c;
        CharSequence charSequence = this.f10825a;
        if (i >= 28) {
            messageM6927a = lv2.m7307b(charSequence, j, va3Var != null ? p80.m8786v(va3Var) : null);
        } else {
            messageM6927a = kv2.m6927a(charSequence, j, va3Var != null ? va3Var.f17559a : null);
        }
        String str = this.f10829e;
        if (str != null) {
            kv2.m6928b(messageM6927a, str, this.f10830f);
        }
        return messageM6927a;
    }
}
