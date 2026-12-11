package p000;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wx5 {

    /* JADX INFO: renamed from: a */
    public static final C1478ge f18597a = new C1478ge(0);

    /* JADX INFO: renamed from: a */
    public static synchronized Uri m11136a() {
        C1478ge c1478ge = f18597a;
        Uri uri = (Uri) c1478ge.get("com.google.android.gms.measurement");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        c1478ge.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }

    /* JADX INFO: renamed from: b */
    public static String m11137b(Context context, String str) {
        if (str.contains("#")) {
            C0522cg.m1952l("The passed in package cannot already have a subpackage: ".concat(str));
            return null;
        }
        String packageName = context.getPackageName();
        return n32.m7636l(new StringBuilder(str.length() + 1 + String.valueOf(packageName).length()), str, "#", packageName);
    }
}
