package com.demo.instagram

data class User(
    val id: String,
    val username: String,
    val name: String
) {
    val initials: String = name.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString("")
}

data class Comment(
    val id: String,
    val user: User,
    val text: String,
    val timeAgo: String
)

data class Post(
    val id: String,
    val author: User,
    val imageUrl: String,
    val caption: String,
    var likes: Int,
    var liked: Boolean = false,
    val timeAgo: String,
    val comments: List<Comment>
)

data class Story(
    val id: String,
    val username: String
) {
    val initials: String = username.take(2).uppercase()
}

object SampleData {
    private val marco = User("1", "marco", "Marco Rossi")
    private val giulia = User("2", "giulia", "Giulia Bianchi")
    private val luca = User("3", "luca", "Luca Verdi")
    private val sara = User("4", "sara", "Sara Neri")

    val stories = listOf(
        Story("1", "marco"),
        Story("2", "giulia"),
        Story("3", "luca"),
        Story("4", "sara"),
        Story("5", "anna"),
        Story("6", "federico")
    )

    val feed = listOf(
        Post(
            id = "p1",
            author = marco,
            imageUrl = "https://picsum.photos/600/400?1",
            caption = "Weekend al lago con amici!",
            likes = 128,
            liked = true,
            timeAgo = "2h",
            comments = listOf(
                Comment("c1", giulia, "Che spettacolo!", "1h"),
                Comment("c2", luca, "Prossima volta vengo anche io", "55m")
            )
        ),
        Post(
            id = "p2",
            author = giulia,
            imageUrl = "https://picsum.photos/600/400?2",
            caption = "Nuovo outfit per l'autunno",
            likes = 342,
            liked = false,
            timeAgo = "5h",
            comments = listOf(
                Comment("c3", sara, "Stupendo!", "4h"),
                Comment("c4", marco, "Dove l'hai preso?", "3h")
            )
        ),
        Post(
            id = "p3",
            author = luca,
            imageUrl = "https://picsum.photos/600/400?3",
            caption = "Allenamento mattutino 🏋️‍♂️",
            likes = 89,
            liked = false,
            timeAgo = "1d",
            comments = listOf(
                Comment("c5", marco, "Grande!", "20h"),
                Comment("c6", giulia, "Motivazione giusta", "18h")
            )
        )
    )
}
