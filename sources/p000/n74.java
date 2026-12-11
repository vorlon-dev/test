package p000;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n74 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f11013a = 0;

    static {
        Pattern.compile("\\$\\{(.*?)\\}");
    }

    /* JADX INFO: renamed from: a */
    public static String m7678a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }
}
