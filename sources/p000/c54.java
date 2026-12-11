package p000;

import android.database.Cursor;
import android.util.Log;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c54 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2058a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodCall f2059b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MethodChannel.Result f2060c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ zg0 f2061d;

    public /* synthetic */ c54(zg0 zg0Var, MethodCall methodCall, MethodChannel.Result result) {
        this.f2058a = 6;
        this.f2061d = zg0Var;
        this.f2059b = methodCall;
        this.f2060c = result;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2058a;
        final int i2 = 3;
        final int i3 = 2;
        final int i4 = 1;
        final int i5 = 0;
        MethodChannel.Result result = this.f2060c;
        MethodCall methodCall = this.f2059b;
        final zg0 zg0Var = this.f2061d;
        switch (i) {
            case 0:
                HashMap map = g54.f5635c;
                final ql2 ql2Var = new ql2(methodCall, result);
                zg0Var.m11992p(ql2Var, new Runnable() { // from class: wg0
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i6 = i5;
                        boolean z = false;
                        b54 b54Var = null;
                        ql2 ql2Var2 = ql2Var;
                        zg0 zg0Var2 = zg0Var;
                        switch (i6) {
                            case 0:
                                MethodCall methodCall2 = ql2Var2.f14233A;
                                Integer num = (Integer) methodCall2.argument("cursorId");
                                int iIntValue = num.intValue();
                                boolean zEquals = Boolean.TRUE.equals(methodCall2.argument("cancel"));
                                if (vx5.m10768g(zg0Var2.f20497d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(zg0Var2.m11986j());
                                    sb.append("cursor ");
                                    sb.append(iIntValue);
                                    sb.append(zEquals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap map2 = zg0Var2.f20500g;
                                if (zEquals) {
                                    b54 b54Var2 = (b54) map2.get(num);
                                    if (b54Var2 != null) {
                                        zg0Var2.m11980c(b54Var2);
                                    }
                                    ql2Var2.success(null);
                                    return;
                                }
                                b54 b54Var3 = (b54) map2.get(num);
                                try {
                                    try {
                                        if (b54Var3 == null) {
                                            throw new IllegalStateException("Cursor " + iIntValue + " not found");
                                        }
                                        Cursor cursor = b54Var3.f1336c;
                                        HashMap mapM11978d = zg0.m11978d(cursor, Integer.valueOf(b54Var3.f1335b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z = true;
                                        }
                                        if (z) {
                                            mapM11978d.put("cursorId", num);
                                        }
                                        ql2Var2.success(mapM11978d);
                                        if (z) {
                                            return;
                                        }
                                        zg0Var2.m11980c(b54Var3);
                                        return;
                                    } catch (Exception e) {
                                        zg0Var2.m11987k(e, ql2Var2);
                                        if (b54Var3 != null) {
                                            zg0Var2.m11980c(b54Var3);
                                        } else {
                                            b54Var = b54Var3;
                                        }
                                        if (0 != 0 || b54Var == null) {
                                            return;
                                        }
                                        zg0Var2.m11980c(b54Var);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && b54Var3 != null) {
                                        zg0Var2.m11980c(b54Var3);
                                    }
                                    throw th;
                                }
                            case 1:
                                zg0Var2.m11982f(ql2Var2);
                                return;
                            case 2:
                                zg0Var2.m11983g(ql2Var2);
                                return;
                            case 3:
                                zg0Var2.m11981e(ql2Var2);
                                return;
                            default:
                                Object objMo6455G = ql2Var2.mo6455G("inTransaction");
                                Boolean bool = objMo6455G instanceof Boolean ? (Boolean) objMo6455G : null;
                                if (Boolean.TRUE.equals(bool) && ql2Var2.mo6460O() && ((Integer) ql2Var2.mo6455G("transactionId")) == null) {
                                    z = true;
                                }
                                if (z) {
                                    int i7 = zg0Var2.f20504k + 1;
                                    zg0Var2.f20504k = i7;
                                    zg0Var2.f20505l = Integer.valueOf(i7);
                                }
                                if (!zg0Var2.m11985i(ql2Var2)) {
                                    if (z) {
                                        zg0Var2.f20505l = null;
                                        return;
                                    } else {
                                        if (Boolean.FALSE.equals(bool)) {
                                            zg0Var2.f20505l = null;
                                            return;
                                        }
                                        return;
                                    }
                                }
                                if (z) {
                                    HashMap map3 = new HashMap();
                                    map3.put("transactionId", zg0Var2.f20505l);
                                    ql2Var2.success(map3);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        zg0Var2.f20505l = null;
                                    }
                                    ql2Var2.success(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                HashMap map2 = g54.f5635c;
                final ql2 ql2Var2 = new ql2(methodCall, result);
                zg0Var.m11992p(ql2Var2, new Runnable() { // from class: wg0
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i6 = i2;
                        boolean z = false;
                        b54 b54Var = null;
                        ql2 ql2Var3 = ql2Var2;
                        zg0 zg0Var2 = zg0Var;
                        switch (i6) {
                            case 0:
                                MethodCall methodCall2 = ql2Var3.f14233A;
                                Integer num = (Integer) methodCall2.argument("cursorId");
                                int iIntValue = num.intValue();
                                boolean zEquals = Boolean.TRUE.equals(methodCall2.argument("cancel"));
                                if (vx5.m10768g(zg0Var2.f20497d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(zg0Var2.m11986j());
                                    sb.append("cursor ");
                                    sb.append(iIntValue);
                                    sb.append(zEquals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap map3 = zg0Var2.f20500g;
                                if (zEquals) {
                                    b54 b54Var2 = (b54) map3.get(num);
                                    if (b54Var2 != null) {
                                        zg0Var2.m11980c(b54Var2);
                                    }
                                    ql2Var3.success(null);
                                    return;
                                }
                                b54 b54Var3 = (b54) map3.get(num);
                                try {
                                    try {
                                        if (b54Var3 == null) {
                                            throw new IllegalStateException("Cursor " + iIntValue + " not found");
                                        }
                                        Cursor cursor = b54Var3.f1336c;
                                        HashMap mapM11978d = zg0.m11978d(cursor, Integer.valueOf(b54Var3.f1335b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z = true;
                                        }
                                        if (z) {
                                            mapM11978d.put("cursorId", num);
                                        }
                                        ql2Var3.success(mapM11978d);
                                        if (z) {
                                            return;
                                        }
                                        zg0Var2.m11980c(b54Var3);
                                        return;
                                    } catch (Exception e) {
                                        zg0Var2.m11987k(e, ql2Var3);
                                        if (b54Var3 != null) {
                                            zg0Var2.m11980c(b54Var3);
                                        } else {
                                            b54Var = b54Var3;
                                        }
                                        if (0 != 0 || b54Var == null) {
                                            return;
                                        }
                                        zg0Var2.m11980c(b54Var);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && b54Var3 != null) {
                                        zg0Var2.m11980c(b54Var3);
                                    }
                                    throw th;
                                }
                            case 1:
                                zg0Var2.m11982f(ql2Var3);
                                return;
                            case 2:
                                zg0Var2.m11983g(ql2Var3);
                                return;
                            case 3:
                                zg0Var2.m11981e(ql2Var3);
                                return;
                            default:
                                Object objMo6455G = ql2Var3.mo6455G("inTransaction");
                                Boolean bool = objMo6455G instanceof Boolean ? (Boolean) objMo6455G : null;
                                if (Boolean.TRUE.equals(bool) && ql2Var3.mo6460O() && ((Integer) ql2Var3.mo6455G("transactionId")) == null) {
                                    z = true;
                                }
                                if (z) {
                                    int i7 = zg0Var2.f20504k + 1;
                                    zg0Var2.f20504k = i7;
                                    zg0Var2.f20505l = Integer.valueOf(i7);
                                }
                                if (!zg0Var2.m11985i(ql2Var3)) {
                                    if (z) {
                                        zg0Var2.f20505l = null;
                                        return;
                                    } else {
                                        if (Boolean.FALSE.equals(bool)) {
                                            zg0Var2.f20505l = null;
                                            return;
                                        }
                                        return;
                                    }
                                }
                                if (z) {
                                    HashMap map4 = new HashMap();
                                    map4.put("transactionId", zg0Var2.f20505l);
                                    ql2Var3.success(map4);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        zg0Var2.f20505l = null;
                                    }
                                    ql2Var3.success(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 2:
                HashMap map3 = g54.f5635c;
                final ql2 ql2Var3 = new ql2(methodCall, result);
                zg0Var.m11992p(ql2Var3, new Runnable() { // from class: wg0
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i6 = i4;
                        boolean z = false;
                        b54 b54Var = null;
                        ql2 ql2Var4 = ql2Var3;
                        zg0 zg0Var2 = zg0Var;
                        switch (i6) {
                            case 0:
                                MethodCall methodCall2 = ql2Var4.f14233A;
                                Integer num = (Integer) methodCall2.argument("cursorId");
                                int iIntValue = num.intValue();
                                boolean zEquals = Boolean.TRUE.equals(methodCall2.argument("cancel"));
                                if (vx5.m10768g(zg0Var2.f20497d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(zg0Var2.m11986j());
                                    sb.append("cursor ");
                                    sb.append(iIntValue);
                                    sb.append(zEquals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap map4 = zg0Var2.f20500g;
                                if (zEquals) {
                                    b54 b54Var2 = (b54) map4.get(num);
                                    if (b54Var2 != null) {
                                        zg0Var2.m11980c(b54Var2);
                                    }
                                    ql2Var4.success(null);
                                    return;
                                }
                                b54 b54Var3 = (b54) map4.get(num);
                                try {
                                    try {
                                        if (b54Var3 == null) {
                                            throw new IllegalStateException("Cursor " + iIntValue + " not found");
                                        }
                                        Cursor cursor = b54Var3.f1336c;
                                        HashMap mapM11978d = zg0.m11978d(cursor, Integer.valueOf(b54Var3.f1335b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z = true;
                                        }
                                        if (z) {
                                            mapM11978d.put("cursorId", num);
                                        }
                                        ql2Var4.success(mapM11978d);
                                        if (z) {
                                            return;
                                        }
                                        zg0Var2.m11980c(b54Var3);
                                        return;
                                    } catch (Exception e) {
                                        zg0Var2.m11987k(e, ql2Var4);
                                        if (b54Var3 != null) {
                                            zg0Var2.m11980c(b54Var3);
                                        } else {
                                            b54Var = b54Var3;
                                        }
                                        if (0 != 0 || b54Var == null) {
                                            return;
                                        }
                                        zg0Var2.m11980c(b54Var);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && b54Var3 != null) {
                                        zg0Var2.m11980c(b54Var3);
                                    }
                                    throw th;
                                }
                            case 1:
                                zg0Var2.m11982f(ql2Var4);
                                return;
                            case 2:
                                zg0Var2.m11983g(ql2Var4);
                                return;
                            case 3:
                                zg0Var2.m11981e(ql2Var4);
                                return;
                            default:
                                Object objMo6455G = ql2Var4.mo6455G("inTransaction");
                                Boolean bool = objMo6455G instanceof Boolean ? (Boolean) objMo6455G : null;
                                if (Boolean.TRUE.equals(bool) && ql2Var4.mo6460O() && ((Integer) ql2Var4.mo6455G("transactionId")) == null) {
                                    z = true;
                                }
                                if (z) {
                                    int i7 = zg0Var2.f20504k + 1;
                                    zg0Var2.f20504k = i7;
                                    zg0Var2.f20505l = Integer.valueOf(i7);
                                }
                                if (!zg0Var2.m11985i(ql2Var4)) {
                                    if (z) {
                                        zg0Var2.f20505l = null;
                                        return;
                                    } else {
                                        if (Boolean.FALSE.equals(bool)) {
                                            zg0Var2.f20505l = null;
                                            return;
                                        }
                                        return;
                                    }
                                }
                                if (z) {
                                    HashMap map5 = new HashMap();
                                    map5.put("transactionId", zg0Var2.f20505l);
                                    ql2Var4.success(map5);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        zg0Var2.f20505l = null;
                                    }
                                    ql2Var4.success(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 3:
                HashMap map4 = g54.f5635c;
                try {
                    zg0Var.f20502i.setLocale(Locale.forLanguageTag((String) methodCall.argument("locale")));
                    result.success(null);
                } catch (Exception e) {
                    result.error("sqlite_error", "Error calling setLocale: " + e.getMessage(), null);
                    return;
                }
                break;
            case 4:
                HashMap map5 = g54.f5635c;
                final ql2 ql2Var4 = new ql2(methodCall, result);
                final int i6 = 4;
                zg0Var.m11992p(ql2Var4, new Runnable() { // from class: wg0
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i7 = i6;
                        boolean z = false;
                        b54 b54Var = null;
                        ql2 ql2Var5 = ql2Var4;
                        zg0 zg0Var2 = zg0Var;
                        switch (i7) {
                            case 0:
                                MethodCall methodCall2 = ql2Var5.f14233A;
                                Integer num = (Integer) methodCall2.argument("cursorId");
                                int iIntValue = num.intValue();
                                boolean zEquals = Boolean.TRUE.equals(methodCall2.argument("cancel"));
                                if (vx5.m10768g(zg0Var2.f20497d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(zg0Var2.m11986j());
                                    sb.append("cursor ");
                                    sb.append(iIntValue);
                                    sb.append(zEquals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap map6 = zg0Var2.f20500g;
                                if (zEquals) {
                                    b54 b54Var2 = (b54) map6.get(num);
                                    if (b54Var2 != null) {
                                        zg0Var2.m11980c(b54Var2);
                                    }
                                    ql2Var5.success(null);
                                    return;
                                }
                                b54 b54Var3 = (b54) map6.get(num);
                                try {
                                    try {
                                        if (b54Var3 == null) {
                                            throw new IllegalStateException("Cursor " + iIntValue + " not found");
                                        }
                                        Cursor cursor = b54Var3.f1336c;
                                        HashMap mapM11978d = zg0.m11978d(cursor, Integer.valueOf(b54Var3.f1335b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z = true;
                                        }
                                        if (z) {
                                            mapM11978d.put("cursorId", num);
                                        }
                                        ql2Var5.success(mapM11978d);
                                        if (z) {
                                            return;
                                        }
                                        zg0Var2.m11980c(b54Var3);
                                        return;
                                    } catch (Exception e2) {
                                        zg0Var2.m11987k(e2, ql2Var5);
                                        if (b54Var3 != null) {
                                            zg0Var2.m11980c(b54Var3);
                                        } else {
                                            b54Var = b54Var3;
                                        }
                                        if (0 != 0 || b54Var == null) {
                                            return;
                                        }
                                        zg0Var2.m11980c(b54Var);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && b54Var3 != null) {
                                        zg0Var2.m11980c(b54Var3);
                                    }
                                    throw th;
                                }
                            case 1:
                                zg0Var2.m11982f(ql2Var5);
                                return;
                            case 2:
                                zg0Var2.m11983g(ql2Var5);
                                return;
                            case 3:
                                zg0Var2.m11981e(ql2Var5);
                                return;
                            default:
                                Object objMo6455G = ql2Var5.mo6455G("inTransaction");
                                Boolean bool = objMo6455G instanceof Boolean ? (Boolean) objMo6455G : null;
                                if (Boolean.TRUE.equals(bool) && ql2Var5.mo6460O() && ((Integer) ql2Var5.mo6455G("transactionId")) == null) {
                                    z = true;
                                }
                                if (z) {
                                    int i8 = zg0Var2.f20504k + 1;
                                    zg0Var2.f20504k = i8;
                                    zg0Var2.f20505l = Integer.valueOf(i8);
                                }
                                if (!zg0Var2.m11985i(ql2Var5)) {
                                    if (z) {
                                        zg0Var2.f20505l = null;
                                        return;
                                    } else {
                                        if (Boolean.FALSE.equals(bool)) {
                                            zg0Var2.f20505l = null;
                                            return;
                                        }
                                        return;
                                    }
                                }
                                if (z) {
                                    HashMap map7 = new HashMap();
                                    map7.put("transactionId", zg0Var2.f20505l);
                                    ql2Var5.success(map7);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        zg0Var2.f20505l = null;
                                    }
                                    ql2Var5.success(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 5:
                HashMap map6 = g54.f5635c;
                final ql2 ql2Var5 = new ql2(methodCall, result);
                zg0Var.m11992p(ql2Var5, new Runnable() { // from class: wg0
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i7 = i3;
                        boolean z = false;
                        b54 b54Var = null;
                        ql2 ql2Var6 = ql2Var5;
                        zg0 zg0Var2 = zg0Var;
                        switch (i7) {
                            case 0:
                                MethodCall methodCall2 = ql2Var6.f14233A;
                                Integer num = (Integer) methodCall2.argument("cursorId");
                                int iIntValue = num.intValue();
                                boolean zEquals = Boolean.TRUE.equals(methodCall2.argument("cancel"));
                                if (vx5.m10768g(zg0Var2.f20497d)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(zg0Var2.m11986j());
                                    sb.append("cursor ");
                                    sb.append(iIntValue);
                                    sb.append(zEquals ? " cancel" : " next");
                                    Log.d("Sqflite", sb.toString());
                                }
                                HashMap map7 = zg0Var2.f20500g;
                                if (zEquals) {
                                    b54 b54Var2 = (b54) map7.get(num);
                                    if (b54Var2 != null) {
                                        zg0Var2.m11980c(b54Var2);
                                    }
                                    ql2Var6.success(null);
                                    return;
                                }
                                b54 b54Var3 = (b54) map7.get(num);
                                try {
                                    try {
                                        if (b54Var3 == null) {
                                            throw new IllegalStateException("Cursor " + iIntValue + " not found");
                                        }
                                        Cursor cursor = b54Var3.f1336c;
                                        HashMap mapM11978d = zg0.m11978d(cursor, Integer.valueOf(b54Var3.f1335b));
                                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                                            z = true;
                                        }
                                        if (z) {
                                            mapM11978d.put("cursorId", num);
                                        }
                                        ql2Var6.success(mapM11978d);
                                        if (z) {
                                            return;
                                        }
                                        zg0Var2.m11980c(b54Var3);
                                        return;
                                    } catch (Exception e2) {
                                        zg0Var2.m11987k(e2, ql2Var6);
                                        if (b54Var3 != null) {
                                            zg0Var2.m11980c(b54Var3);
                                        } else {
                                            b54Var = b54Var3;
                                        }
                                        if (0 != 0 || b54Var == null) {
                                            return;
                                        }
                                        zg0Var2.m11980c(b54Var);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (0 == 0 && b54Var3 != null) {
                                        zg0Var2.m11980c(b54Var3);
                                    }
                                    throw th;
                                }
                            case 1:
                                zg0Var2.m11982f(ql2Var6);
                                return;
                            case 2:
                                zg0Var2.m11983g(ql2Var6);
                                return;
                            case 3:
                                zg0Var2.m11981e(ql2Var6);
                                return;
                            default:
                                Object objMo6455G = ql2Var6.mo6455G("inTransaction");
                                Boolean bool = objMo6455G instanceof Boolean ? (Boolean) objMo6455G : null;
                                if (Boolean.TRUE.equals(bool) && ql2Var6.mo6460O() && ((Integer) ql2Var6.mo6455G("transactionId")) == null) {
                                    z = true;
                                }
                                if (z) {
                                    int i8 = zg0Var2.f20504k + 1;
                                    zg0Var2.f20504k = i8;
                                    zg0Var2.f20505l = Integer.valueOf(i8);
                                }
                                if (!zg0Var2.m11985i(ql2Var6)) {
                                    if (z) {
                                        zg0Var2.f20505l = null;
                                        return;
                                    } else {
                                        if (Boolean.FALSE.equals(bool)) {
                                            zg0Var2.f20505l = null;
                                            return;
                                        }
                                        return;
                                    }
                                }
                                if (z) {
                                    HashMap map8 = new HashMap();
                                    map8.put("transactionId", zg0Var2.f20505l);
                                    ql2Var6.success(map8);
                                    return;
                                } else {
                                    if (Boolean.FALSE.equals(bool)) {
                                        zg0Var2.f20505l = null;
                                    }
                                    ql2Var6.success(null);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                HashMap map7 = g54.f5635c;
                Boolean bool = Boolean.TRUE;
                boolean zEquals = bool.equals(methodCall.argument("noResult"));
                boolean zEquals2 = bool.equals(methodCall.argument("continueOnError"));
                List list = (List) methodCall.argument("operations");
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C2375jo c2375jo = new C2375jo((Map) it.next(), zEquals);
                    String strMo6456I = c2375jo.mo6456I();
                    strMo6456I.getClass();
                    byte b = -1;
                    switch (strMo6456I.hashCode()) {
                        case -1319569547:
                            if (strMo6456I.equals("execute")) {
                                b = 0;
                            }
                            break;
                        case -1183792455:
                            if (strMo6456I.equals("insert")) {
                                b = 1;
                            }
                            break;
                        case -838846263:
                            if (strMo6456I.equals("update")) {
                                b = 2;
                            }
                            break;
                        case 107944136:
                            if (strMo6456I.equals("query")) {
                                b = 3;
                            }
                            break;
                    }
                    lb4 lb4Var = c2375jo.f8583A;
                    switch (b) {
                        case 0:
                            if (zg0Var.m11985i(c2375jo)) {
                                c2375jo.success(null);
                                c2375jo.m6554p0(arrayList);
                            } else if (zEquals2 && !c2375jo.m6555q0()) {
                                c2375jo.m6553o0(arrayList);
                            } else {
                                result.error((String) lb4Var.f9771c, (String) lb4Var.f9772d, lb4Var.f9773e);
                                zg0Var.m11991o();
                            }
                            break;
                        case 1:
                            if (zg0Var.m11981e(c2375jo)) {
                                c2375jo.m6554p0(arrayList);
                            } else if (zEquals2 && !c2375jo.m6555q0()) {
                                c2375jo.m6553o0(arrayList);
                            } else {
                                result.error((String) lb4Var.f9771c, (String) lb4Var.f9772d, lb4Var.f9773e);
                                zg0Var.m11991o();
                            }
                            break;
                        case 2:
                            if (zg0Var.m11983g(c2375jo)) {
                                c2375jo.m6554p0(arrayList);
                            } else if (zEquals2 && !c2375jo.m6555q0()) {
                                c2375jo.m6553o0(arrayList);
                            } else {
                                result.error((String) lb4Var.f9771c, (String) lb4Var.f9772d, lb4Var.f9773e);
                                zg0Var.m11991o();
                            }
                            break;
                        case 3:
                            if (zg0Var.m11982f(c2375jo)) {
                                c2375jo.m6554p0(arrayList);
                            } else if (zEquals2 && !c2375jo.m6555q0()) {
                                c2375jo.m6553o0(arrayList);
                            } else {
                                result.error((String) lb4Var.f9771c, (String) lb4Var.f9772d, lb4Var.f9773e);
                                zg0Var.m11991o();
                            }
                            break;
                        default:
                            result.error("bad_param", n32.m7633i("Batch method '", strMo6456I, "' not supported"), null);
                            break;
                    }
                }
                if (!zEquals) {
                    result.success(arrayList);
                } else {
                    result.success(null);
                }
                break;
        }
    }

    public /* synthetic */ c54(MethodCall methodCall, zg0 zg0Var, MethodChannel.Result result) {
        this.f2058a = 3;
        this.f2059b = methodCall;
        this.f2061d = zg0Var;
        this.f2060c = result;
    }

    public /* synthetic */ c54(MethodCall methodCall, MethodChannel.Result result, zg0 zg0Var, int i) {
        this.f2058a = i;
        this.f2059b = methodCall;
        this.f2060c = result;
        this.f2061d = zg0Var;
    }
}
