package p000;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.zen.music.zenmusic.C1261R;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: sc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2786sc {

    /* JADX INFO: renamed from: b */
    public static final Class[] f15341b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c */
    public static final int[] f15342c = {R.attr.onClick};

    /* JADX INFO: renamed from: d */
    public static final int[] f15343d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e */
    public static final int[] f15344e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f */
    public static final int[] f15345f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g */
    public static final String[] f15346g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: h */
    public static final w24 f15347h = new w24(0);

    /* JADX INFO: renamed from: a */
    public final Object[] f15348a = new Object[2];

    /* JADX INFO: renamed from: a */
    public C0515ca mo2126a(Context context, AttributeSet attributeSet) {
        return new C0515ca(context, attributeSet, C1261R.attr.autoCompleteTextViewStyle);
    }

    /* JADX INFO: renamed from: b */
    public C1381ea mo2127b(Context context, AttributeSet attributeSet) {
        return new C1381ea(context, attributeSet, C1261R.attr.buttonStyle);
    }

    /* JADX INFO: renamed from: c */
    public C1473ga mo2128c(Context context, AttributeSet attributeSet) {
        return new C1473ga(context, attributeSet);
    }

    /* JADX INFO: renamed from: d */
    public C2407kb mo2129d(Context context, AttributeSet attributeSet) {
        return new C2407kb(context, attributeSet);
    }

    /* JADX INFO: renamed from: e */
    public C2408kc mo2130e(Context context, AttributeSet attributeSet) {
        return new C2408kc(context, attributeSet);
    }

    /* JADX INFO: renamed from: f */
    public final View m9810f(Context context, String str, String str2) {
        String strConcat;
        w24 w24Var = f15347h;
        Constructor constructor = (Constructor) w24Var.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f15341b);
            w24Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f15348a);
    }
}
