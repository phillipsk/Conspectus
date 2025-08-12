package email.kevinphillips.conspectus

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform