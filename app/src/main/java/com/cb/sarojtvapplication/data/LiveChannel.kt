package com.cb.sarojtvapplication.data

data class LiveChannel(
    val id: String,
    val name: String,
    val category: String,
    val streamUrl: String,
    val currentProgram: String
)

object DummyLiveApi {
    fun getChannels(): List<LiveChannel> {
        return listOf(
            LiveChannel(
                id = "1",
                name = "Channel 1: Nature HD",
                category = "Documentary",
                streamUrl = "https://devstreaming-cdn.apple.com/videos/streaming/examples/bipbop_adv_example_hevc/master.m3u8",
                currentProgram = "Wild Planet (Live)"
            ),
            LiveChannel(
                id = "2",
                name = "Channel 2: Animation Plus",
                category = "Movies",
                streamUrl = "https://bitmovin-a.akamaihd.net/content/sintel/hls/playlist.m3u8",
                currentProgram = "Sintel Movie Broadcast"
            ),
            LiveChannel(
                id = "3",
                name = "Channel 3: Sci-Fi Cinema",
                category = "Action",
                streamUrl = "https://demo.unified-streaming.com/k8s/features/stable/video/tears-of-steel/tears-of-steel.ism/.m3u8",
                currentProgram = "Tears of Steel Sci-Fi Marathon"
            )
        )
    }
}
