package p000;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.extractor.p003ts.PsExtractor;
import com.zen.music.zenmusic.C1261R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: renamed from: ba */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC0470ba extends y61 implements InterfaceC1432fa {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private AbstractC2557na mDelegate;
    private Resources mResources;

    @Override // p000.d50, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) getDelegate();
        layoutInflaterFactory2C3039ya.m11566x();
        ((ViewGroup) layoutInflaterFactory2C3039ya.f19512P.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C3039ya.f19498B.m10347a(layoutInflaterFactory2C3039ya.f19497A.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0198  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f8 A[Catch: all -> 0x01ec, TRY_LEAVE, TryCatch #6 {, blocks: (B:124:0x01da, B:126:0x01de, B:132:0x01f6, B:133:0x01f8, B:135:0x01fc, B:141:0x020c, B:140:0x0203, B:131:0x01ef), top: B:159:0x01da, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0115  */
    /* JADX WARN: Code duplicated, block: B:75:0x011d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0125  */
    /* JADX WARN: Code duplicated, block: B:81:0x012d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0139  */
    /* JADX WARN: Code duplicated, block: B:87:0x0148  */
    /* JADX WARN: Code duplicated, block: B:90:0x0157  */
    /* JADX WARN: Code duplicated, block: B:93:0x0166  */
    /* JADX WARN: Code duplicated, block: B:96:0x0171  */
    /* JADX WARN: Code duplicated, block: B:99:0x017e  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        Configuration configuration3;
        t80 t80Var;
        Resources.Theme theme;
        Method method;
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) getDelegate();
        layoutInflaterFactory2C3039ya.f19526d0 = true;
        int i37 = layoutInflaterFactory2C3039ya.f19530h0;
        if (i37 == -100) {
            i37 = AbstractC2557na.f11051b;
        }
        int iM11552D = layoutInflaterFactory2C3039ya.m11552D(context, i37);
        int i38 = 0;
        if (AbstractC2557na.m7687c(context) && AbstractC2557na.m7687c(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (AbstractC2557na.f11058x) {
                    try {
                        da2 da2Var = AbstractC2557na.f11052c;
                        if (da2Var == null) {
                            if (AbstractC2557na.f11053d == null) {
                                AbstractC2557na.f11053d = da2.m2942a(dc0.m2998n0(context));
                            }
                            if (!AbstractC2557na.f11053d.f3546a.f4176a.isEmpty()) {
                                AbstractC2557na.f11052c = AbstractC2557na.f11053d;
                            }
                        } else if (!da2Var.equals(AbstractC2557na.f11053d)) {
                            da2 da2Var2 = AbstractC2557na.f11052c;
                            AbstractC2557na.f11053d = da2Var2;
                            dc0.m2997m0(context, da2Var2.f3546a.f4176a.toLanguageTags());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (!AbstractC2557na.f11055f) {
                AbstractC2557na.f11050a.execute(new RunnableC2358ja(context, i38));
            }
        }
        da2 da2VarM11547q = LayoutInflaterFactory2C3039ya.m11547q(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(LayoutInflaterFactory2C3039ya.m11548u(context, iM11552D, da2VarM11547q, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof t80) {
                    try {
                        ((t80) context).m9955a(LayoutInflaterFactory2C3039ya.m11548u(context, iM11552D, da2VarM11547q, null, false));
                    } catch (IllegalStateException unused2) {
                        if (LayoutInflaterFactory2C3039ya.f19496y0) {
                            Configuration configuration4 = new Configuration();
                            configuration4.uiMode = -1;
                            configuration4.fontScale = 0.0f;
                            configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                            configuration2 = context.getResources().getConfiguration();
                            configuration.uiMode = configuration2.uiMode;
                            if (configuration.equals(configuration2)) {
                                configuration3 = null;
                            } else {
                                configuration3 = new Configuration();
                                configuration3.fontScale = 0.0f;
                                if (configuration.diff(configuration2) != 0) {
                                    f = configuration.fontScale;
                                    f2 = configuration2.fontScale;
                                    if (f != f2) {
                                        configuration3.fontScale = f2;
                                    }
                                    i = configuration.mcc;
                                    i2 = configuration2.mcc;
                                    if (i != i2) {
                                        configuration3.mcc = i2;
                                    }
                                    i3 = configuration.mnc;
                                    i4 = configuration2.mnc;
                                    if (i3 != i4) {
                                        configuration3.mnc = i4;
                                    }
                                    AbstractC2735ra.m9482a(configuration, configuration2, configuration3);
                                    i5 = configuration.touchscreen;
                                    i6 = configuration2.touchscreen;
                                    if (i5 != i6) {
                                        configuration3.touchscreen = i6;
                                    }
                                    i7 = configuration.keyboard;
                                    i8 = configuration2.keyboard;
                                    if (i7 != i8) {
                                        configuration3.keyboard = i8;
                                    }
                                    i9 = configuration.keyboardHidden;
                                    i10 = configuration2.keyboardHidden;
                                    if (i9 != i10) {
                                        configuration3.keyboardHidden = i10;
                                    }
                                    i11 = configuration.navigation;
                                    i12 = configuration2.navigation;
                                    if (i11 != i12) {
                                        configuration3.navigation = i12;
                                    }
                                    i13 = configuration.navigationHidden;
                                    i14 = configuration2.navigationHidden;
                                    if (i13 != i14) {
                                        configuration3.navigationHidden = i14;
                                    }
                                    i15 = configuration.orientation;
                                    i16 = configuration2.orientation;
                                    if (i15 != i16) {
                                        configuration3.orientation = i16;
                                    }
                                    i17 = configuration.screenLayout & 15;
                                    i18 = configuration2.screenLayout & 15;
                                    if (i17 != i18) {
                                        configuration3.screenLayout |= i18;
                                    }
                                    i19 = configuration.screenLayout & PsExtractor.AUDIO_STREAM;
                                    i20 = configuration2.screenLayout & PsExtractor.AUDIO_STREAM;
                                    if (i19 != i20) {
                                        configuration3.screenLayout |= i20;
                                    }
                                    i21 = configuration.screenLayout & 48;
                                    i22 = configuration2.screenLayout & 48;
                                    if (i21 != i22) {
                                        configuration3.screenLayout |= i22;
                                    }
                                    i23 = configuration.screenLayout & 768;
                                    i24 = configuration2.screenLayout & 768;
                                    if (i23 != i24) {
                                        configuration3.screenLayout |= i24;
                                    }
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        rx1.m9691d(configuration, configuration2, configuration3);
                                    }
                                    i25 = configuration.uiMode & 15;
                                    i26 = configuration2.uiMode & 15;
                                    if (i25 != i26) {
                                        configuration3.uiMode |= i26;
                                    }
                                    i27 = configuration.uiMode & 48;
                                    i28 = configuration2.uiMode & 48;
                                    if (i27 != i28) {
                                        configuration3.uiMode |= i28;
                                    }
                                    i29 = configuration.screenWidthDp;
                                    i30 = configuration2.screenWidthDp;
                                    if (i29 != i30) {
                                        configuration3.screenWidthDp = i30;
                                    }
                                    i31 = configuration.screenHeightDp;
                                    i32 = configuration2.screenHeightDp;
                                    if (i31 != i32) {
                                        configuration3.screenHeightDp = i32;
                                    }
                                    i33 = configuration.smallestScreenWidthDp;
                                    i34 = configuration2.smallestScreenWidthDp;
                                    if (i33 != i34) {
                                        configuration3.smallestScreenWidthDp = i34;
                                    }
                                    i35 = configuration.densityDpi;
                                    i36 = configuration2.densityDpi;
                                    if (i35 != i36) {
                                        configuration3.densityDpi = i36;
                                    }
                                }
                            }
                            Configuration configurationM11548u = LayoutInflaterFactory2C3039ya.m11548u(context, iM11552D, da2VarM11547q, configuration3, true);
                            t80Var = new t80(context, C1261R.style.Theme_AppCompat_Empty);
                            t80Var.m9955a(configurationM11548u);
                            try {
                                if (context.getTheme() != null) {
                                    theme = t80Var.getTheme();
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        AbstractC3041yc.m11576e(theme);
                                    } else {
                                        synchronized (w95.f18172c) {
                                            if (w95.f18174e) {
                                                method = w95.f18173d;
                                                if (method != null) {
                                                    method.invoke(theme, null);
                                                }
                                            } else {
                                                try {
                                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                                    w95.f18173d = declaredMethod;
                                                    declaredMethod.setAccessible(true);
                                                } catch (NoSuchMethodException e) {
                                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                                                }
                                                w95.f18174e = true;
                                                method = w95.f18173d;
                                                if (method != null) {
                                                    try {
                                                        method.invoke(theme, null);
                                                    } catch (IllegalAccessException | InvocationTargetException e2) {
                                                        Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e2);
                                                        w95.f18173d = null;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (NullPointerException unused3) {
                            }
                            context = t80Var;
                        }
                    }
                } else if (LayoutInflaterFactory2C3039ya.f19496y0) {
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f = configuration.fontScale;
                            f2 = configuration2.fontScale;
                            if (f != f2) {
                                configuration3.fontScale = f2;
                            }
                            i = configuration.mcc;
                            i2 = configuration2.mcc;
                            if (i != i2) {
                                configuration3.mcc = i2;
                            }
                            i3 = configuration.mnc;
                            i4 = configuration2.mnc;
                            if (i3 != i4) {
                                configuration3.mnc = i4;
                            }
                            AbstractC2735ra.m9482a(configuration, configuration2, configuration3);
                            i5 = configuration.touchscreen;
                            i6 = configuration2.touchscreen;
                            if (i5 != i6) {
                                configuration3.touchscreen = i6;
                            }
                            i7 = configuration.keyboard;
                            i8 = configuration2.keyboard;
                            if (i7 != i8) {
                                configuration3.keyboard = i8;
                            }
                            i9 = configuration.keyboardHidden;
                            i10 = configuration2.keyboardHidden;
                            if (i9 != i10) {
                                configuration3.keyboardHidden = i10;
                            }
                            i11 = configuration.navigation;
                            i12 = configuration2.navigation;
                            if (i11 != i12) {
                                configuration3.navigation = i12;
                            }
                            i13 = configuration.navigationHidden;
                            i14 = configuration2.navigationHidden;
                            if (i13 != i14) {
                                configuration3.navigationHidden = i14;
                            }
                            i15 = configuration.orientation;
                            i16 = configuration2.orientation;
                            if (i15 != i16) {
                                configuration3.orientation = i16;
                            }
                            i17 = configuration.screenLayout & 15;
                            i18 = configuration2.screenLayout & 15;
                            if (i17 != i18) {
                                configuration3.screenLayout |= i18;
                            }
                            i19 = configuration.screenLayout & PsExtractor.AUDIO_STREAM;
                            i20 = configuration2.screenLayout & PsExtractor.AUDIO_STREAM;
                            if (i19 != i20) {
                                configuration3.screenLayout |= i20;
                            }
                            i21 = configuration.screenLayout & 48;
                            i22 = configuration2.screenLayout & 48;
                            if (i21 != i22) {
                                configuration3.screenLayout |= i22;
                            }
                            i23 = configuration.screenLayout & 768;
                            i24 = configuration2.screenLayout & 768;
                            if (i23 != i24) {
                                configuration3.screenLayout |= i24;
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                rx1.m9691d(configuration, configuration2, configuration3);
                            }
                            i25 = configuration.uiMode & 15;
                            i26 = configuration2.uiMode & 15;
                            if (i25 != i26) {
                                configuration3.uiMode |= i26;
                            }
                            i27 = configuration.uiMode & 48;
                            i28 = configuration2.uiMode & 48;
                            if (i27 != i28) {
                                configuration3.uiMode |= i28;
                            }
                            i29 = configuration.screenWidthDp;
                            i30 = configuration2.screenWidthDp;
                            if (i29 != i30) {
                                configuration3.screenWidthDp = i30;
                            }
                            i31 = configuration.screenHeightDp;
                            i32 = configuration2.screenHeightDp;
                            if (i31 != i32) {
                                configuration3.screenHeightDp = i32;
                            }
                            i33 = configuration.smallestScreenWidthDp;
                            i34 = configuration2.smallestScreenWidthDp;
                            if (i33 != i34) {
                                configuration3.smallestScreenWidthDp = i34;
                            }
                            i35 = configuration.densityDpi;
                            i36 = configuration2.densityDpi;
                            if (i35 != i36) {
                                configuration3.densityDpi = i36;
                            }
                        }
                    } else {
                        configuration3 = null;
                    }
                    Configuration configurationM11548u2 = LayoutInflaterFactory2C3039ya.m11548u(context, iM11552D, da2VarM11547q, configuration3, true);
                    t80Var = new t80(context, C1261R.style.Theme_AppCompat_Empty);
                    t80Var.m9955a(configurationM11548u2);
                    if (context.getTheme() != null) {
                        theme = t80Var.getTheme();
                        if (Build.VERSION.SDK_INT >= 29) {
                            AbstractC3041yc.m11576e(theme);
                        } else {
                            synchronized (w95.f18172c) {
                                if (w95.f18174e) {
                                    Method declaredMethod2 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    w95.f18173d = declaredMethod2;
                                    declaredMethod2.setAccessible(true);
                                    w95.f18174e = true;
                                    method = w95.f18173d;
                                    if (method != null) {
                                        method.invoke(theme, null);
                                    }
                                } else {
                                    method = w95.f18173d;
                                    if (method != null) {
                                        method.invoke(theme, null);
                                    }
                                }
                            }
                        }
                    }
                    context = t80Var;
                }
            }
        } else if (context instanceof t80) {
            ((t80) context).m9955a(LayoutInflaterFactory2C3039ya.m11548u(context, iM11552D, da2VarM11547q, null, false));
        } else if (LayoutInflaterFactory2C3039ya.f19496y0) {
            Configuration configuration6 = new Configuration();
            configuration6.uiMode = -1;
            configuration6.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f = configuration.fontScale;
                    f2 = configuration2.fontScale;
                    if (f != f2) {
                        configuration3.fontScale = f2;
                    }
                    i = configuration.mcc;
                    i2 = configuration2.mcc;
                    if (i != i2) {
                        configuration3.mcc = i2;
                    }
                    i3 = configuration.mnc;
                    i4 = configuration2.mnc;
                    if (i3 != i4) {
                        configuration3.mnc = i4;
                    }
                    AbstractC2735ra.m9482a(configuration, configuration2, configuration3);
                    i5 = configuration.touchscreen;
                    i6 = configuration2.touchscreen;
                    if (i5 != i6) {
                        configuration3.touchscreen = i6;
                    }
                    i7 = configuration.keyboard;
                    i8 = configuration2.keyboard;
                    if (i7 != i8) {
                        configuration3.keyboard = i8;
                    }
                    i9 = configuration.keyboardHidden;
                    i10 = configuration2.keyboardHidden;
                    if (i9 != i10) {
                        configuration3.keyboardHidden = i10;
                    }
                    i11 = configuration.navigation;
                    i12 = configuration2.navigation;
                    if (i11 != i12) {
                        configuration3.navigation = i12;
                    }
                    i13 = configuration.navigationHidden;
                    i14 = configuration2.navigationHidden;
                    if (i13 != i14) {
                        configuration3.navigationHidden = i14;
                    }
                    i15 = configuration.orientation;
                    i16 = configuration2.orientation;
                    if (i15 != i16) {
                        configuration3.orientation = i16;
                    }
                    i17 = configuration.screenLayout & 15;
                    i18 = configuration2.screenLayout & 15;
                    if (i17 != i18) {
                        configuration3.screenLayout |= i18;
                    }
                    i19 = configuration.screenLayout & PsExtractor.AUDIO_STREAM;
                    i20 = configuration2.screenLayout & PsExtractor.AUDIO_STREAM;
                    if (i19 != i20) {
                        configuration3.screenLayout |= i20;
                    }
                    i21 = configuration.screenLayout & 48;
                    i22 = configuration2.screenLayout & 48;
                    if (i21 != i22) {
                        configuration3.screenLayout |= i22;
                    }
                    i23 = configuration.screenLayout & 768;
                    i24 = configuration2.screenLayout & 768;
                    if (i23 != i24) {
                        configuration3.screenLayout |= i24;
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        rx1.m9691d(configuration, configuration2, configuration3);
                    }
                    i25 = configuration.uiMode & 15;
                    i26 = configuration2.uiMode & 15;
                    if (i25 != i26) {
                        configuration3.uiMode |= i26;
                    }
                    i27 = configuration.uiMode & 48;
                    i28 = configuration2.uiMode & 48;
                    if (i27 != i28) {
                        configuration3.uiMode |= i28;
                    }
                    i29 = configuration.screenWidthDp;
                    i30 = configuration2.screenWidthDp;
                    if (i29 != i30) {
                        configuration3.screenWidthDp = i30;
                    }
                    i31 = configuration.screenHeightDp;
                    i32 = configuration2.screenHeightDp;
                    if (i31 != i32) {
                        configuration3.screenHeightDp = i32;
                    }
                    i33 = configuration.smallestScreenWidthDp;
                    i34 = configuration2.smallestScreenWidthDp;
                    if (i33 != i34) {
                        configuration3.smallestScreenWidthDp = i34;
                    }
                    i35 = configuration.densityDpi;
                    i36 = configuration2.densityDpi;
                    if (i35 != i36) {
                        configuration3.densityDpi = i36;
                    }
                }
            } else {
                configuration3 = null;
            }
            Configuration configurationM11548u3 = LayoutInflaterFactory2C3039ya.m11548u(context, iM11552D, da2VarM11547q, configuration3, true);
            t80Var = new t80(context, C1261R.style.Theme_AppCompat_Empty);
            t80Var.m9955a(configurationM11548u3);
            if (context.getTheme() != null) {
                theme = t80Var.getTheme();
                if (Build.VERSION.SDK_INT >= 29) {
                    AbstractC3041yc.m11576e(theme);
                } else {
                    synchronized (w95.f18172c) {
                        if (w95.f18174e) {
                            Method declaredMethod3 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            w95.f18173d = declaredMethod3;
                            declaredMethod3.setAccessible(true);
                            w95.f18174e = true;
                            method = w95.f18173d;
                            if (method != null) {
                                method.invoke(theme, null);
                            }
                        } else {
                            method = w95.f18173d;
                            if (method != null) {
                                method.invoke(theme, null);
                            }
                        }
                    }
                }
            }
            context = t80Var;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC2902v4 supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo3637a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // p000.c50, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC2902v4 supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.mo3648l(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) getDelegate();
        layoutInflaterFactory2C3039ya.m11566x();
        return (T) layoutInflaterFactory2C3039ya.f19497A.findViewById(i);
    }

    public AbstractC2557na getDelegate() {
        if (this.mDelegate == null) {
            ExecutorC2514ma executorC2514ma = AbstractC2557na.f11050a;
            this.mDelegate = new LayoutInflaterFactory2C3039ya(this, null, this, this);
        }
        return this.mDelegate;
    }

    public InterfaceC3027y4 getDrawerToggleDelegate() {
        ((LayoutInflaterFactory2C3039ya) getDelegate()).getClass();
        return new xp0(9);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) getDelegate();
        if (layoutInflaterFactory2C3039ya.f19501E == null) {
            layoutInflaterFactory2C3039ya.m11550B();
            AbstractC2902v4 abstractC2902v4 = layoutInflaterFactory2C3039ya.f19500D;
            layoutInflaterFactory2C3039ya.f19501E = new fa4(abstractC2902v4 != null ? abstractC2902v4.mo3641e() : layoutInflaterFactory2C3039ya.f19546z);
        }
        return layoutInflaterFactory2C3039ya.f19501E;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i = cr4.f3219a;
        }
        return resources == null ? super.getResources() : resources;
    }

    public AbstractC2902v4 getSupportActionBar() {
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) getDelegate();
        layoutInflaterFactory2C3039ya.m11550B();
        return layoutInflaterFactory2C3039ya.f19500D;
    }

    public Intent getSupportParentActivityIntent() {
        return AbstractC2606oe.m8049D(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().mo7690b();
    }

    @Override // p000.d50, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws IllegalAccessException {
        super.onConfigurationChanged(configuration);
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) getDelegate();
        if (layoutInflaterFactory2C3039ya.f19517U && layoutInflaterFactory2C3039ya.f19511O) {
            layoutInflaterFactory2C3039ya.m11550B();
            AbstractC2902v4 abstractC2902v4 = layoutInflaterFactory2C3039ya.f19500D;
            if (abstractC2902v4 != null) {
                abstractC2902v4.mo3645i();
            }
        }
        C0471bb c0471bbM1388a = C0471bb.m1388a();
        Context context = layoutInflaterFactory2C3039ya.f19546z;
        synchronized (c0471bbM1388a) {
            yo3 yo3Var = c0471bbM1388a.f1417a;
            synchronized (yo3Var) {
                we2 we2Var = (we2) yo3Var.f19891b.get(context);
                if (we2Var != null) {
                    we2Var.m11000a();
                }
            }
        }
        layoutInflaterFactory2C3039ya.f19529g0 = new Configuration(layoutInflaterFactory2C3039ya.f19546z.getResources().getConfiguration());
        layoutInflaterFactory2C3039ya.m11559o(false, false);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(pc4 pc4Var) {
        ArrayList arrayList = pc4Var.f13332a;
        AbstractActivityC0470ba abstractActivityC0470ba = pc4Var.f13333b;
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = AbstractC2606oe.m8049D(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(abstractActivityC0470ba.getPackageManager());
            }
            int size = arrayList.size();
            try {
                for (Intent intentM8050E = AbstractC2606oe.m8050E(abstractActivityC0470ba, component); intentM8050E != null; intentM8050E = AbstractC2606oe.m8050E(abstractActivityC0470ba, intentM8050E.getComponent())) {
                    arrayList.add(size, intentM8050E);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e);
            }
        }
    }

    @Override // p000.y61, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().mo7692e();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // p000.y61, p000.d50, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        AbstractC2902v4 supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.mo3640d() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // p000.d50, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((LayoutInflaterFactory2C3039ya) getDelegate()).m11566x();
    }

    @Override // p000.y61, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) getDelegate();
        layoutInflaterFactory2C3039ya.m11550B();
        AbstractC2902v4 abstractC2902v4 = layoutInflaterFactory2C3039ya.f19500D;
        if (abstractC2902v4 != null) {
            abstractC2902v4.mo3653q(true);
        }
    }

    @Override // p000.y61, android.app.Activity
    public void onStart() throws IllegalAccessException {
        super.onStart();
        ((LayoutInflaterFactory2C3039ya) getDelegate()).m11559o(true, false);
    }

    @Override // p000.y61, android.app.Activity
    public void onStop() {
        super.onStop();
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) getDelegate();
        layoutInflaterFactory2C3039ya.m11550B();
        AbstractC2902v4 abstractC2902v4 = layoutInflaterFactory2C3039ya.f19500D;
        if (abstractC2902v4 != null) {
            abstractC2902v4.mo3653q(false);
        }
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        pc4 pc4Var = new pc4(this);
        onCreateSupportNavigateUpTaskStack(pc4Var);
        onPrepareSupportNavigateUpTaskStack(pc4Var);
        ArrayList arrayList = pc4Var.f13332a;
        if (arrayList.isEmpty()) {
            C0522cg.m1953m("No intents added to TaskStackBuilder; cannot startActivities");
            return false;
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        pc4Var.f13333b.startActivities(intentArr, null);
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        getDelegate().mo7697m(charSequence);
    }

    @Override // p000.InterfaceC1432fa
    public AbstractC2861u5 onWindowStartingSupportActionMode(InterfaceC2822t5 interfaceC2822t5) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC2902v4 supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo3649m()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // p000.d50, android.app.Activity
    public void setContentView(int i) {
        initializeViewTreeOwners();
        getDelegate().mo7694i(i);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) getDelegate();
        if (layoutInflaterFactory2C3039ya.f19545y instanceof Activity) {
            layoutInflaterFactory2C3039ya.m11550B();
            AbstractC2902v4 abstractC2902v4 = layoutInflaterFactory2C3039ya.f19500D;
            if (abstractC2902v4 instanceof gv4) {
                C0522cg.m1953m("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
                return;
            }
            layoutInflaterFactory2C3039ya.f19501E = null;
            if (abstractC2902v4 != null) {
                abstractC2902v4.mo3646j();
            }
            layoutInflaterFactory2C3039ya.f19500D = null;
            if (toolbar != null) {
                Object obj = layoutInflaterFactory2C3039ya.f19545y;
                fj4 fj4Var = new fj4(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : layoutInflaterFactory2C3039ya.f19502F, layoutInflaterFactory2C3039ya.f19498B);
                layoutInflaterFactory2C3039ya.f19500D = fj4Var;
                layoutInflaterFactory2C3039ya.f19498B.f16853b = fj4Var.f5091c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                layoutInflaterFactory2C3039ya.f19498B.f16853b = null;
            }
            layoutInflaterFactory2C3039ya.mo7690b();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        ((LayoutInflaterFactory2C3039ya) getDelegate()).f19531i0 = i;
    }

    public AbstractC2861u5 startSupportActionMode(InterfaceC2822t5 interfaceC2822t5) {
        return getDelegate().mo7698n(interfaceC2822t5);
    }

    @Override // p000.y61
    public void supportInvalidateOptionsMenu() {
        getDelegate().mo7690b();
    }

    public void supportNavigateUpTo(Intent intent) {
        navigateUpTo(intent);
    }

    public boolean supportRequestWindowFeature(int i) {
        return getDelegate().mo7693h(i);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return shouldUpRecreateTask(intent);
    }

    @Override // p000.d50, android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        getDelegate().mo7695j(view);
    }

    @Override // p000.d50, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().mo7696l(view, layoutParams);
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public void onLocalesChanged(da2 da2Var) {
    }

    public void onNightModeChanged(int i) {
    }

    public void onPrepareSupportNavigateUpTaskStack(pc4 pc4Var) {
    }

    @Override // p000.InterfaceC1432fa
    public void onSupportActionModeFinished(AbstractC2861u5 abstractC2861u5) {
    }

    @Override // p000.InterfaceC1432fa
    public void onSupportActionModeStarted(AbstractC2861u5 abstractC2861u5) {
    }

    @Deprecated
    public void setSupportProgress(int i) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z) {
    }
}
