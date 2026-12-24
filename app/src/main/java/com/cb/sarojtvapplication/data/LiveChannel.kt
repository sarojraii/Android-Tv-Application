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
                streamUrl = "https://www.w3schools.com/html/mov_bbb.mp4",
                currentProgram = "Wild Planet (Live)"
            ),
            LiveChannel(
                id = "2",
                name = "Channel 2: Animation Plus",
                category = "Movies",
                streamUrl = "https://www.w3schools.com/html/mov_bbb.mp4",
                currentProgram = "Animation Showcase"
            ),
            LiveChannel(
                id = "3",
                name = "Channel 3: Sci-Fi Cinema",
                category = "Action",
                streamUrl = "https://www.w3schools.com/html/mov_bbb.mp4",
                currentProgram = "Action Movie Marathon"
            )
        )
    }
}
