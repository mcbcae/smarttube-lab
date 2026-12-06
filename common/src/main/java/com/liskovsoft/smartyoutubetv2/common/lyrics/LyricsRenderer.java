package com.liskovsoft.smartyoutubetv2.common.lyrics;

import android.view.View;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.liskovsoft.mediaserviceinterfaces.data.MediaLyric;

import java.util.Collections;
import java.util.List;

public class LyricsRenderer {
    private final SubtitleView mSubtitleView;
    private List<MediaLyric> mLyricLines = Collections.emptyList();
    private MediaLyric mActiveLine;

    public LyricsRenderer(SubtitleView subtitleView) {
        mSubtitleView = subtitleView;
        mSubtitleView.setVisibility(View.GONE);
    }

    public void setLyrics(List<MediaLyric> lines) {
        mLyricLines = lines;
        mActiveLine = null;
        mSubtitleView.setCues(Collections.emptyList());
        mSubtitleView.setVisibility(mLyricLines.isEmpty() ? View.GONE : View.VISIBLE);
    }

    public void clear() {
        setLyrics(Collections.emptyList());
    }

    public void onPositionChanged(long positionMs) {
        if (mLyricLines.isEmpty()) return;

        MediaLyric activeLine = findActiveLine(mLyricLines, positionMs);
        if (activeLine == mActiveLine) return;
        mActiveLine = activeLine;
        mSubtitleView.setCues(activeLine != null ?
                Collections.singletonList(new Cue(activeLine.getText())) :
                Collections.emptyList());
    }

    static MediaLyric findActiveLine(List<MediaLyric> lines, long positionMs) {
        for (MediaLyric line : lines) {
            if (positionMs >= line.getStartTimeMs() && positionMs < line.getEndTimeMs()) {
                return line;
            }
        }
        return null;
    }
}
