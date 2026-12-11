package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: pc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2651pc {

    /* JADX INFO: renamed from: l */
    public static final RectF f13314l = new RectF();

    /* JADX INFO: renamed from: m */
    public static final ConcurrentHashMap f13315m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public int f13316a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f13317b = false;

    /* JADX INFO: renamed from: c */
    public float f13318c = -1.0f;

    /* JADX INFO: renamed from: d */
    public float f13319d = -1.0f;

    /* JADX INFO: renamed from: e */
    public float f13320e = -1.0f;

    /* JADX INFO: renamed from: f */
    public int[] f13321f = new int[0];

    /* JADX INFO: renamed from: g */
    public boolean f13322g = false;

    /* JADX INFO: renamed from: h */
    public TextPaint f13323h;

    /* JADX INFO: renamed from: i */
    public final TextView f13324i;

    /* JADX INFO: renamed from: j */
    public final Context f13325j;

    /* JADX INFO: renamed from: k */
    public final C2516mc f13326k;

    public C2651pc(TextView textView) {
        this.f13324i = textView;
        this.f13325j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f13326k = new C2559nc();
        } else {
            this.f13326k = new C2516mc();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int[] m8817b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i : iArr) {
                if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i2 = 0; i2 < size; i2++) {
                    iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: d */
    public static Method m8818d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f13315m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m8819e(Object obj, Object obj2, String str) {
        try {
            return m8818d(str).invoke(obj, null);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8820a() {
        if (m8822f()) {
            if (this.f13317b) {
                if (this.f13324i.getMeasuredHeight() <= 0 || this.f13324i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f13326k.mo7716b(this.f13324i) ? 1048576 : (this.f13324i.getMeasuredWidth() - this.f13324i.getTotalPaddingLeft()) - this.f13324i.getTotalPaddingRight();
                int height = (this.f13324i.getHeight() - this.f13324i.getCompoundPaddingBottom()) - this.f13324i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f13314l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM8821c = m8821c(rectF);
                        if (fM8821c != this.f13324i.getTextSize()) {
                            m8823g(0, fM8821c);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f13317b = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m8821c(RectF rectF) {
        CharSequence transformation;
        int length = this.f13321f.length;
        if (length == 0) {
            C0522cg.m1953m("No available text sizes to choose from.");
            return 0;
        }
        int i = length - 1;
        int i2 = 0;
        int i3 = 1;
        while (true) {
            int[] iArr = this.f13321f;
            if (i3 > i) {
                return iArr[i2];
            }
            int i4 = (i3 + i) / 2;
            int i5 = iArr[i4];
            TextView textView = this.f13324i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            CharSequence charSequence = (transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null) ? text : transformation;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f13323h;
            if (textPaint == null) {
                this.f13323h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f13323h.set(textView.getPaint());
            this.f13323h.setTextSize(i5);
            StaticLayout staticLayoutM7177a = AbstractC2456lc.m7177a(charSequence, (Layout.Alignment) m8819e(textView, Layout.Alignment.ALIGN_NORMAL, "getLayoutAlignment"), Math.round(rectF.right), maxLines, this.f13324i, this.f13323h, this.f13326k);
            if ((maxLines == -1 || (staticLayoutM7177a.getLineCount() <= maxLines && staticLayoutM7177a.getLineEnd(staticLayoutM7177a.getLineCount() - 1) == charSequence.length())) && staticLayoutM7177a.getHeight() <= rectF.bottom) {
                int i6 = i4 + 1;
                i2 = i3;
                i3 = i6;
            } else {
                i2 = i4 - 1;
                i = i2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m8822f() {
        return m8826j() && this.f13316a != 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m8823g(int i, float f) {
        Context context = this.f13325j;
        float fApplyDimension = TypedValue.applyDimension(i, f, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f13324i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f13317b = false;
                try {
                    Method methodM8818d = m8818d("nullLayouts");
                    if (methodM8818d != null) {
                        methodM8818d.invoke(textView, null);
                    }
                } catch (Exception e) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m8824h() {
        if (m8826j() && this.f13316a == 1) {
            if (!this.f13322g || this.f13321f.length == 0) {
                int iFloor = ((int) Math.floor((this.f13320e - this.f13319d) / this.f13318c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i = 0; i < iFloor; i++) {
                    iArr[i] = Math.round((i * this.f13318c) + this.f13319d);
                }
                this.f13321f = m8817b(iArr);
            }
            this.f13317b = true;
        } else {
            this.f13317b = false;
        }
        return this.f13317b;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m8825i() {
        int[] iArr = this.f13321f;
        int length = iArr.length;
        boolean z = length > 0;
        this.f13322g = z;
        if (z) {
            this.f13316a = 1;
            this.f13319d = iArr[0];
            this.f13320e = iArr[length - 1];
            this.f13318c = -1.0f;
        }
        return z;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m8826j() {
        return !(this.f13324i instanceof C1308db);
    }

    /* JADX INFO: renamed from: k */
    public final void m8827k(float f, float f2, float f3) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        }
        if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        }
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        }
        this.f13316a = 1;
        this.f13319d = f;
        this.f13320e = f2;
        this.f13318c = f3;
        this.f13322g = false;
    }
}
