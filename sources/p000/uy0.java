package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uy0 implements PluginRegistry.ActivityResultListener {
    public static final ty0 Companion = new ty0();

    /* JADX INFO: renamed from: a */
    public final Activity f17348a;

    /* JADX INFO: renamed from: b */
    public wl2 f17349b = null;

    /* JADX INFO: renamed from: c */
    public boolean f17350c;

    /* JADX INFO: renamed from: d */
    public String f17351d;

    /* JADX INFO: renamed from: e */
    public int f17352e;

    /* JADX INFO: renamed from: f */
    public ArrayList f17353f;

    /* JADX INFO: renamed from: v */
    public EventChannel.EventSink f17354v;

    /* JADX INFO: renamed from: w */
    public byte[] f17355w;

    /* JADX INFO: renamed from: x */
    public String f17356x;

    /* JADX INFO: renamed from: y */
    public String f17357y;

    /* JADX INFO: renamed from: z */
    public HashMap f17358z;

    public uy0(Activity activity) {
        this.f17348a = activity;
    }

    /* JADX INFO: renamed from: a */
    public final void m10532a(boolean z) {
        if (this.f17354v == null || nz1.m7903b(this.f17351d, "dir")) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new RunnableC2468lg(2, this, z));
    }

    /* JADX INFO: renamed from: b */
    public final void m10533b(String str, String str2) {
        boolean z;
        m10532a(false);
        Context applicationContext = this.f17348a.getApplicationContext();
        if (this.f17349b == null) {
            ze2 ze2Var = ze2.f20459a;
            synchronized (ze2Var) {
                z = ze2.f20460b;
            }
            if (z) {
                applicationContext.getClass();
                synchronized (ze2Var) {
                    String string = new JSONObject().put("errorCode", str).put("errorMessage", str2).toString();
                    string.getClass();
                    applicationContext.getSharedPreferences("flutter_file_picker_lost_data", 0).edit().putString("lost_result", string).remove("pending_request").apply();
                    ze2.f20460b = false;
                    wl2 wl2Var = ze2.f20461c;
                    if (wl2Var != null) {
                        ze2.f20461c = null;
                        wl2Var.success(ze2.m11971d(applicationContext));
                    }
                }
                return;
            }
        }
        applicationContext.getClass();
        applicationContext.getSharedPreferences("flutter_file_picker_lost_data", 0).edit().remove("pending_request").apply();
        wl2 wl2Var2 = this.f17349b;
        if (wl2Var2 != null) {
            wl2Var2.error(str, str2, null);
        }
        this.f17349b = null;
        this.f17355w = null;
        this.f17356x = null;
        this.f17357y = null;
        this.f17358z = null;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [wl2] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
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
    /* JADX INFO: renamed from: c */
    public final void m10534c(Serializable serializable) {
        ArrayList arrayList;
        ?? arrayList2;
        jy0 jy0Var;
        HashMap mapM6639a;
        boolean z;
        ArrayList arrayList3;
        m10532a(false);
        Context applicationContext = this.f17348a.getApplicationContext();
        if (this.f17349b == null) {
            synchronized (ze2.f20459a) {
                z = ze2.f20460b;
            }
            if (z) {
                ArrayList arrayList4 = serializable instanceof ArrayList ? (ArrayList) serializable : null;
                if (arrayList4 != null) {
                    arrayList3 = new ArrayList();
                    for (Object obj : arrayList4) {
                        if (obj instanceof jy0) {
                            arrayList3.add(obj);
                        }
                    }
                } else {
                    arrayList3 = null;
                }
                ze2 ze2Var = ze2.f20459a;
                applicationContext.getClass();
                synchronized (ze2Var) {
                    try {
                        if (arrayList3 != null) {
                            ze2.m11970c(applicationContext, arrayList3);
                        } else {
                            applicationContext.getSharedPreferences("flutter_file_picker_lost_data", 0).edit().remove("pending_request").apply();
                        }
                        ze2.f20460b = false;
                        wl2 wl2Var = ze2.f20461c;
                        if (wl2Var != null) {
                            ze2.f20461c = null;
                            wl2Var.success(ze2.m11971d(applicationContext));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
        }
        applicationContext.getClass();
        applicationContext.getSharedPreferences("flutter_file_picker_lost_data", 0).edit().remove("pending_request").apply();
        ?? r0 = this.f17349b;
        if (r0 != 0) {
            if (serializable == null) {
                if (serializable instanceof ArrayList) {
                    arrayList = (ArrayList) serializable;
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    arrayList2 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        if (obj2 instanceof jy0) {
                            jy0Var = (jy0) obj2;
                        } else {
                            jy0Var = null;
                        }
                        if (jy0Var != null) {
                            mapM6639a = jy0Var.m6639a();
                        } else {
                            mapM6639a = null;
                        }
                        if (mapM6639a != null) {
                            arrayList2.add(mapM6639a);
                        }
                    }
                } else {
                    arrayList2 = 0;
                }
            } else {
                arrayList2 = serializable instanceof String ? serializable : 0;
                if (arrayList2 == 0) {
                    if (serializable instanceof ArrayList) {
                        arrayList = (ArrayList) serializable;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        arrayList2 = new ArrayList();
                        while (r6.hasNext()) {
                            if (obj2 instanceof jy0) {
                                jy0Var = (jy0) obj2;
                            } else {
                                jy0Var = null;
                            }
                            if (jy0Var != null) {
                                mapM6639a = jy0Var.m6639a();
                            } else {
                                mapM6639a = null;
                            }
                            if (mapM6639a != null) {
                                arrayList2.add(mapM6639a);
                            }
                        }
                    } else {
                        arrayList2 = 0;
                    }
                }
            }
            r0.success(arrayList2);
        }
        this.f17349b = null;
        this.f17355w = null;
        this.f17356x = null;
        this.f17357y = null;
        this.f17358z = null;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener, com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        qp3 qp3Var;
        ye2 ye2VarM11969b;
        qp3 qp3Var2;
        Continuation continuation = null;
        int i3 = 1;
        if (i == 20304) {
            if (this.f17349b == null) {
                ze2 ze2Var = ze2.f20459a;
                Context applicationContext = this.f17348a.getApplicationContext();
                applicationContext.getClass();
                synchronized (ze2Var) {
                    ye2VarM11969b = ze2.m11969b(applicationContext);
                    if (ye2VarM11969b == null) {
                        ye2VarM11969b = null;
                    } else {
                        ze2.f20460b = true;
                    }
                }
                if (ye2VarM11969b != null) {
                    this.f17351d = ye2VarM11969b.f19631a;
                    this.f17352e = ye2VarM11969b.f19632b;
                    this.f17358z = ye2VarM11969b.f19633c;
                }
            }
            qp3.Companion.getClass();
            if (i2 == -1) {
                qp3Var = qp3.f14305a;
            } else {
                qp3Var = i2 == 0 ? qp3.f14306b : qp3.f14307c;
            }
            int iOrdinal = qp3Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    m10534c(null);
                    return true;
                }
                if (iOrdinal != 2) {
                    C0522cg.m1945e();
                    return false;
                }
                m10533b("unknown_result", "The picker ended with result code " + i2 + ".");
                return true;
            }
            m10532a(true);
            Activity activity = this.f17348a;
            int i4 = this.f17352e;
            String str = this.f17351d;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            HashMap map = this.f17358z;
            kj0 kj0Var = in0.f7320a;
            ym4.m11704s(u30.m10266a(cj0.f2297b), null, new pz0(intent, this, map, activity, i4, str2, null), 3);
            return true;
        }
        if (i == 20305) {
            Uri data = intent != null ? intent.getData() : null;
            pp3 pp3Var = qp3.Companion;
            boolean z = data != null;
            pp3Var.getClass();
            if (i2 == -1 && z) {
                qp3Var2 = qp3.f14305a;
            } else {
                qp3Var2 = i2 == 0 ? qp3.f14306b : qp3.f14307c;
            }
            int iOrdinal2 = qp3Var2.ordinal();
            if (iOrdinal2 == 0) {
                data.getClass();
                m10532a(true);
                kj0 kj0Var2 = in0.f7320a;
                ym4.m11704s(u30.m10266a(cj0.f2297b), null, new eg0(this, data, continuation, i3), 3);
                return true;
            }
            if (iOrdinal2 == 1) {
                m10534c(null);
                return true;
            }
            if (iOrdinal2 != 2) {
                C0522cg.m1945e();
                return false;
            }
            m10533b("unknown_result", "The save dialog ended without a location, with result code " + i2 + ".");
            return true;
        }
        return false;
    }
}
