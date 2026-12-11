package io.flutter.plugins.videoplayer;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.videoplayer.VideoPlayerInstanceApi;
import java.util.List;
import p000.bb4;
import p000.jd1;
import p000.lr4;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface VideoPlayerInstanceApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    void enableAutoVideoQuality();

    NativeAudioTrackData getAudioTracks();

    long getBufferedPosition();

    long getCurrentPosition();

    NativeVideoTrackData getVideoTracks();

    void pause();

    void play();

    void seekTo(long j);

    void selectAudioTrack(long j, long j2);

    void selectVideoTrack(long j, long j2);

    void setLooping(boolean z);

    void setPlaybackSpeed(double d);

    void setVolume(double d);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new lr4(0));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, VideoPlayerInstanceApi videoPlayerInstanceApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, videoPlayerInstanceApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            try {
                videoPlayerInstanceApi.setLooping(((Boolean) obj2).booleanValue());
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            try {
                videoPlayerInstanceApi.setVolume(((Double) obj2).doubleValue());
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$10$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            try {
                listWrapError = jd1.m6413S(videoPlayerInstanceApi.getVideoTracks());
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$11$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            long jLongValue = ((Long) obj2).longValue();
            Object obj3 = list.get(1);
            obj3.getClass();
            try {
                videoPlayerInstanceApi.selectVideoTrack(jLongValue, ((Long) obj3).longValue());
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$12$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            try {
                videoPlayerInstanceApi.enableAutoVideoQuality();
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            try {
                videoPlayerInstanceApi.setPlaybackSpeed(((Double) obj2).doubleValue());
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            try {
                videoPlayerInstanceApi.play();
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            try {
                videoPlayerInstanceApi.pause();
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            try {
                videoPlayerInstanceApi.seekTo(((Long) obj2).longValue());
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            try {
                listWrapError = jd1.m6413S(Long.valueOf(videoPlayerInstanceApi.getCurrentPosition()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            try {
                listWrapError = jd1.m6413S(Long.valueOf(videoPlayerInstanceApi.getBufferedPosition()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            try {
                listWrapError = jd1.m6413S(videoPlayerInstanceApi.getAudioTracks());
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$0(VideoPlayerInstanceApi videoPlayerInstanceApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            long jLongValue = ((Long) obj2).longValue();
            Object obj3 = list.get(1);
            obj3.getClass();
            try {
                videoPlayerInstanceApi.selectAudioTrack(jLongValue, ((Long) obj3).longValue());
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final VideoPlayerInstanceApi videoPlayerInstanceApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setLooping".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i = 4;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i2) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setVolume".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i2 = 8;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i3) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setPlaybackSpeed".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i3 = 9;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i4) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.play".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i4 = 10;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i5 = i4;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i5) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.pause".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i5 = 11;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i6 = i5;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i6) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.seekTo".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i6 = 12;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i7 = i6;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i7) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getCurrentPosition".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i7 = 0;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i8 = i7;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i8) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getBufferedPosition".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i8 = 1;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i9 = i8;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i9) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getAudioTracks".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i9 = 2;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i10 = i9;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i10) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.selectAudioTrack".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i10 = 3;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i11 = i10;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i11) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getVideoTracks".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i11 = 5;
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i12 = i11;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i12) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.selectVideoTrack".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi != null) {
                final int i12 = 6;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i13 = i12;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i13) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.enableAutoVideoQuality".concat(strConcat), getCodec());
            if (videoPlayerInstanceApi == null) {
                basicMessageChannel13.setMessageHandler(null);
            } else {
                final int i13 = 7;
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: mr4
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i14 = i13;
                        VideoPlayerInstanceApi videoPlayerInstanceApi2 = videoPlayerInstanceApi;
                        switch (i14) {
                            case 0:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$6$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 1:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$7$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 2:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$8$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 3:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$9$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 4:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$0$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 5:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$10$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 6:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$11$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 7:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$12$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 8:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$1$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 9:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$2$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 10:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$3$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            case 11:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$4$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                            default:
                                VideoPlayerInstanceApi.Companion.setUp$lambda$5$0(videoPlayerInstanceApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, VideoPlayerInstanceApi videoPlayerInstanceApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, videoPlayerInstanceApi, null, 4, null);
        }
    }
}
