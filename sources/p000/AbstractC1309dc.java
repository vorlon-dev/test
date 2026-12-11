package p000;

import android.os.LocaleList;
import android.widget.TextView;

/* JADX INFO: renamed from: dc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1309dc {
    /* JADX INFO: renamed from: a */
    public static LocaleList m2960a(String str) {
        return LocaleList.forLanguageTags(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m2961b(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
