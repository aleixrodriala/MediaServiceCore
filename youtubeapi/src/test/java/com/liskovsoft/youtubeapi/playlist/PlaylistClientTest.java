package com.liskovsoft.youtubeapi.playlist;

import static org.junit.Assert.assertTrue;

import android.app.Application;

import com.liskovsoft.youtubeapi.app.AppService;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.Implementation;
import org.robolectric.annotation.Implements;

/** Creating and deleting a playlist needs a client that accepts the TV sign-in. No network. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28, manifest = Config.NONE, application = Application.class,
        shadows = PlaylistClientTest.OfflineAppService.class)
public class PlaylistClientTest {
    @Test
    public void createAndDeleteGoOutAsTvKids() {
        assertKids(PlaylistApiHelper.getCreatePlaylistQuery("Name", "videoId"));
        assertKids(PlaylistApiHelper.getCreatePlaylistQuery("Name", null));
        assertKids(PlaylistApiHelper.getRemovePlaylistQuery("PLid"));
    }

    private static void assertKids(String query) {
        assertTrue(query, query.contains("\"TVHTML5_KIDS\""));
    }

    @Implements(AppService.class)
    public static class OfflineAppService {
        @Implementation
        protected String getVisitorData() {
            return "visitor";
        }
    }
}
