package p000;

import android.app.Activity;
import android.content.Context;
import com.google.firebase.firestore.RealtimePipeline;
import com.google.firebase.firestore.pipeline.DocumentsSource;
import com.zen.music.zenmusic.ZenWallPlugin;
import com.zen.music.zenmusic.liquid.LiquidGlassBackdropView;
import io.flutter.embedding.android.KeyboardMap;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin;
import io.ktor.http.cio.CIOHeaders;
import io.ktor.http.content.MultipartJvmKt;
import io.ktor.http.content.PartData;
import io.ktor.http.parsing.ParserDslKt;
import io.ktor.util.cio.FileChannelsKt;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.UUID;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Unit;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.p011ws.RealWebSocket;
import okhttp3.internal.p011ws.WebSocketWriter;

/* JADX INFO: renamed from: le */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2465le implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9843a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9844b;

    public /* synthetic */ C2465le(Object obj, int i) {
        this.f9843a = i;
        this.f9844b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:231:0x02ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x02e8 A[SYNTHETIC] */
    @Override // p000.l91
    public final Object invoke() throws Throwable {
        int iM7987h1;
        u32 u32Var;
        Throwable th;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        ll3 ll3Var;
        Throwable th5;
        c93 c93Var;
        int i = this.f9843a;
        boolean z = false;
        Object obj = this.f9844b;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return new C0455b1(objArr);
            case 1:
                return CIOHeaders.names_delegate$lambda$1((CIOHeaders) obj);
            case 2:
                return DocumentsSource.docKeySet_delegate$lambda$1((DocumentsSource) obj);
            case 3:
                return FileChannelsKt.readChannel$lambda$2((bb4) obj);
            case 4:
                ((h21) obj).f6297a.await();
                return Unit.INSTANCE;
            case 5:
                try {
                    return (List) ((l91) obj).invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return mr0.f10746a;
                }
            case 6:
                Http2Connection http2Connection = (Http2Connection) obj;
                Http2Connection.Companion companion = Http2Connection.Companion;
                http2Connection.getClass();
                try {
                    http2Connection.f12530M.m8472L(2, 0, false);
                    break;
                } catch (IOException e) {
                    ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                    http2Connection.m8447b(errorCode, errorCode, e);
                }
                return Unit.INSTANCE;
            case 7:
                return ((km4) obj).f9347a.findJavaDeclaration();
            case 8:
                return LegacySharedPreferencesPlugin.preferences_delegate$lambda$0((LegacySharedPreferencesPlugin) obj);
            case 9:
                return LiquidGlassBackdropView.themeListener$lambda$0((LiquidGlassBackdropView) obj);
            case 10:
                ((on0) obj).dispose();
                return Unit.INSTANCE;
            case 11:
                return MultipartJvmKt._get_streamProvider_$lambda$0((PartData.FileItem) obj);
            case 12:
                return ParserDslKt.maybe$lambda$0((n91) obj);
            case 13:
                be3 be3Var = (be3) obj;
                yw3 yw3VarM9969d = t93.m9969d("kotlinx.serialization.Polymorphic", ae3.f238o, new ww3[0], new C2771s(be3Var, 27));
                d42 d42Var = be3Var.f1486a;
                d42Var.getClass();
                return new r80(yw3VarM9969d, d42Var);
            case 14:
                File file = (File) ((is0) obj).invoke();
                String name = file.getName();
                name.getClass();
                if (!o74.m7969B1('.', name, "").equals("preferences_pb")) {
                    a73.m201l(file, " does not match required extension for Preferences file: preferences_pb", "File extension for file: ");
                    return null;
                }
                File absoluteFile = file.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            case 15:
                ((kq4) obj).getClass();
                UUID uuidRandomUUID = UUID.randomUUID();
                uuidRandomUUID.getClass();
                String string = uuidRandomUUID.toString();
                string.getClass();
                return string;
            case 16:
                RealWebSocket.Companion companion2 = RealWebSocket.Companion;
                ((RealWebSocket) obj).cancel();
                return Unit.INSTANCE;
            case 17:
                RealWebSocket.Companion companion3 = RealWebSocket.Companion;
                _UtilCommonKt.m8257b((WebSocketWriter) obj);
                return Unit.INSTANCE;
            case 18:
                return RealtimePipeline.rewrittenStages_delegate$lambda$5((RealtimePipeline) obj);
            case 19:
                wo3 wo3Var = (wo3) obj;
                ClassLoader classLoader = wo3Var.f18484b;
                mz0 mz0Var = wo3Var.f18485c;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList<URL> list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (URL url : list) {
                    url.getClass();
                    c93 c93Var2 = !nz1.m7903b(url.getProtocol(), Constants.FILE) ? null : new c93(mz0Var, ca3.m1891b(da3.Companion, new File(url.toURI())));
                    if (c93Var2 != null) {
                        arrayList.add(c93Var2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList<URL> list2 = Collections.list(resources2);
                list2.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (URL url2 : list2) {
                    url2.getClass();
                    String string2 = url2.toString();
                    string2.getClass();
                    if (v74.m10604R0(string2, "jar:file:", z) && (iM7987h1 = o74.m7987h1(6, string2, "!")) != -1) {
                        da3 da3VarM1891b = ca3.m1891b(da3.Companion, new File(URI.create(string2.substring(4, iM7987h1))));
                        u32 u32VarMo3271T = mz0Var.mo3271T(da3VarM1891b);
                        try {
                            long size = u32VarMo3271T.size();
                            long j = size - 22;
                            long j2 = 0;
                            if (j < 0) {
                                throw new IOException("not a zip: size=" + u32VarMo3271T.size());
                            }
                            long jMax = Math.max(size - 65558, 0L);
                            while (true) {
                                ll3 ll3Var2 = new ll3(u32VarMo3271T.m10314b(j));
                                try {
                                    if (ll3Var2.m7266i() == 101010256) {
                                        int iM7268p = ll3Var2.m7268p() & 65535;
                                        int iM7268p2 = ll3Var2.m7268p() & 65535;
                                        long j3 = j2;
                                        long jM7268p = ll3Var2.m7268p() & 65535;
                                        if (jM7268p == (ll3Var2.m7268p() & 65535) && iM7268p == 0 && iM7268p2 == 0) {
                                            ll3Var2.skip(4L);
                                            long jM7266i = ((long) ll3Var2.m7266i()) & KeyboardMap.kValueMask;
                                            int iM7268p3 = ll3Var2.m7268p() & 65535;
                                            ks0 ks0Var = new ks0(jM7268p, jM7266i, iM7268p3);
                                            ll3Var2.m7269z(iM7268p3);
                                            ll3Var2.close();
                                            long j4 = j - 20;
                                            if (j4 > j3) {
                                                try {
                                                    ll3 ll3Var3 = new ll3(u32VarMo3271T.m10314b(j4));
                                                    try {
                                                        if (ll3Var3.m7266i() == 117853008) {
                                                            int iM7266i = ll3Var3.m7266i();
                                                            long jM7267o = ll3Var3.m7267o();
                                                            if (ll3Var3.m7266i() != 1 || iM7266i != 0) {
                                                                throw new IOException("unsupported zip: spanned");
                                                            }
                                                            ll3 ll3Var4 = new ll3(u32VarMo3271T.m10314b(jM7267o));
                                                            try {
                                                                int iM7266i2 = ll3Var4.m7266i();
                                                                if (iM7266i2 != 101075792) {
                                                                    throw new IOException("bad zip: expected " + jd1.m6407H(101075792) + " but was " + jd1.m6407H(iM7266i2));
                                                                }
                                                                ll3Var4.skip(12L);
                                                                int iM7266i3 = ll3Var4.m7266i();
                                                                int iM7266i4 = ll3Var4.m7266i();
                                                                long jM7267o2 = ll3Var4.m7267o();
                                                                if (jM7267o2 != ll3Var4.m7267o() || iM7266i3 != 0 || iM7266i4 != 0) {
                                                                    throw new IOException("unsupported zip: spanned");
                                                                }
                                                                ll3Var4.skip(8L);
                                                                ks0 ks0Var2 = new ks0(jM7267o2, ll3Var4.m7267o(), iM7268p3);
                                                                try {
                                                                    Unit unit = Unit.INSTANCE;
                                                                    try {
                                                                        ll3Var4.close();
                                                                        th4 = null;
                                                                    } catch (Throwable th6) {
                                                                        th4 = th6;
                                                                    }
                                                                    ks0Var = ks0Var2;
                                                                } catch (Throwable th7) {
                                                                    th3 = th7;
                                                                    ks0Var = ks0Var2;
                                                                    try {
                                                                        ll3Var4.close();
                                                                        Unit unit2 = Unit.INSTANCE;
                                                                    } catch (Throwable th8) {
                                                                        dc0.m2966G(th3, th8);
                                                                    }
                                                                    th4 = th3;
                                                                }
                                                                if (th4 != null) {
                                                                    throw th4;
                                                                }
                                                            } catch (Throwable th9) {
                                                                th3 = th9;
                                                            }
                                                        }
                                                        Unit unit3 = Unit.INSTANCE;
                                                        try {
                                                            ll3Var3.close();
                                                            th2 = null;
                                                        } catch (Throwable th10) {
                                                            th2 = th10;
                                                        }
                                                    } catch (Throwable th11) {
                                                        try {
                                                            ll3Var3.close();
                                                            Unit unit4 = Unit.INSTANCE;
                                                        } catch (Throwable th12) {
                                                            dc0.m2966G(th11, th12);
                                                        }
                                                        th2 = th11;
                                                    }
                                                    if (th2 != null) {
                                                        throw th2;
                                                    }
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    u32Var = u32VarMo3271T;
                                                }
                                            }
                                            ks0 ks0Var3 = ks0Var;
                                            ArrayList arrayList3 = new ArrayList();
                                            ll3 ll3Var5 = new ll3(u32VarMo3271T.m10314b(ks0Var3.f9428b));
                                            try {
                                                long j5 = ks0Var3.f9427a;
                                                long j6 = j3;
                                                while (j6 < j5) {
                                                    c15 c15VarM6415W = jd1.m6415W(ll3Var5);
                                                    u32Var = u32VarMo3271T;
                                                    ll3Var = ll3Var5;
                                                    try {
                                                        if (c15VarM6415W.f1961h >= ks0Var3.f9428b) {
                                                            throw new IOException("bad zip: local file header offset >= central directory offset");
                                                        }
                                                        if (wo3.m11050W(c15VarM6415W)) {
                                                            arrayList3.add(c15VarM6415W);
                                                        }
                                                        j6++;
                                                        u32VarMo3271T = u32Var;
                                                        ll3Var5 = ll3Var;
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                        Throwable th15 = th;
                                                        try {
                                                            ll3Var.close();
                                                            Unit unit5 = Unit.INSTANCE;
                                                        } catch (Throwable th16) {
                                                            dc0.m2966G(th15, th16);
                                                        }
                                                        th5 = th15;
                                                        if (th5 == null) {
                                                            throw th5;
                                                        }
                                                        try {
                                                            e15 e15Var = new e15(da3VarM1891b, mz0Var, jd1.m6424d(arrayList3));
                                                            try {
                                                                u32Var.close();
                                                                Unit unit6 = Unit.INSTANCE;
                                                                break;
                                                            } catch (Throwable unused2) {
                                                            }
                                                            c93Var = new c93(e15Var, wo3.f18483e);
                                                            if (c93Var != null) {
                                                                arrayList2.add(c93Var);
                                                            }
                                                            z = false;
                                                        } catch (Throwable th17) {
                                                            th = th17;
                                                        }
                                                    }
                                                    break;
                                                }
                                                u32Var = u32VarMo3271T;
                                                ll3 ll3Var6 = ll3Var5;
                                                Unit unit7 = Unit.INSTANCE;
                                                try {
                                                    ll3Var6.close();
                                                    th5 = null;
                                                } catch (Throwable th18) {
                                                    th5 = th18;
                                                }
                                            } catch (Throwable th19) {
                                                th = th19;
                                                u32Var = u32VarMo3271T;
                                                ll3Var = ll3Var5;
                                            }
                                            if (th5 == null) {
                                                throw th5;
                                            }
                                            e15 e15Var2 = new e15(da3VarM1891b, mz0Var, jd1.m6424d(arrayList3));
                                            u32Var.close();
                                            Unit unit8 = Unit.INSTANCE;
                                            c93Var = new c93(e15Var2, wo3.f18483e);
                                            break;
                                        } else {
                                            try {
                                                throw new IOException("unsupported zip: spanned");
                                            } catch (Throwable th20) {
                                                th = th20;
                                            }
                                        }
                                    } else {
                                        u32 u32Var2 = u32VarMo3271T;
                                        long j7 = j2;
                                        ll3Var2.close();
                                        j--;
                                        if (j < jMax) {
                                            throw new IOException("not a zip: end of central directory signature not found");
                                        }
                                        u32VarMo3271T = u32Var2;
                                        j2 = j7;
                                    }
                                } catch (Throwable th21) {
                                    th = th21;
                                }
                                ll3Var2.close();
                                throw th;
                            }
                        } catch (Throwable th22) {
                            th = th22;
                            u32Var = u32VarMo3271T;
                        }
                        th = th;
                        if (u32Var == null) {
                            throw th;
                        }
                        try {
                            u32Var.close();
                            Unit unit9 = Unit.INSTANCE;
                            throw th;
                        } catch (Throwable th23) {
                            dc0.m2966G(th, th23);
                            throw th;
                        }
                    }
                    c93Var = null;
                    if (c93Var != null) {
                        arrayList2.add(c93Var);
                    }
                    z = false;
                }
                return h10.m4372N0(arrayList2, arrayList);
            case 20:
                return gk5.m4215p((ts4) obj);
            case 21:
                pt3 pt3Var = (pt3) obj;
                pt3Var.getLifecycle().mo4828a(new wl3(pt3Var));
                return Unit.INSTANCE;
            case 22:
                return obj;
            case 23:
                yw3 yw3Var = (yw3) obj;
                return Integer.valueOf(AbstractC2606oe.m8053H(yw3Var, yw3Var.f20092k));
            case 24:
                return ((s42) ((ArrayList) obj).get(0)).mo7534b();
            case 25:
                kz0 kz0Var = (kz0) obj;
                Context context = (Activity) kz0Var.f9545b;
                if (context == null) {
                    context = (Context) kz0Var.f9544a;
                }
                return ba0.m1374m(context.getPackageName(), ".flutter.share_provider");
            default:
                return ZenWallPlugin.register$lambda$0$0$2((MethodChannel.Result) obj);
        }
    }
}
