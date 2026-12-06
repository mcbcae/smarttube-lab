package com.liskovsoft.smartyoutubetv2.common.lyrics;

public final class LyricsPolicy {
    private LyricsPolicy() {
    }

    public static boolean shouldFetch(boolean enabled, boolean hasSubtitles) {
        return enabled && !hasSubtitles;
    }

    public static boolean acceptsResult(boolean enabled, String requestedVideoId, String currentVideoId) {
        return enabled && requestedVideoId != null && requestedVideoId.equals(currentVideoId);
    }
}
