package io.flutter.plugins.urllauncher;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.urllauncher.UrlLauncherApi;
import java.util.List;
import java.util.Map;
import p000.bb4;
import p000.ep3;
import p000.jd1;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface UrlLauncherApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    boolean canLaunchUrl(String str);

    void closeWebView();

    boolean launchUrl(String str, Map<String, String> map, boolean z);

    boolean openUrlInApp(String str, boolean z, WebViewOptions webViewOptions, BrowserOptions browserOptions);

    boolean supportsCustomTabs();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new ep3(28));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, UrlLauncherApi urlLauncherApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, urlLauncherApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(UrlLauncherApi urlLauncherApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            try {
                listWrapError = jd1.m6413S(Boolean.valueOf(urlLauncherApi.canLaunchUrl((String) obj2)));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(UrlLauncherApi urlLauncherApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            String str = (String) obj2;
            Object obj3 = list.get(1);
            obj3.getClass();
            Map<String, String> map = (Map) obj3;
            Object obj4 = list.get(2);
            obj4.getClass();
            try {
                listWrapError = jd1.m6413S(Boolean.valueOf(urlLauncherApi.launchUrl(str, map, ((Boolean) obj4).booleanValue())));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(UrlLauncherApi urlLauncherApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            String str = (String) obj2;
            Object obj3 = list.get(1);
            obj3.getClass();
            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(2);
            obj4.getClass();
            WebViewOptions webViewOptions = (WebViewOptions) obj4;
            Object obj5 = list.get(3);
            obj5.getClass();
            try {
                listWrapError = jd1.m6413S(Boolean.valueOf(urlLauncherApi.openUrlInApp(str, zBooleanValue, webViewOptions, (BrowserOptions) obj5)));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(UrlLauncherApi urlLauncherApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            try {
                listWrapError = jd1.m6413S(Boolean.valueOf(urlLauncherApi.supportsCustomTabs()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(UrlLauncherApi urlLauncherApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            try {
                urlLauncherApi.closeWebView();
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final UrlLauncherApi urlLauncherApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.canLaunchUrl".concat(strConcat), getCodec());
            if (urlLauncherApi != null) {
                final int i = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: kp4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        UrlLauncherApi urlLauncherApi2 = urlLauncherApi;
                        switch (i2) {
                            case 0:
                                UrlLauncherApi.Companion.setUp$lambda$0$0(urlLauncherApi2, obj, reply);
                                break;
                            case 1:
                                UrlLauncherApi.Companion.setUp$lambda$1$0(urlLauncherApi2, obj, reply);
                                break;
                            case 2:
                                UrlLauncherApi.Companion.setUp$lambda$2$0(urlLauncherApi2, obj, reply);
                                break;
                            case 3:
                                UrlLauncherApi.Companion.setUp$lambda$3$0(urlLauncherApi2, obj, reply);
                                break;
                            default:
                                UrlLauncherApi.Companion.setUp$lambda$4$0(urlLauncherApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.launchUrl".concat(strConcat), getCodec());
            if (urlLauncherApi != null) {
                final int i2 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: kp4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        UrlLauncherApi urlLauncherApi2 = urlLauncherApi;
                        switch (i3) {
                            case 0:
                                UrlLauncherApi.Companion.setUp$lambda$0$0(urlLauncherApi2, obj, reply);
                                break;
                            case 1:
                                UrlLauncherApi.Companion.setUp$lambda$1$0(urlLauncherApi2, obj, reply);
                                break;
                            case 2:
                                UrlLauncherApi.Companion.setUp$lambda$2$0(urlLauncherApi2, obj, reply);
                                break;
                            case 3:
                                UrlLauncherApi.Companion.setUp$lambda$3$0(urlLauncherApi2, obj, reply);
                                break;
                            default:
                                UrlLauncherApi.Companion.setUp$lambda$4$0(urlLauncherApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.openUrlInApp".concat(strConcat), getCodec());
            if (urlLauncherApi != null) {
                final int i3 = 2;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: kp4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        UrlLauncherApi urlLauncherApi2 = urlLauncherApi;
                        switch (i4) {
                            case 0:
                                UrlLauncherApi.Companion.setUp$lambda$0$0(urlLauncherApi2, obj, reply);
                                break;
                            case 1:
                                UrlLauncherApi.Companion.setUp$lambda$1$0(urlLauncherApi2, obj, reply);
                                break;
                            case 2:
                                UrlLauncherApi.Companion.setUp$lambda$2$0(urlLauncherApi2, obj, reply);
                                break;
                            case 3:
                                UrlLauncherApi.Companion.setUp$lambda$3$0(urlLauncherApi2, obj, reply);
                                break;
                            default:
                                UrlLauncherApi.Companion.setUp$lambda$4$0(urlLauncherApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.supportsCustomTabs".concat(strConcat), getCodec());
            if (urlLauncherApi != null) {
                final int i4 = 3;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: kp4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i5 = i4;
                        UrlLauncherApi urlLauncherApi2 = urlLauncherApi;
                        switch (i5) {
                            case 0:
                                UrlLauncherApi.Companion.setUp$lambda$0$0(urlLauncherApi2, obj, reply);
                                break;
                            case 1:
                                UrlLauncherApi.Companion.setUp$lambda$1$0(urlLauncherApi2, obj, reply);
                                break;
                            case 2:
                                UrlLauncherApi.Companion.setUp$lambda$2$0(urlLauncherApi2, obj, reply);
                                break;
                            case 3:
                                UrlLauncherApi.Companion.setUp$lambda$3$0(urlLauncherApi2, obj, reply);
                                break;
                            default:
                                UrlLauncherApi.Companion.setUp$lambda$4$0(urlLauncherApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.closeWebView".concat(strConcat), getCodec());
            if (urlLauncherApi == null) {
                basicMessageChannel5.setMessageHandler(null);
            } else {
                final int i5 = 4;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: kp4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i6 = i5;
                        UrlLauncherApi urlLauncherApi2 = urlLauncherApi;
                        switch (i6) {
                            case 0:
                                UrlLauncherApi.Companion.setUp$lambda$0$0(urlLauncherApi2, obj, reply);
                                break;
                            case 1:
                                UrlLauncherApi.Companion.setUp$lambda$1$0(urlLauncherApi2, obj, reply);
                                break;
                            case 2:
                                UrlLauncherApi.Companion.setUp$lambda$2$0(urlLauncherApi2, obj, reply);
                                break;
                            case 3:
                                UrlLauncherApi.Companion.setUp$lambda$3$0(urlLauncherApi2, obj, reply);
                                break;
                            default:
                                UrlLauncherApi.Companion.setUp$lambda$4$0(urlLauncherApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, UrlLauncherApi urlLauncherApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, urlLauncherApi, null, 4, null);
        }
    }
}
