package com.liskovsoft.smartyoutubetv2.common.lyrics;

import com.liskovsoft.mediaserviceinterfaces.data.MediaLyric;
import com.liskovsoft.youtubeapi.lyrics.LyricLine;

import org.junit.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

public class LyricsRendererTest {
    @Test
    public void findsOnlyTheActiveHalfOpenCue() {
        MediaLyric line = new LyricLine("line", 100, 200);
        List<MediaLyric> lines = Collections.singletonList(line);

        assertNull(LyricsRenderer.findActiveLine(lines, 99));
        assertSame(line, LyricsRenderer.findActiveLine(lines, 100));
        assertSame(line, LyricsRenderer.findActiveLine(lines, 199));
        assertNull(LyricsRenderer.findActiveLine(lines, 200));
    }
}
