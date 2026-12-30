package com.example.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.ui.theme.*

enum class TvAppId {
    APPLE_TV,
    ARCADE,
    FITNESS,
    FACETIME,
    MUSIC,
    HBO_MAX,
    NETFLIX,
    YOUTUBE,
    PRIME_VIDEO,
    SETTINGS,
    APP_STORE,
    FOLDER_FAVORITES,
    SPOTIFY,
    FOLDER_CHANNELS,
    PHOTOS,
    FOLDER_MEDIA,
    SPEEDTEST,
    JUSTWATCH,
    VIDFLOW,
    LES_MILLS,
    DISCOVERY_PLUS,
}

data class AmbientGlowPalette(
    val core: Color,
    val mid: Color,
    val outer: Color,
)

data class TvAppItem(
    val id: TvAppId,
    @StringRes val nameRes: Int,
    val category: String,
    val glow: AmbientGlowPalette,
    val testTag: String,
    val description: String,
)

data class HeroShowcase(
    val appId: TvAppId,
    @StringRes val overlineRes: Int,
    @StringRes val titleRes: Int,
    @DrawableRes val backdropRes: Int,
    val showChiefLogoStyle: Boolean = false,
)

enum class HomeScreenMode {
    HERO_HOME,
    EXPANDED_GRID,
}

object TvCatalog {
    const val GRID_COLUMNS = 6
    const val DEFAULT_GRID_FOCUS_INDEX = 8 // Spotify (Row 1, Col 2) — exact match to Attachment 2!

    val heroShowcases: Map<TvAppId, HeroShowcase> = mapOf(
        TvAppId.APPLE_TV to HeroShowcase(
            appId = TvAppId.APPLE_TV,
            overlineRes = R.string.hero_overline_chief,
            titleRes = R.string.hero_title_chief,
            backdropRes = R.drawable.img_hero_chief_of_war,
            showChiefLogoStyle = true,
        ),
        TvAppId.ARCADE to HeroShowcase(
            appId = TvAppId.ARCADE,
            overlineRes = R.string.hero_overline_arcade,
            titleRes = R.string.hero_title_arcade,
            backdropRes = R.drawable.img_hero_arcade,
            showChiefLogoStyle = false,
        ),
        TvAppId.MUSIC to HeroShowcase(
            appId = TvAppId.MUSIC,
            overlineRes = R.string.hero_overline_music,
            titleRes = R.string.hero_title_music,
            backdropRes = R.drawable.img_hero_music,
            showChiefLogoStyle = false,
        ),
    )

    val defaultHero: HeroShowcase = heroShowcases.getValue(TvAppId.APPLE_TV)

    /**
     * Exact 6 apps in the Liquid Glass Hero Dock (Attachment 1).
     */
    val heroDockApps: List<TvAppItem> = listOf(
        TvAppItem(
            id = TvAppId.APPLE_TV,
            nameRes = R.string.app_apple_tv,
            category = "Originals & Cinema",
            glow = AmbientGlowPalette(GlowAppleTvCore, GlowAppleTvMid, GlowAppleTvOuter),
            testTag = "dock_apple_tv",
            description = "Watch award-winning series, films, and live sports in 4K HDR.",
        ),
        TvAppItem(
            id = TvAppId.ARCADE,
            nameRes = R.string.app_arcade,
            category = "Games",
            glow = AmbientGlowPalette(GlowArcadeCore, GlowArcadeMid, GlowArcadeOuter),
            testTag = "dock_arcade",
            description = "Play ad-free games crafted for the big screen with controller support.",
        ),
        TvAppItem(
            id = TvAppId.FITNESS,
            nameRes = R.string.app_fitness,
            category = "Health & Wellness",
            glow = AmbientGlowPalette(GlowFitnessCore, GlowFitnessMid, GlowFitnessOuter),
            testTag = "dock_fitness",
            description = "Studio workouts, yoga, and guided meditation in your living room.",
        ),
        TvAppItem(
            id = TvAppId.FACETIME,
            nameRes = R.string.app_facetime,
            category = "Communication",
            glow = AmbientGlowPalette(GlowFaceTimeCore, GlowFaceTimeMid, GlowFaceTimeOuter),
            testTag = "dock_facetime",
            description = "Center Stage video calls on your TV with crisp Spatial Audio.",
        ),
        TvAppItem(
            id = TvAppId.MUSIC,
            nameRes = R.string.app_music,
            category = "Music",
            glow = AmbientGlowPalette(GlowMusicCore, GlowMusicMid, GlowMusicOuter),
            testTag = "dock_music",
            description = "Stream millions of tracks with synced lyrics and Spatial Audio.",
        ),
        TvAppItem(
            id = TvAppId.HBO_MAX,
            nameRes = R.string.app_hbo_max,
            category = "Streaming",
            glow = AmbientGlowPalette(GlowSpeedtestCore, GlowSpeedtestMid, GlowSpeedtestOuter),
            testTag = "dock_hbo_max",
            description = "Iconic dramas, blockbuster premieres, and curated cinema collections.",
        ),
    )

    /**
     * Exact 20 apps across 4 rows (6 + 6 + 6 + 2) matching Attachment 2!
     * Row 0 sits inside the top translucent frosted shelf dock.
     */
    val gridApps: List<TvAppItem> = listOf(
        // Row 0: Top Shelf Dock (6 items)
        TvAppItem(
            id = TvAppId.APPLE_TV,
            nameRes = R.string.app_apple_tv,
            category = "Originals & Cinema",
            glow = AmbientGlowPalette(GlowAppleTvCore, GlowAppleTvMid, GlowAppleTvOuter),
            testTag = "grid_apple_tv",
            description = "Originals, movies, and live sports in stunning 4K Dolby Vision.",
        ),
        TvAppItem(
            id = TvAppId.NETFLIX,
            nameRes = R.string.app_netflix,
            category = "Streaming",
            glow = AmbientGlowPalette(GlowNetflixCore, GlowNetflixMid, GlowNetflixOuter),
            testTag = "grid_netflix",
            description = "Trending global series, documentaries, and feature films.",
        ),
        TvAppItem(
            id = TvAppId.YOUTUBE,
            nameRes = R.string.app_youtube,
            category = "Video",
            glow = AmbientGlowPalette(GlowYouTubeCore, GlowYouTubeMid, GlowYouTubeOuter),
            testTag = "grid_youtube",
            description = "Creator videos, live broadcasts, music, and 4K nature showcases.",
        ),
        TvAppItem(
            id = TvAppId.PRIME_VIDEO,
            nameRes = R.string.app_prime_video,
            category = "Streaming",
            glow = AmbientGlowPalette(GlowPrimeCore, GlowPrimeMid, GlowPrimeOuter),
            testTag = "grid_prime_video",
            description = "Blockbuster movies, original series, and live sports channels.",
        ),
        TvAppItem(
            id = TvAppId.FACETIME,
            nameRes = R.string.app_facetime,
            category = "Communication",
            glow = AmbientGlowPalette(GlowFaceTimeCore, GlowFaceTimeMid, GlowFaceTimeOuter),
            testTag = "grid_facetime",
            description = "Connect face-to-face on the largest screen in your home.",
        ),
        TvAppItem(
            id = TvAppId.SETTINGS,
            nameRes = R.string.app_settings,
            category = "System",
            glow = AmbientGlowPalette(GlowSettingsCore, GlowSettingsMid, GlowSettingsOuter),
            testTag = "grid_settings",
            description = "Display calibration, Spatial Audio, network, and profile preferences.",
        ),

        // Row 1 (6 items) — index 8 is Spotify!
        TvAppItem(
            id = TvAppId.APP_STORE,
            nameRes = R.string.app_app_store,
            category = "Store",
            glow = AmbientGlowPalette(GlowAppStoreCore, GlowAppStoreMid, GlowAppStoreOuter),
            testTag = "grid_app_store",
            description = "Discover TV apps, games, and streaming entertainment channels.",
        ),
        TvAppItem(
            id = TvAppId.FOLDER_FAVORITES,
            nameRes = R.string.app_folder_favorites,
            category = "Folder",
            glow = AmbientGlowPalette(GlowNeutralLightCore, GlowNeutralLightMid, GlowNeutralLightOuter),
            testTag = "grid_folder_favorites",
            description = "Quick access to your pinned living room apps and utilities.",
        ),
        TvAppItem(
            id = TvAppId.SPOTIFY,
            nameRes = R.string.app_spotify,
            category = "Music & Podcasts",
            glow = AmbientGlowPalette(GlowSpotifyCore, GlowSpotifyMid, GlowSpotifyOuter),
            testTag = "grid_spotify",
            description = "Play your favorite playlists, albums, and podcasts with full-screen art.",
        ),
        TvAppItem(
            id = TvAppId.MUSIC,
            nameRes = R.string.app_music,
            category = "Music",
            glow = AmbientGlowPalette(GlowMusicCore, GlowMusicMid, GlowMusicOuter),
            testTag = "grid_music",
            description = "Lossless audio, radio shows, and real-time sing-along lyrics.",
        ),
        TvAppItem(
            id = TvAppId.FOLDER_CHANNELS,
            nameRes = R.string.app_folder_channels,
            category = "Folder · 7 Apps",
            glow = AmbientGlowPalette(GlowNeutralLightCore, GlowNeutralLightMid, GlowNeutralLightOuter),
            testTag = "grid_folder_channels",
            description = "BBC iPlayer, Channel 5, itvX, Sky, NOW, Channel 4, and Paramount+.",
        ),
        TvAppItem(
            id = TvAppId.PHOTOS,
            nameRes = R.string.app_photos,
            category = "Media",
            glow = AmbientGlowPalette(GlowNeutralLightCore, GlowPrimeMid, GlowSpotifyOuter),
            testTag = "grid_photos",
            description = "Relive memories, albums, and cinematic slideshows in HDR.",
        ),

        // Row 2 (6 items)
        TvAppItem(
            id = TvAppId.FITNESS,
            nameRes = R.string.app_fitness,
            category = "Health & Wellness",
            glow = AmbientGlowPalette(GlowFitnessCore, GlowFitnessMid, GlowFitnessOuter),
            testTag = "grid_fitness",
            description = "Guided HIIT, strength, cycling, and mindful cooldowns.",
        ),
        TvAppItem(
            id = TvAppId.FOLDER_MEDIA,
            nameRes = R.string.app_folder_media,
            category = "Folder · 6 Apps",
            glow = AmbientGlowPalette(GlowNeutralLightCore, GlowNeutralLightMid, GlowNeutralLightOuter),
            testTag = "grid_folder_media",
            description = "Movies, TV Shows, Podcasts, Trailers, Search, and Purchases.",
        ),
        TvAppItem(
            id = TvAppId.SPEEDTEST,
            nameRes = R.string.app_speedtest,
            category = "Utilities",
            glow = AmbientGlowPalette(GlowSpeedtestCore, GlowSpeedtestMid, GlowSpeedtestOuter),
            testTag = "grid_speedtest",
            description = "Measure your living room Wi-Fi and Ethernet throughput.",
        ),
        TvAppItem(
            id = TvAppId.JUSTWATCH,
            nameRes = R.string.app_justwatch,
            category = "Discovery",
            glow = AmbientGlowPalette(GlowGoldCore, GlowGoldMid, GlowGoldOuter),
            testTag = "grid_justwatch",
            description = "Find where every movie and show is streaming right now.",
        ),
        TvAppItem(
            id = TvAppId.ARCADE,
            nameRes = R.string.app_arcade,
            category = "Games",
            glow = AmbientGlowPalette(GlowArcadeCore, GlowArcadeMid, GlowArcadeOuter),
            testTag = "grid_arcade",
            description = "Console-quality exclusives with instant cloud saves.",
        ),
        TvAppItem(
            id = TvAppId.VIDFLOW,
            nameRes = R.string.app_vidflow,
            category = "Video & Casting",
            glow = AmbientGlowPalette(GlowGoldCore, GlowGoldMid, GlowGoldOuter),
            testTag = "grid_vidflow",
            description = "High-bitrate cinema player and local network media browser.",
        ),

        // Row 3 (2 items)
        TvAppItem(
            id = TvAppId.LES_MILLS,
            nameRes = R.string.app_lesmills,
            category = "Fitness",
            glow = AmbientGlowPalette(GlowSettingsCore, GlowSettingsMid, GlowSettingsOuter),
            testTag = "grid_lesmills",
            description = "High-energy group fitness workouts streamed on demand.",
        ),
        TvAppItem(
            id = TvAppId.DISCOVERY_PLUS,
            nameRes = R.string.app_discovery_plus,
            category = "Documentaries",
            glow = AmbientGlowPalette(GlowDiscoveryCore, GlowDiscoveryMid, GlowDiscoveryOuter),
            testTag = "grid_discovery_plus",
            description = "Science, nature, real-life stories, and live sports coverage.",
        ),
    )

    val peekingRowColors: List<Color> = listOf(
        PeekBlue,
        PeekPurple,
        PeekYellow,
        PeekCoral,
        PeekRed,
        PeekTeal,
    )
}
