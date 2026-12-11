package io.flutter.plugins.videoplayer;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.videoplayer.AndroidVideoPlayerApi;
import java.util.List;
import p000.C2686q2;
import p000.bb4;
import p000.jd1;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface AndroidVideoPlayerApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    long createForPlatformView(CreationOptions creationOptions);

    TexturePlayerIds createForTextureView(CreationOptions creationOptions);

    void dispose(long j);

    String getLookupKeyForAsset(String str, String str2);

    void initialize();

    void setMixWithOthers(boolean z);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new C2686q2(5));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, AndroidVideoPlayerApi androidVideoPlayerApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, androidVideoPlayerApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            try {
                androidVideoPlayerApi.initialize();
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            try {
                listWrapError = jd1.m6413S(Long.valueOf(androidVideoPlayerApi.createForPlatformView((CreationOptions) obj2)));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            try {
                listWrapError = jd1.m6413S(androidVideoPlayerApi.createForTextureView((CreationOptions) obj2));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            try {
                androidVideoPlayerApi.dispose(((Long) obj2).longValue());
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            try {
                androidVideoPlayerApi.setMixWithOthers(((Boolean) obj2).booleanValue());
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            try {
                listWrapError = jd1.m6413S(androidVideoPlayerApi.getLookupKeyForAsset((String) obj2, (String) list.get(1)));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final AndroidVideoPlayerApi androidVideoPlayerApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.initialize".concat(strConcat), getCodec());
            if (androidVideoPlayerApi != null) {
                final int i = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: y8
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        AndroidVideoPlayerApi androidVideoPlayerApi2 = androidVideoPlayerApi;
                        switch (i2) {
                            case 0:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$0$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 1:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$1$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 2:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$2$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 3:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$3$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 4:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$4$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            default:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$5$0(androidVideoPlayerApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForPlatformView".concat(strConcat), getCodec());
            if (androidVideoPlayerApi != null) {
                final int i2 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: y8
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        AndroidVideoPlayerApi androidVideoPlayerApi2 = androidVideoPlayerApi;
                        switch (i3) {
                            case 0:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$0$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 1:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$1$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 2:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$2$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 3:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$3$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 4:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$4$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            default:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$5$0(androidVideoPlayerApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForTextureView".concat(strConcat), getCodec());
            if (androidVideoPlayerApi != null) {
                final int i3 = 2;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: y8
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        AndroidVideoPlayerApi androidVideoPlayerApi2 = androidVideoPlayerApi;
                        switch (i4) {
                            case 0:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$0$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 1:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$1$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 2:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$2$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 3:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$3$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 4:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$4$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            default:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$5$0(androidVideoPlayerApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.dispose".concat(strConcat), getCodec());
            if (androidVideoPlayerApi != null) {
                final int i4 = 3;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: y8
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i5 = i4;
                        AndroidVideoPlayerApi androidVideoPlayerApi2 = androidVideoPlayerApi;
                        switch (i5) {
                            case 0:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$0$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 1:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$1$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 2:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$2$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 3:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$3$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 4:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$4$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            default:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$5$0(androidVideoPlayerApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.setMixWithOthers".concat(strConcat), getCodec());
            if (androidVideoPlayerApi != null) {
                final int i5 = 4;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: y8
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i6 = i5;
                        AndroidVideoPlayerApi androidVideoPlayerApi2 = androidVideoPlayerApi;
                        switch (i6) {
                            case 0:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$0$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 1:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$1$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 2:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$2$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 3:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$3$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 4:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$4$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            default:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$5$0(androidVideoPlayerApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.getLookupKeyForAsset".concat(strConcat), getCodec());
            if (androidVideoPlayerApi == null) {
                basicMessageChannel6.setMessageHandler(null);
            } else {
                final int i6 = 5;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: y8
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i7 = i6;
                        AndroidVideoPlayerApi androidVideoPlayerApi2 = androidVideoPlayerApi;
                        switch (i7) {
                            case 0:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$0$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 1:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$1$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 2:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$2$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 3:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$3$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            case 4:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$4$0(androidVideoPlayerApi2, obj, reply);
                                break;
                            default:
                                AndroidVideoPlayerApi.Companion.setUp$lambda$5$0(androidVideoPlayerApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, AndroidVideoPlayerApi androidVideoPlayerApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, androidVideoPlayerApi, null, 4, null);
        }
    }
}
