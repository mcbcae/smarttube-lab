package com.liskovsoft.smartyoutubetv2.common.app.views;

import com.liskovsoft.smartyoutubetv2.common.app.models.playback.manager.PlayerManager;
import com.liskovsoft.smartyoutubetv2.common.app.models.playback.listener.PlayerEventListener;
import com.liskovsoft.mediaserviceinterfaces.data.MediaItemFormatInfo;

public interface PlaybackView extends PlayerManager {
    void showProgressBar(boolean show);
    default void setLyricsFormatInfo(MediaItemFormatInfo formatInfo) {}
    default void setLyricsEnabled(boolean enabled) {}
}
