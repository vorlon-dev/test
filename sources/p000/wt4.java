package p000;

import android.app.Activity;
import android.util.Log;
import android.view.Window;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wt4 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ wt4 f18547a = new wt4();

    /* JADX INFO: renamed from: b */
    public static final bb4 f18548b = new bb4(new lr4(1));

    /* JADX INFO: renamed from: a */
    public static void m11092a(wt4 wt4Var, BinaryMessenger binaryMessenger, final zt4 zt4Var) {
        wt4Var.getClass();
        String strConcat = "".length() > 0 ? ".".concat("") : "";
        String strConcat2 = "dev.flutter.pigeon.wakelock_plus_platform_interface.WakelockPlusApi.toggle".concat(strConcat);
        bb4 bb4Var = f18548b;
        BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, strConcat2, (MessageCodec) bb4Var.getValue());
        if (zt4Var != null) {
            final int i = 0;
            basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: vt4
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    List listM4763p0;
                    Window window;
                    List listM4763p1;
                    int i2 = i;
                    xt4 xt4Var = zt4Var;
                    switch (i2) {
                        case 0:
                            reply.getClass();
                            obj.getClass();
                            Object obj2 = ((List) obj).get(0);
                            obj2.getClass();
                            of4 of4Var = (of4) obj2;
                            try {
                                zt4 zt4Var2 = (zt4) xt4Var;
                                zt4Var2.getClass();
                                l50 l50Var = zt4Var2.f20744a;
                                l50Var.getClass();
                                Boolean bool = of4Var.f11792a;
                                bool.getClass();
                                l50Var.f9678b = bool.booleanValue();
                                Activity activity = (Activity) l50Var.f9679c;
                                if (activity != null && (window = activity.getWindow()) != null) {
                                    if (l50Var.f9678b) {
                                        window.addFlags(128);
                                    } else {
                                        window.clearFlags(128);
                                    }
                                }
                                listM4763p0 = jd1.m6413S(null);
                            } catch (Throwable th) {
                                listM4763p0 = i10.m4763p0(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
                            }
                            reply.reply(listM4763p0);
                            break;
                        default:
                            reply.getClass();
                            try {
                                l50 l50Var2 = ((zt4) xt4Var).f20744a;
                                l50Var2.getClass();
                                listM4763p1 = jd1.m6413S(new i02(Boolean.valueOf(l50Var2.f9678b)));
                            } catch (Throwable th2) {
                                listM4763p1 = i10.m4763p0(th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
                            }
                            reply.reply(listM4763p1);
                            break;
                    }
                }
            });
        } else {
            basicMessageChannel.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.wakelock_plus_platform_interface.WakelockPlusApi.isEnabled".concat(strConcat), (MessageCodec) bb4Var.getValue());
        if (zt4Var == null) {
            basicMessageChannel2.setMessageHandler(null);
        } else {
            final int i2 = 1;
            basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: vt4
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    List listM4763p0;
                    Window window;
                    List listM4763p1;
                    int i3 = i2;
                    xt4 xt4Var = zt4Var;
                    switch (i3) {
                        case 0:
                            reply.getClass();
                            obj.getClass();
                            Object obj2 = ((List) obj).get(0);
                            obj2.getClass();
                            of4 of4Var = (of4) obj2;
                            try {
                                zt4 zt4Var2 = (zt4) xt4Var;
                                zt4Var2.getClass();
                                l50 l50Var = zt4Var2.f20744a;
                                l50Var.getClass();
                                Boolean bool = of4Var.f11792a;
                                bool.getClass();
                                l50Var.f9678b = bool.booleanValue();
                                Activity activity = (Activity) l50Var.f9679c;
                                if (activity != null && (window = activity.getWindow()) != null) {
                                    if (l50Var.f9678b) {
                                        window.addFlags(128);
                                    } else {
                                        window.clearFlags(128);
                                    }
                                }
                                listM4763p0 = jd1.m6413S(null);
                            } catch (Throwable th) {
                                listM4763p0 = i10.m4763p0(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
                            }
                            reply.reply(listM4763p0);
                            break;
                        default:
                            reply.getClass();
                            try {
                                l50 l50Var2 = ((zt4) xt4Var).f20744a;
                                l50Var2.getClass();
                                listM4763p1 = jd1.m6413S(new i02(Boolean.valueOf(l50Var2.f9678b)));
                            } catch (Throwable th2) {
                                listM4763p1 = i10.m4763p0(th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
                            }
                            reply.reply(listM4763p1);
                            break;
                    }
                }
            });
        }
    }
}
