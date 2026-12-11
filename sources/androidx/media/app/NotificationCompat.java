package androidx.media.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.media.C0099R;
import p000.bv2;
import p000.qg1;
import p000.su2;
import p000.sv2;
import p000.tv2;
import p000.xu2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class NotificationCompat {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class Api15Impl {
        private Api15Impl() {
        }

        public static void setContentDescription(RemoteViews remoteViews, int i, CharSequence charSequence) {
            remoteViews.setContentDescription(i, charSequence);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class Api21Impl {
        private Api21Impl() {
        }

        public static Notification.MediaStyle createMediaStyle() {
            return new Notification.MediaStyle();
        }

        public static Notification.MediaStyle fillInMediaStyle(Notification.MediaStyle mediaStyle, int[] iArr, MediaSessionCompat.Token token) {
            if (iArr != null) {
                setShowActionsInCompactView(mediaStyle, iArr);
            }
            if (token != null) {
                setMediaSession(mediaStyle, (MediaSession.Token) token.getToken());
            }
            return mediaStyle;
        }

        public static void setMediaSession(Notification.MediaStyle mediaStyle, MediaSession.Token token) {
            mediaStyle.setMediaSession(token);
        }

        public static void setMediaStyle(Notification.Builder builder, Notification.MediaStyle mediaStyle) {
            builder.setStyle(mediaStyle);
        }

        public static void setShowActionsInCompactView(Notification.MediaStyle mediaStyle, int... iArr) {
            mediaStyle.setShowActionsInCompactView(iArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class Api24Impl {
        private Api24Impl() {
        }

        public static Notification.MediaStyle createDecoratedMediaCustomViewStyle() {
            return new Notification.DecoratedMediaCustomViewStyle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class Api34Impl {
        private Api34Impl() {
        }

        public static Notification.MediaStyle setRemotePlaybackInfo(Notification.MediaStyle mediaStyle, CharSequence charSequence, int i, PendingIntent pendingIntent, Boolean bool) {
            if (bool.booleanValue()) {
                mediaStyle.setRemotePlaybackInfo(charSequence, i, pendingIntent);
            }
            return mediaStyle;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class DecoratedMediaCustomViewStyle extends MediaStyle {
        private void setBackgroundColor(RemoteViews remoteViews) {
            bv2 bv2Var = this.mBuilder;
            int color = bv2Var.f1787u;
            if (color == 0) {
                color = bv2Var.f1767a.getResources().getColor(C0099R.color.notification_material_background_media_default_color);
            }
            remoteViews.setInt(C0099R.id.status_bar_latest_event_content, "setBackgroundColor", color);
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, p000.sv2
        public void apply(su2 su2Var) {
            if (Build.VERSION.SDK_INT >= 34) {
                Api21Impl.setMediaStyle(((tv2) su2Var).f16519b, Api21Impl.fillInMediaStyle(Api34Impl.setRemotePlaybackInfo(Api24Impl.createDecoratedMediaCustomViewStyle(), this.mDeviceName, this.mDeviceIcon, this.mDeviceIntent, Boolean.valueOf(this.mShowRemotePlaybackInfo)), this.mActionsToShowInCompact, this.mToken));
            } else {
                Api21Impl.setMediaStyle(((tv2) su2Var).f16519b, Api21Impl.fillInMediaStyle(Api24Impl.createDecoratedMediaCustomViewStyle(), this.mActionsToShowInCompact, this.mToken));
            }
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle
        public int getBigContentViewLayoutResource(int i) {
            return i <= 3 ? C0099R.layout.notification_template_big_media_narrow_custom : C0099R.layout.notification_template_big_media_custom;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle
        public int getContentViewLayoutResource() {
            this.mBuilder.getClass();
            return super.getContentViewLayoutResource();
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, p000.sv2
        public RemoteViews makeBigContentView(su2 su2Var) {
            return null;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, p000.sv2
        public RemoteViews makeContentView(su2 su2Var) {
            return null;
        }

        @Override // p000.sv2
        public RemoteViews makeHeadsUpContentView(su2 su2Var) {
            return null;
        }
    }

    private NotificationCompat() {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class MediaStyle extends sv2 {
        private static final int MAX_MEDIA_BUTTONS = 5;
        private static final int MAX_MEDIA_BUTTONS_IN_COMPACT = 3;
        PendingIntent mCancelButtonIntent;
        int mDeviceIcon;
        PendingIntent mDeviceIntent;
        CharSequence mDeviceName;
        boolean mShowCancelButton;
        MediaSessionCompat.Token mToken;
        int[] mActionsToShowInCompact = null;
        boolean mShowRemotePlaybackInfo = false;

        public MediaStyle(bv2 bv2Var) {
            setBuilder(bv2Var);
        }

        private RemoteViews generateMediaActionButton(xu2 xu2Var) {
            boolean z = xu2Var.f19196h == null;
            RemoteViews remoteViews = new RemoteViews(this.mBuilder.f1767a.getPackageName(), C0099R.layout.notification_media_action);
            remoteViews.setImageViewResource(C0099R.id.action0, xu2Var.f19194f);
            if (!z) {
                remoteViews.setOnClickPendingIntent(C0099R.id.action0, xu2Var.f19196h);
            }
            Api15Impl.setContentDescription(remoteViews, C0099R.id.action0, xu2Var.f19195g);
            return remoteViews;
        }

        public static MediaSessionCompat.Token getMediaSession(Notification notification) {
            Parcelable parcelable;
            Bundle bundle = notification.extras;
            if (bundle == null || (parcelable = bundle.getParcelable("android.mediaSession")) == null) {
                return null;
            }
            return MediaSessionCompat.Token.fromToken(parcelable);
        }

        @Override // p000.sv2
        public void apply(su2 su2Var) {
            if (Build.VERSION.SDK_INT >= 34) {
                Api21Impl.setMediaStyle(((tv2) su2Var).f16519b, Api21Impl.fillInMediaStyle(Api34Impl.setRemotePlaybackInfo(Api21Impl.createMediaStyle(), this.mDeviceName, this.mDeviceIcon, this.mDeviceIntent, Boolean.valueOf(this.mShowRemotePlaybackInfo)), this.mActionsToShowInCompact, this.mToken));
            } else {
                Api21Impl.setMediaStyle(((tv2) su2Var).f16519b, Api21Impl.fillInMediaStyle(Api21Impl.createMediaStyle(), this.mActionsToShowInCompact, this.mToken));
            }
        }

        public RemoteViews generateBigContentView() {
            int iMin = Math.min(this.mBuilder.f1768b.size(), 5);
            RemoteViews remoteViewsApplyStandardTemplate = applyStandardTemplate(false, getBigContentViewLayoutResource(iMin), false);
            remoteViewsApplyStandardTemplate.removeAllViews(C0099R.id.media_actions);
            if (iMin > 0) {
                for (int i = 0; i < iMin; i++) {
                    remoteViewsApplyStandardTemplate.addView(C0099R.id.media_actions, generateMediaActionButton((xu2) this.mBuilder.f1768b.get(i)));
                }
            }
            if (!this.mShowCancelButton) {
                remoteViewsApplyStandardTemplate.setViewVisibility(C0099R.id.cancel_action, 8);
                return remoteViewsApplyStandardTemplate;
            }
            remoteViewsApplyStandardTemplate.setViewVisibility(C0099R.id.cancel_action, 0);
            remoteViewsApplyStandardTemplate.setInt(C0099R.id.cancel_action, "setAlpha", this.mBuilder.f1767a.getResources().getInteger(C0099R.integer.cancel_button_image_alpha));
            remoteViewsApplyStandardTemplate.setOnClickPendingIntent(C0099R.id.cancel_action, this.mCancelButtonIntent);
            return remoteViewsApplyStandardTemplate;
        }

        public RemoteViews generateContentView() {
            RemoteViews remoteViewsApplyStandardTemplate = applyStandardTemplate(false, getContentViewLayoutResource(), true);
            int size = this.mBuilder.f1768b.size();
            int[] iArr = this.mActionsToShowInCompact;
            int iMin = iArr == null ? 0 : Math.min(iArr.length, 3);
            remoteViewsApplyStandardTemplate.removeAllViews(C0099R.id.media_actions);
            if (iMin > 0) {
                for (int i = 0; i < iMin; i++) {
                    if (i >= size) {
                        qg1.m9204l("setShowActionsInCompactView: action %d out of bounds (max %d)", new Object[]{Integer.valueOf(i), Integer.valueOf(size - 1)});
                        return null;
                    }
                    remoteViewsApplyStandardTemplate.addView(C0099R.id.media_actions, generateMediaActionButton((xu2) this.mBuilder.f1768b.get(this.mActionsToShowInCompact[i])));
                }
            }
            if (!this.mShowCancelButton) {
                remoteViewsApplyStandardTemplate.setViewVisibility(C0099R.id.end_padder, 0);
                remoteViewsApplyStandardTemplate.setViewVisibility(C0099R.id.cancel_action, 8);
                return remoteViewsApplyStandardTemplate;
            }
            remoteViewsApplyStandardTemplate.setViewVisibility(C0099R.id.end_padder, 8);
            remoteViewsApplyStandardTemplate.setViewVisibility(C0099R.id.cancel_action, 0);
            remoteViewsApplyStandardTemplate.setOnClickPendingIntent(C0099R.id.cancel_action, this.mCancelButtonIntent);
            remoteViewsApplyStandardTemplate.setInt(C0099R.id.cancel_action, "setAlpha", this.mBuilder.f1767a.getResources().getInteger(C0099R.integer.cancel_button_image_alpha));
            return remoteViewsApplyStandardTemplate;
        }

        public int getBigContentViewLayoutResource(int i) {
            return i <= 3 ? C0099R.layout.notification_template_big_media_narrow : C0099R.layout.notification_template_big_media;
        }

        public int getContentViewLayoutResource() {
            return C0099R.layout.notification_template_media;
        }

        @Override // p000.sv2
        public RemoteViews makeBigContentView(su2 su2Var) {
            return null;
        }

        @Override // p000.sv2
        public RemoteViews makeContentView(su2 su2Var) {
            return null;
        }

        public MediaStyle setCancelButtonIntent(PendingIntent pendingIntent) {
            this.mCancelButtonIntent = pendingIntent;
            return this;
        }

        public MediaStyle setMediaSession(MediaSessionCompat.Token token) {
            this.mToken = token;
            return this;
        }

        public MediaStyle setRemotePlaybackInfo(CharSequence charSequence, int i, PendingIntent pendingIntent) {
            this.mDeviceName = charSequence;
            this.mDeviceIcon = i;
            this.mDeviceIntent = pendingIntent;
            this.mShowRemotePlaybackInfo = true;
            return this;
        }

        public MediaStyle setShowActionsInCompactView(int... iArr) {
            this.mActionsToShowInCompact = iArr;
            return this;
        }

        public MediaStyle() {
        }

        public MediaStyle setShowCancelButton(boolean z) {
            return this;
        }
    }
}
