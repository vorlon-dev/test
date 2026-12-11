package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.zen.music.zenmusic.ZenWallPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.videoplayer.VideoPlayerPlugin;
import io.ktor.client.engine.okhttp.OkHttpEngineKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.websocket.WebSocketExtensionFactory;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Unit;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.p011ws.RealWebSocket;
import okhttp3.internal.platform.Platform;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class is0 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7502a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7503b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7504c;

    public /* synthetic */ is0(String str, iu3 iu3Var) {
        this.f7502a = 9;
        this.f7504c = str;
        this.f7503b = iu3Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        long jM8480a;
        Http2Stream[] http2StreamArr;
        String[] strArrNames;
        int i = 0;
        switch (this.f7502a) {
            case 0:
                js0 js0Var = (js0) this.f7503b;
                String str = (String) this.f7504c;
                Enum[] enumArr = (Enum[]) js0Var.f8661b;
                fs0 fs0Var = new fs0(str, enumArr.length);
                for (Enum r0 : enumArr) {
                    fs0Var.m11591j(r0.name(), false);
                }
                return fs0Var;
            case 1:
                Http2Connection http2Connection = (Http2Connection) this.f7503b;
                Http2Stream http2Stream = (Http2Stream) this.f7504c;
                try {
                    http2Connection.f12533a.mo8389c(http2Stream);
                    break;
                } catch (IOException e) {
                    Platform.Companion.getClass();
                    Platform.f12639a.mo8498j("Http2Connection.Listener failure for " + http2Connection.f12535c, e, 4);
                    try {
                        http2Stream.m8463c(ErrorCode.PROTOCOL_ERROR, e);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return Unit.INSTANCE;
            case 2:
                Http2Connection.ReaderRunnable readerRunnable = (Http2Connection.ReaderRunnable) this.f7503b;
                Settings settings = (Settings) this.f7504c;
                bm3 bm3Var = new bm3();
                Http2Connection http2Connection2 = Http2Connection.this;
                synchronized (http2Connection2.f12530M) {
                    synchronized (http2Connection2) {
                        try {
                            Settings settings2 = http2Connection2.f12525H;
                            Settings settings3 = new Settings();
                            settings2.getClass();
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (((1 << i2) & settings2.f12612a) != 0) {
                                    settings3.m8481b(i2, settings2.f12613b[i2]);
                                }
                            }
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (((1 << i3) & settings.f12612a) != 0) {
                                    settings3.m8481b(i3, settings.f12613b[i3]);
                                }
                            }
                            bm3Var.f1638a = settings3;
                            jM8480a = ((long) settings3.m8480a()) - ((long) settings2.m8480a());
                            http2StreamArr = (jM8480a == 0 || http2Connection2.f12534b.isEmpty()) ? null : (Http2Stream[]) http2Connection2.f12534b.values().toArray(new Http2Stream[0]);
                            Settings settings4 = (Settings) bm3Var.f1638a;
                            settings4.getClass();
                            http2Connection2.f12525H = settings4;
                            TaskQueue.m8309c(http2Connection2.f12542y, http2Connection2.f12535c + " onSettings", 0L, new is0(3, http2Connection2, bm3Var), 6);
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        http2Connection2.f12530M.m8475b((Settings) bm3Var.f1638a);
                    } catch (IOException e2) {
                        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                        http2Connection2.m8447b(errorCode, errorCode, e2);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    break;
                }
                if (http2StreamArr != null) {
                    int length = http2StreamArr.length;
                    while (i < length) {
                        Http2Stream http2Stream2 = http2StreamArr[i];
                        synchronized (http2Stream2) {
                            http2Stream2.f12580e += jM8480a;
                            if (jM8480a > 0) {
                                http2Stream2.notifyAll();
                            }
                            Unit unit3 = Unit.INSTANCE;
                        }
                        i++;
                    }
                }
                return Unit.INSTANCE;
            case 3:
                Http2Connection http2Connection3 = (Http2Connection) this.f7503b;
                http2Connection3.f12533a.mo8388a(http2Connection3, (Settings) ((bm3) this.f7504c).f1638a);
                return Unit.INSTANCE;
            case 4:
                ww3 ww3Var = (ww3) this.f7503b;
                f22 f22Var = (f22) this.f7504c;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                k22 k22Var = f22Var.f4744a;
                dc0.m2995k0(f22Var, ww3Var);
                int iMo352d = ww3Var.mo352d();
                for (int i4 = 0; i4 < iMo352d; i4++) {
                    List listMo354f = ww3Var.mo354f(i4);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listMo354f) {
                        if (obj instanceof e32) {
                            arrayList.add(obj);
                        }
                    }
                    e32 e32Var = (e32) h10.m4379U0(arrayList);
                    if (e32Var != null && (strArrNames = e32Var.names()) != null) {
                        for (String str2 : strArrNames) {
                            String str3 = nz1.m7903b(ww3Var.getKind(), bx3.f1837o) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str2)) {
                                throw new x22("The suggested name '" + str2 + "' for " + str3 + ' ' + ww3Var.mo353e(i4) + " is already one of the names for " + str3 + ' ' + ww3Var.mo353e(((Number) jh2.m6504J(linkedHashMap, str2)).intValue()) + " in " + ww3Var);
                            }
                            linkedHashMap.put(str2, Integer.valueOf(i4));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? nr0.f11321a : linkedHashMap;
            case 5:
                return OkHttpEngineKt.convertToOkHttpBody$lambda$4((fa0) this.f7503b, (OutgoingContent) this.f7504c);
            case 6:
                return lh0.m7235r((Context) this.f7503b, ((ve3) this.f7504c).f17629a.concat(".preferences_pb"));
            case 7:
                bm3 bm3Var2 = (bm3) this.f7503b;
                bm3 bm3Var3 = (bm3) this.f7504c;
                RealWebSocket.Companion companion = RealWebSocket.Companion;
                _UtilCommonKt.m8257b((Closeable) bm3Var2.f1638a);
                RealWebSocket.Streams streams = (RealWebSocket.Streams) bm3Var3.f1638a;
                if (streams != null) {
                    _UtilCommonKt.m8257b(streams);
                }
                return Unit.INSTANCE;
            case 8:
                rm3 rm3Var = (rm3) this.f7503b;
                CharSequence charSequence = (CharSequence) this.f7504c;
                charSequence.getClass();
                Matcher matcher = rm3Var.f14892a.matcher(charSequence);
                matcher.getClass();
                return vx5.m10762a(matcher, 0, charSequence);
            case 9:
                return t93.m9969d((String) this.f7504c, ae3.f239p, new ww3[0], new hu3((iu3) this.f7503b, i));
            case 10:
                SharedPreferences sharedPreferences = ((Context) this.f7503b).getSharedPreferences((String) this.f7504c, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
            case 11:
                return Url.encodedPath_delegate$lambda$3((List) this.f7503b, (Url) this.f7504c);
            case 12:
                return VideoPlayerPlugin.registerPlayerInstance$lambda$0((BinaryMessenger) this.f7503b, (String) this.f7504c);
            case 13:
                return ((WebSocketExtensionFactory) this.f7503b).install((n91) this.f7504c);
            case 14:
                return ZenWallPlugin.register$lambda$0$0$1((MethodChannel.Result) this.f7503b, (String) this.f7504c);
            default:
                return ZenWallPlugin.register$lambda$0$0$3((MethodChannel.Result) this.f7503b, (Exception) this.f7504c);
        }
    }

    public /* synthetic */ is0(int i, Object obj, Object obj2) {
        this.f7502a = i;
        this.f7503b = obj;
        this.f7504c = obj2;
    }
}
