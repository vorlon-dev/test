package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nm4 {

    /* JADX INFO: renamed from: a */
    public static final u30 f11270a;

    /* JADX INFO: renamed from: b */
    public static final af2 f11271b;

    /* JADX INFO: renamed from: c */
    public static Paint f11272c;

    static {
        Trace.beginSection(gk5.m4194H("TypefaceCompat static init"));
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            f11270a = new tm4();
        } else if (i >= 29) {
            f11270a = new sm4();
        } else if (i >= 28) {
            f11270a = new rm4();
        } else if (i >= 26) {
            f11270a = new qm4();
        } else {
            Method method = pm4.f13535Y;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f11270a = new pm4();
            } else {
                f11270a = new om4();
            }
        }
        f11271b = new af2(16);
        f11272c = null;
        Trace.endSection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static Typeface m7802a(Context context, m51 m51Var, Resources resources, int i, String str, int i2, int i3, C0472bc c0472bc) {
        Typeface typefaceMo8548r;
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        int i4 = 8;
        if (m51Var instanceof p51) {
            p51 p51Var = (p51) m51Var;
            String str2 = p51Var.f13166d;
            typefaceMo8548r = null;
            int i5 = 1;
            boolean z = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (TextUtils.isEmpty(str2) || (typefaceBuild = m7804c(str2)) == null) {
                ArrayList arrayList = p51Var.f13163a;
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList.size()) {
                                        f51 f51Var = (f51) arrayList.get(i7);
                                        if (i7 == arrayList.size() - 1 && TextUtils.isEmpty(f51Var.f4830f)) {
                                            customFallbackBuilder.setSystemFallback(f51Var.f4829e);
                                        } else {
                                            String str3 = f51Var.f4829e;
                                            String str4 = f51Var.f4830f;
                                            Font fontM7805d = m7805d(m7804c(str3));
                                            if (fontM7805d == null) {
                                                Log.w("TypefaceCompat", "Unable identify the primary font for " + f51Var.f4829e + ". Falling back to provider font.");
                                            } else {
                                                if (TextUtils.isEmpty(str4)) {
                                                    fontFamilyBuild = new FontFamily.Builder(fontM7805d).build();
                                                } else {
                                                    try {
                                                        fontFamilyBuild = new FontFamily.Builder(u70.m10322a(fontM7805d).setFontVariationSettings(str4).build()).build();
                                                    } catch (IOException unused) {
                                                        Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                    }
                                                }
                                                if (customFallbackBuilder == null) {
                                                    customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
                                                } else {
                                                    customFallbackBuilder.addCustomFallback(fontFamilyBuild);
                                                }
                                                i7++;
                                            }
                                        }
                                    }
                                    typefaceBuild = customFallbackBuilder.build();
                                    break;
                                }
                            }
                            if (m7804c(((f51) arrayList.get(i6)).f4829e) != null) {
                                i6++;
                            }
                            typefaceBuild = null;
                            break;
                        }
                    }
                    typefaceBuild = null;
                    break;
                }
                typefaceBuild = m7804c(((f51) arrayList.get(0)).f4829e);
            }
            if (typefaceBuild != null) {
                new Handler(Looper.getMainLooper()).post(new ul2(i4, c0472bc, typefaceBuild));
                f11271b.m347c(m7803b(resources, i, str, i2, i3), typefaceBuild);
                return typefaceBuild;
            }
            Object[] objArr4 = p51Var.f13165c == 0;
            int i8 = p51Var.f13164b;
            Handler handler = new Handler(Looper.getMainLooper());
            r55 r55Var = new r55(27, z);
            r55Var.f14600b = c0472bc;
            ArrayList arrayList2 = p51Var.f13163a;
            au0 au0Var = new au0(handler, 1);
            se3 se3Var = new se3(4, r55Var, au0Var);
            int i9 = 6;
            if (objArr4 != true) {
                String strM7102a = l51.m7102a(i3, arrayList2);
                Typeface typeface = (Typeface) l51.f9680a.m346b(strM7102a);
                if (typeface != null) {
                    au0Var.execute(new t45(r55Var, typeface, i9, objArr2 == true ? 1 : 0));
                    typefaceMo8548r = typeface;
                } else {
                    j51 j51Var = new j51(se3Var, objArr == true ? 1 : 0);
                    synchronized (l51.f9682c) {
                        try {
                            w24 w24Var = l51.f9683d;
                            ArrayList arrayList3 = (ArrayList) w24Var.get(strM7102a);
                            if (arrayList3 != null) {
                                arrayList3.add(j51Var);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(j51Var);
                                w24Var.put(strM7102a, arrayList4);
                                i51 i51Var = new i51(strM7102a, context, arrayList2, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = l51.f9681b;
                                j51 j51Var2 = new j51(strM7102a, i5);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                uk0 uk0Var = new uk0(i4);
                                uk0Var.f17054c = i51Var;
                                uk0Var.f17053b = j51Var2;
                                uk0Var.f17055d = handler2;
                                threadPoolExecutor.execute(uk0Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    C0522cg.m1952l("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                f51 f51Var2 = (f51) arrayList2.get(0);
                af2 af2Var = l51.f9680a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{f51Var2}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String strM7102a2 = l51.m7102a(i3, Collections.unmodifiableList(arrayList5));
                Typeface typeface2 = (Typeface) l51.f9680a.m346b(strM7102a2);
                if (typeface2 != null) {
                    au0Var.execute(new t45(r55Var, typeface2, i9, objArr3 == true ? 1 : 0));
                    typefaceMo8548r = typeface2;
                } else if (i8 == -1) {
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = new Object[]{f51Var2}[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    k51 k51VarM7103b = l51.m7103b(strM7102a2, context, Collections.unmodifiableList(arrayList6), i3);
                    se3Var.m9822l(k51VarM7103b);
                    typefaceMo8548r = k51VarM7103b.f8958a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    k51 k51Var = (k51) l51.f9681b.submit(new i51(strM7102a2, context, f51Var2, i3, 0)).get(i8, TimeUnit.MILLISECONDS);
                                    se3Var.m9822l(k51Var);
                                    typefaceMo8548r = k51Var.f8958a;
                                } catch (TimeoutException unused2) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused3) {
                        ((au0) se3Var.f15405c).execute(new RunnableC2539mv((r55) se3Var.f15404b, -3));
                    }
                }
            }
        } else {
            typefaceMo8548r = f11270a.mo8548r(context, (n51) m51Var, resources, i3);
            if (typefaceMo8548r != null) {
                new Handler(Looper.getMainLooper()).post(new ul2(i4, c0472bc, typefaceMo8548r));
            } else {
                c0472bc.m1398a();
            }
        }
        if (typefaceMo8548r != null) {
            f11271b.m347c(m7803b(resources, i, str, i2, i3), typefaceMo8548r);
        }
        return typefaceMo8548r;
    }

    /* JADX INFO: renamed from: b */
    public static String m7803b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m7804c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static Font m7805d(Typeface typeface) {
        if (f11272c == null) {
            f11272c = new Paint();
        }
        f11272c.setTextSize(10.0f);
        f11272c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) ServerSentEventKt.SPACE, 0, 1, 0, 1, 0.0f, 0.0f, false, f11272c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
